package com.facebook.ads.redexgen.p284X;

/* renamed from: com.facebook.ads.redexgen.X.ao */
/* loaded from: assets/audience_network.dex */
public class C5532ao extends AbstractRunnableC4507K8 {
    public final /* synthetic */ C5531an A00;
    public final /* synthetic */ C385395 A01;

    public C5532ao(C5531an c5531an, C385395 c385395) {
        this.A00 = c5531an;
        this.A01 = c385395;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractRunnableC4507K8
    public final void A06() {
        C4906Qb c4906Qb;
        C4906Qb c4906Qb2;
        C4906Qb c4906Qb3;
        this.A00.A00.A09();
        c4906Qb = this.A00.A00.A0A;
        if (c4906Qb != null) {
            C385395 c385395 = this.A01;
            c4906Qb2 = this.A00.A00.A0A;
            c385395.setAdViewabilityChecker(c4906Qb2);
            c4906Qb3 = this.A00.A00.A0A;
            c4906Qb3.A0U();
        }
    }
}
