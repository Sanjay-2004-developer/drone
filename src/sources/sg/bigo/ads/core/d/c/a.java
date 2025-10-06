package sg.bigo.ads.core.d.c;

import android.os.Handler;
import android.os.HandlerThread;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes4.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static Handler f19501a;

    /* renamed from: b, reason: collision with root package name */
    private static ExecutorService f19502b = Executors.newFixedThreadPool(1, new sg.bigo.ads.common.f.b("Stat-Worker"));

    /* renamed from: sg.bigo.ads.core.d.c.a$a, reason: collision with other inner class name */
    static class C0364a extends b {

        /* renamed from: c, reason: collision with root package name */
        private Future f19504c;

        C0364a(Runnable runnable) {
            super(runnable);
        }

        @Override // sg.bigo.ads.core.d.c.a.b
        protected final void a() {
            if (this.f19505a != null) {
                this.f19504c = a.a(this.f19505a);
            }
        }
    }

    public static abstract class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final Runnable f19505a;

        /* renamed from: b, reason: collision with root package name */
        final AtomicBoolean f19506b = new AtomicBoolean(false);

        b(Runnable runnable) {
            this.f19505a = runnable;
        }

        protected abstract void a();

        @Override // java.lang.Runnable
        public final void run() {
            if (this.f19506b.get()) {
                return;
            }
            a();
        }
    }

    static {
        HandlerThread handlerThread = new HandlerThread("BGAd-Stat-Handler");
        handlerThread.start();
        f19501a = new Handler(handlerThread.getLooper());
    }

    public static Future a(final Runnable runnable) {
        return f19502b.submit(new Runnable() { // from class: sg.bigo.ads.core.d.c.a.1
            @Override // java.lang.Runnable
            public final void run() {
                StringBuilder sb;
                String localizedMessage;
                try {
                    runnable.run();
                } catch (Exception e2) {
                    sb = new StringBuilder("stat thread get exception:");
                    localizedMessage = e2.getLocalizedMessage();
                    sb.append(localizedMessage);
                    sg.bigo.ads.common.k.a.a(0, "Stats", sb.toString());
                } catch (Throwable th) {
                    sb = new StringBuilder("stat thread get throwable:");
                    localizedMessage = th.getLocalizedMessage();
                    sb.append(localizedMessage);
                    sg.bigo.ads.common.k.a.a(0, "Stats", sb.toString());
                }
            }
        });
    }

    public static b a(Runnable runnable, long j2) {
        C0364a c0364a = new C0364a(runnable);
        f19501a.postDelayed(c0364a, j2);
        return c0364a;
    }

    public static void a(b bVar) {
        if (bVar != null) {
            bVar.f19506b.set(true);
            if (bVar instanceof C0364a) {
                C0364a c0364a = (C0364a) bVar;
                if (c0364a.f19504c != null) {
                    Future future = c0364a.f19504c;
                    if ((future == null || future.isCancelled() || future.isDone()) ? false : true) {
                        future.cancel(true);
                    }
                }
            }
            f19501a.removeCallbacks(bVar);
        }
    }
}
