package com.facebook.ads.redexgen.p284X;

import android.text.TextUtils;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.TV */
/* loaded from: assets/audience_network.dex */
public class C5086TV implements InterfaceC4828PL {
    public static byte[] A01;
    public final /* synthetic */ C5085TU A00;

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

    public C5086TV(C5085TU c5085tu) {
        this.A00 = c5085tu;
    }

    public /* synthetic */ C5086TV(C5085TU c5085tu, C5093Tc c5093Tc) {
        this(c5085tu);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4828PL
    public final void AAy() {
        this.A00.A0X(true, A00(0, 9, 55));
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4828PL
    public final void ABZ() {
        AbstractC5510aS abstractC5510aS;
        InterfaceC4614Lt interfaceC4614Lt;
        InterfaceC4643MM interfaceC4643MM;
        InterfaceC4419If interfaceC4419If;
        AbstractC5510aS abstractC5510aS2;
        C4830PN c4830pn;
        C4830PN c4830pn2;
        AbstractC5510aS abstractC5510aS3;
        C5371YA c5371ya;
        AbstractC5510aS abstractC5510aS4;
        C5371YA c5371ya2;
        abstractC5510aS = this.A00.A0G;
        if (!TextUtils.isEmpty(abstractC5510aS.A11())) {
            interfaceC4419If = this.A00.A0K;
            abstractC5510aS2 = this.A00.A0G;
            String A11 = abstractC5510aS2.A11();
            C4704NL c4704nl = new C4704NL();
            c4830pn = this.A00.A07;
            C4704NL A03 = c4704nl.A03(c4830pn.getViewabilityChecker());
            c4830pn2 = this.A00.A07;
            interfaceC4419If.A9S(A11, A03.A02(c4830pn2.getTouchDataRecorder()).A05());
            abstractC5510aS3 = this.A00.A0G;
            C33971R A0x = abstractC5510aS3.A0x();
            c5371ya = this.A00.A0J;
            C33971R.A07(A0x, c5371ya);
            abstractC5510aS4 = this.A00.A0G;
            C34442C.A00(abstractC5510aS4.A0M());
            c5371ya2 = this.A00.A0J;
            c5371ya2.A0E().A2g();
        }
        interfaceC4614Lt = this.A00.A0O;
        interfaceC4643MM = this.A00.A0P;
        interfaceC4614Lt.A3z(interfaceC4643MM.A74());
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4828PL
    public final void ABu() {
        InterfaceC4614Lt interfaceC4614Lt;
        InterfaceC4643MM interfaceC4643MM;
        interfaceC4614Lt = this.A00.A0O;
        interfaceC4643MM = this.A00.A0P;
        interfaceC4614Lt.A3z(interfaceC4643MM.A6r());
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4828PL
    public final void ADZ() {
        InterfaceC4614Lt interfaceC4614Lt;
        interfaceC4614Lt = this.A00.A0O;
        interfaceC4614Lt.AAl(15);
    }
}
