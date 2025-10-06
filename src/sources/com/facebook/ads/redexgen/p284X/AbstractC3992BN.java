package com.facebook.ads.redexgen.p284X;

import java.util.List;

/* renamed from: com.facebook.ads.redexgen.X.BN */
/* loaded from: assets/audience_network.dex */
public abstract class AbstractC3992BN extends AbstractC5312XD implements InterfaceC4228FW {
    public long A00;
    public InterfaceC4228FW A01;

    public abstract void A08();

    @Override // com.facebook.ads.redexgen.p284X.AbstractC3960Ap
    public final void A07() {
        super.A07();
        this.A01 = null;
    }

    public final void A09(long j2, InterfaceC4228FW interfaceC4228FW, long j3) {
        super.A01 = j2;
        this.A01 = interfaceC4228FW;
        if (j3 == Long.MAX_VALUE) {
            j3 = super.A01;
        }
        this.A00 = j3;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4228FW
    public final List<C4227FV> A6T(long j2) {
        return this.A01.A6T(j2 - this.A00);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4228FW
    public final long A6t(int i2) {
        return this.A01.A6t(i2) + this.A00;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4228FW
    public final int A6u() {
        return this.A01.A6u();
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4228FW
    public final int A7L(long j2) {
        return this.A01.A7L(j2 - this.A00);
    }
}
