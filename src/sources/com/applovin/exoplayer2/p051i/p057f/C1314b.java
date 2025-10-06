package com.applovin.exoplayer2.p051i.p057f;

import com.applovin.exoplayer2.p051i.C1289a;
import com.applovin.exoplayer2.p051i.InterfaceC1312f;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1392ai;
import java.util.Collections;
import java.util.List;

/* renamed from: com.applovin.exoplayer2.i.f.b */
/* loaded from: classes.dex */
final class C1314b implements InterfaceC1312f {

    /* renamed from: Sb */
    private final C1289a[] f4605Sb;

    /* renamed from: Sc */
    private final long[] f4606Sc;

    public C1314b(C1289a[] c1289aArr, long[] jArr) {
        this.f4605Sb = c1289aArr;
        this.f4606Sc = jArr;
    }

    @Override // com.applovin.exoplayer2.p051i.InterfaceC1312f
    /* renamed from: be */
    public int mo5266be(long j2) {
        int m5877b = C1392ai.m5877b(this.f4606Sc, j2, false, false);
        if (m5877b < this.f4606Sc.length) {
            return m5877b;
        }
        return -1;
    }

    @Override // com.applovin.exoplayer2.p051i.InterfaceC1312f
    /* renamed from: lX */
    public int mo5269lX() {
        return this.f4606Sc.length;
    }

    @Override // com.applovin.exoplayer2.p051i.InterfaceC1312f
    /* renamed from: ej */
    public long mo5268ej(int i2) {
        C1383a.checkArgument(i2 >= 0);
        C1383a.checkArgument(i2 < this.f4606Sc.length);
        return this.f4606Sc[i2];
    }

    @Override // com.applovin.exoplayer2.p051i.InterfaceC1312f
    /* renamed from: bf */
    public List<C1289a> mo5267bf(long j2) {
        int m5853a = C1392ai.m5853a(this.f4606Sc, j2, true, false);
        if (m5853a == -1 || this.f4605Sb[m5853a] == C1289a.f4351NV) {
            return Collections.emptyList();
        }
        return Collections.singletonList(this.f4605Sb[m5853a]);
    }
}
