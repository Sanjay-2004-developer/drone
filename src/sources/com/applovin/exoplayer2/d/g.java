package com.applovin.exoplayer2.d;

import android.os.Handler;
import com.applovin.exoplayer2.d.g;
import com.applovin.exoplayer2.h.p;
import com.applovin.exoplayer2.l.ai;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public interface g {

    /* renamed from: com.applovin.exoplayer2.d.g$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static void $default$a(g _this, int i2, p.a aVar) {
        }

        public static void $default$a(g _this, int i2, p.a aVar, int i3) {
        }

        public static void $default$a(g _this, int i2, p.a aVar, Exception exc) {
        }

        public static void $default$b(g _this, int i2, p.a aVar) {
        }

        public static void $default$c(g _this, int i2, p.a aVar) {
        }

        public static void $default$d(g _this, int i2, p.a aVar) {
        }

        @Deprecated
        public static void $default$g(g _this, int i2, p.a aVar) {
        }
    }

    void a(int i2, p.a aVar);

    void a(int i2, p.a aVar, int i3);

    void a(int i2, p.a aVar, Exception exc);

    void b(int i2, p.a aVar);

    void c(int i2, p.a aVar);

    void d(int i2, p.a aVar);

    @Deprecated
    void g(int i2, p.a aVar);

    public static class a {
        public final int cN;
        public final p.a jj;
        private final CopyOnWriteArrayList<C0030a> tg;

        public a() {
            this(new CopyOnWriteArrayList(), 0, null);
        }

        private a(CopyOnWriteArrayList<C0030a> copyOnWriteArrayList, int i2, p.a aVar) {
            this.tg = copyOnWriteArrayList;
            this.cN = i2;
            this.jj = aVar;
        }

        public a h(int i2, p.a aVar) {
            return new a(this.tg, i2, aVar);
        }

        public void a(Handler handler, g gVar) {
            com.applovin.exoplayer2.l.a.checkNotNull(handler);
            com.applovin.exoplayer2.l.a.checkNotNull(gVar);
            this.tg.add(new C0030a(handler, gVar));
        }

        public void a(g gVar) {
            Iterator<C0030a> it = this.tg.iterator();
            while (it.hasNext()) {
                C0030a next = it.next();
                if (next.th == gVar) {
                    this.tg.remove(next);
                }
            }
        }

        public void bF(final int i2) {
            Iterator<C0030a> it = this.tg.iterator();
            while (it.hasNext()) {
                C0030a next = it.next();
                final g gVar = next.th;
                ai.a(next.jS, new Runnable() { // from class: com.applovin.exoplayer2.d.g$a$$ExternalSyntheticLambda2
                    @Override // java.lang.Runnable
                    public final void run() {
                        g.a.this.a(gVar, i2);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(g gVar, int i2) {
            gVar.g(this.cN, this.jj);
            gVar.a(this.cN, this.jj, i2);
        }

        public void hG() {
            Iterator<C0030a> it = this.tg.iterator();
            while (it.hasNext()) {
                C0030a next = it.next();
                final g gVar = next.th;
                ai.a(next.jS, new Runnable() { // from class: com.applovin.exoplayer2.d.g$a$$ExternalSyntheticLambda4
                    @Override // java.lang.Runnable
                    public final void run() {
                        g.a.this.e(gVar);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void e(g gVar) {
            gVar.a(this.cN, this.jj);
        }

        public void j(final Exception exc) {
            Iterator<C0030a> it = this.tg.iterator();
            while (it.hasNext()) {
                C0030a next = it.next();
                final g gVar = next.th;
                ai.a(next.jS, new Runnable() { // from class: com.applovin.exoplayer2.d.g$a$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        g.a.this.a(gVar, exc);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(g gVar, Exception exc) {
            gVar.a(this.cN, this.jj, exc);
        }

        public void hH() {
            Iterator<C0030a> it = this.tg.iterator();
            while (it.hasNext()) {
                C0030a next = it.next();
                final g gVar = next.th;
                ai.a(next.jS, new Runnable() { // from class: com.applovin.exoplayer2.d.g$a$$ExternalSyntheticLambda5
                    @Override // java.lang.Runnable
                    public final void run() {
                        g.a.this.d(gVar);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void d(g gVar) {
            gVar.b(this.cN, this.jj);
        }

        public void hI() {
            Iterator<C0030a> it = this.tg.iterator();
            while (it.hasNext()) {
                C0030a next = it.next();
                final g gVar = next.th;
                ai.a(next.jS, new Runnable() { // from class: com.applovin.exoplayer2.d.g$a$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        g.a.this.c(gVar);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void c(g gVar) {
            gVar.c(this.cN, this.jj);
        }

        public void hJ() {
            Iterator<C0030a> it = this.tg.iterator();
            while (it.hasNext()) {
                C0030a next = it.next();
                final g gVar = next.th;
                ai.a(next.jS, new Runnable() { // from class: com.applovin.exoplayer2.d.g$a$$ExternalSyntheticLambda3
                    @Override // java.lang.Runnable
                    public final void run() {
                        g.a.this.b(gVar);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(g gVar) {
            gVar.d(this.cN, this.jj);
        }

        /* renamed from: com.applovin.exoplayer2.d.g$a$a, reason: collision with other inner class name */
        private static final class C0030a {
            public Handler jS;
            public g th;

            public C0030a(Handler handler, g gVar) {
                this.jS = handler;
                this.th = gVar;
            }
        }
    }
}
