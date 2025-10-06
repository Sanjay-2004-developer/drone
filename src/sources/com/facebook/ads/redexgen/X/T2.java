package com.facebook.ads.redexgen.X;

/* loaded from: assets/audience_network.dex */
public class T2 extends K8 {
    public final /* synthetic */ C0932Na A00;

    public T2(C0932Na c0932Na) {
        this.A00 = c0932Na;
    }

    @Override // com.facebook.ads.redexgen.X.K8
    public final void A06() {
        Runnable runnable;
        int i2;
        if (this.A00.isPressed()) {
            C0932Na c0932Na = this.A00;
            i2 = c0932Na.A07;
            c0932Na.postDelayed(this, i2);
        } else {
            this.A00.setPressed(true);
            C0932Na c0932Na2 = this.A00;
            runnable = c0932Na2.A09;
            c0932Na2.postOnAnimationDelayed(runnable, 250L);
        }
    }
}
