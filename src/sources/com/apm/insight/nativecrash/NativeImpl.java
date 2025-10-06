package com.apm.insight.nativecrash;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.apm.insight.C0761c;
import com.apm.insight.C0790i;
import com.apm.insight.p008b.C0753d;
import com.apm.insight.p008b.C0755f;
import com.apm.insight.p008b.C0756g;
import com.apm.insight.p016h.C0788b;
import com.apm.insight.p020l.C0826o;
import com.apm.insight.p020l.C0832u;
import com.apm.insight.p020l.C0835x;
import java.io.File;

/* loaded from: classes.dex */
public class NativeImpl {

    /* renamed from: a */
    private static volatile boolean f1356a = false;

    /* renamed from: b */
    private static volatile boolean f1357b = false;

    /* renamed from: c */
    private static boolean f1358c = true;

    /* renamed from: a */
    public static int m1840a(int i2) {
        if (f1356a && i2 >= 0) {
            try {
                return doLock("", i2);
            } catch (Throwable unused) {
            }
        }
        return -1;
    }

    /* renamed from: a */
    public static String m1841a(String str) {
        if (f1356a) {
            return doGetCrashHeader(str);
        }
        return null;
    }

    /* renamed from: a */
    public static void m1842a(int i2, String str) {
        if (!f1356a || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            doWriteFile(i2, str, str.length());
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public static void m1843a(long j2) {
    }

    /* renamed from: a */
    public static void m1844a(File file) {
        if (f1356a) {
            doRebuildTombstone(C0826o.m1742c(file).getAbsolutePath(), C0826o.m1738b(file).getAbsolutePath(), C0826o.m1746d(file).getAbsolutePath());
        }
    }

    /* renamed from: a */
    public static void m1845a(String str, String str2, String str3) {
        if (f1356a) {
            try {
                doDumpLogcat(str, str2, str3);
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: a */
    public static void m1846a(boolean z) {
        f1358c = z;
        if (f1356a) {
            doSetResendSigQuit(z ? 1 : 0);
        }
    }

    /* renamed from: a */
    public static boolean m1847a() {
        if (f1357b) {
            return f1356a;
        }
        f1357b = true;
        if (!f1356a) {
            f1356a = C0832u.m1803a("apminsighta");
        }
        return f1356a;
    }

    /* renamed from: a */
    public static boolean m1848a(Context context) {
        String m1454a;
        boolean m1847a = m1847a();
        if (m1847a) {
            String str = C0826o.m1762j(context) + "/apminsight";
            if (new File(context.getApplicationInfo().nativeLibraryDir, "libapminsightb.so").exists()) {
                m1454a = context.getApplicationInfo().nativeLibraryDir;
            } else {
                m1454a = C0788b.m1454a();
                C0788b.m1457b("apminsightb");
            }
            doStart(Build.VERSION.SDK_INT, m1454a, str, C0790i.m1485f(), C0790i.m1491l());
        }
        return m1847a;
    }

    /* renamed from: b */
    public static int m1849b() {
        if (f1356a) {
            return doCreateCallbackThread();
        }
        return -1;
    }

    /* renamed from: b */
    public static void m1850b(int i2) {
        if (f1356a) {
            try {
                doCloseFile(i2);
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: b */
    public static void m1851b(long j2) {
        if (f1356a) {
            try {
                doSetAlogFlushAddr(j2);
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: b */
    public static void m1852b(String str) {
        if (f1356a) {
            doDumpHprof(str);
        }
    }

    /* renamed from: c */
    public static int m1853c(String str) {
        if (f1356a && !TextUtils.isEmpty(str)) {
            try {
                return doLock(str, -1);
            } catch (Throwable unused) {
            }
        }
        return -1;
    }

    /* renamed from: c */
    public static long m1854c(int i2) {
        if (f1356a) {
            return doGetThreadCpuTime(i2);
        }
        return 0L;
    }

    /* renamed from: c */
    public static void m1855c() {
    }

    /* renamed from: c */
    public static void m1856c(long j2) {
        if (f1356a) {
            try {
                doSetAlogLogDirAddr(j2);
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: d */
    public static void m1857d(String str) {
        if (f1356a) {
            try {
                doDumpMemInfo(str);
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: d */
    public static boolean m1858d() {
        if (!f1356a) {
            return false;
        }
        try {
            return doCheckNativeCrash();
        } catch (Throwable unused) {
            return false;
        }
    }

    private static native boolean doCheckNativeCrash();

    private static native void doCloseFile(int i2);

    private static native int doCreateCallbackThread();

    private static native void doDump(String str);

    private static native void doDumpFds(String str);

    private static native void doDumpHprof(String str);

    private static native void doDumpLogcat(String str, String str2, String str3);

    private static native void doDumpMaps(String str);

    private static native void doDumpMemInfo(String str);

    private static native void doDumpThreads(String str);

    private static native long doGetAppCpuTime();

    private static native long doGetChildCpuTime();

    private static native String doGetCrashHeader(String str);

    private static native long doGetDeviceCpuTime();

    private static native int doGetFDCount();

    private static native String[] doGetFdDump(int i2, int i3, int[] iArr, String[] strArr);

    private static native long doGetFreeMemory();

    private static native long doGetThreadCpuTime(int i2);

    private static native int doGetThreadsCount();

    private static native long doGetTotalMemory();

    private static native long doGetVMSize();

    private static native void doInitThreadDump();

    private static native int doLock(String str, int i2);

    private static native int doOpenFile(String str);

    private static native void doRebuildTombstone(String str, String str2, String str3);

    private static native void doSetAlogConfigPath(String str);

    private static native void doSetAlogFlushAddr(long j2);

    private static native void doSetAlogLogDirAddr(long j2);

    private static native void doSetResendSigQuit(int i2);

    private static native void doSetUploadEnd();

    private static native void doSignalMainThread();

    private static native int doStart(int i2, String str, String str2, String str3, int i3);

    private static native void doStartAnrMonitor(int i2);

    private static native void doWriteFile(int i2, String str, int i3);

    /* renamed from: e */
    public static void m1859e(String str) {
        if (f1356a) {
            try {
                doDumpFds(str);
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: e */
    public static boolean m1860e() {
        if (!f1356a) {
            return false;
        }
        try {
            return is64Bit();
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: f */
    public static void m1861f() {
        C0835x.m1839a(new Runnable() { // from class: com.apm.insight.nativecrash.NativeImpl.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    NativeImpl.m1871l();
                } catch (Throwable th) {
                    try {
                        C0761c.m1260a(th, "NPTH_ANR_MONITOR_ERROR");
                    } catch (Throwable unused) {
                    }
                }
            }
        }, "NPTH-AnrMonitor");
    }

    /* renamed from: f */
    public static void m1862f(String str) {
        if (f1356a) {
            try {
                doDumpMaps(str);
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: g */
    public static void m1863g(String str) {
        if (f1356a) {
            try {
                doDumpThreads(str);
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: g */
    public static boolean m1864g() {
        return f1358c;
    }

    /* renamed from: h */
    public static int m1865h(String str) {
        if (!f1356a) {
            return -1;
        }
        try {
            return doOpenFile(str);
        } catch (Throwable unused) {
            return -1;
        }
    }

    /* renamed from: h */
    public static void m1866h() {
        if (f1356a) {
            doSignalMainThread();
        }
    }

    private static void handleNativeCrash(String str) {
        C0838b.onNativeCrash(str);
    }

    /* renamed from: i */
    public static void m1867i() {
        if (f1356a) {
            doSetUploadEnd();
        }
    }

    /* renamed from: i */
    public static void m1868i(String str) {
        if (f1356a) {
            doDump(str);
        }
    }

    private static native boolean is64Bit();

    /* renamed from: j */
    public static void m1869j() {
        if (f1356a) {
            doInitThreadDump();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l */
    public static void m1871l() {
        if (f1356a) {
            try {
                doStartAnrMonitor(Build.VERSION.SDK_INT);
            } catch (Throwable unused) {
            }
        }
    }

    private static void reportEventForAnrMonitor() {
        try {
            System.currentTimeMillis();
            C0790i.m1489j();
            C0755f.m1207b(true);
            C0753d.m1201b();
            C0756g.m1208a(C0790i.m1486g()).m1210a().m1185e();
        } catch (Throwable unused) {
        }
    }
}
