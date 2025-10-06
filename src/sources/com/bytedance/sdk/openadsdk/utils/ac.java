package com.bytedance.sdk.openadsdk.utils;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.Looper;
import android.os.StatFs;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.amazon.device.ads.DtbConstants;
import com.bytedance.sdk.component.widget.SSWebView;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.TimeZone;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: ToolUtils.java */
/* loaded from: classes2.dex */
public class ac {

    /* renamed from: a, reason: collision with root package name */
    private static final ExecutorService f7666a = Executors.newSingleThreadExecutor();

    /* renamed from: b, reason: collision with root package name */
    private static volatile boolean f7667b = false;

    /* renamed from: c, reason: collision with root package name */
    private static final AtomicInteger f7668c = new AtomicInteger(0);

    /* renamed from: d, reason: collision with root package name */
    private static volatile String f7669d = "";

    /* renamed from: e, reason: collision with root package name */
    private static final ReentrantLock f7670e = new ReentrantLock();

    /* renamed from: f, reason: collision with root package name */
    private static String f7671f = null;

    /* renamed from: g, reason: collision with root package name */
    private static String f7672g = null;

    /* renamed from: h, reason: collision with root package name */
    private static String f7673h = null;

    /* renamed from: i, reason: collision with root package name */
    private static final HashSet<String> f7674i = new HashSet<>(Arrays.asList("Asia/Shanghai", "Asia/Urumqi", "Asia/Chongqing", "Asia/Harbin", "Asia/Kashgar"));

    /* renamed from: j, reason: collision with root package name */
    private static final HashSet<String> f7675j;

    public static String a(int i2) {
        if (i2 == 1) {
            return "embeded_ad";
        }
        if (i2 == 2) {
            return "banner_ad";
        }
        if (i2 == 3) {
            return "interaction";
        }
        if (i2 == 4) {
            return "open_ad";
        }
        if (i2 == 5) {
            return "fullscreen_interstitial_ad";
        }
        if (i2 != 7) {
            return null;
        }
        return "rewarded_video";
    }

    public static void a(com.bytedance.sdk.openadsdk.core.model.q qVar, View view) {
    }

    public static String b(int i2) {
        if (i2 == 1) {
            return "embeded_ad_landingpage";
        }
        if (i2 == 2) {
            return "banner_ad_landingpage";
        }
        if (i2 == 3) {
            return "interaction_landingpage";
        }
        if (i2 == 4) {
            return "splash_ad_landingpage";
        }
        if (i2 == 5) {
            return "fullscreen_interstitial_ad";
        }
        if (i2 != 7) {
            return null;
        }
        return "rewarded_video_landingpage";
    }

    public static String c(int i2) {
        return i2 != 1 ? i2 != 2 ? (i2 == 3 || i2 == 4) ? "open_ad" : i2 != 7 ? i2 != 8 ? "embeded_ad" : "fullscreen_interstitial_ad" : "rewarded_video" : "interaction" : "banner_ad";
    }

    public static boolean d(int i2) {
        return i2 == 4;
    }

    public static boolean e(int i2) {
        return i2 == 5;
    }

    public static boolean f(int i2) {
        return i2 == 6;
    }

    public static int g(int i2) {
        if (i2 == 1) {
            return 0;
        }
        if (i2 == 4) {
            return 1;
        }
        if (i2 == 5) {
            return 4;
        }
        if (i2 != 6) {
            return i2;
        }
        return 5;
    }

    static {
        HashSet<String> hashSet = new HashSet<>();
        f7675j = hashSet;
        hashSet.addAll(Arrays.asList("America/Eirunepe", "America/Rio_Branco", "America/Boa_Vista", "America/Campo_Grande", "America/Cuiaba", "America/Manaus", "America/Porto_Velho", "America/Araguaina", "America/Bahia", "America/Belem", "America/Fortaleza", "America/Maceio", "America/Recife", "America/Santarem", "America/Sao_Paulo", "America/Noronha"));
    }

    public static Intent a(Context context, String str) {
        Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(str);
        if (launchIntentForPackage == null) {
            return null;
        }
        if (!launchIntentForPackage.hasCategory("android.intent.category.LAUNCHER")) {
            launchIntentForPackage.addCategory("android.intent.category.LAUNCHER");
        }
        launchIntentForPackage.setPackage(null);
        launchIntentForPackage.addFlags(2097152);
        launchIntentForPackage.addFlags(268435456);
        return launchIntentForPackage;
    }

    public static boolean b(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            return context.getPackageManager().getPackageInfo(str, 0) != null;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static b a(Context context, Intent intent) {
        List<ResolveInfo> queryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 65536);
        if (queryIntentActivities == null || queryIntentActivities.isEmpty()) {
            return new b(null, 0);
        }
        ActivityInfo activityInfo = queryIntentActivities.get(0).activityInfo;
        if (activityInfo != null && !TextUtils.isEmpty(activityInfo.packageName) && !TextUtils.isEmpty(activityInfo.name)) {
            return new b(new ComponentName(activityInfo.packageName, activityInfo.name), queryIntentActivities.size());
        }
        return new b(null, queryIntentActivities.size());
    }

    /* compiled from: ToolUtils.java */
    public static class b {

        /* renamed from: a, reason: collision with root package name */
        public final ComponentName f7681a;

        /* renamed from: b, reason: collision with root package name */
        public final int f7682b;

        public b(ComponentName componentName, int i2) {
            this.f7681a = componentName;
            this.f7682b = i2;
        }
    }

    public static int b(Context context, Intent intent) {
        if (intent == null) {
            return 0;
        }
        try {
            return context.getPackageManager().queryIntentActivities(intent, 65536).size();
        } catch (Throwable unused) {
            return 0;
        }
    }

    public static boolean a() {
        return (com.bytedance.sdk.openadsdk.core.m.a() == null || com.bytedance.sdk.openadsdk.core.m.a().d()) ? false : true;
    }

    public static boolean c(Context context, String str) {
        if (context != null && !TextUtils.isEmpty(str)) {
            try {
                Intent intent = new Intent("android.intent.action.DIAL", Uri.parse("tel:" + Uri.encode(str)));
                if (!(context instanceof Activity)) {
                    intent.setFlags(268435456);
                }
                com.bytedance.sdk.component.utils.b.a(context, intent, null);
                return true;
            } catch (Exception unused) {
            }
        }
        return false;
    }

    public static String a(com.bytedance.sdk.openadsdk.core.model.q qVar) {
        if (qVar == null) {
            return null;
        }
        try {
            return c(qVar.aS());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static int a(String str) {
        str.hashCode();
        switch (str) {
            case "banner_ad":
                return 2;
            case "rewarded_video":
                return 7;
            case "open_ad":
            case "cache_splash_ad":
                return 4;
            case "fullscreen_interstitial_ad":
                return 5;
            case "interaction":
                return 3;
            default:
                return 1;
        }
    }

    public static String b() {
        String b2;
        String str = "unKnow";
        com.bytedance.sdk.openadsdk.multipro.c.a(com.bytedance.sdk.openadsdk.core.o.a());
        try {
            if (com.bytedance.sdk.openadsdk.multipro.b.c()) {
                b2 = com.bytedance.sdk.openadsdk.multipro.d.a.b("sp_multi_ua_data", "android_system_ua", "unKnow");
            } else {
                b2 = com.bytedance.sdk.openadsdk.core.c.a(com.bytedance.sdk.openadsdk.core.o.a()).b("android_system_ua", "unKnow");
            }
        } catch (Exception unused) {
        }
        if (b2 != null && !"unKnow".equals(b2)) {
            return b2;
        }
        FutureTask futureTask = new FutureTask(new a(2));
        f7666a.execute(futureTask);
        str = (String) futureTask.get(500L, TimeUnit.MILLISECONDS);
        com.bytedance.sdk.component.utils.l.e("getUA", " getAndroidSystemUA userAgent" + str);
        return str;
    }

    public static String c() {
        if (!TextUtils.isEmpty(f7669d)) {
            return f7669d;
        }
        com.bytedance.sdk.openadsdk.multipro.c.a(com.bytedance.sdk.openadsdk.core.o.a());
        f7669d = com.bytedance.sdk.openadsdk.core.h.a("sdk_local_web_ua", 86400000L);
        if (TextUtils.isEmpty(f7669d)) {
            ReentrantLock reentrantLock = f7670e;
            try {
                if (reentrantLock.tryLock()) {
                    try {
                        if (TextUtils.isEmpty(f7669d)) {
                            f7669d = WebSettings.getDefaultUserAgent(com.bytedance.sdk.openadsdk.core.o.a());
                        }
                        com.bytedance.sdk.openadsdk.core.h.a("sdk_local_web_ua", f7669d);
                        reentrantLock.unlock();
                    } catch (Exception e2) {
                        com.bytedance.sdk.component.utils.l.c("TTAD.ToolUtils", "", e2);
                        return f7669d;
                    } catch (NoClassDefFoundError e3) {
                        com.bytedance.sdk.component.utils.l.c("TTAD.ToolUtils", "", e3);
                        return f7669d;
                    }
                }
            } finally {
                f7670e.unlock();
            }
        }
        return f7669d;
    }

    /* compiled from: ToolUtils.java */
    /* renamed from: com.bytedance.sdk.openadsdk.utils.ac$1, reason: invalid class name */
    static class AnonymousClass1 implements Runnable {
        AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (TextUtils.isEmpty(ac.f7669d)) {
                    SSWebView sSWebView = new SSWebView(com.bytedance.sdk.openadsdk.core.o.a());
                    sSWebView.setWebViewClient(new SSWebView.a());
                    String unused = ac.f7669d = sSWebView.getUserAgentString();
                }
            } catch (Exception e2) {
                com.bytedance.sdk.component.utils.l.c("TTAD.ToolUtils", "", e2);
            } catch (NoClassDefFoundError e3) {
                com.bytedance.sdk.component.utils.l.c("TTAD.ToolUtils", "", e3);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String w() {
        try {
            WebView webView = new WebView(com.bytedance.sdk.openadsdk.core.o.a());
            webView.setWebViewClient(new SSWebView.a());
            String userAgentString = webView.getSettings().getUserAgentString();
            if (userAgentString != null && !"unKnow".equals(userAgentString)) {
                if (com.bytedance.sdk.openadsdk.multipro.b.c()) {
                    com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_multi_ua_data", "webview_ua", userAgentString);
                } else {
                    com.bytedance.sdk.openadsdk.core.c.a(com.bytedance.sdk.openadsdk.core.o.a()).a("webview_ua", userAgentString);
                }
            }
            return userAgentString;
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.l.e("getUA", "e:" + th.getMessage());
            return "unKnow";
        }
    }

    /* compiled from: ToolUtils.java */
    public static class a implements Callable<String> {

        /* renamed from: a, reason: collision with root package name */
        private final int f7677a;

        a(int i2) {
            this.f7677a = i2;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public synchronized String call() throws Exception {
            String str;
            str = "unKnow";
            int i2 = this.f7677a;
            if (i2 == 1) {
                str = c();
            } else if (i2 == 2) {
                str = b();
            }
            return str;
        }

        private String b() {
            String str;
            Throwable th;
            try {
                str = System.getProperty("http.agent");
                if (str != null) {
                    try {
                        if (!"unKnow".equals(str)) {
                            if (com.bytedance.sdk.openadsdk.multipro.b.c()) {
                                com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_multi_ua_data", "android_system_ua", str);
                            } else {
                                com.bytedance.sdk.openadsdk.core.c.a(com.bytedance.sdk.openadsdk.core.o.a()).a("android_system_ua", str);
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        com.bytedance.sdk.component.utils.l.e("getUA", "e:" + th.getMessage());
                        return str;
                    }
                }
            } catch (Throwable th3) {
                str = "unKnow";
                th = th3;
            }
            return str;
        }

        private synchronized String c() {
            final String[] strArr;
            strArr = new String[]{"unKnow"};
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            aa.a(new Runnable() { // from class: com.bytedance.sdk.openadsdk.utils.ac.a.1
                @Override // java.lang.Runnable
                public void run() {
                    strArr[0] = ac.w();
                    com.bytedance.sdk.component.utils.l.b("getUA", "webview ua：" + strArr[0]);
                    countDownLatch.countDown();
                }
            });
            try {
                countDownLatch.await(2L, TimeUnit.SECONDS);
            } catch (InterruptedException e2) {
                com.bytedance.sdk.component.utils.l.e("TTAD.ToolUtils", e2.getMessage());
            }
            return strArr[0];
        }
    }

    public static String d() {
        return r.a();
    }

    public static synchronized String e() {
        String str;
        Context a2;
        synchronized (ac.class) {
            if (TextUtils.isEmpty(f7671f) && (a2 = com.bytedance.sdk.openadsdk.core.o.a()) != null) {
                try {
                    f7671f = a2.getPackageName();
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.l.c("TTAD.ToolUtils", "ToolUtils getPackageName throws exception :", th);
                }
            }
            str = f7671f;
        }
        return str;
    }

    public static synchronized String f() {
        String str;
        synchronized (ac.class) {
            if (TextUtils.isEmpty(f7672g) && com.bytedance.sdk.openadsdk.core.o.a() != null) {
                try {
                    PackageInfo packageInfo = com.bytedance.sdk.openadsdk.core.o.a().getPackageManager().getPackageInfo(e(), 0);
                    f7672g = String.valueOf(packageInfo.versionCode);
                    f7673h = packageInfo.versionName;
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.l.c("TTAD.ToolUtils", "ToolUtils getVersionCode throws exception :", th);
                }
            }
            str = f7672g;
        }
        return str;
    }

    public static synchronized String g() {
        String str;
        synchronized (ac.class) {
            if (TextUtils.isEmpty(f7673h) && com.bytedance.sdk.openadsdk.core.o.a() != null) {
                try {
                    PackageInfo packageInfo = com.bytedance.sdk.openadsdk.core.o.a().getPackageManager().getPackageInfo(e(), 0);
                    f7672g = String.valueOf(packageInfo.versionCode);
                    f7673h = packageInfo.versionName;
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.l.c("TTAD.ToolUtils", "ToolUtils getVersionName throws exception :", th);
                }
            }
            str = f7673h;
        }
        return str;
    }

    public static String a(Context context) {
        String b2 = com.bytedance.sdk.openadsdk.core.c.a(context).b("total_memory", (String) null);
        if (b2 == null || b(b2) <= 0) {
            b2 = c("MemTotal");
            if (b(b2) <= 0) {
                b2 = h();
            }
            com.bytedance.sdk.openadsdk.core.c.a(context).a("total_memory", b2);
        }
        return b2;
    }

    public static long b(String str) {
        try {
            return Long.parseLong(str);
        } catch (Throwable unused) {
            return 0L;
        }
    }

    public static String h() {
        try {
            ActivityManager activityManager = (ActivityManager) com.bytedance.sdk.openadsdk.core.o.a().getSystemService("activity");
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            activityManager.getMemoryInfo(memoryInfo);
            if (memoryInfo.totalMem > 0) {
                return String.valueOf(memoryInfo.totalMem / 1024);
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static String b(Context context) {
        return com.bytedance.sdk.openadsdk.core.c.a(context).b("total_memory", "0");
    }

    public static String i() {
        return c("MemTotal");
    }

    public static String c(String str) {
        FileReader fileReader;
        BufferedReader bufferedReader;
        String readLine;
        try {
            fileReader = new FileReader("/proc/meminfo");
            try {
                bufferedReader = new BufferedReader(fileReader, 4096);
                do {
                    try {
                        readLine = bufferedReader.readLine();
                        if (readLine == null) {
                            break;
                        }
                    } catch (Throwable th) {
                        th = th;
                        try {
                            com.bytedance.sdk.component.utils.l.e("TTAD.ToolUtils", th.getMessage());
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (Exception unused) {
                                }
                            }
                            if (fileReader != null) {
                                try {
                                    fileReader.close();
                                } catch (Exception unused2) {
                                }
                            }
                            return null;
                        } finally {
                        }
                    }
                } while (!readLine.contains(str));
                if (readLine == null) {
                    try {
                        bufferedReader.close();
                    } catch (Exception unused3) {
                    }
                    try {
                        fileReader.close();
                    } catch (Exception unused4) {
                    }
                    return null;
                }
                String[] split = readLine.split("\\s+");
                com.bytedance.sdk.component.utils.l.b("ToolUtils", "getTotalMemory = " + split[1]);
                String str2 = split[1];
                try {
                    bufferedReader.close();
                } catch (Exception unused5) {
                }
                try {
                    fileReader.close();
                } catch (Exception unused6) {
                }
                return str2;
            } catch (Throwable th2) {
                th = th2;
                bufferedReader = null;
            }
        } catch (Throwable th3) {
            th = th3;
            fileReader = null;
            bufferedReader = null;
        }
    }

    public static long c(Context context) {
        return com.bytedance.sdk.openadsdk.core.c.a(context).b("total_internal_storage", 0L).longValue();
    }

    public static long j() {
        try {
            StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
            return statFs.getBlockCountLong() * statFs.getBlockSizeLong();
        } catch (Throwable unused) {
            return 0L;
        }
    }

    public static long d(Context context) {
        return com.bytedance.sdk.openadsdk.core.c.a(context).b("free_internal_storage", 0L).longValue();
    }

    public static long e(Context context) {
        return com.bytedance.sdk.openadsdk.core.c.a(context).b("total_sdcard_storage", 0L).longValue();
    }

    public static long k() {
        try {
            if (!x()) {
                return 0L;
            }
            StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
            return statFs.getBlockCount() * statFs.getBlockSize();
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.l.e("TTAD.ToolUtils", th.getMessage());
            return 0L;
        }
    }

    private static boolean x() {
        try {
            return "mounted".equals(Environment.getExternalStorageState());
        } catch (Throwable unused) {
            return false;
        }
    }

    public static int f(Context context) {
        return com.bytedance.sdk.openadsdk.core.c.a(context).b("is_root", -1);
    }

    public static boolean l() {
        try {
            if (!new File("/system/bin/su").exists()) {
                if (!new File("/system/xbin/su").exists()) {
                    return false;
                }
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static String d(String str) {
        return a(str, false);
    }

    public static String a(String str, boolean z) {
        String str2;
        String G = com.bytedance.sdk.openadsdk.core.o.d().G();
        if (TextUtils.isEmpty(G)) {
            int p2 = p();
            if (p2 == 1) {
                str2 = "https://pangolin16.sgsnssdk.com" + str;
            } else if (p2 == 2) {
                str2 = "https://pangolin16.sgsnssdk.com" + str;
            } else {
                str2 = "https://pangolin16.isnssdk.com" + str;
            }
            if (!z) {
                return z.a(str2);
            }
            return l(str2);
        }
        String str3 = DtbConstants.HTTPS + G + str;
        if (z.a() && !z) {
            str3 = z.a(str3);
        }
        return z ? l(str3) : str3;
    }

    private static String l(String str) {
        try {
            return Uri.parse(str).buildUpon().appendQueryParameter("aid", "1371").appendQueryParameter("device_platform", DtbConstants.NATIVE_OS_NAME).appendQueryParameter("version_code", f()).toString();
        } catch (Exception e2) {
            com.bytedance.sdk.component.utils.l.e("TTAD.ToolUtils", e2.getMessage());
            return str;
        }
    }

    public static String e(String str) {
        if (TextUtils.isEmpty(str)) {
            str = com.bytedance.sdk.openadsdk.core.o.d().H();
        }
        if (TextUtils.isEmpty(str)) {
            return p() == 2 ? "https://log.sgsnssdk.com/service/2/app_log/" : "https://log-mva.isnssdk.com/service/2/app_log/";
        }
        if (str.startsWith("http")) {
            return str;
        }
        return DtbConstants.HTTPS + str;
    }

    public static String m() {
        return String.format("https://%s", "log.byteoversea.com/service/2/app_log_test/");
    }

    public static String n() {
        int p2 = p();
        return (p2 == 1 || p2 == 2) ? "https://sf16-static.i18n-pglstatp.com/obj/ad-pattern-sg/renderer/package_sg.json" : "https://sf16-static.i18n-pglstatp.com/obj/ad-pattern-va/renderer/package_va.json";
    }

    public static String o() {
        try {
            return TimeZone.getDefault().getID();
        } catch (Exception e2) {
            com.bytedance.sdk.component.utils.l.e("TTAD.ToolUtils", e2.toString());
            return "";
        }
    }

    public static int p() {
        try {
            String id = TimeZone.getDefault().getID();
            if (f7674i.contains(id)) {
                return 2;
            }
            if (id != null && id.startsWith("Asia/")) {
                return 2;
            }
            if (id != null && id.startsWith("Europe/")) {
                return 4;
            }
            if (id != null && id.startsWith("America/")) {
                if (!f7675j.contains(id)) {
                    return 5;
                }
            }
            return 3;
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.l.e("TTAD.ToolUtils", th.toString());
            return 0;
        }
    }

    public static String g(Context context) {
        Locale locale;
        try {
            if (Build.VERSION.SDK_INT >= 24) {
                locale = context.getResources().getConfiguration().getLocales().get(0);
            } else {
                locale = Locale.getDefault();
            }
            return locale.getLanguage() + "_" + locale.getCountry();
        } catch (Exception e2) {
            com.bytedance.sdk.component.utils.l.e("TTAD.ToolUtils", e2.toString());
            return "";
        }
    }

    public static int q() {
        int rawOffset = TimeZone.getDefault().getRawOffset() / 3600000;
        if (rawOffset < -12) {
            rawOffset = -12;
        }
        if (rawOffset > 12) {
            return 12;
        }
        return rawOffset;
    }

    public static String r() {
        int i2 = -q();
        if (i2 >= 0) {
            return "Etc/GMT+" + i2;
        }
        return "Etc/GMT" + i2;
    }

    public static JSONObject a(boolean z, com.bytedance.sdk.openadsdk.core.model.q qVar, long j2, long j3, String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(CampaignEx.JSON_KEY_CREATIVE_ID, qVar.Y());
            jSONObject.put("load_time", j2);
            com.bykv.vk.openvk.component.video.api.c.b K = qVar.K();
            if (K != null) {
                jSONObject.put(CampaignEx.JSON_KEY_VIDEO_SIZE, K.e());
                jSONObject.put(CampaignEx.JSON_KEY_VIDEO_RESOLUTION, K.i());
            }
            if (!z) {
                jSONObject.put("error_code", j3);
                if (TextUtils.isEmpty(str)) {
                    str = "unknown";
                }
                jSONObject.put("error_message", str);
            }
        } catch (JSONException e2) {
            com.bytedance.sdk.component.utils.l.c("TTAD.ToolUtils", "getVideoDownload json error", e2);
        }
        return jSONObject;
    }

    public static JSONObject a(com.bytedance.sdk.openadsdk.core.model.q qVar, long j2, com.bykv.vk.openvk.component.video.api.a aVar) {
        if (qVar == null) {
            return new JSONObject();
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(CampaignEx.JSON_KEY_CREATIVE_ID, qVar.Y());
            jSONObject.put("buffers_time", j2);
            com.bykv.vk.openvk.component.video.api.c.b K = qVar.K();
            if (K != null) {
                jSONObject.put(CampaignEx.JSON_KEY_VIDEO_SIZE, K.e());
                jSONObject.put(CampaignEx.JSON_KEY_VIDEO_RESOLUTION, K.i());
            }
            a(jSONObject, aVar);
        } catch (JSONException e2) {
            com.bytedance.sdk.component.utils.l.c("TTAD.ToolUtils", "getVideoAction json error", e2);
        }
        return jSONObject;
    }

    private static void a(JSONObject jSONObject, com.bykv.vk.openvk.component.video.api.a aVar) {
        if (jSONObject.has(CampaignEx.JSON_KEY_VIDEO_RESOLUTION) || aVar == null) {
            return;
        }
        try {
            jSONObject.put(CampaignEx.JSON_KEY_VIDEO_RESOLUTION, String.format(Locale.getDefault(), "%d×%d", Integer.valueOf(aVar.d()), Integer.valueOf(aVar.e())));
        } catch (Throwable unused) {
        }
    }

    public static boolean f(String str) {
        try {
            return Pattern.compile("[一-龥]").matcher(str).find();
        } catch (Throwable unused) {
            return false;
        }
    }

    public static void a(com.bytedance.sdk.openadsdk.core.model.q qVar, String str) {
        if (qVar != null) {
            try {
                String P = qVar.P();
                if (TextUtils.isEmpty(P) && qVar.ab() != null && qVar.ab().c() == 1 && !TextUtils.isEmpty(qVar.ab().b())) {
                    P = qVar.ab().b();
                }
                String str2 = P;
                if (TextUtils.isEmpty(str2)) {
                    return;
                }
                com.bytedance.sdk.openadsdk.core.z.a(com.bytedance.sdk.openadsdk.core.o.a(), str2, qVar, a(str), str, false);
            } catch (Throwable unused) {
            }
        }
    }

    public static boolean b(com.bytedance.sdk.openadsdk.core.model.q qVar) {
        if (qVar == null) {
            return true;
        }
        int b2 = com.bytedance.sdk.openadsdk.core.o.d().b(qVar.aZ());
        int c2 = com.bytedance.sdk.component.utils.o.c(com.bytedance.sdk.openadsdk.core.o.a());
        if (b2 == 1) {
            return d(c2);
        }
        if (b2 == 2) {
            return e(c2) || d(c2) || f(c2);
        }
        if (b2 != 3) {
            return b2 != 5 || d(c2) || f(c2);
        }
        return false;
    }

    public static boolean h(Context context) {
        if (context == null) {
            throw new IllegalArgumentException("params context is null");
        }
        boolean z = context.getApplicationInfo().targetSdkVersion >= 30 && Build.VERSION.SDK_INT >= 30 && context.checkSelfPermission("android.permission.QUERY_ALL_PACKAGES") != 0;
        StringBuilder sb = new StringBuilder("can query all package = ");
        sb.append(!z);
        com.bytedance.sdk.component.utils.l.c("TTAD.ToolUtils", sb.toString());
        return !z;
    }

    public static String g(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        if (str.contains("KLLK")) {
            return str.replace("KLLK", "OPPO");
        }
        return str.contains("kllk") ? str.replace("kllk", "oppo") : "";
    }

    public static void a(String str, String str2, Context context) {
        int i2;
        if (TextUtils.isEmpty(str2) || !i(context)) {
            return;
        }
        int length = str2.length();
        int i3 = 1;
        if (length % 3572 == 0) {
            i2 = length / 3572;
        } else {
            i2 = (length / 3572) + 1;
        }
        int i4 = 3572;
        int i5 = 0;
        while (i3 <= i2) {
            if (i4 < length) {
                Log.d(str, i2 + "-" + i3 + ":" + str2.substring(i5, i4));
                i3++;
                i5 = i4;
                i4 += 3572;
            } else {
                Log.d(str, i2 + "-" + i3 + ":" + str2.substring(i5));
                return;
            }
        }
    }

    public static boolean i(Context context) {
        if (context == null) {
            return false;
        }
        try {
            return (context.getApplicationInfo().flags & 2) != 0;
        } catch (Exception unused) {
            return false;
        }
    }

    public static long j(Context context) {
        int i2 = -1;
        try {
            i2 = context.getApplicationInfo().targetSdkVersion;
            com.bytedance.sdk.component.utils.l.b("TTAD.ToolUtils", "targetSdkVersion = ", Integer.valueOf(i2));
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.l.e("TTAD.ToolUtils", th.getMessage());
        }
        return i2;
    }

    public static long k(Context context) {
        int i2 = -1;
        try {
            if (Build.VERSION.SDK_INT >= 24) {
                i2 = context.getApplicationInfo().minSdkVersion;
                com.bytedance.sdk.component.utils.l.b("TTAD.ToolUtils", "minSdkVersion = ", Integer.valueOf(i2));
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.l.e("TTAD.ToolUtils", th.getMessage());
        }
        return i2;
    }

    public static void h(final String str) {
        com.bytedance.sdk.openadsdk.j.b.a();
        com.bytedance.sdk.openadsdk.j.b.a("reportMultiLog", false, new com.bytedance.sdk.openadsdk.j.a() { // from class: com.bytedance.sdk.openadsdk.utils.ac.2
            @Override // com.bytedance.sdk.openadsdk.j.a
            public com.bytedance.sdk.openadsdk.j.a.a getLogStats() throws Exception {
                if (ac.f7667b || !com.bytedance.sdk.openadsdk.core.o.d().W()) {
                    return null;
                }
                boolean unused = ac.f7667b = true;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("error", str);
                return com.bytedance.sdk.openadsdk.j.a.b.b().a("reportMultiLog").b(jSONObject.toString());
            }
        });
    }

    public static boolean i(String str) {
        if (com.bytedance.sdk.openadsdk.core.l.e()) {
            return true;
        }
        com.bytedance.sdk.component.utils.l.d("You must use method '" + str + "' after initialization, please check.");
        return false;
    }

    public static void j(String str) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            return;
        }
        com.bytedance.sdk.component.utils.l.d("You should use method '" + str + "' on the asynchronous thread,it may cause anr, please check.");
    }

    public static int l(Context context) {
        return g(com.bytedance.sdk.component.utils.v.a(context, 0L));
    }

    public static boolean s() {
        return f7668c.get() == 1;
    }

    public static void m(Context context) {
        try {
            AtomicInteger atomicInteger = f7668c;
            if (atomicInteger.get() != 0) {
                return;
            }
            AccessibilityManager accessibilityManager = (AccessibilityManager) context.getSystemService("accessibility");
            boolean isEnabled = accessibilityManager.isEnabled();
            boolean isTouchExplorationEnabled = accessibilityManager.isTouchExplorationEnabled();
            if (isEnabled && isTouchExplorationEnabled) {
                atomicInteger.set(1);
                com.bytedance.sdk.openadsdk.j.b.a().b();
            } else {
                atomicInteger.set(2);
            }
        } catch (Exception unused) {
            f7668c.set(2);
        }
    }

    public static boolean h(int i2) {
        if (i2 <= 0) {
            return false;
        }
        if (i2 >= 100) {
            return true;
        }
        int nextInt = new Random(System.currentTimeMillis()).nextInt(100) + 1;
        com.bytedance.sdk.component.utils.l.b("TTAD.ToolUtils", "isMatchProbability: " + nextInt + "/" + i2);
        return nextInt <= i2;
    }

    public static void a(StringBuilder sb, String str, String str2) {
        int indexOf;
        if (sb == null || TextUtils.isEmpty(str) || (indexOf = sb.indexOf(str)) <= 0) {
            return;
        }
        sb.replace(indexOf, str.length() + indexOf, str2);
    }
}
