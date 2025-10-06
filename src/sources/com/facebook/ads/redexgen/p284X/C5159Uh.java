package com.facebook.ads.redexgen.p284X;

import android.text.TextUtils;
import android.util.Log;
import java.util.Arrays;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.facebook.ads.redexgen.X.Uh */
/* loaded from: assets/audience_network.dex */
public final class C5159Uh implements InterfaceC4419If {
    public static InterfaceC4419If A03;
    public static byte[] A04;
    public static final String A05;
    public static volatile boolean A06;
    public final C5370Y9 A00;
    public final InterfaceC38268e A01;
    public final InterfaceC4418Ie A02;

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
        A05 = C5159Uh.class.getSimpleName();
        A06 = false;
    }

    public C5159Uh(C5370Y9 c5370y9) {
        InterfaceC4417Id dispatchCallback;
        this.A00 = c5370y9;
        if (C4405IR.A0T(c5370y9)) {
            InterfaceC38268e A00 = C38248c.A00(c5370y9);
            this.A01 = A00;
            dispatchCallback = C4424Ik.A00(c5370y9, A00);
        } else {
            C4122Dm A01 = C38248c.A01(c5370y9);
            dispatchCallback = C4424Ik.A01(c5370y9, A01);
            this.A01 = A01;
        }
        this.A02 = new C5162Uk(c5370y9, dispatchCallback);
        ExecutorC4595La.A08.execute(new C5161Uj(this));
        A04(c5370y9);
    }

    public static synchronized InterfaceC4419If A01(C5370Y9 c5370y9) {
        InterfaceC4419If interfaceC4419If;
        synchronized (C5159Uh.class) {
            if (A03 == null) {
                A03 = new C5159Uh(c5370y9);
            }
            interfaceC4419If = A03;
        }
        return interfaceC4419If;
    }

    public static synchronized void A04(C5370Y9 c5370y9) {
        synchronized (C5159Uh.class) {
            if (A06) {
                return;
            }
            c5370y9.A03().AAO();
            A06 = true;
        }
    }

    private void A05(C4416Ic c4416Ic) {
        if (!c4416Ic.A0A()) {
            Log.e(A05, A02(7, 29, 24) + c4416Ic.A06() + A02(0, 7, 55));
        } else {
            A06(c4416Ic);
            this.A01.AGT(c4416Ic, new C5160Ui(this, c4416Ic));
        }
    }

    private void A06(C4416Ic c4416Ic) {
        switch (C4420Ig.A00[c4416Ic.A06().ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
                C37857y c37857y = new C37857y(new Exception(A02(36, 5, 50)));
                c37857y.A03(1);
                try {
                    c37857y.A05(new JSONObject().put(A02(48, 4, 107), c4416Ic.A06().toString()));
                } catch (JSONException unused) {
                }
                this.A00.A07().A9N(A02(41, 7, 50), C37847x.A1H, c37857y);
                break;
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4419If
    public final void A9F(String str, Map<String, String> data) {
        A05(new C4415Ib().A04(str).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(EnumC4421Ih.A04).A02(EnumC4422Ii.A04).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4419If
    public final void A9H(String str, Map<String, String> data) {
        A05(new C4415Ib().A04(str).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(EnumC4421Ih.A04).A02(EnumC4422Ii.A06).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4419If
    public final void A9I(String str, Map<String, String> data) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        A05(new C4415Ib().A04(str).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(EnumC4421Ih.A04).A02(EnumC4422Ii.A07).A06(C4429Ip.A0A(str, EnumC4426Im.A0I)).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4419If
    public final void A9J(String str, Map<String, String> data) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        A05(new C4415Ib().A04(str).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(EnumC4421Ih.A04).A02(EnumC4422Ii.A08).A06(C4429Ip.A0A(str, EnumC4426Im.A06)).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4419If
    public final void A9L(String str, Map<String, String> data) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        A05(new C4415Ib().A04(str).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(EnumC4421Ih.A04).A02(EnumC4422Ii.A0B).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4419If
    public final void A9P(String str, Map<String, String> data) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        A05(new C4415Ib().A04(str).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(EnumC4421Ih.A04).A02(EnumC4422Ii.A0C).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4419If
    public final void A9S(String str, Map<String, String> data) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        A05(new C4415Ib().A04(str).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(EnumC4421Ih.A05).A02(EnumC4422Ii.A0D).A06(C4429Ip.A0A(str, EnumC4426Im.A0T)).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4419If
    public final void A9T(String str, Map<String, String> data) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        A05(new C4415Ib().A04(str).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(EnumC4421Ih.A05).A02(EnumC4422Ii.A0E).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4419If
    public final void A9U(String str, Map<String, String> data) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        A05(new C4415Ib().A04(str).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(EnumC4421Ih.A05).A02(EnumC4422Ii.A0F).A06(C4429Ip.A0A(str, EnumC4426Im.A0V)).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4419If
    public final void A9V(String str, Map<String, String> data) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        A05(new C4415Ib().A04(str).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(EnumC4421Ih.A05).A02(EnumC4422Ii.A0K).A06(C4429Ip.A0A(str, EnumC4426Im.A0W)).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4419If
    public final void A9W(String str, Map<String, String> data) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        A05(new C4415Ib().A04(str).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(EnumC4421Ih.A05).A02(EnumC4422Ii.A0H).A06(C4429Ip.A0A(str, EnumC4426Im.A0X)).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4419If
    public final void A9Y(String str, Map<String, String> data) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        A05(new C4415Ib().A04(str).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(EnumC4421Ih.A04).A02(EnumC4422Ii.A0J).A06(C4429Ip.A0A(str, EnumC4426Im.A0Y)).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4419If
    public final void A9Z(String str, Map<String, String> data, String str2, EnumC4421Ih enumC4421Ih) {
        A05(new C4415Ib().A04(str).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(enumC4421Ih).A02(EnumC4422Ii.A00(str2)).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4419If
    public final void A9a(String str, Map<String, String> data) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C4416Ic adEvent = new C4415Ib().A04(str).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(EnumC4421Ih.A04).A02(EnumC4422Ii.A0L).A07(this.A00);
        A05(adEvent);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4419If
    public final void A9e(String str, Map<String, String> data) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        A05(new C4415Ib().A04(str).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(EnumC4421Ih.A05).A02(EnumC4422Ii.A0N).A06(C4429Ip.A0A(str, EnumC4426Im.A0a)).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4419If
    public final void A9f(String str, Map<String, String> data) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        A05(new C4415Ib().A04(str).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(EnumC4421Ih.A05).A02(EnumC4422Ii.A0O).A06(C4429Ip.A0A(str, EnumC4426Im.A0b)).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4419If
    public final void A9h(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        A05(new C4415Ib().A04(str).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A01(EnumC4421Ih.A04).A02(EnumC4422Ii.A0P).A06(C4429Ip.A0A(str, EnumC4426Im.A0c)).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4419If
    public final void A9i(String str, Map<String, String> data) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        A05(new C4415Ib().A04(str).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(EnumC4421Ih.A04).A02(EnumC4422Ii.A0G).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4419If
    public final void A9m(String str, Map<String, String> data) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        A05(new C4415Ib().A04(str).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(EnumC4421Ih.A05).A02(EnumC4422Ii.A0Q).A06(C4429Ip.A0A(str, EnumC4426Im.A0g)).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4419If
    public final void A9n(String str, Map<String, String> data) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        A05(new C4415Ib().A04(str).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(EnumC4421Ih.A04).A02(EnumC4422Ii.A0U).A06(C4429Ip.A0A(str, EnumC4426Im.A0i)).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4419If
    public final void A9o(String str, Map<String, String> data) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        A05(new C4415Ib().A04(str).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(EnumC4421Ih.A04).A02(EnumC4422Ii.A0T).A06(C4429Ip.A0A(str, EnumC4426Im.A0j)).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4419If
    public final void A9p(String str, Map<String, String> data) {
        A05(new C4415Ib().A04(str).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(EnumC4421Ih.A05).A02(EnumC4422Ii.A0V).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4419If
    public final void A9r(String str, Map<String, String> data) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        A05(new C4415Ib().A04(str).A00(this.A00.A08().A01()).A03(this.A00.A08().A02()).A05(data).A01(EnumC4421Ih.A05).A02(EnumC4422Ii.A0W).A07(this.A00));
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4419If
    public final void ADr(String str) {
        new AsyncTaskC4932R1(this.A00).execute(str);
    }
}
