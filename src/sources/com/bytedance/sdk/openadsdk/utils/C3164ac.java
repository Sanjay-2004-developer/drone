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
import com.bykv.p106vk.openvk.component.video.api.InterfaceC1919a;
import com.bykv.p106vk.openvk.component.video.api.p123c.C1926b;
import com.bytedance.sdk.component.utils.C2518b;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.component.utils.C2531o;
import com.bytedance.sdk.component.utils.C2538v;
import com.bytedance.sdk.component.widget.SSWebView;
import com.bytedance.sdk.openadsdk.core.C2883c;
import com.bytedance.sdk.openadsdk.core.C2922h;
import com.bytedance.sdk.openadsdk.core.C2926l;
import com.bytedance.sdk.openadsdk.core.C2927m;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.core.C3048z;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.multipro.C3136b;
import com.bytedance.sdk.openadsdk.multipro.C3138c;
import com.bytedance.sdk.openadsdk.multipro.p277d.C3141a;
import com.bytedance.sdk.openadsdk.p264j.C3095b;
import com.bytedance.sdk.openadsdk.p264j.InterfaceC3091a;
import com.bytedance.sdk.openadsdk.p264j.p265a.C3093b;
import com.bytedance.sdk.openadsdk.p264j.p265a.InterfaceC3092a;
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
/* renamed from: com.bytedance.sdk.openadsdk.utils.ac */
/* loaded from: classes2.dex */
public class C3164ac {

    /* renamed from: a */
    private static final ExecutorService f13034a = Executors.newSingleThreadExecutor();

    /* renamed from: b */
    private static volatile boolean f13035b = false;

    /* renamed from: c */
    private static final AtomicInteger f13036c = new AtomicInteger(0);

    /* renamed from: d */
    private static volatile String f13037d = "";

    /* renamed from: e */
    private static final ReentrantLock f13038e = new ReentrantLock();

    /* renamed from: f */
    private static String f13039f = null;

    /* renamed from: g */
    private static String f13040g = null;

    /* renamed from: h */
    private static String f13041h = null;

    /* renamed from: i */
    private static final HashSet<String> f13042i = new HashSet<>(Arrays.asList("Asia/Shanghai", "Asia/Urumqi", "Asia/Chongqing", "Asia/Harbin", "Asia/Kashgar"));

    /* renamed from: j */
    private static final HashSet<String> f13043j;

    /* renamed from: a */
    public static String m18274a(int i2) {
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

    /* renamed from: a */
    public static void m18280a(AbstractC2944q abstractC2944q, View view) {
    }

    /* renamed from: b */
    public static String m18290b(int i2) {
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

    /* renamed from: c */
    public static String m18296c(int i2) {
        return i2 != 1 ? i2 != 2 ? (i2 == 3 || i2 == 4) ? "open_ad" : i2 != 7 ? i2 != 8 ? "embeded_ad" : "fullscreen_interstitial_ad" : "rewarded_video" : "interaction" : "banner_ad";
    }

    /* renamed from: d */
    public static boolean m18302d(int i2) {
        return i2 == 4;
    }

    /* renamed from: e */
    public static boolean m18306e(int i2) {
        return i2 == 5;
    }

    /* renamed from: f */
    public static boolean m18309f(int i2) {
        return i2 == 6;
    }

    /* renamed from: g */
    public static int m18311g(int i2) {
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
        f13043j = hashSet;
        hashSet.addAll(Arrays.asList("America/Eirunepe", "America/Rio_Branco", "America/Boa_Vista", "America/Campo_Grande", "America/Cuiaba", "America/Manaus", "America/Porto_Velho", "America/Araguaina", "America/Bahia", "America/Belem", "America/Fortaleza", "America/Maceio", "America/Recife", "America/Santarem", "America/Sao_Paulo", "America/Noronha"));
    }

    /* renamed from: a */
    public static Intent m18272a(Context context, String str) {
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

    /* renamed from: b */
    public static boolean m18292b(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            return context.getPackageManager().getPackageInfo(str, 0) != null;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: a */
    public static b m18273a(Context context, Intent intent) {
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
    /* renamed from: com.bytedance.sdk.openadsdk.utils.ac$b */
    public static class b {

        /* renamed from: a */
        public final ComponentName f13049a;

        /* renamed from: b */
        public final int f13050b;

        public b(ComponentName componentName, int i2) {
            this.f13049a = componentName;
            this.f13050b = i2;
        }
    }

    /* renamed from: b */
    public static int m18287b(Context context, Intent intent) {
        if (intent == null) {
            return 0;
        }
        try {
            return context.getPackageManager().queryIntentActivities(intent, 65536).size();
        } catch (Throwable unused) {
            return 0;
        }
    }

    /* renamed from: a */
    public static boolean m18285a() {
        return (C2927m.m15965a() == null || C2927m.m15965a().m15969d()) ? false : true;
    }

    /* renamed from: c */
    public static boolean m18298c(Context context, String str) {
        if (context != null && !TextUtils.isEmpty(str)) {
            try {
                Intent intent = new Intent("android.intent.action.DIAL", Uri.parse("tel:" + Uri.encode(str)));
                if (!(context instanceof Activity)) {
                    intent.setFlags(268435456);
                }
                C2518b.m13432a(context, intent, null);
                return true;
            } catch (Exception unused) {
            }
        }
        return false;
    }

    /* renamed from: a */
    public static String m18276a(AbstractC2944q abstractC2944q) {
        if (abstractC2944q == null) {
            return null;
        }
        try {
            return m18296c(abstractC2944q.mo16293aS());
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static int m18271a(String str) {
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

    /* renamed from: b */
    public static String m18289b() {
        String m15600b;
        String str = "unKnow";
        C3138c.m18082a(C2985o.m16723a());
        try {
            if (C3136b.m18071c()) {
                m15600b = C3141a.m18112b("sp_multi_ua_data", "android_system_ua", "unKnow");
            } else {
                m15600b = C2883c.m15594a(C2985o.m16723a()).m15600b("android_system_ua", "unKnow");
            }
        } catch (Exception unused) {
        }
        if (m15600b != null && !"unKnow".equals(m15600b)) {
            return m15600b;
        }
        FutureTask futureTask = new FutureTask(new a(2));
        f13034a.execute(futureTask);
        str = (String) futureTask.get(500L, TimeUnit.MILLISECONDS);
        C2528l.m13490e("getUA", " getAndroidSystemUA userAgent" + str);
        return str;
    }

    /* renamed from: c */
    public static String m18295c() {
        if (!TextUtils.isEmpty(f13037d)) {
            return f13037d;
        }
        C3138c.m18082a(C2985o.m16723a());
        f13037d = C2922h.m15895a("sdk_local_web_ua", 86400000L);
        if (TextUtils.isEmpty(f13037d)) {
            ReentrantLock reentrantLock = f13038e;
            try {
                if (reentrantLock.tryLock()) {
                    try {
                        if (TextUtils.isEmpty(f13037d)) {
                            f13037d = WebSettings.getDefaultUserAgent(C2985o.m16723a());
                        }
                        C2922h.m15899a("sdk_local_web_ua", f13037d);
                        reentrantLock.unlock();
                    } catch (Exception e2) {
                        C2528l.m13483c("TTAD.ToolUtils", "", e2);
                        return f13037d;
                    } catch (NoClassDefFoundError e3) {
                        C2528l.m13483c("TTAD.ToolUtils", "", e3);
                        return f13037d;
                    }
                }
            } finally {
                f13038e.unlock();
            }
        }
        return f13037d;
    }

    /* compiled from: ToolUtils.java */
    /* renamed from: com.bytedance.sdk.openadsdk.utils.ac$1, reason: invalid class name */
    static class AnonymousClass1 implements Runnable {
        AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (TextUtils.isEmpty(C3164ac.f13037d)) {
                    SSWebView sSWebView = new SSWebView(C2985o.m16723a());
                    sSWebView.setWebViewClient(new SSWebView.C2543a());
                    String unused = C3164ac.f13037d = sSWebView.getUserAgentString();
                }
            } catch (Exception e2) {
                C2528l.m13483c("TTAD.ToolUtils", "", e2);
            } catch (NoClassDefFoundError e3) {
                C2528l.m13483c("TTAD.ToolUtils", "", e3);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: w */
    public static String m18342w() {
        try {
            WebView webView = new WebView(C2985o.m16723a());
            webView.setWebViewClient(new SSWebView.C2543a());
            String userAgentString = webView.getSettings().getUserAgentString();
            if (userAgentString != null && !"unKnow".equals(userAgentString)) {
                if (C3136b.m18071c()) {
                    C3141a.m18106a("sp_multi_ua_data", "webview_ua", userAgentString);
                } else {
                    C2883c.m15594a(C2985o.m16723a()).m15597a("webview_ua", userAgentString);
                }
            }
            return userAgentString;
        } catch (Throwable th) {
            C2528l.m13490e("getUA", "e:" + th.getMessage());
            return "unKnow";
        }
    }

    /* compiled from: ToolUtils.java */
    /* renamed from: com.bytedance.sdk.openadsdk.utils.ac$a */
    public static class a implements Callable<String> {

        /* renamed from: a */
        private final int f13045a;

        a(int i2) {
            this.f13045a = i2;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public synchronized String call() throws Exception {
            String str;
            str = "unKnow";
            int i2 = this.f13045a;
            if (i2 == 1) {
                str = m18345c();
            } else if (i2 == 2) {
                str = m18344b();
            }
            return str;
        }

        /* renamed from: b */
        private String m18344b() {
            String str;
            Throwable th;
            try {
                str = System.getProperty("http.agent");
                if (str != null) {
                    try {
                        if (!"unKnow".equals(str)) {
                            if (C3136b.m18071c()) {
                                C3141a.m18106a("sp_multi_ua_data", "android_system_ua", str);
                            } else {
                                C2883c.m15594a(C2985o.m16723a()).m15597a("android_system_ua", str);
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        C2528l.m13490e("getUA", "e:" + th.getMessage());
                        return str;
                    }
                }
            } catch (Throwable th3) {
                str = "unKnow";
                th = th3;
            }
            return str;
        }

        /* renamed from: c */
        private synchronized String m18345c() {
            final String[] strArr;
            strArr = new String[]{"unKnow"};
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            C3162aa.m18253a(new Runnable() { // from class: com.bytedance.sdk.openadsdk.utils.ac.a.1
                @Override // java.lang.Runnable
                public void run() {
                    strArr[0] = C3164ac.m18342w();
                    C2528l.m13477b("getUA", "webview ua：" + strArr[0]);
                    countDownLatch.countDown();
                }
            });
            try {
                countDownLatch.await(2L, TimeUnit.SECONDS);
            } catch (InterruptedException e2) {
                C2528l.m13490e("TTAD.ToolUtils", e2.getMessage());
            }
            return strArr[0];
        }
    }

    /* renamed from: d */
    public static String m18300d() {
        return C3183r.m18451a();
    }

    /* renamed from: e */
    public static synchronized String m18304e() {
        String str;
        Context m16723a;
        synchronized (C3164ac.class) {
            if (TextUtils.isEmpty(f13039f) && (m16723a = C2985o.m16723a()) != null) {
                try {
                    f13039f = m16723a.getPackageName();
                } catch (Throwable th) {
                    C2528l.m13483c("TTAD.ToolUtils", "ToolUtils getPackageName throws exception :", th);
                }
            }
            str = f13039f;
        }
        return str;
    }

    /* renamed from: f */
    public static synchronized String m18308f() {
        String str;
        synchronized (C3164ac.class) {
            if (TextUtils.isEmpty(f13040g) && C2985o.m16723a() != null) {
                try {
                    PackageInfo packageInfo = C2985o.m16723a().getPackageManager().getPackageInfo(m18304e(), 0);
                    f13040g = String.valueOf(packageInfo.versionCode);
                    f13041h = packageInfo.versionName;
                } catch (Throwable th) {
                    C2528l.m13483c("TTAD.ToolUtils", "ToolUtils getVersionCode throws exception :", th);
                }
            }
            str = f13040g;
        }
        return str;
    }

    /* renamed from: g */
    public static synchronized String m18312g() {
        String str;
        synchronized (C3164ac.class) {
            if (TextUtils.isEmpty(f13041h) && C2985o.m16723a() != null) {
                try {
                    PackageInfo packageInfo = C2985o.m16723a().getPackageManager().getPackageInfo(m18304e(), 0);
                    f13040g = String.valueOf(packageInfo.versionCode);
                    f13041h = packageInfo.versionName;
                } catch (Throwable th) {
                    C2528l.m13483c("TTAD.ToolUtils", "ToolUtils getVersionName throws exception :", th);
                }
            }
            str = f13041h;
        }
        return str;
    }

    /* renamed from: a */
    public static String m18275a(Context context) {
        String m15600b = C2883c.m15594a(context).m15600b("total_memory", (String) null);
        if (m15600b == null || m18288b(m15600b) <= 0) {
            m15600b = m18297c("MemTotal");
            if (m18288b(m15600b) <= 0) {
                m15600b = m18315h();
            }
            C2883c.m15594a(context).m15597a("total_memory", m15600b);
        }
        return m15600b;
    }

    /* renamed from: b */
    public static long m18288b(String str) {
        try {
            return Long.parseLong(str);
        } catch (Throwable unused) {
            return 0L;
        }
    }

    /* renamed from: h */
    public static String m18315h() {
        try {
            ActivityManager activityManager = (ActivityManager) C2985o.m16723a().getSystemService("activity");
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

    /* renamed from: b */
    public static String m18291b(Context context) {
        return C2883c.m15594a(context).m15600b("total_memory", "0");
    }

    /* renamed from: i */
    public static String m18319i() {
        return m18297c("MemTotal");
    }

    /* renamed from: c */
    public static String m18297c(String str) {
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
                            C2528l.m13490e("TTAD.ToolUtils", th.getMessage());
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
                C2528l.m13477b("ToolUtils", "getTotalMemory = " + split[1]);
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

    /* renamed from: c */
    public static long m18294c(Context context) {
        return C2883c.m15594a(context).m15599b("total_internal_storage", 0L).longValue();
    }

    /* renamed from: j */
    public static long m18322j() {
        try {
            StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
            return statFs.getBlockCountLong() * statFs.getBlockSizeLong();
        } catch (Throwable unused) {
            return 0L;
        }
    }

    /* renamed from: d */
    public static long m18299d(Context context) {
        return C2883c.m15594a(context).m15599b("free_internal_storage", 0L).longValue();
    }

    /* renamed from: e */
    public static long m18303e(Context context) {
        return C2883c.m15594a(context).m15599b("total_sdcard_storage", 0L).longValue();
    }

    /* renamed from: k */
    public static long m18325k() {
        try {
            if (!m18343x()) {
                return 0L;
            }
            StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
            return statFs.getBlockCount() * statFs.getBlockSize();
        } catch (Throwable th) {
            C2528l.m13490e("TTAD.ToolUtils", th.getMessage());
            return 0L;
        }
    }

    /* renamed from: x */
    private static boolean m18343x() {
        try {
            return "mounted".equals(Environment.getExternalStorageState());
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: f */
    public static int m18307f(Context context) {
        return C2883c.m15594a(context).m15598b("is_root", -1);
    }

    /* renamed from: l */
    public static boolean m18330l() {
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

    /* renamed from: d */
    public static String m18301d(String str) {
        return m18277a(str, false);
    }

    /* renamed from: a */
    public static String m18277a(String str, boolean z) {
        String str2;
        String mo16839G = C2985o.m16727d().mo16839G();
        if (TextUtils.isEmpty(mo16839G)) {
            int m18335p = m18335p();
            if (m18335p == 1) {
                str2 = "https://pangolin16.sgsnssdk.com" + str;
            } else if (m18335p == 2) {
                str2 = "https://pangolin16.sgsnssdk.com" + str;
            } else {
                str2 = "https://pangolin16.isnssdk.com" + str;
            }
            if (!z) {
                return C3191z.m18498a(str2);
            }
            return m18329l(str2);
        }
        String str3 = DtbConstants.HTTPS + mo16839G + str;
        if (C3191z.m18499a() && !z) {
            str3 = C3191z.m18498a(str3);
        }
        return z ? m18329l(str3) : str3;
    }

    /* renamed from: l */
    private static String m18329l(String str) {
        try {
            return Uri.parse(str).buildUpon().appendQueryParameter("aid", "1371").appendQueryParameter("device_platform", DtbConstants.NATIVE_OS_NAME).appendQueryParameter("version_code", m18308f()).toString();
        } catch (Exception e2) {
            C2528l.m13490e("TTAD.ToolUtils", e2.getMessage());
            return str;
        }
    }

    /* renamed from: e */
    public static String m18305e(String str) {
        if (TextUtils.isEmpty(str)) {
            str = C2985o.m16727d().mo16840H();
        }
        if (TextUtils.isEmpty(str)) {
            return m18335p() == 2 ? "https://log.sgsnssdk.com/service/2/app_log/" : "https://log-mva.isnssdk.com/service/2/app_log/";
        }
        if (str.startsWith("http")) {
            return str;
        }
        return DtbConstants.HTTPS + str;
    }

    /* renamed from: m */
    public static String m18331m() {
        return String.format("https://%s", "log.byteoversea.com/service/2/app_log_test/");
    }

    /* renamed from: n */
    public static String m18333n() {
        int m18335p = m18335p();
        return (m18335p == 1 || m18335p == 2) ? "https://sf16-static.i18n-pglstatp.com/obj/ad-pattern-sg/renderer/package_sg.json" : "https://sf16-static.i18n-pglstatp.com/obj/ad-pattern-va/renderer/package_va.json";
    }

    /* renamed from: o */
    public static String m18334o() {
        try {
            return TimeZone.getDefault().getID();
        } catch (Exception e2) {
            C2528l.m13490e("TTAD.ToolUtils", e2.toString());
            return "";
        }
    }

    /* renamed from: p */
    public static int m18335p() {
        try {
            String id = TimeZone.getDefault().getID();
            if (f13042i.contains(id)) {
                return 2;
            }
            if (id != null && id.startsWith("Asia/")) {
                return 2;
            }
            if (id != null && id.startsWith("Europe/")) {
                return 4;
            }
            if (id != null && id.startsWith("America/")) {
                if (!f13043j.contains(id)) {
                    return 5;
                }
            }
            return 3;
        } catch (Throwable th) {
            C2528l.m13490e("TTAD.ToolUtils", th.toString());
            return 0;
        }
    }

    /* renamed from: g */
    public static String m18313g(Context context) {
        Locale locale;
        try {
            if (Build.VERSION.SDK_INT >= 24) {
                locale = context.getResources().getConfiguration().getLocales().get(0);
            } else {
                locale = Locale.getDefault();
            }
            return locale.getLanguage() + "_" + locale.getCountry();
        } catch (Exception e2) {
            C2528l.m13490e("TTAD.ToolUtils", e2.toString());
            return "";
        }
    }

    /* renamed from: q */
    public static int m18336q() {
        int rawOffset = TimeZone.getDefault().getRawOffset() / 3600000;
        if (rawOffset < -12) {
            rawOffset = -12;
        }
        if (rawOffset > 12) {
            return 12;
        }
        return rawOffset;
    }

    /* renamed from: r */
    public static String m18337r() {
        int i2 = -m18336q();
        if (i2 >= 0) {
            return "Etc/GMT+" + i2;
        }
        return "Etc/GMT" + i2;
    }

    /* renamed from: a */
    public static JSONObject m18279a(boolean z, AbstractC2944q abstractC2944q, long j2, long j3, String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(CampaignEx.JSON_KEY_CREATIVE_ID, abstractC2944q.mo16250Y());
            jSONObject.put("load_time", j2);
            C1926b mo16236K = abstractC2944q.mo16236K();
            if (mo16236K != null) {
                jSONObject.put(CampaignEx.JSON_KEY_VIDEO_SIZE, mo16236K.m10551e());
                jSONObject.put(CampaignEx.JSON_KEY_VIDEO_RESOLUTION, mo16236K.m10561i());
            }
            if (!z) {
                jSONObject.put("error_code", j3);
                if (TextUtils.isEmpty(str)) {
                    str = "unknown";
                }
                jSONObject.put("error_message", str);
            }
        } catch (JSONException e2) {
            C2528l.m13483c("TTAD.ToolUtils", "getVideoDownload json error", e2);
        }
        return jSONObject;
    }

    /* renamed from: a */
    public static JSONObject m18278a(AbstractC2944q abstractC2944q, long j2, InterfaceC1919a interfaceC1919a) {
        if (abstractC2944q == null) {
            return new JSONObject();
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(CampaignEx.JSON_KEY_CREATIVE_ID, abstractC2944q.mo16250Y());
            jSONObject.put("buffers_time", j2);
            C1926b mo16236K = abstractC2944q.mo16236K();
            if (mo16236K != null) {
                jSONObject.put(CampaignEx.JSON_KEY_VIDEO_SIZE, mo16236K.m10551e());
                jSONObject.put(CampaignEx.JSON_KEY_VIDEO_RESOLUTION, mo16236K.m10561i());
            }
            m18284a(jSONObject, interfaceC1919a);
        } catch (JSONException e2) {
            C2528l.m13483c("TTAD.ToolUtils", "getVideoAction json error", e2);
        }
        return jSONObject;
    }

    /* renamed from: a */
    private static void m18284a(JSONObject jSONObject, InterfaceC1919a interfaceC1919a) {
        if (jSONObject.has(CampaignEx.JSON_KEY_VIDEO_RESOLUTION) || interfaceC1919a == null) {
            return;
        }
        try {
            jSONObject.put(CampaignEx.JSON_KEY_VIDEO_RESOLUTION, String.format(Locale.getDefault(), "%d×%d", Integer.valueOf(interfaceC1919a.mo10481d()), Integer.valueOf(interfaceC1919a.mo10482e())));
        } catch (Throwable unused) {
        }
    }

    /* renamed from: f */
    public static boolean m18310f(String str) {
        try {
            return Pattern.compile("[一-龥]").matcher(str).find();
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: a */
    public static void m18281a(AbstractC2944q abstractC2944q, String str) {
        if (abstractC2944q != null) {
            try {
                String mo16241P = abstractC2944q.mo16241P();
                if (TextUtils.isEmpty(mo16241P) && abstractC2944q.mo16302ab() != null && abstractC2944q.mo16302ab().m16091c() == 1 && !TextUtils.isEmpty(abstractC2944q.mo16302ab().m16089b())) {
                    mo16241P = abstractC2944q.mo16302ab().m16089b();
                }
                String str2 = mo16241P;
                if (TextUtils.isEmpty(str2)) {
                    return;
                }
                C3048z.m17624a(C2985o.m16723a(), str2, abstractC2944q, m18271a(str), str, false);
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: b */
    public static boolean m18293b(AbstractC2944q abstractC2944q) {
        if (abstractC2944q == null) {
            return true;
        }
        int mo16875b = C2985o.m16727d().mo16875b(abstractC2944q.mo16300aZ());
        int m13509c = C2531o.m13509c(C2985o.m16723a());
        if (mo16875b == 1) {
            return m18302d(m13509c);
        }
        if (mo16875b == 2) {
            return m18306e(m13509c) || m18302d(m13509c) || m18309f(m13509c);
        }
        if (mo16875b != 3) {
            return mo16875b != 5 || m18302d(m13509c) || m18309f(m13509c);
        }
        return false;
    }

    /* renamed from: h */
    public static boolean m18318h(Context context) {
        if (context == null) {
            throw new IllegalArgumentException("params context is null");
        }
        boolean z = context.getApplicationInfo().targetSdkVersion >= 30 && Build.VERSION.SDK_INT >= 30 && context.checkSelfPermission("android.permission.QUERY_ALL_PACKAGES") != 0;
        StringBuilder sb = new StringBuilder("can query all package = ");
        sb.append(!z);
        C2528l.m13482c("TTAD.ToolUtils", sb.toString());
        return !z;
    }

    /* renamed from: g */
    public static String m18314g(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        if (str.contains("KLLK")) {
            return str.replace("KLLK", "OPPO");
        }
        return str.contains("kllk") ? str.replace("kllk", "oppo") : "";
    }

    /* renamed from: a */
    public static void m18282a(String str, String str2, Context context) {
        int i2;
        if (TextUtils.isEmpty(str2) || !m18320i(context)) {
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

    /* renamed from: i */
    public static boolean m18320i(Context context) {
        if (context == null) {
            return false;
        }
        try {
            return (context.getApplicationInfo().flags & 2) != 0;
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: j */
    public static long m18323j(Context context) {
        int i2 = -1;
        try {
            i2 = context.getApplicationInfo().targetSdkVersion;
            C2528l.m13479b("TTAD.ToolUtils", "targetSdkVersion = ", Integer.valueOf(i2));
        } catch (Throwable th) {
            C2528l.m13490e("TTAD.ToolUtils", th.getMessage());
        }
        return i2;
    }

    /* renamed from: k */
    public static long m18326k(Context context) {
        int i2 = -1;
        try {
            if (Build.VERSION.SDK_INT >= 24) {
                i2 = context.getApplicationInfo().minSdkVersion;
                C2528l.m13479b("TTAD.ToolUtils", "minSdkVersion = ", Integer.valueOf(i2));
            }
        } catch (Throwable th) {
            C2528l.m13490e("TTAD.ToolUtils", th.getMessage());
        }
        return i2;
    }

    /* renamed from: h */
    public static void m18316h(final String str) {
        C3095b.m17787a();
        C3095b.m17790a("reportMultiLog", false, new InterfaceC3091a() { // from class: com.bytedance.sdk.openadsdk.utils.ac.2
            @Override // com.bytedance.sdk.openadsdk.p264j.InterfaceC3091a
            public InterfaceC3092a getLogStats() throws Exception {
                if (C3164ac.f13035b || !C2985o.m16727d().mo16855W()) {
                    return null;
                }
                boolean unused = C3164ac.f13035b = true;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("error", str);
                return C3093b.m17751b().m17755a("reportMultiLog").m17757b(jSONObject.toString());
            }
        });
    }

    /* renamed from: i */
    public static boolean m18321i(String str) {
        if (C2926l.m15963e()) {
            return true;
        }
        C2528l.m13485d("You must use method '" + str + "' after initialization, please check.");
        return false;
    }

    /* renamed from: j */
    public static void m18324j(String str) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            return;
        }
        C2528l.m13485d("You should use method '" + str + "' on the asynchronous thread,it may cause anr, please check.");
    }

    /* renamed from: l */
    public static int m18328l(Context context) {
        return m18311g(C2538v.m13548a(context, 0L));
    }

    /* renamed from: s */
    public static boolean m18338s() {
        return f13036c.get() == 1;
    }

    /* renamed from: m */
    public static void m18332m(Context context) {
        try {
            AtomicInteger atomicInteger = f13036c;
            if (atomicInteger.get() != 0) {
                return;
            }
            AccessibilityManager accessibilityManager = (AccessibilityManager) context.getSystemService("accessibility");
            boolean isEnabled = accessibilityManager.isEnabled();
            boolean isTouchExplorationEnabled = accessibilityManager.isTouchExplorationEnabled();
            if (isEnabled && isTouchExplorationEnabled) {
                atomicInteger.set(1);
                C3095b.m17787a().m17801b();
            } else {
                atomicInteger.set(2);
            }
        } catch (Exception unused) {
            f13036c.set(2);
        }
    }

    /* renamed from: h */
    public static boolean m18317h(int i2) {
        if (i2 <= 0) {
            return false;
        }
        if (i2 >= 100) {
            return true;
        }
        int nextInt = new Random(System.currentTimeMillis()).nextInt(100) + 1;
        C2528l.m13477b("TTAD.ToolUtils", "isMatchProbability: " + nextInt + "/" + i2);
        return nextInt <= i2;
    }

    /* renamed from: a */
    public static void m18283a(StringBuilder sb, String str, String str2) {
        int indexOf;
        if (sb == null || TextUtils.isEmpty(str) || (indexOf = sb.indexOf(str)) <= 0) {
            return;
        }
        sb.replace(indexOf, str.length() + indexOf, str2);
    }
}
