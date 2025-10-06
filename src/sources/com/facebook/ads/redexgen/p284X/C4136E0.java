package com.facebook.ads.redexgen.p284X;

import android.widget.FrameLayout;
import com.facebook.ads.AdOptionsView;
import com.facebook.ads.MediaView;
import com.facebook.ads.NativeAd;
import com.facebook.ads.NativeAdLayout;

/* renamed from: com.facebook.ads.redexgen.X.E0 */
/* loaded from: assets/audience_network.dex */
public final class C4136E0 extends C5400Yd {
    public InterfaceC4841PY A00;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public final void A04(NativeAdLayout nativeAdLayout, C5371YA c5371ya, NativeAd nativeAd, C4446J6 c4446j6) {
        C4727Ni c4727Ni = new C4727Ni(c5371ya);
        MediaView mediaView = new MediaView(c5371ya);
        AdOptionsView adOptionsView = new AdOptionsView(c5371ya, nativeAd, nativeAdLayout);
        c4446j6.A09(adOptionsView, 28);
        this.A00 = new C4970Rd(c5371ya, nativeAd, c4446j6, C5135UJ.A0L(nativeAd.getInternalNativeAd()).A17(), c4727Ni, mediaView, adOptionsView);
        C4590LV.A0M(nativeAdLayout, c4446j6.A00());
        nativeAd.registerViewForInteraction(nativeAdLayout, mediaView, c4727Ni, this.A00.getViewsForInteraction());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        nativeAdLayout.addView(this.A00.getView(), layoutParams);
    }

    @Override // com.facebook.ads.redexgen.p284X.C36395O, com.facebook.ads.internal.api.AdComponentViewParentApi
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.A00.unregisterView();
    }
}
