package com.applovin.mediation.adapters;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.amazon.aps.shared.util.APSSharedUtil;
import com.amazon.device.ads.AdError;
import com.amazon.device.ads.AdRegistration;
import com.amazon.device.ads.DTBAdBannerListener;
import com.amazon.device.ads.DTBAdCallback;
import com.amazon.device.ads.DTBAdInterstitial;
import com.amazon.device.ads.DTBAdInterstitialListener;
import com.amazon.device.ads.DTBAdLoader;
import com.amazon.device.ads.DTBAdResponse;
import com.amazon.device.ads.DTBAdView;
import com.amazon.device.ads.SDKUtilities;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxReward;
import com.applovin.mediation.adapter.MaxAdViewAdapter;
import com.applovin.mediation.adapter.MaxAdapter;
import com.applovin.mediation.adapter.MaxAdapterError;
import com.applovin.mediation.adapter.MaxInterstitialAdapter;
import com.applovin.mediation.adapter.MaxRewardedAdapter;
import com.applovin.mediation.adapter.MaxSignalProvider;
import com.applovin.mediation.adapter.listeners.MaxAdViewAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxInterstitialAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxSignalCollectionListener;
import com.applovin.mediation.adapter.parameters.MaxAdapterInitializationParameters;
import com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters;
import com.applovin.mediation.adapter.parameters.MaxAdapterSignalCollectionParameters;
import com.applovin.mediation.adapters.amazonadmarketplace.BuildConfig;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes.dex */
public class AmazonAdMarketplaceMediationAdapter extends MediationAdapterBase implements MaxSignalProvider, MaxAdViewAdapter, MaxInterstitialAdapter, MaxRewardedAdapter {
    private DTBAdView adView;
    private DTBAdInterstitial interstitialAd;
    private DTBAdInterstitial rewardedAd;
    private static final Map<MaxAdFormat, DTBAdLoader> adLoaders = Collections.synchronizedMap(new HashMap());
    private static final Set<Integer> usedAdLoaders = new HashSet();
    private static final Map<String, MediationHints> mediationHintsCache = new HashMap();
    private static final Object mediationHintsCacheLock = new Object();
    private static final Map<MaxAdFormat, String> creativeIds = new HashMap();
    private static final Object creativeIdsLock = new Object();
    private static final Map<MaxAdFormat, String> hashedBidderIds = new HashMap();
    private static final Object hashedBidderIdsLock = new Object();

    @Override // com.applovin.mediation.adapter.MaxAdapter
    public String getAdapterVersion() {
        return BuildConfig.VERSION_NAME;
    }

    public AmazonAdMarketplaceMediationAdapter(final AppLovinSdk sdk) {
        super(sdk);
    }

    @Override // com.applovin.mediation.adapter.MaxAdapter
    public void initialize(final MaxAdapterInitializationParameters parameters, final Activity activity, final MaxAdapter.OnCompletionListener onCompletionListener) {
        if (parameters.isTesting()) {
            AdRegistration.enableTesting(true);
            AdRegistration.enableLogging(true);
        }
        onCompletionListener.onCompletion(MaxAdapter.InitializationStatus.DOES_NOT_APPLY, null);
    }

    @Override // com.applovin.mediation.adapter.MaxAdapter
    public String getSdkVersion() {
        return AdRegistration.getVersion();
    }

    @Override // com.applovin.mediation.adapter.MaxAdapter
    public void onDestroy() {
        this.adView = null;
        this.interstitialAd = null;
        this.rewardedAd = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0051  */
    @Override // com.applovin.mediation.adapter.MaxSignalProvider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void collectSignal(final com.applovin.mediation.adapter.parameters.MaxAdapterSignalCollectionParameters r9, final android.app.Activity r10, final com.applovin.mediation.adapter.listeners.MaxSignalCollectionListener r11) {
        /*
            r8 = this;
            com.applovin.mediation.MaxAdFormat r10 = r9.getAdFormat()
            java.util.Map r0 = r9.getLocalExtraParameters()
            java.lang.String r1 = "amazon_ad_response"
            java.lang.Object r0 = r0.get(r1)
            java.util.Map r2 = r9.getLocalExtraParameters()
            java.lang.String r3 = "amazon_ad_error"
            java.lang.Object r2 = r2.get(r3)
            boolean r4 = r0 instanceof com.amazon.device.ads.DTBAdResponse
            if (r4 == 0) goto L4c
            r5 = r0
            com.amazon.device.ads.DTBAdResponse r5 = (com.amazon.device.ads.DTBAdResponse) r5
            com.amazon.device.ads.DTBAdRequest r5 = r5.getAdLoader()
            java.util.Set<java.lang.Integer> r6 = com.applovin.mediation.adapters.AmazonAdMarketplaceMediationAdapter.usedAdLoaders
            int r7 = r5.hashCode()
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            boolean r6 = r6.contains(r7)
            if (r6 != 0) goto L45
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r6 = "Using ad loader from ad response object: "
            r1.<init>(r6)
            r1.append(r5)
            java.lang.String r1 = r1.toString()
            r8.m10055d(r1)
            goto L4d
        L45:
            java.util.Map r5 = r9.getLocalExtraParameters()
            r5.remove(r1)
        L4c:
            r5 = 0
        L4d:
            boolean r1 = r2 instanceof com.amazon.device.ads.AdError
            if (r1 == 0) goto L82
            r1 = r2
            com.amazon.device.ads.AdError r1 = (com.amazon.device.ads.AdError) r1
            com.amazon.device.ads.DTBAdRequest r1 = r1.getAdLoader()
            java.util.Set<java.lang.Integer> r6 = com.applovin.mediation.adapters.AmazonAdMarketplaceMediationAdapter.usedAdLoaders
            int r7 = r1.hashCode()
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            boolean r6 = r6.contains(r7)
            if (r6 != 0) goto L7b
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r5 = "Using ad loader from ad error object: "
            r3.<init>(r5)
            r3.append(r1)
            java.lang.String r3 = r3.toString()
            r8.m10055d(r3)
            r5 = r1
            goto L82
        L7b:
            java.util.Map r1 = r9.getLocalExtraParameters()
            r1.remove(r3)
        L82:
            java.util.Map<com.applovin.mediation.MaxAdFormat, com.amazon.device.ads.DTBAdLoader> r1 = com.applovin.mediation.adapters.AmazonAdMarketplaceMediationAdapter.adLoaders
            java.lang.Object r3 = r1.get(r10)
            com.amazon.device.ads.DTBAdLoader r3 = (com.amazon.device.ads.DTBAdLoader) r3
            if (r5 == 0) goto Le2
            if (r5 != r3) goto La3
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Passed in ad loader same as current ad loader: "
            r0.<init>(r1)
            r0.append(r3)
            java.lang.String r0 = r0.toString()
            r8.m10055d(r0)
            r8.loadSubsequentSignal(r5, r9, r10, r11)
            goto Lfe
        La3:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "New loader passed in for "
            r6.<init>(r7)
            r6.append(r10)
            java.lang.String r7 = ": "
            r6.append(r7)
            r6.append(r5)
            java.lang.String r7 = ", replacing current ad loader: "
            r6.append(r7)
            r6.append(r3)
            java.lang.String r3 = r6.toString()
            r8.m10055d(r3)
            r1.put(r10, r5)
            java.util.Set<java.lang.Integer> r1 = com.applovin.mediation.adapters.AmazonAdMarketplaceMediationAdapter.usedAdLoaders
            int r3 = r5.hashCode()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r1.add(r3)
            if (r4 == 0) goto Ldc
            com.amazon.device.ads.DTBAdResponse r0 = (com.amazon.device.ads.DTBAdResponse) r0
            r8.processAdResponse(r9, r0, r10, r11)
            goto Lfe
        Ldc:
            com.amazon.device.ads.AdError r2 = (com.amazon.device.ads.AdError) r2
            r8.failSignalCollection(r2, r11)
            goto Lfe
        Le2:
            if (r3 == 0) goto Lf9
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Using cached ad loader: "
            r0.<init>(r1)
            r0.append(r3)
            java.lang.String r0 = r0.toString()
            r8.m10055d(r0)
            r8.loadSubsequentSignal(r3, r9, r10, r11)
            goto Lfe
        Lf9:
            java.lang.String r9 = "DTBAdResponse or AdError not passed in ad load API"
            r8.failSignalCollection(r9, r11)
        Lfe:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.mediation.adapters.AmazonAdMarketplaceMediationAdapter.collectSignal(com.applovin.mediation.adapter.parameters.MaxAdapterSignalCollectionParameters, android.app.Activity, com.applovin.mediation.adapter.listeners.MaxSignalCollectionListener):void");
    }

    private void loadSubsequentSignal(final DTBAdLoader adLoader, final MaxAdapterSignalCollectionParameters parameters, final MaxAdFormat adFormat, final MaxSignalCollectionListener callback) {
        m10055d("Found existing ad loader (" + adLoader + ") for format: " + adFormat + " - loading...");
        adLoader.loadAd(new DTBAdCallback() { // from class: com.applovin.mediation.adapters.AmazonAdMarketplaceMediationAdapter.1
            @Override // com.amazon.device.ads.DTBAdCallback
            public void onSuccess(final DTBAdResponse dtbAdResponse) {
                AmazonAdMarketplaceMediationAdapter.adLoaders.put(adFormat, dtbAdResponse.getAdLoader());
                AmazonAdMarketplaceMediationAdapter.usedAdLoaders.add(Integer.valueOf(dtbAdResponse.getAdLoader().hashCode()));
                AmazonAdMarketplaceMediationAdapter.this.m10055d("Signal collected for ad loader: " + dtbAdResponse.getAdLoader());
                AmazonAdMarketplaceMediationAdapter.this.processAdResponse(parameters, dtbAdResponse, adFormat, callback);
            }

            @Override // com.amazon.device.ads.DTBAdCallback
            public void onFailure(final AdError adError) {
                AmazonAdMarketplaceMediationAdapter.adLoaders.put(adFormat, adError.getAdLoader());
                AmazonAdMarketplaceMediationAdapter.usedAdLoaders.add(Integer.valueOf(adError.getAdLoader().hashCode()));
                AmazonAdMarketplaceMediationAdapter.this.m10055d("Signal failed to collect for ad loader: " + adError.getAdLoader());
                AmazonAdMarketplaceMediationAdapter.this.failSignalCollection(adError, callback);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void processAdResponse(final MaxAdapterSignalCollectionParameters parameters, final DTBAdResponse adResponse, final MaxAdFormat adFormat, final MaxSignalCollectionListener callback) {
        String valueOf;
        m10055d("Processing ad response...");
        String pricePoint = SDKUtilities.getPricePoint(adResponse);
        if (AppLovinSdkUtils.isValidString(pricePoint)) {
            MediationHints mediationHints = new MediationHints(SDKUtilities.getBidInfo(adResponse));
            String mediationHintsCacheId = getMediationHintsCacheId(pricePoint, adFormat);
            synchronized (mediationHintsCacheLock) {
                mediationHintsCache.put(mediationHintsCacheId, mediationHints);
            }
            long millis = TimeUnit.SECONDS.toMillis(parameters.getServerParameters().getLong("mediation_hints_cleanup_delay_sec", TimeUnit.MINUTES.toSeconds(5L)));
            if (millis > 0) {
                AppLovinSdkUtils.runOnUiThreadDelayed(new CleanupMediationHintsTask(mediationHintsCacheId, mediationHints), millis);
            }
            if (adFormat.isAdViewAd()) {
                valueOf = String.valueOf(adResponse.getDefaultDisplayAdsRequestCustomParams().get("amznp"));
            } else {
                valueOf = String.valueOf(adResponse.getDefaultVideoAdsRequestCustomParams().get("amznp"));
            }
            setHashedBidderId(adFormat, valueOf);
            setCreativeId(adFormat, adResponse.getCrid());
            m10055d("Successfully loaded encoded bid id: " + pricePoint);
            callback.onSignalCollected(pricePoint);
            return;
        }
        failSignalCollection("Received empty bid id", callback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void failSignalCollection(final AdError adError, final MaxSignalCollectionListener callback) {
        failSignalCollection("Signal collection failed: " + adError.getCode() + " - " + adError.getMessage(), callback);
    }

    private void failSignalCollection(final String errorMessage, final MaxSignalCollectionListener callback) {
        m10056e(errorMessage);
        callback.onSignalCollectionFailed(errorMessage);
    }

    @Override // com.applovin.mediation.adapter.MaxAdViewAdapter
    public void loadAdViewAd(final MaxAdapterResponseParameters parameters, final MaxAdFormat adFormat, final Activity activity, final MaxAdViewAdapterListener listener) {
        MediationHints mediationHints;
        String string = parameters.getServerParameters().getString("encoded_bid_id");
        m10055d("Loading " + adFormat.getLabel() + " ad view ad for encoded bid id: " + string + APSSharedUtil.TRUNCATE_SEPARATOR);
        if (TextUtils.isEmpty(string)) {
            listener.onAdViewAdLoadFailed(MaxAdapterError.INVALID_CONFIGURATION);
            return;
        }
        String mediationHintsCacheId = getMediationHintsCacheId(string, adFormat);
        synchronized (mediationHintsCacheLock) {
            Map<String, MediationHints> map = mediationHintsCache;
            mediationHints = map.get(mediationHintsCacheId);
            map.remove(mediationHintsCacheId);
        }
        if (mediationHints != null) {
            DTBAdView dTBAdView = new DTBAdView(getContext(activity), new AdViewListener(adFormat, listener));
            this.adView = dTBAdView;
            dTBAdView.fetchAd(mediationHints.value);
        } else {
            m10056e("Unable to find mediation hints");
            listener.onAdViewAdLoadFailed(MaxAdapterError.INVALID_LOAD_STATE);
        }
    }

    @Override // com.applovin.mediation.adapter.MaxInterstitialAdapter
    public void loadInterstitialAd(final MaxAdapterResponseParameters parameters, final Activity activity, final MaxInterstitialAdapterListener listener) {
        String string = parameters.getServerParameters().getString("encoded_bid_id");
        m10055d("Loading interstitial ad for encoded bid id: " + string + APSSharedUtil.TRUNCATE_SEPARATOR);
        if (TextUtils.isEmpty(string)) {
            listener.onInterstitialAdLoadFailed(MaxAdapterError.INVALID_CONFIGURATION);
            return;
        }
        this.interstitialAd = new DTBAdInterstitial(activity, new InterstitialListener(listener));
        if (loadFullscreenAd(getMediationHintsCacheId(string, MaxAdFormat.INTERSTITIAL), this.interstitialAd)) {
            return;
        }
        listener.onInterstitialAdLoadFailed(MaxAdapterError.INVALID_LOAD_STATE);
    }

    @Override // com.applovin.mediation.adapter.MaxInterstitialAdapter
    public void showInterstitialAd(final MaxAdapterResponseParameters parameters, final Activity activity, final MaxInterstitialAdapterListener listener) {
        log("Showing interstitial ad...");
        DTBAdInterstitial dTBAdInterstitial = this.interstitialAd;
        if (dTBAdInterstitial != null) {
            dTBAdInterstitial.show();
        } else {
            m10056e("Interstitial ad is null");
            listener.onInterstitialAdDisplayFailed(new MaxAdapterError(MaxAdapterError.ERROR_CODE_AD_DISPLAY_FAILED, "Ad Display Failed", 0, "Interstitial ad is null"));
        }
    }

    @Override // com.applovin.mediation.adapter.MaxRewardedAdapter
    public void loadRewardedAd(final MaxAdapterResponseParameters parameters, final Activity activity, final MaxRewardedAdapterListener listener) {
        String string = parameters.getServerParameters().getString("encoded_bid_id");
        m10055d("Loading rewarded ad for encoded bid id: " + string + APSSharedUtil.TRUNCATE_SEPARATOR);
        if (TextUtils.isEmpty(string)) {
            listener.onRewardedAdLoadFailed(MaxAdapterError.INVALID_CONFIGURATION);
            return;
        }
        this.rewardedAd = new DTBAdInterstitial(activity, new RewardedAdListener(listener));
        if (loadFullscreenAd(getMediationHintsCacheId(string, MaxAdFormat.REWARDED), this.rewardedAd)) {
            return;
        }
        listener.onRewardedAdLoadFailed(MaxAdapterError.INVALID_LOAD_STATE);
    }

    @Override // com.applovin.mediation.adapter.MaxRewardedAdapter
    public void showRewardedAd(final MaxAdapterResponseParameters parameters, final Activity activity, final MaxRewardedAdapterListener listener) {
        log("Showing rewarded ad...");
        if (this.rewardedAd != null) {
            configureReward(parameters);
            this.rewardedAd.show();
        } else {
            m10056e("Rewarded ad is null");
            listener.onRewardedAdDisplayFailed(new MaxAdapterError(MaxAdapterError.ERROR_CODE_AD_DISPLAY_FAILED, "Ad Display Failed", 0, "Rewarded ad is null"));
        }
    }

    private boolean loadFullscreenAd(final String mediationHintsCacheId, final DTBAdInterstitial interstitial) {
        MediationHints mediationHints;
        synchronized (mediationHintsCacheLock) {
            Map<String, MediationHints> map = mediationHintsCache;
            mediationHints = map.get(mediationHintsCacheId);
            map.remove(mediationHintsCacheId);
        }
        if (mediationHints == null) {
            m10056e("Unable to find mediation hints");
            return false;
        }
        interstitial.fetchAd(mediationHints.value);
        return true;
    }

    private Context getContext(Activity activity) {
        return activity != null ? activity.getApplicationContext() : getApplicationContext();
    }

    private void setCreativeId(final MaxAdFormat adFormat, final String creativeId) {
        synchronized (creativeIdsLock) {
            creativeIds.put(adFormat, creativeId);
        }
    }

    private void setHashedBidderId(final MaxAdFormat adFormat, final String hashedBidderId) {
        synchronized (hashedBidderIdsLock) {
            hashedBidderIds.put(adFormat, hashedBidderId);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Bundle createExtraInfo(final MaxAdFormat adFormat) {
        Bundle bundle = new Bundle(2);
        synchronized (creativeIdsLock) {
            String str = creativeIds.get(adFormat);
            if (AppLovinSdkUtils.isValidString(str)) {
                bundle.putString(CampaignEx.JSON_KEY_CREATIVE_ID, str);
            }
        }
        synchronized (hashedBidderIdsLock) {
            String str2 = hashedBidderIds.get(adFormat);
            if (AppLovinSdkUtils.isValidString(str2)) {
                Bundle bundle2 = new Bundle(1);
                bundle2.putString("amazon_hashed_bidder_id", str2);
                bundle.putBundle("ad_values", bundle2);
            }
        }
        return bundle;
    }

    private String getMediationHintsCacheId(final String encodedBidId, final MaxAdFormat adFormat) {
        if (adFormat == MaxAdFormat.LEADER) {
            adFormat = MaxAdFormat.BANNER;
        }
        return encodedBidId + "_" + adFormat.getLabel();
    }

    private class AdViewListener implements DTBAdBannerListener {
        private final MaxAdFormat adFormat;
        private final MaxAdViewAdapterListener listener;

        private AdViewListener(final MaxAdFormat adFormat, final MaxAdViewAdapterListener listener) {
            this.adFormat = adFormat;
            this.listener = listener;
        }

        @Override // com.amazon.device.ads.DTBAdListener
        public void onAdLoaded(final View view) {
            AmazonAdMarketplaceMediationAdapter.this.m10055d("AdView ad loaded");
            this.listener.onAdViewAdLoaded(view, AmazonAdMarketplaceMediationAdapter.this.createExtraInfo(this.adFormat));
        }

        @Override // com.amazon.device.ads.DTBAdListener
        public void onAdFailed(final View view) {
            AmazonAdMarketplaceMediationAdapter.this.m10056e("AdView failed to load");
            this.listener.onAdViewAdLoadFailed(MaxAdapterError.UNSPECIFIED);
        }

        @Override // com.amazon.device.ads.DTBAdListener
        public void onAdClicked(final View view) {
            AmazonAdMarketplaceMediationAdapter.this.m10055d("AdView clicked");
            this.listener.onAdViewAdClicked();
        }

        @Override // com.amazon.device.ads.DTBAdListener
        public void onImpressionFired(final View view) {
            AmazonAdMarketplaceMediationAdapter.this.m10055d("AdView impression fired");
            this.listener.onAdViewAdDisplayed();
        }

        @Override // com.amazon.device.ads.DTBAdListener
        public void onAdOpen(final View view) {
            AmazonAdMarketplaceMediationAdapter.this.m10055d("AdView expanded");
            this.listener.onAdViewAdExpanded();
        }

        @Override // com.amazon.device.ads.DTBAdListener
        public void onAdClosed(final View view) {
            AmazonAdMarketplaceMediationAdapter.this.m10055d("AdView collapsed");
            this.listener.onAdViewAdCollapsed();
        }

        @Override // com.amazon.device.ads.DTBAdListener
        public void onAdLeftApplication(final View view) {
            AmazonAdMarketplaceMediationAdapter.this.m10055d("AdView left application");
        }
    }

    private class InterstitialListener implements DTBAdInterstitialListener {
        private final MaxInterstitialAdapterListener listener;

        InterstitialListener(MaxInterstitialAdapterListener listener) {
            this.listener = listener;
        }

        @Override // com.amazon.device.ads.DTBAdListener
        public void onAdLoaded(final View view) {
            AmazonAdMarketplaceMediationAdapter.this.m10055d("Interstitial loaded");
            this.listener.onInterstitialAdLoaded(AmazonAdMarketplaceMediationAdapter.this.createExtraInfo(MaxAdFormat.INTERSTITIAL));
        }

        @Override // com.amazon.device.ads.DTBAdListener
        public void onAdFailed(final View view) {
            AmazonAdMarketplaceMediationAdapter.this.m10056e("Interstitial failed to load");
            this.listener.onInterstitialAdLoadFailed(MaxAdapterError.NO_FILL);
        }

        @Override // com.amazon.device.ads.DTBAdListener
        public void onImpressionFired(final View view) {
            AmazonAdMarketplaceMediationAdapter.this.m10055d("Interstitial did fire impression");
            this.listener.onInterstitialAdDisplayed();
        }

        @Override // com.amazon.device.ads.DTBAdListener
        public void onAdOpen(final View view) {
            AmazonAdMarketplaceMediationAdapter.this.m10055d("Interstitial did open");
        }

        @Override // com.amazon.device.ads.DTBAdListener
        public void onAdClicked(final View view) {
            AmazonAdMarketplaceMediationAdapter.this.m10055d("Interstitial clicked");
            this.listener.onInterstitialAdClicked();
        }

        @Override // com.amazon.device.ads.DTBAdVideoListener
        public void onVideoCompleted(final View view) {
            AmazonAdMarketplaceMediationAdapter.this.m10055d("Interstitial video completed");
        }

        @Override // com.amazon.device.ads.DTBAdListener
        public void onAdClosed(final View view) {
            AmazonAdMarketplaceMediationAdapter.this.m10055d("Interstitial closed");
            this.listener.onInterstitialAdHidden();
        }

        @Override // com.amazon.device.ads.DTBAdListener
        public void onAdLeftApplication(final View view) {
            AmazonAdMarketplaceMediationAdapter.this.m10055d("Interstitial will leave application");
        }
    }

    private class RewardedAdListener implements DTBAdInterstitialListener {
        private boolean hasGrantedReward;
        private final MaxRewardedAdapterListener listener;

        RewardedAdListener(MaxRewardedAdapterListener listener) {
            this.listener = listener;
        }

        @Override // com.amazon.device.ads.DTBAdListener
        public void onAdLoaded(final View view) {
            AmazonAdMarketplaceMediationAdapter.this.m10055d("Rewarded ad loaded");
            this.listener.onRewardedAdLoaded(AmazonAdMarketplaceMediationAdapter.this.createExtraInfo(MaxAdFormat.REWARDED));
        }

        @Override // com.amazon.device.ads.DTBAdListener
        public void onAdFailed(final View view) {
            AmazonAdMarketplaceMediationAdapter.this.m10056e("Rewarded ad failed to load");
            this.listener.onRewardedAdLoadFailed(MaxAdapterError.NO_FILL);
        }

        @Override // com.amazon.device.ads.DTBAdListener
        public void onImpressionFired(final View view) {
            AmazonAdMarketplaceMediationAdapter.this.m10055d("Rewarded ad did fire impression");
            this.listener.onRewardedAdDisplayed();
        }

        @Override // com.amazon.device.ads.DTBAdListener
        public void onAdOpen(final View view) {
            AmazonAdMarketplaceMediationAdapter.this.m10055d("Rewarded ad did open");
            this.listener.onRewardedAdVideoStarted();
        }

        @Override // com.amazon.device.ads.DTBAdListener
        public void onAdClicked(final View view) {
            AmazonAdMarketplaceMediationAdapter.this.m10055d("Rewarded ad clicked");
            this.listener.onRewardedAdClicked();
        }

        @Override // com.amazon.device.ads.DTBAdVideoListener
        public void onVideoCompleted(final View view) {
            AmazonAdMarketplaceMediationAdapter.this.m10055d("Rewarded ad video completed");
            this.hasGrantedReward = true;
            this.listener.onRewardedAdVideoCompleted();
        }

        @Override // com.amazon.device.ads.DTBAdListener
        public void onAdClosed(final View view) {
            AmazonAdMarketplaceMediationAdapter.this.m10055d("Rewarded ad closed");
            if (this.hasGrantedReward || AmazonAdMarketplaceMediationAdapter.this.shouldAlwaysRewardUser()) {
                MaxReward reward = AmazonAdMarketplaceMediationAdapter.this.getReward();
                AmazonAdMarketplaceMediationAdapter.this.m10055d("Rewarded user with reward: " + reward);
                this.listener.onUserRewarded(reward);
            }
            this.listener.onRewardedAdHidden();
        }

        @Override // com.amazon.device.ads.DTBAdListener
        public void onAdLeftApplication(final View view) {
            AmazonAdMarketplaceMediationAdapter.this.m10055d("Rewarded ad will leave application");
        }
    }

    private static class MediationHints {

        /* renamed from: id */
        private final String f5640id;
        private final String value;

        private MediationHints(final String value) {
            this.f5640id = UUID.randomUUID().toString().toLowerCase(Locale.US);
            this.value = value;
        }

        public boolean equals(Object o2) {
            if (this == o2) {
                return true;
            }
            if (!(o2 instanceof MediationHints)) {
                return false;
            }
            MediationHints mediationHints = (MediationHints) o2;
            String str = this.f5640id;
            if (str == null ? mediationHints.f5640id != null : !str.equals(mediationHints.f5640id)) {
                return false;
            }
            String str2 = this.value;
            String str3 = mediationHints.value;
            return str2 != null ? str2.equals(str3) : str3 == null;
        }

        public int hashCode() {
            String str = this.f5640id;
            int hashCode = (str != null ? str.hashCode() : 0) * 31;
            String str2 = this.value;
            return hashCode + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            return "MediationHints{id=" + this.f5640id + ", value=" + this.value + AbstractJsonLexerKt.END_OBJ;
        }
    }

    private static class CleanupMediationHintsTask implements Runnable {
        private final MediationHints mediationHints;
        private final String mediationHintsCacheId;

        private CleanupMediationHintsTask(final String mediationHintsCacheId, final MediationHints mediationHints) {
            this.mediationHintsCacheId = mediationHintsCacheId;
            this.mediationHints = mediationHints;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (AmazonAdMarketplaceMediationAdapter.mediationHintsCacheLock) {
                MediationHints mediationHints = (MediationHints) AmazonAdMarketplaceMediationAdapter.mediationHintsCache.get(this.mediationHintsCacheId);
                if (mediationHints != null && mediationHints.f5640id.equals(this.mediationHints.f5640id)) {
                    AmazonAdMarketplaceMediationAdapter.mediationHintsCache.remove(this.mediationHintsCacheId);
                }
            }
        }
    }
}
