package com.facebook.ads.redexgen.p284X;

import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.S7 */
/* loaded from: assets/audience_network.dex */
public class C5000S7 extends AbstractRunnableC4507K8 {
    public static byte[] A02;
    public final /* synthetic */ C37467K A00;
    public final /* synthetic */ C373271 A01;

    static {
        A02();
    }

    public static String A00(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A02, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] - i4) - 53);
        }
        return new String(copyOfRange);
    }

    public static void A02() {
        A02 = new byte[]{-126, -75, -90, -90, -91, -78, -87, -82, -89, 96, -87, -82, -92, -91, -90, -87, -82, -87, -76, -91, -84, -71};
    }

    public C5000S7(C37467K c37467k, C373271 c373271) {
        this.A00 = c37467k;
        this.A01 = c373271;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractRunnableC4507K8
    public final void A06() {
        C4964RX c4964rx;
        C4964RX c4964rx2;
        c4964rx = this.A00.A0B;
        if (c4964rx.getState() == EnumC4903QY.A02) {
            c4964rx2 = this.A00.A0B;
            if (c4964rx2.getCurrentPositionInMillis() == A00()) {
                this.A00.A0G(A00(0, 22, 11));
            }
        }
    }
}
