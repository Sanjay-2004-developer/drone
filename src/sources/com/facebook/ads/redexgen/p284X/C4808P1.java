package com.facebook.ads.redexgen.p284X;

/* renamed from: com.facebook.ads.redexgen.X.P1 */
/* loaded from: assets/audience_network.dex */
public final class C4808P1 {
    public String A02;
    public String A03;
    public final C33901K A04;
    public final C34031X A05;
    public final C5371YA A06;
    public C33921M A01 = C33921M.A01(null);
    public int A00 = 1000;

    public C4808P1(C5371YA c5371ya, C33901K c33901k, C34031X c34031x) {
        this.A06 = c5371ya;
        this.A04 = c33901k;
        this.A05 = c34031x;
    }

    public final C4808P1 A07(int i2) {
        this.A00 = i2;
        return this;
    }

    public final C4808P1 A08(C33921M c33921m) {
        this.A01 = c33921m;
        return this;
    }

    public final C4808P1 A09(String str) {
        this.A02 = str;
        return this;
    }

    public final C4808P1 A0A(String str) {
        this.A03 = str;
        return this;
    }

    public final C4810P3 A0B() {
        return new C4810P3(this, null);
    }
}
