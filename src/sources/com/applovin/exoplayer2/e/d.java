package com.applovin.exoplayer2.e;

import com.applovin.exoplayer2.e.v;
import com.mbridge.msdk.playercommon.exoplayer2.C;

/* loaded from: classes.dex */
public class d implements v {
    private final int dv;
    private final long fH;
    private final int jz;
    private final long tV;
    private final long tW;
    private final long tX;
    private final boolean tY;

    public d(long j2, long j3, int i2, int i3, boolean z) {
        this.tV = j2;
        this.tW = j3;
        this.jz = i3 == -1 ? 1 : i3;
        this.dv = i2;
        this.tY = z;
        if (j2 == -1) {
            this.tX = -1L;
            this.fH = C.TIME_UNSET;
        } else {
            this.tX = j2 - j3;
            this.fH = a(j2, j3, i2);
        }
    }

    @Override // com.applovin.exoplayer2.e.v
    public boolean hU() {
        return this.tX != -1 || this.tY;
    }

    @Override // com.applovin.exoplayer2.e.v
    public v.a ai(long j2) {
        if (this.tX == -1 && !this.tY) {
            return new v.a(new w(0L, this.tW));
        }
        long am = am(j2);
        long al = al(am);
        w wVar = new w(al, am);
        if (this.tX != -1 && al < j2) {
            int i2 = this.jz;
            if (i2 + am < this.tV) {
                long j3 = am + i2;
                return new v.a(wVar, new w(al(j3), j3));
            }
        }
        return new v.a(wVar);
    }

    @Override // com.applovin.exoplayer2.e.v
    public long dd() {
        return this.fH;
    }

    public long al(long j2) {
        return a(j2, this.tW, this.dv);
    }

    private static long a(long j2, long j3, int i2) {
        return ((Math.max(0L, j2 - j3) * 8) * 1000000) / i2;
    }

    private long am(long j2) {
        int i2 = this.jz;
        long j3 = (((j2 * this.dv) / 8000000) / i2) * i2;
        long j4 = this.tX;
        if (j4 != -1) {
            j3 = Math.min(j3, j4 - i2);
        }
        return this.tW + Math.max(j3, 0L);
    }
}
