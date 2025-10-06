package com.facebook.ads.redexgen.X;

/* loaded from: assets/audience_network.dex */
public class YZ extends AbstractRunnableC0851Jv {
    public final /* synthetic */ YY A00;

    public YZ(YY yy) {
        this.A00 = yy;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractRunnableC0851Jv
    public final void A01() {
        C05035a c05035a;
        C05035a c05035a2;
        c05035a = this.A00.A01.A00;
        if (c05035a.A00() != null) {
            c05035a2 = this.A00.A01.A00;
            c05035a2.A00().onAdsLoaded();
        }
    }
}
