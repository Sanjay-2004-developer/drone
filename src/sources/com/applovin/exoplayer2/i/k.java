package com.applovin.exoplayer2.i;

import java.util.List;

/* loaded from: classes.dex */
public abstract class k extends com.applovin.exoplayer2.c.i implements f {
    private f Ou;
    private long dD;

    public void a(long j2, f fVar, long j3) {
        this.rJ = j2;
        this.Ou = fVar;
        if (j3 == Long.MAX_VALUE) {
            j3 = this.rJ;
        }
        this.dD = j3;
    }

    @Override // com.applovin.exoplayer2.i.f
    public int lX() {
        return ((f) com.applovin.exoplayer2.l.a.checkNotNull(this.Ou)).lX();
    }

    @Override // com.applovin.exoplayer2.i.f
    public long ej(int i2) {
        return ((f) com.applovin.exoplayer2.l.a.checkNotNull(this.Ou)).ej(i2) + this.dD;
    }

    @Override // com.applovin.exoplayer2.i.f
    public int be(long j2) {
        return ((f) com.applovin.exoplayer2.l.a.checkNotNull(this.Ou)).be(j2 - this.dD);
    }

    @Override // com.applovin.exoplayer2.i.f
    public List<a> bf(long j2) {
        return ((f) com.applovin.exoplayer2.l.a.checkNotNull(this.Ou)).bf(j2 - this.dD);
    }

    @Override // com.applovin.exoplayer2.c.a
    public void clear() {
        super.clear();
        this.Ou = null;
    }
}
