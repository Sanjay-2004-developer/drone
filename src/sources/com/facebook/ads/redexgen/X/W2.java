package com.facebook.ads.redexgen.X;

/* loaded from: assets/audience_network.dex */
public final class W2 implements InterfaceC0653Bj {
    public long A00;
    public long A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final int A05;
    public final int A06;
    public final int A07;

    public W2(int i2, int i3, int i4, int i5, int i6, int i7) {
        this.A06 = i2;
        this.A07 = i3;
        this.A02 = i4;
        this.A04 = i5;
        this.A03 = i6;
        this.A05 = i7;
    }

    public final int A00() {
        return this.A07 * this.A03 * this.A06;
    }

    public final int A01() {
        return this.A04;
    }

    public final int A02() {
        return this.A05;
    }

    public final int A03() {
        return this.A06;
    }

    public final int A04() {
        return this.A07;
    }

    public final long A05(long j2) {
        long positionOffset = Math.max(0L, j2 - this.A01);
        long j3 = 1000000 * positionOffset;
        long positionOffset2 = this.A02;
        return j3 / positionOffset2;
    }

    public final void A06(long j2, long j3) {
        this.A01 = j2;
        this.A00 = j3;
    }

    public final boolean A07() {
        return (this.A01 == 0 || this.A00 == 0) ? false : true;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0653Bj
    public final long A6k() {
        long j2 = 1000000 * (this.A00 / this.A04);
        long numFrames = this.A07;
        return j2 / numFrames;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0653Bj
    public final C0652Bi A7l(long j2) {
        int i2 = this.A04;
        long positionOffset = i2;
        long j3 = ((this.A02 * j2) / 1000000) / positionOffset;
        long positionOffset2 = i2;
        long A0E = C0804Hx.A0E(j3 * positionOffset2, 0L, this.A00 - i2);
        long j4 = this.A01 + A0E;
        long A05 = A05(j4);
        C0654Bk seekPoint = new C0654Bk(A05, j4);
        if (A05 < j2) {
            long j5 = this.A00;
            int i3 = this.A04;
            if (A0E != j5 - i3) {
                long seekTimeUs = i3 + j4;
                long seekPosition = A05(seekTimeUs);
                return new C0652Bi(seekPoint, new C0654Bk(seekPosition, seekTimeUs));
            }
        }
        return new C0652Bi(seekPoint);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0653Bj
    public final boolean A95() {
        return true;
    }
}
