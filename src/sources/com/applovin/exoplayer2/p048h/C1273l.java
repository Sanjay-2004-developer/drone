package com.applovin.exoplayer2.p048h;

import com.applovin.exoplayer2.AbstractC0935ba;
import com.applovin.exoplayer2.C0884ab;
import com.applovin.exoplayer2.p048h.InterfaceC1277p;
import com.applovin.exoplayer2.p048h.p049a.C1255a;
import com.applovin.exoplayer2.p062k.InterfaceC1355aa;
import com.applovin.exoplayer2.p062k.InterfaceC1357b;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;

/* renamed from: com.applovin.exoplayer2.h.l */
/* loaded from: classes.dex */
public final class C1273l extends AbstractC1266e<Void> {

    /* renamed from: LA */
    private boolean f4184LA;

    /* renamed from: LB */
    private boolean f4185LB;

    /* renamed from: Ly */
    private a f4186Ly;

    /* renamed from: Lz */
    private C1272k f4187Lz;

    /* renamed from: U */
    private final AbstractC0935ba.c f4188U;

    /* renamed from: bI */
    private final AbstractC0935ba.a f4189bI;

    /* renamed from: bK */
    private final boolean f4190bK;

    /* renamed from: gb */
    private boolean f4191gb;

    /* renamed from: gf */
    private final InterfaceC1277p f4192gf;

    @Override // com.applovin.exoplayer2.p048h.AbstractC1266e, com.applovin.exoplayer2.p048h.InterfaceC1277p
    /* renamed from: kS */
    public void mo4969kS() {
    }

    public C1273l(InterfaceC1277p interfaceC1277p, boolean z) {
        this.f4192gf = interfaceC1277p;
        this.f4190bK = z && interfaceC1277p.mo4901lc();
        this.f4188U = new AbstractC0935ba.c();
        this.f4189bI = new AbstractC0935ba.a();
        AbstractC0935ba mo4900lb = interfaceC1277p.mo4900lb();
        if (mo4900lb != null) {
            this.f4186Ly = a.m4997a(mo4900lb, (Object) null, (Object) null);
            this.f4185LB = true;
        } else {
            this.f4186Ly = a.m4999b(interfaceC1277p.mo4996kZ());
        }
    }

    /* renamed from: bf */
    public AbstractC0935ba m4994bf() {
        return this.f4186Ly;
    }

    @Override // com.applovin.exoplayer2.p048h.AbstractC1266e, com.applovin.exoplayer2.p048h.AbstractC1254a
    /* renamed from: b */
    public void mo4890b(InterfaceC1355aa interfaceC1355aa) {
        super.mo4890b(interfaceC1355aa);
        if (this.f4190bK) {
            return;
        }
        this.f4184LA = true;
        m4965a((C1273l) null, this.f4192gf);
    }

    @Override // com.applovin.exoplayer2.p048h.InterfaceC1277p
    /* renamed from: kZ */
    public C0884ab mo4996kZ() {
        return this.f4192gf.mo4996kZ();
    }

    @Override // com.applovin.exoplayer2.p048h.InterfaceC1277p
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C1272k mo4992a(InterfaceC1277p.a aVar, InterfaceC1357b interfaceC1357b, long j2) {
        C1272k c1272k = new C1272k(aVar, interfaceC1357b, j2);
        c1272k.m4980a(this.f4192gf);
        if (this.f4191gb) {
            c1272k.m4983g(aVar.mo5001G(m4989E(aVar.f4206gM)));
        } else {
            this.f4187Lz = c1272k;
            if (!this.f4184LA) {
                this.f4184LA = true;
                m4965a((C1273l) null, this.f4192gf);
            }
        }
        return c1272k;
    }

    @Override // com.applovin.exoplayer2.p048h.InterfaceC1277p
    /* renamed from: f */
    public void mo4995f(InterfaceC1275n interfaceC1275n) {
        ((C1272k) interfaceC1275n).m4986kY();
        if (interfaceC1275n == this.f4187Lz) {
            this.f4187Lz = null;
        }
    }

    @Override // com.applovin.exoplayer2.p048h.AbstractC1266e, com.applovin.exoplayer2.p048h.AbstractC1254a
    /* renamed from: kJ */
    public void mo4899kJ() {
        this.f4191gb = false;
        this.f4184LA = false;
        super.mo4899kJ();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x00bd  */
    @Override // com.applovin.exoplayer2.p048h.AbstractC1266e
    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void mo4966a(java.lang.Void r13, com.applovin.exoplayer2.p048h.InterfaceC1277p r14, com.applovin.exoplayer2.AbstractC0935ba r15) {
        /*
            r12 = this;
            boolean r13 = r12.f4191gb
            if (r13 == 0) goto L19
            com.applovin.exoplayer2.h.l$a r13 = r12.f4186Ly
            com.applovin.exoplayer2.h.l$a r13 = r13.m5000f(r15)
            r12.f4186Ly = r13
            com.applovin.exoplayer2.h.k r13 = r12.f4187Lz
            if (r13 == 0) goto Lb0
            long r13 = r13.m4985kX()
            r12.m4991aV(r13)
            goto Lb0
        L19:
            boolean r13 = r15.isEmpty()
            if (r13 == 0) goto L36
            boolean r13 = r12.f4185LB
            if (r13 == 0) goto L2a
            com.applovin.exoplayer2.h.l$a r13 = r12.f4186Ly
            com.applovin.exoplayer2.h.l$a r13 = r13.m5000f(r15)
            goto L32
        L2a:
            java.lang.Object r13 = com.applovin.exoplayer2.AbstractC0935ba.c.f2237iF
            java.lang.Object r14 = com.applovin.exoplayer2.p048h.C1273l.a.f4193LC
            com.applovin.exoplayer2.h.l$a r13 = com.applovin.exoplayer2.p048h.C1273l.a.m4997a(r15, r13, r14)
        L32:
            r12.f4186Ly = r13
            goto Lb0
        L36:
            com.applovin.exoplayer2.ba$c r13 = r12.f4188U
            r14 = 0
            r15.m3204a(r14, r13)
            com.applovin.exoplayer2.ba$c r13 = r12.f4188U
            long r0 = r13.m3231dk()
            com.applovin.exoplayer2.ba$c r13 = r12.f4188U
            java.lang.Object r13 = r13.f2240ch
            com.applovin.exoplayer2.h.k r2 = r12.f4187Lz
            if (r2 == 0) goto L74
            long r2 = r2.m4984kW()
            com.applovin.exoplayer2.h.l$a r4 = r12.f4186Ly
            com.applovin.exoplayer2.h.k r5 = r12.f4187Lz
            com.applovin.exoplayer2.h.p$a r5 = r5.f4181fE
            java.lang.Object r5 = r5.f4206gM
            com.applovin.exoplayer2.ba$a r6 = r12.f4189bI
            r4.mo2217a(r5, r6)
            com.applovin.exoplayer2.ba$a r4 = r12.f4189bI
            long r4 = r4.m3221df()
            long r4 = r4 + r2
            com.applovin.exoplayer2.h.l$a r2 = r12.f4186Ly
            com.applovin.exoplayer2.ba$c r3 = r12.f4188U
            com.applovin.exoplayer2.ba$c r14 = r2.m3204a(r14, r3)
            long r2 = r14.m3231dk()
            int r14 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r14 == 0) goto L74
            r10 = r4
            goto L75
        L74:
            r10 = r0
        L75:
            com.applovin.exoplayer2.ba$c r7 = r12.f4188U
            com.applovin.exoplayer2.ba$a r8 = r12.f4189bI
            r9 = 0
            r6 = r15
            android.util.Pair r14 = r6.m3201a(r7, r8, r9, r10)
            java.lang.Object r0 = r14.first
            java.lang.Object r14 = r14.second
            java.lang.Long r14 = (java.lang.Long) r14
            long r1 = r14.longValue()
            boolean r14 = r12.f4185LB
            if (r14 == 0) goto L94
            com.applovin.exoplayer2.h.l$a r13 = r12.f4186Ly
            com.applovin.exoplayer2.h.l$a r13 = r13.m5000f(r15)
            goto L98
        L94:
            com.applovin.exoplayer2.h.l$a r13 = com.applovin.exoplayer2.p048h.C1273l.a.m4997a(r15, r13, r0)
        L98:
            r12.f4186Ly = r13
            com.applovin.exoplayer2.h.k r13 = r12.f4187Lz
            if (r13 == 0) goto Lb0
            r12.m4991aV(r1)
            com.applovin.exoplayer2.h.p$a r14 = r13.f4181fE
            com.applovin.exoplayer2.h.p$a r13 = r13.f4181fE
            java.lang.Object r13 = r13.f4206gM
            java.lang.Object r13 = r12.m4989E(r13)
            com.applovin.exoplayer2.h.p$a r13 = r14.mo5001G(r13)
            goto Lb1
        Lb0:
            r13 = 0
        Lb1:
            r14 = 1
            r12.f4185LB = r14
            r12.f4191gb = r14
            com.applovin.exoplayer2.h.l$a r14 = r12.f4186Ly
            r12.m4893e(r14)
            if (r13 == 0) goto Lc8
            com.applovin.exoplayer2.h.k r14 = r12.f4187Lz
            java.lang.Object r14 = com.applovin.exoplayer2.p063l.C1383a.checkNotNull(r14)
            com.applovin.exoplayer2.h.k r14 = (com.applovin.exoplayer2.p048h.C1272k) r14
            r14.m4983g(r13)
        Lc8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.exoplayer2.p048h.C1273l.mo4966a(java.lang.Void, com.applovin.exoplayer2.h.p, com.applovin.exoplayer2.ba):void");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.applovin.exoplayer2.p048h.AbstractC1266e
    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public InterfaceC1277p.a mo4964a(Void r1, InterfaceC1277p.a aVar) {
        return aVar.mo5001G(m4990F(aVar.f4206gM));
    }

    /* renamed from: E */
    private Object m4989E(Object obj) {
        return (this.f4186Ly.f4195LE == null || !obj.equals(a.f4193LC)) ? obj : this.f4186Ly.f4195LE;
    }

    /* renamed from: F */
    private Object m4990F(Object obj) {
        return (this.f4186Ly.f4195LE == null || !this.f4186Ly.f4195LE.equals(obj)) ? obj : a.f4193LC;
    }

    /* renamed from: aV */
    private void m4991aV(long j2) {
        C1272k c1272k = this.f4187Lz;
        int mo2222c = this.f4186Ly.mo2222c(c1272k.f4181fE.f4206gM);
        if (mo2222c == -1) {
            return;
        }
        long j3 = this.f4186Ly.m3203a(mo2222c, this.f4189bI).f2227fH;
        if (j3 != C7963C.TIME_UNSET && j2 >= j3) {
            j2 = Math.max(0L, j3 - 1);
        }
        c1272k.m4981aT(j2);
    }

    /* renamed from: com.applovin.exoplayer2.h.l$a */
    private static final class a extends AbstractC1269h {

        /* renamed from: LC */
        public static final Object f4193LC = new Object();

        /* renamed from: LD */
        private final Object f4194LD;

        /* renamed from: LE */
        private final Object f4195LE;

        /* renamed from: b */
        public static a m4999b(C0884ab c0884ab) {
            return new a(new b(c0884ab), AbstractC0935ba.c.f2237iF, f4193LC);
        }

        /* renamed from: a */
        public static a m4997a(AbstractC0935ba abstractC0935ba, Object obj, Object obj2) {
            return new a(abstractC0935ba, obj, obj2);
        }

        private a(AbstractC0935ba abstractC0935ba, Object obj, Object obj2) {
            super(abstractC0935ba);
            this.f4194LD = obj;
            this.f4195LE = obj2;
        }

        /* renamed from: f */
        public a m5000f(AbstractC0935ba abstractC0935ba) {
            return new a(abstractC0935ba, this.f4194LD, this.f4195LE);
        }

        @Override // com.applovin.exoplayer2.p048h.AbstractC1269h, com.applovin.exoplayer2.AbstractC0935ba
        /* renamed from: a */
        public AbstractC0935ba.c mo2218a(int i2, AbstractC0935ba.c cVar, long j2) {
            this.f4161ci.mo2218a(i2, cVar, j2);
            if (C1392ai.m5926r(cVar.f2240ch, this.f4194LD)) {
                cVar.f2240ch = AbstractC0935ba.c.f2237iF;
            }
            return cVar;
        }

        @Override // com.applovin.exoplayer2.p048h.AbstractC1269h, com.applovin.exoplayer2.AbstractC0935ba
        /* renamed from: a */
        public AbstractC0935ba.a mo2216a(int i2, AbstractC0935ba.a aVar, boolean z) {
            this.f4161ci.mo2216a(i2, aVar, z);
            if (C1392ai.m5926r(aVar.f2226ch, this.f4195LE) && z) {
                aVar.f2226ch = f4193LC;
            }
            return aVar;
        }

        @Override // com.applovin.exoplayer2.p048h.AbstractC1269h, com.applovin.exoplayer2.AbstractC0935ba
        /* renamed from: c */
        public int mo2222c(Object obj) {
            Object obj2;
            AbstractC0935ba abstractC0935ba = this.f4161ci;
            if (f4193LC.equals(obj) && (obj2 = this.f4195LE) != null) {
                obj = obj2;
            }
            return abstractC0935ba.mo2222c(obj);
        }

        @Override // com.applovin.exoplayer2.p048h.AbstractC1269h, com.applovin.exoplayer2.AbstractC0935ba
        /* renamed from: b */
        public Object mo2220b(int i2) {
            Object mo2220b = this.f4161ci.mo2220b(i2);
            return C1392ai.m5926r(mo2220b, this.f4195LE) ? f4193LC : mo2220b;
        }
    }

    /* renamed from: com.applovin.exoplayer2.h.l$b */
    public static final class b extends AbstractC0935ba {

        /* renamed from: gL */
        private final C0884ab f4196gL;

        @Override // com.applovin.exoplayer2.AbstractC0935ba
        /* renamed from: cP */
        public int mo2748cP() {
            return 1;
        }

        @Override // com.applovin.exoplayer2.AbstractC0935ba
        /* renamed from: cQ */
        public int mo2749cQ() {
            return 1;
        }

        public b(C0884ab c0884ab) {
            this.f4196gL = c0884ab;
        }

        @Override // com.applovin.exoplayer2.AbstractC0935ba
        /* renamed from: a */
        public AbstractC0935ba.c mo2218a(int i2, AbstractC0935ba.c cVar, long j2) {
            cVar.m3229a(AbstractC0935ba.c.f2237iF, this.f4196gL, null, C7963C.TIME_UNSET, C7963C.TIME_UNSET, C7963C.TIME_UNSET, false, true, null, 0L, C7963C.TIME_UNSET, 0, 0, 0L);
            cVar.f2256iz = true;
            return cVar;
        }

        @Override // com.applovin.exoplayer2.AbstractC0935ba
        /* renamed from: a */
        public AbstractC0935ba.a mo2216a(int i2, AbstractC0935ba.a aVar, boolean z) {
            aVar.m3212a(z ? 0 : null, z ? a.f4193LC : null, 0, C7963C.TIME_UNSET, 0L, C1255a.f4086NI, true);
            return aVar;
        }

        @Override // com.applovin.exoplayer2.AbstractC0935ba
        /* renamed from: c */
        public int mo2222c(Object obj) {
            return obj == a.f4193LC ? 0 : -1;
        }

        @Override // com.applovin.exoplayer2.AbstractC0935ba
        /* renamed from: b */
        public Object mo2220b(int i2) {
            return a.f4193LC;
        }
    }
}
