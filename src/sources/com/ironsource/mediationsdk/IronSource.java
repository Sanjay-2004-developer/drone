package com.ironsource.mediationsdk;

import android.app.Activity;
import android.content.Context;
import com.ironsource.mediationsdk.demandOnly.ISDemandOnlyBannerLayout;
import com.ironsource.mediationsdk.demandOnly.ISDemandOnlyInterstitialListener;
import com.ironsource.mediationsdk.demandOnly.ISDemandOnlyRewardedVideoListener;
import com.ironsource.mediationsdk.impressionData.ImpressionDataListener;
import com.ironsource.mediationsdk.logger.LogListener;
import com.ironsource.mediationsdk.model.InterstitialPlacement;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.mediationsdk.sdk.InitializationListener;
import com.ironsource.mediationsdk.sdk.InterstitialListener;
import com.ironsource.mediationsdk.sdk.LevelPlayInterstitialListener;
import com.ironsource.mediationsdk.sdk.LevelPlayRewardedVideoListener;
import com.ironsource.mediationsdk.sdk.LevelPlayRewardedVideoManualListener;
import com.ironsource.mediationsdk.sdk.OfferwallListener;
import com.ironsource.mediationsdk.sdk.RewardedVideoListener;
import com.ironsource.mediationsdk.sdk.RewardedVideoManualListener;
import com.ironsource.mediationsdk.sdk.SegmentListener;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public abstract class IronSource {

    public enum AD_UNIT {
        REWARDED_VIDEO("rewardedVideo"),
        INTERSTITIAL("interstitial"),
        OFFERWALL("offerwall"),
        BANNER("banner"),
        NATIVE_AD("nativeAd");


        /* renamed from: a */
        private String f15016a;

        AD_UNIT(String str) {
            this.f15016a = str;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.f15016a;
        }
    }

    public static void addImpressionDataListener(ImpressionDataListener impressionDataListener) {
        C7044g0.m21602o().mo21656b(impressionDataListener);
    }

    public static void clearRewardedVideoServerParameters() {
        C7044g0.m21602o().mo21653b();
    }

    public static IronSourceBannerLayout createBanner(Activity activity, ISBannerSize iSBannerSize) {
        return C7044g0.m21602o().m21649b(activity, iSBannerSize);
    }

    public static ISDemandOnlyBannerLayout createBannerForDemandOnly(Activity activity, ISBannerSize iSBannerSize) {
        return C7044g0.m21602o().mo21262a(activity, iSBannerSize);
    }

    public static void destroyBanner(IronSourceBannerLayout ironSourceBannerLayout) {
        C7044g0.m21602o().m21629a(ironSourceBannerLayout);
    }

    public static void destroyISDemandOnlyBanner(String str) {
        C7044g0.m21602o().mo21265c(str);
    }

    public static String getAdvertiserId(Context context) {
        return C7044g0.m21602o().mo21651b(context);
    }

    public static synchronized String getISDemandOnlyBiddingData(Context context) {
        String mo21260a;
        synchronized (IronSource.class) {
            mo21260a = C7044g0.m21602o().mo21260a(context);
        }
        return mo21260a;
    }

    public static InterstitialPlacement getInterstitialPlacementInfo(String str) {
        return C7044g0.m21602o().mo21670g(str);
    }

    @Deprecated
    public static void getOfferwallCredits() {
        C7044g0.m21602o().getOfferwallCredits();
    }

    public static Placement getRewardedVideoPlacementInfo(String str) {
        return C7044g0.m21602o().mo21674i(str);
    }

    public static void init(Context context, String str) {
        init(context, str, (AD_UNIT[]) null);
    }

    public static void init(Context context, String str, InitializationListener initializationListener) {
        init(context, str, initializationListener, null);
    }

    public static void init(Context context, String str, InitializationListener initializationListener, AD_UNIT... ad_unitArr) {
        C7044g0.m21602o().m21624a(context, str, false, initializationListener, ad_unitArr);
    }

    public static void init(Context context, String str, AD_UNIT... ad_unitArr) {
        C7044g0.m21602o().m21624a(context, str, false, null, ad_unitArr);
    }

    public static void initISDemandOnly(Context context, String str, AD_UNIT... ad_unitArr) {
        C7044g0.m21602o().mo21261a(context, str, ad_unitArr);
    }

    public static boolean isBannerPlacementCapped(String str) {
        return C7044g0.m21602o().m21685s(str);
    }

    public static boolean isISDemandOnlyInterstitialReady(String str) {
        return C7044g0.m21602o().mo21270f(str);
    }

    public static boolean isISDemandOnlyRewardedVideoAvailable(String str) {
        return C7044g0.m21602o().mo21275k(str);
    }

    public static boolean isInterstitialPlacementCapped(String str) {
        return C7044g0.m21602o().m21687t(str);
    }

    public static boolean isInterstitialReady() {
        return C7044g0.m21602o().m21614D();
    }

    @Deprecated
    public static boolean isOfferwallAvailable() {
        return C7044g0.m21602o().isOfferwallAvailable();
    }

    public static boolean isRewardedVideoAvailable() {
        return C7044g0.m21602o().m21615J();
    }

    public static boolean isRewardedVideoPlacementCapped(String str) {
        return C7044g0.m21602o().m21688u(str);
    }

    public static void launchTestSuite(Context context) {
        C7044g0.m21602o().m21664d(context);
    }

    public static void loadBanner(IronSourceBannerLayout ironSourceBannerLayout) {
        C7044g0.m21602o().m21655b(ironSourceBannerLayout);
    }

    public static void loadBanner(IronSourceBannerLayout ironSourceBannerLayout, String str) {
        C7044g0.m21602o().m21630a(ironSourceBannerLayout, str);
    }

    public static void loadISDemandOnlyBanner(Activity activity, ISDemandOnlyBannerLayout iSDemandOnlyBannerLayout, String str) {
        C7044g0.m21602o().mo21263a(activity, iSDemandOnlyBannerLayout, str);
    }

    public static void loadISDemandOnlyBannerWithAdm(Activity activity, ISDemandOnlyBannerLayout iSDemandOnlyBannerLayout, String str, String str2) {
        C7044g0.m21602o().mo21264a(activity, iSDemandOnlyBannerLayout, str, str2);
    }

    public static void loadISDemandOnlyInterstitial(Activity activity, String str) {
        C7044g0.m21602o().mo21266a(activity, str);
    }

    public static void loadISDemandOnlyInterstitialWithAdm(Activity activity, String str, String str2) {
        C7044g0.m21602o().mo21268b(activity, str, str2);
    }

    public static void loadISDemandOnlyRewardedVideo(Activity activity, String str) {
        C7044g0.m21602o().mo21274b(activity, str);
    }

    public static void loadISDemandOnlyRewardedVideoWithAdm(Activity activity, String str, String str2) {
        C7044g0.m21602o().mo21271a(activity, str, str2);
    }

    public static void loadInterstitial() {
        C7044g0.m21602o().m21616N();
    }

    public static void loadRewardedVideo() {
        C7044g0.m21602o().m21617O();
    }

    public static void onPause(Activity activity) {
        C7044g0.m21602o().m21623a(activity);
    }

    public static void onResume(Activity activity) {
        C7044g0.m21602o().m21654b(activity);
    }

    public static void removeImpressionDataListener(ImpressionDataListener impressionDataListener) {
        C7044g0.m21602o().mo21633a(impressionDataListener);
    }

    public static void removeInterstitialListener() {
        C7044g0.m21602o().mo21668f();
    }

    @Deprecated
    public static void removeOfferwallListener() {
        C7044g0.m21602o().mo21666e();
    }

    public static void removeRewardedVideoListener() {
        C7044g0.m21602o().mo21662d();
    }

    public static void setAdRevenueData(String str, JSONObject jSONObject) {
        C7044g0.m21602o().m21645a(str, jSONObject);
    }

    public static void setAdaptersDebug(boolean z) {
        C7044g0.m21602o().mo21648a(z);
    }

    public static void setConsent(boolean z) {
        C7044g0.m21602o().m21658b(z);
    }

    public static boolean setDynamicUserId(String str) {
        return C7044g0.m21602o().mo21667e(str);
    }

    public static void setISDemandOnlyInterstitialListener(ISDemandOnlyInterstitialListener iSDemandOnlyInterstitialListener) {
        C7044g0.m21602o().mo21267a(iSDemandOnlyInterstitialListener);
    }

    public static void setISDemandOnlyRewardedVideoListener(ISDemandOnlyRewardedVideoListener iSDemandOnlyRewardedVideoListener) {
        C7044g0.m21602o().mo21272a(iSDemandOnlyRewardedVideoListener);
    }

    @Deprecated
    public static void setInterstitialListener(InterstitialListener interstitialListener) {
        C7044g0.m21602o().m21635a(interstitialListener);
    }

    public static void setLevelPlayInterstitialListener(LevelPlayInterstitialListener levelPlayInterstitialListener) {
        C7044g0.m21602o().m21636a(levelPlayInterstitialListener);
    }

    public static void setLevelPlayRewardedVideoListener(LevelPlayRewardedVideoListener levelPlayRewardedVideoListener) {
        C7044g0.m21602o().m21637a(levelPlayRewardedVideoListener);
    }

    public static void setLevelPlayRewardedVideoManualListener(LevelPlayRewardedVideoManualListener levelPlayRewardedVideoManualListener) {
        C7044g0.m21602o().m21638a(levelPlayRewardedVideoManualListener);
    }

    public static void setLogListener(LogListener logListener) {
        C7044g0.m21602o().mo21634a(logListener);
    }

    public static void setManualLoadRewardedVideo(RewardedVideoManualListener rewardedVideoManualListener) {
        C7044g0.m21602o().m21641a(rewardedVideoManualListener);
    }

    public static void setMediationType(String str) {
        C7044g0.m21602o().mo21672h(str);
    }

    public static void setMetaData(String str, String str2) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(str2);
        C7044g0.m21602o().m21644a(str, arrayList);
    }

    public static void setMetaData(String str, List<String> list) {
        C7044g0.m21602o().m21644a(str, list);
    }

    public static void setNetworkData(String str, JSONObject jSONObject) {
        C7044g0.m21602o().m21657b(str, jSONObject);
    }

    @Deprecated
    public static void setOfferwallListener(OfferwallListener offerwallListener) {
        C7044g0.m21602o().mo21639a(offerwallListener);
    }

    @Deprecated
    public static void setRewardedVideoListener(RewardedVideoListener rewardedVideoListener) {
        C7044g0.m21602o().m21640a(rewardedVideoListener);
    }

    public static void setRewardedVideoServerParameters(Map<String, String> map) {
        C7044g0.m21602o().mo21647a(map);
    }

    public static void setSegment(IronSourceSegment ironSourceSegment) {
        C7044g0.m21602o().m21631a(ironSourceSegment);
    }

    public static void setSegmentListener(SegmentListener segmentListener) {
        C7044g0.m21602o().m21642a(segmentListener);
    }

    public static void setUserId(String str) {
        C7044g0.m21602o().m21689v(str);
    }

    public static void setWaterfallConfiguration(WaterfallConfiguration waterfallConfiguration, AD_UNIT ad_unit) {
        C7044g0.m21602o().m21627a(ad_unit, waterfallConfiguration);
    }

    public static void shouldTrackNetworkState(Context context, boolean z) {
        C7044g0.m21602o().mo21625a(context, z);
    }

    public static void showISDemandOnlyInterstitial(String str) {
        C7044g0.m21602o().mo21269b(str);
    }

    public static void showISDemandOnlyRewardedVideo(String str) {
        C7044g0.m21602o().mo21273a(str);
    }

    public static void showInterstitial() {
        C7044g0.m21602o().m21660c((Activity) null);
    }

    public static void showInterstitial(Activity activity) {
        C7044g0.m21602o().m21660c(activity);
    }

    public static void showInterstitial(Activity activity, String str) {
        C7044g0.m21602o().m21661c(activity, str);
    }

    public static void showInterstitial(String str) {
        C7044g0.m21602o().m21661c(null, str);
    }

    @Deprecated
    public static void showOfferwall() {
        C7044g0.m21602o().mo21659c();
    }

    @Deprecated
    public static void showOfferwall(String str) {
        C7044g0.m21602o().mo21676j(str);
    }

    public static void showRewardedVideo() {
        C7044g0.m21602o().m21663d((Activity) null);
    }

    public static void showRewardedVideo(Activity activity) {
        C7044g0.m21602o().m21663d(activity);
    }

    public static void showRewardedVideo(Activity activity, String str) {
        C7044g0.m21602o().m21669f(activity, str);
    }

    public static void showRewardedVideo(String str) {
        C7044g0.m21602o().m21669f(null, str);
    }
}
