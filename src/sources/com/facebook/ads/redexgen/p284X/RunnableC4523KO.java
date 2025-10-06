package com.facebook.ads.redexgen.p284X;

import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.KO */
/* loaded from: assets/audience_network.dex */
public class RunnableC4523KO implements Runnable {
    public static byte[] A01;
    public final /* synthetic */ C5371YA A00;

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

    public RunnableC4523KO(C5371YA c5371ya) {
        this.A00 = c5371ya;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            C37857y c37857y = new C37857y(A00(0, 4, 88));
            c37857y.A03(1);
            c37857y.A04(1);
            c37857y.A08(false);
            this.A00.A07().A9N(A00(4, 7, 112), C37847x.A1Y, c37857y);
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }
}
