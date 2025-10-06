package com.facebook.ads.redexgen.p284X;

/* renamed from: com.facebook.ads.redexgen.X.HU */
/* loaded from: assets/audience_network.dex */
public final class C4348HU {
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final int A05;
    public final int A06;
    public final long A07;

    public C4348HU(byte[] bArr, int i2) {
        C4360Hg c4360Hg = new C4360Hg(bArr);
        c4360Hg.A07(i2 * 8);
        this.A04 = c4360Hg.A04(16);
        this.A02 = c4360Hg.A04(16);
        this.A05 = c4360Hg.A04(24);
        this.A03 = c4360Hg.A04(24);
        this.A06 = c4360Hg.A04(20);
        this.A01 = c4360Hg.A04(3) + 1;
        this.A00 = c4360Hg.A04(5) + 1;
        this.A07 = ((c4360Hg.A04(4) & 15) << 32) | (c4360Hg.A04(32) & 4294967295L);
    }

    public final int A00() {
        return this.A00 * this.A06;
    }

    public final long A01() {
        return (this.A07 * 1000000) / this.A06;
    }
}
