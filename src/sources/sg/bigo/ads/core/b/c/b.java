package sg.bigo.ads.core.b.c;

import android.os.Handler;
import android.os.HandlerThread;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes4.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static Handler f19438a;

    /* renamed from: b, reason: collision with root package name */
    private static final ExecutorService f19439b = Executors.newFixedThreadPool(1, new sg.bigo.ads.common.f.b("Callback-Worker"));

    static class a extends AbstractRunnableC0361b {

        /* renamed from: c, reason: collision with root package name */
        private Future f19441c;

        a(Runnable runnable) {
            super(runnable);
        }

        @Override // sg.bigo.ads.core.b.c.b.AbstractRunnableC0361b
        protected final void a() {
            if (this.f19442a != null) {
                this.f19441c = b.a(this.f19442a);
            }
        }
    }

    /* renamed from: sg.bigo.ads.core.b.c.b$b, reason: collision with other inner class name */
    public static abstract class AbstractRunnableC0361b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final Runnable f19442a;

        /* renamed from: b, reason: collision with root package name */
        final AtomicBoolean f19443b = new AtomicBoolean(false);

        AbstractRunnableC0361b(Runnable runnable) {
            this.f19442a = runnable;
        }

        protected abstract void a();

        @Override // java.lang.Runnable
        public final void run() {
            if (this.f19443b.get()) {
                return;
            }
            a();
        }
    }

    static {
        HandlerThread handlerThread = new HandlerThread("BGAd-Callback-Handler");
        handlerThread.start();
        f19438a = new Handler(handlerThread.getLooper());
    }

    public static Future<?> a(final Runnable runnable) {
        return f19439b.submit(new Runnable() { // from class: sg.bigo.ads.core.b.c.b.1
            @Override // java.lang.Runnable
            public final void run() {
                StringBuilder sb;
                String localizedMessage;
                try {
                    runnable.run();
                } catch (Exception e2) {
                    sb = new StringBuilder("callback thread get exception:");
                    localizedMessage = e2.getLocalizedMessage();
                    sb.append(localizedMessage);
                    sg.bigo.ads.core.b.c.a.a(sb.toString());
                } catch (Throwable th) {
                    sb = new StringBuilder("callback thread get throwable:");
                    localizedMessage = th.getLocalizedMessage();
                    sb.append(localizedMessage);
                    sg.bigo.ads.core.b.c.a.a(sb.toString());
                }
            }
        });
    }

    public static AbstractRunnableC0361b a(Runnable runnable, long j2) {
        a aVar = new a(runnable);
        f19438a.postDelayed(aVar, j2);
        return aVar;
    }

    public static void a(AbstractRunnableC0361b abstractRunnableC0361b) {
        if (abstractRunnableC0361b != null) {
            abstractRunnableC0361b.f19443b.set(true);
            if (abstractRunnableC0361b instanceof a) {
                a aVar = (a) abstractRunnableC0361b;
                if (aVar.f19441c != null) {
                    Future future = aVar.f19441c;
                    if ((future == null || future.isCancelled() || future.isDone()) ? false : true) {
                        future.cancel(true);
                    }
                }
            }
            f19438a.removeCallbacks(abstractRunnableC0361b);
        }
    }
}
