package com.applovin.exoplayer2.p051i.p060i;

import com.applovin.exoplayer2.p051i.C1289a;
import com.applovin.exoplayer2.p051i.InterfaceC1312f;
import com.applovin.exoplayer2.p063l.C1383a;
import java.util.Collections;
import java.util.List;

/* renamed from: com.applovin.exoplayer2.i.i.b */
/* loaded from: classes.dex */
final class C1329b implements InterfaceC1312f {

    /* renamed from: OV */
    private final List<C1289a> f4687OV;

    @Override // com.applovin.exoplayer2.p051i.InterfaceC1312f
    /* renamed from: be */
    public int mo5266be(long j2) {
        return j2 < 0 ? 0 : -1;
    }

    @Override // com.applovin.exoplayer2.p051i.InterfaceC1312f
    /* renamed from: lX */
    public int mo5269lX() {
        return 1;
    }

    public C1329b(List<C1289a> list) {
        this.f4687OV = Collections.unmodifiableList(list);
    }

    @Override // com.applovin.exoplayer2.p051i.InterfaceC1312f
    /* renamed from: ej */
    public long mo5268ej(int i2) {
        C1383a.checkArgument(i2 == 0);
        return 0L;
    }

    @Override // com.applovin.exoplayer2.p051i.InterfaceC1312f
    /* renamed from: bf */
    public List<C1289a> mo5267bf(long j2) {
        return j2 >= 0 ? this.f4687OV : Collections.emptyList();
    }
}
