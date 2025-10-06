package com.facebook.ads.redexgen.X;

/* loaded from: assets/audience_network.dex */
public class T1 extends K8 {
    public final /* synthetic */ C0932Na A00;

    public T1(C0932Na c0932Na) {
        this.A00 = c0932Na;
    }

    @Override // com.facebook.ads.redexgen.X.K8
    public final void A06() {
        Runnable runnable;
        int i2;
        this.A00.setPressed(false);
        C0932Na c0932Na = this.A00;
        runnable = c0932Na.A08;
        i2 = this.A00.A07;
        c0932Na.postOnAnimationDelayed(runnable, i2);
    }
}
