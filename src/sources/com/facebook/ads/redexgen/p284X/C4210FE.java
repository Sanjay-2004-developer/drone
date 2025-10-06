package com.facebook.ads.redexgen.p284X;

import android.net.Uri;
import android.util.Log;
import java.util.Arrays;
import java.util.Map;

/* renamed from: com.facebook.ads.redexgen.X.FE */
/* loaded from: assets/audience_network.dex */
public class C4210FE extends AbstractC5068TD {
    public static byte[] A02;
    public static String[] A03 = {"RkD1OJxt7Cm", "85G", "rOg3VWXB3SEY3xQpEJ0sm9sa", "k8A4i4hEDbRwTbJ7ZqirbVmRMdyhqYao", "w8o7PtZgo3USKQqv4zP9Jz4sqmraE2my", "KkDuTncCOt8", "W5AvxWS2W", "p0drNpcb1k1QxXuNf36gE6"};
    public final /* synthetic */ C5528ak A00;
    public final /* synthetic */ C5518aa A01;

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

    public C4210FE(C5528ak c5528ak, C5518aa c5518aa) {
        this.A00 = c5528ak;
        this.A01 = c5518aa;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4697NE
    public final void AAY() {
        boolean z;
        this.A00.A0E = true;
        z = this.A00.A0F;
        if (!z) {
            return;
        }
        this.A00.A09();
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC5068TD, com.facebook.ads.redexgen.p284X.InterfaceC4697NE
    public final void AAp(String str, Map<String, String> extraData) {
        C4135Dz c4135Dz;
        C4135Dz c4135Dz2;
        InterfaceC4419If interfaceC4419If;
        C4202F6 c4202f6;
        C4202F6 c4202f62;
        C33971R A0x;
        String str2;
        C4135Dz c4135Dz3;
        InterfaceC33660w interfaceC33660w;
        InterfaceC33660w interfaceC33660w2;
        c4135Dz = this.A00.A03;
        c4135Dz.A0E().A3f();
        Uri A00 = C4535Kc.A00(str);
        if (A00(22, 4, 82).equals(A00.getScheme()) && C33520h.A04(A00.getAuthority())) {
            interfaceC33660w = this.A00.A00;
            if (interfaceC33660w != null) {
                interfaceC33660w2 = this.A00.A00;
                interfaceC33660w2.AAi(this.A00);
            }
        }
        c4135Dz2 = this.A00.A03;
        interfaceC4419If = this.A00.A04;
        String A6N = this.A01.A6N();
        c4202f6 = this.A00.A02;
        if (c4202f6 == null) {
            A0x = null;
        } else {
            c4202f62 = this.A00.A02;
            A0x = c4202f62.A0x();
        }
        AbstractC33510g adAction = C33520h.A00(c4135Dz2, interfaceC4419If, A6N, A00, extraData, A0x);
        if (adAction == null) {
            return;
        }
        try {
            c4135Dz3 = this.A00.A03;
            c4135Dz3.A0E().A3c();
            adAction.A0C();
        } catch (Exception e2) {
            str2 = C5528ak.A0I;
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

    @Override // com.facebook.ads.redexgen.p284X.AbstractC5068TD, com.facebook.ads.redexgen.p284X.InterfaceC4697NE
    public final void ABZ() {
        C4135Dz c4135Dz;
        C5516aY c5516aY;
        C5516aY c5516aY2;
        C5516aY c5516aY3;
        c4135Dz = this.A00.A03;
        InterfaceC5547b3 A0E = c4135Dz.A0E();
        c5516aY = this.A00.A01;
        A0E.A3g(c5516aY != null);
        c5516aY2 = this.A00.A01;
        if (c5516aY2 == null) {
            return;
        }
        c5516aY3 = this.A00.A01;
        c5516aY3.A02();
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC5068TD, com.facebook.ads.redexgen.p284X.InterfaceC4697NE
    public final void ACH() {
        C4135Dz c4135Dz;
        C5516aY c5516aY;
        c4135Dz = this.A00.A03;
        c4135Dz.A0E().A3i();
        c5516aY = this.A00.A01;
        c5516aY.A07();
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4697NE
    public final void ADZ() {
    }
}
