package com.applovin.mediation.hybridAds;

import android.os.Bundle;
import com.applovin.impl.mediation.p076a.ActivityC1544b;
import com.applovin.impl.mediation.p076a.C1545c;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.p105e.C1724ab;
import com.applovin.impl.sdk.p105e.C1742q;
import com.applovin.mediation.adapter.listeners.MaxAdapterListener;
import com.applovin.mediation.nativeAds.MaxNativeAd;
import com.applovin.mediation.nativeAds.MaxNativeAdView;
import com.applovin.mediation.nativeAds.MaxNativeAdViewBinder;
import com.applovin.sdk.C1872R;

/* loaded from: classes.dex */
public class MaxHybridNativeAdActivity extends ActivityC1544b {
    private MaxNativeAdView nativeAdView;

    /* renamed from: a */
    public void m10065a(C1545c c1545c, final MaxNativeAd maxNativeAd, C1760n c1760n, MaxAdapterListener maxAdapterListener) {
        super.m7303a(c1545c, c1760n, maxAdapterListener);
        MaxNativeAdView maxNativeAdView = new MaxNativeAdView(maxNativeAd, new MaxNativeAdViewBinder.Builder(C1872R.layout.max_hybrid_native_ad_view).setTitleTextViewId(C1872R.id.applovin_native_title_text_view).setBodyTextViewId(C1872R.id.applovin_native_body_text_view).setAdvertiserTextViewId(C1872R.id.applovin_native_advertiser_text_view).setIconImageViewId(C1872R.id.applovin_native_icon_image_view).setMediaContentViewGroupId(C1872R.id.applovin_native_media_content_view).setOptionsContentViewGroupId(C1872R.id.applovin_native_options_view).setCallToActionButtonId(C1872R.id.applovin_native_cta_button).build(), this);
        this.nativeAdView = maxNativeAdView;
        maxNativeAdView.renderCustomNativeAdView(maxNativeAd);
        Runnable runnable = new Runnable() { // from class: com.applovin.mediation.hybridAds.MaxHybridNativeAdActivity.1
            @Override // java.lang.Runnable
            public void run() {
                if (maxNativeAd.prepareForInteraction(MaxHybridNativeAdActivity.this.nativeAdView.getClickableViews(), MaxHybridNativeAdActivity.this.nativeAdView)) {
                    return;
                }
                maxNativeAd.prepareViewForInteraction(MaxHybridNativeAdActivity.this.nativeAdView);
            }
        };
        if (maxNativeAd.shouldPrepareViewForInteractionOnMainThread()) {
            runOnUiThread(runnable);
        } else {
            c1760n.m9106BO().m8929a(new C1724ab(c1760n, "MaxHybridNativeAdPrepareForInteraction", runnable), C1742q.b.MEDIATION_MAIN);
        }
    }

    @Override // com.applovin.impl.mediation.p076a.ActivityC1544b, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        m7302a(this.nativeAdView, "MaxHybridNativeAdActivity");
    }
}
