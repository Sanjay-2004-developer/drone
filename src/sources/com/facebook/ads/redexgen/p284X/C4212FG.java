package com.facebook.ads.redexgen.p284X;

import android.net.Uri;
import java.util.Arrays;
import java.util.Map;
import kotlin.p433io.encoding.Base64;

/* renamed from: com.facebook.ads.redexgen.X.FG */
/* loaded from: assets/audience_network.dex */
public final class C4212FG extends AbstractC5540aw {
    public static byte[] A02;
    public static String[] A03 = {"EO73VH", "Qgz5bq7vpM6wgaeZrwJ0N", "K0RixItTLV229tIQ9volfY9Fr2yfBG4Z", "0XJd0xzB9RaoqzSBbOWrwbmO5Qd7B1Hm", "", "cDFQfUnzrKwrnb1BC8KnyL9IHyRAK9fC", "Q7Q0M0vYffDRrtcuJmKxnq", "hygqtGcON2Cep"};
    public static final String A04;
    public final Uri A00;
    public final Map<String, String> A01;

    public static String A00(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A02, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] - i4) - 99);
        }
        return new String(copyOfRange);
    }

    public static void A01() {
        byte[] bArr = {14, 41, 49, 52, 45, 44, -24, 60, 55, -24, 55, 56, 45, 54, -24, 52, 49, 54, 51, -24, Base64.padSymbol, 58, 52, 2, -24, -14, -17, -12, -15};
        if (A03[0].length() == 23) {
            throw new RuntimeException();
        }
        String[] strArr = A03;
        strArr[3] = "z2LBMWL3UZ6mgEOfq1wT6wdWGhdUBaxY";
        strArr[2] = "LNV6u0tAGiEAXpu6l5ZCQkq7c5KJBKxy";
        A02 = bArr;
    }

    static {
        A01();
        A04 = C4212FG.class.getSimpleName();
    }

    public C4212FG(C5371YA c5371ya, InterfaceC4419If interfaceC4419If, String str, Uri uri, Map<String, String> mExtraData, C33570n c33570n, boolean z) {
        super(c5371ya, interfaceC4419If, str, c33570n, z);
        this.A00 = uri;
        this.A01 = mExtraData;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC33510g
    public final EnumC33500f A0A() {
        if (A0F(this.A00)) {
            return null;
        }
        try {
            C4532KZ.A0C(new C4532KZ(), ((AbstractC33510g) this).A00, C4535Kc.A00(this.A00.getQueryParameter(A00(25, 4, 35))), ((AbstractC33510g) this).A02);
            return null;
        } catch (Exception unused) {
            String str = A00(0, 25, 101) + this.A00.toString();
            return EnumC33500f.A02;
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC5540aw
    public final void A0D() {
        EnumC33500f enumC33500f = null;
        if (((AbstractC5540aw) this).A02) {
            enumC33500f = A0A();
        }
        A0E(this.A01, enumC33500f);
    }
}
