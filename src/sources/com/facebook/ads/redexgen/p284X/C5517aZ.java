package com.facebook.ads.redexgen.p284X;

import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.aZ */
/* loaded from: assets/audience_network.dex */
public class C5517aZ extends AbstractRunnableC4507K8 {
    public static byte[] A01;
    public final /* synthetic */ C5516aY A00;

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

    public C5517aZ(C5516aY c5516aY) {
        this.A00 = c5516aY;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractRunnableC4507K8
    public final void A06() {
        C5371YA c5371ya;
        AbstractC4694NB abstractC4694NB;
        C5518aa c5518aa;
        c5371ya = this.A00.A02;
        c5371ya.A0E().AGJ();
        abstractC4694NB = this.A00.A04;
        StringBuilder append = new StringBuilder().append(A00(0, 11, 35));
        c5518aa = this.A00.A00;
        abstractC4694NB.loadUrl(append.append(c5518aa.A03()).toString());
    }
}
