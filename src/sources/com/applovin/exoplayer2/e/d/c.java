package com.applovin.exoplayer2.e.d;

import com.applovin.exoplayer2.e.i;
import com.applovin.exoplayer2.e.q;

/* loaded from: classes.dex */
final class c extends q {
    private final long wE;

    public c(i iVar, long j2) {
        super(iVar);
        com.applovin.exoplayer2.l.a.checkArgument(iVar.ie() >= j2);
        this.wE = j2;
    }

    @Override // com.applovin.exoplayer2.e.q, com.applovin.exoplayer2.e.i
    public long ie() {
        return super.ie() - this.wE;
    }

    @Override // com.applovin.exoplayer2.e.q, com.applovin.exoplayer2.e.i
    public long id() {
        return super.id() - this.wE;
    }

    @Override // com.applovin.exoplayer2.e.q, com.applovin.exoplayer2.e.i
    /* renamed from: if, reason: not valid java name */
    public long mo123if() {
        return super.mo123if() - this.wE;
    }
}
