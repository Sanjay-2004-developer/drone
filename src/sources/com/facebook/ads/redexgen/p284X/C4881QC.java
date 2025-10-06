package com.facebook.ads.redexgen.p284X;

import android.animation.Animator;
import android.animation.ValueAnimator;

/* renamed from: com.facebook.ads.redexgen.X.QC */
/* loaded from: assets/audience_network.dex */
public class C4881QC implements Animator.AnimatorListener {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ C4469JV A02;

    public C4881QC(C4469JV c4469jv, int i2, int i3) {
        this.A02 = c4469jv;
        this.A01 = i2;
        this.A00 = i3;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        ValueAnimator valueAnimator;
        ValueAnimator valueAnimator2;
        this.A02.A07(this.A00, this.A01, false);
        valueAnimator = this.A02.A00;
        if (valueAnimator != null) {
            valueAnimator2 = this.A02.A00;
            valueAnimator2.removeAllListeners();
            this.A02.A00 = null;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i2;
        EnumC4874Q5 enumC4874Q5;
        ValueAnimator valueAnimator;
        ValueAnimator valueAnimator2;
        C4469JV c4469jv = this.A02;
        int i3 = this.A01;
        i2 = c4469jv.A04;
        if (i3 == i2) {
            enumC4874Q5 = EnumC4874Q5.A03;
        } else {
            enumC4874Q5 = EnumC4874Q5.A05;
        }
        c4469jv.A01 = enumC4874Q5;
        valueAnimator = this.A02.A00;
        if (valueAnimator != null) {
            valueAnimator2 = this.A02.A00;
            valueAnimator2.removeAllListeners();
            this.A02.A00 = null;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }
}
