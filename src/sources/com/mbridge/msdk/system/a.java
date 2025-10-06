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
import com.mbridge.msdk.foundation.controller.authoritycontroller.AuthorityInfoBean;
import com.mbridge.msdk.foundation.controller.authoritycontroller.CallBackForDeveloper;
import com.mbridge.msdk.foundation.controller.b;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.db.h;
import com.mbridge.msdk.foundation.download.MBDownloadConfig;
import com.mbridge.msdk.foundation.download.MBDownloadManager;
import com.mbridge.msdk.foundation.download.database.IDatabaseOpenHelper;
import com.mbridge.msdk.foundation.download.resource.ResourceConfig;
import com.mbridge.msdk.foundation.download.utils.ILogger;
import com.mbridge.msdk.foundation.same.net.g.d;
import com.mbridge.msdk.foundation.same.report.k;
import com.mbridge.msdk.foundation.same.report.l;
import com.mbridge.msdk.foundation.same.report.m;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.ac;
import com.mbridge.msdk.foundation.tools.q;
import com.mbridge.msdk.foundation.tools.w;
import com.mbridge.msdk.out.DeveloperTransferIdInfo;
import com.mbridge.msdk.out.OnCompletionListener;
import com.mbridge.msdk.out.SDKInitStatusListener;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: MBridgeSDKImpl.java */
/* loaded from: classes3.dex */
public final class a implements MBridgeSDK {

    /* renamed from: a, reason: collision with root package name */
    public static Map<String, String> f15866a;

    /* renamed from: c, reason: collision with root package name */
    private Context f15868c;

    /* renamed from: d, reason: collision with root package name */
    private SDKInitStatusListener f15869d;

    /* renamed from: g, reason: collision with root package name */
    private volatile AtomicBoolean f15872g;

    /* renamed from: b, reason: collision with root package name */
    private volatile MBridgeSDK.PLUGIN_LOAD_STATUS f15867b = MBridgeSDK.PLUGIN_LOAD_STATUS.INITIAL;

    /* renamed from: e, reason: collision with root package name */
    private boolean f15870e = false;

    /* renamed from: f, reason: collision with root package name */
    private boolean f15871f = false;

    /* renamed from: h, reason: collision with root package name */
    private final Application.ActivityLifecycleCallbacks f15873h = new Application.ActivityLifecycleCallbacks() { // from class: com.mbridge.msdk.system.a.1
        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPaused(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityCreated(Activity activity, Bundle bundle) {
            q.a().c();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStarted(Activity activity) {
            int e2 = b.d().e();
            if (e2 == 0) {
                com.mbridge.msdk.foundation.same.report.q.a("1");
            }
            b.d().b(e2 + 1);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityResumed(Activity activity) {
            b.d().a((Context) activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStopped(Activity activity) {
            int e2 = b.d().e();
            if (e2 == 1 || e2 == 0) {
                com.mbridge.msdk.foundation.same.report.q.a("2");
            }
            b.d().b(e2 - 1);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityDestroyed(Activity activity) {
            q.a().d();
            b.d().a(activity);
        }
    };

    @Override // com.mbridge.msdk.MBridgeSDK
    public final void setThirdPartyFeatures(Map<String, Object> map) {
    }

    @Override // com.mbridge.msdk.MBridgeSDK
    public final void showUserPrivateInfoTips(Context context, CallBackForDeveloper callBackForDeveloper) {
    }

    private void a() {
        boolean z;
        if (this.f15872g == null) {
            this.f15872g = new AtomicBoolean(false);
        }
        this.f15870e = false;
        try {
            if (this.f15872g.get()) {
                SDKInitStatusListener sDKInitStatusListener = this.f15869d;
                if (sDKInitStatusListener == null || this.f15870e) {
                    return;
                }
                try {
                    this.f15870e = true;
                    sDKInitStatusListener.onInitSuccess();
                    return;
                } catch (Exception e2) {
                    if (MBridgeConstans.DEBUG) {
                        aa.d("com.mbridge.msdk", e2.getMessage());
                        return;
                    }
                    return;
                }
            }
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                aa.d("com.mbridge.msdk", e3.getMessage());
            }
        }
        this.f15872g.set(true);
        try {
            c.a().a(f15866a, this.f15868c);
            this.f15867b = MBridgeSDK.PLUGIN_LOAD_STATUS.COMPLETED;
            d.a().c();
            m.a().c();
            HandlerThread handlerThread = new HandlerThread("mb_db_thread");
            handlerThread.start();
            Handler handler = new Handler(handlerThread.getLooper());
            MBDownloadConfig.Builder builder = new MBDownloadConfig.Builder();
            builder.setDatabaseHandler(handler);
            builder.setDatabaseOpenHelper(new IDatabaseOpenHelper() { // from class: com.mbridge.msdk.system.a.3
                @Override // com.mbridge.msdk.foundation.download.database.IDatabaseOpenHelper
                public final SQLiteDatabase getReadableDatabase() {
                    return h.a(b.d().g()).a();
                }

                @Override // com.mbridge.msdk.foundation.download.database.IDatabaseOpenHelper
                public final SQLiteDatabase getWritableDatabase() {
                    return h.a(b.d().g()).b();
                }
            });
            builder.setLogger(new ILogger() { // from class: com.mbridge.msdk.system.a.4
                @Override // com.mbridge.msdk.foundation.download.utils.ILogger
                public final void log(String str, String str2) {
                    aa.a(str, str2);
                }

                @Override // com.mbridge.msdk.foundation.download.utils.ILogger
                public final void log(String str, Exception exc) {
                    aa.a(str, exc.getMessage());
                }
            });
            MBDownloadManager.getInstance().initialize(b.d().g(), builder.build(), new ResourceConfig.Builder().setMaxStorageSpace(100L).setMaxStorageTime(259200000L).build());
            k.a().b();
            l.a().b();
            SDKInitStatusListener sDKInitStatusListener2 = this.f15869d;
            if (sDKInitStatusListener2 != null && !this.f15870e) {
                this.f15870e = true;
                sDKInitStatusListener2.onInitSuccess();
            }
            try {
                q.a().a(this.f15868c.getApplicationContext());
            } catch (Exception e4) {
                aa.b("com.mbridge.msdk", "INIT", e4);
            }
            Context context = this.f15868c;
            if (context instanceof Application) {
                Application application = (Application) context;
                try {
                } catch (Exception e5) {
                    aa.d("com.mbridge.msdk", e5.getMessage());
                }
                if (ac.a().a("c_r_a_l_c", 0) != 0) {
                    z = false;
                    if (application != null && z) {
                        application.registerActivityLifecycleCallbacks(this.f15873h);
                        this.f15871f = true;
                    }
                }
                z = true;
                if (application != null) {
                    application.registerActivityLifecycleCallbacks(this.f15873h);
                    this.f15871f = true;
                }
            }
            this.f15872g.set(true);
        } catch (Exception e6) {
            if (MBridgeConstans.DEBUG) {
                aa.b("com.mbridge.msdk", "INIT FAIL", e6);
                e6.printStackTrace();
            }
            if (this.f15872g != null) {
                this.f15872g.set(false);
            }
            SDKInitStatusListener sDKInitStatusListener3 = this.f15869d;
            if (sDKInitStatusListener3 != null && !this.f15870e) {
                this.f15870e = true;
                sDKInitStatusListener3.onInitFail(e6.getMessage());
            }
        }
        try {
            com.mbridge.msdk.foundation.same.f.b.b().execute(new Runnable() { // from class: com.mbridge.msdk.system.a.2
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        com.mbridge.msdk.f.b.a();
                    } catch (Exception e7) {
                        aa.d("com.mbridge.msdk", e7.getMessage());
                    }
                }
            });
            HashMap hashMap = new HashMap();
            if (this.f15872g != null) {
                String str = "1";
                hashMap.put("status", this.f15872g.get() ? "1" : "2");
                hashMap.put("is_allow_crash", b.d().f().a() ? "1" : "2");
                if (!b.d().f().b()) {
                    str = "2";
                }
                hashMap.put("is_allow_anr", str);
            }
            m.a().b("m_init_sdk", "InitSDK", "", "", hashMap);
        } catch (Throwable th) {
            aa.d("com.mbridge.msdk", th.getMessage());
        }
    }

    @Override // com.mbridge.msdk.MBridgeSDK
    public final MBridgeSDK.PLUGIN_LOAD_STATUS getStatus() {
        return this.f15867b;
    }

    @Override // com.mbridge.msdk.MBridgeSDK
    public final void preload(Map<String, Object> map) {
        if (this.f15867b == MBridgeSDK.PLUGIN_LOAD_STATUS.COMPLETED) {
            c.a().a(map, 0);
        }
    }

    @Override // com.mbridge.msdk.MBridgeSDK
    public final void setUserPrivateInfoType(Context context, String str, int i2) {
        a(context);
        com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a(str, i2);
    }

    @Override // com.mbridge.msdk.MBridgeSDK
    public final void setDoNotTrackStatus(boolean z) {
        com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().b(z ? 1 : 0);
    }

    @Override // com.mbridge.msdk.MBridgeSDK
    public final void setCoppaStatus(Context context, boolean z) {
        a(context);
        com.mbridge.msdk.foundation.controller.authoritycontroller.a.a();
        com.mbridge.msdk.foundation.a.a.a.a().a(MBridgeConstans.AUTHORITY_COPPA, z ? 1 : 2);
    }

    @Override // com.mbridge.msdk.MBridgeSDK
    public final void setDoNotTrackStatus(Context context, boolean z) {
        a(context);
        com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().b(z ? 1 : 0);
    }

    @Override // com.mbridge.msdk.MBridgeSDK
    public final AuthorityInfoBean userPrivateInfo(Context context) {
        a(context);
        return com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().b();
    }

    @Override // com.mbridge.msdk.MBridgeSDK
    public final void setConsentStatus(Context context, int i2) {
        a(context);
        com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a(i2);
    }

    @Override // com.mbridge.msdk.MBridgeSDK
    public final void setConsentStatus(Context context) {
        a(context);
        com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a(context, (OnCompletionListener) null);
    }

    @Override // com.mbridge.msdk.MBridgeSDK
    public final void setConsentStatus(Context context, OnCompletionListener onCompletionListener) {
        a(context);
        com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a(context, onCompletionListener);
    }

    @Override // com.mbridge.msdk.MBridgeSDK
    public final boolean getConsentStatus(Context context) {
        a(context);
        return com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().d();
    }

    @Override // com.mbridge.msdk.MBridgeSDK
    public final void preloadFrame(Map<String, Object> map) {
        c.a().a(map, 1);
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
        if (this.f15867b == MBridgeSDK.PLUGIN_LOAD_STATUS.COMPLETED) {
            c.a().b();
        }
        Context context = this.f15868c;
        if (context instanceof Application) {
            Application application = (Application) context;
            if (this.f15871f) {
                application.unregisterActivityLifecycleCallbacks(this.f15873h);
            }
        }
    }

    @Override // com.mbridge.msdk.MBridgeSDK
    public final void init(Map<String, String> map, Application application) {
        this.f15868c = application.getApplicationContext();
        f15866a = map;
        a();
    }

    @Override // com.mbridge.msdk.MBridgeSDK
    public final void initAsync(Map<String, String> map, Application application) {
        this.f15868c = application.getApplicationContext();
        f15866a = map;
        a();
    }

    @Override // com.mbridge.msdk.MBridgeSDK
    public final void init(Map<String, String> map, Context context) {
        this.f15868c = context.getApplicationContext();
        f15866a = map;
        a();
    }

    @Override // com.mbridge.msdk.MBridgeSDK
    public final void initAsync(Map<String, String> map, Context context) {
        this.f15868c = context.getApplicationContext();
        f15866a = map;
        a();
    }

    @Override // com.mbridge.msdk.MBridgeSDK
    public final void init(Map<String, String> map, Application application, SDKInitStatusListener sDKInitStatusListener) {
        this.f15868c = application;
        this.f15869d = sDKInitStatusListener;
        f15866a = map;
        a();
    }

    @Override // com.mbridge.msdk.MBridgeSDK
    public final void initAsync(Map<String, String> map, Application application, SDKInitStatusListener sDKInitStatusListener) {
        this.f15868c = application;
        this.f15869d = sDKInitStatusListener;
        f15866a = map;
        a();
    }

    @Override // com.mbridge.msdk.MBridgeSDK
    public final void init(Map<String, String> map, Context context, SDKInitStatusListener sDKInitStatusListener) {
        this.f15868c = context.getApplicationContext();
        this.f15869d = sDKInitStatusListener;
        f15866a = map;
        a();
    }

    @Override // com.mbridge.msdk.MBridgeSDK
    public final void initAsync(Map<String, String> map, Context context, SDKInitStatusListener sDKInitStatusListener) {
        this.f15868c = context.getApplicationContext();
        this.f15869d = sDKInitStatusListener;
        f15866a = map;
        a();
    }

    private void a(Context context) {
        if (b.d().g() != null || context == null) {
            return;
        }
        b.d().b(context);
    }

    @Override // com.mbridge.msdk.MBridgeSDK
    public final void updateDialogWeakActivity(WeakReference<Activity> weakReference) {
        b.d().a(weakReference);
    }

    @Override // com.mbridge.msdk.MBridgeSDK
    public final void setAllowAcquireIds(boolean z) {
        com.mbridge.msdk.foundation.controller.authoritycontroller.a.a(z);
    }

    @Override // com.mbridge.msdk.MBridgeSDK
    public final void setDeveloperIds(DeveloperTransferIdInfo developerTransferIdInfo) {
        if (com.mbridge.msdk.foundation.controller.authoritycontroller.a.g() || developerTransferIdInfo == null || TextUtils.isEmpty(developerTransferIdInfo.getGaid())) {
            return;
        }
        w.a(developerTransferIdInfo.getGaid());
    }

    @Override // com.mbridge.msdk.MBridgeSDK
    public final void setAllowTransferIdsIfLimit(boolean z) {
        com.mbridge.msdk.foundation.controller.authoritycontroller.a.b(z);
    }
}
