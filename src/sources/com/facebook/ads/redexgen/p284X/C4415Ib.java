package com.facebook.ads.redexgen.p284X;

import java.util.Map;

/* renamed from: com.facebook.ads.redexgen.X.Ib */
/* loaded from: assets/audience_network.dex */
public class C4415Ib {
    public double A00;
    public EnumC4421Ih A01;
    public EnumC4422Ii A02;
    public String A03;
    public String A04;
    public Map<String, String> A05;
    public boolean A06;

    public final C4415Ib A00(double d2) {
        this.A00 = d2;
        return this;
    }

    public final C4415Ib A01(EnumC4421Ih enumC4421Ih) {
        this.A01 = enumC4421Ih;
        return this;
    }

    public final C4415Ib A02(EnumC4422Ii enumC4422Ii) {
        this.A02 = enumC4422Ii;
        return this;
    }

    public final C4415Ib A03(String str) {
        this.A03 = str;
        return this;
    }

    public final C4415Ib A04(String str) {
        this.A04 = str;
        return this;
    }

    public final C4415Ib A05(Map<String, String> mData) {
        this.A05 = mData;
        return this;
    }

    public final C4415Ib A06(boolean z) {
        this.A06 = z;
        return this;
    }

    public final C4416Ic A07(C37537S c37537s) {
        return new C4416Ic(c37537s, this.A04, this.A00, this.A03, this.A05, this.A01, this.A02, this.A06);
    }
}
