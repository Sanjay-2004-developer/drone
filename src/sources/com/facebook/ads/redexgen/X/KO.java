package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* loaded from: assets/audience_network.dex */
public class KO implements Runnable {
    public static byte[] A01;
    public final /* synthetic */ YA A00;

    static {
        A01();
    }

    public static String A00(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A01, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] ^ i4) ^ 118);
        }
        return new String(copyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{97, 122, 125, 98, 97, 99, 104, 99, 116, 111, 101};
    }

    public KO(YA ya) {
        this.A00 = ya;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (K0.A02(this)) {
            return;
        }
        try {
            C05687y c05687y = new C05687y(A00(0, 4, 88));
            c05687y.A03(1);
            c05687y.A04(1);
            c05687y.A08(false);
            this.A00.A07().A9N(A00(4, 7, 112), C05677x.A1Y, c05687y);
        } catch (Throwable th) {
            K0.A00(th, this);
        }
    }
}
