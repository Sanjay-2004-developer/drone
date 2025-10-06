package com.facebook.ads.redexgen.p284X;

import java.util.Arrays;
import kotlin.p433io.encoding.Base64;
import okio.Utf8;

/* renamed from: com.facebook.ads.redexgen.X.SZ */
/* loaded from: assets/audience_network.dex */
public class C5028SZ extends AbstractRunnableC4507K8 {
    public static byte[] A01;
    public final /* synthetic */ C4780OZ A00;

    static {
        A02();
    }

    public static String A00(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A01, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] ^ i4) ^ 41);
        }
        return new String(copyOfRange);
    }

    public static void A02() {
        A01 = new byte[]{5, 58, 55, 54, 60, 115, Base64.padSymbol, 54, 37, 54, 33, 115, 32, 39, 50, 33, 39, 54, 55, 115, 35, Utf8.REPLACEMENT_BYTE, 50, 42, 58, Base64.padSymbol, 52};
    }

    public C5028SZ(C4780OZ c4780oz) {
        this.A00 = c4780oz;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractRunnableC4507K8
    public final void A06() {
        boolean z;
        z = this.A00.A04;
        if (!z) {
            this.A00.A0I(A00(0, 27, 122));
        }
    }
}
