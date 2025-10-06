package com.bytedance.sdk.component.p211g;

import android.os.Looper;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.C2528l;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: ADThreadPoolExecutor.java */
/* renamed from: com.bytedance.sdk.component.g.a */
/* loaded from: classes2.dex */
class C2501a extends ThreadPoolExecutor {

    /* renamed from: a */
    private String f8645a;

    public C2501a(String str, int i2, int i3, long j2, TimeUnit timeUnit, BlockingQueue<Runnable> blockingQueue, ThreadFactory threadFactory, RejectedExecutionHandler rejectedExecutionHandler) {
        super(i2, i3, j2, timeUnit, blockingQueue, threadFactory, rejectedExecutionHandler);
        this.f8645a = str;
    }

    /* renamed from: a */
    private void m13352a(Runnable runnable) {
        try {
            super.execute(runnable);
        } catch (OutOfMemoryError e2) {
            m13353a(runnable, e2);
        } catch (Throwable th) {
            m13354a(runnable, th);
        }
    }

    /* renamed from: a */
    private void m13353a(Runnable runnable, OutOfMemoryError outOfMemoryError) {
        m13354a(runnable, (Throwable) outOfMemoryError);
    }

    /* renamed from: a */
    private void m13354a(Runnable runnable, Throwable th) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        try {
            runnable.run();
        } catch (Throwable th2) {
            C2528l.m13483c("", "try exc failed", th2);
        }
    }

    /* renamed from: a */
    private void m13355a(BlockingQueue<Runnable> blockingQueue, int i2) {
        if (getCorePoolSize() == i2 || blockingQueue == null || blockingQueue.size() > 0) {
            return;
        }
        try {
            setCorePoolSize(i2);
            C2528l.m13479b("ADThreadPoolExecutor", "reduceCoreThreadSize: reduce poolType =  ", this.f8645a, " coreSize=", Integer.valueOf(getCorePoolSize()), "  maxSize=", Integer.valueOf(getMaximumPoolSize()));
        } catch (Exception e2) {
            C2528l.m13482c("ADThreadPoolExecutor", e2.getMessage());
        }
    }

    /* renamed from: a */
    private void m13356a(BlockingQueue<Runnable> blockingQueue, int i2, int i3) {
        if (getCorePoolSize() == i2 || blockingQueue == null || blockingQueue.size() < i3) {
            return;
        }
        try {
            setCorePoolSize(i2);
            C2528l.m13479b("ADThreadPoolExecutor", "increaseCoreThreadSize: increase poolType =  ", this.f8645a, " coreSize=", Integer.valueOf(getCorePoolSize()), "  maxSize=", Integer.valueOf(getMaximumPoolSize()));
        } catch (Exception e2) {
            C2528l.m13482c("ADThreadPoolExecutor", e2.getMessage());
        }
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
    public void execute(final Runnable runnable) {
        BlockingQueue<Runnable> queue;
        if (runnable instanceof AbstractRunnableC2513h) {
            m13352a(new RunnableC2506b((AbstractRunnableC2513h) runnable, this));
        } else {
            m13352a(new RunnableC2506b(new AbstractRunnableC2513h("unknown") { // from class: com.bytedance.sdk.component.g.a.1
                @Override // java.lang.Runnable
                public void run() {
                    runnable.run();
                }
            }, this));
        }
        if (!C2511f.m13412g() || TextUtils.isEmpty(this.f8645a) || (queue = getQueue()) == null) {
            return;
        }
        String str = this.f8645a;
        str.hashCode();
        switch (str) {
            case "io":
                m13356a(queue, C2511f.f8686a + 2, getCorePoolSize() * 2);
                break;
            case "log":
                m13356a(queue, 8, 8);
                break;
            case "aidl":
                m13356a(queue, 5, 5);
                break;
        }
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    protected void afterExecute(Runnable runnable, Throwable th) {
        BlockingQueue<Runnable> queue;
        super.afterExecute(runnable, th);
        if (!C2511f.m13412g() || TextUtils.isEmpty(this.f8645a) || (queue = getQueue()) == null) {
            return;
        }
        String str = this.f8645a;
        str.hashCode();
        switch (str) {
            case "io":
                m13355a(queue, 2);
                break;
            case "log":
                m13355a(queue, 4);
                break;
            case "aidl":
                m13355a(queue, 2);
                break;
        }
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService
    public List<Runnable> shutdownNow() {
        if ("io".equals(this.f8645a) || "aidl".equals(this.f8645a)) {
            return Collections.emptyList();
        }
        return super.shutdownNow();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService
    public void shutdown() {
        if ("io".equals(this.f8645a) || "aidl".equals(this.f8645a)) {
            return;
        }
        super.shutdown();
    }

    /* renamed from: a */
    public String m13357a() {
        return this.f8645a;
    }

    /* compiled from: ADThreadPoolExecutor.java */
    /* renamed from: com.bytedance.sdk.component.g.a$a */
    public static class a {

        /* renamed from: h */
        private RejectedExecutionHandler f8657h;

        /* renamed from: a */
        private String f8650a = "io";

        /* renamed from: b */
        private int f8651b = 1;

        /* renamed from: c */
        private long f8652c = 30;

        /* renamed from: d */
        private TimeUnit f8653d = TimeUnit.SECONDS;

        /* renamed from: e */
        private int f8654e = Integer.MAX_VALUE;

        /* renamed from: f */
        private BlockingQueue<Runnable> f8655f = null;

        /* renamed from: g */
        private ThreadFactory f8656g = null;

        /* renamed from: i */
        private int f8658i = 5;

        /* renamed from: a */
        public a m13368a(String str) {
            this.f8650a = str;
            return this;
        }

        /* renamed from: a */
        public a m13366a(int i2) {
            this.f8651b = i2;
            return this;
        }

        /* renamed from: a */
        public a m13367a(long j2) {
            this.f8652c = j2;
            return this;
        }

        /* renamed from: a */
        public a m13372a(TimeUnit timeUnit) {
            this.f8653d = timeUnit;
            return this;
        }

        /* renamed from: a */
        public a m13369a(BlockingQueue<Runnable> blockingQueue) {
            this.f8655f = blockingQueue;
            return this;
        }

        /* renamed from: a */
        public a m13371a(ThreadFactory threadFactory) {
            this.f8656g = threadFactory;
            return this;
        }

        /* renamed from: a */
        public a m13370a(RejectedExecutionHandler rejectedExecutionHandler) {
            this.f8657h = rejectedExecutionHandler;
            return this;
        }

        /* renamed from: b */
        public a m13374b(int i2) {
            this.f8658i = i2;
            return this;
        }

        /* renamed from: a */
        public C2501a m13373a() {
            if (this.f8656g == null) {
                this.f8656g = C2510e.m13391a().createThreadFactory(this.f8658i, this.f8650a);
            }
            if (this.f8657h == null) {
                this.f8657h = C2511f.m13413h();
            }
            if (this.f8655f == null) {
                this.f8655f = new LinkedBlockingQueue();
            }
            return new C2501a(this.f8650a, this.f8651b, this.f8654e, this.f8652c, this.f8653d, this.f8655f, this.f8656g, this.f8657h);
        }
    }
}
