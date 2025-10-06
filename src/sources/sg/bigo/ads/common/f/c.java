package sg.bigo.ads.common.f;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.Log;
import androidx.work.WorkRequest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import sg.bigo.ads.common.utils.t;

/* loaded from: classes4.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public static List<a> f18480a;

    /* renamed from: b, reason: collision with root package name */
    private static HandlerThread f18481b;

    /* renamed from: c, reason: collision with root package name */
    private static sg.bigo.ads.common.f.a f18482c;

    /* renamed from: d, reason: collision with root package name */
    private static HandlerThread f18483d;

    /* renamed from: e, reason: collision with root package name */
    private static sg.bigo.ads.common.f.a f18484e;

    /* renamed from: f, reason: collision with root package name */
    private static HandlerThread f18485f;

    /* renamed from: g, reason: collision with root package name */
    private static sg.bigo.ads.common.f.a f18486g;

    /* renamed from: h, reason: collision with root package name */
    private static sg.bigo.ads.common.f.a f18487h;

    /* renamed from: i, reason: collision with root package name */
    private static sg.bigo.ads.common.f.a f18488i;

    /* renamed from: j, reason: collision with root package name */
    private static final WeakHashMap<Object, b> f18489j = new WeakHashMap<>();

    /* renamed from: k, reason: collision with root package name */
    private static boolean f18490k = false;

    public interface a {
        void a(Throwable th);
    }

    static class b {

        /* renamed from: a, reason: collision with root package name */
        final Runnable f18504a;

        /* renamed from: b, reason: collision with root package name */
        final Integer f18505b;

        public b(Runnable runnable, Integer num) {
            this.f18504a = runnable;
            this.f18505b = num;
        }
    }

    static {
        t.a();
    }

    public static void a(int i2, Runnable runnable) {
        b(i2, runnable, 0L);
    }

    public static void a(int i2, Runnable runnable, long j2) {
        b(i2, runnable, j2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0033, code lost:
    
        if (r2 != null) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0049 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static synchronized void a(java.lang.Runnable r5) {
        /*
            java.lang.Class<sg.bigo.ads.common.f.c> r0 = sg.bigo.ads.common.f.c.class
            monitor-enter(r0)
            if (r5 != 0) goto L7
            monitor-exit(r0)
            return
        L7:
            java.util.WeakHashMap<java.lang.Object, sg.bigo.ads.common.f.c$b> r1 = sg.bigo.ads.common.f.c.f18489j     // Catch: java.lang.Throwable -> L54
            java.lang.Object r2 = r1.get(r5)     // Catch: java.lang.Throwable -> L54
            sg.bigo.ads.common.f.c$b r2 = (sg.bigo.ads.common.f.c.b) r2     // Catch: java.lang.Throwable -> L54
            if (r2 != 0) goto L13
            monitor-exit(r0)
            return
        L13:
            java.lang.Runnable r3 = r2.f18504a     // Catch: java.lang.Throwable -> L54
            if (r3 == 0) goto L52
            java.lang.Integer r2 = r2.f18505b     // Catch: java.lang.Throwable -> L54
            int r2 = r2.intValue()     // Catch: java.lang.Throwable -> L54
            if (r2 == 0) goto L43
            r4 = 1
            if (r2 == r4) goto L3e
            r4 = 2
            if (r2 == r4) goto L39
            r4 = 3
            if (r2 == r4) goto L31
            r4 = 1024(0x400, float:1.435E-42)
            if (r2 == r4) goto L2d
            goto L48
        L2d:
            r3.run()     // Catch: java.lang.Throwable -> L54
            goto L48
        L31:
            sg.bigo.ads.common.f.a r2 = sg.bigo.ads.common.f.c.f18486g     // Catch: java.lang.Throwable -> L54
            if (r2 == 0) goto L48
        L35:
            r2.removeCallbacks(r3)     // Catch: java.lang.Throwable -> L54
            goto L48
        L39:
            sg.bigo.ads.common.f.a r2 = sg.bigo.ads.common.f.c.f18487h     // Catch: java.lang.Throwable -> L54
            if (r2 == 0) goto L48
            goto L35
        L3e:
            sg.bigo.ads.common.f.a r2 = sg.bigo.ads.common.f.c.f18484e     // Catch: java.lang.Throwable -> L54
            if (r2 == 0) goto L48
            goto L35
        L43:
            sg.bigo.ads.common.f.a r2 = sg.bigo.ads.common.f.c.f18482c     // Catch: java.lang.Throwable -> L54
            if (r2 == 0) goto L48
            goto L35
        L48:
            monitor-enter(r1)     // Catch: java.lang.Throwable -> L54
            r1.remove(r5)     // Catch: java.lang.Throwable -> L4f
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L4f
            monitor-exit(r0)
            return
        L4f:
            r5 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L4f
            throw r5     // Catch: java.lang.Throwable -> L54
        L52:
            monitor-exit(r0)
            return
        L54:
            r5 = move-exception
            monitor-exit(r0)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: sg.bigo.ads.common.f.c.a(java.lang.Runnable):void");
    }

    public static synchronized void a(a aVar) {
        synchronized (c.class) {
            if (f18480a == null) {
                f18480a = new ArrayList();
            }
            f18480a.add(aVar);
        }
    }

    public static boolean a() {
        return f18483d == Thread.currentThread();
    }

    private static synchronized void b(int i2, final Runnable runnable, long j2) {
        final sg.bigo.ads.common.f.a aVar;
        synchronized (c.class) {
            if (runnable == null) {
                return;
            }
            if (f18487h == null) {
                j();
            }
            if (i2 == 0) {
                if (f18481b == null) {
                    g();
                }
                aVar = f18482c;
            } else if (i2 == 1) {
                if (f18483d == null) {
                    h();
                }
                aVar = f18484e;
            } else if (i2 != 3) {
                aVar = f18487h;
            } else {
                if (f18485f == null) {
                    i();
                }
                aVar = f18486g;
            }
            if (aVar == null) {
                return;
            }
            final Looper myLooper = Looper.myLooper();
            if (myLooper == null) {
                myLooper = f18487h.getLooper();
            }
            final Runnable runnable2 = new Runnable() { // from class: sg.bigo.ads.common.f.c.1

                /* renamed from: b, reason: collision with root package name */
                final /* synthetic */ Runnable f18492b = null;

                /* renamed from: c, reason: collision with root package name */
                final /* synthetic */ boolean f18493c = false;

                @Override // java.lang.Runnable
                public final void run() {
                    Runnable runnable3 = c.f18488i != null ? new Runnable() { // from class: sg.bigo.ads.common.f.c.1.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            c.f18487h.post(new Runnable() { // from class: sg.bigo.ads.common.f.c.1.1.1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    sg.bigo.ads.common.k.a.a(0, "ThreadManager", "这里使用了ThreadManager.post函数运行了一个超过30s的任务");
                                }
                            });
                        }
                    } : null;
                    if (c.f18488i != null) {
                        c.f18488i.postDelayed(runnable3, WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS);
                    }
                    synchronized (c.f18489j) {
                        c.f18489j.remove(runnable);
                    }
                    if (c.f18490k) {
                        runnable.run();
                    } else {
                        try {
                            runnable.run();
                        } catch (Throwable th) {
                            sg.bigo.ads.common.k.a.a(2, "ThreadManager", "An error occurred while running a task: \n" + Log.getStackTraceString(th));
                            if (c.f18480a != null) {
                                Iterator<a> it = c.f18480a.iterator();
                                while (it.hasNext()) {
                                    it.next().a(th);
                                }
                            }
                        }
                    }
                    if (c.f18488i != null) {
                        c.f18488i.removeCallbacks(runnable3);
                    }
                    if (this.f18492b != null) {
                        if (this.f18493c || myLooper == c.f18487h.getLooper()) {
                            c.f18487h.post(this.f18492b);
                        } else {
                            new Handler(myLooper).post(this.f18492b);
                        }
                    }
                }
            };
            Runnable runnable3 = new Runnable() { // from class: sg.bigo.ads.common.f.c.2

                /* renamed from: a, reason: collision with root package name */
                final /* synthetic */ Runnable f18497a = null;

                /* renamed from: b, reason: collision with root package name */
                final /* synthetic */ boolean f18498b = false;

                @Override // java.lang.Runnable
                public final void run() {
                    if (this.f18497a == null) {
                        runnable2.run();
                    } else if (this.f18498b || myLooper == c.f18487h.getLooper()) {
                        c.f18487h.post(new Runnable() { // from class: sg.bigo.ads.common.f.c.2.1
                            @Override // java.lang.Runnable
                            public final void run() {
                                AnonymousClass2.this.f18497a.run();
                                aVar.post(runnable2);
                            }
                        });
                    } else {
                        new Handler(myLooper).post(new Runnable() { // from class: sg.bigo.ads.common.f.c.2.2
                            @Override // java.lang.Runnable
                            public final void run() {
                                AnonymousClass2.this.f18497a.run();
                                aVar.post(runnable2);
                            }
                        });
                    }
                }
            };
            WeakHashMap<Object, b> weakHashMap = f18489j;
            synchronized (weakHashMap) {
                weakHashMap.put(runnable, new b(runnable3, Integer.valueOf(i2)));
            }
            aVar.postDelayed(runnable3, j2);
        }
    }

    public static void b(Runnable runnable) {
        if (b()) {
            runnable.run();
        } else {
            b(2, runnable, 0L);
        }
    }

    public static boolean b() {
        return Looper.myLooper() == Looper.getMainLooper();
    }

    private static synchronized void g() {
        synchronized (c.class) {
            if (f18481b == null) {
                HandlerThread handlerThread = new HandlerThread("BGAd-Background", 10);
                f18481b = handlerThread;
                handlerThread.start();
                f18482c = new sg.bigo.ads.common.f.a("BGAd-Background", f18481b.getLooper());
            }
        }
    }

    private static synchronized void h() {
        synchronized (c.class) {
            if (f18483d == null) {
                HandlerThread handlerThread = new HandlerThread("BGAd-Work", 5);
                f18483d = handlerThread;
                handlerThread.start();
                f18484e = new sg.bigo.ads.common.f.a("BGAd-Work", f18483d.getLooper());
            }
        }
    }

    private static synchronized void i() {
        synchronized (c.class) {
            if (f18485f == null) {
                HandlerThread handlerThread = new HandlerThread("BGAd-Normal", 0);
                f18485f = handlerThread;
                handlerThread.start();
                f18486g = new sg.bigo.ads.common.f.a("BGAd-Normal", f18485f.getLooper());
            }
        }
    }

    private static synchronized void j() {
        synchronized (c.class) {
            if (f18487h == null) {
                f18487h = new sg.bigo.ads.common.f.a("BGAd-Background.Main + 38", Looper.getMainLooper());
            }
        }
    }
}
