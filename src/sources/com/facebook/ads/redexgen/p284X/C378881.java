package com.facebook.ads.redexgen.p284X;

import java.util.Map;

/* renamed from: com.facebook.ads.redexgen.X.81 */
/* loaded from: assets/audience_network.dex */
public final class C378881 {
    public double A00;
    public double A01 = System.currentTimeMillis() / 1000.0d;
    public String A02;
    public Map<String, String> A03;

    public C378881(double d2, String str, Map<String, String> mData) {
        this.A00 = d2;
        this.A02 = str;
        this.A03 = mData;
    }

    public final double A00() {
        return this.A00;
    }

    public final double A01() {
        return this.A01;
    }

    public final String A02() {
        return this.A02;
    }

    public final String A03() {
        return EnumC4422Ii.A0A.toString();
    }

    public final Map<String, String> A04() {
        return this.A03;
    }
}
