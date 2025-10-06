package com.facebook.ads.redexgen.p284X;

/* renamed from: com.facebook.ads.redexgen.X.So */
/* loaded from: assets/audience_network.dex */
public class C5043So extends AbstractRunnableC4507K8 {
    public final /* synthetic */ C5040Sl A00;

    public C5043So(C5040Sl c5040Sl) {
        this.A00 = c5040Sl;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractRunnableC4507K8
    public final void A06() {
        boolean z;
        C4766OL c4766ol;
        z = this.A00.A0Z;
        if (!z) {
            c4766ol = this.A00.A0M;
            C4590LV.A0F(1000, c4766ol);
        }
        this.A00.postDelayed(this, 2000L);
    }
}
