package com.facebook.ads.redexgen.X;

import java.util.Map;

/* renamed from: com.facebook.ads.redexgen.X.Ib, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C0808Ib {
    public double A00;
    public EnumC0814Ih A01;
    public EnumC0815Ii A02;
    public String A03;
    public String A04;
    public Map<String, String> A05;
    public boolean A06;

    public final C0808Ib A00(double d2) {
        this.A00 = d2;
        return this;
    }

    public final C0808Ib A01(EnumC0814Ih enumC0814Ih) {
        this.A01 = enumC0814Ih;
        return this;
    }

    public final C0808Ib A02(EnumC0815Ii enumC0815Ii) {
        this.A02 = enumC0815Ii;
        return this;
    }

    public final C0808Ib A03(String str) {
        this.A03 = str;
        return this;
    }

    public final C0808Ib A04(String str) {
        this.A04 = str;
        return this;
    }

    public final C0808Ib A05(Map<String, String> mData) {
        this.A05 = mData;
        return this;
    }

    public final C0808Ib A06(boolean z) {
        this.A06 = z;
        return this;
    }

    public final C0809Ic A07(C7S c7s) {
        return new C0809Ic(c7s, this.A04, this.A00, this.A03, this.A05, this.A01, this.A02, this.A06);
    }
}
