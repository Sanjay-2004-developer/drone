package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.facebook.ads.redexgen.X.Xs, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C1206Xs implements InterfaceC1015Qf {
    public static byte[] A01;
    public final Y9 A00;

    static {
        A01();
    }

    public static String A00(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A01, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] - i4) - 127);
        }
        return new String(copyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{-2, -45, -20, -24, -45, -10, 21, 21, 18, -45, -8, 21, 27, 26, 15, 20, 13, -45, -6, 21, 17, 11, 20, 102, 100, 86, 99, 30, 82, 88, 86, 95, 101};
    }

    public C1206Xs(Y9 y9) {
        this.A00 = y9;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1015Qf
    public final Map<String, String> A5k(boolean z) {
        HashMap hashMap = new HashMap();
        if (!AnonymousClass62.A00().A04()) {
            hashMap.put(A00(0, 23, 39), C8S.A00().A01(this.A00, true).A0A());
        }
        hashMap.put(A00(23, 10, 114), C8W.A06(new AnonymousClass87(this.A00), this.A00, z));
        return hashMap;
    }
}
