package com.applovin.exoplayer2.p048h;

import android.os.Looper;
import com.applovin.exoplayer2.C1468v;
import com.applovin.exoplayer2.C1469w;
import com.applovin.exoplayer2.p024c.C0945g;
import com.applovin.exoplayer2.p027d.C1068e;
import com.applovin.exoplayer2.p027d.InterfaceC1069f;
import com.applovin.exoplayer2.p027d.InterfaceC1070g;
import com.applovin.exoplayer2.p027d.InterfaceC1071h;
import com.applovin.exoplayer2.p028e.InterfaceC1194x;
import com.applovin.exoplayer2.p048h.C1284w;
import com.applovin.exoplayer2.p062k.InterfaceC1357b;
import com.applovin.exoplayer2.p062k.InterfaceC1362g;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.applovin.exoplayer2.p063l.C1413u;
import com.applovin.exoplayer2.p063l.C1417y;
import com.applovin.exoplayer2.p063l.InterfaceC1400h;
import java.io.IOException;

/* renamed from: com.applovin.exoplayer2.h.w */
/* loaded from: classes.dex */
public class C1284w implements InterfaceC1194x {

    /* renamed from: LS */
    private final InterfaceC1071h f4310LS;

    /* renamed from: MS */
    private final C1283v f4311MS;

    /* renamed from: MV */
    private c f4314MV;

    /* renamed from: MW */
    private C1468v f4315MW;

    /* renamed from: MX */
    private InterfaceC1069f f4316MX;

    /* renamed from: Nb */
    private int f4320Nb;

    /* renamed from: Nc */
    private int f4321Nc;

    /* renamed from: Nd */
    private int f4322Nd;

    /* renamed from: Ng */
    private boolean f4325Ng;

    /* renamed from: Nj */
    private boolean f4328Nj;

    /* renamed from: Nk */
    private C1468v f4329Nk;

    /* renamed from: Nl */
    private C1468v f4330Nl;

    /* renamed from: Nm */
    private int f4331Nm;

    /* renamed from: Nn */
    private boolean f4332Nn;

    /* renamed from: No */
    private boolean f4333No;

    /* renamed from: Np */
    private long f4334Np;

    /* renamed from: Nq */
    private boolean f4335Nq;

    /* renamed from: co */
    private final Looper f4336co;

    /* renamed from: fR */
    private int f4337fR;

    /* renamed from: fY */
    private final InterfaceC1070g.a f4338fY;

    /* renamed from: MT */
    private final a f4312MT = new a();

    /* renamed from: MY */
    private int f4317MY = 1000;

    /* renamed from: MZ */
    private int[] f4318MZ = new int[1000];

    /* renamed from: tS */
    private long[] f4340tS = new long[1000];

    /* renamed from: tU */
    private long[] f4341tU = new long[1000];

    /* renamed from: zJ */
    private int[] f4342zJ = new int[1000];

    /* renamed from: tR */
    private int[] f4339tR = new int[1000];

    /* renamed from: Na */
    private InterfaceC1194x.a[] f4319Na = new InterfaceC1194x.a[1000];

    /* renamed from: MU */
    private final C1257ab<b> f4313MU = new C1257ab<>(new InterfaceC1400h() { // from class: com.applovin.exoplayer2.h.w$$ExternalSyntheticLambda0
        @Override // com.applovin.exoplayer2.p063l.InterfaceC1400h
        public final void accept(Object obj) {
            C1284w.m5098a((C1284w.b) obj);
        }
    });

    /* renamed from: Gi */
    private long f4309Gi = Long.MIN_VALUE;

    /* renamed from: Ne */
    private long f4323Ne = Long.MIN_VALUE;

    /* renamed from: Nf */
    private long f4324Nf = Long.MIN_VALUE;

    /* renamed from: Ni */
    private boolean f4327Ni = true;

    /* renamed from: Nh */
    private boolean f4326Nh = true;

    /* renamed from: com.applovin.exoplayer2.h.w$c */
    public interface c {
        /* renamed from: t */
        void mo5059t(C1468v c1468v);
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1194x
    /* renamed from: a */
    public /* synthetic */ int mo4056a(InterfaceC1362g interfaceC1362g, int i2, boolean z) {
        int mo4057a;
        mo4057a = mo4057a(interfaceC1362g, i2, z, 0);
        return mo4057a;
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1194x
    /* renamed from: c */
    public /* synthetic */ void mo4060c(C1417y c1417y, int i2) {
        mo4059a(c1417y, i2, 0);
    }

    /* renamed from: a */
    public static C1284w m5096a(InterfaceC1357b interfaceC1357b, Looper looper, InterfaceC1071h interfaceC1071h, InterfaceC1070g.a aVar) {
        return new C1284w(interfaceC1357b, (Looper) C1383a.checkNotNull(looper), (InterfaceC1071h) C1383a.checkNotNull(interfaceC1071h), (InterfaceC1070g.a) C1383a.checkNotNull(aVar));
    }

    protected C1284w(InterfaceC1357b interfaceC1357b, Looper looper, InterfaceC1071h interfaceC1071h, InterfaceC1070g.a aVar) {
        this.f4336co = looper;
        this.f4310LS = interfaceC1071h;
        this.f4338fY = aVar;
        this.f4311MS = new C1283v(interfaceC1357b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ void m5098a(b bVar) {
        bVar.f4346Nr.release();
    }

    public void release() {
        m5120e(true);
        m5109lE();
    }

    /* renamed from: Y */
    public final void m5114Y() {
        m5120e(false);
    }

    /* renamed from: e */
    public void m5120e(boolean z) {
        this.f4311MS.m5083Y();
        this.f4337fR = 0;
        this.f4320Nb = 0;
        this.f4321Nc = 0;
        this.f4322Nd = 0;
        this.f4326Nh = true;
        this.f4309Gi = Long.MIN_VALUE;
        this.f4323Ne = Long.MIN_VALUE;
        this.f4324Nf = Long.MIN_VALUE;
        this.f4325Ng = false;
        this.f4313MU.clear();
        if (z) {
            this.f4329Nk = null;
            this.f4330Nl = null;
            this.f4327Ni = true;
        }
    }

    /* renamed from: ba */
    public final void m5118ba(long j2) {
        this.f4309Gi = j2;
    }

    /* renamed from: lw */
    public final int m5128lw() {
        return this.f4320Nb + this.f4337fR;
    }

    /* renamed from: lx */
    public void m5129lx() {
        m5126lC();
        m5109lE();
    }

    /* renamed from: kR */
    public void m5123kR() throws IOException {
        InterfaceC1069f interfaceC1069f = this.f4316MX;
        if (interfaceC1069f != null && interfaceC1069f.mo3669P() == 1) {
            throw ((InterfaceC1069f.a) C1383a.checkNotNull(this.f4316MX.mo3677ht()));
        }
    }

    /* renamed from: ly */
    public final int m5130ly() {
        return this.f4320Nb + this.f4322Nd;
    }

    /* renamed from: lz */
    public final synchronized C1468v m5131lz() {
        return this.f4327Ni ? null : this.f4330Nl;
    }

    /* renamed from: lj */
    public final synchronized long m5127lj() {
        return this.f4324Nf;
    }

    /* renamed from: lA */
    public final synchronized long m5124lA() {
        return Math.max(this.f4323Ne, m5106dT(this.f4322Nd));
    }

    /* renamed from: lB */
    public final synchronized boolean m5125lB() {
        return this.f4325Ng;
    }

    /* renamed from: Q */
    public synchronized boolean m5113Q(boolean z) {
        C1468v c1468v;
        boolean z2 = true;
        if (!m5110lF()) {
            if (!z && !this.f4325Ng && ((c1468v = this.f4330Nl) == null || c1468v == this.f4315MW)) {
                z2 = false;
            }
            return z2;
        }
        if (this.f4313MU.get(m5130ly()).f4347dU != this.f4315MW) {
            return true;
        }
        return m5104dR(m5107dU(this.f4322Nd));
    }

    /* renamed from: a */
    public int m5115a(C1469w c1469w, C0945g c0945g, int i2, boolean z) {
        int m5095a = m5095a(c1469w, c0945g, (i2 & 2) != 0, z, this.f4312MT);
        if (m5095a == -4 && !c0945g.m3261gY()) {
            boolean z2 = (i2 & 1) != 0;
            if ((i2 & 4) == 0) {
                if (z2) {
                    this.f4311MS.m5087b(c0945g, this.f4312MT);
                } else {
                    this.f4311MS.m5085a(c0945g, this.f4312MT);
                }
            }
            if (!z2) {
                this.f4322Nd++;
            }
        }
        return m5095a;
    }

    /* renamed from: e */
    public final synchronized boolean m5121e(long j2, boolean z) {
        m5111lt();
        int m5107dU = m5107dU(this.f4322Nd);
        if (m5110lF() && j2 >= this.f4341tU[m5107dU] && (j2 <= this.f4324Nf || z)) {
            int m5094a = m5094a(m5107dU, this.f4337fR - this.f4322Nd, j2, true);
            if (m5094a == -1) {
                return false;
            }
            this.f4309Gi = j2;
            this.f4322Nd += m5094a;
            return true;
        }
        return false;
    }

    /* renamed from: f */
    public final synchronized int m5122f(long j2, boolean z) {
        int m5107dU = m5107dU(this.f4322Nd);
        if (m5110lF() && j2 >= this.f4341tU[m5107dU]) {
            if (j2 > this.f4324Nf && z) {
                return this.f4337fR - this.f4322Nd;
            }
            int m5094a = m5094a(m5107dU, this.f4337fR - this.f4322Nd, j2, true);
            if (m5094a == -1) {
                return 0;
            }
            return m5094a;
        }
        return 0;
    }

    /* renamed from: dP */
    public final synchronized void m5119dP(int i2) {
        boolean z;
        if (i2 >= 0) {
            try {
                if (this.f4322Nd + i2 <= this.f4337fR) {
                    z = true;
                    C1383a.checkArgument(z);
                    this.f4322Nd += i2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        z = false;
        C1383a.checkArgument(z);
        this.f4322Nd += i2;
    }

    /* renamed from: b */
    public final void m5117b(long j2, boolean z, boolean z2) {
        this.f4311MS.m5086aY(m5102c(j2, z, z2));
    }

    /* renamed from: lC */
    public final void m5126lC() {
        this.f4311MS.m5086aY(m5108lD());
    }

    /* renamed from: a */
    public final void m5116a(c cVar) {
        this.f4314MV = cVar;
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1194x
    /* renamed from: j */
    public final void mo4061j(C1468v c1468v) {
        C1468v m5132u = m5132u(c1468v);
        this.f4328Nj = false;
        this.f4329Nk = c1468v;
        boolean m5112v = m5112v(m5132u);
        c cVar = this.f4314MV;
        if (cVar == null || !m5112v) {
            return;
        }
        cVar.mo5059t(m5132u);
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1194x
    /* renamed from: a */
    public final int mo4057a(InterfaceC1362g interfaceC1362g, int i2, boolean z, int i3) throws IOException {
        return this.f4311MS.m5084a(interfaceC1362g, i2, z);
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1194x
    /* renamed from: a */
    public final void mo4059a(C1417y c1417y, int i2, int i3) {
        this.f4311MS.m5088c(c1417y, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0056  */
    @Override // com.applovin.exoplayer2.p028e.InterfaceC1194x
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void mo4058a(long r12, int r14, int r15, int r16, com.applovin.exoplayer2.p028e.InterfaceC1194x.a r17) {
        /*
            r11 = this;
            r8 = r11
            boolean r0 = r8.f4328Nj
            if (r0 == 0) goto L10
            com.applovin.exoplayer2.v r0 = r8.f4329Nk
            java.lang.Object r0 = com.applovin.exoplayer2.p063l.C1383a.m5792N(r0)
            com.applovin.exoplayer2.v r0 = (com.applovin.exoplayer2.C1468v) r0
            r11.mo4061j(r0)
        L10:
            r0 = r14 & 1
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L18
            r3 = 1
            goto L19
        L18:
            r3 = 0
        L19:
            boolean r4 = r8.f4326Nh
            if (r4 == 0) goto L22
            if (r3 != 0) goto L20
            return
        L20:
            r8.f4326Nh = r1
        L22:
            long r4 = r8.f4334Np
            long r4 = r4 + r12
            boolean r6 = r8.f4332Nn
            if (r6 == 0) goto L51
            long r6 = r8.f4309Gi
            int r9 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r9 >= 0) goto L30
            return
        L30:
            if (r0 != 0) goto L51
            boolean r0 = r8.f4333No
            if (r0 != 0) goto L4d
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r6 = "Overriding unexpected non-sync sample for format: "
            r0.<init>(r6)
            com.applovin.exoplayer2.v r6 = r8.f4330Nl
            r0.append(r6)
            java.lang.String r0 = r0.toString()
            java.lang.String r6 = "SampleQueue"
            com.applovin.exoplayer2.p063l.C1409q.m6001h(r6, r0)
            r8.f4333No = r2
        L4d:
            r0 = r14 | 1
            r6 = r0
            goto L52
        L51:
            r6 = r14
        L52:
            boolean r0 = r8.f4335Nq
            if (r0 == 0) goto L63
            if (r3 == 0) goto L62
            boolean r0 = r11.m5100bb(r4)
            if (r0 != 0) goto L5f
            goto L62
        L5f:
            r8.f4335Nq = r1
            goto L63
        L62:
            return
        L63:
            com.applovin.exoplayer2.h.v r0 = r8.f4311MS
            long r0 = r0.m5090lu()
            r7 = r15
            long r2 = (long) r7
            long r0 = r0 - r2
            r2 = r16
            long r2 = (long) r2
            long r9 = r0 - r2
            r0 = r11
            r1 = r4
            r3 = r6
            r4 = r9
            r6 = r15
            r7 = r17
            r0.m5097a(r1, r3, r4, r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.exoplayer2.p048h.C1284w.mo4058a(long, int, int, int, com.applovin.exoplayer2.e.x$a):void");
    }

    /* renamed from: u */
    protected C1468v m5132u(C1468v c1468v) {
        return (this.f4334Np == 0 || c1468v.f5512dD == Long.MAX_VALUE) ? c1468v : c1468v.m6649bR().m6712p(c1468v.f5512dD + this.f4334Np).m6702bT();
    }

    /* renamed from: lt */
    private synchronized void m5111lt() {
        this.f4322Nd = 0;
        this.f4311MS.m5089lt();
    }

    /* renamed from: a */
    private synchronized int m5095a(C1469w c1469w, C0945g c0945g, boolean z, boolean z2, a aVar) {
        c0945g.f2303rI = false;
        if (!m5110lF()) {
            if (!z2 && !this.f4325Ng) {
                C1468v c1468v = this.f4330Nl;
                if (c1468v == null || (!z && c1468v == this.f4315MW)) {
                    return -3;
                }
                m5099a((C1468v) C1383a.checkNotNull(c1468v), c1469w);
                return -5;
            }
            c0945g.m3256bs(4);
            return -4;
        }
        C1468v c1468v2 = this.f4313MU.get(m5130ly()).f4347dU;
        if (!z && c1468v2 == this.f4315MW) {
            int m5107dU = m5107dU(this.f4322Nd);
            if (!m5104dR(m5107dU)) {
                c0945g.f2303rI = true;
                return -3;
            }
            c0945g.m3256bs(this.f4342zJ[m5107dU]);
            c0945g.f2304rJ = this.f4341tU[m5107dU];
            if (c0945g.f2304rJ < this.f4309Gi) {
                c0945g.m3257bt(Integer.MIN_VALUE);
            }
            aVar.f4343oW = this.f4339tR[m5107dU];
            aVar.f4345zr = this.f4340tS[m5107dU];
            aVar.f4344xZ = this.f4319Na[m5107dU];
            return -4;
        }
        m5099a(c1468v2, c1469w);
        return -5;
    }

    /* renamed from: v */
    private synchronized boolean m5112v(C1468v c1468v) {
        this.f4327Ni = false;
        if (C1392ai.m5926r(c1468v, this.f4330Nl)) {
            return false;
        }
        if (!this.f4313MU.isEmpty() && this.f4313MU.m4921lK().f4347dU.equals(c1468v)) {
            this.f4330Nl = this.f4313MU.m4921lK().f4347dU;
        } else {
            this.f4330Nl = c1468v;
        }
        this.f4332Nn = C1413u.m6024j(this.f4330Nl.f5539dz, this.f4330Nl.f5536dw);
        this.f4333No = false;
        return true;
    }

    /* renamed from: c */
    private synchronized long m5102c(long j2, boolean z, boolean z2) {
        int i2;
        int i3 = this.f4337fR;
        if (i3 != 0) {
            long[] jArr = this.f4341tU;
            int i4 = this.f4321Nc;
            if (j2 >= jArr[i4]) {
                if (z2 && (i2 = this.f4322Nd) != i3) {
                    i3 = i2 + 1;
                }
                int m5094a = m5094a(i4, i3, j2, z);
                if (m5094a == -1) {
                    return -1L;
                }
                return m5105dS(m5094a);
            }
        }
        return -1L;
    }

    /* renamed from: lD */
    private synchronized long m5108lD() {
        int i2 = this.f4337fR;
        if (i2 == 0) {
            return -1L;
        }
        return m5105dS(i2);
    }

    /* renamed from: lE */
    private void m5109lE() {
        InterfaceC1069f interfaceC1069f = this.f4316MX;
        if (interfaceC1069f != null) {
            interfaceC1069f.mo3672b(this.f4338fY);
            this.f4316MX = null;
            this.f4315MW = null;
        }
    }

    /* renamed from: a */
    private synchronized void m5097a(long j2, int i2, long j3, int i3, InterfaceC1194x.a aVar) {
        InterfaceC1071h.a aVar2;
        int i4 = this.f4337fR;
        if (i4 > 0) {
            int m5107dU = m5107dU(i4 - 1);
            C1383a.checkArgument(this.f4340tS[m5107dU] + ((long) this.f4339tR[m5107dU]) <= j3);
        }
        this.f4325Ng = (536870912 & i2) != 0;
        this.f4324Nf = Math.max(this.f4324Nf, j2);
        int m5107dU2 = m5107dU(this.f4337fR);
        this.f4341tU[m5107dU2] = j2;
        this.f4340tS[m5107dU2] = j3;
        this.f4339tR[m5107dU2] = i3;
        this.f4342zJ[m5107dU2] = i2;
        this.f4319Na[m5107dU2] = aVar;
        this.f4318MZ[m5107dU2] = this.f4331Nm;
        if (this.f4313MU.isEmpty() || !this.f4313MU.m4921lK().f4347dU.equals(this.f4330Nl)) {
            InterfaceC1071h interfaceC1071h = this.f4310LS;
            if (interfaceC1071h != null) {
                aVar2 = interfaceC1071h.mo3716a((Looper) C1383a.checkNotNull(this.f4336co), this.f4338fY, this.f4330Nl);
            } else {
                aVar2 = InterfaceC1071h.a.f2699tk;
            }
            this.f4313MU.m4918b(m5128lw(), new b((C1468v) C1383a.checkNotNull(this.f4330Nl), aVar2));
        }
        int i5 = this.f4337fR + 1;
        this.f4337fR = i5;
        int i6 = this.f4317MY;
        if (i5 == i6) {
            int i7 = i6 + 1000;
            int[] iArr = new int[i7];
            long[] jArr = new long[i7];
            long[] jArr2 = new long[i7];
            int[] iArr2 = new int[i7];
            int[] iArr3 = new int[i7];
            InterfaceC1194x.a[] aVarArr = new InterfaceC1194x.a[i7];
            int i8 = this.f4321Nc;
            int i9 = i6 - i8;
            System.arraycopy(this.f4340tS, i8, jArr, 0, i9);
            System.arraycopy(this.f4341tU, this.f4321Nc, jArr2, 0, i9);
            System.arraycopy(this.f4342zJ, this.f4321Nc, iArr2, 0, i9);
            System.arraycopy(this.f4339tR, this.f4321Nc, iArr3, 0, i9);
            System.arraycopy(this.f4319Na, this.f4321Nc, aVarArr, 0, i9);
            System.arraycopy(this.f4318MZ, this.f4321Nc, iArr, 0, i9);
            int i10 = this.f4321Nc;
            System.arraycopy(this.f4340tS, 0, jArr, i9, i10);
            System.arraycopy(this.f4341tU, 0, jArr2, i9, i10);
            System.arraycopy(this.f4342zJ, 0, iArr2, i9, i10);
            System.arraycopy(this.f4339tR, 0, iArr3, i9, i10);
            System.arraycopy(this.f4319Na, 0, aVarArr, i9, i10);
            System.arraycopy(this.f4318MZ, 0, iArr, i9, i10);
            this.f4340tS = jArr;
            this.f4341tU = jArr2;
            this.f4342zJ = iArr2;
            this.f4339tR = iArr3;
            this.f4319Na = aVarArr;
            this.f4318MZ = iArr;
            this.f4321Nc = 0;
            this.f4317MY = i7;
        }
    }

    /* renamed from: bb */
    private synchronized boolean m5100bb(long j2) {
        if (this.f4337fR == 0) {
            return j2 > this.f4323Ne;
        }
        if (m5124lA() >= j2) {
            return false;
        }
        m5103dQ(this.f4320Nb + m5101bc(j2));
        return true;
    }

    /* renamed from: dQ */
    private long m5103dQ(int i2) {
        int m5128lw = m5128lw() - i2;
        boolean z = false;
        C1383a.checkArgument(m5128lw >= 0 && m5128lw <= this.f4337fR - this.f4322Nd);
        int i3 = this.f4337fR - m5128lw;
        this.f4337fR = i3;
        this.f4324Nf = Math.max(this.f4323Ne, m5106dT(i3));
        if (m5128lw == 0 && this.f4325Ng) {
            z = true;
        }
        this.f4325Ng = z;
        this.f4313MU.m4920dY(i2);
        int i4 = this.f4337fR;
        if (i4 == 0) {
            return 0L;
        }
        return this.f4340tS[m5107dU(i4 - 1)] + this.f4339tR[r9];
    }

    /* renamed from: lF */
    private boolean m5110lF() {
        return this.f4322Nd != this.f4337fR;
    }

    /* renamed from: a */
    private void m5099a(C1468v c1468v, C1469w c1469w) {
        C1468v c1468v2 = this.f4315MW;
        boolean z = c1468v2 == null;
        C1068e c1068e = z ? null : c1468v2.f5511dC;
        this.f4315MW = c1468v;
        C1068e c1068e2 = c1468v.f5511dC;
        InterfaceC1071h interfaceC1071h = this.f4310LS;
        c1469w.f5570dU = interfaceC1071h != null ? c1468v.m6647B(interfaceC1071h.mo3720g(c1468v)) : c1468v;
        c1469w.f5569dT = this.f4316MX;
        if (this.f4310LS == null) {
            return;
        }
        if (z || !C1392ai.m5926r(c1068e, c1068e2)) {
            InterfaceC1069f interfaceC1069f = this.f4316MX;
            InterfaceC1069f mo3719b = this.f4310LS.mo3719b((Looper) C1383a.checkNotNull(this.f4336co), this.f4338fY, c1468v);
            this.f4316MX = mo3719b;
            c1469w.f5569dT = mo3719b;
            if (interfaceC1069f != null) {
                interfaceC1069f.mo3672b(this.f4338fY);
            }
        }
    }

    /* renamed from: dR */
    private boolean m5104dR(int i2) {
        InterfaceC1069f interfaceC1069f = this.f4316MX;
        return interfaceC1069f == null || interfaceC1069f.mo3669P() == 4 || ((this.f4342zJ[i2] & 1073741824) == 0 && this.f4316MX.mo3676hs());
    }

    /* renamed from: a */
    private int m5094a(int i2, int i3, long j2, boolean z) {
        int i4 = -1;
        for (int i5 = 0; i5 < i3; i5++) {
            long j3 = this.f4341tU[i2];
            if (j3 > j2) {
                return i4;
            }
            if (!z || (this.f4342zJ[i2] & 1) != 0) {
                if (j3 == j2) {
                    return i5;
                }
                i4 = i5;
            }
            i2++;
            if (i2 == this.f4317MY) {
                i2 = 0;
            }
        }
        return i4;
    }

    /* renamed from: bc */
    private int m5101bc(long j2) {
        int i2 = this.f4337fR;
        int m5107dU = m5107dU(i2 - 1);
        while (i2 > this.f4322Nd && this.f4341tU[m5107dU] >= j2) {
            i2--;
            m5107dU--;
            if (m5107dU == -1) {
                m5107dU = this.f4317MY - 1;
            }
        }
        return i2;
    }

    /* renamed from: dS */
    private long m5105dS(int i2) {
        this.f4323Ne = Math.max(this.f4323Ne, m5106dT(i2));
        this.f4337fR -= i2;
        int i3 = this.f4320Nb + i2;
        this.f4320Nb = i3;
        int i4 = this.f4321Nc + i2;
        this.f4321Nc = i4;
        int i5 = this.f4317MY;
        if (i4 >= i5) {
            this.f4321Nc = i4 - i5;
        }
        int i6 = this.f4322Nd - i2;
        this.f4322Nd = i6;
        if (i6 < 0) {
            this.f4322Nd = 0;
        }
        this.f4313MU.m4919dX(i3);
        if (this.f4337fR == 0) {
            int i7 = this.f4321Nc;
            if (i7 == 0) {
                i7 = this.f4317MY;
            }
            return this.f4340tS[i7 - 1] + this.f4339tR[r6];
        }
        return this.f4340tS[this.f4321Nc];
    }

    /* renamed from: dT */
    private long m5106dT(int i2) {
        long j2 = Long.MIN_VALUE;
        if (i2 == 0) {
            return Long.MIN_VALUE;
        }
        int m5107dU = m5107dU(i2 - 1);
        for (int i3 = 0; i3 < i2; i3++) {
            j2 = Math.max(j2, this.f4341tU[m5107dU]);
            if ((this.f4342zJ[m5107dU] & 1) != 0) {
                break;
            }
            m5107dU--;
            if (m5107dU == -1) {
                m5107dU = this.f4317MY - 1;
            }
        }
        return j2;
    }

    /* renamed from: dU */
    private int m5107dU(int i2) {
        int i3 = this.f4321Nc + i2;
        int i4 = this.f4317MY;
        return i3 < i4 ? i3 : i3 - i4;
    }

    /* renamed from: com.applovin.exoplayer2.h.w$a */
    static final class a {

        /* renamed from: oW */
        public int f4343oW;

        /* renamed from: xZ */
        public InterfaceC1194x.a f4344xZ;

        /* renamed from: zr */
        public long f4345zr;

        a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.applovin.exoplayer2.h.w$b */
    static final class b {

        /* renamed from: Nr */
        public final InterfaceC1071h.a f4346Nr;

        /* renamed from: dU */
        public final C1468v f4347dU;

        private b(C1468v c1468v, InterfaceC1071h.a aVar) {
            this.f4347dU = c1468v;
            this.f4346Nr = aVar;
        }
    }
}
