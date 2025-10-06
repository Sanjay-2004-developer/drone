package com.bytedance.sdk.component.p211g;

import com.bytedance.sdk.component.p211g.C2501a;
import com.ironsource.sdk.constants.C7198a;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: TTExecutor.java */
/* renamed from: com.bytedance.sdk.component.g.f */
/* loaded from: classes2.dex */
public class C2511f extends C2510e {

    /* renamed from: b */
    public static InterfaceC2508c f8687b;

    /* renamed from: e */
    private static volatile ThreadPoolExecutor f8690e;

    /* renamed from: f */
    private static volatile ThreadPoolExecutor f8691f;

    /* renamed from: g */
    private static volatile ThreadPoolExecutor f8692g;

    /* renamed from: h */
    private static volatile ThreadPoolExecutor f8693h;

    /* renamed from: i */
    private static volatile ThreadPoolExecutor f8694i;

    /* renamed from: j */
    private static volatile ThreadPoolExecutor f8695j;

    /* renamed from: k */
    private static volatile ScheduledExecutorService f8696k;

    /* renamed from: a */
    public static final int f8686a = Runtime.getRuntime().availableProcessors();

    /* renamed from: c */
    public static int f8688c = 120;

    /* renamed from: d */
    public static boolean f8689d = true;

    /* renamed from: b */
    public static ExecutorService m13399b() {
        if (f8690e == null) {
            synchronized (C2511f.class) {
                if (f8690e == null) {
                    f8690e = new C2501a.a().m13368a(C7198a.a.f17408e).m13366a(0).m13374b(10).m13367a(5L).m13372a(TimeUnit.SECONDS).m13369a(new SynchronousQueue()).m13370a(m13413h()).m13371a(m13391a().createThreadFactory(10, C7198a.a.f17408e)).m13373a();
                }
            }
        }
        return f8690e;
    }

    /* renamed from: a */
    public static void m13395a(AbstractRunnableC2513h abstractRunnableC2513h) {
        if (f8690e == null) {
            m13399b();
        }
        if (abstractRunnableC2513h == null || f8690e == null) {
            return;
        }
        f8690e.execute(abstractRunnableC2513h);
    }

    /* renamed from: c */
    public static ExecutorService m13403c() {
        return m13393a(10);
    }

    /* renamed from: a */
    public static ExecutorService m13393a(int i2) {
        if (f8691f == null) {
            synchronized (C2511f.class) {
                if (f8691f == null) {
                    f8691f = new C2501a.a().m13368a("io").m13366a(2).m13374b(i2).m13367a(20L).m13372a(TimeUnit.SECONDS).m13369a(new LinkedBlockingQueue()).m13370a(m13413h()).m13371a(m13391a().createThreadFactory(i2, "io")).m13373a();
                    f8691f.allowCoreThreadTimeOut(true);
                }
            }
        }
        return f8691f;
    }

    /* renamed from: b */
    public static void m13401b(AbstractRunnableC2513h abstractRunnableC2513h) {
        if (f8691f == null) {
            m13403c();
        }
        if (f8691f != null) {
            f8691f.execute(abstractRunnableC2513h);
        }
    }

    /* renamed from: a */
    public static void m13396a(AbstractRunnableC2513h abstractRunnableC2513h, int i2) {
        m13401b(abstractRunnableC2513h);
    }

    /* renamed from: a */
    public static void m13397a(AbstractRunnableC2513h abstractRunnableC2513h, int i2, int i3) {
        if (f8691f == null) {
            m13393a(i3);
        }
        if (abstractRunnableC2513h == null || f8691f == null) {
            return;
        }
        abstractRunnableC2513h.setPriority(i2);
        f8691f.execute(abstractRunnableC2513h);
    }

    /* renamed from: d */
    public static ExecutorService m13407d() {
        if (f8693h == null) {
            synchronized (C2511f.class) {
                if (f8693h == null) {
                    f8693h = new C2501a.a().m13368a("log").m13374b(10).m13366a(4).m13367a(20L).m13372a(TimeUnit.SECONDS).m13369a(new PriorityBlockingQueue()).m13370a(m13413h()).m13371a(m13391a().createThreadFactory(10, "log")).m13373a();
                    f8693h.allowCoreThreadTimeOut(true);
                }
            }
        }
        return f8693h;
    }

    /* renamed from: c */
    public static void m13405c(AbstractRunnableC2513h abstractRunnableC2513h) {
        if (f8693h == null) {
            m13407d();
        }
        if (abstractRunnableC2513h == null || f8693h == null) {
            return;
        }
        f8693h.execute(abstractRunnableC2513h);
    }

    /* renamed from: b */
    public static void m13402b(AbstractRunnableC2513h abstractRunnableC2513h, int i2) {
        if (abstractRunnableC2513h != null) {
            abstractRunnableC2513h.setPriority(i2);
        }
        m13405c(abstractRunnableC2513h);
    }

    /* renamed from: e */
    public static ExecutorService m13409e() {
        if (f8695j == null) {
            synchronized (C2511f.class) {
                if (f8695j == null) {
                    f8695j = new C2501a.a().m13368a("aidl").m13374b(10).m13366a(2).m13367a(30L).m13372a(TimeUnit.SECONDS).m13369a(new PriorityBlockingQueue()).m13370a(m13413h()).m13371a(m13391a().createThreadFactory(10, "aidl")).m13373a();
                    f8695j.allowCoreThreadTimeOut(true);
                }
            }
        }
        return f8695j;
    }

    /* renamed from: d */
    public static void m13408d(AbstractRunnableC2513h abstractRunnableC2513h) {
        if (f8695j == null) {
            m13409e();
        }
        if (abstractRunnableC2513h == null || f8695j == null) {
            return;
        }
        f8695j.execute(abstractRunnableC2513h);
    }

    /* renamed from: c */
    public static void m13406c(AbstractRunnableC2513h abstractRunnableC2513h, int i2) {
        if (abstractRunnableC2513h != null) {
            abstractRunnableC2513h.setPriority(i2);
        }
        m13408d(abstractRunnableC2513h);
    }

    /* renamed from: f */
    public static ScheduledExecutorService m13411f() {
        if (f8696k == null) {
            synchronized (C2511f.class) {
                if (f8696k == null) {
                    f8696k = Executors.newSingleThreadScheduledExecutor(m13391a().createThreadFactory(5, "scheduled"));
                }
            }
        }
        return f8696k;
    }

    /* renamed from: g */
    public static boolean m13412g() {
        return f8689d;
    }

    /* renamed from: a */
    public static void m13398a(boolean z) {
        f8689d = z;
    }

    /* renamed from: h */
    public static RejectedExecutionHandler m13413h() {
        return new RejectedExecutionHandler() { // from class: com.bytedance.sdk.component.g.f.1
            @Override // java.util.concurrent.RejectedExecutionHandler
            public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
            }
        };
    }

    /* renamed from: i */
    public static InterfaceC2508c m13414i() {
        return f8687b;
    }

    /* renamed from: a */
    public static void m13394a(InterfaceC2508c interfaceC2508c) {
        f8687b = interfaceC2508c;
    }

    /* renamed from: b */
    public static ExecutorService m13400b(int i2) {
        if (f8692g == null) {
            synchronized (C2511f.class) {
                if (f8692g == null) {
                    f8692g = new C2501a.a().m13368a("ad").m13366a(2).m13374b(i2).m13367a(20L).m13372a(TimeUnit.SECONDS).m13369a(new LinkedBlockingQueue()).m13370a(m13413h()).m13371a(m13391a().createThreadFactory(i2, "ad")).m13373a();
                    f8692g.allowCoreThreadTimeOut(true);
                }
            }
        }
        return f8692g;
    }

    /* renamed from: e */
    public static void m13410e(AbstractRunnableC2513h abstractRunnableC2513h) {
        if (f8692g == null) {
            m13400b(5);
        }
        if (abstractRunnableC2513h == null || f8692g == null) {
            return;
        }
        f8692g.execute(abstractRunnableC2513h);
    }

    /* renamed from: j */
    public static ExecutorService m13415j() {
        if (f8694i == null) {
            synchronized (C2511f.class) {
                if (f8694i == null) {
                    f8694i = new C2501a.a().m13368a("computation").m13366a(3).m13374b(10).m13367a(20L).m13372a(TimeUnit.SECONDS).m13369a(new PriorityBlockingQueue()).m13370a(m13413h()).m13371a(m13391a().createThreadFactory(10, "computation")).m13373a();
                    f8694i.allowCoreThreadTimeOut(true);
                }
            }
        }
        return f8694i;
    }

    /* renamed from: c */
    public static void m13404c(int i2) {
        f8688c = i2;
    }
}
