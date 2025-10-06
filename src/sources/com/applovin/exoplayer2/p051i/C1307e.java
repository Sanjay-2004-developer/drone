package com.applovin.exoplayer2.p051i;

import com.applovin.exoplayer2.p024c.AbstractC0947i;

/* renamed from: com.applovin.exoplayer2.i.e */
/* loaded from: classes.dex */
final class C1307e extends AbstractC1338k {

    /* renamed from: Os */
    private final AbstractC0947i.a<AbstractC1338k> f4565Os;

    public C1307e(AbstractC0947i.a<AbstractC1338k> aVar) {
        this.f4565Os = aVar;
    }

    @Override // com.applovin.exoplayer2.p024c.AbstractC0947i
    public final void release() {
        this.f4565Os.releaseOutputBuffer(this);
    }
}
