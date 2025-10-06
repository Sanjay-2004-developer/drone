package com.applovin.exoplayer2.e;

import com.applovin.exoplayer2.e.v;
import com.applovin.exoplayer2.l.ai;

/* loaded from: classes.dex */
public final class o implements v {
    private final long uA;
    private final p uz;

    @Override // com.applovin.exoplayer2.e.v
    public boolean hU() {
        return true;
    }

    public o(p pVar, long j2) {
        this.uz = pVar;
        this.uA = j2;
    }

    @Override // com.applovin.exoplayer2.e.v
    public long dd() {
        return this.uz.dd();
    }

    @Override // com.applovin.exoplayer2.e.v
    public v.a ai(long j2) {
        com.applovin.exoplayer2.l.a.N(this.uz.uJ);
        long[] jArr = this.uz.uJ.uK;
        long[] jArr2 = this.uz.uJ.uL;
        int a2 = ai.a(jArr, this.uz.an(j2), true, false);
        w p2 = p(a2 == -1 ? 0L : jArr[a2], a2 != -1 ? jArr2[a2] : 0L);
        if (p2.rJ == j2 || a2 == jArr.length - 1) {
            return new v.a(p2);
        }
        int i2 = a2 + 1;
        return new v.a(p2, p(jArr[i2], jArr2[i2]));
    }

    private w p(long j2, long j3) {
        return new w((j2 * 1000000) / this.uz.dM, this.uA + j3);
    }
}
