package com.facebook.ads.redexgen.p284X;

/* renamed from: com.facebook.ads.redexgen.X.X0 */
/* loaded from: assets/audience_network.dex */
public final class C5299X0 implements InterfaceC4012Bj {
    public final long A00;
    public final C4011Bi A01;

    public C5299X0(long j2) {
        this(j2, 0L);
    }

    public C5299X0(long j2, long j3) {
        this.A00 = j2;
        this.A01 = new C4011Bi(j3 == 0 ? C4013Bk.A03 : new C4013Bk(0L, j3));
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4012Bj
    public final long A6k() {
        return this.A00;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4012Bj
    public final C4011Bi A7l(long j2) {
        return this.A01;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4012Bj
    public final boolean A95() {
        return false;
    }
}
