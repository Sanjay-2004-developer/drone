package com.mbridge.msdk.p327e.p328a;

import android.os.Handler;
import java.util.concurrent.Executor;

/* compiled from: ExecutorDelivery.java */
/* renamed from: com.mbridge.msdk.e.a.f */
/* loaded from: classes3.dex */
public final class C7479f implements InterfaceC7490q {

    /* renamed from: a */
    private final Executor f19883a;

    public C7479f(final Handler handler) {
        this.f19883a = new Executor() { // from class: com.mbridge.msdk.e.a.f.1
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                handler.post(runnable);
            }
        };
    }

    public C7479f(Executor executor) {
        this.f19883a = executor;
    }

    @Override // com.mbridge.msdk.p327e.p328a.InterfaceC7490q
    /* renamed from: a */
    public final void mo24829a(AbstractC7486m<?> abstractC7486m, C7488o<?> c7488o) {
        mo24830a(abstractC7486m, c7488o, null);
    }

    @Override // com.mbridge.msdk.p327e.p328a.InterfaceC7490q
    /* renamed from: a */
    public final void mo24830a(AbstractC7486m<?> abstractC7486m, C7488o<?> c7488o, Runnable runnable) {
        abstractC7486m.m24869s();
        this.f19883a.execute(new a(abstractC7486m, c7488o, runnable));
    }

    @Override // com.mbridge.msdk.p327e.p328a.InterfaceC7490q
    /* renamed from: a */
    public final void mo24831a(AbstractC7486m<?> abstractC7486m, C7494u c7494u) {
        this.f19883a.execute(new a(abstractC7486m, C7488o.m24880a(c7494u), null));
    }

    /* compiled from: ExecutorDelivery.java */
    /* renamed from: com.mbridge.msdk.e.a.f$a */
    private static class a implements Runnable {

        /* renamed from: a */
        private final AbstractC7486m f19886a;

        /* renamed from: b */
        private final C7488o f19887b;

        /* renamed from: c */
        private final Runnable f19888c;

        public a(AbstractC7486m abstractC7486m, C7488o c7488o, Runnable runnable) {
            this.f19886a = abstractC7486m;
            this.f19887b = c7488o;
            this.f19888c = runnable;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.f19886a.m24862l()) {
                this.f19886a.m24848a("canceled-at-delivery");
                return;
            }
            if (this.f19887b.m24882a()) {
                this.f19886a.mo24847a((AbstractC7486m) this.f19887b.f19937a);
            } else {
                this.f19886a.m24846a(this.f19887b.f19939c);
            }
            if (!this.f19887b.f19940d) {
                this.f19886a.m24848a("done");
            }
            Runnable runnable = this.f19888c;
            if (runnable != null) {
                runnable.run();
            }
        }
    }
}
