package com.facebook.ads.redexgen.p284X;

import android.animation.Animator;

/* renamed from: com.facebook.ads.redexgen.X.QD */
/* loaded from: assets/audience_network.dex */
public class C4882QD implements Animator.AnimatorListener {
    public final /* synthetic */ C4467JT A00;

    public C4882QD(C4467JT c4467jt) {
        this.A00 = c4467jt;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.A00.A08(false);
        this.A00.A04();
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.A00.A00 = null;
        this.A00.A01 = EnumC4874Q5.A03;
        this.A00.A04();
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }
}
