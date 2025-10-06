package com.applovin.exoplayer2.h;

import com.applovin.exoplayer2.av;
import com.applovin.exoplayer2.h.n;
import com.applovin.exoplayer2.l.ai;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.IOException;

/* loaded from: classes.dex */
public final class d implements n, n.a {
    private n.a KS;
    private a[] KT = new a[0];
    private long KU;
    long KV;
    long KW;
    public final n ft;

    public d(n nVar, boolean z, long j2, long j3) {
        this.ft = nVar;
        this.KU = z ? j2 : C.TIME_UNSET;
        this.KV = j2;
        this.KW = j3;
    }

    public void v(long j2, long j3) {
        this.KV = j2;
        this.KW = j3;
    }

    @Override // com.applovin.exoplayer2.h.n
    public void a(n.a aVar, long j2) {
        this.KS = aVar;
        this.ft.a(this, j2);
    }

    @Override // com.applovin.exoplayer2.h.n
    public void kM() throws IOException {
        this.ft.kM();
    }

    @Override // com.applovin.exoplayer2.h.n
    public ad cj() {
        return this.ft.cj();
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x005e, code lost:
    
        if (r2 > r4) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x006a  */
    @Override // com.applovin.exoplayer2.h.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public long a(com.applovin.exoplayer2.j.d[] r13, boolean[] r14, com.applovin.exoplayer2.h.x[] r15, boolean[] r16, long r17) {
        /*
            r12 = this;
            r0 = r12
            r1 = r15
            int r2 = r1.length
            com.applovin.exoplayer2.h.d$a[] r2 = new com.applovin.exoplayer2.h.d.a[r2]
            r0.KT = r2
            int r2 = r1.length
            com.applovin.exoplayer2.h.x[] r9 = new com.applovin.exoplayer2.h.x[r2]
            r10 = 0
            r2 = 0
        Lc:
            int r3 = r1.length
            r11 = 0
            if (r2 >= r3) goto L21
            com.applovin.exoplayer2.h.d$a[] r3 = r0.KT
            r4 = r1[r2]
            com.applovin.exoplayer2.h.d$a r4 = (com.applovin.exoplayer2.h.d.a) r4
            r3[r2] = r4
            if (r4 == 0) goto L1c
            com.applovin.exoplayer2.h.x r11 = r4.KX
        L1c:
            r9[r2] = r11
            int r2 = r2 + 1
            goto Lc
        L21:
            com.applovin.exoplayer2.h.n r2 = r0.ft
            r3 = r13
            r4 = r14
            r5 = r9
            r6 = r16
            r7 = r17
            long r2 = r2.a(r3, r4, r5, r6, r7)
            boolean r4 = r12.kP()
            if (r4 == 0) goto L43
            long r4 = r0.KV
            int r6 = (r17 > r4 ? 1 : (r17 == r4 ? 0 : -1))
            if (r6 != 0) goto L43
            r6 = r13
            boolean r4 = a(r4, r13)
            if (r4 == 0) goto L43
            r4 = r2
            goto L48
        L43:
            r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
        L48:
            r0.KU = r4
            int r4 = (r2 > r17 ? 1 : (r2 == r17 ? 0 : -1))
            if (r4 == 0) goto L63
            long r4 = r0.KV
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 < 0) goto L61
            long r4 = r0.KW
            r6 = -9223372036854775808
            int r8 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r8 == 0) goto L63
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 > 0) goto L61
            goto L63
        L61:
            r4 = 0
            goto L64
        L63:
            r4 = 1
        L64:
            com.applovin.exoplayer2.l.a.checkState(r4)
        L67:
            int r4 = r1.length
            if (r10 >= r4) goto L93
            r4 = r9[r10]
            if (r4 != 0) goto L73
            com.applovin.exoplayer2.h.d$a[] r4 = r0.KT
            r4[r10] = r11
            goto L8a
        L73:
            com.applovin.exoplayer2.h.d$a[] r4 = r0.KT
            r4 = r4[r10]
            if (r4 == 0) goto L7f
            com.applovin.exoplayer2.h.x r4 = r4.KX
            r5 = r9[r10]
            if (r4 == r5) goto L8a
        L7f:
            com.applovin.exoplayer2.h.d$a[] r4 = r0.KT
            com.applovin.exoplayer2.h.d$a r5 = new com.applovin.exoplayer2.h.d$a
            r6 = r9[r10]
            r5.<init>(r6)
            r4[r10] = r5
        L8a:
            com.applovin.exoplayer2.h.d$a[] r4 = r0.KT
            r4 = r4[r10]
            r1[r10] = r4
            int r10 = r10 + 1
            goto L67
        L93:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.exoplayer2.h.d.a(com.applovin.exoplayer2.j.d[], boolean[], com.applovin.exoplayer2.h.x[], boolean[], long):long");
    }

    @Override // com.applovin.exoplayer2.h.n
    public void d(long j2, boolean z) {
        this.ft.d(j2, z);
    }

    @Override // com.applovin.exoplayer2.h.n
    public void t(long j2) {
        this.ft.t(j2);
    }

    @Override // com.applovin.exoplayer2.h.n
    public long kN() {
        if (kP()) {
            long j2 = this.KU;
            this.KU = C.TIME_UNSET;
            long kN = kN();
            return kN != C.TIME_UNSET ? kN : j2;
        }
        long kN2 = this.ft.kN();
        if (kN2 == C.TIME_UNSET) {
            return C.TIME_UNSET;
        }
        boolean z = true;
        com.applovin.exoplayer2.l.a.checkState(kN2 >= this.KV);
        long j3 = this.KW;
        if (j3 != Long.MIN_VALUE && kN2 > j3) {
            z = false;
        }
        com.applovin.exoplayer2.l.a.checkState(z);
        return kN2;
    }

    @Override // com.applovin.exoplayer2.h.n
    public long cg() {
        long cg = this.ft.cg();
        if (cg != Long.MIN_VALUE) {
            long j2 = this.KW;
            if (j2 == Long.MIN_VALUE || cg < j2) {
                return cg;
            }
        }
        return Long.MIN_VALUE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0032, code lost:
    
        if (r0 > r7) goto L17;
     */
    @Override // com.applovin.exoplayer2.h.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public long aQ(long r7) {
        /*
            r6 = this;
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r6.KU = r0
            com.applovin.exoplayer2.h.d$a[] r0 = r6.KT
            int r1 = r0.length
            r2 = 0
            r3 = 0
        Lc:
            if (r3 >= r1) goto L18
            r4 = r0[r3]
            if (r4 == 0) goto L15
            r4.kQ()
        L15:
            int r3 = r3 + 1
            goto Lc
        L18:
            com.applovin.exoplayer2.h.n r0 = r6.ft
            long r0 = r0.aQ(r7)
            int r3 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r3 == 0) goto L34
            long r7 = r6.KV
            int r3 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r3 < 0) goto L35
            long r7 = r6.KW
            r3 = -9223372036854775808
            int r5 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r5 == 0) goto L34
            int r3 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r3 > 0) goto L35
        L34:
            r2 = 1
        L35:
            com.applovin.exoplayer2.l.a.checkState(r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.exoplayer2.h.d.aQ(long):long");
    }

    @Override // com.applovin.exoplayer2.h.n
    public long a(long j2, av avVar) {
        long j3 = this.KV;
        if (j2 == j3) {
            return j3;
        }
        return this.ft.a(j2, b(j2, avVar));
    }

    @Override // com.applovin.exoplayer2.h.n
    public long ch() {
        long ch = this.ft.ch();
        if (ch != Long.MIN_VALUE) {
            long j2 = this.KW;
            if (j2 == Long.MIN_VALUE || ch < j2) {
                return ch;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // com.applovin.exoplayer2.h.n
    public boolean aR(long j2) {
        return this.ft.aR(j2);
    }

    @Override // com.applovin.exoplayer2.h.n
    public boolean kO() {
        return this.ft.kO();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.applovin.exoplayer2.h.n.a
    public void a(n nVar) {
        ((n.a) com.applovin.exoplayer2.l.a.checkNotNull(this.KS)).a((n) this);
    }

    @Override // com.applovin.exoplayer2.h.y.a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void a(n nVar) {
        ((n.a) com.applovin.exoplayer2.l.a.checkNotNull(this.KS)).a((n.a) this);
    }

    boolean kP() {
        return this.KU != C.TIME_UNSET;
    }

    private av b(long j2, av avVar) {
        long b2 = ai.b(avVar.ho, 0L, j2 - this.KV);
        long j3 = avVar.hp;
        long j4 = this.KW;
        long b3 = ai.b(j3, 0L, j4 == Long.MIN_VALUE ? Long.MAX_VALUE : j4 - j2);
        return (b2 == avVar.ho && b3 == avVar.hp) ? avVar : new av(b2, b3);
    }

    private static boolean a(long j2, com.applovin.exoplayer2.j.d[] dVarArr) {
        if (j2 != 0) {
            for (com.applovin.exoplayer2.j.d dVar : dVarArr) {
                if (dVar != null) {
                    com.applovin.exoplayer2.v ng = dVar.ng();
                    if (!com.applovin.exoplayer2.l.u.j(ng.dz, ng.dw)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private final class a implements x {
        public final x KX;
        private boolean KY;

        public a(x xVar) {
            this.KX = xVar;
        }

        public void kQ() {
            this.KY = false;
        }

        @Override // com.applovin.exoplayer2.h.x
        public boolean isReady() {
            return !d.this.kP() && this.KX.isReady();
        }

        @Override // com.applovin.exoplayer2.h.x
        public void kR() throws IOException {
            this.KX.kR();
        }

        @Override // com.applovin.exoplayer2.h.x
        public int b(com.applovin.exoplayer2.w wVar, com.applovin.exoplayer2.c.g gVar, int i2) {
            if (d.this.kP()) {
                return -3;
            }
            if (this.KY) {
                gVar.bs(4);
                return -4;
            }
            int b2 = this.KX.b(wVar, gVar, i2);
            if (b2 == -5) {
                com.applovin.exoplayer2.v vVar = (com.applovin.exoplayer2.v) com.applovin.exoplayer2.l.a.checkNotNull(wVar.dU);
                if (vVar.dO != 0 || vVar.dP != 0) {
                    wVar.dU = vVar.bR().Q(d.this.KV != 0 ? 0 : vVar.dO).R(d.this.KW == Long.MIN_VALUE ? vVar.dP : 0).bT();
                }
                return -5;
            }
            if (d.this.KW == Long.MIN_VALUE || ((b2 != -4 || gVar.rJ < d.this.KW) && !(b2 == -3 && d.this.cg() == Long.MIN_VALUE && !gVar.rI))) {
                return b2;
            }
            gVar.clear();
            gVar.bs(4);
            this.KY = true;
            return -4;
        }

        @Override // com.applovin.exoplayer2.h.x
        public int aS(long j2) {
            if (d.this.kP()) {
                return -3;
            }
            return this.KX.aS(j2);
        }
    }
}
