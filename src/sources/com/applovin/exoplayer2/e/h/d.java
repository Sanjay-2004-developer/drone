package com.applovin.exoplayer2.e.h;

import com.applovin.exoplayer2.e.k;
import com.applovin.exoplayer2.l.y;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg.OggPageHeader;
import java.io.IOException;
import java.util.Arrays;

/* loaded from: classes.dex */
final class d {
    private int BK;
    private boolean BL;
    private final e Br = new e();
    private final y BI = new y(new byte[OggPageHeader.MAX_PAGE_PAYLOAD], 0);
    private int BJ = -1;

    d() {
    }

    public void Y() {
        this.Br.Y();
        this.BI.U(0);
        this.BJ = -1;
        this.BL = false;
    }

    public boolean S(com.applovin.exoplayer2.e.i iVar) throws IOException {
        int i2;
        com.applovin.exoplayer2.l.a.checkState(iVar != null);
        if (this.BL) {
            this.BL = false;
            this.BI.U(0);
        }
        while (!this.BL) {
            if (this.BJ < 0) {
                if (!this.Br.T(iVar) || !this.Br.f(iVar, true)) {
                    return false;
                }
                int i3 = this.Br.BT;
                if ((this.Br.bs & 1) == 1 && this.BI.pk() == 0) {
                    i3 += ct(0);
                    i2 = this.BK + 0;
                } else {
                    i2 = 0;
                }
                if (!k.a(iVar, i3)) {
                    return false;
                }
                this.BJ = i2;
            }
            int ct = ct(this.BJ);
            int i4 = this.BJ + this.BK;
            if (ct > 0) {
                y yVar = this.BI;
                yVar.bj(yVar.pk() + ct);
                if (!k.b(iVar, this.BI.hO(), this.BI.pk(), ct)) {
                    return false;
                }
                y yVar2 = this.BI;
                yVar2.fA(yVar2.pk() + ct);
                this.BL = this.Br.BV[i4 + (-1)] != 255;
            }
            if (i4 == this.Br.BR) {
                i4 = -1;
            }
            this.BJ = i4;
        }
        return true;
    }

    public e iY() {
        return this.Br;
    }

    public y iZ() {
        return this.BI;
    }

    public void ja() {
        if (this.BI.hO().length == 65025) {
            return;
        }
        y yVar = this.BI;
        yVar.l(Arrays.copyOf(yVar.hO(), Math.max(OggPageHeader.MAX_PAGE_PAYLOAD, this.BI.pk())), this.BI.pk());
    }

    private int ct(int i2) {
        int i3 = 0;
        this.BK = 0;
        while (this.BK + i2 < this.Br.BR) {
            int[] iArr = this.Br.BV;
            int i4 = this.BK;
            this.BK = i4 + 1;
            int i5 = iArr[i4 + i2];
            i3 += i5;
            if (i5 != 255) {
                break;
            }
        }
        return i3;
    }
}
