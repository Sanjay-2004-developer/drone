package com.ironsource.mediationsdk.ads.nativead.interfaces;

import com.ironsource.mediationsdk.ads.nativead.LevelPlayNativeAd;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo;
import com.ironsource.mediationsdk.testSuite.adBridge.C7123b;
import kotlin.Metadata;

@Metadata(m29323d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&J\u001c\u0010\b\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&¨\u0006\t"}, m29324d2 = {"Lcom/ironsource/mediationsdk/ads/nativead/interfaces/NativeAdInteractionListener;", "", C7123b.f16626f, "", "nativeAd", "Lcom/ironsource/mediationsdk/ads/nativead/LevelPlayNativeAd;", "adInfo", "Lcom/ironsource/mediationsdk/adunit/adapter/utility/AdInfo;", "onAdImpression", "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0}, m29328xi = 48)
/* loaded from: classes3.dex */
public interface NativeAdInteractionListener {
    void onAdClicked(LevelPlayNativeAd nativeAd, AdInfo adInfo);

    void onAdImpression(LevelPlayNativeAd nativeAd, AdInfo adInfo);
}
