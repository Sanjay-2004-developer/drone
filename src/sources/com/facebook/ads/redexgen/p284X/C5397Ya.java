package com.facebook.ads.redexgen.p284X;

/* renamed from: com.facebook.ads.redexgen.X.Ya */
/* loaded from: assets/audience_network.dex */
public class C5397Ya extends AbstractRunnableC4494Jv {
    public final /* synthetic */ C5394YX A00;
    public final /* synthetic */ C4455JG A01;

    public C5397Ya(C5394YX c5394yx, C4455JG c4455jg) {
        this.A00 = c5394yx;
        this.A01 = c4455jg;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractRunnableC4494Jv
    public final void A01() {
        C36515a c36515a;
        C36515a c36515a2;
        c36515a = this.A00.A00;
        if (c36515a.A00() != null) {
            c36515a2 = this.A00.A00;
            c36515a2.A00().onAdError(C4538Kf.A00(this.A01));
        }
    }
}
