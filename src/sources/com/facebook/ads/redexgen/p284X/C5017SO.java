package com.facebook.ads.redexgen.p284X;

import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.SO */
/* loaded from: assets/audience_network.dex */
public class C5017SO extends AbstractRunnableC4507K8 {
    public static byte[] A02;
    public static String[] A03 = {"4qrMQlq4f90xl1sy4BzZM", "TcWoGCf457Qot5JyT1l2C", "saLQkhnkoxI5nJaIrtjAxQtmEyR3", "z6v9quSHtiIGt9EK5mEYj706uJD6", "bFad0nk8xPS9ndShlqLlSujGxs36pdRI", "6trDbbUtZicDuXYkeWIP0roMCqYrQYo", "jn4cH53pZ3UPJni0h7BbN5PLusC2Bi2v", "yFv6h44bSGU1wJ6ZfOcWL3O4oMR1XmQT"};
    public final /* synthetic */ C5015SM A00;
    public final /* synthetic */ C373271 A01;

    public static String A00(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A02, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            int i6 = (copyOfRange[i5] - i4) - 118;
            if (A03[5].length() != 31) {
                throw new RuntimeException();
            }
            String[] strArr = A03;
            strArr[0] = "MzDMZ7tTu5yBCDFfOWXXt";
            strArr[1] = "2jCL4DZ8aFTQz1DFqzIUv";
            copyOfRange[i5] = (byte) i6;
        }
        return new String(copyOfRange);
    }

    public static void A02() {
        A02 = new byte[]{-68, -17, -32, -32, -33, -20, -29, -24, -31, -102, -29, -24, -34, -33, -32, -29, -24, -29, -18, -33, -26, -13};
    }

    static {
        A02();
    }

    public C5017SO(C5015SM c5015sm, C373271 c373271) {
        this.A00 = c5015sm;
        this.A01 = c373271;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractRunnableC4507K8
    public final void A06() {
        C4964RX c4964rx;
        C4964RX c4964rx2;
        InterfaceC4807P0 interfaceC4807P0;
        c4964rx = this.A00.A0I;
        if (c4964rx.getState() == EnumC4903QY.A02) {
            c4964rx2 = this.A00.A0I;
            if (c4964rx2.getCurrentPositionInMillis() == A00()) {
                interfaceC4807P0 = this.A00.A0F;
                interfaceC4807P0.ADN(A00(0, 22, 4));
            }
        }
    }
}
