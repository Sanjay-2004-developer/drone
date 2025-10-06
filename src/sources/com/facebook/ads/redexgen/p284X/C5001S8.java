package com.facebook.ads.redexgen.p284X;

import android.view.animation.AccelerateInterpolator;
import android.view.animation.AlphaAnimation;

/* renamed from: com.facebook.ads.redexgen.X.S8 */
/* loaded from: assets/audience_network.dex */
public class C5001S8 extends AbstractRunnableC4507K8 {
    public final /* synthetic */ InterfaceC4809P2 A00;
    public final /* synthetic */ C4810P3 A01;

    public C5001S8(C4810P3 c4810p3, InterfaceC4809P2 interfaceC4809P2) {
        this.A01 = c4810p3;
        this.A00 = interfaceC4809P2;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractRunnableC4507K8
    public final void A06() {
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation.setDuration(300L);
        alphaAnimation.setInterpolator(new AccelerateInterpolator());
        alphaAnimation.setAnimationListener(new C5002S9(this));
        this.A01.startAnimation(alphaAnimation);
    }
}
