package com.facebook.ads.redexgen.p284X;

/* renamed from: com.facebook.ads.redexgen.X.T2 */
/* loaded from: assets/audience_network.dex */
public class C5057T2 extends AbstractRunnableC4507K8 {
    public final /* synthetic */ C4719Na A00;

    public C5057T2(C4719Na c4719Na) {
        this.A00 = c4719Na;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractRunnableC4507K8
    public final void A06() {
        Runnable runnable;
        int i2;
        if (this.A00.isPressed()) {
            C4719Na c4719Na = this.A00;
            i2 = c4719Na.A07;
            c4719Na.postDelayed(this, i2);
        } else {
            this.A00.setPressed(true);
            C4719Na c4719Na2 = this.A00;
            runnable = c4719Na2.A09;
            c4719Na2.postOnAnimationDelayed(runnable, 250L);
        }
    }
}
