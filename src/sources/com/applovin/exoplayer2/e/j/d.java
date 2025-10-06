package com.applovin.exoplayer2.e.j;

import com.applovin.exoplayer2.e.v;
import com.applovin.exoplayer2.e.w;
import com.applovin.exoplayer2.l.ai;

/* loaded from: classes.dex */
final class d implements v {
    private final int Gd;
    private final b Gt;
    private final long Gu;
    private final long Gv;
    private final long fH;

    @Override // com.applovin.exoplayer2.e.v
    public boolean hU() {
        return true;
    }

    public d(b bVar, int i2, long j2, long j3) {
        this.Gt = bVar;
        this.Gd = i2;
        this.Gu = j2;
        long j4 = (j3 - j2) / bVar.Gq;
        this.Gv = j4;
        this.fH = aJ(j4);
    }

    @Override // com.applovin.exoplayer2.e.v
    public long dd() {
        return this.fH;
    }

    @Override // com.applovin.exoplayer2.e.v
    public v.a ai(long j2) {
        long b2 = ai.b((this.Gt.Go * j2) / (this.Gd * 1000000), 0L, this.Gv - 1);
        long j3 = this.Gu + (this.Gt.Gq * b2);
        long aJ = aJ(b2);
        w wVar = new w(aJ, j3);
        if (aJ >= j2 || b2 == this.Gv - 1) {
            return new v.a(wVar);
        }
        long j4 = b2 + 1;
        return new v.a(wVar, new w(aJ(j4), this.Gu + (this.Gt.Gq * j4)));
    }

    private long aJ(long j2) {
        return ai.e(j2 * this.Gd, 1000000L, this.Gt.Go);
    }
}
