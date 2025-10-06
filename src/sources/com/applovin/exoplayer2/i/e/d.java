package com.applovin.exoplayer2.i.e;

import com.applovin.exoplayer2.i.f;
import com.applovin.exoplayer2.l.ai;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
final class d implements f {
    private final List<List<com.applovin.exoplayer2.i.a>> OV;
    private final List<Long> RW;

    public d(List<List<com.applovin.exoplayer2.i.a>> list, List<Long> list2) {
        this.OV = list;
        this.RW = list2;
    }

    @Override // com.applovin.exoplayer2.i.f
    public int be(long j2) {
        int b2 = ai.b((List<? extends Comparable<? super Long>>) this.RW, Long.valueOf(j2), false, false);
        if (b2 < this.RW.size()) {
            return b2;
        }
        return -1;
    }

    @Override // com.applovin.exoplayer2.i.f
    public int lX() {
        return this.RW.size();
    }

    @Override // com.applovin.exoplayer2.i.f
    public long ej(int i2) {
        com.applovin.exoplayer2.l.a.checkArgument(i2 >= 0);
        com.applovin.exoplayer2.l.a.checkArgument(i2 < this.RW.size());
        return this.RW.get(i2).longValue();
    }

    @Override // com.applovin.exoplayer2.i.f
    public List<com.applovin.exoplayer2.i.a> bf(long j2) {
        int a2 = ai.a((List<? extends Comparable<? super Long>>) this.RW, Long.valueOf(j2), true, false);
        if (a2 == -1) {
            return Collections.emptyList();
        }
        return this.OV.get(a2);
    }
}
