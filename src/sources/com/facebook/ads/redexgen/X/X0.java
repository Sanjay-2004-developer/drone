package com.facebook.ads.redexgen.X;

/* loaded from: assets/audience_network.dex */
public final class X0 implements InterfaceC0653Bj {
    public final long A00;
    public final C0652Bi A01;

    public X0(long j2) {
        this(j2, 0L);
    }

    public X0(long j2, long j3) {
        this.A00 = j2;
        this.A01 = new C0652Bi(j3 == 0 ? C0654Bk.A03 : new C0654Bk(0L, j3));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0653Bj
    public final long A6k() {
        return this.A00;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0653Bj
    public final C0652Bi A7l(long j2) {
        return this.A01;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0653Bj
    public final boolean A95() {
        return false;
    }
}
