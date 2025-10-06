package com.applovin.exoplayer2.p027d;

import android.os.Handler;
import com.applovin.exoplayer2.p027d.InterfaceC1070g;
import com.applovin.exoplayer2.p048h.InterfaceC1277p;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1392ai;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: com.applovin.exoplayer2.d.g */
/* loaded from: classes.dex */
public interface InterfaceC1070g {

    /* renamed from: com.applovin.exoplayer2.d.g$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static void $default$a(InterfaceC1070g _this, int i2, InterfaceC1277p.a aVar) {
        }

        public static void $default$a(InterfaceC1070g _this, int i2, InterfaceC1277p.a aVar, int i3) {
        }

        public static void $default$a(InterfaceC1070g _this, int i2, InterfaceC1277p.a aVar, Exception exc) {
        }

        public static void $default$b(InterfaceC1070g _this, int i2, InterfaceC1277p.a aVar) {
        }

        public static void $default$c(InterfaceC1070g _this, int i2, InterfaceC1277p.a aVar) {
        }

        public static void $default$d(InterfaceC1070g _this, int i2, InterfaceC1277p.a aVar) {
        }

        @Deprecated
        public static void $default$g(InterfaceC1070g _this, int i2, InterfaceC1277p.a aVar) {
        }
    }

    /* renamed from: a */
    void mo2297a(int i2, InterfaceC1277p.a aVar);

    /* renamed from: a */
    void mo2298a(int i2, InterfaceC1277p.a aVar, int i3);

    /* renamed from: a */
    void mo2302a(int i2, InterfaceC1277p.a aVar, Exception exc);

    /* renamed from: b */
    void mo2326b(int i2, InterfaceC1277p.a aVar);

    /* renamed from: c */
    void mo2335c(int i2, InterfaceC1277p.a aVar);

    /* renamed from: d */
    void mo2342d(int i2, InterfaceC1277p.a aVar);

    @Deprecated
    /* renamed from: g */
    void mo2353g(int i2, InterfaceC1277p.a aVar);

    /* renamed from: com.applovin.exoplayer2.d.g$a */
    public static class a {

        /* renamed from: cN */
        public final int f2692cN;

        /* renamed from: jj */
        public final InterfaceC1277p.a f2693jj;

        /* renamed from: tg */
        private final CopyOnWriteArrayList<C9411a> f2694tg;

        public a() {
            this(new CopyOnWriteArrayList(), 0, null);
        }

        private a(CopyOnWriteArrayList<C9411a> copyOnWriteArrayList, int i2, InterfaceC1277p.a aVar) {
            this.f2694tg = copyOnWriteArrayList;
            this.f2692cN = i2;
            this.f2693jj = aVar;
        }

        /* renamed from: h */
        public a m3753h(int i2, InterfaceC1277p.a aVar) {
            return new a(this.f2694tg, i2, aVar);
        }

        /* renamed from: a */
        public void m3750a(Handler handler, InterfaceC1070g interfaceC1070g) {
            C1383a.checkNotNull(handler);
            C1383a.checkNotNull(interfaceC1070g);
            this.f2694tg.add(new C9411a(handler, interfaceC1070g));
        }

        /* renamed from: a */
        public void m3751a(InterfaceC1070g interfaceC1070g) {
            Iterator<C9411a> it = this.f2694tg.iterator();
            while (it.hasNext()) {
                C9411a next = it.next();
                if (next.f2696th == interfaceC1070g) {
                    this.f2694tg.remove(next);
                }
            }
        }

        /* renamed from: bF */
        public void m3752bF(final int i2) {
            Iterator<C9411a> it = this.f2694tg.iterator();
            while (it.hasNext()) {
                C9411a next = it.next();
                final InterfaceC1070g interfaceC1070g = next.f2696th;
                C1392ai.m5868a(next.f2695jS, new Runnable() { // from class: com.applovin.exoplayer2.d.g$a$$ExternalSyntheticLambda2
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC1070g.a.this.m3744a(interfaceC1070g, i2);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m3744a(InterfaceC1070g interfaceC1070g, int i2) {
            interfaceC1070g.mo2353g(this.f2692cN, this.f2693jj);
            interfaceC1070g.mo2298a(this.f2692cN, this.f2693jj, i2);
        }

        /* renamed from: hG */
        public void m3754hG() {
            Iterator<C9411a> it = this.f2694tg.iterator();
            while (it.hasNext()) {
                C9411a next = it.next();
                final InterfaceC1070g interfaceC1070g = next.f2696th;
                C1392ai.m5868a(next.f2695jS, new Runnable() { // from class: com.applovin.exoplayer2.d.g$a$$ExternalSyntheticLambda4
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC1070g.a.this.m3749e(interfaceC1070g);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: e */
        public /* synthetic */ void m3749e(InterfaceC1070g interfaceC1070g) {
            interfaceC1070g.mo2297a(this.f2692cN, this.f2693jj);
        }

        /* renamed from: j */
        public void m3758j(final Exception exc) {
            Iterator<C9411a> it = this.f2694tg.iterator();
            while (it.hasNext()) {
                C9411a next = it.next();
                final InterfaceC1070g interfaceC1070g = next.f2696th;
                C1392ai.m5868a(next.f2695jS, new Runnable() { // from class: com.applovin.exoplayer2.d.g$a$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC1070g.a.this.m3745a(interfaceC1070g, exc);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m3745a(InterfaceC1070g interfaceC1070g, Exception exc) {
            interfaceC1070g.mo2302a(this.f2692cN, this.f2693jj, exc);
        }

        /* renamed from: hH */
        public void m3755hH() {
            Iterator<C9411a> it = this.f2694tg.iterator();
            while (it.hasNext()) {
                C9411a next = it.next();
                final InterfaceC1070g interfaceC1070g = next.f2696th;
                C1392ai.m5868a(next.f2695jS, new Runnable() { // from class: com.applovin.exoplayer2.d.g$a$$ExternalSyntheticLambda5
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC1070g.a.this.m3748d(interfaceC1070g);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: d */
        public /* synthetic */ void m3748d(InterfaceC1070g interfaceC1070g) {
            interfaceC1070g.mo2326b(this.f2692cN, this.f2693jj);
        }

        /* renamed from: hI */
        public void m3756hI() {
            Iterator<C9411a> it = this.f2694tg.iterator();
            while (it.hasNext()) {
                C9411a next = it.next();
                final InterfaceC1070g interfaceC1070g = next.f2696th;
                C1392ai.m5868a(next.f2695jS, new Runnable() { // from class: com.applovin.exoplayer2.d.g$a$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC1070g.a.this.m3747c(interfaceC1070g);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: c */
        public /* synthetic */ void m3747c(InterfaceC1070g interfaceC1070g) {
            interfaceC1070g.mo2335c(this.f2692cN, this.f2693jj);
        }

        /* renamed from: hJ */
        public void m3757hJ() {
            Iterator<C9411a> it = this.f2694tg.iterator();
            while (it.hasNext()) {
                C9411a next = it.next();
                final InterfaceC1070g interfaceC1070g = next.f2696th;
                C1392ai.m5868a(next.f2695jS, new Runnable() { // from class: com.applovin.exoplayer2.d.g$a$$ExternalSyntheticLambda3
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC1070g.a.this.m3746b(interfaceC1070g);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public /* synthetic */ void m3746b(InterfaceC1070g interfaceC1070g) {
            interfaceC1070g.mo2342d(this.f2692cN, this.f2693jj);
        }

        /* renamed from: com.applovin.exoplayer2.d.g$a$a, reason: collision with other inner class name */
        private static final class C9411a {

            /* renamed from: jS */
            public Handler f2695jS;

            /* renamed from: th */
            public InterfaceC1070g f2696th;

            public C9411a(Handler handler, InterfaceC1070g interfaceC1070g) {
                this.f2695jS = handler;
                this.f2696th = interfaceC1070g;
            }
        }
    }
}
