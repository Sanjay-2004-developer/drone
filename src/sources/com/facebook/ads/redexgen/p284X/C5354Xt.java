package com.facebook.ads.redexgen.p284X;

import android.util.Log;
import java.util.Arrays;
import okio.Utf8;

/* renamed from: com.facebook.ads.redexgen.X.Xt */
/* loaded from: assets/audience_network.dex */
public class C5354Xt implements InterfaceC4513KE {
    public static byte[] A01;
    public final /* synthetic */ C5370Y9 A00;

    static {
        A01();
    }

    public static String A00(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A01, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] ^ i4) ^ 15);
        }
        return new String(copyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{68, 64, 67, 119, 102, 107, 103, 108, 97, 103, 76, 103, 118, 117, 109, 112, 105, 15, 52, Utf8.REPLACEMENT_BYTE, 34, 42, Utf8.REPLACEMENT_BYTE, 57, 46, Utf8.REPLACEMENT_BYTE, 62, 122, Utf8.REPLACEMENT_BYTE, 40, 40, 53, 40, 116, 121, 104, 123, 105, 114, 69, 105, 114, 115, Byte.MAX_VALUE, 118, 126};
    }

    public C5354Xt(C5370Y9 c5370y9) {
        this.A00 = c5370y9;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4513KE
    public final void A9E(int i2, Throwable th) {
        Log.e(A00(0, 17, 13), A00(17, 17, 85), th);
        this.A00.A07().A9M(A00(34, 12, 21), i2, new C37857y(th));
    }
}
