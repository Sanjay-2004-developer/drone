package com.facebook.ads.redexgen.p284X;

import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.V9 */
/* loaded from: assets/audience_network.dex */
public final class C5187V9 extends C4304Gm {
    public static byte[] A01;
    public final String A00;

    static {
        A01();
    }

    public static String A00(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A01, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] - i4) - 23);
        }
        return new String(copyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{120, -99, -91, -112, -101, -104, -109, 79, -110, -98, -99, -93, -108, -99, -93, 79, -93, -88, -97, -108, 105, 79};
    }

    public C5187V9(String str, C4298Gg c4298Gg) {
        super(A00(0, 22, 24) + str, c4298Gg, 1);
        this.A00 = str;
    }
}
