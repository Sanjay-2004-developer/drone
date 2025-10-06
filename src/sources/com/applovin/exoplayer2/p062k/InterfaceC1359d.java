package com.applovin.exoplayer2.p062k;

import android.os.Handler;
import com.applovin.exoplayer2.p062k.InterfaceC1359d;
import com.applovin.exoplayer2.p063l.C1383a;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: com.applovin.exoplayer2.k.d */
/* loaded from: classes.dex */
public interface InterfaceC1359d {
    /* renamed from: a */
    void mo5680a(Handler handler, a aVar);

    /* renamed from: a */
    void mo5681a(a aVar);

    /* renamed from: od */
    InterfaceC1355aa mo5682od();

    /* renamed from: com.applovin.exoplayer2.k.d$a */
    public interface a {
        /* renamed from: b */
        void mo2325b(int i2, long j2, long j3);

        /* renamed from: com.applovin.exoplayer2.k.d$a$a, reason: collision with other inner class name */
        public static final class C9415a {

            /* renamed from: Zl */
            private final CopyOnWriteArrayList<C9416a> f4966Zl = new CopyOnWriteArrayList<>();

            /* renamed from: b */
            public void m5684b(Handler handler, a aVar) {
                C1383a.checkNotNull(handler);
                C1383a.checkNotNull(aVar);
                m5685b(aVar);
                this.f4966Zl.add(new C9416a(handler, aVar));
            }

            /* renamed from: b */
            public void m5685b(a aVar) {
                Iterator<C9416a> it = this.f4966Zl.iterator();
                while (it.hasNext()) {
                    C9416a next = it.next();
                    if (next.f4967Zm == aVar) {
                        next.release();
                        this.f4966Zl.remove(next);
                    }
                }
            }

            /* renamed from: g */
            public void m5686g(final int i2, final long j2, final long j3) {
                Iterator<C9416a> it = this.f4966Zl.iterator();
                while (it.hasNext()) {
                    final C9416a next = it.next();
                    if (!next.f4968cw) {
                        next.f4969jS.post(new Runnable() { // from class: com.applovin.exoplayer2.k.d$a$a$$ExternalSyntheticLambda0
                            @Override // java.lang.Runnable
                            public final void run() {
                                InterfaceC1359d.a.C9415a.m5683a(InterfaceC1359d.a.C9415a.C9416a.this, i2, j2, j3);
                            }
                        });
                    }
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* renamed from: a */
            public static /* synthetic */ void m5683a(C9416a c9416a, int i2, long j2, long j3) {
                c9416a.f4967Zm.mo2325b(i2, j2, j3);
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* renamed from: com.applovin.exoplayer2.k.d$a$a$a, reason: collision with other inner class name */
            static final class C9416a {

                /* renamed from: Zm */
                private final a f4967Zm;

                /* renamed from: cw */
                private boolean f4968cw;

                /* renamed from: jS */
                private final Handler f4969jS;

                public C9416a(Handler handler, a aVar) {
                    this.f4969jS = handler;
                    this.f4967Zm = aVar;
                }

                public void release() {
                    this.f4968cw = true;
                }
            }
        }
    }
}
