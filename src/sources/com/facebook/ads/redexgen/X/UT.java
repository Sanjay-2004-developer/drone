package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import kotlin.io.encoding.Base64;
import okio.Utf8;

/* loaded from: assets/audience_network.dex */
public class UT extends AbstractC03910p {
    public static byte[] A01;
    public final /* synthetic */ UJ A00;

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

    public UT(UJ uj) {
        this.A00 = uj;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC03910p
    public final void A0B(C1307ah c1307ah) {
        this.A00.A1T(c1307ah);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC03910p
    public final void A0C() {
        UI ui;
        UI ui2;
        ui = this.A00.A0G;
        if (ui != null) {
            ui2 = this.A00.A0G;
            ui2.AAN();
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC03910p
    public final void A0D() {
        throw new IllegalStateException(A00(0, 41, 92));
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC03910p
    public final void A0F(InterfaceC03900o interfaceC03900o) {
        C0719Eo c0719Eo;
        C0719Eo c0719Eo2;
        c0719Eo = this.A00.A0A;
        if (c0719Eo != null) {
            c0719Eo2 = this.A00.A0A;
            c0719Eo2.A0I();
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC03910p
    public final void A0G(JG jg) {
        long j2;
        UI ui;
        UI ui2;
        C0S A0E = this.A00.A11().A0E();
        j2 = this.A00.A00;
        A0E.A2i(LM.A01(j2), jg.A03().getErrorCode(), jg.A04());
        ui = this.A00.A0G;
        if (ui != null) {
            ui2 = this.A00.A0G;
            ui2.ABH(jg);
        }
    }
}
