package com.apm.insight;

import android.app.Application;
import android.content.Context;
import com.apm.insight.runtime.ConfigManager;
import com.apm.insight.runtime.t;
import com.google.android.gms.ads.RequestConfiguration;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    private static Context f1030a = null;

    /* renamed from: b, reason: collision with root package name */
    private static Application f1031b = null;

    /* renamed from: c, reason: collision with root package name */
    private static long f1032c = 0;

    /* renamed from: d, reason: collision with root package name */
    private static String f1033d = "default";

    /* renamed from: e, reason: collision with root package name */
    private static boolean f1034e = false;

    /* renamed from: f, reason: collision with root package name */
    private static com.apm.insight.runtime.d f1035f;

    /* renamed from: i, reason: collision with root package name */
    private static volatile ConcurrentHashMap<Integer, String> f1038i;

    /* renamed from: n, reason: collision with root package name */
    private static volatile String f1043n;

    /* renamed from: g, reason: collision with root package name */
    private static ConfigManager f1036g = new ConfigManager();

    /* renamed from: h, reason: collision with root package name */
    private static a f1037h = new a();

    /* renamed from: j, reason: collision with root package name */
    private static t f1039j = null;

    /* renamed from: k, reason: collision with root package name */
    private static volatile String f1040k = null;

    /* renamed from: l, reason: collision with root package name */
    private static Object f1041l = new Object();

    /* renamed from: m, reason: collision with root package name */
    private static volatile int f1042m = 0;

    /* renamed from: o, reason: collision with root package name */
    private static int f1044o = 0;

    /* renamed from: p, reason: collision with root package name */
    private static boolean f1045p = true;

    /* renamed from: q, reason: collision with root package name */
    private static boolean f1046q = true;

    /* renamed from: r, reason: collision with root package name */
    private static boolean f1047r = false;

    /* renamed from: s, reason: collision with root package name */
    private static boolean f1048s = true;

    public static com.apm.insight.runtime.d a() {
        if (f1035f == null) {
            f1035f = com.apm.insight.runtime.i.a(f1030a);
        }
        return f1035f;
    }

    public static String a(long j2, CrashType crashType, boolean z, boolean z2) {
        StringBuilder sb = new StringBuilder();
        sb.append(j2);
        sb.append("_");
        sb.append(crashType.getName());
        sb.append('_');
        sb.append(f());
        sb.append('_');
        sb.append(z ? "oom_" : "normal_");
        sb.append(j());
        sb.append('_');
        sb.append(z2 ? "ignore_" : "normal_");
        sb.append(Long.toHexString(new Random().nextLong()));
        sb.append(RequestConfiguration.MAX_AD_CONTENT_RATING_G);
        return sb.toString();
    }

    public static void a(int i2) {
        f1044o = i2;
    }

    static void a(int i2, String str) {
        if (f1038i == null) {
            synchronized (i.class) {
                if (f1038i == null) {
                    f1038i = new ConcurrentHashMap<>();
                }
            }
        }
        f1038i.put(Integer.valueOf(i2), str);
    }

    public static void a(Application application) {
        if (application != null) {
            f1031b = application;
        }
    }

    public static void a(Application application, Context context) {
        if (f1031b == null) {
            f1032c = System.currentTimeMillis();
            f1030a = context;
            f1031b = application;
            f1040k = Long.toHexString(new Random().nextLong()) + RequestConfiguration.MAX_AD_CONTENT_RATING_G;
        }
    }

    static void a(Application application, Context context, ICommonParams iCommonParams) {
        a(application, context);
        f1035f = new com.apm.insight.runtime.d(f1030a, iCommonParams, a());
    }

    public static void a(com.apm.insight.runtime.d dVar) {
        f1035f = dVar;
    }

    static void a(String str) {
        f1033d = str;
    }

    static void a(boolean z) {
        f1034e = z;
    }

    public static a b() {
        return f1037h;
    }

    static void b(int i2, String str) {
        f1042m = i2;
        f1043n = str;
    }

    public static void b(boolean z) {
        f1045p = z;
    }

    public static t c() {
        if (f1039j == null) {
            synchronized (i.class) {
                f1039j = new t(f1030a);
            }
        }
        return f1039j;
    }

    public static void c(boolean z) {
        f1046q = z;
    }

    public static void d(boolean z) {
        f1047r = z;
    }

    public static boolean d() {
        return i().isDebugMode() && n().contains("local_test");
    }

    public static String e() {
        return f() + '_' + Long.toHexString(new Random().nextLong()) + RequestConfiguration.MAX_AD_CONTENT_RATING_G;
    }

    public static void e(boolean z) {
        f1048s = z;
    }

    public static String f() {
        if (f1040k == null) {
            synchronized (f1041l) {
                if (f1040k == null) {
                    f1040k = Long.toHexString(new Random().nextLong()) + "U";
                }
            }
        }
        return f1040k;
    }

    public static Context g() {
        return f1030a;
    }

    public static Application h() {
        return f1031b;
    }

    public static ConfigManager i() {
        return f1036g;
    }

    public static long j() {
        return f1032c;
    }

    public static String k() {
        return f1033d;
    }

    public static int l() {
        return f1044o;
    }

    public static boolean m() {
        return f1034e;
    }

    public static String n() {
        Object obj = a().a().get("channel");
        return obj == null ? "unknown" : String.valueOf(obj);
    }

    public static ConcurrentHashMap<Integer, String> o() {
        return f1038i;
    }

    public static int p() {
        return f1042m;
    }

    public static String q() {
        return f1043n;
    }

    public static boolean r() {
        return f1045p;
    }

    public static boolean s() {
        return f1046q;
    }

    public static boolean t() {
        return f1047r;
    }

    public static boolean u() {
        return f1048s;
    }
}
