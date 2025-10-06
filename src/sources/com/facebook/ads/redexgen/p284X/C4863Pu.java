package com.facebook.ads.redexgen.p284X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.os.Handler;

/* renamed from: com.facebook.ads.redexgen.X.Pu */
/* loaded from: assets/audience_network.dex */
public class C4863Pu extends AnimatorListenerAdapter {
    public final /* synthetic */ C37196l A00;

    public C4863Pu(C37196l c37196l) {
        this.A00 = c37196l;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        Handler handler;
        handler = this.A00.A00.A04;
        handler.postDelayed(new C4496Jx(this), 2000L);
    }
}
