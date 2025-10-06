package com.facebook.ads.redexgen.X;

import android.net.Uri;
import android.util.Log;
import java.util.Arrays;
import java.util.Map;

/* loaded from: assets/audience_network.dex */
public class FE extends TD {
    public static byte[] A02;
    public static String[] A03 = {"RkD1OJxt7Cm", "85G", "rOg3VWXB3SEY3xQpEJ0sm9sa", "k8A4i4hEDbRwTbJ7ZqirbVmRMdyhqYao", "w8o7PtZgo3USKQqv4zP9Jz4sqmraE2my", "KkDuTncCOt8", "W5AvxWS2W", "p0drNpcb1k1QxXuNf36gE6"};
    public final /* synthetic */ C1310ak A00;
    public final /* synthetic */ C1300aa A01;

    public static String A00(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A02, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] - i4) - 74);
        }
        return new String(copyOfRange);
    }

    public static void A01() {
        A02 = new byte[]{-113, -68, -68, -71, -68, 106, -81, -62, -81, -83, -65, -66, -77, -72, -79, 106, -85, -83, -66, -77, -71, -72, 2, -2, -3, 0};
    }

    static {
        A01();
    }

    public FE(C1310ak c1310ak, C1300aa c1300aa) {
        this.A00 = c1310ak;
        this.A01 = c1300aa;
    }

    @Override // com.facebook.ads.redexgen.X.NE
    public final void AAY() {
        boolean z;
        this.A00.A0E = true;
        z = this.A00.A0F;
        if (!z) {
            return;
        }
        this.A00.A09();
    }

    @Override // com.facebook.ads.redexgen.X.TD, com.facebook.ads.redexgen.X.NE
    public final void AAp(String str, Map<String, String> extraData) {
        C0704Dz c0704Dz;
        C0704Dz c0704Dz2;
        InterfaceC0812If interfaceC0812If;
        F6 f6;
        F6 f62;
        C1R A0x;
        String str2;
        C0704Dz c0704Dz3;
        InterfaceC03980w interfaceC03980w;
        InterfaceC03980w interfaceC03980w2;
        c0704Dz = this.A00.A03;
        c0704Dz.A0E().A3f();
        Uri A00 = C0858Kc.A00(str);
        if (A00(22, 4, 82).equals(A00.getScheme()) && C03840h.A04(A00.getAuthority())) {
            interfaceC03980w = this.A00.A00;
            if (interfaceC03980w != null) {
                interfaceC03980w2 = this.A00.A00;
                interfaceC03980w2.AAi(this.A00);
            }
        }
        c0704Dz2 = this.A00.A03;
        interfaceC0812If = this.A00.A04;
        String A6N = this.A01.A6N();
        f6 = this.A00.A02;
        if (f6 == null) {
            A0x = null;
        } else {
            f62 = this.A00.A02;
            A0x = f62.A0x();
        }
        AbstractC03830g adAction = C03840h.A00(c0704Dz2, interfaceC0812If, A6N, A00, extraData, A0x);
        if (adAction == null) {
            return;
        }
        try {
            c0704Dz3 = this.A00.A03;
            c0704Dz3.A0E().A3c();
            adAction.A0C();
        } catch (Exception e2) {
            str2 = C1310ak.A0I;
            String[] strArr = A03;
            if (strArr[0].length() != strArr[5].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A03;
            strArr2[1] = "yKt";
            strArr2[2] = "O3cmN93hsB9jwoMarcV7SE5e";
            Log.e(str2, A00(0, 22, 0), e2);
        }
    }

    @Override // com.facebook.ads.redexgen.X.TD, com.facebook.ads.redexgen.X.NE
    public final void ABZ() {
        C0704Dz c0704Dz;
        C1298aY c1298aY;
        C1298aY c1298aY2;
        C1298aY c1298aY3;
        c0704Dz = this.A00.A03;
        InterfaceC1329b3 A0E = c0704Dz.A0E();
        c1298aY = this.A00.A01;
        A0E.A3g(c1298aY != null);
        c1298aY2 = this.A00.A01;
        if (c1298aY2 == null) {
            return;
        }
        c1298aY3 = this.A00.A01;
        c1298aY3.A02();
    }

    @Override // com.facebook.ads.redexgen.X.TD, com.facebook.ads.redexgen.X.NE
    public final void ACH() {
        C0704Dz c0704Dz;
        C1298aY c1298aY;
        c0704Dz = this.A00.A03;
        c0704Dz.A0E().A3i();
        c1298aY = this.A00.A01;
        c1298aY.A07();
    }

    @Override // com.facebook.ads.redexgen.X.NE
    public final void ADZ() {
    }
}
