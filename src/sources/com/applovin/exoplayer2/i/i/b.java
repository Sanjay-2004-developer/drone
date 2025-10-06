package com.applovin.exoplayer2.i.i;

import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
final class b implements com.applovin.exoplayer2.i.f {
    private final List<com.applovin.exoplayer2.i.a> OV;

    @Override // com.applovin.exoplayer2.i.f
    public int be(long j2) {
        return j2 < 0 ? 0 : -1;
    }

    @Override // com.applovin.exoplayer2.i.f
    public int lX() {
        return 1;
    }

    public b(List<com.applovin.exoplayer2.i.a> list) {
        this.OV = Collections.unmodifiableList(list);
    }

    @Override // com.applovin.exoplayer2.i.f
    public long ej(int i2) {
        com.applovin.exoplayer2.l.a.checkArgument(i2 == 0);
        return 0L;
    }

    @Override // com.applovin.exoplayer2.i.f
    public List<com.applovin.exoplayer2.i.a> bf(long j2) {
        return j2 >= 0 ? this.OV : Collections.emptyList();
    }
}
