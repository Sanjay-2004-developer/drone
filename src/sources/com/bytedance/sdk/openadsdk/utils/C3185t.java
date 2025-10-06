package com.bytedance.sdk.openadsdk.utils;

import android.os.Build;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.openadsdk.core.C2922h;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: RomUtils.java */
/* renamed from: com.bytedance.sdk.openadsdk.utils.t */
/* loaded from: classes2.dex */
public class C3185t {

    /* renamed from: e */
    private static String f13228e;

    /* renamed from: c */
    private static final CharSequence f13226c = "amigo";

    /* renamed from: d */
    private static final CharSequence f13227d = "funtouch";

    /* renamed from: f */
    private static AtomicInteger f13229f = new AtomicInteger(0);

    /* renamed from: a */
    public static boolean f13224a = false;

    /* renamed from: b */
    public static boolean f13225b = false;

    /* renamed from: g */
    private static int f13230g = Integer.MAX_VALUE;

    /* renamed from: h */
    private static final ConcurrentHashMap<String, String> f13231h = new ConcurrentHashMap<>();

    /* renamed from: a */
    public static String m18454a() {
        if (!TextUtils.isEmpty(f13228e)) {
            return f13228e;
        }
        String m15895a = C2922h.m15895a("sdk_local_rom_info", 604800000L);
        f13228e = m15895a;
        if (TextUtils.isEmpty(m15895a)) {
            String m18480w = m18480w();
            f13228e = m18480w;
            C2922h.m15899a("sdk_local_rom_info", m18480w);
        }
        return f13228e;
    }

    /* renamed from: w */
    private static String m18480w() {
        if (m18472o()) {
            return m18473p();
        }
        if (m18462e()) {
            return m18469l();
        }
        if (m18457b()) {
            return m18474q();
        }
        if (m18475r()) {
            return m18476s();
        }
        String m18470m = m18470m();
        if (!TextUtils.isEmpty(m18470m)) {
            return m18470m;
        }
        if (m18464g()) {
            return m18463f();
        }
        if (m18465h()) {
            return m18466i();
        }
        if (m18461d()) {
            return m18458c();
        }
        String m18467j = m18467j();
        return !TextUtils.isEmpty(m18467j) ? m18467j : Build.DISPLAY;
    }

    /* renamed from: b */
    public static boolean m18457b() {
        return Build.DISPLAY.contains("Flyme") || Build.USER.equals("flyme");
    }

    /* renamed from: c */
    public static String m18458c() {
        return m18460d("ro.build.uiversion") + "_" + Build.DISPLAY;
    }

    /* renamed from: d */
    public static boolean m18461d() {
        String str = Build.MANUFACTURER + Build.BRAND;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        return lowerCase.contains("360") || lowerCase.contains("qiku");
    }

    /* renamed from: e */
    public static boolean m18462e() {
        if (!f13225b) {
            try {
                if (Class.forName("miui.os.Build") != null) {
                    f13224a = true;
                    f13225b = true;
                    return true;
                }
            } catch (Exception unused) {
            }
            f13225b = true;
        }
        return f13224a;
    }

    /* renamed from: f */
    public static String m18463f() {
        return m18460d("ro.vivo.os.build.display.id") + "_" + m18460d("ro.vivo.product.version");
    }

    /* renamed from: g */
    public static boolean m18464g() {
        String m18460d = m18460d("ro.vivo.os.build.display.id");
        return !TextUtils.isEmpty(m18460d) && m18460d.toLowerCase().contains(f13227d);
    }

    /* renamed from: h */
    public static boolean m18465h() {
        return !TextUtils.isEmpty(Build.DISPLAY) && Build.DISPLAY.toLowerCase().contains(f13226c);
    }

    /* renamed from: i */
    public static String m18466i() {
        return Build.DISPLAY + "_" + m18460d("ro.gn.sv.version");
    }

    /* renamed from: j */
    public static String m18467j() {
        if (!m18468k()) {
            return "";
        }
        return "eui_" + m18460d("ro.letv.release.version") + "_" + Build.DISPLAY;
    }

    /* renamed from: k */
    public static boolean m18468k() {
        return !TextUtils.isEmpty(m18460d("ro.letv.release.version"));
    }

    /* renamed from: l */
    public static String m18469l() {
        if (!m18462e()) {
            return "";
        }
        return "miui_" + m18460d("ro.miui.ui.version.name") + "_" + Build.VERSION.INCREMENTAL;
    }

    /* renamed from: m */
    public static String m18470m() {
        String m18471n = m18471n();
        if (m18471n == null || !m18471n.toLowerCase().contains("emotionui")) {
            return "";
        }
        return m18471n + "_" + Build.DISPLAY;
    }

    /* renamed from: n */
    public static String m18471n() {
        return m18460d("ro.build.version.emui");
    }

    /* renamed from: o */
    public static boolean m18472o() {
        return "smartisan".equalsIgnoreCase(Build.MANUFACTURER) || "smartisan".equalsIgnoreCase(Build.BRAND);
    }

    /* renamed from: p */
    public static String m18473p() {
        if (m18472o()) {
            try {
                return "smartisan_" + m18460d("ro.smartisan.version");
            } catch (Throwable unused) {
            }
        }
        return Build.DISPLAY;
    }

    /* renamed from: q */
    public static String m18474q() {
        String str = Build.DISPLAY;
        return (str == null || !str.toLowerCase().contains("flyme")) ? "" : str;
    }

    /* renamed from: r */
    public static boolean m18475r() {
        if (f13230g == Integer.MAX_VALUE) {
            String str = Build.MANUFACTURER;
            String m18314g = C3164ac.m18314g("kllk");
            if (!TextUtils.isEmpty(str) && str.toLowerCase().contains(m18314g)) {
                f13230g = 1;
            } else {
                f13230g = 0;
            }
        }
        return f13230g == 1;
    }

    /* renamed from: s */
    public static String m18476s() {
        if (!m18475r()) {
            return "";
        }
        return "coloros_" + m18460d(C3164ac.m18314g("ro.build.version.kllkrom")) + "_" + Build.DISPLAY;
    }

    /* renamed from: t */
    public static boolean m18477t() {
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

    /* renamed from: a */
    public static boolean m18455a(String str) {
        if (TextUtils.isEmpty(str)) {
            str = m18471n();
        }
        return (!TextUtils.isEmpty(str) && str.toLowerCase().startsWith("emotionui")) || m18477t();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static String m18459c(String str) {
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
                    C2528l.m13483c("ToolUtils", "Exception while closing InputStream", e2);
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
                C2528l.m13483c("ToolUtils", "Unable to read sysprop " + str, th);
                return str2;
            } finally {
                if (bufferedReader2 != null) {
                    try {
                        bufferedReader2.close();
                    } catch (IOException e3) {
                        C2528l.m13483c("ToolUtils", "Exception while closing InputStream", e3);
                    }
                }
            }
        }
        return str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.String m18460d(java.lang.String r4) {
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
            com.bytedance.sdk.component.utils.C2528l.m13473a(r2, r1)
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.String> r1 = com.bytedance.sdk.openadsdk.utils.C3185t.f13231h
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
            com.bytedance.sdk.openadsdk.utils.C3162aa.m18255b(r1)     // Catch: java.lang.Throwable -> L48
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
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.utils.C3185t.m18460d(java.lang.String):java.lang.String");
    }

    /* compiled from: RomUtils.java */
    /* renamed from: com.bytedance.sdk.openadsdk.utils.t$a */
    public static class a implements Callable<String> {

        /* renamed from: a */
        private final String f13233a;

        public a(String str) {
            this.f13233a = str;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public String call() throws Exception {
            String str = (String) C3185t.f13231h.get(this.f13233a);
            if (str != null) {
                return str;
            }
            long currentTimeMillis = System.currentTimeMillis();
            String m18459c = C3185t.m18459c(this.f13233a);
            C2528l.m13477b("RomUtils", "property:" + m18459c + ", use time :" + (System.currentTimeMillis() - currentTimeMillis));
            if (m18459c != null) {
                C3185t.f13231h.put(this.f13233a, m18459c);
            }
            return m18459c;
        }
    }

    /* renamed from: u */
    public static boolean m18478u() {
        if (f13229f.get() == 1) {
            return true;
        }
        if (f13229f.get() == 2) {
            return false;
        }
        boolean equals = "6.0.1".equals(Build.VERSION.RELEASE);
        boolean z = Build.BRAND.trim().toLowerCase().contains("samsung") && Build.MANUFACTURER.trim().toLowerCase().contains("samsung");
        if (equals && z) {
            f13229f.set(1);
            return true;
        }
        f13229f.set(2);
        return false;
    }
}
