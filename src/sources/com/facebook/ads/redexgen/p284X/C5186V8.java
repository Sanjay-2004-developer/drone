package com.facebook.ads.redexgen.p284X;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* renamed from: com.facebook.ads.redexgen.X.V8 */
/* loaded from: assets/audience_network.dex */
public final class C5186V8 extends C4304Gm {
    public static byte[] A02;
    public final int A00;
    public final Map<String, List<String>> A01;

    static {
        A01();
    }

    public static String A00(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A02, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] ^ i4) ^ 27);
        }
        return new String(copyOfRange);
    }

    public static void A01() {
        A02 = new byte[]{48, 7, 17, 18, 13, 12, 17, 7, 66, 1, 13, 6, 7, 88, 66};
    }

    public C5186V8(int i2, Map<String, List<String>> map, C4298Gg c4298Gg) {
        super(A00(0, 15, 121) + i2, c4298Gg, 1);
        this.A00 = i2;
        this.A01 = map;
    }
}
