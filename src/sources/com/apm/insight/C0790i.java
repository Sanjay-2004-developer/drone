package com.apm.insight;

import android.app.Application;
import android.content.Context;
import com.apm.insight.runtime.C0860d;
import com.apm.insight.runtime.C0865i;
import com.apm.insight.runtime.C0876t;
import com.apm.insight.runtime.ConfigManager;
import com.google.android.gms.ads.RequestConfiguration;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: com.apm.insight.i */
/* loaded from: classes.dex */
public final class C0790i {

    /* renamed from: a */
    private static Context f1193a = null;

    /* renamed from: b */
    private static Application f1194b = null;

    /* renamed from: c */
    private static long f1195c = 0;

    /* renamed from: d */
    private static String f1196d = "default";

    /* renamed from: e */
    private static boolean f1197e = false;

    /* renamed from: f */
    private static C0860d f1198f;

    /* renamed from: i */
    private static volatile ConcurrentHashMap<Integer, String> f1201i;

    /* renamed from: n */
    private static volatile String f1206n;

    /* renamed from: g */
    private static ConfigManager f1199g = new ConfigManager();

    /* renamed from: h */
    private static C0745a f1200h = new C0745a();

    /* renamed from: j */
    private static C0876t f1202j = null;

    /* renamed from: k */
    private static volatile String f1203k = null;

    /* renamed from: l */
    private static Object f1204l = new Object();

    /* renamed from: m */
    private static volatile int f1205m = 0;

    /* renamed from: o */
    private static int f1207o = 0;

    /* renamed from: p */
    private static boolean f1208p = true;

    /* renamed from: q */
    private static boolean f1209q = true;

    /* renamed from: r */
    private static boolean f1210r = false;

    /* renamed from: s */
    private static boolean f1211s = true;

    /* renamed from: a */
    public static C0860d m1466a() {
        if (f1198f == null) {
            f1198f = C0865i.m2075a(f1193a);
        }
        return f1198f;
    }

    /* renamed from: a */
    public static String m1467a(long j2, CrashType crashType, boolean z, boolean z2) {
        StringBuilder sb = new StringBuilder();
        sb.append(j2);
        sb.append("_");
        sb.append(crashType.getName());
        sb.append('_');
        sb.append(m1485f());
        sb.append('_');
        sb.append(z ? "oom_" : "normal_");
        sb.append(m1489j());
        sb.append('_');
        sb.append(z2 ? "ignore_" : "normal_");
        sb.append(Long.toHexString(new Random().nextLong()));
        sb.append(RequestConfiguration.MAX_AD_CONTENT_RATING_G);
        return sb.toString();
    }

    /* renamed from: a */
    public static void m1468a(int i2) {
        f1207o = i2;
    }

    /* renamed from: a */
    static void m1469a(int i2, String str) {
        if (f1201i == null) {
            synchronized (C0790i.class) {
                if (f1201i == null) {
                    f1201i = new ConcurrentHashMap<>();
                }
            }
        }
        f1201i.put(Integer.valueOf(i2), str);
    }

    /* renamed from: a */
    public static void m1470a(Application application) {
        if (application != null) {
            f1194b = application;
        }
    }

    /* renamed from: a */
    public static void m1471a(Application application, Context context) {
        if (f1194b == null) {
            f1195c = System.currentTimeMillis();
            f1193a = context;
            f1194b = application;
            f1203k = Long.toHexString(new Random().nextLong()) + RequestConfiguration.MAX_AD_CONTENT_RATING_G;
        }
    }

    /* renamed from: a */
    static void m1472a(Application application, Context context, ICommonParams iCommonParams) {
        m1471a(application, context);
        f1198f = new C0860d(f1193a, iCommonParams, m1466a());
    }

    /* renamed from: a */
    public static void m1473a(C0860d c0860d) {
        f1198f = c0860d;
    }

    /* renamed from: a */
    static void m1474a(String str) {
        f1196d = str;
    }

    /* renamed from: a */
    static void m1475a(boolean z) {
        f1197e = z;
    }

    /* renamed from: b */
    public static C0745a m1476b() {
        return f1200h;
    }

    /* renamed from: b */
    static void m1477b(int i2, String str) {
        f1205m = i2;
        f1206n = str;
    }

    /* renamed from: b */
    public static void m1478b(boolean z) {
        f1208p = z;
    }

    /* renamed from: c */
    public static C0876t m1479c() {
        if (f1202j == null) {
            synchronized (C0790i.class) {
                f1202j = new C0876t(f1193a);
            }
        }
        return f1202j;
    }

    /* renamed from: c */
    public static void m1480c(boolean z) {
        f1209q = z;
    }

    /* renamed from: d */
    public static void m1481d(boolean z) {
        f1210r = z;
    }

    /* renamed from: d */
    public static boolean m1482d() {
        return m1488i().isDebugMode() && m1493n().contains("local_test");
    }

    /* renamed from: e */
    public static String m1483e() {
        return m1485f() + '_' + Long.toHexString(new Random().nextLong()) + RequestConfiguration.MAX_AD_CONTENT_RATING_G;
    }

    /* renamed from: e */
    public static void m1484e(boolean z) {
        f1211s = z;
    }

    /* renamed from: f */
    public static String m1485f() {
        if (f1203k == null) {
            synchronized (f1204l) {
                if (f1203k == null) {
                    f1203k = Long.toHexString(new Random().nextLong()) + "U";
                }
            }
        }
        return f1203k;
    }

    /* renamed from: g */
    public static Context m1486g() {
        return f1193a;
    }

    /* renamed from: h */
    public static Application m1487h() {
        return f1194b;
    }

    /* renamed from: i */
    public static ConfigManager m1488i() {
        return f1199g;
    }

    /* renamed from: j */
    public static long m1489j() {
        return f1195c;
    }

    /* renamed from: k */
    public static String m1490k() {
        return f1196d;
    }

    /* renamed from: l */
    public static int m1491l() {
        return f1207o;
    }

    /* renamed from: m */
    public static boolean m1492m() {
        return f1197e;
    }

    /* renamed from: n */
    public static String m1493n() {
        Object obj = m1466a().m2047a().get("channel");
        return obj == null ? "unknown" : String.valueOf(obj);
    }

    /* renamed from: o */
    public static ConcurrentHashMap<Integer, String> m1494o() {
        return f1201i;
    }

    /* renamed from: p */
    public static int m1495p() {
        return f1205m;
    }

    /* renamed from: q */
    public static String m1496q() {
        return f1206n;
    }

    /* renamed from: r */
    public static boolean m1497r() {
        return f1208p;
    }

    /* renamed from: s */
    public static boolean m1498s() {
        return f1209q;
    }

    /* renamed from: t */
    public static boolean m1499t() {
        return f1210r;
    }

    /* renamed from: u */
    public static boolean m1500u() {
        return f1211s;
    }
}
