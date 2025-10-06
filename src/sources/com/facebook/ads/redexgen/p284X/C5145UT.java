package com.facebook.ads.redexgen.p284X;

import java.util.Arrays;
import kotlin.p433io.encoding.Base64;
import okio.Utf8;

/* renamed from: com.facebook.ads.redexgen.X.UT */
/* loaded from: assets/audience_network.dex */
public class C5145UT extends AbstractC33590p {
    public static byte[] A01;
    public final /* synthetic */ C5135UJ A00;

    static {
        A01();
    }

    public static String A00(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A01, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] - i4) - 109);
        }
        return new String(copyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{23, 42, Base64.padSymbol, 50, Utf8.REPLACEMENT_BYTE, 46, -23, 42, 45, 60, -23, 54, 42, 55, 42, 48, 46, 59, -23, Base64.padSymbol, 49, 46, 50, 59, -23, 56, 64, 55, -23, 50, 54, 57, 59, 46, 60, 60, 50, 56, 55, 60, -9};
    }

    public C5145UT(C5135UJ c5135uj) {
        this.A00 = c5135uj;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC33590p
    public final void A0B(C5525ah c5525ah) {
        this.A00.A1T(c5525ah);
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC33590p
    public final void A0C() {
        InterfaceC5134UI interfaceC5134UI;
        InterfaceC5134UI interfaceC5134UI2;
        interfaceC5134UI = this.A00.A0G;
        if (interfaceC5134UI != null) {
            interfaceC5134UI2 = this.A00.A0G;
            interfaceC5134UI2.AAN();
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC33590p
    public final void A0D() {
        throw new IllegalStateException(A00(0, 41, 92));
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC33590p
    public final void A0F(InterfaceC33580o interfaceC33580o) {
        C4186Eo c4186Eo;
        C4186Eo c4186Eo2;
        c4186Eo = this.A00.A0A;
        if (c4186Eo != null) {
            c4186Eo2 = this.A00.A0A;
            c4186Eo2.A0I();
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC33590p
    public final void A0G(C4455JG c4455jg) {
        long j2;
        InterfaceC5134UI interfaceC5134UI;
        InterfaceC5134UI interfaceC5134UI2;
        InterfaceC33370S A0E = this.A00.A11().A0E();
        j2 = this.A00.A00;
        A0E.A2i(C4581LM.A01(j2), c4455jg.A03().getErrorCode(), c4455jg.A04());
        interfaceC5134UI = this.A00.A0G;
        if (interfaceC5134UI != null) {
            interfaceC5134UI2 = this.A00.A0G;
            interfaceC5134UI2.ABH(c4455jg);
        }
    }
}
