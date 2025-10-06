package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import java.util.Arrays;

/* loaded from: assets/audience_network.dex */
public class TV implements PL {
    public static byte[] A01;
    public final /* synthetic */ TU A00;

    static {
        A01();
    }

    public static String A00(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A01, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] ^ i4) ^ 95);
        }
        return new String(copyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{29, 27, 13, 26, 11, 4, 1, 11, 3};
    }

    public TV(TU tu) {
        this.A00 = tu;
    }

    public /* synthetic */ TV(TU tu, C1090Tc c1090Tc) {
        this(tu);
    }

    @Override // com.facebook.ads.redexgen.X.PL
    public final void AAy() {
        this.A00.A0X(true, A00(0, 9, 55));
    }

    @Override // com.facebook.ads.redexgen.X.PL
    public final void ABZ() {
        AbstractC1292aS abstractC1292aS;
        InterfaceC0899Lt interfaceC0899Lt;
        MM mm;
        InterfaceC0812If interfaceC0812If;
        AbstractC1292aS abstractC1292aS2;
        PN pn;
        PN pn2;
        AbstractC1292aS abstractC1292aS3;
        YA ya;
        AbstractC1292aS abstractC1292aS4;
        YA ya2;
        abstractC1292aS = this.A00.A0G;
        if (!TextUtils.isEmpty(abstractC1292aS.A11())) {
            interfaceC0812If = this.A00.A0K;
            abstractC1292aS2 = this.A00.A0G;
            String A11 = abstractC1292aS2.A11();
            NL nl = new NL();
            pn = this.A00.A07;
            NL A03 = nl.A03(pn.getViewabilityChecker());
            pn2 = this.A00.A07;
            interfaceC0812If.A9S(A11, A03.A02(pn2.getTouchDataRecorder()).A05());
            abstractC1292aS3 = this.A00.A0G;
            C1R A0x = abstractC1292aS3.A0x();
            ya = this.A00.A0J;
            C1R.A07(A0x, ya);
            abstractC1292aS4 = this.A00.A0G;
            C2C.A00(abstractC1292aS4.A0M());
            ya2 = this.A00.A0J;
            ya2.A0E().A2g();
        }
        interfaceC0899Lt = this.A00.A0O;
        mm = this.A00.A0P;
        interfaceC0899Lt.A3z(mm.A74());
    }

    @Override // com.facebook.ads.redexgen.X.PL
    public final void ABu() {
        InterfaceC0899Lt interfaceC0899Lt;
        MM mm;
        interfaceC0899Lt = this.A00.A0O;
        mm = this.A00.A0P;
        interfaceC0899Lt.A3z(mm.A6r());
    }

    @Override // com.facebook.ads.redexgen.X.PL
    public final void ADZ() {
        InterfaceC0899Lt interfaceC0899Lt;
        interfaceC0899Lt = this.A00.A0O;
        interfaceC0899Lt.AAl(15);
    }
}
