package com.facebook.ads.redexgen.p284X;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.Vz */
/* loaded from: assets/audience_network.dex */
public final class C5236Vz implements InterfaceC4086D8 {
    public static byte[] A02;
    public MediaCodecInfo[] A00;
    public final int A01;

    static {
        A02();
    }

    public static String A00(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A02, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] - i4) - 45);
        }
        return new String(copyOfRange);
    }

    public static void A02() {
        A02 = new byte[]{3, -11, -13, 5, 2, -11, -67, 0, -4, -15, 9, -14, -15, -13, -5};
    }

    public C5236Vz(boolean z) {
        this.A01 = z ? 1 : 0;
    }

    private void A01() {
        if (this.A00 == null) {
            this.A00 = new MediaCodecList(this.A01).getCodecInfos();
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4086D8
    public final int A6O() {
        A01();
        return this.A00.length;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4086D8
    public final MediaCodecInfo A6P(int i2) {
        A01();
        return this.A00[i2];
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4086D8
    public final boolean A94(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported(A00(0, 15, 99));
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4086D8
    public final boolean AEu() {
        return true;
    }
}
