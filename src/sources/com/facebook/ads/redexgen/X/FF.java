package com.facebook.ads.redexgen.X;

import android.net.Uri;
import java.util.Arrays;
import java.util.Map;

/* loaded from: assets/audience_network.dex */
public final class FF extends AbstractC1322aw {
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
        A03 = FF.class.getSimpleName();
    }

    public FF(YA ya, InterfaceC0812If interfaceC0812If, String str, Uri uri, Map<String, String> mExtraData, C03890n c03890n, boolean z) {
        super(ya, interfaceC0812If, str, c03890n, z);
        this.A00 = uri;
        this.A01 = mExtraData;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC03830g
    public final EnumC03820f A0A() {
        try {
            KZ.A0B(new KZ(), ((AbstractC03830g) this).A00, C0858Kc.A00(this.A00.getQueryParameter(A00(25, 4, 8))), ((AbstractC03830g) this).A02);
            return null;
        } catch (Exception unused) {
            String str = A00(0, 25, 115) + this.A00.toString();
            return EnumC03820f.A02;
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1322aw
    public final void A0D() {
        EnumC03820f enumC03820f = null;
        if (((AbstractC1322aw) this).A02) {
            enumC03820f = A0A();
        }
        A0E(this.A01, enumC03820f);
    }
}
