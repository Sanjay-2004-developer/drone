package com.applovin.exoplayer2.e.f;

import com.applovin.exoplayer2.b.r;
import com.applovin.exoplayer2.e.v;
import com.applovin.exoplayer2.e.w;
import com.applovin.exoplayer2.l.ai;
import com.applovin.exoplayer2.l.q;
import com.applovin.exoplayer2.l.y;

/* loaded from: classes.dex */
final class f implements e {
    private final long fH;
    private final long[] tU;
    private final long[] uP;
    private final long yO;

    @Override // com.applovin.exoplayer2.e.v
    public boolean hU() {
        return true;
    }

    public static f a(long j2, long j3, r.a aVar, y yVar) {
        int po;
        yVar.fz(10);
        int px = yVar.px();
        if (px <= 0) {
            return null;
        }
        int i2 = aVar.dM;
        long e2 = ai.e(px, (i2 >= 32000 ? 1152 : 576) * 1000000, i2);
        int pp = yVar.pp();
        int pp2 = yVar.pp();
        int pp3 = yVar.pp();
        yVar.fz(2);
        long j4 = j3 + aVar.jz;
        long[] jArr = new long[pp];
        long[] jArr2 = new long[pp];
        int i3 = 0;
        long j5 = j3;
        while (i3 < pp) {
            int i4 = pp2;
            long j6 = j4;
            jArr[i3] = (i3 * e2) / pp;
            jArr2[i3] = Math.max(j5, j6);
            if (pp3 == 1) {
                po = yVar.po();
            } else if (pp3 == 2) {
                po = yVar.pp();
            } else if (pp3 == 3) {
                po = yVar.pt();
            } else {
                if (pp3 != 4) {
                    return null;
                }
                po = yVar.pD();
            }
            j5 += po * i4;
            i3++;
            j4 = j6;
            pp2 = i4;
        }
        if (j2 != -1 && j2 != j5) {
            q.h("VbriSeeker", "VBRI data size mismatch: " + j2 + ", " + j5);
        }
        return new f(jArr, jArr2, e2, j5);
    }

    private f(long[] jArr, long[] jArr2, long j2, long j3) {
        this.tU = jArr;
        this.uP = jArr2;
        this.fH = j2;
        this.yO = j3;
    }

    @Override // com.applovin.exoplayer2.e.v
    public v.a ai(long j2) {
        int a2 = ai.a(this.tU, j2, true, true);
        w wVar = new w(this.tU[a2], this.uP[a2]);
        if (wVar.rJ >= j2 || a2 == this.tU.length - 1) {
            return new v.a(wVar);
        }
        int i2 = a2 + 1;
        return new v.a(wVar, new w(this.tU[i2], this.uP[i2]));
    }

    @Override // com.applovin.exoplayer2.e.f.e
    public long aq(long j2) {
        return this.tU[ai.a(this.uP, j2, true, true)];
    }

    @Override // com.applovin.exoplayer2.e.v
    public long dd() {
        return this.fH;
    }

    @Override // com.applovin.exoplayer2.e.f.e
    public long iF() {
        return this.yO;
    }
}
