package sg.bigo.ads.core.p493b.p496c;

import android.os.Handler;
import android.os.HandlerThread;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicBoolean;
import sg.bigo.ads.common.p465f.ThreadFactoryC9059b;

/* renamed from: sg.bigo.ads.core.b.c.b */
/* loaded from: classes4.dex */
public final class C9248b {

    /* renamed from: a */
    public static Handler f27302a;

    /* renamed from: b */
    private static final ExecutorService f27303b = Executors.newFixedThreadPool(1, new ThreadFactoryC9059b("Callback-Worker"));

    /* renamed from: sg.bigo.ads.core.b.c.b$a */
    static class a extends b {

        /* renamed from: c */
        private Future f27305c;

        a(Runnable runnable) {
            super(runnable);
        }

        @Override // sg.bigo.ads.core.p493b.p496c.C9248b.b
        /* renamed from: a */
        protected final void mo31098a() {
            if (this.f27306a != null) {
                this.f27305c = C9248b.m31094a(this.f27306a);
            }
        }
    }

    /* renamed from: sg.bigo.ads.core.b.c.b$b */
    public static abstract class b implements Runnable {

        /* renamed from: a */
        final Runnable f27306a;

        /* renamed from: b */
        final AtomicBoolean f27307b = new AtomicBoolean(false);

        b(Runnable runnable) {
            this.f27306a = runnable;
        }

        /* renamed from: a */
        protected abstract void mo31098a();

        @Override // java.lang.Runnable
        public final void run() {
            if (this.f27307b.get()) {
                return;
            }
            mo31098a();
        }
    }

    static {
        HandlerThread handlerThread = new HandlerThread("BGAd-Callback-Handler");
        handlerThread.start();
        f27302a = new Handler(handlerThread.getLooper());
    }

    /* renamed from: a */
    public static Future<?> m31094a(final Runnable runnable) {
        return f27303b.submit(new Runnable() { // from class: sg.bigo.ads.core.b.c.b.1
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
                    C9247a.m31093a(sb.toString());
                } catch (Throwable th) {
                    sb = new StringBuilder("callback thread get throwable:");
                    localizedMessage = th.getLocalizedMessage();
                    sb.append(localizedMessage);
                    C9247a.m31093a(sb.toString());
                }
            }
        });
    }

    /* renamed from: a */
    public static b m31095a(Runnable runnable, long j2) {
        a aVar = new a(runnable);
        f27302a.postDelayed(aVar, j2);
        return aVar;
    }

    /* renamed from: a */
    public static void m31096a(b bVar) {
        if (bVar != null) {
            bVar.f27307b.set(true);
            if (bVar instanceof a) {
                a aVar = (a) bVar;
                if (aVar.f27305c != null) {
                    Future future = aVar.f27305c;
                    if ((future == null || future.isCancelled() || future.isDone()) ? false : true) {
                        future.cancel(true);
                    }
                }
            }
            f27302a.removeCallbacks(bVar);
        }
    }
}
