package com.applovin.exoplayer2.k;

import android.os.Handler;
import com.applovin.exoplayer2.k.d;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public interface d {
    void a(Handler handler, a aVar);

    void a(a aVar);

    aa od();

    public interface a {
        void b(int i2, long j2, long j3);

        /* renamed from: com.applovin.exoplayer2.k.d$a$a, reason: collision with other inner class name */
        public static final class C0052a {
            private final CopyOnWriteArrayList<C0053a> Zl = new CopyOnWriteArrayList<>();

            public void b(Handler handler, a aVar) {
                com.applovin.exoplayer2.l.a.checkNotNull(handler);
                com.applovin.exoplayer2.l.a.checkNotNull(aVar);
                b(aVar);
                this.Zl.add(new C0053a(handler, aVar));
            }

            public void b(a aVar) {
                Iterator<C0053a> it = this.Zl.iterator();
                while (it.hasNext()) {
                    C0053a next = it.next();
                    if (next.Zm == aVar) {
                        next.release();
                        this.Zl.remove(next);
                    }
                }
            }

            public void g(final int i2, final long j2, final long j3) {
                Iterator<C0053a> it = this.Zl.iterator();
                while (it.hasNext()) {
                    final C0053a next = it.next();
                    if (!next.cw) {
                        next.jS.post(new Runnable() { // from class: com.applovin.exoplayer2.k.d$a$a$$ExternalSyntheticLambda0
                            @Override // java.lang.Runnable
                            public final void run() {
                                d.a.C0052a.a(d.a.C0052a.C0053a.this, i2, j2, j3);
                            }
                        });
                    }
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static /* synthetic */ void a(C0053a c0053a, int i2, long j2, long j3) {
                c0053a.Zm.b(i2, j2, j3);
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* renamed from: com.applovin.exoplayer2.k.d$a$a$a, reason: collision with other inner class name */
            static final class C0053a {
                private final a Zm;
                private boolean cw;
                private final Handler jS;

                public C0053a(Handler handler, a aVar) {
                    this.jS = handler;
                    this.Zm = aVar;
                }

                public void release() {
                    this.cw = true;
                }
            }
        }
    }
}
