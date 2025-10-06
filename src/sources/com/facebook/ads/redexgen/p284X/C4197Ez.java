package com.facebook.ads.redexgen.p284X;

import java.util.Arrays;
import java.util.List;
import org.json.JSONObject;

/* renamed from: com.facebook.ads.redexgen.X.Ez */
/* loaded from: assets/audience_network.dex */
public final class C4197Ez extends AbstractC5510aS {
    public static byte[] A00 = null;
    public static String[] A01 = {"jMc", "F9KJU5nWCxEJfH1MtrJPQ98rlg2xhqhb", "7jNlYgKw34wypv3TsOCVRM97qni1IFkS", "W5gvHzH3tQhCbbf1Q7sr07NWbFeRHxz0", "QDsxhdyObZs2LD8uuSUlwesP8VUImdt4", "RqkZZA1TQwwc7Sj8gFRGBwQRvCLKOG1p", "3", "FXFS7BhAGvbRYPXLgdilxhgSLH2Ol13Z"};
    public static final long serialVersionUID = 5751287062553772012L;

    public static String A03(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A00, i2, i2 + i3);
        int i5 = 0;
        while (true) {
            int length = copyOfRange.length;
            if (A01[0].length() == 16) {
                throw new RuntimeException();
            }
            A01[0] = "basKOcZiobbMvO07tra14WeVIAzrAzDF";
            if (i5 >= length) {
                return new String(copyOfRange);
            }
            copyOfRange[i5] = (byte) ((copyOfRange[i5] - i4) - 105);
            i5++;
        }
    }

    public static void A04() {
        A00 = new byte[]{5, -8, 11, 0, 13, -4};
    }

    static {
        A04();
    }

    public C4197Ez(List<C33831D> list) {
        super(list);
    }

    public static C4197Ez A02(JSONObject jSONObject, C5371YA c5371ya) {
        C4197Ez c4197Ez = new C4197Ez(AbstractC5510aS.A08(jSONObject, c5371ya, new C5506aO()));
        c4197Ez.A15(jSONObject);
        c4197Ez.A0Z(A03(0, 6, 46));
        return c4197Ez;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC33821C
    public final int A0F() {
        return 0;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC33821C
    public final int A0G() {
        return 0;
    }
}
