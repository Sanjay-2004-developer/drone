package com.facebook.ads.redexgen.p284X;

import android.animation.ValueAnimator;
import android.view.View;

/* renamed from: com.facebook.ads.redexgen.X.OB */
/* loaded from: assets/audience_network.dex */
public class C4756OB implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ C5040Sl A00;

    public C4756OB(C5040Sl c5040Sl) {
        this.A00 = c5040Sl;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        View view;
        View view2;
        Integer num = (Integer) valueAnimator.getAnimatedValue();
        view = this.A00.A0A;
        view.getLayoutParams().height = num.intValue();
        view2 = this.A00.A0A;
        view2.requestLayout();
    }
}
