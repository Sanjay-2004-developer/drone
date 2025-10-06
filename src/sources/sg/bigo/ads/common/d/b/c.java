package sg.bigo.ads.common.d.b;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes4.dex */
class c extends ThreadPoolExecutor {

    /* renamed from: a, reason: collision with root package name */
    private static c f18448a;

    private c(TimeUnit timeUnit, BlockingQueue<Runnable> blockingQueue, ThreadFactory threadFactory, RejectedExecutionHandler rejectedExecutionHandler) {
        super(5, 8, 3000L, timeUnit, blockingQueue, threadFactory, rejectedExecutionHandler);
    }

    protected static synchronized c a() {
        c cVar;
        synchronized (c.class) {
            if (f18448a == null) {
                synchronized (c.class) {
                    if (f18448a == null) {
                        b();
                    }
                }
            }
            cVar = f18448a;
        }
        return cVar;
    }

    private static synchronized void b() {
        synchronized (c.class) {
            f18448a = new c(TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new sg.bigo.ads.common.f.b("Download"), new ThreadPoolExecutor.AbortPolicy());
        }
    }
}
