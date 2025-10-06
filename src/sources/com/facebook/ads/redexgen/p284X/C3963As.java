package com.facebook.ads.redexgen.p284X;

import android.media.MediaCodec;

/* renamed from: com.facebook.ads.redexgen.X.As */
/* loaded from: assets/audience_network.dex */
public final class C3963As {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public byte[] A04;
    public byte[] A05;
    public int[] A06;
    public int[] A07;
    public final MediaCodec.CryptoInfo A08;
    public final C3962Ar A09;

    public C3963As() {
        MediaCodec.CryptoInfo A00 = C4377Hx.A02 >= 16 ? A00() : null;
        this.A08 = A00;
        this.A09 = C4377Hx.A02 >= 24 ? new C3962Ar(A00) : null;
    }

    private MediaCodec.CryptoInfo A00() {
        return new MediaCodec.CryptoInfo();
    }

    private void A01() {
        this.A08.numSubSamples = this.A03;
        this.A08.numBytesOfClearData = this.A06;
        this.A08.numBytesOfEncryptedData = this.A07;
        this.A08.key = this.A05;
        this.A08.iv = this.A04;
        this.A08.mode = this.A02;
        if (C4377Hx.A02 >= 24) {
            this.A09.A00(this.A01, this.A00);
        }
    }

    public final MediaCodec.CryptoInfo A02() {
        return this.A08;
    }

    public final void A03(int i2, int[] iArr, int[] iArr2, byte[] bArr, byte[] bArr2, int i3, int i4, int i5) {
        this.A03 = i2;
        this.A06 = iArr;
        this.A07 = iArr2;
        this.A05 = bArr;
        this.A04 = bArr2;
        this.A02 = i3;
        this.A01 = i4;
        this.A00 = i5;
        if (C4377Hx.A02 >= 16) {
            A01();
        }
    }
}
