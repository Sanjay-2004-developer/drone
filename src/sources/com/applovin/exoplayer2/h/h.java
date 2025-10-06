package com.applovin.exoplayer2.h;

import com.applovin.exoplayer2.ba;

/* loaded from: classes.dex */
public abstract class h extends ba {
    protected final ba ci;

    public h(ba baVar) {
        this.ci = baVar;
    }

    @Override // com.applovin.exoplayer2.ba
    public int cP() {
        return this.ci.cP();
    }

    @Override // com.applovin.exoplayer2.ba
    public int a(int i2, int i3, boolean z) {
        return this.ci.a(i2, i3, z);
    }

    @Override // com.applovin.exoplayer2.ba
    public int b(int i2, int i3, boolean z) {
        return this.ci.b(i2, i3, z);
    }

    @Override // com.applovin.exoplayer2.ba
    public int c(boolean z) {
        return this.ci.c(z);
    }

    @Override // com.applovin.exoplayer2.ba
    public int d(boolean z) {
        return this.ci.d(z);
    }

    @Override // com.applovin.exoplayer2.ba
    public ba.c a(int i2, ba.c cVar, long j2) {
        return this.ci.a(i2, cVar, j2);
    }

    @Override // com.applovin.exoplayer2.ba
    public int cQ() {
        return this.ci.cQ();
    }

    @Override // com.applovin.exoplayer2.ba
    public ba.a a(int i2, ba.a aVar, boolean z) {
        return this.ci.a(i2, aVar, z);
    }

    @Override // com.applovin.exoplayer2.ba
    public int c(Object obj) {
        return this.ci.c(obj);
    }

    @Override // com.applovin.exoplayer2.ba
    public Object b(int i2) {
        return this.ci.b(i2);
    }
}
