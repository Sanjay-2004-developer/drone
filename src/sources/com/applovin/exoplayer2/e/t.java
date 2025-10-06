package com.applovin.exoplayer2.e;

import com.applovin.exoplayer2.e.v;
import com.applovin.exoplayer2.l.ai;

/* loaded from: classes.dex */
public final class t implements v {
    private final long fH;
    private final boolean iM;
    private final long[] tU;
    private final long[] uP;

    public t(long[] jArr, long[] jArr2, long j2) {
        com.applovin.exoplayer2.l.a.checkArgument(jArr.length == jArr2.length);
        int length = jArr2.length;
        boolean z = length > 0;
        this.iM = z;
        if (z && jArr2[0] > 0) {
            int i2 = length + 1;
            long[] jArr3 = new long[i2];
            this.uP = jArr3;
            long[] jArr4 = new long[i2];
            this.tU = jArr4;
            System.arraycopy(jArr, 0, jArr3, 1, length);
            System.arraycopy(jArr2, 0, jArr4, 1, length);
        } else {
            this.uP = jArr;
            this.tU = jArr2;
        }
        this.fH = j2;
    }

    @Override // com.applovin.exoplayer2.e.v
    public boolean hU() {
        return this.iM;
    }

    @Override // com.applovin.exoplayer2.e.v
    public long dd() {
        return this.fH;
    }

    @Override // com.applovin.exoplayer2.e.v
    public v.a ai(long j2) {
        if (!this.iM) {
            return new v.a(w.uT);
        }
        int a2 = ai.a(this.tU, j2, true, true);
        w wVar = new w(this.tU[a2], this.uP[a2]);
        if (wVar.rJ == j2 || a2 == this.tU.length - 1) {
            return new v.a(wVar);
        }
        int i2 = a2 + 1;
        return new v.a(wVar, new w(this.tU[i2], this.uP[i2]));
    }
}
