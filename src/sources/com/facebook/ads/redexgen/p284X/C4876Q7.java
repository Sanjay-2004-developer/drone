package com.facebook.ads.redexgen.p284X;

import android.animation.Animator;

/* renamed from: com.facebook.ads.redexgen.X.Q7 */
/* loaded from: assets/audience_network.dex */
public class C4876Q7 implements Animator.AnimatorListener {
    public final /* synthetic */ C4471JX A00;

    public C4876Q7(C4471JX c4471jx) {
        this.A00 = c4471jx;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.A00.A07(false);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.A00.A01 = null;
        this.A00.A02 = EnumC4874Q5.A03;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }
}
