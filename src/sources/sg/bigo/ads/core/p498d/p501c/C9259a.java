package sg.bigo.ads.core.p498d.p501c;

import android.os.Handler;
import android.os.HandlerThread;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicBoolean;
import sg.bigo.ads.common.p465f.ThreadFactoryC9059b;
import sg.bigo.ads.common.p470k.C9080a;

/* renamed from: sg.bigo.ads.core.d.c.a */
/* loaded from: classes4.dex */
public final class C9259a {

    /* renamed from: a */
    public static Handler f27365a;

    /* renamed from: b */
    private static ExecutorService f27366b = Executors.newFixedThreadPool(1, new ThreadFactoryC9059b("Stat-Worker"));

    /* renamed from: sg.bigo.ads.core.d.c.a$a */
    static class a extends b {

        /* renamed from: c */
        private Future f27368c;

        a(Runnable runnable) {
            super(runnable);
        }

        @Override // sg.bigo.ads.core.p498d.p501c.C9259a.b
        /* renamed from: a */
        protected final void mo31199a() {
            if (this.f27369a != null) {
                this.f27368c = C9259a.m31195a(this.f27369a);
            }
        }
    }

    /* renamed from: sg.bigo.ads.core.d.c.a$b */
    public static abstract class b implements Runnable {

        /* renamed from: a */
        final Runnable f27369a;

        /* renamed from: b */
        final AtomicBoolean f27370b = new AtomicBoolean(false);

        b(Runnable runnable) {
            this.f27369a = runnable;
        }

        /* renamed from: a */
        protected abstract void mo31199a();

        @Override // java.lang.Runnable
        public final void run() {
            if (this.f27370b.get()) {
                return;
            }
            mo31199a();
        }
    }

    static {
        HandlerThread handlerThread = new HandlerThread("BGAd-Stat-Handler");
        handlerThread.start();
        f27365a = new Handler(handlerThread.getLooper());
    }

    /* renamed from: a */
    public static Future m31195a(final Runnable runnable) {
        return f27366b.submit(new Runnable() { // from class: sg.bigo.ads.core.d.c.a.1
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
                    C9080a.m30532a(0, "Stats", sb.toString());
                } catch (Throwable th) {
                    sb = new StringBuilder("stat thread get throwable:");
                    localizedMessage = th.getLocalizedMessage();
                    sb.append(localizedMessage);
                    C9080a.m30532a(0, "Stats", sb.toString());
                }
            }
        });
    }

    /* renamed from: a */
    public static b m31196a(Runnable runnable, long j2) {
        a aVar = new a(runnable);
        f27365a.postDelayed(aVar, j2);
        return aVar;
    }

    /* renamed from: a */
    public static void m31197a(b bVar) {
        if (bVar != null) {
            bVar.f27370b.set(true);
            if (bVar instanceof a) {
                a aVar = (a) bVar;
                if (aVar.f27368c != null) {
                    Future future = aVar.f27368c;
                    if ((future == null || future.isCancelled() || future.isDone()) ? false : true) {
                        future.cancel(true);
                    }
                }
            }
            f27365a.removeCallbacks(bVar);
        }
    }
}
