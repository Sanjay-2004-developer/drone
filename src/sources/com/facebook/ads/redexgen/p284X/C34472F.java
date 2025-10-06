package com.facebook.ads.redexgen.p284X;

import java.io.Serializable;

/* renamed from: com.facebook.ads.redexgen.X.2F */
/* loaded from: assets/audience_network.dex */
public final class C34472F implements Serializable {
    public C34462E A00;
    public C34462E A01;

    public C34472F() {
        this(0.5d, 0.5d);
    }

    public C34472F(double d2) {
        this(d2, 0.5d);
    }

    public C34472F(double d2, double d3) {
        this.A00 = new C34462E(d2);
        this.A01 = new C34462E(d3);
        A02();
    }

    public final C34462E A00() {
        return this.A00;
    }

    public final C34462E A01() {
        return this.A01;
    }

    public final void A02() {
        this.A00.A06();
        this.A01.A06();
    }

    public final void A03() {
        this.A00.A07();
        this.A01.A07();
    }

    public final void A04(double d2, double d3) {
        this.A00.A08(d2, d3);
    }

    public final void A05(double d2, double d3) {
        this.A01.A08(d2, d3);
    }
}
