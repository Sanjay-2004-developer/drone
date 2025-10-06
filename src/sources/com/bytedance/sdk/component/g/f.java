package com.bytedance.sdk.component.g;

import com.bytedance.sdk.component.g.a;
import com.ironsource.sdk.constants.a;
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
/* loaded from: classes2.dex */
public class f extends e {

    /* renamed from: b, reason: collision with root package name */
    public static c f3989b;

    /* renamed from: e, reason: collision with root package name */
    private static volatile ThreadPoolExecutor f3992e;

    /* renamed from: f, reason: collision with root package name */
    private static volatile ThreadPoolExecutor f3993f;

    /* renamed from: g, reason: collision with root package name */
    private static volatile ThreadPoolExecutor f3994g;

    /* renamed from: h, reason: collision with root package name */
    private static volatile ThreadPoolExecutor f3995h;

    /* renamed from: i, reason: collision with root package name */
    private static volatile ThreadPoolExecutor f3996i;

    /* renamed from: j, reason: collision with root package name */
    private static volatile ThreadPoolExecutor f3997j;

    /* renamed from: k, reason: collision with root package name */
    private static volatile ScheduledExecutorService f3998k;

    /* renamed from: a, reason: collision with root package name */
    public static final int f3988a = Runtime.getRuntime().availableProcessors();

    /* renamed from: c, reason: collision with root package name */
    public static int f3990c = 120;

    /* renamed from: d, reason: collision with root package name */
    public static boolean f3991d = true;

    public static ExecutorService b() {
        if (f3992e == null) {
            synchronized (f.class) {
                if (f3992e == null) {
                    f3992e = new a.C0126a().a(a.C0240a.f11074e).a(0).b(10).a(5L).a(TimeUnit.SECONDS).a(new SynchronousQueue()).a(h()).a(a().createThreadFactory(10, a.C0240a.f11074e)).a();
                }
            }
        }
        return f3992e;
    }

    public static void a(h hVar) {
        if (f3992e == null) {
            b();
        }
        if (hVar == null || f3992e == null) {
            return;
        }
        f3992e.execute(hVar);
    }

    public static ExecutorService c() {
        return a(10);
    }

    public static ExecutorService a(int i2) {
        if (f3993f == null) {
            synchronized (f.class) {
                if (f3993f == null) {
                    f3993f = new a.C0126a().a("io").a(2).b(i2).a(20L).a(TimeUnit.SECONDS).a(new LinkedBlockingQueue()).a(h()).a(a().createThreadFactory(i2, "io")).a();
                    f3993f.allowCoreThreadTimeOut(true);
                }
            }
        }
        return f3993f;
    }

    public static void b(h hVar) {
        if (f3993f == null) {
            c();
        }
        if (f3993f != null) {
            f3993f.execute(hVar);
        }
    }

    public static void a(h hVar, int i2) {
        b(hVar);
    }

    public static void a(h hVar, int i2, int i3) {
        if (f3993f == null) {
            a(i3);
        }
        if (hVar == null || f3993f == null) {
            return;
        }
        hVar.setPriority(i2);
        f3993f.execute(hVar);
    }

    public static ExecutorService d() {
        if (f3995h == null) {
            synchronized (f.class) {
                if (f3995h == null) {
                    f3995h = new a.C0126a().a("log").b(10).a(4).a(20L).a(TimeUnit.SECONDS).a(new PriorityBlockingQueue()).a(h()).a(a().createThreadFactory(10, "log")).a();
                    f3995h.allowCoreThreadTimeOut(true);
                }
            }
        }
        return f3995h;
    }

    public static void c(h hVar) {
        if (f3995h == null) {
            d();
        }
        if (hVar == null || f3995h == null) {
            return;
        }
        f3995h.execute(hVar);
    }

    public static void b(h hVar, int i2) {
        if (hVar != null) {
            hVar.setPriority(i2);
        }
        c(hVar);
    }

    public static ExecutorService e() {
        if (f3997j == null) {
            synchronized (f.class) {
                if (f3997j == null) {
                    f3997j = new a.C0126a().a("aidl").b(10).a(2).a(30L).a(TimeUnit.SECONDS).a(new PriorityBlockingQueue()).a(h()).a(a().createThreadFactory(10, "aidl")).a();
                    f3997j.allowCoreThreadTimeOut(true);
                }
            }
        }
        return f3997j;
    }

    public static void d(h hVar) {
        if (f3997j == null) {
            e();
        }
        if (hVar == null || f3997j == null) {
            return;
        }
        f3997j.execute(hVar);
    }

    public static void c(h hVar, int i2) {
        if (hVar != null) {
            hVar.setPriority(i2);
        }
        d(hVar);
    }

    public static ScheduledExecutorService f() {
        if (f3998k == null) {
            synchronized (f.class) {
                if (f3998k == null) {
                    f3998k = Executors.newSingleThreadScheduledExecutor(a().createThreadFactory(5, "scheduled"));
                }
            }
        }
        return f3998k;
    }

    public static boolean g() {
        return f3991d;
    }

    public static void a(boolean z) {
        f3991d = z;
    }

    public static RejectedExecutionHandler h() {
        return new RejectedExecutionHandler() { // from class: com.bytedance.sdk.component.g.f.1
            @Override // java.util.concurrent.RejectedExecutionHandler
            public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
            }
        };
    }

    public static c i() {
        return f3989b;
    }

    public static void a(c cVar) {
        f3989b = cVar;
    }

    public static ExecutorService b(int i2) {
        if (f3994g == null) {
            synchronized (f.class) {
                if (f3994g == null) {
                    f3994g = new a.C0126a().a("ad").a(2).b(i2).a(20L).a(TimeUnit.SECONDS).a(new LinkedBlockingQueue()).a(h()).a(a().createThreadFactory(i2, "ad")).a();
                    f3994g.allowCoreThreadTimeOut(true);
                }
            }
        }
        return f3994g;
    }

    public static void e(h hVar) {
        if (f3994g == null) {
            b(5);
        }
        if (hVar == null || f3994g == null) {
            return;
        }
        f3994g.execute(hVar);
    }

    public static ExecutorService j() {
        if (f3996i == null) {
            synchronized (f.class) {
                if (f3996i == null) {
                    f3996i = new a.C0126a().a("computation").a(3).b(10).a(20L).a(TimeUnit.SECONDS).a(new PriorityBlockingQueue()).a(h()).a(a().createThreadFactory(10, "computation")).a();
                    f3996i.allowCoreThreadTimeOut(true);
                }
            }
        }
        return f3996i;
    }

    public static void c(int i2) {
        f3990c = i2;
    }
}
