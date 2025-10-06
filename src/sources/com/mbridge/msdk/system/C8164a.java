package com.mbridge.msdk.system;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.MBridgeSDK;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.controller.C7536c;
import com.mbridge.msdk.foundation.controller.authoritycontroller.AuthorityInfoBean;
import com.mbridge.msdk.foundation.controller.authoritycontroller.C7534a;
import com.mbridge.msdk.foundation.controller.authoritycontroller.CallBackForDeveloper;
import com.mbridge.msdk.foundation.download.MBDownloadConfig;
import com.mbridge.msdk.foundation.download.MBDownloadManager;
import com.mbridge.msdk.foundation.download.database.IDatabaseOpenHelper;
import com.mbridge.msdk.foundation.download.resource.ResourceConfig;
import com.mbridge.msdk.foundation.download.utils.ILogger;
import com.mbridge.msdk.foundation.p332a.p333a.C7525a;
import com.mbridge.msdk.foundation.p337db.C7546h;
import com.mbridge.msdk.foundation.same.net.p351g.C7658d;
import com.mbridge.msdk.foundation.same.p344f.C7630b;
import com.mbridge.msdk.foundation.same.report.C7695k;
import com.mbridge.msdk.foundation.same.report.C7696l;
import com.mbridge.msdk.foundation.same.report.C7697m;
import com.mbridge.msdk.foundation.same.report.C7701q;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7714ac;
import com.mbridge.msdk.foundation.tools.C7742q;
import com.mbridge.msdk.foundation.tools.C7748w;
import com.mbridge.msdk.out.DeveloperTransferIdInfo;
import com.mbridge.msdk.out.OnCompletionListener;
import com.mbridge.msdk.out.SDKInitStatusListener;
import com.mbridge.msdk.p330f.C7524b;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: MBridgeSDKImpl.java */
/* renamed from: com.mbridge.msdk.system.a */
/* loaded from: classes3.dex */
public final class C8164a implements MBridgeSDK {

    /* renamed from: a */
    public static Map<String, String> f23077a;

    /* renamed from: c */
    private Context f23079c;

    /* renamed from: d */
    private SDKInitStatusListener f23080d;

    /* renamed from: g */
    private volatile AtomicBoolean f23083g;

    /* renamed from: b */
    private volatile MBridgeSDK.PLUGIN_LOAD_STATUS f23078b = MBridgeSDK.PLUGIN_LOAD_STATUS.INITIAL;

    /* renamed from: e */
    private boolean f23081e = false;

    /* renamed from: f */
    private boolean f23082f = false;

    /* renamed from: h */
    private final Application.ActivityLifecycleCallbacks f23084h = new Application.ActivityLifecycleCallbacks() { // from class: com.mbridge.msdk.system.a.1
        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPaused(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityCreated(Activity activity, Bundle bundle) {
            C7742q.m26394a().m26406c();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStarted(Activity activity) {
            int m25235e = C7535b.m25216d().m25235e();
            if (m25235e == 0) {
                C7701q.m26146a("1");
            }
            C7535b.m25216d().m25228b(m25235e + 1);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityResumed(Activity activity) {
            C7535b.m25216d().m25221a((Context) activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStopped(Activity activity) {
            int m25235e = C7535b.m25216d().m25235e();
            if (m25235e == 1 || m25235e == 0) {
                C7701q.m26146a("2");
            }
            C7535b.m25216d().m25228b(m25235e - 1);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityDestroyed(Activity activity) {
            C7742q.m26394a().m26407d();
            C7535b.m25216d().m25220a(activity);
        }
    };

    @Override // com.mbridge.msdk.MBridgeSDK
    public final void setThirdPartyFeatures(Map<String, Object> map) {
    }

    @Override // com.mbridge.msdk.MBridgeSDK
    public final void showUserPrivateInfoTips(Context context, CallBackForDeveloper callBackForDeveloper) {
    }

    /* renamed from: a */
    private void m27898a() {
        boolean z;
        if (this.f23083g == null) {
            this.f23083g = new AtomicBoolean(false);
        }
        this.f23081e = false;
        try {
            if (this.f23083g.get()) {
                SDKInitStatusListener sDKInitStatusListener = this.f23080d;
                if (sDKInitStatusListener == null || this.f23081e) {
                    return;
                }
                try {
                    this.f23081e = true;
                    sDKInitStatusListener.onInitSuccess();
                    return;
                } catch (Exception e2) {
                    if (MBridgeConstans.DEBUG) {
                        C7712aa.m26198d("com.mbridge.msdk", e2.getMessage());
                        return;
                    }
                    return;
                }
            }
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                C7712aa.m26198d("com.mbridge.msdk", e3.getMessage());
            }
        }
        this.f23083g.set(true);
        try {
            C7536c.m25244a().m25251a(f23077a, this.f23079c);
            this.f23078b = MBridgeSDK.PLUGIN_LOAD_STATUS.COMPLETED;
            C7658d.m25828a().m25835c();
            C7697m.m26065a().m26098c();
            HandlerThread handlerThread = new HandlerThread("mb_db_thread");
            handlerThread.start();
            Handler handler = new Handler(handlerThread.getLooper());
            MBDownloadConfig.Builder builder = new MBDownloadConfig.Builder();
            builder.setDatabaseHandler(handler);
            builder.setDatabaseOpenHelper(new IDatabaseOpenHelper() { // from class: com.mbridge.msdk.system.a.3
                @Override // com.mbridge.msdk.foundation.download.database.IDatabaseOpenHelper
                public final SQLiteDatabase getReadableDatabase() {
                    return C7546h.m25341a(C7535b.m25216d().m25238g()).m25334a();
                }

                @Override // com.mbridge.msdk.foundation.download.database.IDatabaseOpenHelper
                public final SQLiteDatabase getWritableDatabase() {
                    return C7546h.m25341a(C7535b.m25216d().m25238g()).m25337b();
                }
            });
            builder.setLogger(new ILogger() { // from class: com.mbridge.msdk.system.a.4
                @Override // com.mbridge.msdk.foundation.download.utils.ILogger
                public final void log(String str, String str2) {
                    C7712aa.m26192a(str, str2);
                }

                @Override // com.mbridge.msdk.foundation.download.utils.ILogger
                public final void log(String str, Exception exc) {
                    C7712aa.m26192a(str, exc.getMessage());
                }
            });
            MBDownloadManager.getInstance().initialize(C7535b.m25216d().m25238g(), builder.build(), new ResourceConfig.Builder().setMaxStorageSpace(100L).setMaxStorageTime(259200000L).build());
            C7695k.m26035a().m26046b();
            C7696l.m26049a().m26064b();
            SDKInitStatusListener sDKInitStatusListener2 = this.f23080d;
            if (sDKInitStatusListener2 != null && !this.f23081e) {
                this.f23081e = true;
                sDKInitStatusListener2.onInitSuccess();
            }
            try {
                C7742q.m26394a().m26402a(this.f23079c.getApplicationContext());
            } catch (Exception e4) {
                C7712aa.m26196b("com.mbridge.msdk", "INIT", e4);
            }
            Context context = this.f23079c;
            if (context instanceof Application) {
                Application application = (Application) context;
                try {
                } catch (Exception e5) {
                    C7712aa.m26198d("com.mbridge.msdk", e5.getMessage());
                }
                if (C7714ac.m26204a().m26213a("c_r_a_l_c", 0) != 0) {
                    z = false;
                    if (application != null && z) {
                        application.registerActivityLifecycleCallbacks(this.f23084h);
                        this.f23082f = true;
                    }
                }
                z = true;
                if (application != null) {
                    application.registerActivityLifecycleCallbacks(this.f23084h);
                    this.f23082f = true;
                }
            }
            this.f23083g.set(true);
        } catch (Exception e6) {
            if (MBridgeConstans.DEBUG) {
                C7712aa.m26196b("com.mbridge.msdk", "INIT FAIL", e6);
                e6.printStackTrace();
            }
            if (this.f23083g != null) {
                this.f23083g.set(false);
            }
            SDKInitStatusListener sDKInitStatusListener3 = this.f23080d;
            if (sDKInitStatusListener3 != null && !this.f23081e) {
                this.f23081e = true;
                sDKInitStatusListener3.onInitFail(e6.getMessage());
            }
        }
        try {
            C7630b.m25752b().execute(new Runnable() { // from class: com.mbridge.msdk.system.a.2
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        C7524b.m25061a();
                    } catch (Exception e7) {
                        C7712aa.m26198d("com.mbridge.msdk", e7.getMessage());
                    }
                }
            });
            HashMap hashMap = new HashMap();
            if (this.f23083g != null) {
                String str = "1";
                hashMap.put("status", this.f23083g.get() ? "1" : "2");
                hashMap.put("is_allow_crash", C7535b.m25216d().m25237f().m26345a() ? "1" : "2");
                if (!C7535b.m25216d().m25237f().m26346b()) {
                    str = "2";
                }
                hashMap.put("is_allow_anr", str);
            }
            C7697m.m26065a().m26095b("m_init_sdk", "InitSDK", "", "", hashMap);
        } catch (Throwable th) {
            C7712aa.m26198d("com.mbridge.msdk", th.getMessage());
        }
    }

    @Override // com.mbridge.msdk.MBridgeSDK
    public final MBridgeSDK.PLUGIN_LOAD_STATUS getStatus() {
        return this.f23078b;
    }

    @Override // com.mbridge.msdk.MBridgeSDK
    public final void preload(Map<String, Object> map) {
        if (this.f23078b == MBridgeSDK.PLUGIN_LOAD_STATUS.COMPLETED) {
            C7536c.m25244a().m25250a(map, 0);
        }
    }

    @Override // com.mbridge.msdk.MBridgeSDK
    public final void setUserPrivateInfoType(Context context, String str, int i2) {
        m27899a(context);
        C7534a.m25189a().m25204a(str, i2);
    }

    @Override // com.mbridge.msdk.MBridgeSDK
    public final void setDoNotTrackStatus(boolean z) {
        C7534a.m25189a().m25207b(z ? 1 : 0);
    }

    @Override // com.mbridge.msdk.MBridgeSDK
    public final void setCoppaStatus(Context context, boolean z) {
        m27899a(context);
        C7534a.m25189a();
        C7525a.m25066a().m25068a(MBridgeConstans.AUTHORITY_COPPA, z ? 1 : 2);
    }

    @Override // com.mbridge.msdk.MBridgeSDK
    public final void setDoNotTrackStatus(Context context, boolean z) {
        m27899a(context);
        C7534a.m25189a().m25207b(z ? 1 : 0);
    }

    @Override // com.mbridge.msdk.MBridgeSDK
    public final AuthorityInfoBean userPrivateInfo(Context context) {
        m27899a(context);
        return C7534a.m25189a().m25206b();
    }

    @Override // com.mbridge.msdk.MBridgeSDK
    public final void setConsentStatus(Context context, int i2) {
        m27899a(context);
        C7534a.m25189a().m25202a(i2);
    }

    @Override // com.mbridge.msdk.MBridgeSDK
    public final void setConsentStatus(Context context) {
        m27899a(context);
        C7534a.m25189a().m25203a(context, (OnCompletionListener) null);
    }

    @Override // com.mbridge.msdk.MBridgeSDK
    public final void setConsentStatus(Context context, OnCompletionListener onCompletionListener) {
        m27899a(context);
        C7534a.m25189a().m25203a(context, onCompletionListener);
    }

    @Override // com.mbridge.msdk.MBridgeSDK
    public final boolean getConsentStatus(Context context) {
        m27899a(context);
        return C7534a.m25189a().m25209d();
    }

    @Override // com.mbridge.msdk.MBridgeSDK
    public final void preloadFrame(Map<String, Object> map) {
        C7536c.m25244a().m25250a(map, 1);
    }

    @Override // com.mbridge.msdk.MBridgeSDK
    public final Map<String, String> getMBConfigurationMap(String str, String str2) {
        return getMBConfigurationMap(str, str2, "");
    }

    @Override // com.mbridge.msdk.MBridgeSDK
    public final Map<String, String> getMBConfigurationMap(String str, String str2, boolean z) {
        return getMBConfigurationMap(str, str2, "");
    }

    @Override // com.mbridge.msdk.MBridgeSDK
    public final Map<String, String> getMBConfigurationMap(String str, String str2, String str3) {
        HashMap hashMap = new HashMap();
        hashMap.put(MBridgeConstans.ID_MBRIDGE_APPID, str);
        hashMap.put(MBridgeConstans.ID_MBRIDGE_APPKEY, str2);
        hashMap.put(MBridgeConstans.ID_MBRIDGE_WX_APPID, str3);
        hashMap.put(MBridgeConstans.ID_MBRIDGE_STARTUPCRASH, String.valueOf(1));
        return hashMap;
    }

    @Override // com.mbridge.msdk.MBridgeSDK
    public final Map<String, String> getMBConfigurationMap(String str, String str2, String str3, boolean z) {
        return getMBConfigurationMap(str, str2, "");
    }

    @Override // com.mbridge.msdk.MBridgeSDK
    public final void release() {
        if (this.f23078b == MBridgeSDK.PLUGIN_LOAD_STATUS.COMPLETED) {
            C7536c.m25244a().m25252b();
        }
        Context context = this.f23079c;
        if (context instanceof Application) {
            Application application = (Application) context;
            if (this.f23082f) {
                application.unregisterActivityLifecycleCallbacks(this.f23084h);
            }
        }
    }

    @Override // com.mbridge.msdk.MBridgeSDK
    public final void init(Map<String, String> map, Application application) {
        this.f23079c = application.getApplicationContext();
        f23077a = map;
        m27898a();
    }

    @Override // com.mbridge.msdk.MBridgeSDK
    public final void initAsync(Map<String, String> map, Application application) {
        this.f23079c = application.getApplicationContext();
        f23077a = map;
        m27898a();
    }

    @Override // com.mbridge.msdk.MBridgeSDK
    public final void init(Map<String, String> map, Context context) {
        this.f23079c = context.getApplicationContext();
        f23077a = map;
        m27898a();
    }

    @Override // com.mbridge.msdk.MBridgeSDK
    public final void initAsync(Map<String, String> map, Context context) {
        this.f23079c = context.getApplicationContext();
        f23077a = map;
        m27898a();
    }

    @Override // com.mbridge.msdk.MBridgeSDK
    public final void init(Map<String, String> map, Application application, SDKInitStatusListener sDKInitStatusListener) {
        this.f23079c = application;
        this.f23080d = sDKInitStatusListener;
        f23077a = map;
        m27898a();
    }

    @Override // com.mbridge.msdk.MBridgeSDK
    public final void initAsync(Map<String, String> map, Application application, SDKInitStatusListener sDKInitStatusListener) {
        this.f23079c = application;
        this.f23080d = sDKInitStatusListener;
        f23077a = map;
        m27898a();
    }

    @Override // com.mbridge.msdk.MBridgeSDK
    public final void init(Map<String, String> map, Context context, SDKInitStatusListener sDKInitStatusListener) {
        this.f23079c = context.getApplicationContext();
        this.f23080d = sDKInitStatusListener;
        f23077a = map;
        m27898a();
    }

    @Override // com.mbridge.msdk.MBridgeSDK
    public final void initAsync(Map<String, String> map, Context context, SDKInitStatusListener sDKInitStatusListener) {
        this.f23079c = context.getApplicationContext();
        this.f23080d = sDKInitStatusListener;
        f23077a = map;
        m27898a();
    }

    /* renamed from: a */
    private void m27899a(Context context) {
        if (C7535b.m25216d().m25238g() != null || context == null) {
            return;
        }
        C7535b.m25216d().m25229b(context);
    }

    @Override // com.mbridge.msdk.MBridgeSDK
    public final void updateDialogWeakActivity(WeakReference<Activity> weakReference) {
        C7535b.m25216d().m25225a(weakReference);
    }

    @Override // com.mbridge.msdk.MBridgeSDK
    public final void setAllowAcquireIds(boolean z) {
        C7534a.m25193a(z);
    }

    @Override // com.mbridge.msdk.MBridgeSDK
    public final void setDeveloperIds(DeveloperTransferIdInfo developerTransferIdInfo) {
        if (C7534a.m25199g() || developerTransferIdInfo == null || TextUtils.isEmpty(developerTransferIdInfo.getGaid())) {
            return;
        }
        C7748w.m26352a(developerTransferIdInfo.getGaid());
    }

    @Override // com.mbridge.msdk.MBridgeSDK
    public final void setAllowTransferIdsIfLimit(boolean z) {
        C7534a.m25195b(z);
    }
}
