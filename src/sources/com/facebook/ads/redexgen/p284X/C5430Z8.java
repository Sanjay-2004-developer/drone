package com.facebook.ads.redexgen.p284X;

/* renamed from: com.facebook.ads.redexgen.X.Z8 */
/* loaded from: assets/audience_network.dex */
public class C5430Z8 implements InterfaceC361651 {
    public final /* synthetic */ C4149ED A00;

    public C5430Z8(C4149ED c4149ed) {
        this.A00 = c4149ed;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC361651
    public final void ADz(AbstractC36094u abstractC36094u, C35864X c35864x, C35864X c35864x2) {
        this.A00.A1o(abstractC36094u, c35864x, c35864x2);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC361651
    public final void AE1(AbstractC36094u abstractC36094u, C35864X c35864x, C35864X c35864x2) {
        this.A00.A0r.A0c(abstractC36094u);
        this.A00.A1p(abstractC36094u, c35864x, c35864x2);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC361651
    public final void AE3(AbstractC36094u abstractC36094u, C35864X c35864x, C35864X c35864x2) {
        abstractC36094u.A0Z(false);
        if (this.A00.A0C) {
            if (this.A00.A05.A0H(abstractC36094u, abstractC36094u, c35864x, c35864x2)) {
                this.A00.A1N();
            }
        } else {
            if (!this.A00.A05.A0G(abstractC36094u, c35864x, c35864x2)) {
                return;
            }
            this.A00.A1N();
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC361651
    public final void AG3(AbstractC36094u abstractC36094u) {
        this.A00.A06.A1D(abstractC36094u.A0H, this.A00.A0r);
    }
}
