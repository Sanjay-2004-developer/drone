package com.mbridge.msdk.e.a;

import android.os.Handler;
import java.util.concurrent.Executor;

/* compiled from: ExecutorDelivery.java */
/* loaded from: classes3.dex */
public final class f implements q {

    /* renamed from: a, reason: collision with root package name */
    private final Executor f13075a;

    public f(final Handler handler) {
        this.f13075a = new Executor() { // from class: com.mbridge.msdk.e.a.f.1
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                handler.post(runnable);
            }
        };
    }

    public f(Executor executor) {
        this.f13075a = executor;
    }

    @Override // com.mbridge.msdk.e.a.q
    public final void a(m<?> mVar, o<?> oVar) {
        a(mVar, oVar, null);
    }

    @Override // com.mbridge.msdk.e.a.q
    public final void a(m<?> mVar, o<?> oVar, Runnable runnable) {
        mVar.s();
        this.f13075a.execute(new a(mVar, oVar, runnable));
    }

    @Override // com.mbridge.msdk.e.a.q
    public final void a(m<?> mVar, u uVar) {
        this.f13075a.execute(new a(mVar, o.a(uVar), null));
    }

    /* compiled from: ExecutorDelivery.java */
    private static class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        private final m f13078a;

        /* renamed from: b, reason: collision with root package name */
        private final o f13079b;

        /* renamed from: c, reason: collision with root package name */
        private final Runnable f13080c;

        public a(m mVar, o oVar, Runnable runnable) {
            this.f13078a = mVar;
            this.f13079b = oVar;
            this.f13080c = runnable;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.f13078a.l()) {
                this.f13078a.a("canceled-at-delivery");
                return;
            }
            if (this.f13079b.a()) {
                this.f13078a.a((m) this.f13079b.f13128a);
            } else {
                this.f13078a.a(this.f13079b.f13130c);
            }
            if (!this.f13079b.f13131d) {
                this.f13078a.a("done");
            }
            Runnable runnable = this.f13080c;
            if (runnable != null) {
                runnable.run();
            }
        }
    }
}
