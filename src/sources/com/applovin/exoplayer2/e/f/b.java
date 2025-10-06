package com.applovin.exoplayer2.e.f;

import com.applovin.exoplayer2.e.v;
import com.applovin.exoplayer2.e.w;
import com.applovin.exoplayer2.l.ai;
import com.applovin.exoplayer2.l.r;

/* loaded from: classes.dex */
final class b implements e {
    private long fH;
    private final long yO;
    private final r yP;
    private final r yQ;

    @Override // com.applovin.exoplayer2.e.v
    public boolean hU() {
        return true;
    }

    public b(long j2, long j3, long j4) {
        this.fH = j2;
        this.yO = j4;
        r rVar = new r();
        this.yP = rVar;
        r rVar2 = new r();
        this.yQ = rVar2;
        rVar.bo(0L);
        rVar2.bo(j3);
    }

    @Override // com.applovin.exoplayer2.e.f.e
    public long aq(long j2) {
        return this.yP.fu(ai.a(this.yQ, j2, true, true));
    }

    @Override // com.applovin.exoplayer2.e.f.e
    public long iF() {
        return this.yO;
    }

    @Override // com.applovin.exoplayer2.e.v
    public long dd() {
        return this.fH;
    }

    @Override // com.applovin.exoplayer2.e.v
    public v.a ai(long j2) {
        int a2 = ai.a(this.yP, j2, true, true);
        w wVar = new w(this.yP.fu(a2), this.yQ.fu(a2));
        if (wVar.rJ == j2 || a2 == this.yP.size() - 1) {
            return new v.a(wVar);
        }
        int i2 = a2 + 1;
        return new v.a(wVar, new w(this.yP.fu(i2), this.yQ.fu(i2)));
    }

    public void s(long j2, long j3) {
        if (ar(j2)) {
            return;
        }
        this.yP.bo(j2);
        this.yQ.bo(j3);
    }

    public boolean ar(long j2) {
        r rVar = this.yP;
        return j2 - rVar.fu(rVar.size() - 1) < 100000;
    }

    void as(long j2) {
        this.fH = j2;
    }
}
