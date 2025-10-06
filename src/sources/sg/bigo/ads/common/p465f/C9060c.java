package sg.bigo.ads.common.p465f;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.Log;
import androidx.work.WorkRequest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import sg.bigo.ads.common.p470k.C9080a;
import sg.bigo.ads.common.utils.C9135t;

/* renamed from: sg.bigo.ads.common.f.c */
/* loaded from: classes4.dex */
public final class C9060c {

    /* renamed from: a */
    public static List<a> f26252a;

    /* renamed from: b */
    private static HandlerThread f26253b;

    /* renamed from: c */
    private static HandlerC9058a f26254c;

    /* renamed from: d */
    private static HandlerThread f26255d;

    /* renamed from: e */
    private static HandlerC9058a f26256e;

    /* renamed from: f */
    private static HandlerThread f26257f;

    /* renamed from: g */
    private static HandlerC9058a f26258g;

    /* renamed from: h */
    private static HandlerC9058a f26259h;

    /* renamed from: i */
    private static HandlerC9058a f26260i;

    /* renamed from: j */
    private static final WeakHashMap<Object, b> f26261j = new WeakHashMap<>();

    /* renamed from: k */
    private static boolean f26262k = false;

    /* renamed from: sg.bigo.ads.common.f.c$a */
    public interface a {
        /* renamed from: a */
        void mo30455a(Throwable th);
    }

    /* renamed from: sg.bigo.ads.common.f.c$b */
    static class b {

        /* renamed from: a */
        final Runnable f26276a;

        /* renamed from: b */
        final Integer f26277b;

        public b(Runnable runnable, Integer num) {
            this.f26276a = runnable;
            this.f26277b = num;
        }
    }

    static {
        C9135t.m30806a();
    }

    /* renamed from: a */
    public static void m30439a(int i2, Runnable runnable) {
        m30444b(i2, runnable, 0L);
    }

    /* renamed from: a */
    public static void m30440a(int i2, Runnable runnable, long j2) {
        m30444b(i2, runnable, j2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0033, code lost:
    
        if (r2 != null) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0049 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static synchronized void m30441a(java.lang.Runnable r5) {
        /*
            java.lang.Class<sg.bigo.ads.common.f.c> r0 = sg.bigo.ads.common.p465f.C9060c.class
            monitor-enter(r0)
            if (r5 != 0) goto L7
            monitor-exit(r0)
            return
        L7:
            java.util.WeakHashMap<java.lang.Object, sg.bigo.ads.common.f.c$b> r1 = sg.bigo.ads.common.p465f.C9060c.f26261j     // Catch: java.lang.Throwable -> L54
            java.lang.Object r2 = r1.get(r5)     // Catch: java.lang.Throwable -> L54
            sg.bigo.ads.common.f.c$b r2 = (sg.bigo.ads.common.p465f.C9060c.b) r2     // Catch: java.lang.Throwable -> L54
            if (r2 != 0) goto L13
            monitor-exit(r0)
            return
        L13:
            java.lang.Runnable r3 = r2.f26276a     // Catch: java.lang.Throwable -> L54
            if (r3 == 0) goto L52
            java.lang.Integer r2 = r2.f26277b     // Catch: java.lang.Throwable -> L54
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
            sg.bigo.ads.common.f.a r2 = sg.bigo.ads.common.p465f.C9060c.f26258g     // Catch: java.lang.Throwable -> L54
            if (r2 == 0) goto L48
        L35:
            r2.removeCallbacks(r3)     // Catch: java.lang.Throwable -> L54
            goto L48
        L39:
            sg.bigo.ads.common.f.a r2 = sg.bigo.ads.common.p465f.C9060c.f26259h     // Catch: java.lang.Throwable -> L54
            if (r2 == 0) goto L48
            goto L35
        L3e:
            sg.bigo.ads.common.f.a r2 = sg.bigo.ads.common.p465f.C9060c.f26256e     // Catch: java.lang.Throwable -> L54
            if (r2 == 0) goto L48
            goto L35
        L43:
            sg.bigo.ads.common.f.a r2 = sg.bigo.ads.common.p465f.C9060c.f26254c     // Catch: java.lang.Throwable -> L54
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
        throw new UnsupportedOperationException("Method not decompiled: sg.bigo.ads.common.p465f.C9060c.m30441a(java.lang.Runnable):void");
    }

    /* renamed from: a */
    public static synchronized void m30442a(a aVar) {
        synchronized (C9060c.class) {
            if (f26252a == null) {
                f26252a = new ArrayList();
            }
            f26252a.add(aVar);
        }
    }

    /* renamed from: a */
    public static boolean m30443a() {
        return f26255d == Thread.currentThread();
    }

    /* renamed from: b */
    private static synchronized void m30444b(int i2, final Runnable runnable, long j2) {
        final HandlerC9058a handlerC9058a;
        synchronized (C9060c.class) {
            if (runnable == null) {
                return;
            }
            if (f26259h == null) {
                m30454j();
            }
            if (i2 == 0) {
                if (f26253b == null) {
                    m30451g();
                }
                handlerC9058a = f26254c;
            } else if (i2 == 1) {
                if (f26255d == null) {
                    m30452h();
                }
                handlerC9058a = f26256e;
            } else if (i2 != 3) {
                handlerC9058a = f26259h;
            } else {
                if (f26257f == null) {
                    m30453i();
                }
                handlerC9058a = f26258g;
            }
            if (handlerC9058a == null) {
                return;
            }
            final Looper myLooper = Looper.myLooper();
            if (myLooper == null) {
                myLooper = f26259h.getLooper();
            }
            final Runnable runnable2 = new Runnable() { // from class: sg.bigo.ads.common.f.c.1

                /* renamed from: b */
                final /* synthetic */ Runnable f26264b = null;

                /* renamed from: c */
                final /* synthetic */ boolean f26265c = false;

                @Override // java.lang.Runnable
                public final void run() {
                    Runnable runnable3 = C9060c.f26260i != null ? new Runnable() { // from class: sg.bigo.ads.common.f.c.1.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            C9060c.f26259h.post(new Runnable() { // from class: sg.bigo.ads.common.f.c.1.1.1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    C9080a.m30532a(0, "ThreadManager", "这里使用了ThreadManager.post函数运行了一个超过30s的任务");
                                }
                            });
                        }
                    } : null;
                    if (C9060c.f26260i != null) {
                        C9060c.f26260i.postDelayed(runnable3, WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS);
                    }
                    synchronized (C9060c.f26261j) {
                        C9060c.f26261j.remove(runnable);
                    }
                    if (C9060c.f26262k) {
                        runnable.run();
                    } else {
                        try {
                            runnable.run();
                        } catch (Throwable th) {
                            C9080a.m30532a(2, "ThreadManager", "An error occurred while running a task: \n" + Log.getStackTraceString(th));
                            if (C9060c.f26252a != null) {
                                Iterator<a> it = C9060c.f26252a.iterator();
                                while (it.hasNext()) {
                                    it.next().mo30455a(th);
                                }
                            }
                        }
                    }
                    if (C9060c.f26260i != null) {
                        C9060c.f26260i.removeCallbacks(runnable3);
                    }
                    if (this.f26264b != null) {
                        if (this.f26265c || myLooper == C9060c.f26259h.getLooper()) {
                            C9060c.f26259h.post(this.f26264b);
                        } else {
                            new Handler(myLooper).post(this.f26264b);
                        }
                    }
                }
            };
            Runnable runnable3 = new Runnable() { // from class: sg.bigo.ads.common.f.c.2

                /* renamed from: a */
                final /* synthetic */ Runnable f26269a = null;

                /* renamed from: b */
                final /* synthetic */ boolean f26270b = false;

                @Override // java.lang.Runnable
                public final void run() {
                    if (this.f26269a == null) {
                        runnable2.run();
                    } else if (this.f26270b || myLooper == C9060c.f26259h.getLooper()) {
                        C9060c.f26259h.post(new Runnable() { // from class: sg.bigo.ads.common.f.c.2.1
                            @Override // java.lang.Runnable
                            public final void run() {
                                AnonymousClass2.this.f26269a.run();
                                handlerC9058a.post(runnable2);
                            }
                        });
                    } else {
                        new Handler(myLooper).post(new Runnable() { // from class: sg.bigo.ads.common.f.c.2.2
                            @Override // java.lang.Runnable
                            public final void run() {
                                AnonymousClass2.this.f26269a.run();
                                handlerC9058a.post(runnable2);
                            }
                        });
                    }
                }
            };
            WeakHashMap<Object, b> weakHashMap = f26261j;
            synchronized (weakHashMap) {
                weakHashMap.put(runnable, new b(runnable3, Integer.valueOf(i2)));
            }
            handlerC9058a.postDelayed(runnable3, j2);
        }
    }

    /* renamed from: b */
    public static void m30445b(Runnable runnable) {
        if (m30446b()) {
            runnable.run();
        } else {
            m30444b(2, runnable, 0L);
        }
    }

    /* renamed from: b */
    public static boolean m30446b() {
        return Looper.myLooper() == Looper.getMainLooper();
    }

    /* renamed from: g */
    private static synchronized void m30451g() {
        synchronized (C9060c.class) {
            if (f26253b == null) {
                HandlerThread handlerThread = new HandlerThread("BGAd-Background", 10);
                f26253b = handlerThread;
                handlerThread.start();
                f26254c = new HandlerC9058a("BGAd-Background", f26253b.getLooper());
            }
        }
    }

    /* renamed from: h */
    private static synchronized void m30452h() {
        synchronized (C9060c.class) {
            if (f26255d == null) {
                HandlerThread handlerThread = new HandlerThread("BGAd-Work", 5);
                f26255d = handlerThread;
                handlerThread.start();
                f26256e = new HandlerC9058a("BGAd-Work", f26255d.getLooper());
            }
        }
    }

    /* renamed from: i */
    private static synchronized void m30453i() {
        synchronized (C9060c.class) {
            if (f26257f == null) {
                HandlerThread handlerThread = new HandlerThread("BGAd-Normal", 0);
                f26257f = handlerThread;
                handlerThread.start();
                f26258g = new HandlerC9058a("BGAd-Normal", f26257f.getLooper());
            }
        }
    }

    /* renamed from: j */
    private static synchronized void m30454j() {
        synchronized (C9060c.class) {
            if (f26259h == null) {
                f26259h = new HandlerC9058a("BGAd-Background.Main + 38", Looper.getMainLooper());
            }
        }
    }
}
