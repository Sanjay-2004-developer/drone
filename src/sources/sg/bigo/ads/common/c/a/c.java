package sg.bigo.ads.common.c.a;

import java.util.LinkedList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes4.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    final LinkedList<Runnable> f18365a = new LinkedList<>();

    /* renamed from: b, reason: collision with root package name */
    final Object f18366b = new Object();

    /* renamed from: c, reason: collision with root package name */
    final ThreadPoolExecutor f18367c;

    static class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final CountDownLatch f18371a = new CountDownLatch(1);

        /* renamed from: b, reason: collision with root package name */
        Runnable f18372b = new Runnable() { // from class: sg.bigo.ads.common.c.a.c.a.1
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    a.this.f18371a.await();
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
            }
        };

        /* renamed from: c, reason: collision with root package name */
        private final Runnable f18373c;

        public a(Runnable runnable) {
            this.f18373c = runnable;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f18373c.run();
            this.f18371a.countDown();
        }
    }

    public c() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 10L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new sg.bigo.ads.common.f.b("Waitable"));
        this.f18367c = threadPoolExecutor;
        threadPoolExecutor.allowCoreThreadTimeOut(true);
    }
}
