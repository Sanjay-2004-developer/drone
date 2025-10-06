package com.applovin.exoplayer2.p051i.p058g;

import com.applovin.exoplayer2.p051i.C1289a;
import com.applovin.exoplayer2.p051i.InterfaceC1312f;
import com.applovin.exoplayer2.p063l.C1392ai;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* renamed from: com.applovin.exoplayer2.i.g.h */
/* loaded from: classes.dex */
final class C1323h implements InterfaceC1312f {

    /* renamed from: Tb */
    private final C1319d f4671Tb;

    /* renamed from: Tc */
    private final long[] f4672Tc;

    /* renamed from: Td */
    private final Map<String, C1322g> f4673Td;

    /* renamed from: Te */
    private final Map<String, C1320e> f4674Te;

    /* renamed from: Tf */
    private final Map<String, String> f4675Tf;

    public C1323h(C1319d c1319d, Map<String, C1322g> map, Map<String, C1320e> map2, Map<String, String> map3) {
        this.f4671Tb = c1319d;
        this.f4674Te = map2;
        this.f4675Tf = map3;
        this.f4673Td = map != null ? Collections.unmodifiableMap(map) : Collections.emptyMap();
        this.f4672Tc = c1319d.m5370mF();
    }

    @Override // com.applovin.exoplayer2.p051i.InterfaceC1312f
    /* renamed from: be */
    public int mo5266be(long j2) {
        int m5877b = C1392ai.m5877b(this.f4672Tc, j2, false, false);
        if (m5877b < this.f4672Tc.length) {
            return m5877b;
        }
        return -1;
    }

    @Override // com.applovin.exoplayer2.p051i.InterfaceC1312f
    /* renamed from: lX */
    public int mo5269lX() {
        return this.f4672Tc.length;
    }

    @Override // com.applovin.exoplayer2.p051i.InterfaceC1312f
    /* renamed from: ej */
    public long mo5268ej(int i2) {
        return this.f4672Tc[i2];
    }

    @Override // com.applovin.exoplayer2.p051i.InterfaceC1312f
    /* renamed from: bf */
    public List<C1289a> mo5267bf(long j2) {
        return this.f4671Tb.m5365a(j2, this.f4673Td, this.f4674Te, this.f4675Tf);
    }
}
