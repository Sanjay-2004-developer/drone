package com.applovin.exoplayer2.p051i;

import com.applovin.exoplayer2.p024c.AbstractC0947i;
import com.applovin.exoplayer2.p063l.C1383a;
import java.util.List;

/* renamed from: com.applovin.exoplayer2.i.k */
/* loaded from: classes.dex */
public abstract class AbstractC1338k extends AbstractC0947i implements InterfaceC1312f {

    /* renamed from: Ou */
    private InterfaceC1312f f4741Ou;

    /* renamed from: dD */
    private long f4742dD;

    /* renamed from: a */
    public void m5510a(long j2, InterfaceC1312f interfaceC1312f, long j3) {
        this.f2315rJ = j2;
        this.f4741Ou = interfaceC1312f;
        if (j3 == Long.MAX_VALUE) {
            j3 = this.f2315rJ;
        }
        this.f4742dD = j3;
    }

    @Override // com.applovin.exoplayer2.p051i.InterfaceC1312f
    /* renamed from: lX */
    public int mo5269lX() {
        return ((InterfaceC1312f) C1383a.checkNotNull(this.f4741Ou)).mo5269lX();
    }

    @Override // com.applovin.exoplayer2.p051i.InterfaceC1312f
    /* renamed from: ej */
    public long mo5268ej(int i2) {
        return ((InterfaceC1312f) C1383a.checkNotNull(this.f4741Ou)).mo5268ej(i2) + this.f4742dD;
    }

    @Override // com.applovin.exoplayer2.p051i.InterfaceC1312f
    /* renamed from: be */
    public int mo5266be(long j2) {
        return ((InterfaceC1312f) C1383a.checkNotNull(this.f4741Ou)).mo5266be(j2 - this.f4742dD);
    }

    @Override // com.applovin.exoplayer2.p051i.InterfaceC1312f
    /* renamed from: bf */
    public List<C1289a> mo5267bf(long j2) {
        return ((InterfaceC1312f) C1383a.checkNotNull(this.f4741Ou)).mo5267bf(j2 - this.f4742dD);
    }

    @Override // com.applovin.exoplayer2.p024c.AbstractC0939a
    public void clear() {
        super.clear();
        this.f4741Ou = null;
    }
}
