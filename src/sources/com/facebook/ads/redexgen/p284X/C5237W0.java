package com.facebook.ads.redexgen.p284X;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.W0 */
/* loaded from: assets/audience_network.dex */
public final class C5237W0 implements InterfaceC4086D8 {
    public static byte[] A00;

    static {
        A01();
    }

    public static String A00(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A00, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] - i4) - 89);
        }
        return new String(copyOfRange);
    }

    public static void A01() {
        A00 = new byte[]{-47, -60, -65, -64, -54, -118, -68, -47, -66};
    }

    public C5237W0() {
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4086D8
    public final int A6O() {
        return MediaCodecList.getCodecCount();
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4086D8
    public final MediaCodecInfo A6P(int i2) {
        return MediaCodecList.getCodecInfoAt(i2);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4086D8
    public final boolean A94(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return A00(0, 9, 2).equals(str);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4086D8
    public final boolean AEu() {
        return false;
    }
}
