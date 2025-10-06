package com.bytedance.sdk.component.g;

import android.os.Looper;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.l;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: ADThreadPoolExecutor.java */
/* loaded from: classes2.dex */
class a extends ThreadPoolExecutor {

    /* renamed from: a, reason: collision with root package name */
    private String f3947a;

    public a(String str, int i2, int i3, long j2, TimeUnit timeUnit, BlockingQueue<Runnable> blockingQueue, ThreadFactory threadFactory, RejectedExecutionHandler rejectedExecutionHandler) {
        super(i2, i3, j2, timeUnit, blockingQueue, threadFactory, rejectedExecutionHandler);
        this.f3947a = str;
    }

    private void a(Runnable runnable) {
        try {
            super.execute(runnable);
        } catch (OutOfMemoryError e2) {
            a(runnable, e2);
        } catch (Throwable th) {
            a(runnable, th);
        }
    }

    private void a(Runnable runnable, OutOfMemoryError outOfMemoryError) {
        a(runnable, (Throwable) outOfMemoryError);
    }

    private void a(Runnable runnable, Throwable th) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        try {
            runnable.run();
        } catch (Throwable th2) {
            l.c("", "try exc failed", th2);
        }
    }

    private void a(BlockingQueue<Runnable> blockingQueue, int i2) {
        if (getCorePoolSize() == i2 || blockingQueue == null || blockingQueue.size() > 0) {
            return;
        }
        try {
            setCorePoolSize(i2);
            l.b("ADThreadPoolExecutor", "reduceCoreThreadSize: reduce poolType =  ", this.f3947a, " coreSize=", Integer.valueOf(getCorePoolSize()), "  maxSize=", Integer.valueOf(getMaximumPoolSize()));
        } catch (Exception e2) {
            l.c("ADThreadPoolExecutor", e2.getMessage());
        }
    }

    private void a(BlockingQueue<Runnable> blockingQueue, int i2, int i3) {
        if (getCorePoolSize() == i2 || blockingQueue == null || blockingQueue.size() < i3) {
            return;
        }
        try {
            setCorePoolSize(i2);
            l.b("ADThreadPoolExecutor", "increaseCoreThreadSize: increase poolType =  ", this.f3947a, " coreSize=", Integer.valueOf(getCorePoolSize()), "  maxSize=", Integer.valueOf(getMaximumPoolSize()));
        } catch (Exception e2) {
            l.c("ADThreadPoolExecutor", e2.getMessage());
        }
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
    public void execute(final Runnable runnable) {
        BlockingQueue<Runnable> queue;
        if (runnable instanceof h) {
            a(new b((h) runnable, this));
        } else {
            a(new b(new h("unknown") { // from class: com.bytedance.sdk.component.g.a.1
                @Override // java.lang.Runnable
                public void run() {
                    runnable.run();
                }
            }, this));
        }
        if (!f.g() || TextUtils.isEmpty(this.f3947a) || (queue = getQueue()) == null) {
            return;
        }
        String str = this.f3947a;
        str.hashCode();
        switch (str) {
            case "io":
                a(queue, f.f3988a + 2, getCorePoolSize() * 2);
                break;
            case "log":
                a(queue, 8, 8);
                break;
            case "aidl":
                a(queue, 5, 5);
                break;
        }
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    protected void afterExecute(Runnable runnable, Throwable th) {
        BlockingQueue<Runnable> queue;
        super.afterExecute(runnable, th);
        if (!f.g() || TextUtils.isEmpty(this.f3947a) || (queue = getQueue()) == null) {
            return;
        }
        String str = this.f3947a;
        str.hashCode();
        switch (str) {
            case "io":
                a(queue, 2);
                break;
            case "log":
                a(queue, 4);
                break;
            case "aidl":
                a(queue, 2);
                break;
        }
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService
    public List<Runnable> shutdownNow() {
        if ("io".equals(this.f3947a) || "aidl".equals(this.f3947a)) {
            return Collections.emptyList();
        }
        return super.shutdownNow();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService
    public void shutdown() {
        if ("io".equals(this.f3947a) || "aidl".equals(this.f3947a)) {
            return;
        }
        super.shutdown();
    }

    public String a() {
        return this.f3947a;
    }

    /* compiled from: ADThreadPoolExecutor.java */
    /* renamed from: com.bytedance.sdk.component.g.a$a, reason: collision with other inner class name */
    public static class C0126a {

        /* renamed from: h, reason: collision with root package name */
        private RejectedExecutionHandler f3959h;

        /* renamed from: a, reason: collision with root package name */
        private String f3952a = "io";

        /* renamed from: b, reason: collision with root package name */
        private int f3953b = 1;

        /* renamed from: c, reason: collision with root package name */
        private long f3954c = 30;

        /* renamed from: d, reason: collision with root package name */
        private TimeUnit f3955d = TimeUnit.SECONDS;

        /* renamed from: e, reason: collision with root package name */
        private int f3956e = Integer.MAX_VALUE;

        /* renamed from: f, reason: collision with root package name */
        private BlockingQueue<Runnable> f3957f = null;

        /* renamed from: g, reason: collision with root package name */
        private ThreadFactory f3958g = null;

        /* renamed from: i, reason: collision with root package name */
        private int f3960i = 5;

        public C0126a a(String str) {
            this.f3952a = str;
            return this;
        }

        public C0126a a(int i2) {
            this.f3953b = i2;
            return this;
        }

        public C0126a a(long j2) {
            this.f3954c = j2;
            return this;
        }

        public C0126a a(TimeUnit timeUnit) {
            this.f3955d = timeUnit;
            return this;
        }

        public C0126a a(BlockingQueue<Runnable> blockingQueue) {
            this.f3957f = blockingQueue;
            return this;
        }

        public C0126a a(ThreadFactory threadFactory) {
            this.f3958g = threadFactory;
            return this;
        }

        public C0126a a(RejectedExecutionHandler rejectedExecutionHandler) {
            this.f3959h = rejectedExecutionHandler;
            return this;
        }

        public C0126a b(int i2) {
            this.f3960i = i2;
            return this;
        }

        public a a() {
            if (this.f3958g == null) {
                this.f3958g = e.a().createThreadFactory(this.f3960i, this.f3952a);
            }
            if (this.f3959h == null) {
                this.f3959h = f.h();
            }
            if (this.f3957f == null) {
                this.f3957f = new LinkedBlockingQueue();
            }
            return new a(this.f3952a, this.f3953b, this.f3956e, this.f3954c, this.f3955d, this.f3957f, this.f3958g, this.f3959h);
        }
    }
}
