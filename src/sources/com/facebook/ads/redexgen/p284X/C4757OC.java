package com.facebook.ads.redexgen.p284X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* renamed from: com.facebook.ads.redexgen.X.OC */
/* loaded from: assets/audience_network.dex */
public class C4757OC extends AnimatorListenerAdapter {
    public final /* synthetic */ C5040Sl A00;
    public final /* synthetic */ boolean A01;

    public C4757OC(C5040Sl c5040Sl, boolean z) {
        this.A00 = c5040Sl;
        this.A01 = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        C4766OL c4766ol;
        C4475Jb c4475Jb;
        C4475Jb c4475Jb2;
        C5074TJ c5074tj;
        C5074TJ c5074tj2;
        super.onAnimationEnd(animator);
        c4766ol = this.A00.A0M;
        c4766ol.setTranslationY(0.0f);
        this.A00.A0T();
        if (!this.A01) {
            c5074tj = this.A00.A0J;
            if (c5074tj != null) {
                c5074tj2 = this.A00.A0J;
                c5074tj2.destroy();
            }
        }
        c4475Jb = this.A00.A0h;
        if (c4475Jb == null) {
            return;
        }
        c4475Jb2 = this.A00.A0h;
        c4475Jb2.setVisibility(this.A01 ? 8 : 0);
    }
}
