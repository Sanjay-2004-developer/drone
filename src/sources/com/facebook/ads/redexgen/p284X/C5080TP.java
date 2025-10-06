package com.facebook.ads.redexgen.p284X;

import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.TP */
/* loaded from: assets/audience_network.dex */
public class C5080TP implements InterfaceC4650MT {
    public static byte[] A01;
    public static String[] A02 = {"nV", "0i4Wqrqqd8V", "SjjlSsHq4luZ", "UY2G1G5tdkkQRCLDawUW8PMELrtkam", "x8YzSsjyce", "sMLSYBAewXVAxhh2DbXf8YHA5QSbjC", "Z41BjwW", "WlPnbv1jMaDivlCQdRIz8mOz1GWjjHLQ"};
    public final /* synthetic */ AbstractC4648MR A00;

    public static String A00(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A01, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] - i4) - 111);
        }
        return new String(copyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{-29, -17, -19, -82, -26, -31, -29, -27, -30, -17, -17, -21, -82, -31, -28, -13, -82, -31, -28, -14, -27, -16, -17, -14, -12, -23, -18, -25, -82, -58, -55, -50, -55, -45, -56, -33, -63, -60, -33, -46, -59, -48, -49, -46, -44, -55, -50, -57, -33, -58, -52, -49, -41};
        String[] strArr = A02;
        if (strArr[4].length() == strArr[1].length()) {
            throw new RuntimeException();
        }
        A02[7] = "41BFLxMtpa8zSeOoPh8lyezFWRN0z1Os";
    }

    static {
        A01();
    }

    public C5080TP(AbstractC4648MR abstractC4648MR) {
        this.A00 = abstractC4648MR;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4650MT
    public final void A4I() {
        InterfaceC4614Lt interfaceC4614Lt;
        InterfaceC4614Lt interfaceC4614Lt2;
        interfaceC4614Lt = this.A00.A07;
        if (interfaceC4614Lt != null) {
            interfaceC4614Lt2 = this.A00.A07;
            interfaceC4614Lt2.A3z(A00(0, 53, 17));
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4650MT
    public final void A4J() {
        InterfaceC4615Lu interfaceC4615Lu;
        InterfaceC4615Lu interfaceC4615Lu2;
        this.A00.A0M();
        interfaceC4615Lu = this.A00.A08;
        if (interfaceC4615Lu != null) {
            interfaceC4615Lu2 = this.A00.A08;
            interfaceC4615Lu2.ACj(true);
        }
        this.A00.A0B();
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4650MT
    public final void A8F() {
        C34522K c34522k;
        C34522K c34522k2;
        C34522K c34522k3;
        C5371YA c5371ya;
        c34522k = this.A00.A03;
        if (c34522k == null) {
            A4J();
            return;
        }
        AbstractC4648MR.A01(this.A00);
        c34522k2 = this.A00.A03;
        if (c34522k2.A02() == null) {
            AbstractC4648MR abstractC4648MR = this.A00;
            if (A02[6].length() != 7) {
                throw new RuntimeException();
            }
            A02[7] = "M7aB9yPR9altU9X1FYnvgfaKEANBwcUB";
            abstractC4648MR.A0C();
        } else {
            AbstractC4648MR abstractC4648MR2 = this.A00;
            c34522k3 = abstractC4648MR2.A03;
            abstractC4648MR2.A0E(c34522k3.A02());
        }
        if (Build.VERSION.SDK_INT >= 16) {
            c5371ya = this.A00.A05;
            if (C4403IP.A1z(c5371ya)) {
                this.A00.performAccessibilityAction(128, null);
            }
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4650MT
    public final void A99() {
        C34482G c34482g;
        C34512J c34512j;
        C5371YA c5371ya;
        C34482G c34482g2;
        String str;
        c34482g = this.A00.A04;
        if (!TextUtils.isEmpty(c34482g.A0I())) {
            C4532KZ c4532kz = new C4532KZ();
            c5371ya = this.A00.A05;
            c34482g2 = this.A00.A04;
            Uri A00 = C4535Kc.A00(c34482g2.A0I());
            str = this.A00.A09;
            C4532KZ.A0L(c4532kz, c5371ya, A00, str);
        }
        c34512j = this.A00.A02;
        c34512j.A04();
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4650MT
    public final void A9A() {
        InterfaceC4615Lu interfaceC4615Lu;
        C34482G c34482g;
        C34512J c34512j;
        C5371YA c5371ya;
        C34482G c34482g2;
        String str;
        InterfaceC4615Lu interfaceC4615Lu2;
        this.A00.A0M();
        interfaceC4615Lu = this.A00.A08;
        if (interfaceC4615Lu != null) {
            interfaceC4615Lu2 = this.A00.A08;
            interfaceC4615Lu2.ACj(true);
        }
        c34482g = this.A00.A04;
        if (!TextUtils.isEmpty(c34482g.A0C())) {
            C4532KZ c4532kz = new C4532KZ();
            c5371ya = this.A00.A05;
            c34482g2 = this.A00.A04;
            Uri A00 = C4535Kc.A00(c34482g2.A0C());
            str = this.A00.A09;
            C4532KZ.A0L(c4532kz, c5371ya, A00, str);
        }
        c34512j = this.A00.A02;
        c34512j.A06();
        this.A00.A0B();
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4650MT
    public final void AC6(EnumC34502I enumC34502I) {
        EnumC34502I enumC34502I2;
        C34482G c34482g;
        C34522K A0B;
        C34482G c34482g2;
        AbstractC4648MR.A00(this.A00);
        this.A00.A01 = enumC34502I;
        enumC34502I2 = this.A00.A01;
        if (enumC34502I2 == EnumC34502I.A03) {
            c34482g2 = this.A00.A04;
            A0B = c34482g2.A0A();
        } else {
            c34482g = this.A00.A04;
            A0B = c34482g.A0B();
        }
        this.A00.A0E(A0B);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4650MT
    public final void ACF(C34522K c34522k) {
        C34512J c34512j;
        AbstractC4648MR.A00(this.A00);
        c34512j = this.A00.A02;
        c34512j.A07(c34522k.A01());
        if (!c34522k.A05().isEmpty()) {
            this.A00.A0E(c34522k);
        } else {
            this.A00.A0D(c34522k);
        }
    }
}
