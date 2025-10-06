package com.facebook.ads.redexgen.p284X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/* renamed from: com.facebook.ads.redexgen.X.Pv */
/* loaded from: assets/audience_network.dex */
public class C4864Pv extends AnimatorListenerAdapter {
    public final /* synthetic */ C4493Ju A00;

    public C4864Pv(C4493Ju c4493Ju) {
        this.A00 = c4493Ju;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        View view;
        view = this.A00.A00;
        view.setVisibility(8);
    }
}
