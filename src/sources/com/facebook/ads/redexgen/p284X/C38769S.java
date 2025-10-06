package com.facebook.ads.redexgen.p284X;

/* renamed from: com.facebook.ads.redexgen.X.9S */
/* loaded from: assets/audience_network.dex */
public final class C38769S {
    public int A00;
    public int A01;
    public C38879e A02;
    public boolean A03;

    public C38769S() {
    }

    public final void A03(int i2) {
        this.A01 += i2;
    }

    public final void A04(int i2) {
        if (this.A03 && this.A00 != 4) {
            C4336HI.A03(i2 == 4);
        } else {
            this.A03 = true;
            this.A00 = i2;
        }
    }

    public final void A05(C38879e c38879e) {
        this.A02 = c38879e;
        this.A01 = 0;
        this.A03 = false;
    }

    public final boolean A06(C38879e c38879e) {
        return c38879e != this.A02 || this.A01 > 0 || this.A03;
    }
}
