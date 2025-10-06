package com.facebook.ads.redexgen.X;

/* renamed from: com.facebook.ads.redexgen.X.Sv, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C1083Sv implements InterfaceC0868Km {
    public final /* synthetic */ C9D A00;

    public C1083Sv(C9D c9d) {
        this.A00 = c9d;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0868Km
    public final void AAv() {
        AbstractC0898Ls abstractC0898Ls;
        AbstractC0898Ls abstractC0898Ls2;
        this.A00.A07 = false;
        abstractC0898Ls = this.A00.A04;
        if (abstractC0898Ls != null) {
            abstractC0898Ls2 = this.A00.A04;
            abstractC0898Ls2.setToolbarActionMode(this.A00.getCloseButtonStyle());
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0868Km
    public final void ACZ(float f2) {
        AbstractC0898Ls abstractC0898Ls;
        AbstractC0898Ls abstractC0898Ls2;
        abstractC0898Ls = this.A00.A04;
        if (abstractC0898Ls != null) {
            abstractC0898Ls2 = this.A00.A04;
            abstractC0898Ls2.setProgressImmediate(100.0f * (1.0f - (f2 / this.A00.getAdInfo().A0G().A00())));
        }
    }
}
