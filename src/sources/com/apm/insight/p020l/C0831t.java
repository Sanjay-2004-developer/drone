package com.apm.insight.p020l;

import android.os.Build;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Locale;

/* renamed from: com.apm.insight.l.t */
/* loaded from: classes.dex */
public class C0831t {

    /* renamed from: a */
    private static final CharSequence f1350a = "sony";

    /* renamed from: b */
    private static final CharSequence f1351b = "amigo";

    /* renamed from: c */
    private static final CharSequence f1352c = "funtouch";

    /* renamed from: a */
    public static String m1788a() {
        if (C0815d.m1649c()) {
            return m1798j();
        }
        if (C0815d.m1651d()) {
            return m1800l();
        }
        if (m1801m()) {
            return m1802n();
        }
        String m1799k = m1799k();
        if (!TextUtils.isEmpty(m1799k)) {
            return m1799k;
        }
        if (m1793e()) {
            return m1792d();
        }
        if (m1794f()) {
            return m1795g();
        }
        if (m1791c()) {
            return m1790b();
        }
        String m1796h = m1796h();
        return !TextUtils.isEmpty(m1796h) ? m1796h : Build.DISPLAY;
    }

    /* renamed from: a */
    private static String m1789a(String str) {
        String str2 = "";
        BufferedReader bufferedReader = null;
        try {
            Process exec = Runtime.getRuntime().exec("getprop " + str);
            BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(exec.getInputStream()), 1024);
            try {
                str2 = bufferedReader2.readLine();
                exec.destroy();
                C0822k.m1698a(bufferedReader2);
                return str2;
            } catch (Throwable unused) {
                bufferedReader = bufferedReader2;
                C0822k.m1698a(bufferedReader);
                return str2;
            }
        } catch (Throwable unused2) {
        }
    }

    /* renamed from: b */
    public static String m1790b() {
        return m1789a("ro.build.uiversion") + "_" + Build.DISPLAY;
    }

    /* renamed from: c */
    public static boolean m1791c() {
        String str = Build.MANUFACTURER + Build.BRAND;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String lowerCase = str.toLowerCase(Locale.getDefault());
        return lowerCase.contains("360") || lowerCase.contains("qiku");
    }

    /* renamed from: d */
    public static String m1792d() {
        return m1789a("ro.vivo.os.build.display.id") + "_" + m1789a("ro.vivo.product.version");
    }

    /* renamed from: e */
    public static boolean m1793e() {
        String m1789a = m1789a("ro.vivo.os.build.display.id");
        return !TextUtils.isEmpty(m1789a) && m1789a.toLowerCase(Locale.getDefault()).contains(f1352c);
    }

    /* renamed from: f */
    public static boolean m1794f() {
        return !TextUtils.isEmpty(Build.DISPLAY) && Build.DISPLAY.toLowerCase(Locale.getDefault()).contains(f1351b);
    }

    /* renamed from: g */
    public static String m1795g() {
        return Build.DISPLAY + "_" + m1789a("ro.gn.sv.version");
    }

    /* renamed from: h */
    public static String m1796h() {
        if (!m1797i()) {
            return "";
        }
        return "eui_" + m1789a("ro.letv.release.version") + "_" + Build.DISPLAY;
    }

    /* renamed from: i */
    public static boolean m1797i() {
        return !TextUtils.isEmpty(m1789a("ro.letv.release.version"));
    }

    /* renamed from: j */
    public static String m1798j() {
        if (!C0815d.m1649c()) {
            return "";
        }
        return "miui_" + m1789a("ro.miui.ui.version.name") + "_" + Build.VERSION.INCREMENTAL;
    }

    /* renamed from: k */
    public static String m1799k() {
        String m1644a = C0815d.m1644a();
        if (m1644a == null || !m1644a.toLowerCase(Locale.getDefault()).contains("emotionui")) {
            return "";
        }
        return m1644a + "_" + Build.DISPLAY;
    }

    /* renamed from: l */
    public static String m1800l() {
        String str = Build.DISPLAY;
        return (str == null || !str.toLowerCase(Locale.getDefault()).contains("flyme")) ? "" : str;
    }

    /* renamed from: m */
    public static boolean m1801m() {
        String str = Build.MANUFACTURER;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.toLowerCase(Locale.getDefault()).contains("oppo");
    }

    /* renamed from: n */
    public static String m1802n() {
        if (!m1801m()) {
            return "";
        }
        return "coloros_" + m1789a("ro.build.version.opporom") + "_" + Build.DISPLAY;
    }
}
