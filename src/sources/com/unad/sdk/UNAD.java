package com.unad.sdk;

import android.content.Context;
import android.os.Handler;
import android.util.Log;
import com.amazon.device.ads.AdRegistration;
import com.bytedance.sdk.openadsdk.api.init.PAGConfig;
import com.bytedance.sdk.openadsdk.api.init.PAGSdk;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.initialization.InitializationStatus;
import com.google.android.gms.ads.initialization.OnInitializationCompleteListener;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.metadata.C7069a;
import com.unad.sdk.dto.AdError;
import com.unad.sdk.tool.AdInfoListener;
import com.unad.sdk.util.ClassUtils;
import com.unad.sdk.util.IPSharedPreferencesUtil;
import sg.bigo.ads.BigoAdSdk;
import sg.bigo.ads.ConsentOptions;
import sg.bigo.ads.api.AdConfig;

/* loaded from: classes4.dex */
public class UNAD {
    protected static final String ADGOTAG = "UNAD_SDK";
    protected static final String AMAZON = "amazon";
    protected static final String BIGO = "bigo";
    protected static final String BIGO_IS = "bigo_is";
    protected static final String GOOGLE = "google";
    protected static final String IRONSOURCE = "ironsource";
    protected static final String IRONSOURCE_IS = "ironsource_is";
    private static boolean ISINITSUCCESS = false;
    public static boolean ISOPENTAG = true;
    protected static final String MAX = "max";
    protected static final String MINTEGRAL = "mintegral";
    protected static final String PANGLE = "pangle";
    protected static final String PANGLE_IS = "pangle_is";
    protected static final String UNAD_BIGO = "unad_bigo";
    protected static final String UNAD_PANGLE = "unad_pangle";
    public static final String VERSION = "2.6.7";
    protected static boolean isOpenLogsBoolean = false;
    protected static String serviceId;
    private static final Handler mHandler = new Handler();
    private static boolean unadconfigurationError = false;
    protected static String APPID = "";
    protected static boolean MOPUB_INIT_BOOLEAN = false;
    protected static boolean PANGLE_INIT_BOOLEAN = false;
    protected static boolean BIGO_INIT_BOOLEAN = false;
    private static boolean isCallBack = false;
    private static int GDPR = 1;
    private static int CCPA = 1;
    private static int coppa = 0;
    private static int appLogo = 0;

    public interface InitCallback {
        void onError(AdError adError);

        void onSuccess();
    }

    /* renamed from: com.unad.sdk.UNAD$a */
    class C8639a extends AdInfoListener {

        /* renamed from: a */
        final /* synthetic */ Context f24779a;

        /* renamed from: b */
        final /* synthetic */ InitCallback f24780b;

        /* renamed from: c */
        final /* synthetic */ IPSharedPreferencesUtil f24781c;

        /* renamed from: d */
        final /* synthetic */ String f24782d;

        /* renamed from: com.unad.sdk.UNAD$a$a */
        class a implements OnInitializationCompleteListener {
            a() {
            }

            @Override // com.google.android.gms.ads.initialization.OnInitializationCompleteListener
            public void onInitializationComplete(InitializationStatus initializationStatus) {
                InitCallback initCallback;
                if (!UNAD.isCallBack && (initCallback = C8639a.this.f24780b) != null) {
                    UNAD.isCallBack = true;
                    initCallback.onSuccess();
                }
                UNAD.ISINITSUCCESS = true;
            }
        }

        /* renamed from: com.unad.sdk.UNAD$a$b */
        class b implements BigoAdSdk.InitListener {
            b() {
            }

            @Override // sg.bigo.ads.BigoAdSdk.InitListener
            public void onInitialized() {
                InitCallback initCallback;
                UNAD.ISINITSUCCESS = true;
                UNAD.BIGO_INIT_BOOLEAN = true;
                if (UNAD.isCallBack || (initCallback = C8639a.this.f24780b) == null) {
                    return;
                }
                UNAD.isCallBack = true;
                initCallback.onSuccess();
            }
        }

        /* renamed from: com.unad.sdk.UNAD$a$c */
        class c implements PAGSdk.PAGInitCallback {
            c() {
            }

            @Override // com.bytedance.sdk.openadsdk.api.init.PAGSdk.PAGInitCallback
            public void fail(int i2, String str) {
            }

            @Override // com.bytedance.sdk.openadsdk.api.init.PAGSdk.PAGInitCallback
            public void success() {
                InitCallback initCallback;
                UNAD.ISINITSUCCESS = true;
                UNAD.PANGLE_INIT_BOOLEAN = true;
                if (UNAD.isCallBack || (initCallback = C8639a.this.f24780b) == null) {
                    return;
                }
                UNAD.isCallBack = true;
                initCallback.onSuccess();
            }
        }

        /* renamed from: com.unad.sdk.UNAD$a$d */
        class d implements Runnable {
            d() {
            }

            @Override // java.lang.Runnable
            public void run() {
                InitCallback initCallback;
                C8707f.m29216a(C8639a.this.f24779a);
                UNAD.ISINITSUCCESS = true;
                if (UNAD.isCallBack || (initCallback = C8639a.this.f24780b) == null) {
                    return;
                }
                UNAD.isCallBack = true;
                initCallback.onSuccess();
            }
        }

        C8639a(Context context, InitCallback initCallback, IPSharedPreferencesUtil iPSharedPreferencesUtil, String str) {
            this.f24779a = context;
            this.f24780b = initCallback;
            this.f24781c = iPSharedPreferencesUtil;
            this.f24782d = str;
        }

        @Override // com.unad.sdk.tool.AdInfoListener
        public void error(String str, String str2) {
            if ("99999".equals(str)) {
                str2 = str2 + ",init configuration error";
            }
            InitCallback initCallback = this.f24780b;
            if (initCallback != null) {
                initCallback.onError(new AdError(str, str2));
            }
            C8703b.m29192a().m29202b(this.f24779a, str2 + "");
            UNAD.ISINITSUCCESS = false;
            UNAD.unadconfigurationError = true;
        }

        @Override // com.unad.sdk.tool.AdInfoListener
        public void onAdLoadOk() {
            try {
                AdInfo adInfo = C8701a.f24967b;
                if (adInfo != null) {
                    UNAD.isOpenLogsBoolean = adInfo.isOpenLogs();
                }
                MobileAds.initialize(this.f24779a, new a());
                AdInfo adInfo2 = C8701a.f24967b;
                if (adInfo2 != null && adInfo2.getBigo() != null && C8701a.f24967b.getBigo().length() > 0) {
                    BigoAdSdk.setUserConsent(this.f24779a, ConsentOptions.GDPR, UNAD.GDPR == 1);
                    int i2 = UNAD.CCPA;
                    if (i2 != -1 && i2 != 1) {
                        BigoAdSdk.setUserConsent(this.f24779a, ConsentOptions.CCPA, false);
                        BigoAdSdk.initialize(this.f24779a, new AdConfig.Builder().setAppId(C8701a.f24967b.getBigo()).setDebug(false).build(), new b());
                    }
                    BigoAdSdk.setUserConsent(this.f24779a, ConsentOptions.CCPA, true);
                    BigoAdSdk.initialize(this.f24779a, new AdConfig.Builder().setAppId(C8701a.f24967b.getBigo()).setDebug(false).build(), new b());
                }
                AdInfo adInfo3 = C8701a.f24967b;
                if (adInfo3 != null && adInfo3.getAmazon() != null && C8701a.f24967b.getAmazon().length() > 0) {
                    AdRegistration.getInstance(C8701a.f24967b.getAmazon(), this.f24779a);
                    AdRegistration.useGeoLocation(true);
                    Log.i(UNAD.ADGOTAG, "Testing:false");
                }
                AdInfo adInfo4 = C8701a.f24967b;
                if (adInfo4 != null && adInfo4.getPangle() != null && C8701a.f24967b.getPangle().length() > 0) {
                    Context context = this.f24779a;
                    PAGSdk.init(context, UNAD.buildConfig(context, C8701a.f24967b.getPangle()), new c());
                }
                UNAD.mHandler.post(new d());
                this.f24781c.m29226a("init_sdk_status", "1");
                C8703b.m29192a().m29198a(this.f24779a);
            } catch (Exception e2) {
                C8703b.m29192a().m29202b(this.f24779a, "初始化异常,Exception" + e2.toString());
                InitCallback initCallback = this.f24780b;
                if (initCallback != null) {
                    initCallback.onError(new AdError("-1", "初始化异常,Exception" + e2.toString()));
                }
                UNAD.ISINITSUCCESS = false;
                UNAD.unadconfigurationError = true;
                new IPSharedPreferencesUtil(this.f24779a).m29226a("ADINFO" + this.f24782d, "");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static PAGConfig buildConfig(Context context, String str) {
        return new PAGConfig.Builder().appId(str).useTextureView(true).setGDPRConsent(GDPR).setDoNotSell(CCPA).debugLog(false).supportMultiProcess(false).setChildDirected(coppa).appIcon(appLogo).build();
    }

    public static void initialize(String str, Context context, InitCallback initCallback, int i2, int i3, int i4, int i5) {
        GDPR = i2;
        CCPA = i3;
        coppa = i4;
        appLogo = i5;
        APPID = str;
        initialize(str, context, initCallback);
    }

    public static boolean isConError() {
        return unadconfigurationError;
    }

    public static boolean isInitSuccess() {
        return ISINITSUCCESS;
    }

    public static void initialize(String str, Context context, InitCallback initCallback, int i2) {
        appLogo = i2;
        APPID = str;
        initialize(str, context, initCallback);
    }

    public static void initialize(String str, Context context, InitCallback initCallback) {
        Log.i(ADGOTAG, "version:2.6.7T:1214");
        APPID = str;
        try {
            C8703b.m29192a().m29199a(context, str);
            IPSharedPreferencesUtil iPSharedPreferencesUtil = new IPSharedPreferencesUtil(context);
            String m29227b = iPSharedPreferencesUtil.m29227b("init_sdk_status", "0");
            iPSharedPreferencesUtil.m29226a("init_sdk_status", "0");
            C8701a.m29183a();
            C8701a.m29186a(str, context, new C8639a(context, initCallback, iPSharedPreferencesUtil, str), m29227b);
            if (ClassUtils.m29223a("com.ironsource.mediationsdk.IronSource")) {
                IronSource.setConsent(GDPR == 1);
                int i2 = CCPA;
                if (i2 != -1 && i2 != 1) {
                    IronSource.setMetaData(C7069a.f16122a, C7069a.f16126e);
                } else {
                    IronSource.setMetaData(C7069a.f16122a, "false");
                }
                int i3 = coppa;
                if (i3 != -1 && i3 != 0) {
                    IronSource.setMetaData(C7069a.f16123b, C7069a.f16126e);
                } else {
                    IronSource.setMetaData(C7069a.f16123b, "false");
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            if (initCallback != null) {
                initCallback.onError(new AdError("-1", "init sdk error,unad"));
            }
            ISINITSUCCESS = false;
            C8703b.m29192a().m29202b(context, "init sdk error,unad");
            unadconfigurationError = true;
        }
    }
}
