package com.applovin.exoplayer2.p051i.p056e;

import com.applovin.exoplayer2.p051i.C1289a;
import com.applovin.exoplayer2.p051i.InterfaceC1312f;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1392ai;
import java.util.Collections;
import java.util.List;

/* renamed from: com.applovin.exoplayer2.i.e.d */
/* loaded from: classes.dex */
final class C1311d implements InterfaceC1312f {

    /* renamed from: OV */
    private final List<List<C1289a>> f4599OV;

    /* renamed from: RW */
    private final List<Long> f4600RW;

    public C1311d(List<List<C1289a>> list, List<Long> list2) {
        this.f4599OV = list;
        this.f4600RW = list2;
    }

    @Override // com.applovin.exoplayer2.p051i.InterfaceC1312f
    /* renamed from: be */
    public int mo5266be(long j2) {
        int m5875b = C1392ai.m5875b((List<? extends Comparable<? super Long>>) this.f4600RW, Long.valueOf(j2), false, false);
        if (m5875b < this.f4600RW.size()) {
            return m5875b;
        }
        return -1;
    }

    @Override // com.applovin.exoplayer2.p051i.InterfaceC1312f
    /* renamed from: lX */
    public int mo5269lX() {
        return this.f4600RW.size();
    }

    @Override // com.applovin.exoplayer2.p051i.InterfaceC1312f
    /* renamed from: ej */
    public long mo5268ej(int i2) {
        C1383a.checkArgument(i2 >= 0);
        C1383a.checkArgument(i2 < this.f4600RW.size());
        return this.f4600RW.get(i2).longValue();
    }

    @Override // com.applovin.exoplayer2.p051i.InterfaceC1312f
    /* renamed from: bf */
    public List<C1289a> mo5267bf(long j2) {
        int m5851a = C1392ai.m5851a((List<? extends Comparable<? super Long>>) this.f4600RW, Long.valueOf(j2), true, false);
        if (m5851a == -1) {
            return Collections.emptyList();
        }
        return this.f4599OV.get(m5851a);
    }
}
