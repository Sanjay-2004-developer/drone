package com.applovin.exoplayer2.h;

import android.os.Looper;
import com.applovin.exoplayer2.d.f;
import com.applovin.exoplayer2.d.g;
import com.applovin.exoplayer2.d.h;
import com.applovin.exoplayer2.e.x;
import com.applovin.exoplayer2.h.w;
import com.applovin.exoplayer2.l.ai;
import java.io.IOException;

/* loaded from: classes.dex */
public class w implements com.applovin.exoplayer2.e.x {
    private final com.applovin.exoplayer2.d.h LS;
    private final v MS;
    private c MV;
    private com.applovin.exoplayer2.v MW;
    private com.applovin.exoplayer2.d.f MX;
    private int Nb;
    private int Nc;
    private int Nd;
    private boolean Ng;
    private boolean Nj;
    private com.applovin.exoplayer2.v Nk;
    private com.applovin.exoplayer2.v Nl;
    private int Nm;
    private boolean Nn;
    private boolean No;
    private long Np;
    private boolean Nq;
    private final Looper co;
    private int fR;
    private final g.a fY;
    private final a MT = new a();
    private int MY = 1000;
    private int[] MZ = new int[1000];
    private long[] tS = new long[1000];
    private long[] tU = new long[1000];
    private int[] zJ = new int[1000];
    private int[] tR = new int[1000];
    private x.a[] Na = new x.a[1000];
    private final ab<b> MU = new ab<>(new com.applovin.exoplayer2.l.h() { // from class: com.applovin.exoplayer2.h.w$$ExternalSyntheticLambda0
        @Override // com.applovin.exoplayer2.l.h
        public final void accept(Object obj) {
            w.a((w.b) obj);
        }
    });
    private long Gi = Long.MIN_VALUE;
    private long Ne = Long.MIN_VALUE;
    private long Nf = Long.MIN_VALUE;
    private boolean Ni = true;
    private boolean Nh = true;

    public interface c {
        void t(com.applovin.exoplayer2.v vVar);
    }

    @Override // com.applovin.exoplayer2.e.x
    public /* synthetic */ int a(com.applovin.exoplayer2.k.g gVar, int i2, boolean z) {
        int a2;
        a2 = a(gVar, i2, z, 0);
        return a2;
    }

    @Override // com.applovin.exoplayer2.e.x
    public /* synthetic */ void c(com.applovin.exoplayer2.l.y yVar, int i2) {
        a(yVar, i2, 0);
    }

    public static w a(com.applovin.exoplayer2.k.b bVar, Looper looper, com.applovin.exoplayer2.d.h hVar, g.a aVar) {
        return new w(bVar, (Looper) com.applovin.exoplayer2.l.a.checkNotNull(looper), (com.applovin.exoplayer2.d.h) com.applovin.exoplayer2.l.a.checkNotNull(hVar), (g.a) com.applovin.exoplayer2.l.a.checkNotNull(aVar));
    }

    protected w(com.applovin.exoplayer2.k.b bVar, Looper looper, com.applovin.exoplayer2.d.h hVar, g.a aVar) {
        this.co = looper;
        this.LS = hVar;
        this.fY = aVar;
        this.MS = new v(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(b bVar) {
        bVar.Nr.release();
    }

    public void release() {
        e(true);
        lE();
    }

    public final void Y() {
        e(false);
    }

    public void e(boolean z) {
        this.MS.Y();
        this.fR = 0;
        this.Nb = 0;
        this.Nc = 0;
        this.Nd = 0;
        this.Nh = true;
        this.Gi = Long.MIN_VALUE;
        this.Ne = Long.MIN_VALUE;
        this.Nf = Long.MIN_VALUE;
        this.Ng = false;
        this.MU.clear();
        if (z) {
            this.Nk = null;
            this.Nl = null;
            this.Ni = true;
        }
    }

    public final void ba(long j2) {
        this.Gi = j2;
    }

    public final int lw() {
        return this.Nb + this.fR;
    }

    public void lx() {
        lC();
        lE();
    }

    public void kR() throws IOException {
        com.applovin.exoplayer2.d.f fVar = this.MX;
        if (fVar != null && fVar.P() == 1) {
            throw ((f.a) com.applovin.exoplayer2.l.a.checkNotNull(this.MX.ht()));
        }
    }

    public final int ly() {
        return this.Nb + this.Nd;
    }

    public final synchronized com.applovin.exoplayer2.v lz() {
        return this.Ni ? null : this.Nl;
    }

    public final synchronized long lj() {
        return this.Nf;
    }

    public final synchronized long lA() {
        return Math.max(this.Ne, dT(this.Nd));
    }

    public final synchronized boolean lB() {
        return this.Ng;
    }

    public synchronized boolean Q(boolean z) {
        com.applovin.exoplayer2.v vVar;
        boolean z2 = true;
        if (!lF()) {
            if (!z && !this.Ng && ((vVar = this.Nl) == null || vVar == this.MW)) {
                z2 = false;
            }
            return z2;
        }
        if (this.MU.get(ly()).dU != this.MW) {
            return true;
        }
        return dR(dU(this.Nd));
    }

    public int a(com.applovin.exoplayer2.w wVar, com.applovin.exoplayer2.c.g gVar, int i2, boolean z) {
        int a2 = a(wVar, gVar, (i2 & 2) != 0, z, this.MT);
        if (a2 == -4 && !gVar.gY()) {
            boolean z2 = (i2 & 1) != 0;
            if ((i2 & 4) == 0) {
                if (z2) {
                    this.MS.b(gVar, this.MT);
                } else {
                    this.MS.a(gVar, this.MT);
                }
            }
            if (!z2) {
                this.Nd++;
            }
        }
        return a2;
    }

    public final synchronized boolean e(long j2, boolean z) {
        lt();
        int dU = dU(this.Nd);
        if (lF() && j2 >= this.tU[dU] && (j2 <= this.Nf || z)) {
            int a2 = a(dU, this.fR - this.Nd, j2, true);
            if (a2 == -1) {
                return false;
            }
            this.Gi = j2;
            this.Nd += a2;
            return true;
        }
        return false;
    }

    public final synchronized int f(long j2, boolean z) {
        int dU = dU(this.Nd);
        if (lF() && j2 >= this.tU[dU]) {
            if (j2 > this.Nf && z) {
                return this.fR - this.Nd;
            }
            int a2 = a(dU, this.fR - this.Nd, j2, true);
            if (a2 == -1) {
                return 0;
            }
            return a2;
        }
        return 0;
    }

    public final synchronized void dP(int i2) {
        boolean z;
        if (i2 >= 0) {
            try {
                if (this.Nd + i2 <= this.fR) {
                    z = true;
                    com.applovin.exoplayer2.l.a.checkArgument(z);
                    this.Nd += i2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        z = false;
        com.applovin.exoplayer2.l.a.checkArgument(z);
        this.Nd += i2;
    }

    public final void b(long j2, boolean z, boolean z2) {
        this.MS.aY(c(j2, z, z2));
    }

    public final void lC() {
        this.MS.aY(lD());
    }

    public final void a(c cVar) {
        this.MV = cVar;
    }

    @Override // com.applovin.exoplayer2.e.x
    public final void j(com.applovin.exoplayer2.v vVar) {
        com.applovin.exoplayer2.v u = u(vVar);
        this.Nj = false;
        this.Nk = vVar;
        boolean v = v(u);
        c cVar = this.MV;
        if (cVar == null || !v) {
            return;
        }
        cVar.t(u);
    }

    @Override // com.applovin.exoplayer2.e.x
    public final int a(com.applovin.exoplayer2.k.g gVar, int i2, boolean z, int i3) throws IOException {
        return this.MS.a(gVar, i2, z);
    }

    @Override // com.applovin.exoplayer2.e.x
    public final void a(com.applovin.exoplayer2.l.y yVar, int i2, int i3) {
        this.MS.c(yVar, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0056  */
    @Override // com.applovin.exoplayer2.e.x
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(long r12, int r14, int r15, int r16, com.applovin.exoplayer2.e.x.a r17) {
        /*
            r11 = this;
            r8 = r11
            boolean r0 = r8.Nj
            if (r0 == 0) goto L10
            com.applovin.exoplayer2.v r0 = r8.Nk
            java.lang.Object r0 = com.applovin.exoplayer2.l.a.N(r0)
            com.applovin.exoplayer2.v r0 = (com.applovin.exoplayer2.v) r0
            r11.j(r0)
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
            boolean r4 = r8.Nh
            if (r4 == 0) goto L22
            if (r3 != 0) goto L20
            return
        L20:
            r8.Nh = r1
        L22:
            long r4 = r8.Np
            long r4 = r4 + r12
            boolean r6 = r8.Nn
            if (r6 == 0) goto L51
            long r6 = r8.Gi
            int r9 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r9 >= 0) goto L30
            return
        L30:
            if (r0 != 0) goto L51
            boolean r0 = r8.No
            if (r0 != 0) goto L4d
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r6 = "Overriding unexpected non-sync sample for format: "
            r0.<init>(r6)
            com.applovin.exoplayer2.v r6 = r8.Nl
            r0.append(r6)
            java.lang.String r0 = r0.toString()
            java.lang.String r6 = "SampleQueue"
            com.applovin.exoplayer2.l.q.h(r6, r0)
            r8.No = r2
        L4d:
            r0 = r14 | 1
            r6 = r0
            goto L52
        L51:
            r6 = r14
        L52:
            boolean r0 = r8.Nq
            if (r0 == 0) goto L63
            if (r3 == 0) goto L62
            boolean r0 = r11.bb(r4)
            if (r0 != 0) goto L5f
            goto L62
        L5f:
            r8.Nq = r1
            goto L63
        L62:
            return
        L63:
            com.applovin.exoplayer2.h.v r0 = r8.MS
            long r0 = r0.lu()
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
            r0.a(r1, r3, r4, r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.exoplayer2.h.w.a(long, int, int, int, com.applovin.exoplayer2.e.x$a):void");
    }

    protected com.applovin.exoplayer2.v u(com.applovin.exoplayer2.v vVar) {
        return (this.Np == 0 || vVar.dD == Long.MAX_VALUE) ? vVar : vVar.bR().p(vVar.dD + this.Np).bT();
    }

    private synchronized void lt() {
        this.Nd = 0;
        this.MS.lt();
    }

    private synchronized int a(com.applovin.exoplayer2.w wVar, com.applovin.exoplayer2.c.g gVar, boolean z, boolean z2, a aVar) {
        gVar.rI = false;
        if (!lF()) {
            if (!z2 && !this.Ng) {
                com.applovin.exoplayer2.v vVar = this.Nl;
                if (vVar == null || (!z && vVar == this.MW)) {
                    return -3;
                }
                a((com.applovin.exoplayer2.v) com.applovin.exoplayer2.l.a.checkNotNull(vVar), wVar);
                return -5;
            }
            gVar.bs(4);
            return -4;
        }
        com.applovin.exoplayer2.v vVar2 = this.MU.get(ly()).dU;
        if (!z && vVar2 == this.MW) {
            int dU = dU(this.Nd);
            if (!dR(dU)) {
                gVar.rI = true;
                return -3;
            }
            gVar.bs(this.zJ[dU]);
            gVar.rJ = this.tU[dU];
            if (gVar.rJ < this.Gi) {
                gVar.bt(Integer.MIN_VALUE);
            }
            aVar.oW = this.tR[dU];
            aVar.zr = this.tS[dU];
            aVar.xZ = this.Na[dU];
            return -4;
        }
        a(vVar2, wVar);
        return -5;
    }

    private synchronized boolean v(com.applovin.exoplayer2.v vVar) {
        this.Ni = false;
        if (ai.r(vVar, this.Nl)) {
            return false;
        }
        if (!this.MU.isEmpty() && this.MU.lK().dU.equals(vVar)) {
            this.Nl = this.MU.lK().dU;
        } else {
            this.Nl = vVar;
        }
        this.Nn = com.applovin.exoplayer2.l.u.j(this.Nl.dz, this.Nl.dw);
        this.No = false;
        return true;
    }

    private synchronized long c(long j2, boolean z, boolean z2) {
        int i2;
        int i3 = this.fR;
        if (i3 != 0) {
            long[] jArr = this.tU;
            int i4 = this.Nc;
            if (j2 >= jArr[i4]) {
                if (z2 && (i2 = this.Nd) != i3) {
                    i3 = i2 + 1;
                }
                int a2 = a(i4, i3, j2, z);
                if (a2 == -1) {
                    return -1L;
                }
                return dS(a2);
            }
        }
        return -1L;
    }

    private synchronized long lD() {
        int i2 = this.fR;
        if (i2 == 0) {
            return -1L;
        }
        return dS(i2);
    }

    private void lE() {
        com.applovin.exoplayer2.d.f fVar = this.MX;
        if (fVar != null) {
            fVar.b(this.fY);
            this.MX = null;
            this.MW = null;
        }
    }

    private synchronized void a(long j2, int i2, long j3, int i3, x.a aVar) {
        h.a aVar2;
        int i4 = this.fR;
        if (i4 > 0) {
            int dU = dU(i4 - 1);
            com.applovin.exoplayer2.l.a.checkArgument(this.tS[dU] + ((long) this.tR[dU]) <= j3);
        }
        this.Ng = (536870912 & i2) != 0;
        this.Nf = Math.max(this.Nf, j2);
        int dU2 = dU(this.fR);
        this.tU[dU2] = j2;
        this.tS[dU2] = j3;
        this.tR[dU2] = i3;
        this.zJ[dU2] = i2;
        this.Na[dU2] = aVar;
        this.MZ[dU2] = this.Nm;
        if (this.MU.isEmpty() || !this.MU.lK().dU.equals(this.Nl)) {
            com.applovin.exoplayer2.d.h hVar = this.LS;
            if (hVar != null) {
                aVar2 = hVar.a((Looper) com.applovin.exoplayer2.l.a.checkNotNull(this.co), this.fY, this.Nl);
            } else {
                aVar2 = h.a.tk;
            }
            this.MU.b(lw(), new b((com.applovin.exoplayer2.v) com.applovin.exoplayer2.l.a.checkNotNull(this.Nl), aVar2));
        }
        int i5 = this.fR + 1;
        this.fR = i5;
        int i6 = this.MY;
        if (i5 == i6) {
            int i7 = i6 + 1000;
            int[] iArr = new int[i7];
            long[] jArr = new long[i7];
            long[] jArr2 = new long[i7];
            int[] iArr2 = new int[i7];
            int[] iArr3 = new int[i7];
            x.a[] aVarArr = new x.a[i7];
            int i8 = this.Nc;
            int i9 = i6 - i8;
            System.arraycopy(this.tS, i8, jArr, 0, i9);
            System.arraycopy(this.tU, this.Nc, jArr2, 0, i9);
            System.arraycopy(this.zJ, this.Nc, iArr2, 0, i9);
            System.arraycopy(this.tR, this.Nc, iArr3, 0, i9);
            System.arraycopy(this.Na, this.Nc, aVarArr, 0, i9);
            System.arraycopy(this.MZ, this.Nc, iArr, 0, i9);
            int i10 = this.Nc;
            System.arraycopy(this.tS, 0, jArr, i9, i10);
            System.arraycopy(this.tU, 0, jArr2, i9, i10);
            System.arraycopy(this.zJ, 0, iArr2, i9, i10);
            System.arraycopy(this.tR, 0, iArr3, i9, i10);
            System.arraycopy(this.Na, 0, aVarArr, i9, i10);
            System.arraycopy(this.MZ, 0, iArr, i9, i10);
            this.tS = jArr;
            this.tU = jArr2;
            this.zJ = iArr2;
            this.tR = iArr3;
            this.Na = aVarArr;
            this.MZ = iArr;
            this.Nc = 0;
            this.MY = i7;
        }
    }

    private synchronized boolean bb(long j2) {
        if (this.fR == 0) {
            return j2 > this.Ne;
        }
        if (lA() >= j2) {
            return false;
        }
        dQ(this.Nb + bc(j2));
        return true;
    }

    private long dQ(int i2) {
        int lw = lw() - i2;
        boolean z = false;
        com.applovin.exoplayer2.l.a.checkArgument(lw >= 0 && lw <= this.fR - this.Nd);
        int i3 = this.fR - lw;
        this.fR = i3;
        this.Nf = Math.max(this.Ne, dT(i3));
        if (lw == 0 && this.Ng) {
            z = true;
        }
        this.Ng = z;
        this.MU.dY(i2);
        int i4 = this.fR;
        if (i4 == 0) {
            return 0L;
        }
        return this.tS[dU(i4 - 1)] + this.tR[r9];
    }

    private boolean lF() {
        return this.Nd != this.fR;
    }

    private void a(com.applovin.exoplayer2.v vVar, com.applovin.exoplayer2.w wVar) {
        com.applovin.exoplayer2.v vVar2 = this.MW;
        boolean z = vVar2 == null;
        com.applovin.exoplayer2.d.e eVar = z ? null : vVar2.dC;
        this.MW = vVar;
        com.applovin.exoplayer2.d.e eVar2 = vVar.dC;
        com.applovin.exoplayer2.d.h hVar = this.LS;
        wVar.dU = hVar != null ? vVar.B(hVar.g(vVar)) : vVar;
        wVar.dT = this.MX;
        if (this.LS == null) {
            return;
        }
        if (z || !ai.r(eVar, eVar2)) {
            com.applovin.exoplayer2.d.f fVar = this.MX;
            com.applovin.exoplayer2.d.f b2 = this.LS.b((Looper) com.applovin.exoplayer2.l.a.checkNotNull(this.co), this.fY, vVar);
            this.MX = b2;
            wVar.dT = b2;
            if (fVar != null) {
                fVar.b(this.fY);
            }
        }
    }

    private boolean dR(int i2) {
        com.applovin.exoplayer2.d.f fVar = this.MX;
        return fVar == null || fVar.P() == 4 || ((this.zJ[i2] & 1073741824) == 0 && this.MX.hs());
    }

    private int a(int i2, int i3, long j2, boolean z) {
        int i4 = -1;
        for (int i5 = 0; i5 < i3; i5++) {
            long j3 = this.tU[i2];
            if (j3 > j2) {
                return i4;
            }
            if (!z || (this.zJ[i2] & 1) != 0) {
                if (j3 == j2) {
                    return i5;
                }
                i4 = i5;
            }
            i2++;
            if (i2 == this.MY) {
                i2 = 0;
            }
        }
        return i4;
    }

    private int bc(long j2) {
        int i2 = this.fR;
        int dU = dU(i2 - 1);
        while (i2 > this.Nd && this.tU[dU] >= j2) {
            i2--;
            dU--;
            if (dU == -1) {
                dU = this.MY - 1;
            }
        }
        return i2;
    }

    private long dS(int i2) {
        this.Ne = Math.max(this.Ne, dT(i2));
        this.fR -= i2;
        int i3 = this.Nb + i2;
        this.Nb = i3;
        int i4 = this.Nc + i2;
        this.Nc = i4;
        int i5 = this.MY;
        if (i4 >= i5) {
            this.Nc = i4 - i5;
        }
        int i6 = this.Nd - i2;
        this.Nd = i6;
        if (i6 < 0) {
            this.Nd = 0;
        }
        this.MU.dX(i3);
        if (this.fR == 0) {
            int i7 = this.Nc;
            if (i7 == 0) {
                i7 = this.MY;
            }
            return this.tS[i7 - 1] + this.tR[r6];
        }
        return this.tS[this.Nc];
    }

    private long dT(int i2) {
        long j2 = Long.MIN_VALUE;
        if (i2 == 0) {
            return Long.MIN_VALUE;
        }
        int dU = dU(i2 - 1);
        for (int i3 = 0; i3 < i2; i3++) {
            j2 = Math.max(j2, this.tU[dU]);
            if ((this.zJ[dU] & 1) != 0) {
                break;
            }
            dU--;
            if (dU == -1) {
                dU = this.MY - 1;
            }
        }
        return j2;
    }

    private int dU(int i2) {
        int i3 = this.Nc + i2;
        int i4 = this.MY;
        return i3 < i4 ? i3 : i3 - i4;
    }

    static final class a {
        public int oW;
        public x.a xZ;
        public long zr;

        a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class b {
        public final h.a Nr;
        public final com.applovin.exoplayer2.v dU;

        private b(com.applovin.exoplayer2.v vVar, h.a aVar) {
            this.dU = vVar;
            this.Nr = aVar;
        }
    }
}
