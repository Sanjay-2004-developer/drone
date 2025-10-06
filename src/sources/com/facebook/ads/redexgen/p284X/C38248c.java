package com.facebook.ads.redexgen.p284X;

import java.io.IOException;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.8c */
/* loaded from: assets/audience_network.dex */
public final class C38248c {
    public static byte[] A00;

    static {
        A03();
    }

    public static String A02(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A00, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] - i4) - 51);
        }
        return new String(copyOfRange);
    }

    public static void A03() {
        A00 = new byte[]{-2, -15, -17, -5, -2, -16, -21, -16, -19, 0, -19, -18, -19, -1, -15};
    }

    public static InterfaceC38268e A00(C5370Y9 c5370y9) {
        try {
            return new C5335Xa(c5370y9);
        } catch (IOException e2) {
            c5370y9.A07().A9M(A02(0, 15, 89), C37847x.A2J, new C37857y(e2));
            return new C5338Xd();
        }
    }

    public static C4122Dm A01(C5370Y9 c5370y9) {
        return new C4122Dm(c5370y9);
    }
}
