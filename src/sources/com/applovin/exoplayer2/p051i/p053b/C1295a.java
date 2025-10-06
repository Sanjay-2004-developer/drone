package com.applovin.exoplayer2.p051i.p053b;

import com.applovin.exoplayer2.p051i.AbstractC1301d;
import com.applovin.exoplayer2.p051i.InterfaceC1312f;
import com.applovin.exoplayer2.p063l.C1417y;
import java.util.List;

/* renamed from: com.applovin.exoplayer2.i.b.a */
/* loaded from: classes.dex */
public final class C1295a extends AbstractC1301d {

    /* renamed from: Ql */
    private final C1296b f4483Ql;

    public C1295a(List<byte[]> list) {
        super("DvbDecoder");
        C1417y c1417y = new C1417y(list.get(0));
        this.f4483Ql = new C1296b(c1417y.m6099pp(), c1417y.m6099pp());
    }

    @Override // com.applovin.exoplayer2.p051i.AbstractC1301d
    /* renamed from: c */
    protected InterfaceC1312f mo5271c(byte[] bArr, int i2, boolean z) {
        if (z) {
            this.f4483Ql.m5288Y();
        }
        return new C1297c(this.f4483Ql.m5289h(bArr, i2));
    }
}
