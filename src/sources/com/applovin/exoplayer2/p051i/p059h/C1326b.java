package com.applovin.exoplayer2.p051i.p059h;

import com.applovin.exoplayer2.p051i.C1289a;
import com.applovin.exoplayer2.p051i.InterfaceC1312f;
import com.applovin.exoplayer2.p063l.C1383a;
import java.util.Collections;
import java.util.List;

/* renamed from: com.applovin.exoplayer2.i.h.b */
/* loaded from: classes.dex */
final class C1326b implements InterfaceC1312f {

    /* renamed from: Tn */
    public static final C1326b f4683Tn = new C1326b();

    /* renamed from: OV */
    private final List<C1289a> f4684OV;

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

    public C1326b(C1289a c1289a) {
        this.f4684OV = Collections.singletonList(c1289a);
    }

    private C1326b() {
        this.f4684OV = Collections.emptyList();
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
        return j2 >= 0 ? this.f4684OV : Collections.emptyList();
    }
}
