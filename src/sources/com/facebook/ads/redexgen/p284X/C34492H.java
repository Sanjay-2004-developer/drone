package com.facebook.ads.redexgen.p284X;

import com.facebook.ads.internal.util.process.ProcessUtils;
import java.util.Arrays;
import kotlin.p433io.encoding.Base64;
import okio.Utf8;

/* renamed from: com.facebook.ads.redexgen.X.2H */
/* loaded from: assets/audience_network.dex */
public final class C34492H {
    public static C34482G A00;
    public static byte[] A01;

    static {
        A02();
    }

    public static String A01(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A01, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] ^ i4) ^ 45);
        }
        return new String(copyOfRange);
    }

    public static void A02() {
        A01 = new byte[]{58, 54, 52, 119, Utf8.REPLACEMENT_BYTE, 56, 58, 60, 59, 54, 54, 50, 119, 56, Base64.padSymbol, 42, 119, 24, 29, 6, 11, 28, 9, 22, 11, 13, 16, 23, 30, 6, 26, 22, 23, 31, 16, 30};
    }

    public static C34482G A00(C5370Y9 c5370y9) {
        if (A00 == null) {
            synchronized (C34482G.class) {
                if (A00 == null) {
                    A00 = new C34482G(new C5458Zc(c5370y9.getSharedPreferences(ProcessUtils.getProcessSpecificName(A01(0, 36, 116), c5370y9), 0)));
                }
            }
        }
        return A00;
    }
}
