package com.apm.insight.g;

import android.os.Looper;
import android.os.SystemClock;
import androidx.work.WorkRequest;
import com.apm.insight.CrashType;
import com.apm.insight.ICrashCallback;
import com.apm.insight.ICrashFilter;
import com.apm.insight.IOOMCallback;
import com.apm.insight.i;
import com.apm.insight.l.e;
import com.apm.insight.l.k;
import com.apm.insight.l.q;
import com.apm.insight.l.r;
import com.apm.insight.l.v;
import com.apm.insight.nativecrash.NativeImpl;
import com.apm.insight.runtime.a.f;
import com.apm.insight.runtime.o;
import com.apm.insight.runtime.p;
import java.io.File;
import java.io.FileOutputStream;
import java.io.PrintStream;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;

/* loaded from: classes.dex */
public class a implements Thread.UncaughtExceptionHandler {

    /* renamed from: a, reason: collision with root package name */
    private static a f990a = null;

    /* renamed from: i, reason: collision with root package name */
    private static volatile boolean f991i = false;

    /* renamed from: j, reason: collision with root package name */
    private static volatile ThreadLocal<Boolean> f992j = new ThreadLocal<>();

    /* renamed from: l, reason: collision with root package name */
    private static ArrayList<b> f993l = new ArrayList<>();

    /* renamed from: b, reason: collision with root package name */
    private Thread.UncaughtExceptionHandler f994b;

    /* renamed from: c, reason: collision with root package name */
    private c f995c;

    /* renamed from: d, reason: collision with root package name */
    private c f996d;

    /* renamed from: e, reason: collision with root package name */
    private volatile int f997e = 0;

    /* renamed from: f, reason: collision with root package name */
    private volatile int f998f = 0;

    /* renamed from: g, reason: collision with root package name */
    private ConcurrentHashMap<String, Object> f999g = new ConcurrentHashMap<>();

    /* renamed from: h, reason: collision with root package name */
    private ConcurrentHashMap<String, Object> f1000h = new ConcurrentHashMap<>();

    /* renamed from: k, reason: collision with root package name */
    private JSONArray f1001k;

    private a() {
        d();
    }

    private static int a(Throwable th, Thread thread) {
        int i2 = 0;
        for (int i3 = 0; i3 < f993l.size(); i3++) {
            try {
                try {
                    i2 |= f993l.get(i3).a(th, thread);
                } catch (Throwable th2) {
                    com.apm.insight.c.a().a("NPTH_CATCH", th2);
                }
            } catch (Throwable unused) {
            }
        }
        return i2;
    }

    public static a a() {
        if (f990a == null) {
            f990a = new a();
        }
        return f990a;
    }

    private String a(File file, boolean z, Throwable th, String str, Thread thread, boolean z2) {
        String absolutePath = file.getAbsolutePath();
        this.f1000h.put(file.getName(), file);
        try {
            file.getParentFile().mkdirs();
            file.createNewFile();
            NativeImpl.c(absolutePath);
        } catch (Throwable unused) {
        }
        String str2 = null;
        if (z2) {
            int h2 = NativeImpl.h(absolutePath);
            if (h2 > 0) {
                try {
                    NativeImpl.a(h2, com.apm.insight.l.a.c(i.g()));
                    NativeImpl.a(h2, "\n");
                    NativeImpl.a(h2, th.getMessage());
                    NativeImpl.a(h2, "\n");
                    NativeImpl.a(h2, th.getClass().getName());
                    if (th.getMessage() != null) {
                        NativeImpl.a(h2, ": ");
                        NativeImpl.a(h2, th.getMessage());
                    }
                    NativeImpl.a(h2, "\n");
                    NativeImpl.a(h2, thread.getName());
                    NativeImpl.a(h2, "\n");
                } catch (Throwable unused2) {
                }
                try {
                    NativeImpl.a(h2, "stack:");
                    NativeImpl.a(h2, "\n");
                } catch (Throwable unused3) {
                }
                v.a(th, h2);
                NativeImpl.b(h2);
            }
        } else {
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file, true);
                if (r.a(32768)) {
                    throw new RuntimeException("test exception before write stack");
                }
                fileOutputStream.write((com.apm.insight.l.a.c(i.g()) + "\n").getBytes());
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
                        if (r.a(16384)) {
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
                if (r.a(8192)) {
                    throw new RuntimeException("test exception npth write stack");
                }
                str2 = v.a(th, thread, new PrintStream(fileOutputStream), Looper.getMainLooper() == Looper.myLooper() ? new e.a() { // from class: com.apm.insight.g.a.1

                    /* renamed from: a, reason: collision with root package name */
                    boolean f1002a = false;

                    @Override // com.apm.insight.l.e.a
                    public boolean a(String str3) {
                        if (!this.f1002a && str3.contains("android.os.Looper.loop")) {
                            this.f1002a = true;
                        }
                        return !this.f1002a;
                    }
                } : new e.a());
                k.a(fileOutputStream);
                k.a(fileOutputStream);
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
    
        if (com.apm.insight.i.i().isCrashIgnored(r7) != false) goto L37;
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
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.Throwable a(java.lang.Thread r27, java.lang.Throwable r28) {
        /*
            Method dump skipped, instructions count: 648
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apm.insight.g.a.a(java.lang.Thread, java.lang.Throwable):java.lang.Throwable");
    }

    private void a(Thread thread, Throwable th, boolean z, long j2) {
        List<IOOMCallback> a2 = o.a().a();
        CrashType crashType = z ? CrashType.LAUNCH : CrashType.JAVA;
        for (IOOMCallback iOOMCallback : a2) {
            try {
                if (iOOMCallback instanceof com.apm.insight.b) {
                    ((com.apm.insight.b) iOOMCallback).a(crashType, th, thread, j2, this.f1001k);
                } else {
                    iOOMCallback.onCrash(crashType, th, thread, j2);
                }
            } catch (Throwable th2) {
                q.b(th2);
            }
        }
    }

    public static void a(final Throwable th) {
        if (th == null) {
            return;
        }
        try {
            p.b().a(new Runnable() { // from class: com.apm.insight.g.a.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        com.apm.insight.entity.a a2 = com.apm.insight.entity.a.a(System.currentTimeMillis(), i.g(), (Thread) null, th);
                        a2.a("userdefine", (Object) 1);
                        com.apm.insight.entity.a a3 = f.a().a(CrashType.CUSTOM_JAVA, a2);
                        if (a3 != null) {
                            com.apm.insight.k.d.a().b(a3.h());
                        }
                    } catch (Throwable unused) {
                    }
                }
            });
        } catch (Throwable unused) {
        }
    }

    public static boolean a(long j2) {
        return e.a(j2);
    }

    private static Throwable b(Throwable th, Thread thread) {
        for (int i2 = 0; i2 < f993l.size(); i2++) {
            try {
                try {
                    f993l.get(i2).b(th, thread);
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

    public static boolean b() {
        return f991i;
    }

    private boolean b(Thread thread, Throwable th) {
        ICrashFilter b2 = i.b().b();
        if (b2 == null) {
            return true;
        }
        try {
            return b2.onJavaCrashFilter(th, thread);
        } catch (Throwable unused) {
            return true;
        }
    }

    public static void c(final String str) {
        if (str == null) {
            return;
        }
        try {
            p.b().a(new Runnable() { // from class: com.apm.insight.g.a.3
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        com.apm.insight.entity.a aVar = new com.apm.insight.entity.a();
                        aVar.a("data", (Object) str);
                        aVar.a("userdefine", (Object) 1);
                        com.apm.insight.entity.a a2 = f.a().a(CrashType.CUSTOM_JAVA, aVar);
                        if (a2 != null) {
                            com.apm.insight.k.d.a().b(a2.h());
                        }
                    } catch (Throwable unused) {
                    }
                }
            });
        } catch (Throwable unused) {
        }
    }

    private void c(Thread thread, Throwable th) {
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f994b;
        if (uncaughtExceptionHandler == null || uncaughtExceptionHandler == this || r.a(512)) {
            return;
        }
        this.f994b.uncaughtException(thread, th);
    }

    public static boolean c() {
        Boolean bool = f992j.get();
        return bool != null && bool.booleanValue();
    }

    private void d() {
        Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
        if (defaultUncaughtExceptionHandler != this) {
            this.f994b = defaultUncaughtExceptionHandler;
            Thread.setDefaultUncaughtExceptionHandler(this);
        }
    }

    private void e() {
        synchronized (this) {
            this.f998f--;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        while (this.f998f != 0 && SystemClock.uptimeMillis() - uptimeMillis < WorkRequest.MIN_BACKOFF_MILLIS) {
            SystemClock.sleep(50L);
        }
    }

    private void f() {
        File a2 = com.apm.insight.l.o.a(i.g());
        File a3 = com.apm.insight.l.o.a();
        if (com.apm.insight.l.i.b(a2) && com.apm.insight.l.i.b(a3)) {
            return;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        while (!com.apm.insight.k.i.a() && SystemClock.uptimeMillis() - uptimeMillis < WorkRequest.MIN_BACKOFF_MILLIS) {
            try {
                SystemClock.sleep(500L);
            } catch (Throwable unused) {
            }
        }
    }

    private boolean g() {
        return com.apm.insight.runtime.a.a("exception_modules", "oom_callback") == 1;
    }

    public void a(c cVar) {
        this.f995c = cVar;
    }

    public void a(String str) {
        this.f999g.put(str, new Object());
    }

    public void a(Thread thread, Throwable th, boolean z, com.apm.insight.entity.a aVar) {
        List<ICrashCallback> c2;
        CrashType crashType;
        if (z) {
            c2 = o.a().b();
            crashType = CrashType.LAUNCH;
        } else {
            c2 = o.a().c();
            crashType = CrashType.JAVA;
        }
        for (ICrashCallback iCrashCallback : c2) {
            long uptimeMillis = SystemClock.uptimeMillis();
            try {
                if (iCrashCallback instanceof com.apm.insight.b) {
                    ((com.apm.insight.b) iCrashCallback).a(crashType, v.a(th), thread, this.f1001k);
                } else {
                    iCrashCallback.onCrash(crashType, v.a(th), thread);
                }
                aVar.b("callback_cost_" + iCrashCallback.getClass().getName(), String.valueOf(SystemClock.uptimeMillis() - uptimeMillis));
            } catch (Throwable th2) {
                q.b(th2);
                aVar.b("callback_err_" + iCrashCallback.getClass().getName(), String.valueOf(SystemClock.uptimeMillis() - uptimeMillis));
            }
        }
    }

    public void b(c cVar) {
        this.f996d = cVar;
    }

    public boolean b(String str) {
        return this.f999g.containsKey(str);
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        do {
            th = a(thread, th);
        } while (th != null);
    }
}
