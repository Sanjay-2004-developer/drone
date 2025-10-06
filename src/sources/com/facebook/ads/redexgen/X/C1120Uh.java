package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import android.util.Log;
import java.util.Arrays;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.facebook.ads.redexgen.X.Uh, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C1120Uh implements InterfaceC0812If {
    public static InterfaceC0812If A03;
    public static byte[] A04;
    public static final String A05;
    public static volatile boolean A06;
    public final Y9 A00;
    public final InterfaceC05748e A01;
    public final InterfaceC0811Ie A02;

    public static String A02(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A04, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] - i4) - 79);
        }
        return new String(copyOfRange);
    }

    public static void A03() {
        A04 = new byte[]{-90, -21, -4, -21, -12, -6, -76, -88, -37, -37, -52, -44, -41, -37, -48, -43, -50, -121, -37, -42, -121, -45, -42, -50, -121, -56, -43, -121, -48, -43, -35, -56, -45, -48, -53, -121, -43, -13, -30, -28, -26, -24, -26, -17, -26, -13, -22, -28, 46, 51, 42, 31};
    }

    static {
        A03();
        A05 = C1120Uh.class.getSimpleName();
        A06 = false;
    }

    public C1120Uh(Y9 y9) {
        InterfaceC0810Id dispatchCallback;
        this.A00 = y9;
        if (IR.A0T(y9)) {
            InterfaceC05748e A00 = C05728c.A00(y9);
            this.A01 = A00;
            dispatchCallback = C0817Ik.A00(y9, A00);
        } else {
            C0691Dm A01 = C05728c.A01(y9);
            dispatchCallback = C0817Ik.A01(y9, A01);
            this.A01 = A01;
        }
        this.A02 = new C1123Uk(y9, dispatchCallback);
        ExecutorC0880La.A08.execute(new C1122Uj(this));
        A04(y9);
    }

    public static synchronized InterfaceC0812If A01(Y9 y9) {
        InterfaceC0812If interfaceC0812If;
        synchronized (C1120Uh.class) {
            if (A03 == null) {
                A03 = new C1120Uh(y9);
            }
            interfaceC0812If = A03;
        }
        return interfaceC0812If;
    }

    public static synchronized void A04(Y9 y9) {
        synchronized (C1120Uh.class) {
            if (A06) {
                return;
            }
            y9.A03().AAO();
            A06 = true;
        }
    }

    private void A05(C0809Ic c0809Ic) {
        if (!c0809Ic.A0A()) {
            Log.e(A05, A02(7, 29, 24) + c0809Ic.A06() + A02(0, 7, 55));
        } else {
            A06(c0809Ic);
            this.A01.AGT(c0809Ic, new C1121Ui(this, c0809Ic));
        }
    }

    private void A06(C0809Ic c0809Ic) {
        switch (C0813Ig.A00[c0809Ic.A06().ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
                C05687y c05687y = new C05687y(new Exception(A02(36, 5, 50)));
                c05687y.A03(1);
                try {
                    c05687y.A05(new JSONObject().put(A02(48, 4, 107), c0809Ic.A06().toString()));
                } catch (JSONException unused) {
                }
                this.A00.A07().A9N(A02(41, 7, 50), C05677x.A1H, c05687y);
                break;
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0812If
    public final void A9F(String str, Map<String, String> data) {
        A05(new C0808Ib().A04(str).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(EnumC0814Ih.A04).A02(EnumC0815Ii.A04).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0812If
    public final void A9H(String str, Map<String, String> data) {
        A05(new C0808Ib().A04(str).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(EnumC0814Ih.A04).A02(EnumC0815Ii.A06).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0812If
    public final void A9I(String str, Map<String, String> data) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        A05(new C0808Ib().A04(str).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(EnumC0814Ih.A04).A02(EnumC0815Ii.A07).A06(C0822Ip.A0A(str, EnumC0819Im.A0I)).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0812If
    public final void A9J(String str, Map<String, String> data) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        A05(new C0808Ib().A04(str).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(EnumC0814Ih.A04).A02(EnumC0815Ii.A08).A06(C0822Ip.A0A(str, EnumC0819Im.A06)).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0812If
    public final void A9L(String str, Map<String, String> data) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        A05(new C0808Ib().A04(str).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(EnumC0814Ih.A04).A02(EnumC0815Ii.A0B).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0812If
    public final void A9P(String str, Map<String, String> data) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        A05(new C0808Ib().A04(str).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(EnumC0814Ih.A04).A02(EnumC0815Ii.A0C).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0812If
    public final void A9S(String str, Map<String, String> data) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        A05(new C0808Ib().A04(str).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(EnumC0814Ih.A05).A02(EnumC0815Ii.A0D).A06(C0822Ip.A0A(str, EnumC0819Im.A0T)).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0812If
    public final void A9T(String str, Map<String, String> data) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        A05(new C0808Ib().A04(str).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(EnumC0814Ih.A05).A02(EnumC0815Ii.A0E).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0812If
    public final void A9U(String str, Map<String, String> data) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        A05(new C0808Ib().A04(str).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(EnumC0814Ih.A05).A02(EnumC0815Ii.A0F).A06(C0822Ip.A0A(str, EnumC0819Im.A0V)).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0812If
    public final void A9V(String str, Map<String, String> data) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        A05(new C0808Ib().A04(str).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(EnumC0814Ih.A05).A02(EnumC0815Ii.A0K).A06(C0822Ip.A0A(str, EnumC0819Im.A0W)).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0812If
    public final void A9W(String str, Map<String, String> data) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        A05(new C0808Ib().A04(str).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(EnumC0814Ih.A05).A02(EnumC0815Ii.A0H).A06(C0822Ip.A0A(str, EnumC0819Im.A0X)).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0812If
    public final void A9Y(String str, Map<String, String> data) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        A05(new C0808Ib().A04(str).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(EnumC0814Ih.A04).A02(EnumC0815Ii.A0J).A06(C0822Ip.A0A(str, EnumC0819Im.A0Y)).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0812If
    public final void A9Z(String str, Map<String, String> data, String str2, EnumC0814Ih enumC0814Ih) {
        A05(new C0808Ib().A04(str).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(enumC0814Ih).A02(EnumC0815Ii.A00(str2)).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0812If
    public final void A9a(String str, Map<String, String> data) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C0809Ic adEvent = new C0808Ib().A04(str).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(EnumC0814Ih.A04).A02(EnumC0815Ii.A0L).A07(this.A00);
        A05(adEvent);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0812If
    public final void A9e(String str, Map<String, String> data) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        A05(new C0808Ib().A04(str).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(EnumC0814Ih.A05).A02(EnumC0815Ii.A0N).A06(C0822Ip.A0A(str, EnumC0819Im.A0a)).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0812If
    public final void A9f(String str, Map<String, String> data) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        A05(new C0808Ib().A04(str).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(EnumC0814Ih.A05).A02(EnumC0815Ii.A0O).A06(C0822Ip.A0A(str, EnumC0819Im.A0b)).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0812If
    public final void A9h(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        A05(new C0808Ib().A04(str).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A01(EnumC0814Ih.A04).A02(EnumC0815Ii.A0P).A06(C0822Ip.A0A(str, EnumC0819Im.A0c)).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0812If
    public final void A9i(String str, Map<String, String> data) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        A05(new C0808Ib().A04(str).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(EnumC0814Ih.A04).A02(EnumC0815Ii.A0G).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0812If
    public final void A9m(String str, Map<String, String> data) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        A05(new C0808Ib().A04(str).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(EnumC0814Ih.A05).A02(EnumC0815Ii.A0Q).A06(C0822Ip.A0A(str, EnumC0819Im.A0g)).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0812If
    public final void A9n(String str, Map<String, String> data) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        A05(new C0808Ib().A04(str).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(EnumC0814Ih.A04).A02(EnumC0815Ii.A0U).A06(C0822Ip.A0A(str, EnumC0819Im.A0i)).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0812If
    public final void A9o(String str, Map<String, String> data) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        A05(new C0808Ib().A04(str).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(EnumC0814Ih.A04).A02(EnumC0815Ii.A0T).A06(C0822Ip.A0A(str, EnumC0819Im.A0j)).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0812If
    public final void A9p(String str, Map<String, String> data) {
        A05(new C0808Ib().A04(str).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(EnumC0814Ih.A05).A02(EnumC0815Ii.A0V).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0812If
    public final void A9r(String str, Map<String, String> data) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        A05(new C0808Ib().A04(str).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(EnumC0814Ih.A05).A02(EnumC0815Ii.A0W).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0812If
    public final void ADr(String str) {
        new R1(this.A00).execute(str);
    }
}
