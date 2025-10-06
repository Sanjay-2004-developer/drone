package com.facebook.ads.redexgen.p284X;

import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.TW */
/* loaded from: assets/audience_network.dex */
public class C5087TW implements InterfaceC4545Km {
    public static byte[] A01;
    public static String[] A02 = {"XQ6pDaA1rZEM", "XoeGOYiSv0w2M1U1qXC2kK0WxpTFbq6C", "goNPtYs5sZFfNSJyOgs171oDuCl7t69H", "IBRmsKraW8ihcuaNuynFKjmRlH", "udOMyB", "k9bLdXox5SSCuqwZoRmzAy5kJm", "rLCACxpviKCtWgunDsmekf59Ef0kXw8R", "IiDilnQTvcIperbA6lCpmy3utrrmGEhT"};
    public final /* synthetic */ C5085TU A00;

    public static String A00(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A01, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] - i4) - 68);
        }
        return new String(copyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{-32, -8, -22, -24, -8, -30};
    }

    static {
        A01();
    }

    public C5087TW(C5085TU c5085tu) {
        this.A00 = c5085tu;
    }

    public /* synthetic */ C5087TW(C5085TU c5085tu, C5093Tc c5093Tc) {
        this(c5085tu);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x003e  */
    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4545Km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void AAv() {
        /*
            r5 = this;
            com.facebook.ads.redexgen.X.TU r0 = r5.A00
            com.facebook.ads.redexgen.X.Ls r3 = r0.A0Y
            r2 = 0
            r1 = 0
            r0 = 7
            java.lang.String r0 = A00(r2, r1, r0)
            r3.setToolbarActionMessage(r0)
            com.facebook.ads.redexgen.X.TU r0 = r5.A00
            com.facebook.ads.redexgen.p284X.C5085TU.A0S(r0)
            com.facebook.ads.redexgen.X.TU r0 = r5.A00
            boolean r0 = com.facebook.ads.redexgen.p284X.C5085TU.A0d(r0)
            r3 = 0
            if (r0 == 0) goto L44
            com.facebook.ads.redexgen.X.TU r0 = r5.A00
            boolean r0 = com.facebook.ads.redexgen.p284X.C5085TU.A0i(r0)
            if (r0 == 0) goto L44
            com.facebook.ads.redexgen.X.TU r0 = r5.A00
            com.facebook.ads.redexgen.X.Ls r1 = r0.A0Y
            r0 = 1
            r1.setToolbarActionMode(r0)
        L2c:
            com.facebook.ads.redexgen.X.TU r0 = r5.A00
            boolean r4 = com.facebook.ads.redexgen.p284X.C5085TU.A0h(r0)
            java.lang.String[] r1 = com.facebook.ads.redexgen.p284X.C5087TW.A02
            r0 = 4
            r0 = r1[r0]
            int r1 = r0.length()
            r0 = 6
            if (r1 == r0) goto L4c
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        L44:
            com.facebook.ads.redexgen.X.TU r0 = r5.A00
            com.facebook.ads.redexgen.X.Ls r0 = r0.A0Y
            r0.setToolbarActionMode(r3)
            goto L2c
        L4c:
            java.lang.String[] r2 = com.facebook.ads.redexgen.p284X.C5087TW.A02
            java.lang.String r1 = "RNuzR8"
            r0 = 4
            r2[r0] = r1
            if (r4 != 0) goto L6d
            com.facebook.ads.redexgen.X.TU r1 = r5.A00
            r0 = 500(0x1f4, float:7.0E-43)
            com.facebook.ads.redexgen.p284X.C4590LV.A0U(r1, r0)
            com.facebook.ads.redexgen.X.TU r0 = r5.A00
            com.facebook.ads.redexgen.X.T3 r0 = com.facebook.ads.redexgen.p284X.C5085TU.A0A(r0)
            if (r0 == 0) goto L6d
            com.facebook.ads.redexgen.X.TU r0 = r5.A00
            com.facebook.ads.redexgen.X.T3 r0 = com.facebook.ads.redexgen.p284X.C5085TU.A0A(r0)
            com.facebook.ads.redexgen.p284X.C4590LV.A0N(r0, r3)
        L6d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.p284X.C5087TW.AAv():void");
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4545Km
    public final void ACZ(float f2) {
        boolean z;
        C34051Z c34051z;
        boolean z2;
        AbstractC5510aS abstractC5510aS;
        float A03;
        AbstractC5510aS abstractC5510aS2;
        AbstractC5510aS abstractC5510aS3;
        boolean z3;
        AbstractC5510aS abstractC5510aS4;
        boolean z4;
        AbstractC5510aS abstractC5510aS5;
        this.A00.A0Q((int) f2);
        z = this.A00.A0X;
        if (!z) {
            c34051z = this.A00.A0H;
            float percentage = 1.0f - (f2 / c34051z.A07());
            this.A00.A0Y.setProgress(100.0f * percentage);
            return;
        }
        z2 = this.A00.A0C;
        if (z2) {
            abstractC5510aS4 = this.A00.A0G;
            A03 = 1.0f - (f2 / abstractC5510aS4.A0v().A0D().A02());
            z4 = this.A00.A0F;
            if (z4 || A03 < 1.0f) {
                this.A00.A0F = false;
                abstractC5510aS5 = this.A00.A0G;
                String A022 = abstractC5510aS5.A10().A02();
                String[] strArr = A02;
                if (strArr[1].charAt(20) != strArr[6].charAt(20)) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A02;
                strArr2[0] = "16sMGD3KF8iI";
                strArr2[5] = "yItCOMUcMHVXea4ql8lykvs7qx";
                String rewardMessage = A022.replace(A00(0, 6, 65), String.valueOf((int) f2));
                this.A00.A0Y.setToolbarActionMessage(rewardMessage);
            } else {
                this.A00.A0F = true;
                this.A00.A0Y.setToolbarActionMessage(A00(0, 0, 7));
            }
        } else {
            abstractC5510aS = this.A00.A0G;
            A03 = 1.0f - (f2 / abstractC5510aS.A0v().A0D().A03());
        }
        this.A00.A0Y.setProgress(100.0f * A03);
        abstractC5510aS2 = this.A00.A0G;
        float A023 = abstractC5510aS2.A0v().A0D().A02() - f2;
        abstractC5510aS3 = this.A00.A0G;
        float percentageOfReward = abstractC5510aS3.A0v().A0D().A03();
        boolean z5 = A023 >= percentageOfReward;
        z3 = this.A00.A0F;
        if (!z3 && z5) {
            this.A00.A0Y.setToolbarActionMode(1);
        }
    }
}
