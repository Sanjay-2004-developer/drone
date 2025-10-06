package com.applovin.exoplayer2.p048h;

import com.applovin.exoplayer2.C0904av;
import com.applovin.exoplayer2.C1468v;
import com.applovin.exoplayer2.C1469w;
import com.applovin.exoplayer2.p024c.C0945g;
import com.applovin.exoplayer2.p048h.InterfaceC1275n;
import com.applovin.exoplayer2.p061j.InterfaceC1345d;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.applovin.exoplayer2.p063l.C1413u;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import java.io.IOException;

/* renamed from: com.applovin.exoplayer2.h.d */
/* loaded from: classes.dex */
public final class C1265d implements InterfaceC1275n, InterfaceC1275n.a {

    /* renamed from: KS */
    private InterfaceC1275n.a f4134KS;

    /* renamed from: KT */
    private a[] f4135KT = new a[0];

    /* renamed from: KU */
    private long f4136KU;

    /* renamed from: KV */
    long f4137KV;

    /* renamed from: KW */
    long f4138KW;

    /* renamed from: ft */
    public final InterfaceC1275n f4139ft;

    public C1265d(InterfaceC1275n interfaceC1275n, boolean z, long j2, long j3) {
        this.f4139ft = interfaceC1275n;
        this.f4136KU = z ? j2 : C7963C.TIME_UNSET;
        this.f4137KV = j2;
        this.f4138KW = j3;
    }

    /* renamed from: v */
    public void m4958v(long j2, long j3) {
        this.f4137KV = j2;
        this.f4138KW = j3;
    }

    @Override // com.applovin.exoplayer2.p048h.InterfaceC1275n
    /* renamed from: a */
    public void mo4943a(InterfaceC1275n.a aVar, long j2) {
        this.f4134KS = aVar;
        this.f4139ft.mo4943a(this, j2);
    }

    @Override // com.applovin.exoplayer2.p048h.InterfaceC1275n
    /* renamed from: kM */
    public void mo4953kM() throws IOException {
        this.f4139ft.mo4953kM();
    }

    @Override // com.applovin.exoplayer2.p048h.InterfaceC1275n
    /* renamed from: cj */
    public C1259ad mo4951cj() {
        return this.f4139ft.mo4951cj();
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x005e, code lost:
    
        if (r2 > r4) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x006a  */
    @Override // com.applovin.exoplayer2.p048h.InterfaceC1275n
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public long mo4942a(com.applovin.exoplayer2.p061j.InterfaceC1345d[] r13, boolean[] r14, com.applovin.exoplayer2.p048h.InterfaceC1285x[] r15, boolean[] r16, long r17) {
        /*
            r12 = this;
            r0 = r12
            r1 = r15
            int r2 = r1.length
            com.applovin.exoplayer2.h.d$a[] r2 = new com.applovin.exoplayer2.p048h.C1265d.a[r2]
            r0.f4135KT = r2
            int r2 = r1.length
            com.applovin.exoplayer2.h.x[] r9 = new com.applovin.exoplayer2.p048h.InterfaceC1285x[r2]
            r10 = 0
            r2 = 0
        Lc:
            int r3 = r1.length
            r11 = 0
            if (r2 >= r3) goto L21
            com.applovin.exoplayer2.h.d$a[] r3 = r0.f4135KT
            r4 = r1[r2]
            com.applovin.exoplayer2.h.d$a r4 = (com.applovin.exoplayer2.p048h.C1265d.a) r4
            r3[r2] = r4
            if (r4 == 0) goto L1c
            com.applovin.exoplayer2.h.x r11 = r4.f4140KX
        L1c:
            r9[r2] = r11
            int r2 = r2 + 1
            goto Lc
        L21:
            com.applovin.exoplayer2.h.n r2 = r0.f4139ft
            r3 = r13
            r4 = r14
            r5 = r9
            r6 = r16
            r7 = r17
            long r2 = r2.mo4942a(r3, r4, r5, r6, r7)
            boolean r4 = r12.m4956kP()
            if (r4 == 0) goto L43
            long r4 = r0.f4137KV
            int r6 = (r17 > r4 ? 1 : (r17 == r4 ? 0 : -1))
            if (r6 != 0) goto L43
            r6 = r13
            boolean r4 = m4939a(r4, r13)
            if (r4 == 0) goto L43
            r4 = r2
            goto L48
        L43:
            r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
        L48:
            r0.f4136KU = r4
            int r4 = (r2 > r17 ? 1 : (r2 == r17 ? 0 : -1))
            if (r4 == 0) goto L63
            long r4 = r0.f4137KV
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 < 0) goto L61
            long r4 = r0.f4138KW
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
            com.applovin.exoplayer2.p063l.C1383a.checkState(r4)
        L67:
            int r4 = r1.length
            if (r10 >= r4) goto L93
            r4 = r9[r10]
            if (r4 != 0) goto L73
            com.applovin.exoplayer2.h.d$a[] r4 = r0.f4135KT
            r4[r10] = r11
            goto L8a
        L73:
            com.applovin.exoplayer2.h.d$a[] r4 = r0.f4135KT
            r4 = r4[r10]
            if (r4 == 0) goto L7f
            com.applovin.exoplayer2.h.x r4 = r4.f4140KX
            r5 = r9[r10]
            if (r4 == r5) goto L8a
        L7f:
            com.applovin.exoplayer2.h.d$a[] r4 = r0.f4135KT
            com.applovin.exoplayer2.h.d$a r5 = new com.applovin.exoplayer2.h.d$a
            r6 = r9[r10]
            r5.<init>(r6)
            r4[r10] = r5
        L8a:
            com.applovin.exoplayer2.h.d$a[] r4 = r0.f4135KT
            r4 = r4[r10]
            r1[r10] = r4
            int r10 = r10 + 1
            goto L67
        L93:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.exoplayer2.p048h.C1265d.mo4942a(com.applovin.exoplayer2.j.d[], boolean[], com.applovin.exoplayer2.h.x[], boolean[], long):long");
    }

    @Override // com.applovin.exoplayer2.p048h.InterfaceC1275n
    /* renamed from: d */
    public void mo4952d(long j2, boolean z) {
        this.f4139ft.mo4952d(j2, z);
    }

    @Override // com.applovin.exoplayer2.p048h.InterfaceC1275n
    /* renamed from: t */
    public void mo4957t(long j2) {
        this.f4139ft.mo4957t(j2);
    }

    @Override // com.applovin.exoplayer2.p048h.InterfaceC1275n
    /* renamed from: kN */
    public long mo4954kN() {
        if (m4956kP()) {
            long j2 = this.f4136KU;
            this.f4136KU = C7963C.TIME_UNSET;
            long mo4954kN = mo4954kN();
            return mo4954kN != C7963C.TIME_UNSET ? mo4954kN : j2;
        }
        long mo4954kN2 = this.f4139ft.mo4954kN();
        if (mo4954kN2 == C7963C.TIME_UNSET) {
            return C7963C.TIME_UNSET;
        }
        boolean z = true;
        C1383a.checkState(mo4954kN2 >= this.f4137KV);
        long j3 = this.f4138KW;
        if (j3 != Long.MIN_VALUE && mo4954kN2 > j3) {
            z = false;
        }
        C1383a.checkState(z);
        return mo4954kN2;
    }

    @Override // com.applovin.exoplayer2.p048h.InterfaceC1275n
    /* renamed from: cg */
    public long mo4949cg() {
        long mo4949cg = this.f4139ft.mo4949cg();
        if (mo4949cg != Long.MIN_VALUE) {
            long j2 = this.f4138KW;
            if (j2 == Long.MIN_VALUE || mo4949cg < j2) {
                return mo4949cg;
            }
        }
        return Long.MIN_VALUE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0032, code lost:
    
        if (r0 > r7) goto L17;
     */
    @Override // com.applovin.exoplayer2.p048h.InterfaceC1275n
    /* renamed from: aQ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public long mo4946aQ(long r7) {
        /*
            r6 = this;
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r6.f4136KU = r0
            com.applovin.exoplayer2.h.d$a[] r0 = r6.f4135KT
            int r1 = r0.length
            r2 = 0
            r3 = 0
        Lc:
            if (r3 >= r1) goto L18
            r4 = r0[r3]
            if (r4 == 0) goto L15
            r4.m4961kQ()
        L15:
            int r3 = r3 + 1
            goto Lc
        L18:
            com.applovin.exoplayer2.h.n r0 = r6.f4139ft
            long r0 = r0.mo4946aQ(r7)
            int r3 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r3 == 0) goto L34
            long r7 = r6.f4137KV
            int r3 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r3 < 0) goto L35
            long r7 = r6.f4138KW
            r3 = -9223372036854775808
            int r5 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r5 == 0) goto L34
            int r3 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r3 > 0) goto L35
        L34:
            r2 = 1
        L35:
            com.applovin.exoplayer2.p063l.C1383a.checkState(r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.exoplayer2.p048h.C1265d.mo4946aQ(long):long");
    }

    @Override // com.applovin.exoplayer2.p048h.InterfaceC1275n
    /* renamed from: a */
    public long mo4941a(long j2, C0904av c0904av) {
        long j3 = this.f4137KV;
        if (j2 == j3) {
            return j3;
        }
        return this.f4139ft.mo4941a(j2, m4940b(j2, c0904av));
    }

    @Override // com.applovin.exoplayer2.p048h.InterfaceC1275n
    /* renamed from: ch */
    public long mo4950ch() {
        long mo4950ch = this.f4139ft.mo4950ch();
        if (mo4950ch != Long.MIN_VALUE) {
            long j2 = this.f4138KW;
            if (j2 == Long.MIN_VALUE || mo4950ch < j2) {
                return mo4950ch;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // com.applovin.exoplayer2.p048h.InterfaceC1275n
    /* renamed from: aR */
    public boolean mo4947aR(long j2) {
        return this.f4139ft.mo4947aR(j2);
    }

    @Override // com.applovin.exoplayer2.p048h.InterfaceC1275n
    /* renamed from: kO */
    public boolean mo4955kO() {
        return this.f4139ft.mo4955kO();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.applovin.exoplayer2.p048h.InterfaceC1275n.a
    /* renamed from: a */
    public void mo4944a(InterfaceC1275n interfaceC1275n) {
        ((InterfaceC1275n.a) C1383a.checkNotNull(this.f4134KS)).mo4944a((InterfaceC1275n) this);
    }

    @Override // com.applovin.exoplayer2.p048h.InterfaceC1286y.a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void mo4945a(InterfaceC1275n interfaceC1275n) {
        ((InterfaceC1275n.a) C1383a.checkNotNull(this.f4134KS)).mo4945a((InterfaceC1275n.a) this);
    }

    /* renamed from: kP */
    boolean m4956kP() {
        return this.f4136KU != C7963C.TIME_UNSET;
    }

    /* renamed from: b */
    private C0904av m4940b(long j2, C0904av c0904av) {
        long m5879b = C1392ai.m5879b(c0904av.f1850ho, 0L, j2 - this.f4137KV);
        long j3 = c0904av.f1851hp;
        long j4 = this.f4138KW;
        long m5879b2 = C1392ai.m5879b(j3, 0L, j4 == Long.MIN_VALUE ? Long.MAX_VALUE : j4 - j2);
        return (m5879b == c0904av.f1850ho && m5879b2 == c0904av.f1851hp) ? c0904av : new C0904av(m5879b, m5879b2);
    }

    /* renamed from: a */
    private static boolean m4939a(long j2, InterfaceC1345d[] interfaceC1345dArr) {
        if (j2 != 0) {
            for (InterfaceC1345d interfaceC1345d : interfaceC1345dArr) {
                if (interfaceC1345d != null) {
                    C1468v mo5538ng = interfaceC1345d.mo5538ng();
                    if (!C1413u.m6024j(mo5538ng.f5539dz, mo5538ng.f5536dw)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* renamed from: com.applovin.exoplayer2.h.d$a */
    private final class a implements InterfaceC1285x {

        /* renamed from: KX */
        public final InterfaceC1285x f4140KX;

        /* renamed from: KY */
        private boolean f4141KY;

        public a(InterfaceC1285x interfaceC1285x) {
            this.f4140KX = interfaceC1285x;
        }

        /* renamed from: kQ */
        public void m4961kQ() {
            this.f4141KY = false;
        }

        @Override // com.applovin.exoplayer2.p048h.InterfaceC1285x
        public boolean isReady() {
            return !C1265d.this.m4956kP() && this.f4140KX.isReady();
        }

        @Override // com.applovin.exoplayer2.p048h.InterfaceC1285x
        /* renamed from: kR */
        public void mo4962kR() throws IOException {
            this.f4140KX.mo4962kR();
        }

        @Override // com.applovin.exoplayer2.p048h.InterfaceC1285x
        /* renamed from: b */
        public int mo4960b(C1469w c1469w, C0945g c0945g, int i2) {
            if (C1265d.this.m4956kP()) {
                return -3;
            }
            if (this.f4141KY) {
                c0945g.m3256bs(4);
                return -4;
            }
            int mo4960b = this.f4140KX.mo4960b(c1469w, c0945g, i2);
            if (mo4960b == -5) {
                C1468v c1468v = (C1468v) C1383a.checkNotNull(c1469w.f5570dU);
                if (c1468v.f5523dO != 0 || c1468v.f5524dP != 0) {
                    c1469w.f5570dU = c1468v.m6649bR().m6694Q(C1265d.this.f4137KV != 0 ? 0 : c1468v.f5523dO).m6695R(C1265d.this.f4138KW == Long.MIN_VALUE ? c1468v.f5524dP : 0).m6702bT();
                }
                return -5;
            }
            if (C1265d.this.f4138KW == Long.MIN_VALUE || ((mo4960b != -4 || c0945g.f2304rJ < C1265d.this.f4138KW) && !(mo4960b == -3 && C1265d.this.mo4949cg() == Long.MIN_VALUE && !c0945g.f2303rI))) {
                return mo4960b;
            }
            c0945g.clear();
            c0945g.m3256bs(4);
            this.f4141KY = true;
            return -4;
        }

        @Override // com.applovin.exoplayer2.p048h.InterfaceC1285x
        /* renamed from: aS */
        public int mo4959aS(long j2) {
            if (C1265d.this.m4956kP()) {
                return -3;
            }
            return this.f4140KX.mo4959aS(j2);
        }
    }
}
