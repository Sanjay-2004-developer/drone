package com.facebook.ads.redexgen.p284X;

/* renamed from: com.facebook.ads.redexgen.X.A2 */
/* loaded from: assets/audience_network.dex */
public final class C3911A2 {
    public final int A00;
    public final C4168EW A01;

    public C3911A2(int i2, C4168EW c4168ew) {
        this.A00 = i2;
        this.A01 = c4168ew;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C3911A2 c3911a2 = (C3911A2) obj;
        return this.A00 == c3911a2.A00 && this.A01.equals(c3911a2.A01);
    }

    public final int hashCode() {
        return (this.A00 * 31) + this.A01.hashCode();
    }
}
