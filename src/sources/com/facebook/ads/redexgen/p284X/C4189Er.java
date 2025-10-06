package com.facebook.ads.redexgen.p284X;

/* renamed from: com.facebook.ads.redexgen.X.Er */
/* loaded from: assets/audience_network.dex */
public final class C4189Er {
    public C4189Er A00;
    public C4285GT A01;
    public boolean A02;
    public final long A03;
    public final long A04;

    public C4189Er(long j2, int i2) {
        this.A04 = j2;
        this.A03 = i2 + j2;
    }

    public final int A00(long j2) {
        return ((int) (j2 - this.A04)) + this.A01.A00;
    }

    public final C4189Er A01() {
        this.A01 = null;
        C4189Er c4189Er = this.A00;
        this.A00 = null;
        return c4189Er;
    }

    public final void A02(C4285GT c4285gt, C4189Er c4189Er) {
        this.A01 = c4285gt;
        this.A00 = c4189Er;
        this.A02 = true;
    }
}
