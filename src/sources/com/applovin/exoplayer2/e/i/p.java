package com.applovin.exoplayer2.e.i;

import com.applovin.exoplayer2.ai;
import com.applovin.exoplayer2.b.a;
import com.applovin.exoplayer2.e.i.ad;
import com.applovin.exoplayer2.v;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Collections;

/* loaded from: classes.dex */
public final class p implements j {
    private int Ai;
    private String Ct;
    private int Cu;
    private long Cw;
    private int EA;
    private boolean EB;
    private long EC;
    private final com.applovin.exoplayer2.l.y Eu;
    private final com.applovin.exoplayer2.l.x Ev;
    private int Ew;
    private boolean Ex;
    private int Ey;
    private int Ez;
    private int Z;
    private int dL;
    private com.applovin.exoplayer2.v dU;
    private final String dq;
    private String dw;
    private int js;
    private long rJ;
    private com.applovin.exoplayer2.e.x wl;

    @Override // com.applovin.exoplayer2.e.i.j
    public void jc() {
    }

    public p(String str) {
        this.dq = str;
        com.applovin.exoplayer2.l.y yVar = new com.applovin.exoplayer2.l.y(1024);
        this.Eu = yVar;
        this.Ev = new com.applovin.exoplayer2.l.x(yVar.hO());
        this.rJ = C.TIME_UNSET;
    }

    @Override // com.applovin.exoplayer2.e.i.j
    public void jb() {
        this.Z = 0;
        this.rJ = C.TIME_UNSET;
        this.Ex = false;
    }

    @Override // com.applovin.exoplayer2.e.i.j
    public void a(com.applovin.exoplayer2.e.j jVar, ad.d dVar) {
        dVar.jy();
        this.wl = jVar.y(dVar.jz(), 1);
        this.Ct = dVar.jA();
    }

    @Override // com.applovin.exoplayer2.e.i.j
    public void e(long j2, int i2) {
        if (j2 != C.TIME_UNSET) {
            this.rJ = j2;
        }
    }

    @Override // com.applovin.exoplayer2.e.i.j
    public void K(com.applovin.exoplayer2.l.y yVar) throws ai {
        com.applovin.exoplayer2.l.a.N(this.wl);
        while (yVar.pj() > 0) {
            int i2 = this.Z;
            if (i2 != 0) {
                if (i2 == 1) {
                    int po = yVar.po();
                    if ((po & 224) == 224) {
                        this.Ew = po;
                        this.Z = 2;
                    } else if (po != 86) {
                        this.Z = 0;
                    }
                } else if (i2 == 2) {
                    int po2 = ((this.Ew & (-225)) << 8) | yVar.po();
                    this.Ai = po2;
                    if (po2 > this.Eu.hO().length) {
                        cA(this.Ai);
                    }
                    this.Cu = 0;
                    this.Z = 3;
                } else if (i2 == 3) {
                    int min = Math.min(yVar.pj(), this.Ai - this.Cu);
                    yVar.r(this.Ev.tf, this.Cu, min);
                    int i3 = this.Cu + min;
                    this.Cu = i3;
                    if (i3 == this.Ai) {
                        this.Ev.fx(0);
                        e(this.Ev);
                        this.Z = 0;
                    }
                } else {
                    throw new IllegalStateException();
                }
            } else if (yVar.po() == 86) {
                this.Z = 1;
            }
        }
    }

    private void e(com.applovin.exoplayer2.l.x xVar) throws ai {
        if (!xVar.ik()) {
            this.Ex = true;
            f(xVar);
        } else if (!this.Ex) {
            return;
        }
        if (this.Ey == 0) {
            if (this.Ez != 0) {
                throw ai.c(null, null);
            }
            b(xVar, i(xVar));
            if (this.EB) {
                xVar.bR((int) this.EC);
                return;
            }
            return;
        }
        throw ai.c(null, null);
    }

    private void f(com.applovin.exoplayer2.l.x xVar) throws ai {
        boolean ik;
        int bQ = xVar.bQ(1);
        int bQ2 = bQ == 1 ? xVar.bQ(1) : 0;
        this.Ey = bQ2;
        if (bQ2 == 0) {
            if (bQ == 1) {
                j(xVar);
            }
            if (!xVar.ik()) {
                throw ai.c(null, null);
            }
            this.Ez = xVar.bQ(6);
            int bQ3 = xVar.bQ(4);
            int bQ4 = xVar.bQ(3);
            if (bQ3 != 0 || bQ4 != 0) {
                throw ai.c(null, null);
            }
            if (bQ == 0) {
                int il = xVar.il();
                int h2 = h(xVar);
                xVar.fx(il);
                byte[] bArr = new byte[(h2 + 7) / 8];
                xVar.q(bArr, 0, h2);
                com.applovin.exoplayer2.v bT = new v.a().g(this.Ct).m(MimeTypes.AUDIO_AAC).k(this.dw).N(this.dL).O(this.js).c(Collections.singletonList(bArr)).j(this.dq).bT();
                if (!bT.equals(this.dU)) {
                    this.dU = bT;
                    this.Cw = 1024000000 / bT.dM;
                    this.wl.j(bT);
                }
            } else {
                xVar.bR(((int) j(xVar)) - h(xVar));
            }
            g(xVar);
            boolean ik2 = xVar.ik();
            this.EB = ik2;
            this.EC = 0L;
            if (ik2) {
                if (bQ == 1) {
                    this.EC = j(xVar);
                } else {
                    do {
                        ik = xVar.ik();
                        this.EC = (this.EC << 8) + xVar.bQ(8);
                    } while (ik);
                }
            }
            if (xVar.ik()) {
                xVar.bR(8);
                return;
            }
            return;
        }
        throw ai.c(null, null);
    }

    private void g(com.applovin.exoplayer2.l.x xVar) {
        int bQ = xVar.bQ(3);
        this.EA = bQ;
        if (bQ == 0) {
            xVar.bR(8);
            return;
        }
        if (bQ == 1) {
            xVar.bR(9);
            return;
        }
        if (bQ == 3 || bQ == 4 || bQ == 5) {
            xVar.bR(6);
        } else {
            if (bQ == 6 || bQ == 7) {
                xVar.bR(1);
                return;
            }
            throw new IllegalStateException();
        }
    }

    private int h(com.applovin.exoplayer2.l.x xVar) throws ai {
        int pf = xVar.pf();
        a.C0020a a2 = com.applovin.exoplayer2.b.a.a(xVar, true);
        this.dw = a2.dw;
        this.js = a2.js;
        this.dL = a2.dL;
        return pf - xVar.pf();
    }

    private int i(com.applovin.exoplayer2.l.x xVar) throws ai {
        int bQ;
        if (this.EA != 0) {
            throw ai.c(null, null);
        }
        int i2 = 0;
        do {
            bQ = xVar.bQ(8);
            i2 += bQ;
        } while (bQ == 255);
        return i2;
    }

    private void b(com.applovin.exoplayer2.l.x xVar, int i2) {
        int il = xVar.il();
        if ((il & 7) == 0) {
            this.Eu.fx(il >> 3);
        } else {
            xVar.q(this.Eu.hO(), 0, i2 * 8);
            this.Eu.fx(0);
        }
        this.wl.c(this.Eu, i2);
        long j2 = this.rJ;
        if (j2 != C.TIME_UNSET) {
            this.wl.a(j2, 1, i2, 0, null);
            this.rJ += this.Cw;
        }
    }

    private void cA(int i2) {
        this.Eu.U(i2);
        this.Ev.I(this.Eu.hO());
    }

    private static long j(com.applovin.exoplayer2.l.x xVar) {
        return xVar.bQ((xVar.bQ(2) + 1) * 8);
    }
}
