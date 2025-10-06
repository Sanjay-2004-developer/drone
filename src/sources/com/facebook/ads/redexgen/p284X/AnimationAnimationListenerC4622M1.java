package com.facebook.ads.redexgen.p284X;

import android.os.Handler;
import android.view.animation.Animation;

/* renamed from: com.facebook.ads.redexgen.X.M1 */
/* loaded from: assets/audience_network.dex */
public class AnimationAnimationListenerC4622M1 implements Animation.AnimationListener {
    public final /* synthetic */ C36345J A00;
    public final /* synthetic */ AbstractC5094Td A01;
    public final /* synthetic */ AbstractC5094Td A02;

    public AnimationAnimationListenerC4622M1(AbstractC5094Td abstractC5094Td, AbstractC5094Td abstractC5094Td2, C36345J c36345j) {
        this.A01 = abstractC5094Td;
        this.A02 = abstractC5094Td2;
        this.A00 = c36345j;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        this.A01.A04 = false;
        C4590LV.A0H(this.A02);
        new Handler().postDelayed(new C5097Tg(this), 200L);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
    }
}
