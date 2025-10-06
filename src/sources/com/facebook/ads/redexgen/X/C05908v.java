package com.facebook.ads.redexgen.X;

import java.io.IOException;

/* renamed from: com.facebook.ads.redexgen.X.8v, reason: invalid class name and case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C05908v {
    public final int A00;
    public final C05878s A01;

    public C05908v(int i2, C05878s c05878s) {
        this.A00 = i2;
        this.A01 = c05878s;
    }

    public final int A00() {
        return this.A00;
    }

    public final int A01() throws IOException {
        return this.A01.A05();
    }

    public final C8j A02(int i2, byte[] bArr, int i3, int[] iArr, int i4) throws IOException {
        return this.A01.A06(i2, bArr, i3, iArr, i4);
    }

    public final void A03() throws IOException {
        this.A01.A07();
    }

    public final void A04() throws IOException {
        this.A01.A08();
    }

    public final boolean A05(byte[] bArr) throws IOException {
        return this.A01.A09(bArr);
    }
}
