package com.apm.insight.p020l;

import android.content.Context;
import android.text.TextUtils;
import com.apm.insight.C0790i;
import java.io.File;

/* renamed from: com.apm.insight.l.o */
/* loaded from: classes.dex */
public class C0826o {

    /* renamed from: a */
    private static String f1344a;

    /* renamed from: b */
    private static File f1345b;

    /* renamed from: c */
    private static File f1346c;

    /* renamed from: d */
    private static File f1347d;

    /* renamed from: a */
    public static File m1731a() {
        File file = f1346c;
        return file == null ? m1745d(C0790i.m1486g()) : file;
    }

    /* renamed from: a */
    public static File m1732a(Context context) {
        return new File(m1762j(context), "apminsight/CrashLogJava");
    }

    /* renamed from: a */
    public static File m1733a(Context context, String str) {
        return new File(m1762j(context) + "/apminsight/CrashCommonLog/" + str);
    }

    /* renamed from: a */
    public static File m1734a(File file) {
        return new File(file, "flog.txt");
    }

    /* renamed from: a */
    public static File m1735a(File file, String str) {
        return new File(file, file.getName() + str);
    }

    /* renamed from: a */
    public static String m1736a(String str) {
        return "dart_" + str;
    }

    /* renamed from: b */
    public static File m1737b(Context context) {
        return new File(m1762j(context), "apminsight/CrashLogSimple");
    }

    /* renamed from: b */
    public static File m1738b(File file) {
        return new File(file, "tombstone.txt");
    }

    /* renamed from: b */
    public static File m1739b(String str) {
        return new File(m1733a(C0790i.m1486g(), str), "fds.txt");
    }

    /* renamed from: b */
    public static String m1740b() {
        return "anr_" + C0790i.m1483e();
    }

    /* renamed from: c */
    public static File m1741c(Context context) {
        return new File(m1762j(context), "apminsight/RuntimeContext");
    }

    /* renamed from: c */
    public static File m1742c(File file) {
        return new File(file, "header.bin");
    }

    /* renamed from: c */
    public static File m1743c(String str) {
        return new File(m1733a(C0790i.m1486g(), str), "threads.txt");
    }

    /* renamed from: c */
    public static String m1744c() {
        return String.format("ensure_%s", C0790i.m1483e());
    }

    /* renamed from: d */
    public static File m1745d(Context context) {
        if (f1346c == null) {
            if (context == null) {
                context = C0790i.m1486g();
            }
            f1346c = new File(m1762j(context), "apminsight/CrashLogNative");
        }
        return f1346c;
    }

    /* renamed from: d */
    public static File m1746d(File file) {
        return new File(m1733a(C0790i.m1486g(), file.getName()), "maps.txt");
    }

    /* renamed from: d */
    public static File m1747d(String str) {
        return new File(m1733a(C0790i.m1486g(), str), "meminfo.txt");
    }

    /* renamed from: e */
    public static File m1748e(Context context) {
        if (f1347d == null) {
            f1347d = new File(m1762j(context) + "/apminsight/CrashCommonLog/" + C0790i.m1485f());
        }
        return f1347d;
    }

    /* renamed from: e */
    public static File m1749e(File file) {
        return new File(file, "callback.json");
    }

    /* renamed from: e */
    public static File m1750e(String str) {
        return new File(m1733a(C0790i.m1486g(), str), "pthreads.txt");
    }

    /* renamed from: f */
    public static File m1751f(Context context) {
        return new File(m1762j(context), "apminsight/CrashCommonLog");
    }

    /* renamed from: f */
    public static File m1752f(File file) {
        return new File(file, "upload.json");
    }

    /* renamed from: f */
    public static File m1753f(String str) {
        return new File(m1733a(C0790i.m1486g(), str), "rountines.txt");
    }

    /* renamed from: g */
    public static File m1754g(Context context) {
        return new File(m1762j(context), "apminsight/issueCrashTimes");
    }

    /* renamed from: g */
    public static File m1755g(File file) {
        return new File(file, "javastack.txt");
    }

    /* renamed from: g */
    public static File m1756g(String str) {
        return new File(m1733a(C0790i.m1486g(), str), "leakd_threads.txt");
    }

    /* renamed from: h */
    public static File m1757h(Context context) {
        return new File(m1762j(context) + "/apminsight/issueCrashTimes/current.times");
    }

    /* renamed from: h */
    public static File m1758h(File file) {
        return new File(m1733a(C0790i.m1486g(), file.getName()), "logcat.txt");
    }

    /* renamed from: i */
    public static File m1759i(Context context) {
        return new File(m1762j(context), "apminsight/alogCrash");
    }

    /* renamed from: i */
    public static File m1760i(File file) {
        return new File(m1733a(C0790i.m1486g(), file.getName()), "fds.txt");
    }

    /* renamed from: j */
    public static File m1761j(File file) {
        return new File(m1733a(C0790i.m1486g(), file.getName()), "threads.txt");
    }

    /* renamed from: j */
    public static String m1762j(Context context) {
        if (TextUtils.isEmpty(f1344a)) {
            try {
                f1344a = context.getFilesDir().getAbsolutePath();
            } catch (Exception e2) {
                f1344a = "/sdcard/";
                e2.printStackTrace();
            }
        }
        return f1344a;
    }

    /* renamed from: k */
    public static File m1763k(File file) {
        return new File(m1733a(C0790i.m1486g(), file.getName()), "meminfo.txt");
    }

    /* renamed from: l */
    public static File m1764l(File file) {
        return new File(m1733a(C0790i.m1486g(), file.getName()), "pthreads.txt");
    }

    /* renamed from: m */
    public static File m1765m(File file) {
        return new File(m1733a(C0790i.m1486g(), file.getName()), "rountines.txt");
    }

    /* renamed from: n */
    public static File m1766n(File file) {
        return new File(m1733a(C0790i.m1486g(), file.getName()), "leakd_threads.txt");
    }

    /* renamed from: o */
    public static File m1767o(File file) {
        return new File(file, "abortmsg.txt");
    }
}
