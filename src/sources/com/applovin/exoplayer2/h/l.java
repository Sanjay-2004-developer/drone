package com.applovin.exoplayer2.h;

import com.applovin.exoplayer2.ba;
import com.applovin.exoplayer2.h.p;
import com.applovin.exoplayer2.l.ai;
import com.mbridge.msdk.playercommon.exoplayer2.C;

/* loaded from: classes.dex */
public final class l extends e<Void> {
    private boolean LA;
    private boolean LB;
    private a Ly;
    private k Lz;
    private final ba.c U;
    private final ba.a bI;
    private final boolean bK;
    private boolean gb;
    private final p gf;

    @Override // com.applovin.exoplayer2.h.e, com.applovin.exoplayer2.h.p
    public void kS() {
    }

    public l(p pVar, boolean z) {
        this.gf = pVar;
        this.bK = z && pVar.lc();
        this.U = new ba.c();
        this.bI = new ba.a();
        ba lb = pVar.lb();
        if (lb != null) {
            this.Ly = a.a(lb, (Object) null, (Object) null);
            this.LB = true;
        } else {
            this.Ly = a.b(pVar.kZ());
        }
    }

    public ba bf() {
        return this.Ly;
    }

    @Override // com.applovin.exoplayer2.h.e, com.applovin.exoplayer2.h.a
    public void b(com.applovin.exoplayer2.k.aa aaVar) {
        super.b(aaVar);
        if (this.bK) {
            return;
        }
        this.LA = true;
        a((l) null, this.gf);
    }

    @Override // com.applovin.exoplayer2.h.p
    public com.applovin.exoplayer2.ab kZ() {
        return this.gf.kZ();
    }

    @Override // com.applovin.exoplayer2.h.p
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public k a(p.a aVar, com.applovin.exoplayer2.k.b bVar, long j2) {
        k kVar = new k(aVar, bVar, j2);
        kVar.a(this.gf);
        if (this.gb) {
            kVar.g(aVar.G(E(aVar.gM)));
        } else {
            this.Lz = kVar;
            if (!this.LA) {
                this.LA = true;
                a((l) null, this.gf);
            }
        }
        return kVar;
    }

    @Override // com.applovin.exoplayer2.h.p
    public void f(n nVar) {
        ((k) nVar).kY();
        if (nVar == this.Lz) {
            this.Lz = null;
        }
    }

    @Override // com.applovin.exoplayer2.h.e, com.applovin.exoplayer2.h.a
    public void kJ() {
        this.gb = false;
        this.LA = false;
        super.kJ();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x00bd  */
    @Override // com.applovin.exoplayer2.h.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(java.lang.Void r13, com.applovin.exoplayer2.h.p r14, com.applovin.exoplayer2.ba r15) {
        /*
            r12 = this;
            boolean r13 = r12.gb
            if (r13 == 0) goto L19
            com.applovin.exoplayer2.h.l$a r13 = r12.Ly
            com.applovin.exoplayer2.h.l$a r13 = r13.f(r15)
            r12.Ly = r13
            com.applovin.exoplayer2.h.k r13 = r12.Lz
            if (r13 == 0) goto Lb0
            long r13 = r13.kX()
            r12.aV(r13)
            goto Lb0
        L19:
            boolean r13 = r15.isEmpty()
            if (r13 == 0) goto L36
            boolean r13 = r12.LB
            if (r13 == 0) goto L2a
            com.applovin.exoplayer2.h.l$a r13 = r12.Ly
            com.applovin.exoplayer2.h.l$a r13 = r13.f(r15)
            goto L32
        L2a:
            java.lang.Object r13 = com.applovin.exoplayer2.ba.c.iF
            java.lang.Object r14 = com.applovin.exoplayer2.h.l.a.LC
            com.applovin.exoplayer2.h.l$a r13 = com.applovin.exoplayer2.h.l.a.a(r15, r13, r14)
        L32:
            r12.Ly = r13
            goto Lb0
        L36:
            com.applovin.exoplayer2.ba$c r13 = r12.U
            r14 = 0
            r15.a(r14, r13)
            com.applovin.exoplayer2.ba$c r13 = r12.U
            long r0 = r13.dk()
            com.applovin.exoplayer2.ba$c r13 = r12.U
            java.lang.Object r13 = r13.ch
            com.applovin.exoplayer2.h.k r2 = r12.Lz
            if (r2 == 0) goto L74
            long r2 = r2.kW()
            com.applovin.exoplayer2.h.l$a r4 = r12.Ly
            com.applovin.exoplayer2.h.k r5 = r12.Lz
            com.applovin.exoplayer2.h.p$a r5 = r5.fE
            java.lang.Object r5 = r5.gM
            com.applovin.exoplayer2.ba$a r6 = r12.bI
            r4.a(r5, r6)
            com.applovin.exoplayer2.ba$a r4 = r12.bI
            long r4 = r4.df()
            long r4 = r4 + r2
            com.applovin.exoplayer2.h.l$a r2 = r12.Ly
            com.applovin.exoplayer2.ba$c r3 = r12.U
            com.applovin.exoplayer2.ba$c r14 = r2.a(r14, r3)
            long r2 = r14.dk()
            int r14 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r14 == 0) goto L74
            r10 = r4
            goto L75
        L74:
            r10 = r0
        L75:
            com.applovin.exoplayer2.ba$c r7 = r12.U
            com.applovin.exoplayer2.ba$a r8 = r12.bI
            r9 = 0
            r6 = r15
            android.util.Pair r14 = r6.a(r7, r8, r9, r10)
            java.lang.Object r0 = r14.first
            java.lang.Object r14 = r14.second
            java.lang.Long r14 = (java.lang.Long) r14
            long r1 = r14.longValue()
            boolean r14 = r12.LB
            if (r14 == 0) goto L94
            com.applovin.exoplayer2.h.l$a r13 = r12.Ly
            com.applovin.exoplayer2.h.l$a r13 = r13.f(r15)
            goto L98
        L94:
            com.applovin.exoplayer2.h.l$a r13 = com.applovin.exoplayer2.h.l.a.a(r15, r13, r0)
        L98:
            r12.Ly = r13
            com.applovin.exoplayer2.h.k r13 = r12.Lz
            if (r13 == 0) goto Lb0
            r12.aV(r1)
            com.applovin.exoplayer2.h.p$a r14 = r13.fE
            com.applovin.exoplayer2.h.p$a r13 = r13.fE
            java.lang.Object r13 = r13.gM
            java.lang.Object r13 = r12.E(r13)
            com.applovin.exoplayer2.h.p$a r13 = r14.G(r13)
            goto Lb1
        Lb0:
            r13 = 0
        Lb1:
            r14 = 1
            r12.LB = r14
            r12.gb = r14
            com.applovin.exoplayer2.h.l$a r14 = r12.Ly
            r12.e(r14)
            if (r13 == 0) goto Lc8
            com.applovin.exoplayer2.h.k r14 = r12.Lz
            java.lang.Object r14 = com.applovin.exoplayer2.l.a.checkNotNull(r14)
            com.applovin.exoplayer2.h.k r14 = (com.applovin.exoplayer2.h.k) r14
            r14.g(r13)
        Lc8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.exoplayer2.h.l.a(java.lang.Void, com.applovin.exoplayer2.h.p, com.applovin.exoplayer2.ba):void");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.applovin.exoplayer2.h.e
    public p.a a(Void r1, p.a aVar) {
        return aVar.G(F(aVar.gM));
    }

    private Object E(Object obj) {
        return (this.Ly.LE == null || !obj.equals(a.LC)) ? obj : this.Ly.LE;
    }

    private Object F(Object obj) {
        return (this.Ly.LE == null || !this.Ly.LE.equals(obj)) ? obj : a.LC;
    }

    private void aV(long j2) {
        k kVar = this.Lz;
        int c2 = this.Ly.c(kVar.fE.gM);
        if (c2 == -1) {
            return;
        }
        long j3 = this.Ly.a(c2, this.bI).fH;
        if (j3 != C.TIME_UNSET && j2 >= j3) {
            j2 = Math.max(0L, j3 - 1);
        }
        kVar.aT(j2);
    }

    private static final class a extends h {
        public static final Object LC = new Object();
        private final Object LD;
        private final Object LE;

        public static a b(com.applovin.exoplayer2.ab abVar) {
            return new a(new b(abVar), ba.c.iF, LC);
        }

        public static a a(ba baVar, Object obj, Object obj2) {
            return new a(baVar, obj, obj2);
        }

        private a(ba baVar, Object obj, Object obj2) {
            super(baVar);
            this.LD = obj;
            this.LE = obj2;
        }

        public a f(ba baVar) {
            return new a(baVar, this.LD, this.LE);
        }

        @Override // com.applovin.exoplayer2.h.h, com.applovin.exoplayer2.ba
        public ba.c a(int i2, ba.c cVar, long j2) {
            this.ci.a(i2, cVar, j2);
            if (ai.r(cVar.ch, this.LD)) {
                cVar.ch = ba.c.iF;
            }
            return cVar;
        }

        @Override // com.applovin.exoplayer2.h.h, com.applovin.exoplayer2.ba
        public ba.a a(int i2, ba.a aVar, boolean z) {
            this.ci.a(i2, aVar, z);
            if (ai.r(aVar.ch, this.LE) && z) {
                aVar.ch = LC;
            }
            return aVar;
        }

        @Override // com.applovin.exoplayer2.h.h, com.applovin.exoplayer2.ba
        public int c(Object obj) {
            Object obj2;
            ba baVar = this.ci;
            if (LC.equals(obj) && (obj2 = this.LE) != null) {
                obj = obj2;
            }
            return baVar.c(obj);
        }

        @Override // com.applovin.exoplayer2.h.h, com.applovin.exoplayer2.ba
        public Object b(int i2) {
            Object b2 = this.ci.b(i2);
            return ai.r(b2, this.LE) ? LC : b2;
        }
    }

    public static final class b extends ba {
        private final com.applovin.exoplayer2.ab gL;

        @Override // com.applovin.exoplayer2.ba
        public int cP() {
            return 1;
        }

        @Override // com.applovin.exoplayer2.ba
        public int cQ() {
            return 1;
        }

        public b(com.applovin.exoplayer2.ab abVar) {
            this.gL = abVar;
        }

        @Override // com.applovin.exoplayer2.ba
        public ba.c a(int i2, ba.c cVar, long j2) {
            cVar.a(ba.c.iF, this.gL, null, C.TIME_UNSET, C.TIME_UNSET, C.TIME_UNSET, false, true, null, 0L, C.TIME_UNSET, 0, 0, 0L);
            cVar.iz = true;
            return cVar;
        }

        @Override // com.applovin.exoplayer2.ba
        public ba.a a(int i2, ba.a aVar, boolean z) {
            aVar.a(z ? 0 : null, z ? a.LC : null, 0, C.TIME_UNSET, 0L, com.applovin.exoplayer2.h.a.a.NI, true);
            return aVar;
        }

        @Override // com.applovin.exoplayer2.ba
        public int c(Object obj) {
            return obj == a.LC ? 0 : -1;
        }

        @Override // com.applovin.exoplayer2.ba
        public Object b(int i2) {
            return a.LC;
        }
    }
}
