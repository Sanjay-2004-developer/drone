package com.applovin.exoplayer2.p048h;

import android.os.Handler;
import com.applovin.exoplayer2.AbstractC0935ba;
import com.applovin.exoplayer2.p027d.InterfaceC1070g;
import com.applovin.exoplayer2.p048h.InterfaceC1277p;
import com.applovin.exoplayer2.p048h.InterfaceC1278q;
import com.applovin.exoplayer2.p062k.InterfaceC1355aa;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1392ai;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;

/* renamed from: com.applovin.exoplayer2.h.e */
/* loaded from: classes.dex */
public abstract class AbstractC1266e<T> extends AbstractC1254a {

    /* renamed from: I */
    private Handler f4143I;

    /* renamed from: fZ */
    private final HashMap<T, b<T>> f4144fZ = new HashMap<>();

    /* renamed from: gc */
    private InterfaceC1355aa f4145gc;

    /* renamed from: a */
    protected InterfaceC1277p.a mo4964a(T t, InterfaceC1277p.a aVar) {
        return aVar;
    }

    /* renamed from: a */
    protected abstract void mo4966a(T t, InterfaceC1277p interfaceC1277p, AbstractC0935ba abstractC0935ba);

    /* renamed from: b */
    protected long m4967b(T t, long j2) {
        return j2;
    }

    /* renamed from: c */
    protected int m4968c(T t, int i2) {
        return i2;
    }

    protected AbstractC1266e() {
    }

    @Override // com.applovin.exoplayer2.p048h.AbstractC1254a
    /* renamed from: b */
    protected void mo4890b(InterfaceC1355aa interfaceC1355aa) {
        this.f4145gc = interfaceC1355aa;
        this.f4143I = C1392ai.m5918pX();
    }

    @Override // com.applovin.exoplayer2.p048h.InterfaceC1277p
    /* renamed from: kS */
    public void mo4969kS() throws IOException {
        Iterator<b<T>> it = this.f4144fZ.values().iterator();
        while (it.hasNext()) {
            it.next().f4151gf.mo4969kS();
        }
    }

    @Override // com.applovin.exoplayer2.p048h.AbstractC1254a
    /* renamed from: kH */
    protected void mo4897kH() {
        for (b<T> bVar : this.f4144fZ.values()) {
            bVar.f4151gf.mo4885a(bVar.f4152gg);
        }
    }

    @Override // com.applovin.exoplayer2.p048h.AbstractC1254a
    /* renamed from: kI */
    protected void mo4898kI() {
        for (b<T> bVar : this.f4144fZ.values()) {
            bVar.f4151gf.mo4889b(bVar.f4152gg);
        }
    }

    @Override // com.applovin.exoplayer2.p048h.AbstractC1254a
    /* renamed from: kJ */
    protected void mo4899kJ() {
        for (b<T> bVar : this.f4144fZ.values()) {
            bVar.f4151gf.mo4891c(bVar.f4152gg);
            bVar.f4151gf.mo4887a(bVar.f4150Lb);
            bVar.f4151gf.mo4895f(bVar.f4150Lb);
        }
        this.f4144fZ.clear();
    }

    /* renamed from: a */
    protected final void m4965a(final T t, InterfaceC1277p interfaceC1277p) {
        C1383a.checkArgument(!this.f4144fZ.containsKey(t));
        InterfaceC1277p.b bVar = new InterfaceC1277p.b() { // from class: com.applovin.exoplayer2.h.e$$ExternalSyntheticLambda0
            @Override // com.applovin.exoplayer2.p048h.InterfaceC1277p.b
            public final void onSourceInfoRefreshed(InterfaceC1277p interfaceC1277p2, AbstractC0935ba abstractC0935ba) {
                AbstractC1266e.this.m4963b(t, interfaceC1277p2, abstractC0935ba);
            }
        };
        a aVar = new a(t);
        this.f4144fZ.put(t, new b<>(interfaceC1277p, bVar, aVar));
        interfaceC1277p.mo4884a((Handler) C1383a.checkNotNull(this.f4143I), aVar);
        interfaceC1277p.mo4888b((Handler) C1383a.checkNotNull(this.f4143I), aVar);
        interfaceC1277p.mo4886a(bVar, this.f4145gc);
        if (isEnabled()) {
            return;
        }
        interfaceC1277p.mo4889b(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public /* synthetic */ void m4963b(Object obj, InterfaceC1277p interfaceC1277p, AbstractC0935ba abstractC0935ba) {
        mo4966a((AbstractC1266e<T>) obj, interfaceC1277p, abstractC0935ba);
    }

    /* renamed from: com.applovin.exoplayer2.h.e$b */
    private static final class b<T> {

        /* renamed from: Lb */
        public final AbstractC1266e<T>.a f4150Lb;

        /* renamed from: gf */
        public final InterfaceC1277p f4151gf;

        /* renamed from: gg */
        public final InterfaceC1277p.b f4152gg;

        public b(InterfaceC1277p interfaceC1277p, InterfaceC1277p.b bVar, AbstractC1266e<T>.a aVar) {
            this.f4151gf = interfaceC1277p;
            this.f4152gg = bVar;
            this.f4150Lb = aVar;
        }
    }

    /* renamed from: com.applovin.exoplayer2.h.e$a */
    private final class a implements InterfaceC1070g, InterfaceC1278q {

        /* renamed from: fX */
        private InterfaceC1278q.a f4147fX;

        /* renamed from: fY */
        private InterfaceC1070g.a f4148fY;

        /* renamed from: ix */
        private final T f4149ix;

        @Override // com.applovin.exoplayer2.p027d.InterfaceC1070g
        /* renamed from: g */
        public /* synthetic */ void mo2353g(int i2, InterfaceC1277p.a aVar) {
            InterfaceC1070g.CC.$default$g(this, i2, aVar);
        }

        public a(T t) {
            this.f4147fX = AbstractC1266e.this.m4892e((InterfaceC1277p.a) null);
            this.f4148fY = AbstractC1266e.this.m4894f((InterfaceC1277p.a) null);
            this.f4149ix = t;
        }

        @Override // com.applovin.exoplayer2.p048h.InterfaceC1278q
        /* renamed from: a */
        public void mo2299a(int i2, InterfaceC1277p.a aVar, C1271j c1271j, C1274m c1274m) {
            if (m4971e(i2, aVar)) {
                this.f4147fX.m5014a(c1271j, m4970a(c1274m));
            }
        }

        @Override // com.applovin.exoplayer2.p048h.InterfaceC1278q
        /* renamed from: b */
        public void mo2327b(int i2, InterfaceC1277p.a aVar, C1271j c1271j, C1274m c1274m) {
            if (m4971e(i2, aVar)) {
                this.f4147fX.m5019b(c1271j, m4970a(c1274m));
            }
        }

        @Override // com.applovin.exoplayer2.p048h.InterfaceC1278q
        /* renamed from: c */
        public void mo2336c(int i2, InterfaceC1277p.a aVar, C1271j c1271j, C1274m c1274m) {
            if (m4971e(i2, aVar)) {
                this.f4147fX.m5022c(c1271j, m4970a(c1274m));
            }
        }

        @Override // com.applovin.exoplayer2.p048h.InterfaceC1278q
        /* renamed from: a */
        public void mo2300a(int i2, InterfaceC1277p.a aVar, C1271j c1271j, C1274m c1274m, IOException iOException, boolean z) {
            if (m4971e(i2, aVar)) {
                this.f4147fX.m5015a(c1271j, m4970a(c1274m), iOException, z);
            }
        }

        @Override // com.applovin.exoplayer2.p048h.InterfaceC1278q
        /* renamed from: a */
        public void mo2301a(int i2, InterfaceC1277p.a aVar, C1274m c1274m) {
            if (m4971e(i2, aVar)) {
                this.f4147fX.m5020b(m4970a(c1274m));
            }
        }

        @Override // com.applovin.exoplayer2.p027d.InterfaceC1070g
        /* renamed from: a */
        public void mo2298a(int i2, InterfaceC1277p.a aVar, int i3) {
            if (m4971e(i2, aVar)) {
                this.f4148fY.m3752bF(i3);
            }
        }

        @Override // com.applovin.exoplayer2.p027d.InterfaceC1070g
        /* renamed from: a */
        public void mo2297a(int i2, InterfaceC1277p.a aVar) {
            if (m4971e(i2, aVar)) {
                this.f4148fY.m3754hG();
            }
        }

        @Override // com.applovin.exoplayer2.p027d.InterfaceC1070g
        /* renamed from: a */
        public void mo2302a(int i2, InterfaceC1277p.a aVar, Exception exc) {
            if (m4971e(i2, aVar)) {
                this.f4148fY.m3758j(exc);
            }
        }

        @Override // com.applovin.exoplayer2.p027d.InterfaceC1070g
        /* renamed from: b */
        public void mo2326b(int i2, InterfaceC1277p.a aVar) {
            if (m4971e(i2, aVar)) {
                this.f4148fY.m3755hH();
            }
        }

        @Override // com.applovin.exoplayer2.p027d.InterfaceC1070g
        /* renamed from: c */
        public void mo2335c(int i2, InterfaceC1277p.a aVar) {
            if (m4971e(i2, aVar)) {
                this.f4148fY.m3756hI();
            }
        }

        @Override // com.applovin.exoplayer2.p027d.InterfaceC1070g
        /* renamed from: d */
        public void mo2342d(int i2, InterfaceC1277p.a aVar) {
            if (m4971e(i2, aVar)) {
                this.f4148fY.m3757hJ();
            }
        }

        /* renamed from: e */
        private boolean m4971e(int i2, InterfaceC1277p.a aVar) {
            InterfaceC1277p.a aVar2;
            if (aVar != null) {
                aVar2 = AbstractC1266e.this.mo4964a((AbstractC1266e) this.f4149ix, aVar);
                if (aVar2 == null) {
                    return false;
                }
            } else {
                aVar2 = null;
            }
            int m4968c = AbstractC1266e.this.m4968c(this.f4149ix, i2);
            if (this.f4147fX.f4210cN != m4968c || !C1392ai.m5926r(this.f4147fX.f4211jj, aVar2)) {
                this.f4147fX = AbstractC1266e.this.m4883a(m4968c, aVar2, 0L);
            }
            if (this.f4148fY.f2692cN == m4968c && C1392ai.m5926r(this.f4148fY.f2693jj, aVar2)) {
                return true;
            }
            this.f4148fY = AbstractC1266e.this.m4896i(m4968c, aVar2);
            return true;
        }

        /* renamed from: a */
        private C1274m m4970a(C1274m c1274m) {
            long m4967b = AbstractC1266e.this.m4967b((AbstractC1266e) this.f4149ix, c1274m.f4200LJ);
            long m4967b2 = AbstractC1266e.this.m4967b((AbstractC1266e) this.f4149ix, c1274m.f4201LK);
            return (m4967b == c1274m.f4200LJ && m4967b2 == c1274m.f4201LK) ? c1274m : new C1274m(c1274m.f4203gn, c1274m.f4202V, c1274m.f4197LG, c1274m.f4198LH, c1274m.f4199LI, m4967b, m4967b2);
        }
    }
}
