package com.facebook.ads.redexgen.p284X;

/* renamed from: com.facebook.ads.redexgen.X.Sv */
/* loaded from: assets/audience_network.dex */
public class C5050Sv implements InterfaceC4545Km {
    public final /* synthetic */ C38619D A00;

    public C5050Sv(C38619D c38619d) {
        this.A00 = c38619d;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4545Km
    public final void AAv() {
        AbstractC4613Ls abstractC4613Ls;
        AbstractC4613Ls abstractC4613Ls2;
        this.A00.A07 = false;
        abstractC4613Ls = this.A00.A04;
        if (abstractC4613Ls != null) {
            abstractC4613Ls2 = this.A00.A04;
            abstractC4613Ls2.setToolbarActionMode(this.A00.getCloseButtonStyle());
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4545Km
    public final void ACZ(float f2) {
        AbstractC4613Ls abstractC4613Ls;
        AbstractC4613Ls abstractC4613Ls2;
        abstractC4613Ls = this.A00.A04;
        if (abstractC4613Ls != null) {
            abstractC4613Ls2 = this.A00.A04;
            abstractC4613Ls2.setProgressImmediate(100.0f * (1.0f - (f2 / this.A00.getAdInfo().A0G().A00())));
        }
    }
}
