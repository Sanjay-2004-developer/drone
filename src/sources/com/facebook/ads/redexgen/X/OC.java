package com.facebook.ads.redexgen.X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* loaded from: assets/audience_network.dex */
public class OC extends AnimatorListenerAdapter {
    public final /* synthetic */ C1073Sl A00;
    public final /* synthetic */ boolean A01;

    public OC(C1073Sl c1073Sl, boolean z) {
        this.A00 = c1073Sl;
        this.A01 = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        OL ol;
        C0834Jb c0834Jb;
        C0834Jb c0834Jb2;
        TJ tj;
        TJ tj2;
        super.onAnimationEnd(animator);
        ol = this.A00.A0M;
        ol.setTranslationY(0.0f);
        this.A00.A0T();
        if (!this.A01) {
            tj = this.A00.A0J;
            if (tj != null) {
                tj2 = this.A00.A0J;
                tj2.destroy();
            }
        }
        c0834Jb = this.A00.A0h;
        if (c0834Jb == null) {
            return;
        }
        c0834Jb2 = this.A00.A0h;
        c0834Jb2.setVisibility(this.A01 ? 8 : 0);
    }
}
