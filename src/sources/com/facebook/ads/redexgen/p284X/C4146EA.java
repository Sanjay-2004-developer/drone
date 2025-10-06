package com.facebook.ads.redexgen.p284X;

import android.widget.FrameLayout;
import com.facebook.ads.AdOptionsView;
import com.facebook.ads.MediaView;
import com.facebook.ads.NativeAdLayout;
import com.facebook.ads.NativeBannerAd;

/* renamed from: com.facebook.ads.redexgen.X.EA */
/* loaded from: assets/audience_network.dex */
public final class C4146EA extends C5400Yd {
    public InterfaceC4841PY A00;

    public final void A04(C5371YA c5371ya, NativeBannerAd nativeBannerAd, C4446J6 c4446j6, NativeAdLayout nativeAdLayout) {
        MediaView mediaView = new MediaView(nativeAdLayout.getContext());
        AdOptionsView adOptionsView = new AdOptionsView(nativeAdLayout.getContext(), nativeBannerAd, nativeAdLayout);
        c4446j6.A09(adOptionsView, 20);
        this.A00 = new C4971Re(c5371ya, nativeBannerAd, c4446j6, C5135UJ.A0L(nativeBannerAd.getInternalNativeAd()).A17(), mediaView, adOptionsView);
        C4590LV.A0M(nativeAdLayout, c4446j6.A00());
        nativeBannerAd.registerViewForInteraction(nativeAdLayout, mediaView, this.A00.getViewsForInteraction());
        FrameLayout.LayoutParams contentParams = new FrameLayout.LayoutParams(-1, -1);
        contentParams.gravity = 17;
        nativeAdLayout.addView(this.A00.getView(), contentParams);
    }

    @Override // com.facebook.ads.redexgen.p284X.C36395O, com.facebook.ads.internal.api.AdComponentViewParentApi
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.A00.unregisterView();
    }
}
