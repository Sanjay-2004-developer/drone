package com.ironsource.services;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ApplicationInfo;
import android.content.res.Resources;
import android.media.AudioManager;
import android.os.Build;
import android.os.Environment;
import android.os.PowerManager;
import android.os.StatFs;
import android.provider.Settings;
import android.support.v4.media.session.PlaybackStateCompat;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.applovin.sdk.AppLovinEventTypes;
import com.ironsource.environment.C6893g;
import com.ironsource.environment.C6907p;
import com.ironsource.environment.ContextProvider;
import com.ironsource.environment.InterfaceC6904m;
import com.ironsource.environment.IronSourceSharedPreferencesUtilities;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.File;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.UUID;

/* renamed from: com.ironsource.services.a */
/* loaded from: classes3.dex */
public class C7300a {

    /* renamed from: A */
    private static volatile String f18607A = null;

    /* renamed from: a */
    private static final String f18608a = "android";

    /* renamed from: b */
    private static final String f18609b = "com.google.android.gms.permission.AD_ID";

    /* renamed from: c */
    private static final String f18610c = "com.google.android.gms.ads.identifier.AdvertisingIdClient";

    /* renamed from: d */
    private static final String f18611d = "com.google.android.gms.appset.AppSet";

    /* renamed from: e */
    private static final String f18612e = "com.google.android.gms.tasks.OnSuccessListener";

    /* renamed from: f */
    private static final String f18613f = "getAdvertisingIdInfo";

    /* renamed from: g */
    private static final String f18614g = "getClient";

    /* renamed from: h */
    private static final String f18615h = "getAppSetIdInfo";

    /* renamed from: i */
    private static final String f18616i = "addOnSuccessListener";

    /* renamed from: j */
    private static final String f18617j = "getId";

    /* renamed from: k */
    private static final String f18618k = "isLimitAdTrackingEnabled";

    /* renamed from: l */
    private static final String f18619l = "Mediation_Shared_Preferences";

    /* renamed from: m */
    private static final String f18620m = "supersonic_shared_preferen";

    /* renamed from: n */
    public static final String f18621n = "uuidEnabled";

    /* renamed from: o */
    private static final String f18622o = "cachedUUID";

    /* renamed from: p */
    private static final String f18623p = "auid";

    /* renamed from: q */
    private static final String f18624q = "browser_user_agent";

    /* renamed from: r */
    private static final String f18625r = "browser_user_agent_time";

    /* renamed from: s */
    private static final String f18626s = "IABTCF_gdprApplies";

    /* renamed from: t */
    private static final String f18627t = "IABTCF_TCString";

    /* renamed from: u */
    private static String f18628u = null;

    /* renamed from: v */
    private static String f18629v = null;

    /* renamed from: w */
    private static String f18630w = "";

    /* renamed from: x */
    public static boolean f18631x = false;

    /* renamed from: y */
    private static String f18632y = "";

    /* renamed from: z */
    private static volatile String f18633z;

    /* renamed from: com.ironsource.services.a$a */
    class a implements InvocationHandler {
        a() {
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) {
            Object obj2;
            if (objArr == null) {
                return null;
            }
            try {
                if (objArr.length <= 0 || (obj2 = objArr[0]) == null) {
                    return null;
                }
                String obj3 = obj2.getClass().getMethod(C7300a.f18617j, new Class[0]).invoke(objArr[0], new Object[0]).toString();
                if (TextUtils.isEmpty(obj3)) {
                    return null;
                }
                String unused = C7300a.f18632y = obj3;
                return null;
            } catch (Exception unused2) {
                return null;
            }
        }
    }

    /* renamed from: com.ironsource.services.a$b */
    class b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Context f18634a;

        /* renamed from: b */
        final /* synthetic */ long f18635b;

        b(Context context, long j2) {
            this.f18634a = context;
            this.f18635b = j2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                WebView webView = new WebView(this.f18634a);
                webView.setLayerType(1, null);
                String unused = C7300a.f18630w = webView.getSettings().getUserAgentString();
                webView.destroy();
                C7300a.m23898a(this.f18634a, C7300a.f18630w);
                if (this.f18635b > 0) {
                    C7300a.m23897a(this.f18634a, System.currentTimeMillis());
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* renamed from: A */
    public static int m23877A(Context context) {
        if (context != null) {
            return Settings.System.getInt(context.getContentResolver(), "screen_brightness", -1);
        }
        return -1;
    }

    /* renamed from: B */
    public static float m23878B(Context context) {
        AudioManager audioManager = (AudioManager) context.getSystemService("audio");
        try {
            return audioManager.getStreamVolume(3) / audioManager.getStreamMaxVolume(3);
        } catch (Exception e2) {
            e2.printStackTrace();
            return -1.0f;
        }
    }

    /* renamed from: C */
    public static String m23879C(Context context) {
        try {
            return IronSourceSharedPreferencesUtilities.getStringFromDefaultSharedPrefs(context, f18627t, null);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: D */
    public static long m23880D(Context context) {
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        if (activityManager == null) {
            return -1L;
        }
        activityManager.getMemoryInfo(memoryInfo);
        return memoryInfo.totalMem;
    }

    /* renamed from: E */
    public static boolean m23881E(Context context) {
        try {
            for (String str : context.getPackageManager().getPackageInfo(context.getPackageName(), 4096).requestedPermissions) {
                if (str.equalsIgnoreCase(f18609b)) {
                    return true;
                }
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: F */
    public static boolean m23882F(Context context) {
        try {
            return Settings.System.getInt(context.getContentResolver(), "airplane_mode_on", 0) != 0;
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    /* renamed from: G */
    public static boolean m23883G(Context context) {
        Intent registerReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        int intExtra = registerReceiver != null ? registerReceiver.getIntExtra("status", -1) : -1;
        return intExtra == 2 || intExtra == 5;
    }

    /* renamed from: H */
    public static boolean m23884H(Context context) {
        return Settings.System.getInt(context.getContentResolver(), "accelerometer_rotation", 0) != 1;
    }

    /* renamed from: I */
    public static boolean m23885I(Context context) {
        try {
            return ((PowerManager) context.getSystemService("power")).isPowerSaveMode();
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    /* renamed from: J */
    public static boolean m23886J(Context context) {
        return context.getResources().getConfiguration().getLayoutDirection() == 1;
    }

    /* renamed from: K */
    public static boolean m23887K(Context context) {
        try {
            return Settings.Global.getInt(context.getContentResolver(), "stay_on_while_plugged_in", 0) != 0;
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    /* renamed from: L */
    static String m23888L(Context context) {
        try {
            return IronSourceSharedPreferencesUtilities.getStringFromSharedPrefs(context, f18619l, f18624q, "");
        } catch (Exception e2) {
            e2.printStackTrace();
            return "";
        }
    }

    /* renamed from: M */
    static long m23889M(Context context) {
        try {
            return Long.parseLong(IronSourceSharedPreferencesUtilities.getStringFromSharedPrefs(context, f18619l, f18625r, String.valueOf(-1L)));
        } catch (Exception e2) {
            e2.printStackTrace();
            return -1L;
        }
    }

    /* renamed from: N */
    public static String m23890N(Context context) {
        String m23909d;
        C6893g c6893g = C6893g.f14594a;
        if (c6893g.m20564b()) {
            try {
                if (!c6893g.m20562a()) {
                    m23909d = m23909d(context);
                } else if (f18607A == null) {
                    m23909d = m23909d(context);
                    try {
                        if (!TextUtils.isEmpty(m23909d)) {
                            f18607A = m23909d;
                        }
                    } catch (Exception unused) {
                        return m23909d;
                    }
                } else {
                    m23909d = f18607A;
                }
                return m23909d;
            } catch (Exception unused2) {
            }
        }
        return null;
    }

    /* renamed from: O */
    public static String m23891O(Context context) {
        String m23943w;
        try {
            if (!C6893g.f14594a.m20562a()) {
                m23943w = m23943w(context);
            } else if (f18633z == null) {
                m23943w = m23943w(context);
                try {
                    if (!TextUtils.isEmpty(m23943w)) {
                        f18633z = m23943w;
                    }
                } catch (Exception unused) {
                    return m23943w;
                }
            } else {
                m23943w = f18633z;
            }
            return m23943w;
        } catch (Exception unused2) {
            return null;
        }
    }

    /* renamed from: P */
    public static String m23892P(Context context) {
        if (C6893g.f14594a.m20566c()) {
            try {
                m23911e(context);
                if (!TextUtils.isEmpty(f18632y)) {
                    return f18632y;
                }
            } catch (Exception unused) {
            }
        }
        return "";
    }

    /* renamed from: a */
    public static int m23893a(Context context) {
        Intent registerReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (registerReceiver != null) {
            return registerReceiver.getIntExtra("plugged", -1);
        }
        return -1;
    }

    /* renamed from: a */
    private static long m23894a(File file) {
        StatFs statFs = new StatFs(file.getPath());
        return (statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong()) / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
    }

    /* renamed from: a */
    static void m23897a(Context context, long j2) {
        try {
            IronSourceSharedPreferencesUtilities.saveStringToSharedPrefs(context, f18619l, f18625r, String.valueOf(j2));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: a */
    static void m23898a(Context context, String str) {
        try {
            IronSourceSharedPreferencesUtilities.saveStringToSharedPrefs(context, f18619l, f18624q, str);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: a */
    public static boolean m23899a(Activity activity) {
        int systemUiVisibility = activity.getWindow().getDecorView().getSystemUiVisibility();
        return (systemUiVisibility | 4096) == systemUiVisibility || (systemUiVisibility | 2048) == systemUiVisibility;
    }

    /* renamed from: b */
    public static int m23900b() {
        return Build.VERSION.SDK_INT;
    }

    /* renamed from: b */
    public static int m23901b(Context context) {
        if (context instanceof Activity) {
            return ((Activity) context).getRequestedOrientation();
        }
        return -1;
    }

    /* renamed from: b */
    public static void m23903b(Context context, long j2) {
        if (context != null) {
            if (!new C6907p(new InterfaceC6904m.a()).m20624a(m23889M(context), j2)) {
                f18630w = m23888L(context);
                f18631x = !r0.isEmpty();
            }
            if (f18630w.isEmpty()) {
                try {
                    String defaultUserAgent = WebSettings.getDefaultUserAgent(context);
                    f18630w = defaultUserAgent;
                    m23898a(context, defaultUserAgent);
                    if (j2 > 0) {
                        m23897a(context, System.currentTimeMillis());
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        }
    }

    /* renamed from: c */
    public static String m23904c() {
        return Build.VERSION.RELEASE;
    }

    /* renamed from: c */
    public static String m23905c(Context context) {
        if (context == null) {
            return "";
        }
        int m23901b = m23901b(context);
        if (m23901b != 0) {
            if (m23901b != 1) {
                if (m23901b != 11) {
                    if (m23901b != 12) {
                        switch (m23901b) {
                            case 6:
                            case 8:
                                break;
                            case 7:
                            case 9:
                                break;
                            default:
                                return "none";
                        }
                    }
                }
            }
            return "portrait";
        }
        return "landscape";
    }

    /* renamed from: c */
    private static boolean m23906c(String str) {
        try {
            String[] strArr = {"/sbin/", "/system/bin/", "/system/xbin/", "/data/local/xbin/", "/data/local/bin/", "/system/sd/xbin/", "/system/bin/failsafe/", "/data/local/"};
            for (int i2 = 0; i2 < 8; i2++) {
                if (new File(strArr[i2] + str).exists()) {
                    return true;
                }
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: d */
    public static long m23907d() {
        if (m23937r()) {
            return m23894a(Environment.getExternalStorageDirectory());
        }
        return 0L;
    }

    /* renamed from: d */
    public static long m23908d(String str) {
        return m23894a(new File(str));
    }

    /* renamed from: d */
    private static String m23909d(Context context) throws ClassNotFoundException, NoSuchMethodException, InvocationTargetException, IllegalAccessException {
        Object m23936r = m23936r(context);
        return m23936r.getClass().getMethod(f18617j, new Class[0]).invoke(m23936r, new Object[0]).toString();
    }

    /* renamed from: e */
    public static long m23910e() {
        return m23894a(Environment.getDataDirectory());
    }

    /* renamed from: e */
    private static void m23911e(Context context) throws ClassNotFoundException, NoSuchMethodException, InvocationTargetException, IllegalAccessException {
        Class<?> cls = Class.forName(f18611d);
        Object invoke = cls.getMethod(f18614g, Context.class).invoke(cls, context);
        Object invoke2 = invoke.getClass().getMethod(f18615h, new Class[0]).invoke(invoke, new Object[0]);
        Class<?> cls2 = Class.forName(f18612e);
        invoke2.getClass().getMethod(f18616i, cls2).invoke(invoke2, Proxy.newProxyInstance(Thread.currentThread().getContextClassLoader(), new Class[]{cls2}, new a()));
    }

    /* renamed from: f */
    public static String m23912f() {
        try {
            return f18630w.isEmpty() ? m23888L(ContextProvider.getInstance().getApplicationContext()) : f18630w;
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: f */
    public static synchronized String m23913f(Context context) {
        synchronized (C7300a.class) {
            if (!TextUtils.isEmpty(f18629v)) {
                return f18629v;
            }
            if (context == null) {
                return "";
            }
            String stringFromSharedPrefs = IronSourceSharedPreferencesUtilities.getStringFromSharedPrefs(context, f18620m, "auid", "");
            f18629v = stringFromSharedPrefs;
            if (TextUtils.isEmpty(stringFromSharedPrefs)) {
                String uuid = UUID.randomUUID().toString();
                f18629v = uuid;
                IronSourceSharedPreferencesUtilities.saveStringToSharedPrefs(context, f18620m, "auid", uuid);
            }
            return f18629v;
        }
    }

    /* renamed from: g */
    public static float m23914g() {
        return Resources.getSystem().getDisplayMetrics().density;
    }

    /* renamed from: g */
    public static int m23915g(Context context) {
        return ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getRotation();
    }

    /* renamed from: h */
    public static int m23916h() {
        return m23932p();
    }

    /* renamed from: h */
    public static int m23917h(Context context) {
        try {
            Intent registerReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            int intExtra = registerReceiver != null ? registerReceiver.getIntExtra(AppLovinEventTypes.USER_COMPLETED_LEVEL, -1) : 0;
            int intExtra2 = registerReceiver != null ? registerReceiver.getIntExtra("scale", -1) : 0;
            if (intExtra == -1 || intExtra2 == -1) {
                return -1;
            }
            return (int) ((intExtra / intExtra2) * 100.0f);
        } catch (Exception e2) {
            e2.printStackTrace();
            return -1;
        }
    }

    /* renamed from: i */
    public static long m23918i() {
        return Calendar.getInstance(TimeZone.getDefault()).getTime().getTime();
    }

    /* renamed from: i */
    public static String m23919i(Context context) {
        return Locale.getDefault().toString();
    }

    /* renamed from: j */
    public static int m23920j(Context context) {
        int m23915g = m23915g(context);
        int m23926m = m23926m(context);
        return (((m23915g == 0 || m23915g == 2) && m23926m == 2) || ((m23915g == 1 || m23915g == 3) && m23926m == 1)) ? 2 : 1;
    }

    /* renamed from: j */
    public static String m23921j() {
        return Build.MODEL;
    }

    /* renamed from: k */
    public static String m23922k() {
        return Build.MANUFACTURER;
    }

    /* renamed from: k */
    public static String m23923k(Context context) throws Exception {
        return context.getResources().getConfiguration().locale.getLanguage();
    }

    /* renamed from: l */
    public static String m23924l() {
        return "android";
    }

    /* renamed from: l */
    public static String m23925l(Context context) throws Exception {
        return context.getResources().getConfiguration().locale.getCountry();
    }

    /* renamed from: m */
    public static int m23926m(Context context) {
        return context.getResources().getConfiguration().orientation;
    }

    /* renamed from: m */
    public static String m23927m() {
        String id = TimeZone.getDefault().getID();
        return id != null ? id : "";
    }

    /* renamed from: n */
    public static int m23928n() {
        return -(TimeZone.getDefault().getOffset(m23918i()) / 60000);
    }

    /* renamed from: n */
    public static String m23929n(Context context) {
        return m23942v(context) ? "Tablet" : "Phone";
    }

    /* renamed from: o */
    public static int m23930o() {
        return m23934q();
    }

    /* renamed from: o */
    public static File m23931o(Context context) {
        return context.getExternalCacheDir();
    }

    /* renamed from: p */
    public static int m23932p() {
        return Resources.getSystem().getDisplayMetrics().heightPixels;
    }

    /* renamed from: p */
    public static File m23933p(Context context) {
        return context.getExternalFilesDir(null);
    }

    /* renamed from: q */
    public static int m23934q() {
        return Resources.getSystem().getDisplayMetrics().widthPixels;
    }

    /* renamed from: q */
    public static int m23935q(Context context) {
        try {
            return IronSourceSharedPreferencesUtilities.getIntFromDefaultSharedPrefs(context, f18626s, -1);
        } catch (Exception unused) {
            return -1;
        }
    }

    /* renamed from: r */
    private static Object m23936r(Context context) throws ClassNotFoundException, NoSuchMethodException, InvocationTargetException, IllegalAccessException {
        Class<?> cls = Class.forName(f18610c);
        return cls.getMethod(f18613f, Context.class).invoke(cls, context);
    }

    /* renamed from: r */
    public static boolean m23937r() {
        try {
            if ("mounted".equals(Environment.getExternalStorageState())) {
                return Environment.isExternalStorageRemovable();
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: s */
    public static List<ApplicationInfo> m23938s(Context context) {
        return context.getPackageManager().getInstalledApplications(0);
    }

    /* renamed from: s */
    public static boolean m23939s() {
        return m23906c(DownloadCommon.DOWNLOAD_REPORT_SUCCESS);
    }

    /* renamed from: t */
    public static File m23940t(Context context) {
        return context.getCacheDir();
    }

    /* renamed from: u */
    public static File m23941u(Context context) {
        return context.getFilesDir();
    }

    /* renamed from: v */
    public static boolean m23942v(Context context) {
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager == null) {
            return false;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        return ((float) displayMetrics.widthPixels) / displayMetrics.density >= 600.0f;
    }

    /* renamed from: w */
    private static String m23943w(Context context) throws ClassNotFoundException, NoSuchMethodException, InvocationTargetException, IllegalAccessException {
        Object m23936r = m23936r(context);
        return String.valueOf(((Boolean) m23936r.getClass().getMethod("isLimitAdTrackingEnabled", new Class[0]).invoke(m23936r, new Object[0])).booleanValue());
    }

    /* renamed from: x */
    public static String m23944x(Context context) {
        TelephonyManager telephonyManager;
        return (context == null || (telephonyManager = (TelephonyManager) context.getSystemService("phone")) == null) ? "" : telephonyManager.getNetworkOperatorName();
    }

    /* renamed from: y */
    public static String m23945y(Context context) {
        TelephonyManager telephonyManager;
        return (context == null || (telephonyManager = (TelephonyManager) context.getSystemService("phone")) == null) ? "" : telephonyManager.getNetworkCountryIso();
    }

    /* renamed from: z */
    public static synchronized String m23946z(Context context) {
        synchronized (C7300a.class) {
            if (!TextUtils.isEmpty(f18628u)) {
                return f18628u;
            }
            if (IronSourceSharedPreferencesUtilities.getBooleanFromSharedPrefs(context, f18619l, f18621n, true)) {
                String stringFromSharedPrefs = IronSourceSharedPreferencesUtilities.getStringFromSharedPrefs(context, f18619l, f18622o, "");
                if (TextUtils.isEmpty(stringFromSharedPrefs)) {
                    String uuid = UUID.randomUUID().toString();
                    f18628u = uuid;
                    IronSourceSharedPreferencesUtilities.saveStringToSharedPrefs(context, f18619l, f18622o, uuid);
                } else {
                    f18628u = stringFromSharedPrefs;
                }
            }
            return f18628u;
        }
    }
}
