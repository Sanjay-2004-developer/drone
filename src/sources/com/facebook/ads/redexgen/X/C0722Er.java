package com.facebook.ads.redexgen.X;

/* renamed from: com.facebook.ads.redexgen.X.Er, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0722Er {
    public C0722Er A00;
    public GT A01;
    public boolean A02;
    public final long A03;
    public final long A04;

    public C0722Er(long j2, int i2) {
        this.A04 = j2;
        this.A03 = i2 + j2;
    }

    public final int A00(long j2) {
        return ((int) (j2 - this.A04)) + this.A01.A00;
    }

    public final C0722Er A01() {
        this.A01 = null;
        C0722Er c0722Er = this.A00;
        this.A00 = null;
        return c0722Er;
    }

    public final void A02(GT gt, C0722Er c0722Er) {
        this.A01 = gt;
        this.A00 = c0722Er;
        this.A02 = true;
    }
}
