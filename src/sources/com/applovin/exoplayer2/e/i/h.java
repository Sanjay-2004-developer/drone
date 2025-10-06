package com.applovin.exoplayer2.e.i;

import com.applovin.exoplayer2.e.i.ad;
import com.mbridge.msdk.playercommon.exoplayer2.C;

/* loaded from: classes.dex */
public final class h implements j {
    private int Ai;
    private int CV;
    private String Ct;
    private int Cu;
    private long Cw;
    private com.applovin.exoplayer2.v dU;
    private final String dq;
    private com.applovin.exoplayer2.e.x wl;
    private final com.applovin.exoplayer2.l.y Cs = new com.applovin.exoplayer2.l.y(new byte[18]);
    private int Z = 0;
    private long rJ = C.TIME_UNSET;

    @Override // com.applovin.exoplayer2.e.i.j
    public void jc() {
    }

    public h(String str) {
        this.dq = str;
    }

    @Override // com.applovin.exoplayer2.e.i.j
    public void jb() {
        this.Z = 0;
        this.Cu = 0;
        this.CV = 0;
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
                    } else {
                        throw new IllegalStateException();
                    }
                } else if (a(yVar, this.Cs.hO(), 18)) {
                    jd();
                    this.Cs.fx(0);
                    this.wl.c(this.Cs, 18);
                    this.Z = 2;
                }
            } else if (L(yVar)) {
                this.Z = 1;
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
        while (yVar.pj() > 0) {
            int i2 = this.CV << 8;
            this.CV = i2;
            int po = i2 | yVar.po();
            this.CV = po;
            if (com.applovin.exoplayer2.b.o.aF(po)) {
                byte[] hO = this.Cs.hO();
                int i3 = this.CV;
                hO[0] = (byte) ((i3 >> 24) & 255);
                hO[1] = (byte) ((i3 >> 16) & 255);
                hO[2] = (byte) ((i3 >> 8) & 255);
                hO[3] = (byte) (i3 & 255);
                this.Cu = 4;
                this.CV = 0;
                return true;
            }
        }
        return false;
    }

    private void jd() {
        byte[] hO = this.Cs.hO();
        if (this.dU == null) {
            com.applovin.exoplayer2.v a2 = com.applovin.exoplayer2.b.o.a(hO, this.Ct, this.dq, null);
            this.dU = a2;
            this.wl.j(a2);
        }
        this.Ai = com.applovin.exoplayer2.b.o.f(hO);
        this.Cw = (int) ((com.applovin.exoplayer2.b.o.e(hO) * 1000000) / this.dU.dM);
    }
}
