package com.mbridge.msdk.foundation.tools;

import android.app.ActivityManager;
import android.content.Context;
import android.content.res.Configuration;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.text.format.Formatter;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.amazon.device.ads.DtbConstants;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.controller.authoritycontroller.C7534a;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.C7604a;
import com.mbridge.msdk.foundation.same.p344f.C7630b;
import com.mbridge.msdk.foundation.tools.C7714ac;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.util.HashMap;
import java.util.Locale;
import java.util.TimeZone;
import org.json.JSONObject;

/* compiled from: SameDiTool.java */
/* renamed from: com.mbridge.msdk.foundation.tools.w */
/* loaded from: classes3.dex */
public final class C7748w extends C7732g {

    /* renamed from: a */
    private static int f21223a = -1;

    /* renamed from: b */
    private static int f21224b = -1;

    /* renamed from: c */
    private static volatile int f21225c = -1;

    /* renamed from: d */
    private static String f21226d = "";

    /* renamed from: e */
    private static String f21227e = "";

    /* renamed from: f */
    private static String f21228f = "";

    /* renamed from: g */
    private static String f21229g = "";

    /* renamed from: h */
    private static int f21230h = 0;

    /* renamed from: i */
    private static String f21231i = "";

    /* renamed from: j */
    private static String f21232j = "";

    /* renamed from: k */
    private static int f21233k = -1;

    /* renamed from: l */
    private static String f21234l = "";

    /* renamed from: m */
    private static int f21235m = 0;

    /* renamed from: n */
    private static String f21236n = "";

    /* renamed from: o */
    private static String f21237o = null;

    /* renamed from: p */
    private static int f21238p = 0;

    /* renamed from: q */
    private static int f21239q = -1;

    /* renamed from: r */
    private static int f21240r = -1;

    /* renamed from: s */
    private static Object f21241s = null;

    /* renamed from: t */
    private static int f21242t = 0;

    /* renamed from: u */
    private static int f21243u = 0;

    /* renamed from: v */
    private static int f21244v = -1;

    /* renamed from: w */
    private static String f21245w = "";

    /* renamed from: x */
    private static String f21246x = "";

    /* renamed from: y */
    private static String f21247y = "";

    /* renamed from: z */
    private static int f21248z;

    /* renamed from: c */
    public static int m26424c(int i2) {
        switch (i2) {
            case 1:
            case 2:
            case 4:
            case 7:
            case 11:
            case 16:
                return 2;
            case 3:
            case 5:
            case 6:
            case 8:
            case 9:
            case 10:
            case 12:
            case 14:
            case 15:
            case 17:
                return 3;
            case 13:
            case 18:
            case 19:
                return 4;
            case 20:
                return 5;
            default:
                return 0;
        }
    }

    /* renamed from: w */
    private static String m26467w(Context context) {
        try {
            if (C7534a.m25189a().m25205a(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                if (TextUtils.isEmpty(f21247y)) {
                    f21247y = ((TelephonyManager) context.getSystemService("phone")).getSimOperatorName();
                }
            } else {
                f21247y = "";
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            f21247y = "";
        }
        return f21247y;
    }

    /* renamed from: d */
    public static String m26427d(Context context) {
        try {
            if (C7534a.m25189a().m25205a(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                if (TextUtils.isEmpty(f21245w)) {
                    if (context == null) {
                        f21245w = "";
                        return "";
                    }
                    String simOperator = ((TelephonyManager) context.getSystemService("phone")).getSimOperator();
                    if (C7717af.m26275b(simOperator)) {
                        f21245w = simOperator.substring(0, Math.min(3, simOperator.length()));
                    }
                }
            } else {
                f21245w = "";
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            f21245w = "";
        }
        return f21245w;
    }

    /* renamed from: e */
    public static String m26431e(Context context) {
        try {
            if (C7534a.m25189a().m25205a(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                if (TextUtils.isEmpty(f21246x)) {
                    if (context == null) {
                        f21246x = "";
                        return f21245w;
                    }
                    String simOperator = ((TelephonyManager) context.getSystemService("phone")).getSimOperator();
                    if (C7717af.m26275b(simOperator)) {
                        f21246x = simOperator.substring(Math.min(3, simOperator.length()));
                    }
                }
            } else {
                f21246x = "";
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            f21246x = "";
        }
        return f21246x;
    }

    /* renamed from: f */
    public static int m26433f(Context context) {
        if (f21239q == -1) {
            f21239q = C7717af.m26282c(context, "com.tencent.mm") ? 1 : 0;
        }
        return f21239q;
    }

    /* renamed from: g */
    public static int m26434g() {
        if (f21240r == -1) {
            f21240r = C7717af.m26285d() ? 1 : 0;
        }
        return f21240r;
    }

    /* renamed from: b */
    public static Object m26423b(String str) {
        if (f21241s == null) {
            f21241s = C7717af.m26289e(str);
        }
        return f21241s;
    }

    /* renamed from: c */
    public static int m26425c(String str) {
        if (f21242t == 0) {
            f21242t = C7717af.m26292f(str);
        }
        return f21242t;
    }

    /* renamed from: h */
    public static int m26436h() {
        if (f21243u == 0) {
            f21243u = C7717af.m26288e();
        }
        return f21243u;
    }

    /* renamed from: i */
    public static String m26439i() {
        return !C7534a.m25189a().m25205a(MBridgeConstans.AUTHORITY_GENERAL_DATA) ? "" : Build.MODEL;
    }

    /* renamed from: j */
    public static String m26440j() {
        if (!C7534a.m25189a().m25205a(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
            return "";
        }
        return Build.MANUFACTURER + " " + Build.MODEL;
    }

    /* renamed from: k */
    public static String m26443k() {
        return !C7534a.m25189a().m25205a(MBridgeConstans.AUTHORITY_GENERAL_DATA) ? "" : Build.BRAND;
    }

    /* renamed from: g */
    public static String m26435g(Context context) {
        Locale locale;
        if (!C7534a.m25189a().m25205a(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
            return "";
        }
        if (TextUtils.isEmpty(f21231i)) {
            if (context == null) {
                return "en-US";
            }
            try {
                if (context.getResources() == null || context.getResources().getConfiguration() == null || (locale = context.getResources().getConfiguration().locale) == null) {
                    return "en-US";
                }
                String languageTag = locale.toLanguageTag();
                f21231i = languageTag;
                return languageTag;
            } catch (Throwable th) {
                C7712aa.m26192a("SameDiTool", th.getMessage());
                f21231i = "en-US";
            }
        }
        return f21231i;
    }

    /* renamed from: h */
    public static int m26437h(Context context) {
        Configuration configuration;
        return (context == null || context.getResources() == null || (configuration = context.getResources().getConfiguration()) == null || configuration.orientation != 2) ? 1 : 2;
    }

    /* renamed from: i */
    public static int m26438i(Context context) {
        if (context == null) {
            return f21230h;
        }
        int i2 = f21230h;
        if (i2 != 0) {
            return i2;
        }
        try {
            int i3 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
            f21230h = i3;
            return i3;
        } catch (Exception e2) {
            e2.printStackTrace();
            return -1;
        }
    }

    /* renamed from: j */
    public static String m26441j(Context context) {
        if (context == null) {
            return f21229g;
        }
        try {
            if (TextUtils.isEmpty(f21229g)) {
                String str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
                f21229g = str;
                return str;
            }
            return f21229g;
        } catch (Exception e2) {
            e2.printStackTrace();
            return "";
        }
    }

    /* renamed from: k */
    public static int m26442k(Context context) {
        if (context == null) {
            return f21235m;
        }
        if (f21235m == 0) {
            try {
                f21235m = context.getApplicationInfo().targetSdkVersion;
            } catch (Exception e2) {
                C7712aa.m26198d("SameDiTool", e2.getMessage());
            }
        }
        return f21235m;
    }

    /* renamed from: l */
    public static int m26444l(Context context) {
        if (!C7534a.m25189a().m25205a(MBridgeConstans.AUTHORITY_GENERAL_DATA) || context == null) {
            return 0;
        }
        try {
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            HashMap m26449n = m26449n(context);
            return m26449n.get("width") == null ? displayMetrics.widthPixels : ((Integer) m26449n.get("width")).intValue();
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0;
        }
    }

    /* renamed from: m */
    public static int m26446m(Context context) {
        if (!C7534a.m25189a().m25205a(MBridgeConstans.AUTHORITY_GENERAL_DATA) || context == null) {
            return 0;
        }
        try {
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            HashMap m26449n = m26449n(context);
            return m26449n.get("height") == null ? displayMetrics.heightPixels : ((Integer) m26449n.get("height")).intValue();
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0;
        }
    }

    /* renamed from: n */
    public static HashMap m26449n(Context context) {
        HashMap hashMap = new HashMap();
        if (context == null) {
            return hashMap;
        }
        try {
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            DisplayMetrics displayMetrics = new DisplayMetrics();
            defaultDisplay.getRealMetrics(displayMetrics);
            hashMap.put("height", Integer.valueOf(displayMetrics.heightPixels));
            hashMap.put("width", Integer.valueOf(displayMetrics.widthPixels));
        } catch (Exception e2) {
            C7712aa.m26196b("SameDiTool", e2.getMessage(), e2);
        }
        return hashMap;
    }

    /* renamed from: o */
    public static String m26451o(Context context) {
        if (context == null) {
            return f21228f;
        }
        try {
            if (TextUtils.isEmpty(f21228f)) {
                String str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).packageName;
                f21228f = str;
                return str;
            }
            return f21228f;
        } catch (Exception e2) {
            e2.printStackTrace();
            return "";
        }
    }

    /* renamed from: p */
    public static void m26453p(final Context context) {
        if (context == null) {
            return;
        }
        try {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                m26350a(context);
            } else {
                new Handler(context.getMainLooper()).post(new Runnable() { // from class: com.mbridge.msdk.foundation.tools.w.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        C7732g.m26350a(context);
                    }
                });
            }
        } catch (Exception e2) {
            C7712aa.m26196b("SameDiTool", "", e2);
        }
    }

    /* renamed from: q */
    public static String m26455q(Context context) {
        if (!C7534a.m25189a().m25205a(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
            return null;
        }
        if (TextUtils.isEmpty(f21226d)) {
            try {
                f21226d = C7720ai.m26316b(context, "mbridge_ua", "").toString();
            } catch (Throwable th) {
                C7712aa.m26196b("SameDiTool", th.getMessage(), th);
            }
        }
        try {
            if ((Looper.myLooper() == Looper.getMainLooper()) && !MBridgeConstans.DNT_GUA_ON_UI) {
                if (TextUtils.isEmpty(f21226d)) {
                    try {
                        f21226d = WebSettings.getDefaultUserAgent(context);
                    } catch (Throwable unused) {
                    }
                    if (TextUtils.isEmpty(f21226d)) {
                        try {
                            Constructor declaredConstructor = WebSettings.class.getDeclaredConstructor(Context.class, WebView.class);
                            declaredConstructor.setAccessible(true);
                            f21226d = ((WebSettings) declaredConstructor.newInstance(context, null)).getUserAgentString();
                            declaredConstructor.setAccessible(false);
                        } catch (Throwable th2) {
                            th2.printStackTrace();
                        }
                        if (TextUtils.isEmpty(f21226d)) {
                            try {
                                f21226d = new WebView(context).getSettings().getUserAgentString();
                            } catch (Throwable th3) {
                                th3.printStackTrace();
                            }
                        }
                        if (TextUtils.isEmpty(f21226d)) {
                            m26418B();
                        }
                    }
                } else {
                    m26469x(context);
                }
            } else {
                if (TextUtils.isEmpty(f21226d)) {
                    m26418B();
                }
                m26469x(context);
            }
        } catch (Throwable th4) {
            C7712aa.m26196b("SameDiTool", th4.getMessage(), th4);
        }
        m26471y(context);
        return f21226d;
    }

    /* renamed from: x */
    private static void m26469x(final Context context) {
        try {
            new Thread(new Runnable() { // from class: com.mbridge.msdk.foundation.tools.w.2
                @Override // java.lang.Runnable
                public final void run() {
                    String str;
                    try {
                        str = WebSettings.getDefaultUserAgent(context);
                    } catch (Throwable unused) {
                        str = null;
                    }
                    try {
                        if (TextUtils.isEmpty(str) || str.equals(C7748w.f21226d)) {
                            return;
                        }
                        String unused2 = C7748w.f21226d = str;
                        C7748w.m26471y(context);
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
            }).start();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: y */
    public static void m26471y(Context context) {
        try {
            C7720ai.m26315a(context, "mbridge_ua", f21226d);
        } catch (Throwable th) {
            C7712aa.m26196b("SameDiTool", th.getMessage(), th);
        }
    }

    /* renamed from: l */
    public static String m26445l() {
        if (TextUtils.isEmpty(f21226d)) {
            m26455q(C7535b.m25216d().m25238g());
        }
        return f21226d;
    }

    /* renamed from: B */
    private static void m26418B() {
        String str = Build.VERSION.RELEASE;
        String m26439i = m26439i();
        String str2 = Build.DISPLAY;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(m26439i)) {
            StringBuilder sb = new StringBuilder("Mozilla/5.0 (Linux; Android ");
            sb.append(str);
            sb.append("; ");
            sb.append(m26439i);
            sb.append(" Build/");
            if (TextUtils.isEmpty(str2)) {
                str2 = "";
            }
            sb.append(str2);
            sb.append(") AppleWebKit/535.19 (KHTML, like Gecko) Chrome/18.0.1025.133 Mobile Safari/535.19");
            f21226d = sb.toString();
            return;
        }
        f21226d = "Mozilla/5.0 (Linux; Android 4.0.4; Galaxy Nexus Build/IMM76B) AppleWebKit/535.19 (KHTML, like Gecko) Chrome/18.0.1025.133 Mobile Safari/535.19";
    }

    /* renamed from: r */
    public static int m26456r(Context context) {
        try {
            final Context m25238g = C7535b.m25216d().m25238g();
            if (!C7534a.m25189a().m25205a(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                return f21225c;
            }
            if (m25238g == null) {
                return f21225c;
            }
            if (f21225c == -1) {
                f21225c = 0;
                return f21225c;
            }
            try {
                Runnable runnable = new Runnable() { // from class: com.mbridge.msdk.foundation.tools.w.3
                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            ConnectivityManager connectivityManager = (ConnectivityManager) m25238g.getSystemService("connectivity");
                            if (connectivityManager != null && C7604a.f20479c) {
                                NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                                if (activeNetworkInfo == null) {
                                    int unused = C7748w.f21225c = 0;
                                    return;
                                }
                                if (activeNetworkInfo.getType() == 1) {
                                    int unused2 = C7748w.f21225c = 9;
                                    return;
                                }
                                TelephonyManager telephonyManager = (TelephonyManager) m25238g.getSystemService("phone");
                                if (telephonyManager == null) {
                                    int unused3 = C7748w.f21225c = 0;
                                } else {
                                    int unused4 = C7748w.f21225c = C7748w.m26424c(telephonyManager.getNetworkType());
                                }
                            }
                        } catch (Exception e2) {
                            C7712aa.m26196b("SameDiTool", e2.getMessage(), e2);
                            int unused5 = C7748w.f21225c = 0;
                        }
                    }
                };
                if (C7630b.m25753c().getActiveCount() < 1) {
                    C7630b.m25753c().execute(runnable);
                }
            } catch (Throwable th) {
                C7712aa.m26198d("SameDiTool", th.getMessage());
            }
            return f21225c;
        } catch (Exception e2) {
            C7712aa.m26196b("SameDiTool", e2.getMessage(), e2);
            f21225c = 0;
            return f21225c;
        }
    }

    /* renamed from: a */
    public static String m26421a(Context context, int i2) {
        TelephonyManager telephonyManager;
        if (i2 == 0 || i2 == 9) {
            return "";
        }
        try {
            return (!C7604a.f20479c || (telephonyManager = (TelephonyManager) context.getSystemService("phone")) == null) ? "" : String.valueOf(telephonyManager.getNetworkType());
        } catch (Throwable th) {
            C7712aa.m26196b("SameDiTool", th.getMessage(), th);
            return "";
        }
    }

    /* renamed from: m */
    public static String m26447m() {
        try {
        } catch (Throwable th) {
            C7712aa.m26196b("SameDiTool", th.getMessage(), th);
        }
        if (!C7534a.m25189a().m25205a(MBridgeConstans.AUTHORITY_OTHER)) {
            return "";
        }
        if (TextUtils.isEmpty(f21232j)) {
            new Thread(new Runnable() { // from class: com.mbridge.msdk.foundation.tools.w.4
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        String unused = C7748w.f21232j = TimeZone.getDefault().getDisplayName(false, 0, Locale.ENGLISH);
                    } catch (Throwable th2) {
                        th2.printStackTrace();
                    }
                }
            }).start();
            return f21232j;
        }
        return f21232j;
    }

    /* renamed from: n */
    public static String m26448n() {
        if (!C7534a.m25189a().m25205a(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
            return "";
        }
        if (TextUtils.isEmpty(f21227e)) {
            f21227e = m26450o() + "";
        }
        return f21227e;
    }

    /* renamed from: o */
    public static int m26450o() {
        try {
            return Build.VERSION.SDK_INT;
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0;
        }
    }

    /* renamed from: p */
    public static int m26452p() {
        if (C7534a.m25189a().m25205a(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
            return Build.VERSION.SDK_INT;
        }
        return -1;
    }

    /* renamed from: a */
    public static String m26422a(String str, Context context) {
        try {
        } catch (Exception e2) {
            C7712aa.m26196b("SameDiTool", e2.getMessage(), e2);
        }
        if (!TextUtils.isEmpty(f21234l)) {
            return f21234l;
        }
        if (!TextUtils.isEmpty(str) && context != null) {
            f21234l = context.getPackageManager().getInstallerPackageName(str);
            C7712aa.m26192a("SameDiTool", "PKGSource:" + f21234l);
        }
        return f21234l;
    }

    /* renamed from: s */
    public static boolean m26459s(Context context) {
        return (context.getResources().getConfiguration().screenLayout & 15) >= 3;
    }

    /* renamed from: q */
    public static String m26454q() {
        return !C7534a.m25189a().m25205a(MBridgeConstans.AUTHORITY_GENERAL_DATA) ? "" : Build.MANUFACTURER;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.io.BufferedReader] */
    /* renamed from: r */
    public static String m26457r() {
        FileReader fileReader;
        Throwable th;
        Exception e2;
        if (!C7534a.m25189a().m25205a(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
            return "";
        }
        if (f21238p > 0) {
            return f21238p + "GB";
        }
        ?? r1 = "/proc/meminfo";
        f21238p = 0;
        try {
            try {
                try {
                    fileReader = new FileReader("/proc/meminfo");
                    try {
                        r1 = new BufferedReader(fileReader, 8192);
                    } catch (Exception e3) {
                        e2 = e3;
                        r1 = 0;
                    } catch (Throwable th2) {
                        th = th2;
                        r1 = 0;
                    }
                } finally {
                }
            } catch (Exception e4) {
                fileReader = null;
                e2 = e4;
                r1 = 0;
            } catch (Throwable th3) {
                fileReader = null;
                th = th3;
                r1 = 0;
            }
        } catch (IOException e5) {
            e5.printStackTrace();
        }
        try {
            String str = r1.readLine().split("\\s+")[1];
            r1.close();
            if (str != null) {
                f21238p = (int) Math.ceil(new Float(Float.valueOf(str).floatValue() / 1048576.0f).doubleValue());
            }
            try {
                fileReader.close();
            } catch (IOException unused) {
            }
            r1.close();
        } catch (Exception e6) {
            e2 = e6;
            C7712aa.m26196b("SameDiTool", e2.getMessage(), e2);
            if (fileReader != null) {
                try {
                    fileReader.close();
                } catch (IOException unused2) {
                }
            }
            if (r1 != 0) {
                r1.close();
            }
            return f21238p + "GB";
        } catch (Throwable th4) {
            th = th4;
            C7712aa.m26196b("SameDiTool", th.getMessage(), th);
            if (fileReader != null) {
                try {
                    fileReader.close();
                } catch (IOException unused3) {
                }
            }
            if (r1 != 0) {
                r1.close();
            }
            return f21238p + "GB";
        }
        return f21238p + "GB";
    }

    /* renamed from: t */
    public static String m26461t(Context context) {
        if (!C7534a.m25189a().m25205a(MBridgeConstans.AUTHORITY_GENERAL_DATA) || context == null) {
            return "";
        }
        try {
            return Settings.System.getString(context.getContentResolver(), "time_12_24");
        } catch (Exception e2) {
            C7712aa.m26196b("SameDiTool", e2.getMessage(), e2);
            return "";
        } catch (Throwable th) {
            C7712aa.m26196b("SameDiTool", th.getMessage(), th);
            return "";
        }
    }

    /* renamed from: u */
    public static String m26463u(Context context) {
        FileReader fileReader;
        if (!C7534a.m25189a().m25205a(MBridgeConstans.AUTHORITY_GENERAL_DATA) || context == null) {
            return "";
        }
        if (!TextUtils.isEmpty(f21237o)) {
            return f21237o;
        }
        BufferedReader bufferedReader = null;
        try {
            try {
                try {
                    fileReader = new FileReader("/proc/meminfo");
                    try {
                        BufferedReader bufferedReader2 = new BufferedReader(fileReader, 8192);
                        try {
                            String formatFileSize = Formatter.formatFileSize(context, Long.valueOf(bufferedReader2.readLine().split("\\s+")[1]).longValue() * 1024);
                            f21237o = formatFileSize;
                            try {
                                bufferedReader2.close();
                            } catch (IOException e2) {
                                C7712aa.m26196b("SameDiTool", e2.getMessage(), e2);
                            }
                            try {
                                fileReader.close();
                            } catch (IOException e3) {
                                C7712aa.m26196b("SameDiTool", e3.getMessage(), e3);
                            }
                            return formatFileSize;
                        } catch (IOException e4) {
                            e = e4;
                            bufferedReader = bufferedReader2;
                            C7712aa.m26196b("SameDiTool", e.getMessage(), e);
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (IOException e5) {
                                    C7712aa.m26196b("SameDiTool", e5.getMessage(), e5);
                                }
                            }
                            if (fileReader != null) {
                                fileReader.close();
                            }
                            return "";
                        } catch (Throwable th) {
                            th = th;
                            bufferedReader = bufferedReader2;
                            C7712aa.m26196b("SameDiTool", th.getMessage(), th);
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (IOException e6) {
                                    C7712aa.m26196b("SameDiTool", e6.getMessage(), e6);
                                }
                            }
                            if (fileReader != null) {
                                fileReader.close();
                            }
                            return "";
                        }
                    } catch (IOException e7) {
                        e = e7;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (IOException e8) {
                    C7712aa.m26196b("SameDiTool", e8.getMessage(), e8);
                    return "";
                }
            } catch (IOException e9) {
                e = e9;
                fileReader = null;
            } catch (Throwable th3) {
                th = th3;
                fileReader = null;
            }
        } finally {
        }
    }

    /* renamed from: s */
    public static String m26458s() {
        Context m25238g;
        long m26416a;
        long m26419C;
        String m26467w;
        String str;
        String str2;
        String str3 = "";
        try {
            m25238g = C7535b.m25216d().m25238g();
            m26416a = C7747v.m26416a();
            m26419C = m26419C();
            m26467w = m26467w(m25238g);
            str = "app_tki_" + m26416a + "_" + m26419C + "_" + m26467w;
            str2 = (String) C7720ai.m26316b(m25238g, str, "");
        } catch (Exception e2) {
            e = e2;
        }
        try {
        } catch (Exception e3) {
            e = e3;
            str3 = str2;
            e.printStackTrace();
            return str3;
        }
        if (!TextUtils.isEmpty(str2)) {
            return str2;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("1", m26467w);
            jSONObject.put("2", String.valueOf(m26419C));
            jSONObject.put("3", String.valueOf(m26416a));
            jSONObject.put("4", "");
            jSONObject.put(CampaignEx.CLICKMODE_ON, "");
        } catch (Exception e4) {
            e4.printStackTrace();
        }
        str3 = C7711a.m26189a(jSONObject.toString());
        C7720ai.m26315a(m25238g, str, str3);
        return str3;
    }

    /* renamed from: t */
    public static int m26460t() {
        try {
        } catch (Throwable th) {
            C7712aa.m26196b("SameDiTool", th.getMessage(), th);
        }
        if (!C7534a.m25189a().m25205a(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
            return 0;
        }
        Context m25238g = C7535b.m25216d().m25238g();
        long j2 = 0;
        long longValue = ((Long) C7720ai.m26316b(m25238g, "FreeRamSize", 0L)).longValue();
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - longValue > 1800000 || f21224b == -1) {
            Context m25238g2 = C7535b.m25216d().m25238g();
            if (m25238g2 != null) {
                ActivityManager activityManager = (ActivityManager) m25238g2.getSystemService("activity");
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                activityManager.getMemoryInfo(memoryInfo);
                j2 = memoryInfo.availMem;
            }
            f21224b = Long.valueOf((j2 / 1000) / 1000).intValue();
            C7720ai.m26315a(m25238g, "FreeRamSize", Long.valueOf(currentTimeMillis));
        }
        return f21224b;
    }

    /* renamed from: C */
    private static long m26419C() {
        Context m25238g = C7535b.m25216d().m25238g();
        if (m25238g == null) {
            return 0L;
        }
        ActivityManager activityManager = (ActivityManager) m25238g.getSystemService("activity");
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        activityManager.getMemoryInfo(memoryInfo);
        return memoryInfo.totalMem;
    }

    /* renamed from: u */
    public static String m26462u() {
        C7534a.m25189a().m25205a(MBridgeConstans.AUTHORITY_GENERAL_DATA);
        return "";
    }

    /* renamed from: v */
    public static int m26464v() {
        if (!C7534a.m25189a().m25205a(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
            return 0;
        }
        if (f21223a < 1) {
            try {
                Context m25238g = C7535b.m25216d().m25238g();
                long longValue = ((Long) C7720ai.m26316b(m25238g, "TotalRamSize", 0L)).longValue();
                long currentTimeMillis = System.currentTimeMillis();
                if (currentTimeMillis - longValue > 1800000 || f21223a == -1) {
                    f21223a = Long.valueOf((m26419C() / 1000) / 1000).intValue();
                    C7720ai.m26315a(m25238g, "TotalRamSize", Long.valueOf(currentTimeMillis));
                }
            } catch (Throwable th) {
                C7712aa.m26196b("SameDiTool", th.getMessage(), th);
            }
        }
        return f21223a;
    }

    /* renamed from: w */
    public static int m26466w() {
        return f21233k;
    }

    /* renamed from: D */
    private static String m26420D() {
        String str;
        if (!TextUtils.isEmpty(f21236n)) {
            return f21236n;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            Class<?> cls = Class.forName("com.huawei.system.BuildEx");
            str = (String) cls.getMethod("getOsBrand", new Class[0]).invoke(cls, new Object[0]);
        } catch (Throwable th) {
            C7712aa.m26198d("SameDiTool", th.getMessage());
            str = null;
        }
        try {
            if (!TextUtils.isEmpty(str) && str.equals("harmony")) {
                jSONObject.put("osType", str);
                try {
                    Class<?> cls2 = Class.forName("ohos.system.version.SystemVersion");
                    jSONObject.put("version", (String) cls2.getMethod("getVersion", new Class[0]).invoke(cls2, new Object[0]));
                } catch (Throwable th2) {
                    C7712aa.m26198d("SameDiTool", th2.getMessage());
                }
                try {
                    jSONObject.put("pure_state", Settings.Secure.getInt(C7535b.m25216d().m25238g().getContentResolver(), "pure_mode_state", -1));
                } catch (Throwable th3) {
                    C7712aa.m26198d("SameDiTool", th3.getMessage());
                }
                String jSONObject2 = jSONObject.toString();
                if (!TextUtils.isEmpty(jSONObject2)) {
                    jSONObject2 = C7746u.m26414a(jSONObject2);
                }
                f21236n = jSONObject2;
            } else {
                f21236n = DtbConstants.NATIVE_OS_NAME;
            }
        } catch (Throwable th4) {
            C7712aa.m26198d("SameDiTool", th4.getMessage());
        }
        return f21236n;
    }

    /* renamed from: d */
    public static void m26429d(int i2) {
        f21244v = i2;
    }

    /* renamed from: x */
    public static int m26468x() {
        return f21244v;
    }

    /* renamed from: z */
    public static void m26472z() {
        try {
            Object m26316b = C7720ai.m26316b(C7535b.m25216d().m25238g(), MBridgeConstans.SP_GA_ID, "");
            Object m26316b2 = C7720ai.m26316b(C7535b.m25216d().m25238g(), MBridgeConstans.SP_GA_ID_LIMIT, 0);
            if (m26316b instanceof String) {
                String str = (String) m26316b;
                if (!TextUtils.isEmpty(str)) {
                    m26352a(str);
                }
                if (m26316b2 instanceof Integer) {
                    m26349a(((Integer) m26316b2).intValue());
                }
            }
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                C7712aa.m26198d("SameDiTool", e2.getMessage());
            }
        }
    }

    /* renamed from: c */
    public static void m26426c(Context context) {
        try {
            C7732g.m26355b(context);
            m26448n();
            m26451o(context);
            m26441j(context);
            m26438i(context);
            m26437h(context);
            m26439i();
            m26443k();
            m26435g(context);
            m26447m();
            C7604a.f20480d = false;
            C7604a.f20479c = C7717af.m26264a("android.permission.ACCESS_NETWORK_STATE", context);
            m26442k(context);
            m26420D();
            m26357d();
        } catch (Throwable th) {
            C7712aa.m26198d("SameDiTool", th.getMessage());
        }
    }

    /* renamed from: y */
    public static int m26470y() {
        try {
        } catch (Exception e2) {
            f21248z = 0;
            C7712aa.m26198d("SameDiTool", e2.getMessage());
        }
        if (!C7714ac.a.f21080a.m26215a("v_a_d_p", false)) {
            return 0;
        }
        if (C7717af.m26298h()) {
            f21248z = 1;
        } else if (C7717af.m26300i()) {
            f21248z = 2;
        } else {
            f21248z = 0;
        }
        return f21248z;
    }
}
