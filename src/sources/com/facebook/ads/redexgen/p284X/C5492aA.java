package com.facebook.ads.redexgen.p284X;

/* renamed from: com.facebook.ads.redexgen.X.aA */
/* loaded from: assets/audience_network.dex */
public class C5492aA extends AbstractRunnableC4507K8 {
    public final /* synthetic */ AbstractC5491a9 A00;
    public final /* synthetic */ C4455JG A01;

    public C5492aA(AbstractC5491a9 abstractC5491a9, C4455JG c4455jg) {
        this.A00 = abstractC5491a9;
        this.A01 = c4455jg;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractRunnableC4507K8
    public final void A06() {
        this.A00.A0B.A0E().A4p(this.A01.A03().getErrorCode(), this.A01.A04());
        if (this.A00.A06 != null) {
            this.A00.A06.A0G(this.A01);
        }
    }
}
