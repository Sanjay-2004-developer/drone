package com.apm.insight.p015g;

import android.os.Looper;
import android.os.SystemClock;
import androidx.work.WorkRequest;
import com.apm.insight.C0749b;
import com.apm.insight.C0761c;
import com.apm.insight.C0790i;
import com.apm.insight.CrashType;
import com.apm.insight.ICrashCallback;
import com.apm.insight.ICrashFilter;
import com.apm.insight.IOOMCallback;
import com.apm.insight.entity.C0772a;
import com.apm.insight.nativecrash.NativeImpl;
import com.apm.insight.p019k.C0802d;
import com.apm.insight.p019k.RunnableC0807i;
import com.apm.insight.p020l.C0812a;
import com.apm.insight.p020l.C0816e;
import com.apm.insight.p020l.C0820i;
import com.apm.insight.p020l.C0822k;
import com.apm.insight.p020l.C0826o;
import com.apm.insight.p020l.C0828q;
import com.apm.insight.p020l.C0829r;
import com.apm.insight.p020l.C0833v;
import com.apm.insight.runtime.C0845a;
import com.apm.insight.runtime.C0871o;
import com.apm.insight.runtime.C0872p;
import com.apm.insight.runtime.p021a.C0851f;
import java.io.File;
import java.io.FileOutputStream;
import java.io.PrintStream;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;

/* renamed from: com.apm.insight.g.a */
/* loaded from: classes.dex */
public class C0781a implements Thread.UncaughtExceptionHandler {

    /* renamed from: a */
    private static C0781a f1153a = null;

    /* renamed from: i */
    private static volatile boolean f1154i = false;

    /* renamed from: j */
    private static volatile ThreadLocal<Boolean> f1155j = new ThreadLocal<>();

    /* renamed from: l */
    private static ArrayList<AbstractC0782b> f1156l = new ArrayList<>();

    /* renamed from: b */
    private Thread.UncaughtExceptionHandler f1157b;

    /* renamed from: c */
    private InterfaceC0783c f1158c;

    /* renamed from: d */
    private InterfaceC0783c f1159d;

    /* renamed from: e */
    private volatile int f1160e = 0;

    /* renamed from: f */
    private volatile int f1161f = 0;

    /* renamed from: g */
    private ConcurrentHashMap<String, Object> f1162g = new ConcurrentHashMap<>();

    /* renamed from: h */
    private ConcurrentHashMap<String, Object> f1163h = new ConcurrentHashMap<>();

    /* renamed from: k */
    private JSONArray f1164k;

    private C0781a() {
        m1409d();
    }

    /* renamed from: a */
    private static int m1396a(Throwable th, Thread thread) {
        int i2 = 0;
        for (int i3 = 0; i3 < f1156l.size(); i3++) {
            try {
                try {
                    i2 |= f1156l.get(i3).m1419a(th, thread);
                } catch (Throwable th2) {
                    C0761c.m1259a().m1267a("NPTH_CATCH", th2);
                }
            } catch (Throwable unused) {
            }
        }
        return i2;
    }

    /* renamed from: a */
    public static C0781a m1397a() {
        if (f1153a == null) {
            f1153a = new C0781a();
        }
        return f1153a;
    }

    /* renamed from: a */
    private String m1398a(File file, boolean z, Throwable th, String str, Thread thread, boolean z2) {
        String absolutePath = file.getAbsolutePath();
        this.f1163h.put(file.getName(), file);
        try {
            file.getParentFile().mkdirs();
            file.createNewFile();
            NativeImpl.m1853c(absolutePath);
        } catch (Throwable unused) {
        }
        String str2 = null;
        if (z2) {
            int m1865h = NativeImpl.m1865h(absolutePath);
            if (m1865h > 0) {
                try {
                    NativeImpl.m1842a(m1865h, C0812a.m1632c(C0790i.m1486g()));
                    NativeImpl.m1842a(m1865h, "\n");
                    NativeImpl.m1842a(m1865h, th.getMessage());
                    NativeImpl.m1842a(m1865h, "\n");
                    NativeImpl.m1842a(m1865h, th.getClass().getName());
                    if (th.getMessage() != null) {
                        NativeImpl.m1842a(m1865h, ": ");
                        NativeImpl.m1842a(m1865h, th.getMessage());
                    }
                    NativeImpl.m1842a(m1865h, "\n");
                    NativeImpl.m1842a(m1865h, thread.getName());
                    NativeImpl.m1842a(m1865h, "\n");
                } catch (Throwable unused2) {
                }
                try {
                    NativeImpl.m1842a(m1865h, "stack:");
                    NativeImpl.m1842a(m1865h, "\n");
                } catch (Throwable unused3) {
                }
                C0833v.m1814a(th, m1865h);
                NativeImpl.m1850b(m1865h);
            }
        } else {
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file, true);
                if (C0829r.m1784a(32768)) {
                    throw new RuntimeException("test exception before write stack");
                }
                fileOutputStream.write((C0812a.m1632c(C0790i.m1486g()) + "\n").getBytes());
                fileOutputStream.write((th.getMessage() + "\n").getBytes());
                fileOutputStream.write((th + "\n").getBytes());
                fileOutputStream.write((thread.getName() + "\n").getBytes());
                try {
                    fileOutputStream.write("stack:\n".getBytes());
                } catch (Throwable unused4) {
                }
                try {
                } catch (Throwable th2) {
                    try {
                        if (C0829r.m1784a(16384)) {
                            throw new RuntimeException("test exception system write stack");
                        }
                        th.printStackTrace(new PrintStream(fileOutputStream));
                    } catch (Throwable th3) {
                        try {
                            fileOutputStream.write("err:\n".getBytes());
                            fileOutputStream.write((th2 + "\n").getBytes());
                            fileOutputStream.write((th3 + "\n").getBytes());
                        } catch (Throwable unused5) {
                        }
                    }
                }
                if (C0829r.m1784a(8192)) {
                    throw new RuntimeException("test exception npth write stack");
                }
                str2 = C0833v.m1806a(th, thread, new PrintStream(fileOutputStream), Looper.getMainLooper() == Looper.myLooper() ? new C0816e.a() { // from class: com.apm.insight.g.a.1

                    /* renamed from: a */
                    boolean f1165a = false;

                    @Override // com.apm.insight.p020l.C0816e.a
                    /* renamed from: a */
                    public boolean mo1418a(String str3) {
                        if (!this.f1165a && str3.contains("android.os.Looper.loop")) {
                            this.f1165a = true;
                        }
                        return !this.f1165a;
                    }
                } : new C0816e.a());
                C0822k.m1698a(fileOutputStream);
                C0822k.m1698a(fileOutputStream);
            } catch (Throwable unused6) {
            }
        }
        return str2;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(38:7|(1:9)|10|(2:11|12)|(3:184|185|(33:187|15|16|(2:178|179)(2:18|19)|20|21|22|23|(21:(1:26)|29|30|31|(1:33)(1:166)|34|(3:157|(1:159)(1:161)|160)(1:37)|38|(1:155)(3:41|42|43)|44|(1:46)|48|49|(1:51)(1:149)|52|54|(3:135|136|(5:141|142|143|88|(4:(1:68)(2:62|63)|64|65|66)(4:69|1e6|74|75)))|56|(3:80|81|(5:85|86|87|88|(0)(0)))|58|(0)(0))|170|30|31|(0)(0)|34|(0)|157|(0)(0)|160|38|(0)|155|44|(0)|48|49|(0)(0)|52|54|(0)|56|(0)|58|(0)(0)))|14|15|16|(0)(0)|20|21|22|23|(0)|170|30|31|(0)(0)|34|(0)|157|(0)(0)|160|38|(0)|155|44|(0)|48|49|(0)(0)|52|54|(0)|56|(0)|58|(0)(0)) */
    /* JADX WARN: Can't wrap try/catch for region: R(39:7|(1:9)|10|11|12|(3:184|185|(33:187|15|16|(2:178|179)(2:18|19)|20|21|22|23|(21:(1:26)|29|30|31|(1:33)(1:166)|34|(3:157|(1:159)(1:161)|160)(1:37)|38|(1:155)(3:41|42|43)|44|(1:46)|48|49|(1:51)(1:149)|52|54|(3:135|136|(5:141|142|143|88|(4:(1:68)(2:62|63)|64|65|66)(4:69|1e6|74|75)))|56|(3:80|81|(5:85|86|87|88|(0)(0)))|58|(0)(0))|170|30|31|(0)(0)|34|(0)|157|(0)(0)|160|38|(0)|155|44|(0)|48|49|(0)(0)|52|54|(0)|56|(0)|58|(0)(0)))|14|15|16|(0)(0)|20|21|22|23|(0)|170|30|31|(0)(0)|34|(0)|157|(0)(0)|160|38|(0)|155|44|(0)|48|49|(0)(0)|52|54|(0)|56|(0)|58|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x01bc, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x01bd, code lost:
    
        r7 = r1;
        r9 = r3;
        r2 = r2;
        r5 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x01fa, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x01fb, code lost:
    
        r5 = r10;
        r7 = r28;
        r9 = r27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x0207, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x0208, code lost:
    
        r4 = r5;
        r5 = r10;
        r7 = r28;
        r9 = r27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x0213, code lost:
    
        r2 = 1;
        r5 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x020d, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x020e, code lost:
    
        r5 = r10;
        r7 = r28;
        r9 = r27;
        r4 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x0215, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x0216, code lost:
    
        r5 = r10;
        r7 = r28;
        r9 = r27;
        r4 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00ac, code lost:
    
        if (com.apm.insight.C0790i.m1488i().isCrashIgnored(r7) != false) goto L37;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x014e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:149:0x012e A[Catch: all -> 0x01fa, TryCatch #13 {all -> 0x01fa, blocks: (B:51:0x012b, B:52:0x0130, B:149:0x012e), top: B:49:0x0129 }] */
    /* JADX WARN: Removed duplicated region for block: B:159:0x00d1 A[Catch: all -> 0x0207, TRY_ENTER, TryCatch #4 {all -> 0x0207, blocks: (B:38:0x00f6, B:159:0x00d1, B:160:0x00d6, B:161:0x00d4), top: B:34:0x00c3 }] */
    /* JADX WARN: Removed duplicated region for block: B:161:0x00d4 A[Catch: all -> 0x0207, TryCatch #4 {all -> 0x0207, blocks: (B:38:0x00f6, B:159:0x00d1, B:160:0x00d6, B:161:0x00d4), top: B:34:0x00c3 }] */
    /* JADX WARN: Removed duplicated region for block: B:166:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x005b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0066 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00c5 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0106 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0122 A[Catch: all -> 0x01ff, TRY_LEAVE, TryCatch #17 {all -> 0x01ff, blocks: (B:43:0x0114, B:44:0x011c, B:46:0x0122), top: B:42:0x0114 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x012b A[Catch: all -> 0x01fa, TRY_ENTER, TryCatch #13 {all -> 0x01fa, blocks: (B:51:0x012b, B:52:0x0130, B:149:0x012e), top: B:49:0x0129 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x018d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x022f A[Catch: all -> 0x025a, TRY_LEAVE, TryCatch #12 {all -> 0x025a, blocks: (B:94:0x0229, B:96:0x022f), top: B:93:0x0229 }] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0234  */
    /* JADX WARN: Type inference failed for: r1v26, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v32 */
    /* JADX WARN: Type inference failed for: r2v18, types: [com.apm.insight.a.a] */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r9v15, types: [com.apm.insight.g.c] */
    /* JADX WARN: Type inference failed for: r9v20, types: [com.apm.insight.g.c] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.Throwable m1399a(java.lang.Thread r27, java.lang.Throwable r28) {
        /*
            Method dump skipped, instructions count: 648
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apm.insight.p015g.C0781a.m1399a(java.lang.Thread, java.lang.Throwable):java.lang.Throwable");
    }

    /* renamed from: a */
    private void m1400a(Thread thread, Throwable th, boolean z, long j2) {
        List<IOOMCallback> m2036a = C0871o.m2097a().m2036a();
        CrashType crashType = z ? CrashType.LAUNCH : CrashType.JAVA;
        for (IOOMCallback iOOMCallback : m2036a) {
            try {
                if (iOOMCallback instanceof C0749b) {
                    ((C0749b) iOOMCallback).m1159a(crashType, th, thread, j2, this.f1164k);
                } else {
                    iOOMCallback.onCrash(crashType, th, thread, j2);
                }
            } catch (Throwable th2) {
                C0828q.m1779b(th2);
            }
        }
    }

    /* renamed from: a */
    public static void m1401a(final Throwable th) {
        if (th == null) {
            return;
        }
        try {
            C0872p.m2145b().m2196a(new Runnable() { // from class: com.apm.insight.g.a.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        C0772a m1310a = C0772a.m1310a(System.currentTimeMillis(), C0790i.m1486g(), (Thread) null, th);
                        m1310a.m1329a("userdefine", (Object) 1);
                        C0772a m2029a = C0851f.m2028a().m2029a(CrashType.CUSTOM_JAVA, m1310a);
                        if (m2029a != null) {
                            C0802d.m1554a().m1559b(m2029a.m1343h());
                        }
                    } catch (Throwable unused) {
                    }
                }
            });
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public static boolean m1402a(long j2) {
        return C0785e.m1428a(j2);
    }

    /* renamed from: b */
    private static Throwable m1403b(Throwable th, Thread thread) {
        for (int i2 = 0; i2 < f1156l.size(); i2++) {
            try {
                try {
                    f1156l.get(i2).m1420b(th, thread);
                } catch (Throwable th2) {
                    return th2;
                }
            } catch (Throwable unused) {
            }
        }
        if (Looper.getMainLooper() != Looper.myLooper()) {
            return null;
        }
        try {
            Looper.loop();
            return null;
        } catch (Throwable th3) {
            return th3;
        }
    }

    /* renamed from: b */
    public static boolean m1404b() {
        return f1154i;
    }

    /* renamed from: b */
    private boolean m1405b(Thread thread, Throwable th) {
        ICrashFilter m1148b = C0790i.m1476b().m1148b();
        if (m1148b == null) {
            return true;
        }
        try {
            return m1148b.onJavaCrashFilter(th, thread);
        } catch (Throwable unused) {
            return true;
        }
    }

    /* renamed from: c */
    public static void m1406c(final String str) {
        if (str == null) {
            return;
        }
        try {
            C0872p.m2145b().m2196a(new Runnable() { // from class: com.apm.insight.g.a.3
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        C0772a c0772a = new C0772a();
                        c0772a.m1329a("data", (Object) str);
                        c0772a.m1329a("userdefine", (Object) 1);
                        C0772a m2029a = C0851f.m2028a().m2029a(CrashType.CUSTOM_JAVA, c0772a);
                        if (m2029a != null) {
                            C0802d.m1554a().m1559b(m2029a.m1343h());
                        }
                    } catch (Throwable unused) {
                    }
                }
            });
        } catch (Throwable unused) {
        }
    }

    /* renamed from: c */
    private void m1407c(Thread thread, Throwable th) {
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f1157b;
        if (uncaughtExceptionHandler == null || uncaughtExceptionHandler == this || C0829r.m1784a(512)) {
            return;
        }
        this.f1157b.uncaughtException(thread, th);
    }

    /* renamed from: c */
    public static boolean m1408c() {
        Boolean bool = f1155j.get();
        return bool != null && bool.booleanValue();
    }

    /* renamed from: d */
    private void m1409d() {
        Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
        if (defaultUncaughtExceptionHandler != this) {
            this.f1157b = defaultUncaughtExceptionHandler;
            Thread.setDefaultUncaughtExceptionHandler(this);
        }
    }

    /* renamed from: e */
    private void m1410e() {
        synchronized (this) {
            this.f1161f--;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        while (this.f1161f != 0 && SystemClock.uptimeMillis() - uptimeMillis < WorkRequest.MIN_BACKOFF_MILLIS) {
            SystemClock.sleep(50L);
        }
    }

    /* renamed from: f */
    private void m1411f() {
        File m1732a = C0826o.m1732a(C0790i.m1486g());
        File m1731a = C0826o.m1731a();
        if (C0820i.m1686b(m1732a) && C0820i.m1686b(m1731a)) {
            return;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        while (!RunnableC0807i.m1602a() && SystemClock.uptimeMillis() - uptimeMillis < WorkRequest.MIN_BACKOFF_MILLIS) {
            try {
                SystemClock.sleep(500L);
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: g */
    private boolean m1412g() {
        return C0845a.m1934a("exception_modules", "oom_callback") == 1;
    }

    /* renamed from: a */
    public void m1413a(InterfaceC0783c interfaceC0783c) {
        this.f1158c = interfaceC0783c;
    }

    /* renamed from: a */
    public void m1414a(String str) {
        this.f1162g.put(str, new Object());
    }

    /* renamed from: a */
    public void m1415a(Thread thread, Throwable th, boolean z, C0772a c0772a) {
        List<ICrashCallback> m2042c;
        CrashType crashType;
        if (z) {
            m2042c = C0871o.m2097a().m2039b();
            crashType = CrashType.LAUNCH;
        } else {
            m2042c = C0871o.m2097a().m2042c();
            crashType = CrashType.JAVA;
        }
        for (ICrashCallback iCrashCallback : m2042c) {
            long uptimeMillis = SystemClock.uptimeMillis();
            try {
                if (iCrashCallback instanceof C0749b) {
                    ((C0749b) iCrashCallback).m1158a(crashType, C0833v.m1805a(th), thread, this.f1164k);
                } else {
                    iCrashCallback.onCrash(crashType, C0833v.m1805a(th), thread);
                }
                c0772a.m1331b("callback_cost_" + iCrashCallback.getClass().getName(), String.valueOf(SystemClock.uptimeMillis() - uptimeMillis));
            } catch (Throwable th2) {
                C0828q.m1779b(th2);
                c0772a.m1331b("callback_err_" + iCrashCallback.getClass().getName(), String.valueOf(SystemClock.uptimeMillis() - uptimeMillis));
            }
        }
    }

    /* renamed from: b */
    public void m1416b(InterfaceC0783c interfaceC0783c) {
        this.f1159d = interfaceC0783c;
    }

    /* renamed from: b */
    public boolean m1417b(String str) {
        return this.f1162g.containsKey(str);
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        do {
            th = m1399a(thread, th);
        } while (th != null);
    }
}
