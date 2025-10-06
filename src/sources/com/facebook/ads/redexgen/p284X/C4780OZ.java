package com.facebook.ads.redexgen.p284X;

import android.text.TextUtils;
import android.widget.FrameLayout;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.facebook.ads.redexgen.X.OZ */
/* loaded from: assets/audience_network.dex */
public final class C4780OZ extends FrameLayout {
    public static byte[] A0L;
    public static String[] A0M = {"tg98T7YqorVxljyy5rC9rRviyjZQ3PWt", "vfHBQfbeXMWpx0Lt9J2p4bolhXFdVoUD", "nuD8gLvjahybAxP4K7AI7EnQPexhi40p", "Mle9DIn2BhVQrDGkT0Ym6c4cXgC65WVc", "K7R1lop0AG70QQAdOPTNlaEDkQeUTiOI", "yRh0uKXr8zSd48KJrOgjFYKLFGGCRN1w", "QQOq4rDYvkiUVU0ErOwgNbjJJCuazTiH", "YmsKh0Z7MVbEzdUA2tq2qo4jdnYDOoVM"};
    public EnumC4852Pj A00;
    public boolean A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;
    public final AbstractC5510aS A05;
    public final C37026Q A06;
    public final C5371YA A07;
    public final C4427In A08;
    public final InterfaceC4614Lt A09;
    public final InterfaceC4643MM A0A;
    public final InterfaceC4779OY A0B;
    public final C4843Pa A0C;
    public final C4964RX A0D;
    public final C373676 A0E;
    public final AbstractC4782Ob A0F;
    public final AbstractC4732Nn A0G;
    public final AbstractC4651MU A0H;
    public final AbstractC4639MI A0I;
    public final AbstractC4631MA A0J;
    public final AbstractC4630M9 A0K;

    public static String A02(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A0L, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] ^ i4) ^ 38);
        }
        return new String(copyOfRange);
    }

    public static void A0C() {
        A0L = new byte[]{5, 19, 20, 20, 3, 8, 18, 50, 15, 11, 3, 78, 95, 88, 75, 94, 67, 69, 68, 95, 71, 70, 87, 86, 98, 115, 103, 97, 119, 118, 80, 107, 71, 97, 119, 96, 38, 36, 57, 49, 36, 51, 37, 37};
    }

    static {
        A0C();
    }

    public C4780OZ(C5371YA c5371ya, InterfaceC4419If interfaceC4419If, AbstractC5510aS abstractC5510aS, C37026Q c37026q, C4427In c4427In, InterfaceC4614Lt interfaceC4614Lt, InterfaceC4643MM interfaceC4643MM, InterfaceC4779OY interfaceC4779OY) {
        super(c5371ya);
        AbstractC4631MA abstractC4631MA = new AbstractC4631MA() { // from class: com.facebook.ads.redexgen.X.94
            public static byte[] A01;

            static {
                A01();
            }

            public static String A00(int i2, int i3, int i4) {
                byte[] copyOfRange = Arrays.copyOfRange(A01, i2, i2 + i3);
                for (int i5 = 0; i5 < copyOfRange.length; i5++) {
                    copyOfRange[i5] = (byte) ((copyOfRange[i5] ^ i4) ^ 5);
                }
                return new String(copyOfRange);
            }

            public static void A01() {
                A01 = new byte[]{16, 18, 5, 16, 1, 18, 5, 4};
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.p284X.AbstractC38228a
            /* renamed from: A02, reason: merged with bridge method [inline-methods] */
            public final void A03(C4634MD c4634md) {
                InterfaceC4779OY interfaceC4779OY2;
                JSONObject A03;
                C4780OZ.this.A03 = true;
                interfaceC4779OY2 = C4780OZ.this.A0B;
                A03 = C4780OZ.this.A03();
                interfaceC4779OY2.ADO(A00(0, 8, 101), A03);
            }
        };
        this.A0J = abstractC4631MA;
        AbstractC4639MI abstractC4639MI = new AbstractC4639MI() { // from class: com.facebook.ads.redexgen.X.93
            public static byte[] A01;

            static {
                A01();
            }

            public static String A00(int i2, int i3, int i4) {
                byte[] copyOfRange = Arrays.copyOfRange(A01, i2, i2 + i3);
                for (int i5 = 0; i5 < copyOfRange.length; i5++) {
                    copyOfRange[i5] = (byte) ((copyOfRange[i5] ^ i4) ^ 15);
                }
                return new String(copyOfRange);
            }

            public static void A01() {
                A01 = new byte[]{65, 93, 80, 72};
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.p284X.AbstractC38228a
            /* renamed from: A02, reason: merged with bridge method [inline-methods] */
            public final void A03(C4640MJ c4640mj) {
                InterfaceC4779OY interfaceC4779OY2;
                JSONObject A03;
                C4780OZ.this.A04 = true;
                interfaceC4779OY2 = C4780OZ.this.A0B;
                A03 = C4780OZ.this.A03();
                interfaceC4779OY2.ADO(A00(0, 4, 62), A03);
            }
        };
        this.A0I = abstractC4639MI;
        AbstractC4651MU abstractC4651MU = new AbstractC4651MU() { // from class: com.facebook.ads.redexgen.X.92
            public static byte[] A01;

            static {
                A01();
            }

            public static String A00(int i2, int i3, int i4) {
                byte[] copyOfRange = Arrays.copyOfRange(A01, i2, i2 + i3);
                for (int i5 = 0; i5 < copyOfRange.length; i5++) {
                    copyOfRange[i5] = (byte) ((copyOfRange[i5] ^ i4) ^ 93);
                }
                return new String(copyOfRange);
            }

            public static void A01() {
                A01 = new byte[]{28, 13, 25, 31, 9};
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.p284X.AbstractC38228a
            /* renamed from: A02, reason: merged with bridge method [inline-methods] */
            public final void A03(C373372 c373372) {
                InterfaceC4779OY interfaceC4779OY2;
                JSONObject A03;
                interfaceC4779OY2 = C4780OZ.this.A0B;
                A03 = C4780OZ.this.A03();
                interfaceC4779OY2.ADO(A00(0, 5, 49), A03);
            }
        };
        this.A0H = abstractC4651MU;
        AbstractC4630M9 abstractC4630M9 = new AbstractC4630M9() { // from class: com.facebook.ads.redexgen.X.91
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.p284X.AbstractC38228a
            /* renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(C373271 c373271) {
                C4780OZ.this.A0H(c373271);
                C4780OZ.this.A0A();
            }
        };
        this.A0K = abstractC4630M9;
        AbstractC4782Ob abstractC4782Ob = new AbstractC4782Ob() { // from class: com.facebook.ads.redexgen.X.90
            public static byte[] A01;

            static {
                A01();
            }

            public static String A00(int i2, int i3, int i4) {
                byte[] copyOfRange = Arrays.copyOfRange(A01, i2, i2 + i3);
                for (int i5 = 0; i5 < copyOfRange.length; i5++) {
                    copyOfRange[i5] = (byte) ((copyOfRange[i5] - i4) - 77);
                }
                return new String(copyOfRange);
            }

            public static void A01() {
                A01 = new byte[]{20, 32, 30, 33, 29, 22, 37, 22, 21};
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.p284X.AbstractC38228a
            /* renamed from: A02, reason: merged with bridge method [inline-methods] */
            public final void A03(C373575 c373575) {
                InterfaceC4779OY interfaceC4779OY2;
                C4964RX c4964rx;
                JSONObject A04;
                C4780OZ.this.A07();
                interfaceC4779OY2 = C4780OZ.this.A0B;
                C4780OZ c4780oz = C4780OZ.this;
                c4964rx = c4780oz.A0D;
                A04 = c4780oz.A04(c4964rx.getDuration());
                interfaceC4779OY2.ADO(A00(0, 9, 100), A04);
            }
        };
        this.A0F = abstractC4782Ob;
        C38478z c38478z = new C38478z(this);
        this.A0G = c38478z;
        this.A03 = false;
        this.A04 = false;
        this.A02 = false;
        this.A01 = false;
        this.A07 = c5371ya;
        this.A05 = abstractC5510aS;
        this.A06 = c37026q;
        this.A08 = c4427In;
        this.A09 = interfaceC4614Lt;
        this.A0A = interfaceC4643MM;
        C4964RX c4964rx = new C4964RX(c5371ya);
        this.A0D = c4964rx;
        this.A0B = interfaceC4779OY;
        c4964rx.setFunnelLoggingHandler(c4427In);
        c4964rx.getEventBus().A03(abstractC4631MA, abstractC4639MI, abstractC4651MU, abstractC4630M9, abstractC4782Ob, c38478z);
        this.A0E = new C373676(c5371ya, interfaceC4419If, c4964rx, abstractC5510aS.A11());
        if (C4403IP.A1Y(c5371ya)) {
            this.A0C = new C4843Pa(c5371ya, interfaceC4419If, c4964rx, abstractC5510aS.A11(), null);
        } else {
            this.A0C = null;
        }
        A0B();
        c4964rx.setVideoURI(c37026q.A0S(abstractC5510aS.A0v().A0D().A08()));
        A09();
        C4590LV.A0M(this, abstractC5510aS.A0u().A01().A07(true));
        String videoUrl = abstractC5510aS.A0v().A0D().A07();
        if (!TextUtils.isEmpty(videoUrl)) {
            C4734Np.A00(c5371ya, this, videoUrl);
        }
        addView(c4964rx, new FrameLayout.LayoutParams(-1, -1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject A03() {
        return A04(this.A0D.getCurrentPositionInMillis());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject A04(int i2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(A02(0, 11, 64), i2);
            jSONObject.put(A02(11, 8, 12), this.A0D.getDuration());
            jSONObject.put(A02(19, 5, 20), this.A0D.A0h());
            jSONObject.put(A02(24, 12, 52), this.A0D.A0j());
            return jSONObject;
        } catch (JSONException e2) {
            throw new RuntimeException(e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A07() {
        if (this.A02) {
            return;
        }
        if (A0M[4].charAt(2) == 'n') {
            throw new RuntimeException();
        }
        String[] strArr = A0M;
        strArr[2] = "wYD5NcGpzh0isOAoVzlYli3P4mnoyMgF";
        strArr[3] = "lJUNZHbcIhPOnD8CvxzjDicpi9xwJBJa";
        this.A02 = true;
    }

    private void A08() {
        this.A0D.postDelayed(new C5028SZ(this), C4403IP.A0K(this.A07));
    }

    private void A09() {
        this.A0D.postDelayed(new C5027SY(this), C4403IP.A0L(this.A07));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0A() {
        this.A0B.ADO(A02(36, 8, 112), A03());
    }

    private void A0B() {
        if (!TextUtils.isEmpty(this.A05.A0v().A0D().A07())) {
            C37176j c37176j = new C37176j(this.A07);
            this.A0D.A0c(c37176j);
            c37176j.setImage(this.A05.A0v().A0D().A07());
        }
        C36906E c36906e = new C36906E(this.A07, true, this.A08);
        this.A0D.A0c(c36906e);
        this.A0D.A0c(new C4493Ju(c36906e, EnumC4865Pw.A03, true));
        this.A0D.A0c(new C37116Z(this.A07));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0H(C373271 c373271) {
        if (this.A0D.getState() == EnumC4903QY.A02 && C4403IP.A1E(this.A07)) {
            this.A0D.postDelayed(new C5026SX(this, c373271), DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0I(String str) {
        this.A07.A0E().A2v(str);
        if (C4403IP.A1F(this.A07)) {
            A07();
            return;
        }
        InterfaceC4614Lt interfaceC4614Lt = this.A09;
        InterfaceC4643MM interfaceC4643MM = this.A0A;
        String[] strArr = A0M;
        if (strArr[5].charAt(16) != strArr[6].charAt(16)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0M;
        strArr2[2] = "EBONCaOY6he3EVwrjSVJVgPSsddIWnnf";
        strArr2[3] = "quoo3J1Esh1kTLqYeLvwyhMYZuOues3Q";
        interfaceC4614Lt.A3z(interfaceC4643MM.A6r());
        this.A09.A3z(this.A0A.A6n());
    }

    public final void A0N() {
        this.A0D.setVolume(this.A05.A0v().A0D().A09() ? 0.0f : 1.0f);
        this.A0D.A0b(EnumC4852Pj.A02, 26);
        A08();
    }

    public final void A0O() {
        C4964RX c4964rx = this.A0D;
        if (c4964rx != null) {
            if (!this.A02) {
                c4964rx.A0a(EnumC4847Pe.A03);
            }
            this.A0D.getEventBus().A04(this.A0J, this.A0I, this.A0H, this.A0K, this.A0F, this.A0G);
            this.A0D.A0V();
        }
        C4843Pa c4843Pa = this.A0C;
        if (c4843Pa != null) {
            c4843Pa.A0A();
        }
        this.A0E.A0g();
    }

    public final void A0P() {
        this.A0D.A0Z(9);
        C4590LV.A0T(this);
        C4590LV.A0H(this.A0D);
        C4590LV.A0Z(this.A0D);
    }

    public final void A0Q() {
        this.A0D.A0a(EnumC4847Pe.A04);
    }

    public final void A0R(boolean z) {
        if (z) {
            this.A0D.setVolume(0.0f);
        } else {
            this.A0D.setVolume(1.0f);
        }
        A0A();
        if (A0M[7].charAt(5) == 'u') {
            throw new RuntimeException();
        }
        A0M[4] = "yn69DofMHsLSVfdL7HK9OU5c1k1rZYJH";
    }

    public final void A0S(boolean z) {
        if (this.A0D.A0i()) {
            return;
        }
        this.A00 = this.A0D.getVideoStartReason();
        this.A01 = z;
        this.A0D.A0e(false, 19);
    }

    public final void A0T(boolean z) {
        EnumC4852Pj enumC4852Pj;
        if (this.A0D.A0j() || this.A02 || this.A0D.getState() == EnumC4903QY.A06 || (enumC4852Pj = this.A00) == null) {
            return;
        }
        boolean z2 = this.A01;
        if (A0M[7].charAt(5) == 'u') {
            throw new RuntimeException();
        }
        String[] strArr = A0M;
        strArr[1] = "icjW3n8vZZxsaCmttUmjcTI7CQu2m51p";
        strArr[0] = "kS3lp82K2YolC4kFtdcvtTBENFWE8ibh";
        if (!z2 || z) {
            this.A0D.A0b(enumC4852Pj, 27);
        }
    }

    public final void A0U(boolean z) {
        this.A0D.A0e(z, 18);
    }

    public final void A0V(boolean z) {
        this.A0D.A0b(EnumC4852Pj.A04, 25);
    }
}
