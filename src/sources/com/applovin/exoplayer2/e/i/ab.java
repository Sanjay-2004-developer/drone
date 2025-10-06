package com.applovin.exoplayer2.e.i;

import com.applovin.exoplayer2.l.ag;
import com.applovin.exoplayer2.l.ai;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.IOException;

/* loaded from: classes.dex */
final class ab {
    private boolean EV;
    private final int Fq;
    private boolean Fr;
    private boolean Fs;
    private final ag Fo = new ag(0);
    private long Ft = C.TIME_UNSET;
    private long Fu = C.TIME_UNSET;
    private long fH = C.TIME_UNSET;
    private final com.applovin.exoplayer2.l.y CB = new com.applovin.exoplayer2.l.y();

    ab(int i2) {
        this.Fq = i2;
    }

    public boolean jt() {
        return this.EV;
    }

    public int a(com.applovin.exoplayer2.e.i iVar, com.applovin.exoplayer2.e.u uVar, int i2) throws IOException {
        if (i2 <= 0) {
            return Y(iVar);
        }
        if (!this.Fs) {
            return c(iVar, uVar, i2);
        }
        if (this.Fu == C.TIME_UNSET) {
            return Y(iVar);
        }
        if (!this.Fr) {
            return b(iVar, uVar, i2);
        }
        long j2 = this.Ft;
        if (j2 == C.TIME_UNSET) {
            return Y(iVar);
        }
        long br = this.Fo.br(this.Fu) - this.Fo.br(j2);
        this.fH = br;
        if (br < 0) {
            com.applovin.exoplayer2.l.q.h("TsDurationReader", "Invalid duration: " + this.fH + ". Using TIME_UNSET instead.");
            this.fH = C.TIME_UNSET;
        }
        return Y(iVar);
    }

    public long dd() {
        return this.fH;
    }

    public ag jv() {
        return this.Fo;
    }

    private int Y(com.applovin.exoplayer2.e.i iVar) {
        this.CB.I(ai.ada);
        this.EV = true;
        iVar.ic();
        return 0;
    }

    private int b(com.applovin.exoplayer2.e.i iVar, com.applovin.exoplayer2.e.u uVar, int i2) throws IOException {
        int min = (int) Math.min(this.Fq, iVar.mo123if());
        long j2 = 0;
        if (iVar.ie() != j2) {
            uVar.uc = j2;
            return 1;
        }
        this.CB.U(min);
        iVar.ic();
        iVar.c(this.CB.hO(), 0, min);
        this.Ft = q(this.CB, i2);
        this.Fr = true;
        return 0;
    }

    private long q(com.applovin.exoplayer2.l.y yVar, int i2) {
        int pk = yVar.pk();
        for (int il = yVar.il(); il < pk; il++) {
            if (yVar.hO()[il] == 71) {
                long f2 = ae.f(yVar, il, i2);
                if (f2 != C.TIME_UNSET) {
                    return f2;
                }
            }
        }
        return C.TIME_UNSET;
    }

    private int c(com.applovin.exoplayer2.e.i iVar, com.applovin.exoplayer2.e.u uVar, int i2) throws IOException {
        long mo123if = iVar.mo123if();
        int min = (int) Math.min(this.Fq, mo123if);
        long j2 = mo123if - min;
        if (iVar.ie() != j2) {
            uVar.uc = j2;
            return 1;
        }
        this.CB.U(min);
        iVar.ic();
        iVar.c(this.CB.hO(), 0, min);
        this.Fu = r(this.CB, i2);
        this.Fs = true;
        return 0;
    }

    private long r(com.applovin.exoplayer2.l.y yVar, int i2) {
        int il = yVar.il();
        int pk = yVar.pk();
        for (int i3 = pk - 188; i3 >= il; i3--) {
            if (ae.a(yVar.hO(), il, pk, i3)) {
                long f2 = ae.f(yVar, i3, i2);
                if (f2 != C.TIME_UNSET) {
                    return f2;
                }
            }
        }
        return C.TIME_UNSET;
    }
}
