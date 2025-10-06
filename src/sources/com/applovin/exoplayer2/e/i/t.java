package com.applovin.exoplayer2.e.i;

import com.applovin.exoplayer2.ai;
import com.applovin.exoplayer2.e.i.ad;
import com.applovin.exoplayer2.l.ag;
import com.mbridge.msdk.playercommon.exoplayer2.C;

/* loaded from: classes.dex */
public final class t implements ad {
    private int Cu;
    private final j EL;
    private boolean EO;
    private boolean EP;
    private boolean EQ;
    private int ER;
    private int ES;
    private boolean ET;
    private long rJ;
    private ag zS;
    private final com.applovin.exoplayer2.l.x EN = new com.applovin.exoplayer2.l.x(new byte[10]);
    private int Z = 0;

    public t(j jVar) {
        this.EL = jVar;
    }

    @Override // com.applovin.exoplayer2.e.i.ad
    public void a(ag agVar, com.applovin.exoplayer2.e.j jVar, ad.d dVar) {
        this.zS = agVar;
        this.EL.a(jVar, dVar);
    }

    @Override // com.applovin.exoplayer2.e.i.ad
    public final void jb() {
        this.Z = 0;
        this.Cu = 0;
        this.EQ = false;
        this.EL.jb();
    }

    @Override // com.applovin.exoplayer2.e.i.ad
    public final void p(com.applovin.exoplayer2.l.y yVar, int i2) throws ai {
        com.applovin.exoplayer2.l.a.N(this.zS);
        if ((i2 & 1) != 0) {
            int i3 = this.Z;
            if (i3 != 0 && i3 != 1) {
                if (i3 == 2) {
                    com.applovin.exoplayer2.l.q.h("PesReader", "Unexpected start indicator reading extended header");
                } else if (i3 == 3) {
                    if (this.ES != -1) {
                        com.applovin.exoplayer2.l.q.h("PesReader", "Unexpected start indicator: expected " + this.ES + " more bytes");
                    }
                    this.EL.jc();
                } else {
                    throw new IllegalStateException();
                }
            }
            v(1);
        }
        while (yVar.pj() > 0) {
            int i4 = this.Z;
            if (i4 != 0) {
                if (i4 != 1) {
                    if (i4 == 2) {
                        if (a(yVar, this.EN.tf, Math.min(10, this.ER)) && a(yVar, (byte[]) null, this.ER)) {
                            js();
                            i2 |= this.ET ? 4 : 0;
                            this.EL.e(this.rJ, i2);
                            v(3);
                        }
                    } else if (i4 == 3) {
                        int pj = yVar.pj();
                        int i5 = this.ES;
                        int i6 = i5 != -1 ? pj - i5 : 0;
                        if (i6 > 0) {
                            pj -= i6;
                            yVar.fA(yVar.il() + pj);
                        }
                        this.EL.K(yVar);
                        int i7 = this.ES;
                        if (i7 != -1) {
                            int i8 = i7 - pj;
                            this.ES = i8;
                            if (i8 == 0) {
                                this.EL.jc();
                                v(1);
                            }
                        }
                    } else {
                        throw new IllegalStateException();
                    }
                } else if (a(yVar, this.EN.tf, 9)) {
                    v(jr() ? 2 : 0);
                }
            } else {
                yVar.fz(yVar.pj());
            }
        }
    }

    private void v(int i2) {
        this.Z = i2;
        this.Cu = 0;
    }

    private boolean a(com.applovin.exoplayer2.l.y yVar, byte[] bArr, int i2) {
        int min = Math.min(yVar.pj(), i2 - this.Cu);
        if (min <= 0) {
            return true;
        }
        if (bArr == null) {
            yVar.fz(min);
        } else {
            yVar.r(bArr, this.Cu, min);
        }
        int i3 = this.Cu + min;
        this.Cu = i3;
        return i3 == i2;
    }

    private boolean jr() {
        this.EN.fx(0);
        int bQ = this.EN.bQ(24);
        if (bQ != 1) {
            com.applovin.exoplayer2.l.q.h("PesReader", "Unexpected start code prefix: " + bQ);
            this.ES = -1;
            return false;
        }
        this.EN.bR(8);
        int bQ2 = this.EN.bQ(16);
        this.EN.bR(5);
        this.ET = this.EN.ik();
        this.EN.bR(2);
        this.EO = this.EN.ik();
        this.EP = this.EN.ik();
        this.EN.bR(6);
        int bQ3 = this.EN.bQ(8);
        this.ER = bQ3;
        if (bQ2 == 0) {
            this.ES = -1;
        } else {
            int i2 = ((bQ2 + 6) - 9) - bQ3;
            this.ES = i2;
            if (i2 < 0) {
                com.applovin.exoplayer2.l.q.h("PesReader", "Found negative packet payload size: " + this.ES);
                this.ES = -1;
            }
        }
        return true;
    }

    private void js() {
        this.EN.fx(0);
        this.rJ = C.TIME_UNSET;
        if (this.EO) {
            this.EN.bR(4);
            this.EN.bR(1);
            this.EN.bR(1);
            long bQ = (this.EN.bQ(3) << 30) | (this.EN.bQ(15) << 15) | this.EN.bQ(15);
            this.EN.bR(1);
            if (!this.EQ && this.EP) {
                this.EN.bR(4);
                this.EN.bR(1);
                this.EN.bR(1);
                this.EN.bR(1);
                this.zS.br((this.EN.bQ(3) << 30) | (this.EN.bQ(15) << 15) | this.EN.bQ(15));
                this.EQ = true;
            }
            this.rJ = this.zS.br(bQ);
        }
    }
}
