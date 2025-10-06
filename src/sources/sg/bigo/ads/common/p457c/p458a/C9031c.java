package sg.bigo.ads.common.p457c.p458a;

import java.util.LinkedList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import sg.bigo.ads.common.p465f.ThreadFactoryC9059b;

/* renamed from: sg.bigo.ads.common.c.a.c */
/* loaded from: classes4.dex */
public final class C9031c {

    /* renamed from: a */
    final LinkedList<Runnable> f26137a = new LinkedList<>();

    /* renamed from: b */
    final Object f26138b = new Object();

    /* renamed from: c */
    final ThreadPoolExecutor f26139c;

    /* renamed from: sg.bigo.ads.common.c.a.c$a */
    static class a implements Runnable {

        /* renamed from: a */
        final CountDownLatch f26143a = new CountDownLatch(1);

        /* renamed from: b */
        Runnable f26144b = new Runnable() { // from class: sg.bigo.ads.common.c.a.c.a.1
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    a.this.f26143a.await();
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
            }
        };

        /* renamed from: c */
        private final Runnable f26145c;

        public a(Runnable runnable) {
            this.f26145c = runnable;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f26145c.run();
            this.f26143a.countDown();
        }
    }

    public C9031c() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 10L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactoryC9059b("Waitable"));
        this.f26139c = threadPoolExecutor;
        threadPoolExecutor.allowCoreThreadTimeOut(true);
    }
}
