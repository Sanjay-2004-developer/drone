package com.facebook.ads.redexgen.X;

/* renamed from: com.facebook.ads.redexgen.X.9S, reason: invalid class name */
/* loaded from: assets/audience_network.dex */
public final class C9S {
    public int A00;
    public int A01;
    public C05999e A02;
    public boolean A03;

    public C9S() {
    }

    public final void A03(int i2) {
        this.A01 += i2;
    }

    public final void A04(int i2) {
        if (this.A03 && this.A00 != 4) {
            HI.A03(i2 == 4);
        } else {
            this.A03 = true;
            this.A00 = i2;
        }
    }

    public final void A05(C05999e c05999e) {
        this.A02 = c05999e;
        this.A01 = 0;
        this.A03 = false;
    }

    public final boolean A06(C05999e c05999e) {
        return c05999e != this.A02 || this.A01 > 0 || this.A03;
    }
}
