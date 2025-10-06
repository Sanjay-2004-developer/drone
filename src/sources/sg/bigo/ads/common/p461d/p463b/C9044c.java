package sg.bigo.ads.common.p461d.p463b;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import sg.bigo.ads.common.p465f.ThreadFactoryC9059b;

/* renamed from: sg.bigo.ads.common.d.b.c */
/* loaded from: classes4.dex */
class C9044c extends ThreadPoolExecutor {

    /* renamed from: a */
    private static C9044c f26220a;

    private C9044c(TimeUnit timeUnit, BlockingQueue<Runnable> blockingQueue, ThreadFactory threadFactory, RejectedExecutionHandler rejectedExecutionHandler) {
        super(5, 8, 3000L, timeUnit, blockingQueue, threadFactory, rejectedExecutionHandler);
    }

    /* renamed from: a */
    protected static synchronized C9044c m30337a() {
        C9044c c9044c;
        synchronized (C9044c.class) {
            if (f26220a == null) {
                synchronized (C9044c.class) {
                    if (f26220a == null) {
                        m30338b();
                    }
                }
            }
            c9044c = f26220a;
        }
        return c9044c;
    }

    /* renamed from: b */
    private static synchronized void m30338b() {
        synchronized (C9044c.class) {
            f26220a = new C9044c(TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new ThreadFactoryC9059b("Download"), new ThreadPoolExecutor.AbortPolicy());
        }
    }
}
