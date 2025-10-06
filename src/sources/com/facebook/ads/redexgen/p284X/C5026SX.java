package com.facebook.ads.redexgen.p284X;

import java.util.Arrays;
import okio.Utf8;

/* renamed from: com.facebook.ads.redexgen.X.SX */
/* loaded from: assets/audience_network.dex */
public class C5026SX extends AbstractRunnableC4507K8 {
    public static byte[] A02;
    public final /* synthetic */ C4780OZ A00;
    public final /* synthetic */ C373271 A01;

    static {
        A02();
    }

    public static String A00(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A02, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] ^ i4) ^ 46);
        }
        return new String(copyOfRange);
    }

    public static void A02() {
        A02 = new byte[]{93, 106, 121, 121, 122, 109, 118, 113, 120, Utf8.REPLACEMENT_BYTE, 118, 113, 123, 122, 121, 118, 113, 118, 107, 122, 115, 102};
    }

    public C5026SX(C4780OZ c4780oz, C373271 c373271) {
        this.A00 = c4780oz;
        this.A01 = c373271;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractRunnableC4507K8
    public final void A06() {
        C4964RX c4964rx;
        C4964RX c4964rx2;
        c4964rx = this.A00.A0D;
        if (c4964rx.getState() == EnumC4903QY.A02) {
            c4964rx2 = this.A00.A0D;
            if (c4964rx2.getCurrentPositionInMillis() == A00()) {
                this.A00.A0I(A00(0, 22, 49));
            }
        }
    }
}
