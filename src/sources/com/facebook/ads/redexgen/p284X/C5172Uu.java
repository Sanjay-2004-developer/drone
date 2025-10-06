package com.facebook.ads.redexgen.p284X;

/* renamed from: com.facebook.ads.redexgen.X.Uu */
/* loaded from: assets/audience_network.dex */
public final class C5172Uu implements InterfaceC4352HY {
    public long A00;
    public long A01;
    public C38889f A02 = C38889f.A04;
    public boolean A03;
    public final InterfaceC4339HL A04;

    public C5172Uu(InterfaceC4339HL interfaceC4339HL) {
        this.A04 = interfaceC4339HL;
    }

    public final void A00() {
        if (!this.A03) {
            this.A00 = this.A04.A5O();
            this.A03 = true;
        }
    }

    public final void A01() {
        if (this.A03) {
            A02(A7c());
            this.A03 = false;
        }
    }

    public final void A02(long j2) {
        this.A01 = j2;
        if (this.A03) {
            this.A00 = this.A04.A5O();
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4352HY
    public final C38889f A7Z() {
        return this.A02;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4352HY
    public final long A7c() {
        long elapsedSinceBaseMs = this.A01;
        if (this.A03) {
            long A5O = this.A04.A5O();
            long positionUs = this.A00;
            long j2 = A5O - positionUs;
            if (this.A02.A01 == 1.0f) {
                long positionUs2 = C38629E.A00(j2);
                return elapsedSinceBaseMs + positionUs2;
            }
            long positionUs3 = this.A02.A00(j2);
            return elapsedSinceBaseMs + positionUs3;
        }
        return elapsedSinceBaseMs;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4352HY
    public final C38889f AFP(C38889f c38889f) {
        if (this.A03) {
            A02(A7c());
        }
        this.A02 = c38889f;
        return c38889f;
    }
}
