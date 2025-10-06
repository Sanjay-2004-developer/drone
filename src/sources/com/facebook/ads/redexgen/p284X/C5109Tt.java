package com.facebook.ads.redexgen.p284X;

import android.view.View;
import android.view.animation.Animation;
import android.view.animation.ScaleAnimation;

/* renamed from: com.facebook.ads.redexgen.X.Tt */
/* loaded from: assets/audience_network.dex */
public class C5109Tt extends AnimationAnimationListenerC4589LU {
    public final /* synthetic */ View A00;
    public final /* synthetic */ ScaleAnimation A01;

    public C5109Tt(View view, ScaleAnimation scaleAnimation) {
        this.A00 = view;
        this.A01 = scaleAnimation;
    }

    @Override // com.facebook.ads.redexgen.p284X.AnimationAnimationListenerC4589LU, android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        this.A00.startAnimation(this.A01);
    }
}
