package com.facebook.ads.redexgen.p284X;

import android.net.Uri;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.HD */
/* loaded from: assets/audience_network.dex */
public final class C4331HD {
    public static byte[] A00;

    static {
        A03();
    }

    public static String A02(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A00, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] ^ i4) ^ 99);
        }
        return new String(copyOfRange);
    }

    public static void A03() {
        A00 = new byte[]{64, 93, 74, 122, 73, 64, 75, 10, 23, 0, 48, 29, 10, 11, 6, 29};
    }

    public static long A00(InterfaceC4330HC interfaceC4330HC) {
        return interfaceC4330HC.A5l(A02(0, 7, 70), -1L);
    }

    public static Uri A01(InterfaceC4330HC interfaceC4330HC) {
        String A5n = interfaceC4330HC.A5n(A02(7, 9, 12), null);
        if (A5n == null) {
            return null;
        }
        return Uri.parse(A5n);
    }

    public static void A04(C4332HE c4332he) {
        c4332he.A01(A02(7, 9, 12));
    }

    public static void A05(C4332HE c4332he, long j2) {
        c4332he.A02(A02(0, 7, 70), j2);
    }

    public static void A06(C4332HE c4332he, Uri uri) {
        c4332he.A03(A02(7, 9, 12), uri.toString());
    }
}
