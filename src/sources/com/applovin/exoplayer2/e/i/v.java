package com.applovin.exoplayer2.e.i;

import com.applovin.exoplayer2.l.ag;
import com.applovin.exoplayer2.l.ai;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.IOException;

/* loaded from: classes.dex */
final class v {
    private boolean EV;
    private boolean EW;
    private boolean EX;
    private final ag EU = new ag(0);
    private long EY = C.TIME_UNSET;
    private long EZ = C.TIME_UNSET;
    private long fH = C.TIME_UNSET;
    private final com.applovin.exoplayer2.l.y CB = new com.applovin.exoplayer2.l.y();

    v() {
    }

    public boolean jt() {
        return this.EV;
    }

    public ag ju() {
        return this.EU;
    }

    public int j(com.applovin.exoplayer2.e.i iVar, com.applovin.exoplayer2.e.u uVar) throws IOException {
        if (!this.EX) {
            return l(iVar, uVar);
        }
        if (this.EZ == C.TIME_UNSET) {
            return Y(iVar);
        }
        if (!this.EW) {
            return k(iVar, uVar);
        }
        long j2 = this.EY;
        if (j2 == C.TIME_UNSET) {
            return Y(iVar);
        }
        long br = this.EU.br(this.EZ) - this.EU.br(j2);
        this.fH = br;
        if (br < 0) {
            com.applovin.exoplayer2.l.q.h("PsDurationReader", "Invalid duration: " + this.fH + ". Using TIME_UNSET instead.");
            this.fH = C.TIME_UNSET;
        }
        return Y(iVar);
    }

    public long dd() {
        return this.fH;
    }

    public static long T(com.applovin.exoplayer2.l.y yVar) {
        int il = yVar.il();
        if (yVar.pj() < 9) {
            return C.TIME_UNSET;
        }
        byte[] bArr = new byte[9];
        yVar.r(bArr, 0, 9);
        yVar.fx(il);
        return !C(bArr) ? C.TIME_UNSET : D(bArr);
    }

    private int Y(com.applovin.exoplayer2.e.i iVar) {
        this.CB.I(ai.ada);
        this.EV = true;
        iVar.ic();
        return 0;
    }

    private int k(com.applovin.exoplayer2.e.i iVar, com.applovin.exoplayer2.e.u uVar) throws IOException {
        int min = (int) Math.min(20000L, iVar.mo123if());
        long j2 = 0;
        if (iVar.ie() != j2) {
            uVar.uc = j2;
            return 1;
        }
        this.CB.U(min);
        iVar.ic();
        iVar.c(this.CB.hO(), 0, min);
        this.EY = U(this.CB);
        this.EW = true;
        return 0;
    }

    private long U(com.applovin.exoplayer2.l.y yVar) {
        int pk = yVar.pk();
        for (int il = yVar.il(); il < pk - 3; il++) {
            if (d(yVar.hO(), il) == 442) {
                yVar.fx(il + 4);
                long T = T(yVar);
                if (T != C.TIME_UNSET) {
                    return T;
                }
            }
        }
        return C.TIME_UNSET;
    }

    private int l(com.applovin.exoplayer2.e.i iVar, com.applovin.exoplayer2.e.u uVar) throws IOException {
        long mo123if = iVar.mo123if();
        int min = (int) Math.min(20000L, mo123if);
        long j2 = mo123if - min;
        if (iVar.ie() != j2) {
            uVar.uc = j2;
            return 1;
        }
        this.CB.U(min);
        iVar.ic();
        iVar.c(this.CB.hO(), 0, min);
        this.EZ = V(this.CB);
        this.EX = true;
        return 0;
    }

    private long V(com.applovin.exoplayer2.l.y yVar) {
        int il = yVar.il();
        for (int pk = yVar.pk() - 4; pk >= il; pk--) {
            if (d(yVar.hO(), pk) == 442) {
                yVar.fx(pk + 4);
                long T = T(yVar);
                if (T != C.TIME_UNSET) {
                    return T;
                }
            }
        }
        return C.TIME_UNSET;
    }

    private int d(byte[] bArr, int i2) {
        return (bArr[i2 + 3] & 255) | ((bArr[i2] & 255) << 24) | ((bArr[i2 + 1] & 255) << 16) | ((bArr[i2 + 2] & 255) << 8);
    }

    private static boolean C(byte[] bArr) {
        return (bArr[0] & 196) == 68 && (bArr[2] & 4) == 4 && (bArr[4] & 4) == 4 && (bArr[5] & 1) == 1 && (bArr[8] & 3) == 3;
    }

    private static long D(byte[] bArr) {
        byte b2 = bArr[0];
        long j2 = (((b2 & 56) >> 3) << 30) | ((b2 & 3) << 28) | ((bArr[1] & 255) << 20);
        byte b3 = bArr[2];
        return j2 | (((b3 & 248) >> 3) << 15) | ((b3 & 3) << 13) | ((bArr[3] & 255) << 5) | ((bArr[4] & 248) >> 3);
    }
}
