package com.facebook.ads.redexgen.p284X;

import com.facebook.ads.internal.exoplayer2.thirdparty.Format;

/* renamed from: com.facebook.ads.redexgen.X.CM */
/* loaded from: assets/audience_network.dex */
public final class C4042CM {
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final long A04;
    public final long A05;
    public final long A06;
    public final Format A07;
    public final long[] A08;
    public final long[] A09;
    public final C4043CN[] A0A;

    public C4042CM(int i2, int i3, long j2, long j3, long j4, Format format, int i4, C4043CN[] c4043cnArr, int i5, long[] jArr, long[] jArr2) {
        this.A00 = i2;
        this.A03 = i3;
        this.A06 = j2;
        this.A05 = j3;
        this.A04 = j4;
        this.A07 = format;
        this.A02 = i4;
        this.A0A = c4043cnArr;
        this.A01 = i5;
        this.A08 = jArr;
        this.A09 = jArr2;
    }

    public final C4043CN A00(int i2) {
        C4043CN[] c4043cnArr = this.A0A;
        if (c4043cnArr == null) {
            return null;
        }
        return c4043cnArr[i2];
    }
}
