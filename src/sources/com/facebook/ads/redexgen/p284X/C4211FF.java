package com.facebook.ads.redexgen.p284X;

import android.net.Uri;
import java.util.Arrays;
import java.util.Map;

/* renamed from: com.facebook.ads.redexgen.X.FF */
/* loaded from: assets/audience_network.dex */
public final class C4211FF extends AbstractC5540aw {
    public static byte[] A02;
    public static final String A03;
    public final Uri A00;
    public final Map<String, String> A01;

    public static String A00(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A02, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] ^ i4) ^ 79);
        }
        return new String(copyOfRange);
    }

    public static void A01() {
        A02 = new byte[]{122, 93, 85, 80, 89, 88, 28, 72, 83, 28, 83, 76, 89, 82, 28, 80, 85, 82, 87, 28, 73, 78, 80, 6, 28, 43, 46, 41, 44};
    }

    static {
        A01();
        A03 = C4211FF.class.getSimpleName();
    }

    public C4211FF(C5371YA c5371ya, InterfaceC4419If interfaceC4419If, String str, Uri uri, Map<String, String> mExtraData, C33570n c33570n, boolean z) {
        super(c5371ya, interfaceC4419If, str, c33570n, z);
        this.A00 = uri;
        this.A01 = mExtraData;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC33510g
    public final EnumC33500f A0A() {
        try {
            C4532KZ.A0B(new C4532KZ(), ((AbstractC33510g) this).A00, C4535Kc.A00(this.A00.getQueryParameter(A00(25, 4, 8))), ((AbstractC33510g) this).A02);
            return null;
        } catch (Exception unused) {
            String str = A00(0, 25, 115) + this.A00.toString();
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
