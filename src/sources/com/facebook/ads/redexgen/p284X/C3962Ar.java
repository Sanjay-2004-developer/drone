package com.facebook.ads.redexgen.p284X;

import android.media.MediaCodec;

/* renamed from: com.facebook.ads.redexgen.X.Ar */
/* loaded from: assets/audience_network.dex */
public final class C3962Ar {
    public final MediaCodec.CryptoInfo.Pattern A00;
    public final MediaCodec.CryptoInfo A01;

    public C3962Ar(MediaCodec.CryptoInfo cryptoInfo) {
        this.A01 = cryptoInfo;
        this.A00 = new MediaCodec.CryptoInfo.Pattern(0, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A00(int i2, int i3) {
        this.A00.set(i2, i3);
        this.A01.setPattern(this.A00);
    }
}
