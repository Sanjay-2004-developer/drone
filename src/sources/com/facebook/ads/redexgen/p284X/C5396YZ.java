package com.facebook.ads.redexgen.p284X;

/* renamed from: com.facebook.ads.redexgen.X.YZ */
/* loaded from: assets/audience_network.dex */
public class C5396YZ extends AbstractRunnableC4494Jv {
    public final /* synthetic */ C5395YY A00;

    public C5396YZ(C5395YY c5395yy) {
        this.A00 = c5395yy;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractRunnableC4494Jv
    public final void A01() {
        C36515a c36515a;
        C36515a c36515a2;
        c36515a = this.A00.A01.A00;
        if (c36515a.A00() != null) {
            c36515a2 = this.A00.A01.A00;
            c36515a2.A00().onAdsLoaded();
        }
    }
}
