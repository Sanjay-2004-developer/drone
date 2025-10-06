package com.facebook.ads.redexgen.p284X;

import android.net.Uri;
import android.text.TextUtils;
import java.util.Arrays;
import java.util.Map;
import kotlin.p433io.encoding.Base64;

/* renamed from: com.facebook.ads.redexgen.X.FH */
/* loaded from: assets/audience_network.dex */
public final class C4213FH extends AbstractC5540aw {
    public static byte[] A03;
    public static String[] A04 = {"OXbCEMjwdPN5xvU2NT0kKgep5UeL1Sqr", "SX0ygsPxRN6KiRybC8JMsMv996SDI", "L77PzfY5dGd9ppcaJeqEYdg5mL", "qaE4mxmFDXDzve4pMTR5s0xQhV", "rrEUCxltihDw1phZ7LTyezPpJ6vgfWBl", "FdpTQfSalwXKw6iuOYHl49ZbqEAaQDuv", "IFg4N7XoM6S2Rxr", "IzcF2xeWDVSzXIhxKqlgaOjlVHZ1W1Z3"};
    public Map<String, String> A00;
    public boolean A01;
    public final Uri A02;

    public static String A00(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A03, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] ^ i4) ^ 16);
        }
        return new String(copyOfRange);
    }

    public static void A01() {
        byte[] bArr = {104, 109, 106, 111, 37, 34, 57, 36, 51, 9, 35, 36, 58, 9, 33, 51, 52, 9, 48, 55, 58, 58, 52, 55, 53, Base64.padSymbol};
        if (A04[5].charAt(30) != 'u') {
            throw new RuntimeException();
        }
        A04[5] = "82m81CO1d0OwjHPL38rD7xdABiLQ6kup";
        A03 = bArr;
    }

    static {
        A01();
    }

    public C4213FH(C5371YA c5371ya, InterfaceC4419If interfaceC4419If, String str, Uri uri, Map<String, String> mExtraData) {
        super(c5371ya, interfaceC4419If, str, null, true, true);
        this.A02 = uri;
        this.A00 = mExtraData;
    }

    public C4213FH(C5371YA c5371ya, InterfaceC4419If interfaceC4419If, String str, Uri uri, Map<String, String> mExtraData, boolean z) {
        this(c5371ya, interfaceC4419If, str, uri, mExtraData);
        this.A01 = z;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC5540aw
    public final void A0D() {
        A0E(this.A00, null);
    }

    public final Uri A0G() {
        String queryParameter = this.A02.getQueryParameter(A00(4, 22, 70));
        if (this.A01 && !TextUtils.isEmpty(queryParameter)) {
            return C4535Kc.A00(queryParameter);
        }
        Uri uri = this.A02;
        String url = A00(0, 4, 20);
        return C4535Kc.A00(uri.getQueryParameter(url));
    }
}
