package com.facebook.ads.redexgen.p284X;

/* renamed from: com.facebook.ads.redexgen.X.Ia */
/* loaded from: assets/audience_network.dex */
public final class C4414Ia {
    public static String[] A04 = {"VLi8WrXKJp9LAfXNm4uZETrUUakGZ0WJ", "E0EVlIE69utJBkpy2DAhge3Hway87PLR", "qesF58zlzdTn3lZrcRPwRcXAd51VIYsw", "DEhD", "3RGnWFLj1o7mNylLhDHkdliNsrvaqEmP", "q3CsqlllThy2l0WXj26QCfAwDyJHO8xz", "YGqlmSv0HhFp83FTVTLuq2K4C5WSoxDU", "sGX8UiLG8Isc3yhet7ELjp1Y4Ecy5PZh"};
    public EnumC4411IX A01 = EnumC4411IX.A02;
    public EnumC4412IY A02 = EnumC4412IY.A07;
    public EnumC4413IZ A03 = EnumC4413IZ.A02;
    public EnumC4410IW A00 = EnumC4410IW.A02;

    public final void A00() {
        this.A00 = EnumC4410IW.A03;
    }

    public final void A01() {
        this.A02 = EnumC4412IY.A05;
    }

    public final void A02() {
        this.A02 = EnumC4412IY.A06;
    }

    public final void A03() {
        this.A03 = EnumC4413IZ.A03;
    }

    public final boolean A04() {
        if (this.A02 != EnumC4412IY.A07 && this.A02 != EnumC4412IY.A03) {
            EnumC4412IY enumC4412IY = this.A02;
            if (A04[4].charAt(28) != 'q') {
                throw new RuntimeException();
            }
            String[] strArr = A04;
            strArr[7] = "MUDNUnKN31103IrO48BPEmRZSZgb6Srw";
            strArr[2] = "6QfhYTpMJgBL3pE6aQQCkQeTlukRlAkO";
            if (enumC4412IY != EnumC4412IY.A06) {
                return false;
            }
        }
        return true;
    }

    public final boolean A05() {
        return this.A02 == EnumC4412IY.A07 || this.A02 == EnumC4412IY.A03;
    }

    public final boolean A06() {
        return this.A03 == EnumC4413IZ.A03;
    }

    public final boolean A07() {
        return this.A00 == EnumC4410IW.A03;
    }
}
