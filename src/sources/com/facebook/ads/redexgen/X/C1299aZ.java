package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.aZ, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C1299aZ extends K8 {
    public static byte[] A01;
    public final /* synthetic */ C1298aY A00;

    static {
        A02();
    }

    public static String A00(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A01, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] - i4) - 95);
        }
        return new String(copyOfRange);
    }

    public static void A02() {
        A01 = new byte[]{-20, -29, -8, -29, -11, -27, -12, -21, -14, -10, -68};
    }

    public C1299aZ(C1298aY c1298aY) {
        this.A00 = c1298aY;
    }

    @Override // com.facebook.ads.redexgen.X.K8
    public final void A06() {
        YA ya;
        NB nb;
        C1300aa c1300aa;
        ya = this.A00.A02;
        ya.A0E().AGJ();
        nb = this.A00.A04;
        StringBuilder append = new StringBuilder().append(A00(0, 11, 35));
        c1300aa = this.A00.A00;
        nb.loadUrl(append.append(c1300aa.A03()).toString());
    }
}
