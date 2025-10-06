package com.facebook.ads.redexgen.p284X;

/* renamed from: com.facebook.ads.redexgen.X.T1 */
/* loaded from: assets/audience_network.dex */
public class C5056T1 extends AbstractRunnableC4507K8 {
    public final /* synthetic */ C4719Na A00;

    public C5056T1(C4719Na c4719Na) {
        this.A00 = c4719Na;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractRunnableC4507K8
    public final void A06() {
        Runnable runnable;
        int i2;
        this.A00.setPressed(false);
        C4719Na c4719Na = this.A00;
        runnable = c4719Na.A08;
        i2 = this.A00.A07;
        c4719Na.postOnAnimationDelayed(runnable, i2);
    }
}
