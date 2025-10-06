package com.facebook.ads.redexgen.p284X;

import android.graphics.drawable.Drawable;
import android.view.View;

/* renamed from: com.facebook.ads.redexgen.X.EM */
/* loaded from: assets/audience_network.dex */
public class C4158EM extends C5446ZP {
    @Override // com.facebook.ads.redexgen.p284X.C35093G
    public final int A03(View view) {
        return view.getImportantForAccessibility();
    }

    @Override // com.facebook.ads.redexgen.p284X.C35093G
    public final int A05(View view) {
        return view.getMinimumHeight();
    }

    @Override // com.facebook.ads.redexgen.p284X.C35093G
    public final int A06(View view) {
        return view.getMinimumWidth();
    }

    @Override // com.facebook.ads.redexgen.p284X.C35093G
    public final void A0A(View view) {
        view.postInvalidateOnAnimation();
    }

    @Override // com.facebook.ads.redexgen.p284X.C35093G
    public void A0C(View view, int i2) {
        if (i2 == 4) {
            i2 = 2;
        }
        view.setImportantForAccessibility(i2);
    }

    @Override // com.facebook.ads.redexgen.p284X.C35093G
    public final void A0D(View view, Drawable drawable) {
        view.setBackground(drawable);
    }

    @Override // com.facebook.ads.redexgen.p284X.C35093G
    public final void A0G(View view, Runnable runnable) {
        view.postOnAnimation(runnable);
    }

    @Override // com.facebook.ads.redexgen.p284X.C35093G
    public final void A0H(View view, Runnable runnable, long j2) {
        view.postOnAnimationDelayed(runnable, j2);
    }

    @Override // com.facebook.ads.redexgen.p284X.C35093G
    public final boolean A0I(View view) {
        return view.hasTransientState();
    }
}
