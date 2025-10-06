package com.facebook.ads.redexgen.p284X;

/* renamed from: com.facebook.ads.redexgen.X.Yk */
/* loaded from: assets/audience_network.dex */
public class C5407Yk extends AbstractRunnableC4507K8 {
    public final /* synthetic */ C5406Yj A00;
    public final /* synthetic */ C385395 A01;

    public C5407Yk(C5406Yj c5406Yj, C385395 c385395) {
        this.A00 = c5406Yj;
        this.A01 = c385395;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractRunnableC4507K8
    public final void A06() {
        this.A01.setAdViewabilityChecker(this.A00.A02.A1A());
        this.A00.A02.A1c(true, true);
    }
}
