package com.facebook.ads.redexgen.p284X;

import android.R;

/* renamed from: com.facebook.ads.redexgen.X.Tg */
/* loaded from: assets/audience_network.dex */
public class C5097Tg extends AbstractRunnableC4507K8 {
    public final /* synthetic */ AnimationAnimationListenerC4622M1 A00;

    public C5097Tg(AnimationAnimationListenerC4622M1 animationAnimationListenerC4622M1) {
        this.A00 = animationAnimationListenerC4622M1;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractRunnableC4507K8
    public final void A06() {
        this.A00.A00.finish(3);
        this.A00.A00.A0J().overridePendingTransition(17432576, R.anim.fade_out);
    }
}
