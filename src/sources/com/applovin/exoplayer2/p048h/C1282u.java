package com.applovin.exoplayer2.p048h;

import com.applovin.exoplayer2.AbstractC0935ba;
import com.applovin.exoplayer2.C0884ab;
import com.applovin.exoplayer2.p027d.C1067d;
import com.applovin.exoplayer2.p027d.InterfaceC1071h;
import com.applovin.exoplayer2.p027d.InterfaceC1072i;
import com.applovin.exoplayer2.p028e.C1110f;
import com.applovin.exoplayer2.p028e.InterfaceC1182l;
import com.applovin.exoplayer2.p048h.C1281t;
import com.applovin.exoplayer2.p048h.C1282u;
import com.applovin.exoplayer2.p048h.InterfaceC1277p;
import com.applovin.exoplayer2.p048h.InterfaceC1280s;
import com.applovin.exoplayer2.p062k.C1373r;
import com.applovin.exoplayer2.p062k.InterfaceC1355aa;
import com.applovin.exoplayer2.p062k.InterfaceC1357b;
import com.applovin.exoplayer2.p062k.InterfaceC1364i;
import com.applovin.exoplayer2.p062k.InterfaceC1377v;
import com.applovin.exoplayer2.p063l.C1383a;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;

/* renamed from: com.applovin.exoplayer2.h.u */
/* loaded from: classes.dex */
public final class C1282u extends AbstractC1254a implements C1281t.b {

    /* renamed from: LS */
    private final InterfaceC1071h f4277LS;

    /* renamed from: Lc */
    private final InterfaceC1364i.a f4278Lc;

    /* renamed from: MA */
    private final InterfaceC1280s.a f4279MA;

    /* renamed from: MB */
    private final InterfaceC1377v f4280MB;

    /* renamed from: MC */
    private final int f4281MC;

    /* renamed from: MD */
    private boolean f4282MD;

    /* renamed from: ME */
    private long f4283ME;

    /* renamed from: MF */
    private boolean f4284MF;

    /* renamed from: MG */
    private boolean f4285MG;

    /* renamed from: MH */
    private InterfaceC1355aa f4286MH;

    /* renamed from: ea */
    private final C0884ab.f f4287ea;

    /* renamed from: gL */
    private final C0884ab f4288gL;

    @Override // com.applovin.exoplayer2.p048h.InterfaceC1277p
    /* renamed from: kS */
    public void mo4969kS() {
    }

    /* renamed from: com.applovin.exoplayer2.h.u$a */
    public static final class a implements InterfaceC1279r {

        /* renamed from: Lc */
        private final InterfaceC1364i.a f4290Lc;

        /* renamed from: MA */
        private InterfaceC1280s.a f4291MA;

        /* renamed from: MC */
        private int f4292MC;

        /* renamed from: MJ */
        private InterfaceC1072i f4293MJ;

        /* renamed from: eo */
        private String f4294eo;

        /* renamed from: er */
        private Object f4295er;

        /* renamed from: sm */
        private InterfaceC1377v f4296sm;

        public a(InterfaceC1364i.a aVar) {
            this(aVar, new C1110f());
        }

        public a(InterfaceC1364i.a aVar, final InterfaceC1182l interfaceC1182l) {
            this(aVar, new InterfaceC1280s.a() { // from class: com.applovin.exoplayer2.h.u$a$$ExternalSyntheticLambda0
                @Override // com.applovin.exoplayer2.p048h.InterfaceC1280s.a
                public final InterfaceC1280s createProgressiveMediaExtractor() {
                    InterfaceC1280s m5073a;
                    m5073a = C1282u.a.m5073a(InterfaceC1182l.this);
                    return m5073a;
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public static /* synthetic */ InterfaceC1280s m5073a(InterfaceC1182l interfaceC1182l) {
            return new C1264c(interfaceC1182l);
        }

        public a(InterfaceC1364i.a aVar, InterfaceC1280s.a aVar2) {
            this.f4290Lc = aVar;
            this.f4291MA = aVar2;
            this.f4293MJ = new C1067d();
            this.f4296sm = new C1373r();
            this.f4292MC = 1048576;
        }

        /* renamed from: c */
        public C1282u m5074c(C0884ab c0884ab) {
            C1383a.checkNotNull(c0884ab.f1586ea);
            boolean z = c0884ab.f1586ea.f1648er == null && this.f4295er != null;
            boolean z2 = c0884ab.f1586ea.f1645eo == null && this.f4294eo != null;
            if (z && z2) {
                c0884ab = c0884ab.m2454bU().m2457e(this.f4295er).m2459o(this.f4294eo).m2456bV();
            } else if (z) {
                c0884ab = c0884ab.m2454bU().m2457e(this.f4295er).m2456bV();
            } else if (z2) {
                c0884ab = c0884ab.m2454bU().m2459o(this.f4294eo).m2456bV();
            }
            C0884ab c0884ab2 = c0884ab;
            return new C1282u(c0884ab2, this.f4290Lc, this.f4291MA, this.f4293MJ.mo3733a(c0884ab2), this.f4296sm, this.f4292MC);
        }
    }

    private C1282u(C0884ab c0884ab, InterfaceC1364i.a aVar, InterfaceC1280s.a aVar2, InterfaceC1071h interfaceC1071h, InterfaceC1377v interfaceC1377v, int i2) {
        this.f4287ea = (C0884ab.f) C1383a.checkNotNull(c0884ab.f1586ea);
        this.f4288gL = c0884ab;
        this.f4278Lc = aVar;
        this.f4279MA = aVar2;
        this.f4277LS = interfaceC1071h;
        this.f4280MB = interfaceC1377v;
        this.f4281MC = i2;
        this.f4282MD = true;
        this.f4283ME = C7963C.TIME_UNSET;
    }

    @Override // com.applovin.exoplayer2.p048h.InterfaceC1277p
    /* renamed from: kZ */
    public C0884ab mo4996kZ() {
        return this.f4288gL;
    }

    @Override // com.applovin.exoplayer2.p048h.AbstractC1254a
    /* renamed from: b */
    protected void mo4890b(InterfaceC1355aa interfaceC1355aa) {
        this.f4286MH = interfaceC1355aa;
        this.f4277LS.mo3718aD();
        m5072ls();
    }

    @Override // com.applovin.exoplayer2.p048h.InterfaceC1277p
    /* renamed from: a */
    public InterfaceC1275n mo4992a(InterfaceC1277p.a aVar, InterfaceC1357b interfaceC1357b, long j2) {
        InterfaceC1364i mo5744ox = this.f4278Lc.mo5744ox();
        InterfaceC1355aa interfaceC1355aa = this.f4286MH;
        if (interfaceC1355aa != null) {
            mo5744ox.mo4975c(interfaceC1355aa);
        }
        return new C1281t(this.f4287ea.f1642ef, mo5744ox, this.f4279MA.createProgressiveMediaExtractor(), this.f4277LS, m4894f(aVar), this.f4280MB, m4892e(aVar), this, interfaceC1357b, this.f4287ea.f1645eo, this.f4281MC);
    }

    @Override // com.applovin.exoplayer2.p048h.InterfaceC1277p
    /* renamed from: f */
    public void mo4995f(InterfaceC1275n interfaceC1275n) {
        ((C1281t) interfaceC1275n).release();
    }

    @Override // com.applovin.exoplayer2.p048h.AbstractC1254a
    /* renamed from: kJ */
    protected void mo4899kJ() {
        this.f4277LS.release();
    }

    @Override // com.applovin.exoplayer2.p048h.C1281t.b
    /* renamed from: a */
    public void mo5070a(long j2, boolean z, boolean z2) {
        if (j2 == C7963C.TIME_UNSET) {
            j2 = this.f4283ME;
        }
        if (!this.f4282MD && this.f4283ME == j2 && this.f4284MF == z && this.f4285MG == z2) {
            return;
        }
        this.f4283ME = j2;
        this.f4284MF = z;
        this.f4285MG = z2;
        this.f4282MD = false;
        m5072ls();
    }

    /* renamed from: ls */
    private void m5072ls() {
        AbstractC0935ba c1256aa = new C1256aa(this.f4283ME, this.f4284MF, false, this.f4285MG, null, this.f4288gL);
        if (this.f4282MD) {
            c1256aa = new AbstractC1269h(c1256aa) { // from class: com.applovin.exoplayer2.h.u.1
                @Override // com.applovin.exoplayer2.p048h.AbstractC1269h, com.applovin.exoplayer2.AbstractC0935ba
                /* renamed from: a */
                public AbstractC0935ba.c mo2218a(int i2, AbstractC0935ba.c cVar, long j2) {
                    super.mo2218a(i2, cVar, j2);
                    cVar.f2256iz = true;
                    return cVar;
                }

                @Override // com.applovin.exoplayer2.p048h.AbstractC1269h, com.applovin.exoplayer2.AbstractC0935ba
                /* renamed from: a */
                public AbstractC0935ba.a mo2216a(int i2, AbstractC0935ba.a aVar, boolean z) {
                    super.mo2216a(i2, aVar, z);
                    aVar.f2231iz = true;
                    return aVar;
                }
            };
        }
        m4893e(c1256aa);
    }
}
