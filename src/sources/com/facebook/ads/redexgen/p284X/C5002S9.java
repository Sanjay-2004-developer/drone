package com.facebook.ads.redexgen.p284X;

import android.view.animation.Animation;

/* renamed from: com.facebook.ads.redexgen.X.S9 */
/* loaded from: assets/audience_network.dex */
public class C5002S9 extends AnimationAnimationListenerC4589LU {
    public final /* synthetic */ C5001S8 A00;

    public C5002S9(C5001S8 c5001s8) {
        this.A00 = c5001s8;
    }

    @Override // com.facebook.ads.redexgen.p284X.AnimationAnimationListenerC4589LU, android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        C4590LV.A0H(this.A00.A01);
        this.A00.A00.ABk();
    }
}
