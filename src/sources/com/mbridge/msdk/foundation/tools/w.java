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
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.ac;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.util.HashMap;
import java.util.Locale;
import java.util.TimeZone;
import org.json.JSONObject;

/* compiled from: SameDiTool.java */
/* loaded from: classes3.dex */
public final class w extends g {

    /* renamed from: a, reason: collision with root package name */
    private static int f14309a = -1;

    /* renamed from: b, reason: collision with root package name */
    private static int f14310b = -1;

    /* renamed from: c, reason: collision with root package name */
    private static volatile int f14311c = -1;

    /* renamed from: d, reason: collision with root package name */
    private static String f14312d = "";

    /* renamed from: e, reason: collision with root package name */
    private static String f14313e = "";

    /* renamed from: f, reason: collision with root package name */
    private static String f14314f = "";

    /* renamed from: g, reason: collision with root package name */
    private static String f14315g = "";

    /* renamed from: h, reason: collision with root package name */
    private static int f14316h = 0;

    /* renamed from: i, reason: collision with root package name */
    private static String f14317i = "";

    /* renamed from: j, reason: collision with root package name */
    private static String f14318j = "";

    /* renamed from: k, reason: collision with root package name */
    private static int f14319k = -1;

    /* renamed from: l, reason: collision with root package name */
    private static String f14320l = "";

    /* renamed from: m, reason: collision with root package name */
    private static int f14321m = 0;

    /* renamed from: n, reason: collision with root package name */
    private static String f14322n = "";

    /* renamed from: o, reason: collision with root package name */
    private static String f14323o = null;

    /* renamed from: p, reason: collision with root package name */
    private static int f14324p = 0;

    /* renamed from: q, reason: collision with root package name */
    private static int f14325q = -1;

    /* renamed from: r, reason: collision with root package name */
    private static int f14326r = -1;

    /* renamed from: s, reason: collision with root package name */
    private static Object f14327s = null;
    private static int t = 0;
    private static int u = 0;
    private static int v = -1;
    private static String w = "";
    private static String x = "";
    private static String y = "";
    private static int z;

    public static int c(int i2) {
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

    private static String w(Context context) {
        try {
            if (com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                if (TextUtils.isEmpty(y)) {
                    y = ((TelephonyManager) context.getSystemService("phone")).getSimOperatorName();
                }
            } else {
                y = "";
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            y = "";
        }
        return y;
    }

    public static String d(Context context) {
        try {
            if (com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                if (TextUtils.isEmpty(w)) {
                    if (context == null) {
                        w = "";
                        return "";
                    }
                    String simOperator = ((TelephonyManager) context.getSystemService("phone")).getSimOperator();
                    if (af.b(simOperator)) {
                        w = simOperator.substring(0, Math.min(3, simOperator.length()));
                    }
                }
            } else {
                w = "";
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            w = "";
        }
        return w;
    }

    public static String e(Context context) {
        try {
            if (com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                if (TextUtils.isEmpty(x)) {
                    if (context == null) {
                        x = "";
                        return w;
                    }
                    String simOperator = ((TelephonyManager) context.getSystemService("phone")).getSimOperator();
                    if (af.b(simOperator)) {
                        x = simOperator.substring(Math.min(3, simOperator.length()));
                    }
                }
            } else {
                x = "";
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            x = "";
        }
        return x;
    }

    public static int f(Context context) {
        if (f14325q == -1) {
            f14325q = af.c(context, "com.tencent.mm") ? 1 : 0;
        }
        return f14325q;
    }

    public static int g() {
        if (f14326r == -1) {
            f14326r = af.d() ? 1 : 0;
        }
        return f14326r;
    }

    public static Object b(String str) {
        if (f14327s == null) {
            f14327s = af.e(str);
        }
        return f14327s;
    }

    public static int c(String str) {
        if (t == 0) {
            t = af.f(str);
        }
        return t;
    }

    public static int h() {
        if (u == 0) {
            u = af.e();
        }
        return u;
    }

    public static String i() {
        return !com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a(MBridgeConstans.AUTHORITY_GENERAL_DATA) ? "" : Build.MODEL;
    }

    public static String j() {
        if (!com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
            return "";
        }
        return Build.MANUFACTURER + " " + Build.MODEL;
    }

    public static String k() {
        return !com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a(MBridgeConstans.AUTHORITY_GENERAL_DATA) ? "" : Build.BRAND;
    }

    public static String g(Context context) {
        Locale locale;
        if (!com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
            return "";
        }
        if (TextUtils.isEmpty(f14317i)) {
            if (context == null) {
                return "en-US";
            }
            try {
                if (context.getResources() == null || context.getResources().getConfiguration() == null || (locale = context.getResources().getConfiguration().locale) == null) {
                    return "en-US";
                }
                String languageTag = locale.toLanguageTag();
                f14317i = languageTag;
                return languageTag;
            } catch (Throwable th) {
                aa.a("SameDiTool", th.getMessage());
                f14317i = "en-US";
            }
        }
        return f14317i;
    }

    public static int h(Context context) {
        Configuration configuration;
        return (context == null || context.getResources() == null || (configuration = context.getResources().getConfiguration()) == null || configuration.orientation != 2) ? 1 : 2;
    }

    public static int i(Context context) {
        if (context == null) {
            return f14316h;
        }
        int i2 = f14316h;
        if (i2 != 0) {
            return i2;
        }
        try {
            int i3 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
            f14316h = i3;
            return i3;
        } catch (Exception e2) {
            e2.printStackTrace();
            return -1;
        }
    }

    public static String j(Context context) {
        if (context == null) {
            return f14315g;
        }
        try {
            if (TextUtils.isEmpty(f14315g)) {
                String str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
                f14315g = str;
                return str;
            }
            return f14315g;
        } catch (Exception e2) {
            e2.printStackTrace();
            return "";
        }
    }

    public static int k(Context context) {
        if (context == null) {
            return f14321m;
        }
        if (f14321m == 0) {
            try {
                f14321m = context.getApplicationInfo().targetSdkVersion;
            } catch (Exception e2) {
                aa.d("SameDiTool", e2.getMessage());
            }
        }
        return f14321m;
    }

    public static int l(Context context) {
        if (!com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a(MBridgeConstans.AUTHORITY_GENERAL_DATA) || context == null) {
            return 0;
        }
        try {
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            HashMap n2 = n(context);
            return n2.get("width") == null ? displayMetrics.widthPixels : ((Integer) n2.get("width")).intValue();
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0;
        }
    }

    public static int m(Context context) {
        if (!com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a(MBridgeConstans.AUTHORITY_GENERAL_DATA) || context == null) {
            return 0;
        }
        try {
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            HashMap n2 = n(context);
            return n2.get("height") == null ? displayMetrics.heightPixels : ((Integer) n2.get("height")).intValue();
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0;
        }
    }

    public static HashMap n(Context context) {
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
            aa.b("SameDiTool", e2.getMessage(), e2);
        }
        return hashMap;
    }

    public static String o(Context context) {
        if (context == null) {
            return f14314f;
        }
        try {
            if (TextUtils.isEmpty(f14314f)) {
                String str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).packageName;
                f14314f = str;
                return str;
            }
            return f14314f;
        } catch (Exception e2) {
            e2.printStackTrace();
            return "";
        }
    }

    public static void p(final Context context) {
        if (context == null) {
            return;
        }
        try {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                a(context);
            } else {
                new Handler(context.getMainLooper()).post(new Runnable() { // from class: com.mbridge.msdk.foundation.tools.w.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        g.a(context);
                    }
                });
            }
        } catch (Exception e2) {
            aa.b("SameDiTool", "", e2);
        }
    }

    public static String q(Context context) {
        if (!com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
            return null;
        }
        if (TextUtils.isEmpty(f14312d)) {
            try {
                f14312d = ai.b(context, "mbridge_ua", "").toString();
            } catch (Throwable th) {
                aa.b("SameDiTool", th.getMessage(), th);
            }
        }
        try {
            if ((Looper.myLooper() == Looper.getMainLooper()) && !MBridgeConstans.DNT_GUA_ON_UI) {
                if (TextUtils.isEmpty(f14312d)) {
                    try {
                        f14312d = WebSettings.getDefaultUserAgent(context);
                    } catch (Throwable unused) {
                    }
                    if (TextUtils.isEmpty(f14312d)) {
                        try {
                            Constructor declaredConstructor = WebSettings.class.getDeclaredConstructor(Context.class, WebView.class);
                            declaredConstructor.setAccessible(true);
                            f14312d = ((WebSettings) declaredConstructor.newInstance(context, null)).getUserAgentString();
                            declaredConstructor.setAccessible(false);
                        } catch (Throwable th2) {
                            th2.printStackTrace();
                        }
                        if (TextUtils.isEmpty(f14312d)) {
                            try {
                                f14312d = new WebView(context).getSettings().getUserAgentString();
                            } catch (Throwable th3) {
                                th3.printStackTrace();
                            }
                        }
                        if (TextUtils.isEmpty(f14312d)) {
                            B();
                        }
                    }
                } else {
                    x(context);
                }
            } else {
                if (TextUtils.isEmpty(f14312d)) {
                    B();
                }
                x(context);
            }
        } catch (Throwable th4) {
            aa.b("SameDiTool", th4.getMessage(), th4);
        }
        y(context);
        return f14312d;
    }

    private static void x(final Context context) {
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
                        if (TextUtils.isEmpty(str) || str.equals(w.f14312d)) {
                            return;
                        }
                        String unused2 = w.f14312d = str;
                        w.y(context);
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
    public static void y(Context context) {
        try {
            ai.a(context, "mbridge_ua", f14312d);
        } catch (Throwable th) {
            aa.b("SameDiTool", th.getMessage(), th);
        }
    }

    public static String l() {
        if (TextUtils.isEmpty(f14312d)) {
            q(com.mbridge.msdk.foundation.controller.b.d().g());
        }
        return f14312d;
    }

    private static void B() {
        String str = Build.VERSION.RELEASE;
        String i2 = i();
        String str2 = Build.DISPLAY;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(i2)) {
            StringBuilder sb = new StringBuilder("Mozilla/5.0 (Linux; Android ");
            sb.append(str);
            sb.append("; ");
            sb.append(i2);
            sb.append(" Build/");
            if (TextUtils.isEmpty(str2)) {
                str2 = "";
            }
            sb.append(str2);
            sb.append(") AppleWebKit/535.19 (KHTML, like Gecko) Chrome/18.0.1025.133 Mobile Safari/535.19");
            f14312d = sb.toString();
            return;
        }
        f14312d = "Mozilla/5.0 (Linux; Android 4.0.4; Galaxy Nexus Build/IMM76B) AppleWebKit/535.19 (KHTML, like Gecko) Chrome/18.0.1025.133 Mobile Safari/535.19";
    }

    public static int r(Context context) {
        try {
            final Context g2 = com.mbridge.msdk.foundation.controller.b.d().g();
            if (!com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                return f14311c;
            }
            if (g2 == null) {
                return f14311c;
            }
            if (f14311c == -1) {
                f14311c = 0;
                return f14311c;
            }
            try {
                Runnable runnable = new Runnable() { // from class: com.mbridge.msdk.foundation.tools.w.3
                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            ConnectivityManager connectivityManager = (ConnectivityManager) g2.getSystemService("connectivity");
                            if (connectivityManager != null && com.mbridge.msdk.foundation.same.a.f13623c) {
                                NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                                if (activeNetworkInfo == null) {
                                    int unused = w.f14311c = 0;
                                    return;
                                }
                                if (activeNetworkInfo.getType() == 1) {
                                    int unused2 = w.f14311c = 9;
                                    return;
                                }
                                TelephonyManager telephonyManager = (TelephonyManager) g2.getSystemService("phone");
                                if (telephonyManager == null) {
                                    int unused3 = w.f14311c = 0;
                                } else {
                                    int unused4 = w.f14311c = w.c(telephonyManager.getNetworkType());
                                }
                            }
                        } catch (Exception e2) {
                            aa.b("SameDiTool", e2.getMessage(), e2);
                            int unused5 = w.f14311c = 0;
                        }
                    }
                };
                if (com.mbridge.msdk.foundation.same.f.b.c().getActiveCount() < 1) {
                    com.mbridge.msdk.foundation.same.f.b.c().execute(runnable);
                }
            } catch (Throwable th) {
                aa.d("SameDiTool", th.getMessage());
            }
            return f14311c;
        } catch (Exception e2) {
            aa.b("SameDiTool", e2.getMessage(), e2);
            f14311c = 0;
            return f14311c;
        }
    }

    public static String a(Context context, int i2) {
        TelephonyManager telephonyManager;
        if (i2 == 0 || i2 == 9) {
            return "";
        }
        try {
            return (!com.mbridge.msdk.foundation.same.a.f13623c || (telephonyManager = (TelephonyManager) context.getSystemService("phone")) == null) ? "" : String.valueOf(telephonyManager.getNetworkType());
        } catch (Throwable th) {
            aa.b("SameDiTool", th.getMessage(), th);
            return "";
        }
    }

    public static String m() {
        try {
        } catch (Throwable th) {
            aa.b("SameDiTool", th.getMessage(), th);
        }
        if (!com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a(MBridgeConstans.AUTHORITY_OTHER)) {
            return "";
        }
        if (TextUtils.isEmpty(f14318j)) {
            new Thread(new Runnable() { // from class: com.mbridge.msdk.foundation.tools.w.4
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        String unused = w.f14318j = TimeZone.getDefault().getDisplayName(false, 0, Locale.ENGLISH);
                    } catch (Throwable th2) {
                        th2.printStackTrace();
                    }
                }
            }).start();
            return f14318j;
        }
        return f14318j;
    }

    public static String n() {
        if (!com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
            return "";
        }
        if (TextUtils.isEmpty(f14313e)) {
            f14313e = o() + "";
        }
        return f14313e;
    }

    public static int o() {
        try {
            return Build.VERSION.SDK_INT;
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0;
        }
    }

    public static int p() {
        if (com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
            return Build.VERSION.SDK_INT;
        }
        return -1;
    }

    public static String a(String str, Context context) {
        try {
        } catch (Exception e2) {
            aa.b("SameDiTool", e2.getMessage(), e2);
        }
        if (!TextUtils.isEmpty(f14320l)) {
            return f14320l;
        }
        if (!TextUtils.isEmpty(str) && context != null) {
            f14320l = context.getPackageManager().getInstallerPackageName(str);
            aa.a("SameDiTool", "PKGSource:" + f14320l);
        }
        return f14320l;
    }

    public static boolean s(Context context) {
        return (context.getResources().getConfiguration().screenLayout & 15) >= 3;
    }

    public static String q() {
        return !com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a(MBridgeConstans.AUTHORITY_GENERAL_DATA) ? "" : Build.MANUFACTURER;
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
    public static String r() {
        FileReader fileReader;
        Throwable th;
        Exception e2;
        if (!com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
            return "";
        }
        if (f14324p > 0) {
            return f14324p + "GB";
        }
        ?? r1 = "/proc/meminfo";
        f14324p = 0;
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
                f14324p = (int) Math.ceil(new Float(Float.valueOf(str).floatValue() / 1048576.0f).doubleValue());
            }
            try {
                fileReader.close();
            } catch (IOException unused) {
            }
            r1.close();
        } catch (Exception e6) {
            e2 = e6;
            aa.b("SameDiTool", e2.getMessage(), e2);
            if (fileReader != null) {
                try {
                    fileReader.close();
                } catch (IOException unused2) {
                }
            }
            if (r1 != 0) {
                r1.close();
            }
            return f14324p + "GB";
        } catch (Throwable th4) {
            th = th4;
            aa.b("SameDiTool", th.getMessage(), th);
            if (fileReader != null) {
                try {
                    fileReader.close();
                } catch (IOException unused3) {
                }
            }
            if (r1 != 0) {
                r1.close();
            }
            return f14324p + "GB";
        }
        return f14324p + "GB";
    }

    public static String t(Context context) {
        if (!com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a(MBridgeConstans.AUTHORITY_GENERAL_DATA) || context == null) {
            return "";
        }
        try {
            return Settings.System.getString(context.getContentResolver(), "time_12_24");
        } catch (Exception e2) {
            aa.b("SameDiTool", e2.getMessage(), e2);
            return "";
        } catch (Throwable th) {
            aa.b("SameDiTool", th.getMessage(), th);
            return "";
        }
    }

    public static String u(Context context) {
        FileReader fileReader;
        if (!com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a(MBridgeConstans.AUTHORITY_GENERAL_DATA) || context == null) {
            return "";
        }
        if (!TextUtils.isEmpty(f14323o)) {
            return f14323o;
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
                            f14323o = formatFileSize;
                            try {
                                bufferedReader2.close();
                            } catch (IOException e2) {
                                aa.b("SameDiTool", e2.getMessage(), e2);
                            }
                            try {
                                fileReader.close();
                            } catch (IOException e3) {
                                aa.b("SameDiTool", e3.getMessage(), e3);
                            }
                            return formatFileSize;
                        } catch (IOException e4) {
                            e = e4;
                            bufferedReader = bufferedReader2;
                            aa.b("SameDiTool", e.getMessage(), e);
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (IOException e5) {
                                    aa.b("SameDiTool", e5.getMessage(), e5);
                                }
                            }
                            if (fileReader != null) {
                                fileReader.close();
                            }
                            return "";
                        } catch (Throwable th) {
                            th = th;
                            bufferedReader = bufferedReader2;
                            aa.b("SameDiTool", th.getMessage(), th);
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (IOException e6) {
                                    aa.b("SameDiTool", e6.getMessage(), e6);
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
                    aa.b("SameDiTool", e8.getMessage(), e8);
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

    public static String s() {
        Context g2;
        long a2;
        long C;
        String w2;
        String str;
        String str2;
        String str3 = "";
        try {
            g2 = com.mbridge.msdk.foundation.controller.b.d().g();
            a2 = v.a();
            C = C();
            w2 = w(g2);
            str = "app_tki_" + a2 + "_" + C + "_" + w2;
            str2 = (String) ai.b(g2, str, "");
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
            jSONObject.put("1", w2);
            jSONObject.put("2", String.valueOf(C));
            jSONObject.put("3", String.valueOf(a2));
            jSONObject.put("4", "");
            jSONObject.put(CampaignEx.CLICKMODE_ON, "");
        } catch (Exception e4) {
            e4.printStackTrace();
        }
        str3 = a.a(jSONObject.toString());
        ai.a(g2, str, str3);
        return str3;
    }

    public static int t() {
        try {
        } catch (Throwable th) {
            aa.b("SameDiTool", th.getMessage(), th);
        }
        if (!com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
            return 0;
        }
        Context g2 = com.mbridge.msdk.foundation.controller.b.d().g();
        long j2 = 0;
        long longValue = ((Long) ai.b(g2, "FreeRamSize", 0L)).longValue();
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - longValue > 1800000 || f14310b == -1) {
            Context g3 = com.mbridge.msdk.foundation.controller.b.d().g();
            if (g3 != null) {
                ActivityManager activityManager = (ActivityManager) g3.getSystemService("activity");
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                activityManager.getMemoryInfo(memoryInfo);
                j2 = memoryInfo.availMem;
            }
            f14310b = Long.valueOf((j2 / 1000) / 1000).intValue();
            ai.a(g2, "FreeRamSize", Long.valueOf(currentTimeMillis));
        }
        return f14310b;
    }

    private static long C() {
        Context g2 = com.mbridge.msdk.foundation.controller.b.d().g();
        if (g2 == null) {
            return 0L;
        }
        ActivityManager activityManager = (ActivityManager) g2.getSystemService("activity");
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        activityManager.getMemoryInfo(memoryInfo);
        return memoryInfo.totalMem;
    }

    public static String u() {
        com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a(MBridgeConstans.AUTHORITY_GENERAL_DATA);
        return "";
    }

    public static int v() {
        if (!com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
            return 0;
        }
        if (f14309a < 1) {
            try {
                Context g2 = com.mbridge.msdk.foundation.controller.b.d().g();
                long longValue = ((Long) ai.b(g2, "TotalRamSize", 0L)).longValue();
                long currentTimeMillis = System.currentTimeMillis();
                if (currentTimeMillis - longValue > 1800000 || f14309a == -1) {
                    f14309a = Long.valueOf((C() / 1000) / 1000).intValue();
                    ai.a(g2, "TotalRamSize", Long.valueOf(currentTimeMillis));
                }
            } catch (Throwable th) {
                aa.b("SameDiTool", th.getMessage(), th);
            }
        }
        return f14309a;
    }

    public static int w() {
        return f14319k;
    }

    private static String D() {
        String str;
        if (!TextUtils.isEmpty(f14322n)) {
            return f14322n;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            Class<?> cls = Class.forName("com.huawei.system.BuildEx");
            str = (String) cls.getMethod("getOsBrand", new Class[0]).invoke(cls, new Object[0]);
        } catch (Throwable th) {
            aa.d("SameDiTool", th.getMessage());
            str = null;
        }
        try {
            if (!TextUtils.isEmpty(str) && str.equals("harmony")) {
                jSONObject.put("osType", str);
                try {
                    Class<?> cls2 = Class.forName("ohos.system.version.SystemVersion");
                    jSONObject.put("version", (String) cls2.getMethod("getVersion", new Class[0]).invoke(cls2, new Object[0]));
                } catch (Throwable th2) {
                    aa.d("SameDiTool", th2.getMessage());
                }
                try {
                    jSONObject.put("pure_state", Settings.Secure.getInt(com.mbridge.msdk.foundation.controller.b.d().g().getContentResolver(), "pure_mode_state", -1));
                } catch (Throwable th3) {
                    aa.d("SameDiTool", th3.getMessage());
                }
                String jSONObject2 = jSONObject.toString();
                if (!TextUtils.isEmpty(jSONObject2)) {
                    jSONObject2 = u.a(jSONObject2);
                }
                f14322n = jSONObject2;
            } else {
                f14322n = DtbConstants.NATIVE_OS_NAME;
            }
        } catch (Throwable th4) {
            aa.d("SameDiTool", th4.getMessage());
        }
        return f14322n;
    }

    public static void d(int i2) {
        v = i2;
    }

    public static int x() {
        return v;
    }

    public static void z() {
        try {
            Object b2 = ai.b(com.mbridge.msdk.foundation.controller.b.d().g(), MBridgeConstans.SP_GA_ID, "");
            Object b3 = ai.b(com.mbridge.msdk.foundation.controller.b.d().g(), MBridgeConstans.SP_GA_ID_LIMIT, 0);
            if (b2 instanceof String) {
                String str = (String) b2;
                if (!TextUtils.isEmpty(str)) {
                    a(str);
                }
                if (b3 instanceof Integer) {
                    a(((Integer) b3).intValue());
                }
            }
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                aa.d("SameDiTool", e2.getMessage());
            }
        }
    }

    public static void c(Context context) {
        try {
            g.b(context);
            n();
            o(context);
            j(context);
            i(context);
            h(context);
            i();
            k();
            g(context);
            m();
            com.mbridge.msdk.foundation.same.a.f13624d = false;
            com.mbridge.msdk.foundation.same.a.f13623c = af.a("android.permission.ACCESS_NETWORK_STATE", context);
            k(context);
            D();
            d();
        } catch (Throwable th) {
            aa.d("SameDiTool", th.getMessage());
        }
    }

    public static int y() {
        try {
        } catch (Exception e2) {
            z = 0;
            aa.d("SameDiTool", e2.getMessage());
        }
        if (!ac.a.f14171a.a("v_a_d_p", false)) {
            return 0;
        }
        if (af.h()) {
            z = 1;
        } else if (af.i()) {
            z = 2;
        } else {
            z = 0;
        }
        return z;
    }
}
