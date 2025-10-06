package com.bytedance.sdk.openadsdk.utils;

import android.os.Build;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: RomUtils.java */
/* loaded from: classes2.dex */
public class t {

    /* renamed from: e, reason: collision with root package name */
    private static String f7749e;

    /* renamed from: c, reason: collision with root package name */
    private static final CharSequence f7747c = "amigo";

    /* renamed from: d, reason: collision with root package name */
    private static final CharSequence f7748d = "funtouch";

    /* renamed from: f, reason: collision with root package name */
    private static AtomicInteger f7750f = new AtomicInteger(0);

    /* renamed from: a, reason: collision with root package name */
    public static boolean f7745a = false;

    /* renamed from: b, reason: collision with root package name */
    public static boolean f7746b = false;

    /* renamed from: g, reason: collision with root package name */
    private static int f7751g = Integer.MAX_VALUE;

    /* renamed from: h, reason: collision with root package name */
    private static final ConcurrentHashMap<String, String> f7752h = new ConcurrentHashMap<>();

    public static String a() {
        if (!TextUtils.isEmpty(f7749e)) {
            return f7749e;
        }
        String a2 = com.bytedance.sdk.openadsdk.core.h.a("sdk_local_rom_info", 604800000L);
        f7749e = a2;
        if (TextUtils.isEmpty(a2)) {
            String w = w();
            f7749e = w;
            com.bytedance.sdk.openadsdk.core.h.a("sdk_local_rom_info", w);
        }
        return f7749e;
    }

    private static String w() {
        if (o()) {
            return p();
        }
        if (e()) {
            return l();
        }
        if (b()) {
            return q();
        }
        if (r()) {
            return s();
        }
        String m2 = m();
        if (!TextUtils.isEmpty(m2)) {
            return m2;
        }
        if (g()) {
            return f();
        }
        if (h()) {
            return i();
        }
        if (d()) {
            return c();
        }
        String j2 = j();
        return !TextUtils.isEmpty(j2) ? j2 : Build.DISPLAY;
    }

    public static boolean b() {
        return Build.DISPLAY.contains("Flyme") || Build.USER.equals("flyme");
    }

    public static String c() {
        return d("ro.build.uiversion") + "_" + Build.DISPLAY;
    }

    public static boolean d() {
        String str = Build.MANUFACTURER + Build.BRAND;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        return lowerCase.contains("360") || lowerCase.contains("qiku");
    }

    public static boolean e() {
        if (!f7746b) {
            try {
                if (Class.forName("miui.os.Build") != null) {
                    f7745a = true;
                    f7746b = true;
                    return true;
                }
            } catch (Exception unused) {
            }
            f7746b = true;
        }
        return f7745a;
    }

    public static String f() {
        return d("ro.vivo.os.build.display.id") + "_" + d("ro.vivo.product.version");
    }

    public static boolean g() {
        String d2 = d("ro.vivo.os.build.display.id");
        return !TextUtils.isEmpty(d2) && d2.toLowerCase().contains(f7748d);
    }

    public static boolean h() {
        return !TextUtils.isEmpty(Build.DISPLAY) && Build.DISPLAY.toLowerCase().contains(f7747c);
    }

    public static String i() {
        return Build.DISPLAY + "_" + d("ro.gn.sv.version");
    }

    public static String j() {
        if (!k()) {
            return "";
        }
        return "eui_" + d("ro.letv.release.version") + "_" + Build.DISPLAY;
    }

    public static boolean k() {
        return !TextUtils.isEmpty(d("ro.letv.release.version"));
    }

    public static String l() {
        if (!e()) {
            return "";
        }
        return "miui_" + d("ro.miui.ui.version.name") + "_" + Build.VERSION.INCREMENTAL;
    }

    public static String m() {
        String n2 = n();
        if (n2 == null || !n2.toLowerCase().contains("emotionui")) {
            return "";
        }
        return n2 + "_" + Build.DISPLAY;
    }

    public static String n() {
        return d("ro.build.version.emui");
    }

    public static boolean o() {
        return "smartisan".equalsIgnoreCase(Build.MANUFACTURER) || "smartisan".equalsIgnoreCase(Build.BRAND);
    }

    public static String p() {
        if (o()) {
            try {
                return "smartisan_" + d("ro.smartisan.version");
            } catch (Throwable unused) {
            }
        }
        return Build.DISPLAY;
    }

    public static String q() {
        String str = Build.DISPLAY;
        return (str == null || !str.toLowerCase().contains("flyme")) ? "" : str;
    }

    public static boolean r() {
        if (f7751g == Integer.MAX_VALUE) {
            String str = Build.MANUFACTURER;
            String g2 = ac.g("kllk");
            if (!TextUtils.isEmpty(str) && str.toLowerCase().contains(g2)) {
                f7751g = 1;
            } else {
                f7751g = 0;
            }
        }
        return f7751g == 1;
    }

    public static String s() {
        if (!r()) {
            return "";
        }
        return "coloros_" + d(ac.g("ro.build.version.kllkrom")) + "_" + Build.DISPLAY;
    }

    public static boolean t() {
        try {
            if (TextUtils.isEmpty(Build.BRAND) || !Build.BRAND.toLowerCase().startsWith("huawei")) {
                if (TextUtils.isEmpty(Build.MANUFACTURER)) {
                    return false;
                }
                if (!Build.MANUFACTURER.toLowerCase().startsWith("huawei")) {
                    return false;
                }
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean a(String str) {
        if (TextUtils.isEmpty(str)) {
            str = n();
        }
        return (!TextUtils.isEmpty(str) && str.toLowerCase().startsWith("emotionui")) || t();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String c(String str) {
        BufferedReader bufferedReader;
        Process exec;
        String str2 = "";
        BufferedReader bufferedReader2 = null;
        Process process = null;
        try {
            try {
                try {
                    exec = Runtime.getRuntime().exec("getprop " + str);
                    try {
                        bufferedReader = new BufferedReader(new InputStreamReader(exec.getInputStream()), 1024);
                    } catch (IllegalThreadStateException unused) {
                        bufferedReader = null;
                    }
                } catch (IOException e2) {
                    com.bytedance.sdk.component.utils.l.c("ToolUtils", "Exception while closing InputStream", e2);
                }
            } catch (IllegalThreadStateException unused2) {
                bufferedReader = null;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            str2 = bufferedReader.readLine();
            exec.exitValue();
            bufferedReader.close();
        } catch (IllegalThreadStateException unused3) {
            process = exec;
            try {
                process.destroy();
            } catch (Throwable unused4) {
            }
            if (bufferedReader != null) {
                bufferedReader.close();
            }
            return str2;
        } catch (Throwable th2) {
            th = th2;
            bufferedReader2 = bufferedReader;
            try {
                com.bytedance.sdk.component.utils.l.c("ToolUtils", "Unable to read sysprop " + str, th);
                return str2;
            } finally {
                if (bufferedReader2 != null) {
                    try {
                        bufferedReader2.close();
                    } catch (IOException e3) {
                        com.bytedance.sdk.component.utils.l.c("ToolUtils", "Exception while closing InputStream", e3);
                    }
                }
            }
        }
        return str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.String d(java.lang.String r4) {
        /*
            java.lang.String r0 = ""
            r1 = 3
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r2 = 0
            java.lang.String r3 = "getSystemPropertyTask() called with: propName = ["
            r1[r2] = r3
            r2 = 1
            r1[r2] = r4
            java.lang.String r2 = "]"
            r3 = 2
            r1[r3] = r2
            java.lang.String r2 = "RomUtils"
            com.bytedance.sdk.component.utils.l.a(r2, r1)
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.String> r1 = com.bytedance.sdk.openadsdk.utils.t.f7752h
            java.lang.Object r1 = r1.get(r4)
            java.lang.String r1 = (java.lang.String) r1
            if (r1 == 0) goto L22
            return r1
        L22:
            boolean r1 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Throwable -> L48
            if (r1 == 0) goto L49
            com.bytedance.sdk.openadsdk.utils.t$a r1 = new com.bytedance.sdk.openadsdk.utils.t$a     // Catch: java.lang.Throwable -> L48
            r1.<init>(r4)     // Catch: java.lang.Throwable -> L48
            com.bytedance.sdk.component.g.g r4 = new com.bytedance.sdk.component.g.g     // Catch: java.lang.Throwable -> L48
            r2 = 5
            r4.<init>(r1, r2, r3)     // Catch: java.lang.Throwable -> L48
            com.bytedance.sdk.openadsdk.utils.t$1 r1 = new com.bytedance.sdk.openadsdk.utils.t$1     // Catch: java.lang.Throwable -> L48
            java.lang.String r2 = "_getSystemPropertyTask"
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L48
            com.bytedance.sdk.openadsdk.utils.aa.b(r1)     // Catch: java.lang.Throwable -> L48
            java.util.concurrent.TimeUnit r1 = java.util.concurrent.TimeUnit.SECONDS     // Catch: java.lang.Throwable -> L48
            r2 = 1
            java.lang.Object r4 = r4.get(r2, r1)     // Catch: java.lang.Throwable -> L48
            java.lang.String r4 = (java.lang.String) r4     // Catch: java.lang.Throwable -> L48
            goto L4a
        L48:
        L49:
            r4 = r0
        L4a:
            if (r4 != 0) goto L4d
            goto L4e
        L4d:
            r0 = r4
        L4e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.utils.t.d(java.lang.String):java.lang.String");
    }

    /* compiled from: RomUtils.java */
    public static class a implements Callable<String> {

        /* renamed from: a, reason: collision with root package name */
        private final String f7754a;

        public a(String str) {
            this.f7754a = str;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public String call() throws Exception {
            String str = (String) t.f7752h.get(this.f7754a);
            if (str != null) {
                return str;
            }
            long currentTimeMillis = System.currentTimeMillis();
            String c2 = t.c(this.f7754a);
            com.bytedance.sdk.component.utils.l.b("RomUtils", "property:" + c2 + ", use time :" + (System.currentTimeMillis() - currentTimeMillis));
            if (c2 != null) {
                t.f7752h.put(this.f7754a, c2);
            }
            return c2;
        }
    }

    public static boolean u() {
        if (f7750f.get() == 1) {
            return true;
        }
        if (f7750f.get() == 2) {
            return false;
        }
        boolean equals = "6.0.1".equals(Build.VERSION.RELEASE);
        boolean z = Build.BRAND.trim().toLowerCase().contains("samsung") && Build.MANUFACTURER.trim().toLowerCase().contains("samsung");
        if (equals && z) {
            f7750f.set(1);
            return true;
        }
        f7750f.set(2);
        return false;
    }
}
