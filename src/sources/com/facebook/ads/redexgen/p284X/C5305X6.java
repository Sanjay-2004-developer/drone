package com.facebook.ads.redexgen.p284X;

import android.media.MediaCrypto;

/* renamed from: com.facebook.ads.redexgen.X.X6 */
/* loaded from: assets/audience_network.dex */
public final class C5305X6 implements InterfaceC3990BL {
    public final MediaCrypto A00;
    public final boolean A01;

    public final MediaCrypto A00() {
        return this.A00;
    }

    public final boolean A01(String str) {
        return !this.A01 && this.A00.requiresSecureDecoderComponent(str);
    }
}
