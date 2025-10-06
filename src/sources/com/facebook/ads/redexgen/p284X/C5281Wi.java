package com.facebook.ads.redexgen.p284X;

/* renamed from: com.facebook.ads.redexgen.X.Wi */
/* loaded from: assets/audience_network.dex */
public final class C5281Wi implements InterfaceC4027C3 {
    public final int A00;
    public final int A01;
    public final C4361Hh A02;

    public C5281Wi(C5282Wj c5282Wj) {
        C4361Hh c4361Hh = c5282Wj.A00;
        this.A02 = c4361Hh;
        c4361Hh.A0Y(12);
        this.A00 = c4361Hh.A0H();
        this.A01 = c4361Hh.A0H();
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4027C3
    public final int A7g() {
        return this.A01;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4027C3
    public final boolean A8s() {
        return this.A00 != 0;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4027C3
    public final int AEF() {
        int i2 = this.A00;
        return i2 == 0 ? this.A02.A0H() : i2;
    }
}
