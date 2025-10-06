package com.applovin.exoplayer2.e.i;

import com.applovin.exoplayer2.b.b;
import com.applovin.exoplayer2.e.i.ad;
import com.applovin.exoplayer2.l.ai;
import com.applovin.exoplayer2.v;
import com.mbridge.msdk.playercommon.exoplayer2.C;

/* loaded from: classes.dex */
public final class b implements j {
    private int Ai;
    private final com.applovin.exoplayer2.l.x Cr;
    private final com.applovin.exoplayer2.l.y Cs;
    private String Ct;
    private int Cu;
    private boolean Cv;
    private long Cw;
    private int Z;
    private com.applovin.exoplayer2.v dU;
    private final String dq;
    private long rJ;
    private com.applovin.exoplayer2.e.x wl;

    @Override // com.applovin.exoplayer2.e.i.j
    public void jc() {
    }

    public b() {
        this(null);
    }

    public b(String str) {
        com.applovin.exoplayer2.l.x xVar = new com.applovin.exoplayer2.l.x(new byte[128]);
        this.Cr = xVar;
        this.Cs = new com.applovin.exoplayer2.l.y(xVar.tf);
        this.Z = 0;
        this.rJ = C.TIME_UNSET;
        this.dq = str;
    }

    @Override // com.applovin.exoplayer2.e.i.j
    public void jb() {
        this.Z = 0;
        this.Cu = 0;
        this.Cv = false;
        this.rJ = C.TIME_UNSET;
    }

    @Override // com.applovin.exoplayer2.e.i.j
    public void a(com.applovin.exoplayer2.e.j jVar, ad.d dVar) {
        dVar.jy();
        this.Ct = dVar.jA();
        this.wl = jVar.y(dVar.jz(), 1);
    }

    @Override // com.applovin.exoplayer2.e.i.j
    public void e(long j2, int i2) {
        if (j2 != C.TIME_UNSET) {
            this.rJ = j2;
        }
    }

    @Override // com.applovin.exoplayer2.e.i.j
    public void K(com.applovin.exoplayer2.l.y yVar) {
        com.applovin.exoplayer2.l.a.N(this.wl);
        while (yVar.pj() > 0) {
            int i2 = this.Z;
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 == 2) {
                        int min = Math.min(yVar.pj(), this.Ai - this.Cu);
                        this.wl.c(yVar, min);
                        int i3 = this.Cu + min;
                        this.Cu = i3;
                        int i4 = this.Ai;
                        if (i3 == i4) {
                            long j2 = this.rJ;
                            if (j2 != C.TIME_UNSET) {
                                this.wl.a(j2, 1, i4, 0, null);
                                this.rJ += this.Cw;
                            }
                            this.Z = 0;
                        }
                    }
                } else if (a(yVar, this.Cs.hO(), 128)) {
                    jd();
                    this.Cs.fx(0);
                    this.wl.c(this.Cs, 128);
                    this.Z = 2;
                }
            } else if (L(yVar)) {
                this.Z = 1;
                this.Cs.hO()[0] = 11;
                this.Cs.hO()[1] = 119;
                this.Cu = 2;
            }
        }
    }

    private boolean a(com.applovin.exoplayer2.l.y yVar, byte[] bArr, int i2) {
        int min = Math.min(yVar.pj(), i2 - this.Cu);
        yVar.r(bArr, this.Cu, min);
        int i3 = this.Cu + min;
        this.Cu = i3;
        return i3 == i2;
    }

    private boolean L(com.applovin.exoplayer2.l.y yVar) {
        while (true) {
            if (yVar.pj() <= 0) {
                return false;
            }
            if (!this.Cv) {
                this.Cv = yVar.po() == 11;
            } else {
                int po = yVar.po();
                if (po == 119) {
                    this.Cv = false;
                    return true;
                }
                this.Cv = po == 11;
            }
        }
    }

    private void jd() {
        this.Cr.fx(0);
        b.a c2 = com.applovin.exoplayer2.b.b.c(this.Cr);
        if (this.dU == null || c2.dL != this.dU.dL || c2.dM != this.dU.dM || !ai.r(c2.eg, this.dU.dz)) {
            com.applovin.exoplayer2.v bT = new v.a().g(this.Ct).m(c2.eg).N(c2.dL).O(c2.dM).j(this.dq).bT();
            this.dU = bT;
            this.wl.j(bT);
        }
        this.Ai = c2.jz;
        this.Cw = (c2.jA * 1000000) / this.dU.dM;
    }
}
