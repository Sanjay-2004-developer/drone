package com.applovin.exoplayer2.h;

import android.os.Handler;
import com.applovin.exoplayer2.h.p;
import com.applovin.exoplayer2.h.q;
import com.applovin.exoplayer2.l.ai;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.IOException;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public interface q {

    /* renamed from: com.applovin.exoplayer2.h.q$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static void $default$a(q _this, int i2, p.a aVar, j jVar, m mVar) {
        }

        public static void $default$a(q _this, int i2, p.a aVar, j jVar, m mVar, IOException iOException, boolean z) {
        }

        public static void $default$a(q _this, int i2, p.a aVar, m mVar) {
        }

        public static void $default$b(q _this, int i2, p.a aVar, j jVar, m mVar) {
        }

        public static void $default$c(q _this, int i2, p.a aVar, j jVar, m mVar) {
        }
    }

    void a(int i2, p.a aVar, j jVar, m mVar);

    void a(int i2, p.a aVar, j jVar, m mVar, IOException iOException, boolean z);

    void a(int i2, p.a aVar, m mVar);

    void b(int i2, p.a aVar, j jVar, m mVar);

    void c(int i2, p.a aVar, j jVar, m mVar);

    public static class a {
        private final long LN;
        public final int cN;
        public final p.a jj;
        private final CopyOnWriteArrayList<C0042a> tg;

        public a() {
            this(new CopyOnWriteArrayList(), 0, null, 0L);
        }

        private a(CopyOnWriteArrayList<C0042a> copyOnWriteArrayList, int i2, p.a aVar, long j2) {
            this.tg = copyOnWriteArrayList;
            this.cN = i2;
            this.jj = aVar;
            this.LN = j2;
        }

        public a b(int i2, p.a aVar, long j2) {
            return new a(this.tg, i2, aVar, j2);
        }

        public void a(Handler handler, q qVar) {
            com.applovin.exoplayer2.l.a.checkNotNull(handler);
            com.applovin.exoplayer2.l.a.checkNotNull(qVar);
            this.tg.add(new C0042a(handler, qVar));
        }

        public void a(q qVar) {
            Iterator<C0042a> it = this.tg.iterator();
            while (it.hasNext()) {
                C0042a next = it.next();
                if (next.LO == qVar) {
                    this.tg.remove(next);
                }
            }
        }

        public void a(j jVar, int i2, int i3, com.applovin.exoplayer2.v vVar, int i4, Object obj, long j2, long j3) {
            a(jVar, new m(i2, i3, vVar, i4, obj, aW(j2), aW(j3)));
        }

        public void a(final j jVar, final m mVar) {
            Iterator<C0042a> it = this.tg.iterator();
            while (it.hasNext()) {
                C0042a next = it.next();
                final q qVar = next.LO;
                ai.a(next.jS, new Runnable() { // from class: com.applovin.exoplayer2.h.q$a$$ExternalSyntheticLambda2
                    @Override // java.lang.Runnable
                    public final void run() {
                        q.a.this.c(qVar, jVar, mVar);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void c(q qVar, j jVar, m mVar) {
            qVar.a(this.cN, this.jj, jVar, mVar);
        }

        public void b(j jVar, int i2, int i3, com.applovin.exoplayer2.v vVar, int i4, Object obj, long j2, long j3) {
            b(jVar, new m(i2, i3, vVar, i4, obj, aW(j2), aW(j3)));
        }

        public void b(final j jVar, final m mVar) {
            Iterator<C0042a> it = this.tg.iterator();
            while (it.hasNext()) {
                C0042a next = it.next();
                final q qVar = next.LO;
                ai.a(next.jS, new Runnable() { // from class: com.applovin.exoplayer2.h.q$a$$ExternalSyntheticLambda4
                    @Override // java.lang.Runnable
                    public final void run() {
                        q.a.this.b(qVar, jVar, mVar);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(q qVar, j jVar, m mVar) {
            qVar.b(this.cN, this.jj, jVar, mVar);
        }

        public void c(j jVar, int i2, int i3, com.applovin.exoplayer2.v vVar, int i4, Object obj, long j2, long j3) {
            c(jVar, new m(i2, i3, vVar, i4, obj, aW(j2), aW(j3)));
        }

        public void c(final j jVar, final m mVar) {
            Iterator<C0042a> it = this.tg.iterator();
            while (it.hasNext()) {
                C0042a next = it.next();
                final q qVar = next.LO;
                ai.a(next.jS, new Runnable() { // from class: com.applovin.exoplayer2.h.q$a$$ExternalSyntheticLambda3
                    @Override // java.lang.Runnable
                    public final void run() {
                        q.a.this.a(qVar, jVar, mVar);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(q qVar, j jVar, m mVar) {
            qVar.c(this.cN, this.jj, jVar, mVar);
        }

        public void a(j jVar, int i2, int i3, com.applovin.exoplayer2.v vVar, int i4, Object obj, long j2, long j3, IOException iOException, boolean z) {
            a(jVar, new m(i2, i3, vVar, i4, obj, aW(j2), aW(j3)), iOException, z);
        }

        public void a(final j jVar, final m mVar, final IOException iOException, final boolean z) {
            Iterator<C0042a> it = this.tg.iterator();
            while (it.hasNext()) {
                C0042a next = it.next();
                final q qVar = next.LO;
                ai.a(next.jS, new Runnable() { // from class: com.applovin.exoplayer2.h.q$a$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        q.a.this.a(qVar, jVar, mVar, iOException, z);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(q qVar, j jVar, m mVar, IOException iOException, boolean z) {
            qVar.a(this.cN, this.jj, jVar, mVar, iOException, z);
        }

        public void a(int i2, com.applovin.exoplayer2.v vVar, int i3, Object obj, long j2) {
            b(new m(1, i2, vVar, i3, obj, aW(j2), C.TIME_UNSET));
        }

        public void b(final m mVar) {
            Iterator<C0042a> it = this.tg.iterator();
            while (it.hasNext()) {
                C0042a next = it.next();
                final q qVar = next.LO;
                ai.a(next.jS, new Runnable() { // from class: com.applovin.exoplayer2.h.q$a$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        q.a.this.a(qVar, mVar);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(q qVar, m mVar) {
            qVar.a(this.cN, this.jj, mVar);
        }

        private long aW(long j2) {
            long f2 = com.applovin.exoplayer2.h.f(j2);
            return f2 == C.TIME_UNSET ? C.TIME_UNSET : this.LN + f2;
        }

        /* renamed from: com.applovin.exoplayer2.h.q$a$a, reason: collision with other inner class name */
        private static final class C0042a {
            public q LO;
            public Handler jS;

            public C0042a(Handler handler, q qVar) {
                this.jS = handler;
                this.LO = qVar;
            }
        }
    }
}
