package com.applovin.exoplayer2;

import com.applovin.exoplayer2.h.p;
import com.mbridge.msdk.playercommon.exoplayer2.C;

/* loaded from: classes.dex */
final class ad {
    private final com.applovin.exoplayer2.j.j bC;
    public final Object ch;
    private final as[] ck;
    private final ah cs;
    private ad fA;
    private com.applovin.exoplayer2.h.ad fB = com.applovin.exoplayer2.h.ad.NG;
    private com.applovin.exoplayer2.j.k fC;
    private long fD;
    public final com.applovin.exoplayer2.h.n ft;
    public final com.applovin.exoplayer2.h.x[] fu;
    public boolean fv;
    public boolean fw;
    public ae fx;
    public boolean fy;
    private final boolean[] fz;

    public ad(as[] asVarArr, long j2, com.applovin.exoplayer2.j.j jVar, com.applovin.exoplayer2.k.b bVar, ah ahVar, ae aeVar, com.applovin.exoplayer2.j.k kVar) {
        this.ck = asVarArr;
        this.fD = j2;
        this.bC = jVar;
        this.cs = ahVar;
        this.ch = aeVar.fE.gM;
        this.fx = aeVar;
        this.fC = kVar;
        this.fu = new com.applovin.exoplayer2.h.x[asVarArr.length];
        this.fz = new boolean[asVarArr.length];
        this.ft = a(aeVar.fE, ahVar, bVar, aeVar.fF, aeVar.fG);
    }

    public long q(long j2) {
        return j2 + cd();
    }

    public long r(long j2) {
        return j2 - cd();
    }

    public long cd() {
        return this.fD;
    }

    public void s(long j2) {
        this.fD = j2;
    }

    public long ce() {
        return this.fx.fF + this.fD;
    }

    public boolean cf() {
        return this.fv && (!this.fw || this.ft.cg() == Long.MIN_VALUE);
    }

    public long cg() {
        if (!this.fv) {
            return this.fx.fF;
        }
        long cg = this.fw ? this.ft.cg() : Long.MIN_VALUE;
        return cg == Long.MIN_VALUE ? this.fx.fH : cg;
    }

    public long ch() {
        if (this.fv) {
            return this.ft.ch();
        }
        return 0L;
    }

    public void a(float f2, ba baVar) throws p {
        this.fv = true;
        this.fB = this.ft.cj();
        com.applovin.exoplayer2.j.k b2 = b(f2, baVar);
        long j2 = this.fx.fF;
        if (this.fx.fH != C.TIME_UNSET && j2 >= this.fx.fH) {
            j2 = Math.max(0L, this.fx.fH - 1);
        }
        long a2 = a(b2, j2, false);
        this.fD += this.fx.fF - a2;
        this.fx = this.fx.v(a2);
    }

    public void t(long j2) {
        com.applovin.exoplayer2.l.a.checkState(co());
        if (this.fv) {
            this.ft.t(r(j2));
        }
    }

    public void u(long j2) {
        com.applovin.exoplayer2.l.a.checkState(co());
        this.ft.aR(r(j2));
    }

    public com.applovin.exoplayer2.j.k b(float f2, ba baVar) throws p {
        com.applovin.exoplayer2.j.k a2 = this.bC.a(this.ck, cj(), this.fx.fE, baVar);
        for (com.applovin.exoplayer2.j.d dVar : a2.VE) {
            if (dVar != null) {
                dVar.v(f2);
            }
        }
        return a2;
    }

    public long a(com.applovin.exoplayer2.j.k kVar, long j2, boolean z) {
        return a(kVar, j2, z, new boolean[this.ck.length]);
    }

    public long a(com.applovin.exoplayer2.j.k kVar, long j2, boolean z, boolean[] zArr) {
        int i2 = 0;
        while (true) {
            boolean z2 = true;
            if (i2 >= kVar.fR) {
                break;
            }
            boolean[] zArr2 = this.fz;
            if (z || !kVar.a(this.fC, i2)) {
                z2 = false;
            }
            zArr2[i2] = z2;
            i2++;
        }
        a(this.fu);
        cn();
        this.fC = kVar;
        cm();
        long a2 = this.ft.a(kVar.VE, this.fz, this.fu, zArr, j2);
        b(this.fu);
        this.fw = false;
        int i3 = 0;
        while (true) {
            com.applovin.exoplayer2.h.x[] xVarArr = this.fu;
            if (i3 >= xVarArr.length) {
                return a2;
            }
            if (xVarArr[i3] != null) {
                com.applovin.exoplayer2.l.a.checkState(kVar.eW(i3));
                if (this.ck[i3].M() != -2) {
                    this.fw = true;
                }
            } else {
                com.applovin.exoplayer2.l.a.checkState(kVar.VE[i3] == null);
            }
            i3++;
        }
    }

    public void release() {
        cn();
        a(this.cs, this.ft);
    }

    public void a(ad adVar) {
        if (adVar == this.fA) {
            return;
        }
        cn();
        this.fA = adVar;
        cm();
    }

    public ad ci() {
        return this.fA;
    }

    public com.applovin.exoplayer2.h.ad cj() {
        return this.fB;
    }

    public com.applovin.exoplayer2.j.k ck() {
        return this.fC;
    }

    public void cl() {
        if (this.ft instanceof com.applovin.exoplayer2.h.d) {
            ((com.applovin.exoplayer2.h.d) this.ft).v(0L, this.fx.fG == C.TIME_UNSET ? Long.MIN_VALUE : this.fx.fG);
        }
    }

    private void cm() {
        if (co()) {
            for (int i2 = 0; i2 < this.fC.fR; i2++) {
                boolean eW = this.fC.eW(i2);
                com.applovin.exoplayer2.j.d dVar = this.fC.VE[i2];
                if (eW && dVar != null) {
                    dVar.enable();
                }
            }
        }
    }

    private void cn() {
        if (co()) {
            for (int i2 = 0; i2 < this.fC.fR; i2++) {
                boolean eW = this.fC.eW(i2);
                com.applovin.exoplayer2.j.d dVar = this.fC.VE[i2];
                if (eW && dVar != null) {
                    dVar.X();
                }
            }
        }
    }

    private void a(com.applovin.exoplayer2.h.x[] xVarArr) {
        int i2 = 0;
        while (true) {
            as[] asVarArr = this.ck;
            if (i2 >= asVarArr.length) {
                return;
            }
            if (asVarArr[i2].M() == -2) {
                xVarArr[i2] = null;
            }
            i2++;
        }
    }

    private void b(com.applovin.exoplayer2.h.x[] xVarArr) {
        int i2 = 0;
        while (true) {
            as[] asVarArr = this.ck;
            if (i2 >= asVarArr.length) {
                return;
            }
            if (asVarArr[i2].M() == -2 && this.fC.eW(i2)) {
                xVarArr[i2] = new com.applovin.exoplayer2.h.g();
            }
            i2++;
        }
    }

    private boolean co() {
        return this.fA == null;
    }

    private static com.applovin.exoplayer2.h.n a(p.a aVar, ah ahVar, com.applovin.exoplayer2.k.b bVar, long j2, long j3) {
        com.applovin.exoplayer2.h.n a2 = ahVar.a(aVar, bVar, j2);
        return j3 != C.TIME_UNSET ? new com.applovin.exoplayer2.h.d(a2, true, 0L, j3) : a2;
    }

    private static void a(ah ahVar, com.applovin.exoplayer2.h.n nVar) {
        try {
            if (nVar instanceof com.applovin.exoplayer2.h.d) {
                ahVar.f(((com.applovin.exoplayer2.h.d) nVar).ft);
            } else {
                ahVar.f(nVar);
            }
        } catch (RuntimeException e2) {
            com.applovin.exoplayer2.l.q.c("MediaPeriodHolder", "Period release failed.", e2);
        }
    }
}
