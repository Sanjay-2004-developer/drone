package com.facebook.ads.redexgen.p284X;

import android.animation.Animator;
import android.view.View;

/* renamed from: com.facebook.ads.redexgen.X.QE */
/* loaded from: assets/audience_network.dex */
public class C4883QE implements Animator.AnimatorListener {
    public final /* synthetic */ C4467JT A00;

    public C4883QE(C4467JT c4467jt) {
        this.A00 = c4467jt;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.A00.A09(false);
        this.A00.A04();
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        View view;
        this.A00.A01 = EnumC4874Q5.A05;
        view = this.A00.A05;
        C4590LV.A0H(view);
        this.A00.A04();
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }
}
