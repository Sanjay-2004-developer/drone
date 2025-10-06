package com.bytedance.sdk.openadsdk.api.init;

import android.app.Application;
import android.content.Context;
import android.content.MutableContextWrapper;
import android.content.pm.PackageManager;
import android.content.pm.ShortcutManager;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.webkit.WebView;
import com.bykv.p106vk.openvk.component.video.api.C1924c;
import com.bykv.p106vk.openvk.component.video.api.p126f.C1935c;
import com.bykv.p106vk.openvk.component.video.p107a.C1873a;
import com.bytedance.sdk.component.C2312b;
import com.bytedance.sdk.component.adexpress.p160a.p161a.C2135a;
import com.bytedance.sdk.component.adexpress.p160a.p162b.C2142d;
import com.bytedance.sdk.component.p206f.p209c.C2488a;
import com.bytedance.sdk.component.p211g.AbstractRunnableC2513h;
import com.bytedance.sdk.component.p211g.C2511f;
import com.bytedance.sdk.component.p211g.InterfaceC2515j;
import com.bytedance.sdk.component.p211g.ThreadFactoryC2514i;
import com.bytedance.sdk.component.utils.C2524h;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.component.utils.C2535s;
import com.bytedance.sdk.component.widget.PangleWebView;
import com.bytedance.sdk.component.widget.SSWebView;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.InitConfig;
import com.bytedance.sdk.openadsdk.api.factory.IADTypeLoaderFactory;
import com.bytedance.sdk.openadsdk.api.factory.ISDKTypeFactory;
import com.bytedance.sdk.openadsdk.api.factory.SDKTypeConfig;
import com.bytedance.sdk.openadsdk.core.C2922h;
import com.bytedance.sdk.openadsdk.core.C2926l;
import com.bytedance.sdk.openadsdk.core.C2927m;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.core.C3008v;
import com.bytedance.sdk.openadsdk.core.InterfaceC2925k;
import com.bytedance.sdk.openadsdk.core.nativeexpress.C2978j;
import com.bytedance.sdk.openadsdk.core.p244e.C2894c;
import com.bytedance.sdk.openadsdk.core.settings.C2992c;
import com.bytedance.sdk.openadsdk.core.settings.C3000k;
import com.bytedance.sdk.openadsdk.core.settings.C3004o;
import com.bytedance.sdk.openadsdk.core.settings.InterfaceC2994e;
import com.bytedance.sdk.openadsdk.multipro.C3136b;
import com.bytedance.sdk.openadsdk.multipro.C3138c;
import com.bytedance.sdk.openadsdk.multipro.aidl.C3122a;
import com.bytedance.sdk.openadsdk.multipro.aidl.InterfaceC3130b;
import com.bytedance.sdk.openadsdk.p221b.C2703c;
import com.bytedance.sdk.openadsdk.p221b.p222a.C2687a;
import com.bytedance.sdk.openadsdk.p221b.p222a.C2690d;
import com.bytedance.sdk.openadsdk.p221b.p222a.C2692f;
import com.bytedance.sdk.openadsdk.p228c.C2738a;
import com.bytedance.sdk.openadsdk.p257d.C3050b;
import com.bytedance.sdk.openadsdk.p259f.C3064a;
import com.bytedance.sdk.openadsdk.p264j.C3095b;
import com.bytedance.sdk.openadsdk.p264j.InterfaceC3091a;
import com.bytedance.sdk.openadsdk.p264j.p265a.C3093b;
import com.bytedance.sdk.openadsdk.p264j.p265a.InterfaceC3092a;
import com.bytedance.sdk.openadsdk.p264j.p266b.C3096a;
import com.bytedance.sdk.openadsdk.p268k.C3105c;
import com.bytedance.sdk.openadsdk.p271m.C3116a;
import com.bytedance.sdk.openadsdk.p278n.p279a.C3153g;
import com.bytedance.sdk.openadsdk.utils.C3162aa;
import com.bytedance.sdk.openadsdk.utils.C3164ac;
import com.bytedance.sdk.openadsdk.utils.C3174i;
import com.bytedance.sdk.openadsdk.utils.C3176k;
import com.bytedance.sdk.openadsdk.utils.C3179n;
import com.bytedance.sdk.openadsdk.utils.C3185t;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.com.bytedance.overseas.sdk.p280a.C3193b;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.Iterator;
import java.util.concurrent.ThreadPoolExecutor;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class PAGSdk {
    public static final int INIT_LOCAL_FAIL_CODE = 4000;

    /* renamed from: a */
    private static long f9268a;

    public interface PAGInitCallback {
        void fail(int i2, String str);

        void success();
    }

    static {
        C2312b.a.m12302a(C3162aa.m18260d());
        C3162aa.m18251a(new AbstractRunnableC2513h("tt_init_memory_data") { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.1
            @Override // java.lang.Runnable
            public void run() {
                PAGInitHelper.initMemoryData();
            }
        });
        C2926l.m15959a(System.currentTimeMillis());
        C2926l.m15960b();
        SSWebView.setWebViewProvider(new SSWebView.InterfaceC2545c() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.2
            @Override // com.bytedance.sdk.component.widget.SSWebView.InterfaceC2545c
            public WebView createWebView(Context context, AttributeSet attributeSet, int i2) {
                if (!(context instanceof MutableContextWrapper)) {
                    context = context.getApplicationContext();
                }
                try {
                    return i2 == 0 ? new PangleWebView(context, attributeSet) : new PangleWebView(context, attributeSet, i2);
                } catch (Exception unused) {
                    return i2 == 0 ? new PangleWebView(context, attributeSet) : new PangleWebView(context, attributeSet, i2);
                }
            }
        });
        f9268a = 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m14003b(final Context context, final InitConfig initConfig, PAGInitCallback pAGInitCallback) {
        Context applicationContext;
        f9268a = SystemClock.elapsedRealtime();
        C2985o.m16724a(context);
        if (pAGInitCallback != null) {
            synchronized (PAGInitHelper.CALLBACK_LIST) {
                if (!PAGInitHelper.CALLBACK_LIST.contains(pAGInitCallback)) {
                    PAGInitHelper.CALLBACK_LIST.add(pAGInitCallback);
                    if (C2926l.m15962d() == 3) {
                        return;
                    }
                }
            }
        }
        if (isInitSuccess()) {
            m14008d();
            return;
        }
        C2926l.m15958a(3);
        if (context == null) {
            m14001b(4000, "Context is null, please check. ");
            return;
        }
        if (!(context instanceof Application) && (applicationContext = context.getApplicationContext()) != null) {
            context = applicationContext;
        }
        if (initConfig == null) {
            m14001b(4000, "PAGConfig is null, please check.");
            return;
        }
        m14009d(context, initConfig);
        ApmHelper.initApm(context, initConfig);
        try {
            C2922h.m15897a(new InterfaceC2925k() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.3
                public void success() {
                    PAGSdk.m14008d();
                }

                @Override // com.bytedance.sdk.openadsdk.core.InterfaceC2925k
                public void fail(int i2, String str) {
                    PAGSdk.m14001b(i2, str);
                }
            });
            try {
                C2535s.m13523a(C2985o.m16723a(), "tt_ad_logo_txt");
                if (C2535s.m13529d(context, "tt_ad_logo") == 0) {
                    m13998a(initConfig, pAGInitCallback);
                    return;
                }
                if (isInitSuccess()) {
                    if (pAGInitCallback != null) {
                        m14008d();
                        return;
                    }
                    return;
                }
                final C2738a c2738a = new C2738a();
                SDKTypeConfig.setSdkTypeFactory(new ISDKTypeFactory() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.4
                    @Override // com.bytedance.sdk.openadsdk.api.factory.ISDKTypeFactory
                    public IADTypeLoaderFactory createADTypeLoaderFactory(String str) {
                        return C2738a.this;
                    }
                });
                if (!initConfig.isSupportMultiProcess()) {
                    m14002b(context, initConfig);
                } else {
                    C3122a.m18038a().m18046a(new InterfaceC3130b() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.5
                        @Override // com.bytedance.sdk.openadsdk.multipro.aidl.InterfaceC3130b
                        public void onServiceConnected() {
                            C2926l.m15960b().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.5.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    PAGSdk.m14002b(context, initConfig);
                                }
                            });
                        }
                    });
                    C3122a.m18038a().m18048c();
                }
            } catch (Throwable unused) {
                m13998a(initConfig, pAGInitCallback);
            }
        } catch (Throwable unused2) {
            m14001b(4000, "Internal Error, setting exception. ");
        }
    }

    /* renamed from: a */
    private static void m13998a(InitConfig initConfig, PAGInitCallback pAGInitCallback) {
        C2926l.m15958a(2);
        if (pAGInitCallback != null) {
            if (initConfig instanceof PAGConfig) {
                m14001b(4000, "resources not found, if you use aab please call PAGConfig.setPackageName");
            } else {
                m14001b(4000, "resources not found, if you use aab please call TTAdConfig.setPackageName");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m14002b(Context context, InitConfig initConfig) {
        long j2;
        try {
        } catch (Throwable th) {
            C2528l.m13482c("TTAD.PAGSdk", "init Pangle throwable " + th.getMessage());
            C2528l.m13490e("TTAD.PAGSdk", th.getMessage());
            long elapsedRealtime = SystemClock.elapsedRealtime() - f9268a;
            m14001b(4000, th.getMessage());
            j2 = elapsedRealtime;
        }
        if (isInitSuccess()) {
            m14008d();
            return;
        }
        m14010e(context, initConfig);
        C3004o.m16961aj().mo16918u();
        j2 = SystemClock.elapsedRealtime() - f9268a;
        m14008d();
        m14011f(context, initConfig);
        long elapsedRealtime2 = SystemClock.elapsedRealtime() - f9268a;
        m13997a(context, isInitSuccess(), initConfig, elapsedRealtime2, j2);
        C2528l.m13479b("TTAD.PAGSdk", "init Pangle exec init sdk sdkInitTime=", Long.valueOf(j2), " duration=", Long.valueOf(elapsedRealtime2));
    }

    /* renamed from: c */
    private static void m14006c(Context context, InitConfig initConfig) {
        C2926l.f11195a = true;
        C3008v.m17001a().mo16985a(initConfig.getAppId()).mo16989b(initConfig.getCoppa()).mo16992c(initConfig.getGdpr()).mo16994d(initConfig.getCcpa()).mo16999f(initConfig.getAppIconId()).mo16984a(initConfig.getTitleBarTheme()).mo16986a(initConfig.isUseTextureView());
        C2922h.m15910w();
        if (initConfig instanceof PAGConfig) {
            C3008v.m17001a().mo16996e(((PAGConfig) initConfig).getDebugLog() ? 1 : 0);
        }
        try {
            if (m14004b(initConfig)) {
                C2528l.m13475b();
                C3008v.m17001a().mo16983a();
                C3176k.m18431a();
                C1935c.m10687a();
            }
        } catch (Throwable unused) {
        }
        C2524h.m13459a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static boolean m14004b(InitConfig initConfig) {
        return ((PAGConfig) initConfig).getDebugLog();
    }

    /* renamed from: d */
    private static void m14009d(Context context, InitConfig initConfig) {
        if (!TextUtils.isEmpty(initConfig.getPackageName())) {
            C2535s.m13525a(initConfig.getPackageName());
        } else {
            C2535s.m13525a((String) null);
        }
        C2985o.m16724a(context);
        if (initConfig.isSupportMultiProcess()) {
            C3136b.m18069a();
        } else {
            C3136b.m18070b();
        }
        C2978j.m16687a();
    }

    /* renamed from: e */
    private static void m14010e(Context context, InitConfig initConfig) {
        if (C3000k.m16932a()) {
            C2511f.m13404c(-1);
            C2511f.m13392a(new InterfaceC2515j() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.6
                @Override // com.bytedance.sdk.component.p211g.InterfaceC2515j
                public ThreadFactoryC2514i createThreadFactory(int i2, String str) {
                    return new ThreadFactoryC2514i(i2, str) { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.6.1
                        @Override // com.bytedance.sdk.component.p211g.ThreadFactoryC2514i, java.util.concurrent.ThreadFactory
                        public Thread newThread(Runnable runnable) {
                            int mo16874ah = C3004o.m16961aj().mo16874ah();
                            if (mo16874ah >= -524288 && mo16874ah < 0) {
                                Thread thread = new Thread(this.f8701a, runnable, this.f8702b, mo16874ah);
                                if (thread.isDaemon()) {
                                    thread.setDaemon(false);
                                }
                                if (this.f8703c > 10 || this.f8703c < 1) {
                                    this.f8703c = 5;
                                }
                                thread.setPriority(this.f8703c);
                                return thread;
                            }
                            return super.newThread(runnable);
                        }
                    };
                }
            });
            C3138c.m18082a(context);
            ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) C3162aa.m18260d();
            C2488a.m13274a(threadPoolExecutor);
            C3050b.m17630a(threadPoolExecutor);
            C2926l.f11196b.set(true);
            try {
                C2135a.m11206a().m11210a(new C3064a());
            } catch (Exception e2) {
                C2528l.m13490e("TTAD.PAGSdk", e2.getMessage());
            }
            m14007c(initConfig);
            m14006c(context, initConfig);
            C1935c.m10689a("PangleSDK-5603");
            C2528l.m13469a("PangleSDK-5603");
            C1924c.m10525a(context, null);
            C1924c.m10524a(2);
            C1924c.m10527a(initConfig.isSupportMultiProcess());
            C1924c.m10526a(C3105c.m17819a().m17824b().m13209e());
            if (Build.VERSION.SDK_INT < 23) {
                C1873a.m10107a(context);
            }
        }
    }

    /* renamed from: f */
    private static void m14011f(final Context context, final InitConfig initConfig) {
        SystemClock.elapsedRealtime();
        C3162aa.m18251a(new AbstractRunnableC2513h("init_sync") { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.7
            @Override // java.lang.Runnable
            public void run() {
                new C3174i();
                C2142d.m11272a(C3179n.m18441a() * 10);
                C2690d.m14168a(context, initConfig.isSupportMultiProcess());
                C2927m.m15965a().m15967b();
                C2894c.m15650a();
                C3116a.m18026a(new C3116a.a() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.7.1
                    public void onGdprChanged(int i2) {
                        PAGConfig.setGDPRConsent(i2);
                    }
                });
                C3185t.m18478u();
                C3004o.f11929a = C3004o.m16972c(context);
                C3153g.m18185b();
                C1873a.m10109a(C2985o.m16727d().mo16869ac());
                C1873a.m10108a(CacheDirFactory.getICacheDir(0));
                InterfaceC2994e m16727d = C2985o.m16727d();
                if (!m16727d.mo16854V()) {
                    synchronized (m16727d) {
                        if (!m16727d.mo16854V()) {
                            m16727d.mo16877b();
                            m16727d.mo16836D();
                        }
                    }
                }
                DeviceUtils.m18217i();
                PAGInitHelper.maybeAsyncInitTask(context);
                PAGSdk.getBiddingToken();
                C2511f.m13398a(true);
                C2511f.m13394a(new C3096a());
                DeviceUtils.m18218i(context);
                DeviceUtils.m18220j(context);
                C3193b.m18507a(context);
                C2687a.m14125b();
                C2692f.m14181a();
                C2992c.m16816a();
                C3095b.m17792c();
                C3164ac.m18332m(context);
                C2703c.m14199a();
                PAGSdk.m14005c();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static void m14005c() {
        ShortcutManager shortcutManager;
        if (Build.VERSION.SDK_INT >= 26) {
            try {
                Context m16723a = C2985o.m16723a();
                if (m16723a == null || (shortcutManager = (ShortcutManager) m16723a.getSystemService(ShortcutManager.class)) == null) {
                    return;
                }
                C2922h.m15900b().m15914a(shortcutManager.isRequestPinShortcutSupported());
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: c */
    private static void m14007c(InitConfig initConfig) {
        if (!TextUtils.isEmpty(initConfig.getData())) {
            C2922h.m15900b().m15917b(initConfig.getData());
        }
        C2922h.m15900b().m15926d(m14004b(initConfig));
    }

    /* renamed from: a */
    private static void m13997a(final Context context, final boolean z, final InitConfig initConfig, final long j2, final long j3) {
        C3095b.m17787a();
        C3095b.m17790a("pangle_sdk_init", false, new InterfaceC3091a() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.8
            @Override // com.bytedance.sdk.openadsdk.p264j.InterfaceC3091a
            public InterfaceC3092a getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                try {
                    boolean m15922c = C2922h.m15900b().m15922c();
                    jSONObject.put(IronSourceConstants.EVENTS_DURATION, j2);
                    jSONObject.put("sdk_init_time", j3);
                    jSONObject.put("is_async", true);
                    jSONObject.put("is_multi_process", initConfig.isSupportMultiProcess());
                    jSONObject.put("is_debug", PAGSdk.m14004b(initConfig));
                    jSONObject.put("is_use_texture_view", initConfig.isUseTextureView());
                    jSONObject.put("is_activate_init", m15922c);
                    jSONObject.put("minSdkVersion", C3164ac.m18326k(context));
                    jSONObject.put("targetSdkVersion", C3164ac.m18323j(context));
                    jSONObject.put("apm_is_init", ApmHelper.isIsInit());
                    jSONObject.put("is_success", z);
                    C2922h.m15900b().m15918b(false);
                } catch (Exception e2) {
                    C2528l.m13483c("TTAD.PAGSdk", "run: ", e2);
                }
                return C3093b.m17751b().m17755a("pangle_sdk_init").m17757b(jSONObject.toString());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static void m14008d() {
        C2926l.m15958a(1);
        try {
            synchronized (PAGInitHelper.CALLBACK_LIST) {
                Iterator<PAGInitCallback> it = PAGInitHelper.CALLBACK_LIST.iterator();
                while (it.hasNext()) {
                    PAGInitCallback next = it.next();
                    if (next != null) {
                        it.remove();
                        next.success();
                    }
                }
            }
        } catch (Throwable th) {
            C2528l.m13485d(th.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m14001b(int i2, String str) {
        C2926l.m15958a(2);
        try {
            synchronized (PAGInitHelper.CALLBACK_LIST) {
                Iterator<PAGInitCallback> it = PAGInitHelper.CALLBACK_LIST.iterator();
                while (it.hasNext()) {
                    PAGInitCallback next = it.next();
                    if (next != null) {
                        it.remove();
                        next.fail(i2, str);
                    }
                }
            }
        } catch (Throwable th) {
            C2528l.m13485d(th.getMessage());
        }
    }

    public static void init(final Context context, final PAGConfig pAGConfig, final PAGInitCallback pAGInitCallback) {
        C2926l.m15960b().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.9
            @Override // java.lang.Runnable
            public void run() {
                PAGSdk.m14003b(context, pAGConfig, pAGInitCallback);
            }
        });
    }

    public static boolean isInitSuccess() {
        return C2926l.m15962d() == 1;
    }

    public static String getSDKVersion() {
        return C3008v.m17001a() != null ? C3008v.m17001a().mo16995d() : "";
    }

    public static String getBiddingToken(Context context, String str) {
        C2985o.m16724a(context);
        return getBiddingToken(str);
    }

    public static void getBiddingToken(final BiddingTokenCallback biddingTokenCallback) {
        if (biddingTokenCallback == null) {
            return;
        }
        C3162aa.m18252a(new AbstractRunnableC2513h("getBiddingToken") { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.10
            @Override // java.lang.Runnable
            public void run() {
                biddingTokenCallback.onBiddingTokenCollected(PAGSdk.getBiddingToken());
            }
        }, 10);
    }

    public static void getBiddingToken(final String str, final BiddingTokenCallback biddingTokenCallback) {
        if (biddingTokenCallback == null) {
            return;
        }
        C3162aa.m18252a(new AbstractRunnableC2513h("getBiddingToken") { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.11
            @Override // java.lang.Runnable
            public void run() {
                biddingTokenCallback.onBiddingTokenCollected(PAGSdk.getBiddingToken(str));
            }
        }, 10);
    }

    public static String getBiddingToken(String str) {
        return (C2985o.m16723a() == null || C3008v.m17001a() == null) ? "" : C3008v.m17001a().mo16993c(str);
    }

    public static String getBiddingToken(Context context) {
        C2985o.m16724a(context);
        return getBiddingToken();
    }

    public static String getBiddingToken() {
        return (C2985o.m16723a() == null || C3008v.m17001a() == null) ? "" : C3008v.m17001a().mo16997e();
    }

    public static boolean onlyVerityPlayable(String str, int i2, String str2, String str3, String str4) {
        if (C3008v.m17001a() != null) {
            return C3008v.m17001a().mo16987a(str, i2, str2, str3, str4);
        }
        return false;
    }

    public static String getApplicationName(Context context) {
        try {
            PackageManager packageManager = context.getApplicationContext().getPackageManager();
            return (String) packageManager.getApplicationLabel(packageManager.getApplicationInfo(context.getPackageName(), 128));
        } catch (PackageManager.NameNotFoundException unused) {
            return "";
        }
    }

    public static void closeMultiWebViewFileLock() {
        C3138c.m18081a();
    }

    public static void addPAGInitCallback(PAGInitCallback pAGInitCallback) {
        if (pAGInitCallback != null && C2926l.m15962d() == 0) {
            PAGInitHelper.CALLBACK_LIST.add(pAGInitCallback);
        }
    }

    public static void setAabPackageName(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C2535s.m13525a(str);
    }

    public static void setAdRevenue(JSONObject jSONObject) {
        if (jSONObject != null && C2985o.m16727d().mo16911r() && isInitSuccess()) {
            C3095b.m17787a().m17800a(jSONObject);
        }
    }
}
