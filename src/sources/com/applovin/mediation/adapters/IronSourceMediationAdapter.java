package com.applovin.mediation.adapters;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import com.amazon.aps.shared.util.APSSharedUtil;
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
import com.applovin.mediation.adapter.parameters.MaxAdapterParameters;
import com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters;
import com.applovin.mediation.adapter.parameters.MaxAdapterSignalCollectionParameters;
import com.applovin.mediation.adapters.ironsource.BuildConfig;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import com.ironsource.mediationsdk.ISBannerSize;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.demandOnly.ISDemandOnlyBannerLayout;
import com.ironsource.mediationsdk.demandOnly.ISDemandOnlyBannerListener;
import com.ironsource.mediationsdk.demandOnly.ISDemandOnlyInterstitialListener;
import com.ironsource.mediationsdk.demandOnly.ISDemandOnlyRewardedVideoListener;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.metadata.C7069a;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.mbridge.msdk.MBridgeConstans;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public class IronSourceMediationAdapter extends MediationAdapterBase implements MaxSignalProvider, MaxInterstitialAdapter, MaxRewardedAdapter, MaxAdViewAdapter {
    private ISDemandOnlyBannerLayout adView;
    private String mRouterPlacementIdentifier;
    private static final IronSourceRouter ROUTER = new IronSourceRouter();
    private static final AtomicBoolean INITIALIZED = new AtomicBoolean();

    @Override // com.applovin.mediation.adapter.MaxAdapter
    public String getAdapterVersion() {
        return BuildConfig.VERSION_NAME;
    }

    public IronSourceMediationAdapter(final AppLovinSdk sdk) {
        super(sdk);
    }

    @Override // com.applovin.mediation.adapter.MaxAdapter
    public void initialize(final MaxAdapterInitializationParameters parameters, final Activity activity, final MaxAdapter.OnCompletionListener onCompletionListener) {
        if (INITIALIZED.compareAndSet(false, true)) {
            String string = parameters.getServerParameters().getString(MBridgeConstans.APP_KEY);
            log("Initializing IronSource SDK with app key: " + string + APSSharedUtil.TRUNCATE_SEPARATOR);
            if (parameters.getServerParameters().getBoolean("set_mediation_identifier")) {
                IronSource.setMediationType(mediationTag());
            }
            setPrivacySettings(parameters);
            Boolean isDoNotSell = parameters.isDoNotSell();
            if (isDoNotSell != null) {
                IronSource.setMetaData(C7069a.f16122a, Boolean.toString(isDoNotSell.booleanValue()));
            }
            Boolean isAgeRestrictedUser = parameters.isAgeRestrictedUser();
            if (isAgeRestrictedUser != null) {
                IronSource.setMetaData(C7069a.f16124c, Boolean.toString(isAgeRestrictedUser.booleanValue()));
                IronSource.setMetaData(C7069a.f16123b, Boolean.toString(isAgeRestrictedUser.booleanValue()));
            }
            IronSource.setAdaptersDebug(parameters.isTesting());
            IronSourceRouter ironSourceRouter = ROUTER;
            IronSource.setISDemandOnlyInterstitialListener(ironSourceRouter);
            IronSource.setISDemandOnlyRewardedVideoListener(ironSourceRouter);
            IronSource.initISDemandOnly(activity != null ? activity.getApplication() : (Application) getApplicationContext(), string, getAdFormatsToInitialize(parameters));
        }
        onCompletionListener.onCompletion(MaxAdapter.InitializationStatus.DOES_NOT_APPLY, null);
    }

    @Override // com.applovin.mediation.adapter.MaxAdapter
    public String getSdkVersion() {
        return IronSourceUtils.getSDKVersion();
    }

    @Override // com.applovin.mediation.adapter.MaxAdapter
    public void onDestroy() {
        ROUTER.removeAdapter(this, this.mRouterPlacementIdentifier);
    }

    @Override // com.applovin.mediation.adapter.MaxSignalProvider
    public void collectSignal(final MaxAdapterSignalCollectionParameters parameters, final Activity activity, final MaxSignalCollectionListener callback) {
        log("Collecting signal...");
        setPrivacySettings(parameters);
        callback.onSignalCollected(IronSource.getISDemandOnlyBiddingData(getContext(activity)));
    }

    @Override // com.applovin.mediation.adapter.MaxInterstitialAdapter
    public void loadInterstitialAd(final MaxAdapterResponseParameters parameters, final Activity activity, final MaxInterstitialAdapterListener listener) {
        setPrivacySettings(parameters);
        String bidResponse = parameters.getBidResponse();
        boolean isValidString = AppLovinSdkUtils.isValidString(bidResponse);
        String thirdPartyAdPlacementId = parameters.getThirdPartyAdPlacementId();
        StringBuilder sb = new StringBuilder("Loading ironSource ");
        sb.append(isValidString ? "bidding " : "");
        sb.append("interstitial for instance ID: ");
        sb.append(thirdPartyAdPlacementId);
        log(sb.toString());
        String interstitialRouterIdentifier = IronSourceRouter.getInterstitialRouterIdentifier(thirdPartyAdPlacementId);
        this.mRouterPlacementIdentifier = interstitialRouterIdentifier;
        IronSourceRouter ironSourceRouter = ROUTER;
        ironSourceRouter.addInterstitialAdapter(this, listener, interstitialRouterIdentifier);
        if (isValidString) {
            IronSource.loadISDemandOnlyInterstitialWithAdm(activity, thirdPartyAdPlacementId, bidResponse);
            return;
        }
        if (IronSource.isISDemandOnlyInterstitialReady(thirdPartyAdPlacementId)) {
            log("Ad is available already for instance ID: " + thirdPartyAdPlacementId);
            ironSourceRouter.onAdLoaded(this.mRouterPlacementIdentifier);
            return;
        }
        IronSource.loadISDemandOnlyInterstitial(activity, thirdPartyAdPlacementId);
    }

    @Override // com.applovin.mediation.adapter.MaxInterstitialAdapter
    public void showInterstitialAd(final MaxAdapterResponseParameters parameters, final Activity activity, final MaxInterstitialAdapterListener listener) {
        String thirdPartyAdPlacementId = parameters.getThirdPartyAdPlacementId();
        log("Showing ironSource interstitial for instance ID: " + thirdPartyAdPlacementId);
        IronSourceRouter ironSourceRouter = ROUTER;
        ironSourceRouter.addShowingAdapter(this);
        if (IronSource.isISDemandOnlyInterstitialReady(thirdPartyAdPlacementId)) {
            IronSource.showISDemandOnlyInterstitial(thirdPartyAdPlacementId);
            return;
        }
        log("Unable to show ironSource interstitial - no ad loaded for instance ID: " + thirdPartyAdPlacementId);
        ironSourceRouter.onAdDisplayFailed(IronSourceRouter.getInterstitialRouterIdentifier(thirdPartyAdPlacementId), new MaxAdapterError(MaxAdapterError.ERROR_CODE_AD_DISPLAY_FAILED, "Ad Display Failed", 0, "Interstitial ad not ready"));
    }

    @Override // com.applovin.mediation.adapter.MaxRewardedAdapter
    public void loadRewardedAd(final MaxAdapterResponseParameters parameters, final Activity activity, final MaxRewardedAdapterListener listener) {
        setPrivacySettings(parameters);
        String bidResponse = parameters.getBidResponse();
        boolean isValidString = AppLovinSdkUtils.isValidString(bidResponse);
        String thirdPartyAdPlacementId = parameters.getThirdPartyAdPlacementId();
        StringBuilder sb = new StringBuilder("Loading ironSource ");
        sb.append(isValidString ? "bidding " : "");
        sb.append("rewarded for instance ID: ");
        sb.append(thirdPartyAdPlacementId);
        log(sb.toString());
        String rewardedVideoRouterIdentifier = IronSourceRouter.getRewardedVideoRouterIdentifier(thirdPartyAdPlacementId);
        this.mRouterPlacementIdentifier = rewardedVideoRouterIdentifier;
        IronSourceRouter ironSourceRouter = ROUTER;
        ironSourceRouter.addRewardedAdapter(this, listener, rewardedVideoRouterIdentifier);
        if (isValidString) {
            IronSource.loadISDemandOnlyRewardedVideoWithAdm(activity, thirdPartyAdPlacementId, bidResponse);
            return;
        }
        if (IronSource.isISDemandOnlyRewardedVideoAvailable(thirdPartyAdPlacementId)) {
            log("Ad is available already for instance ID: " + thirdPartyAdPlacementId);
            ironSourceRouter.onAdLoaded(this.mRouterPlacementIdentifier);
            return;
        }
        IronSource.loadISDemandOnlyRewardedVideo(activity, thirdPartyAdPlacementId);
    }

    @Override // com.applovin.mediation.adapter.MaxRewardedAdapter
    public void showRewardedAd(final MaxAdapterResponseParameters parameters, final Activity activity, final MaxRewardedAdapterListener listener) {
        String thirdPartyAdPlacementId = parameters.getThirdPartyAdPlacementId();
        log("Showing ironSource rewarded for instance ID: " + thirdPartyAdPlacementId);
        IronSourceRouter ironSourceRouter = ROUTER;
        ironSourceRouter.addShowingAdapter(this);
        if (IronSource.isISDemandOnlyRewardedVideoAvailable(thirdPartyAdPlacementId)) {
            configureReward(parameters);
            IronSource.showISDemandOnlyRewardedVideo(thirdPartyAdPlacementId);
        } else {
            log("Unable to show ironSource rewarded - no ad loaded...");
            ironSourceRouter.onAdDisplayFailed(IronSourceRouter.getRewardedVideoRouterIdentifier(thirdPartyAdPlacementId), new MaxAdapterError(MaxAdapterError.ERROR_CODE_AD_DISPLAY_FAILED, "Ad Display Failed", 0, "Rewarded ad not ready"));
        }
    }

    @Override // com.applovin.mediation.adapter.MaxAdViewAdapter
    public void loadAdViewAd(final MaxAdapterResponseParameters parameters, final MaxAdFormat adFormat, final Activity activity, final MaxAdViewAdapterListener listener) {
        setPrivacySettings(parameters);
        String bidResponse = parameters.getBidResponse();
        boolean isValidString = AppLovinSdkUtils.isValidString(bidResponse);
        String thirdPartyAdPlacementId = parameters.getThirdPartyAdPlacementId();
        StringBuilder sb = new StringBuilder("Loading ");
        sb.append(isValidString ? "bidding " : "");
        sb.append(adFormat.getLabel());
        sb.append(" ad for instance ID: ");
        sb.append(thirdPartyAdPlacementId);
        log(sb.toString());
        ISDemandOnlyBannerLayout createBannerForDemandOnly = IronSource.createBannerForDemandOnly(activity, toISBannerSize(adFormat));
        this.adView = createBannerForDemandOnly;
        createBannerForDemandOnly.setBannerDemandOnlyListener(new AdViewListener(listener));
        if (isValidString) {
            IronSource.loadISDemandOnlyBannerWithAdm(activity, this.adView, thirdPartyAdPlacementId, bidResponse);
        } else {
            IronSource.loadISDemandOnlyBanner(activity, this.adView, thirdPartyAdPlacementId);
        }
    }

    private void setPrivacySettings(final MaxAdapterParameters parameters) {
        Boolean hasUserConsent = parameters.hasUserConsent();
        if (hasUserConsent != null) {
            IronSource.setConsent(hasUserConsent.booleanValue());
        }
    }

    private IronSource.AD_UNIT[] getAdFormatsToInitialize(final MaxAdapterInitializationParameters parameters) {
        ArrayList<String> stringArrayList = parameters.getServerParameters().getStringArrayList("init_ad_formats");
        if (stringArrayList == null || stringArrayList.isEmpty()) {
            return new IronSource.AD_UNIT[]{IronSource.AD_UNIT.INTERSTITIAL, IronSource.AD_UNIT.REWARDED_VIDEO, IronSource.AD_UNIT.BANNER};
        }
        ArrayList arrayList = new ArrayList();
        if (stringArrayList.contains("inter")) {
            arrayList.add(IronSource.AD_UNIT.INTERSTITIAL);
        }
        if (stringArrayList.contains("rewarded")) {
            arrayList.add(IronSource.AD_UNIT.REWARDED_VIDEO);
        }
        if (stringArrayList.contains("banner")) {
            arrayList.add(IronSource.AD_UNIT.BANNER);
        }
        return (IronSource.AD_UNIT[]) arrayList.toArray(new IronSource.AD_UNIT[arrayList.size()]);
    }

    private ISBannerSize toISBannerSize(final MaxAdFormat adFormat) {
        if (adFormat == MaxAdFormat.BANNER) {
            return ISBannerSize.BANNER;
        }
        if (adFormat == MaxAdFormat.LEADER) {
            return ISBannerSize.LARGE;
        }
        if (adFormat == MaxAdFormat.MREC) {
            return ISBannerSize.RECTANGLE;
        }
        throw new IllegalArgumentException("Invalid ad format: " + adFormat);
    }

    private Context getContext(Activity activity) {
        return activity != null ? activity.getApplicationContext() : getApplicationContext();
    }

    private static class IronSourceRouter extends MediationAdapterRouter implements ISDemandOnlyInterstitialListener, ISDemandOnlyRewardedVideoListener {
        private boolean hasGrantedReward;

        @Override // com.applovin.mediation.adapters.MediationAdapterRouter
        void initialize(final MaxAdapterInitializationParameters parameters, final Activity activity, final MaxAdapter.OnCompletionListener onCompletionListener) {
        }

        private IronSourceRouter() {
        }

        @Override // com.ironsource.mediationsdk.demandOnly.ISDemandOnlyInterstitialListener
        public void onInterstitialAdReady(final String instanceId) {
            log("Interstitial loaded for instance ID: " + instanceId);
            onAdLoaded(getInterstitialRouterIdentifier(instanceId));
        }

        @Override // com.ironsource.mediationsdk.demandOnly.ISDemandOnlyInterstitialListener
        public void onInterstitialAdLoadFailed(final String instanceId, final IronSourceError ironSourceError) {
            log("Interstitial ad failed to load for instance ID: " + instanceId + " with error: " + ironSourceError);
            onAdLoadFailed(getInterstitialRouterIdentifier(instanceId), toMaxError(ironSourceError));
        }

        @Override // com.ironsource.mediationsdk.demandOnly.ISDemandOnlyInterstitialListener
        public void onInterstitialAdOpened(final String instanceId) {
            log("Interstitial ad displayed for instance ID: " + instanceId);
            onAdDisplayed(getInterstitialRouterIdentifier(instanceId));
        }

        @Override // com.ironsource.mediationsdk.demandOnly.ISDemandOnlyInterstitialListener
        public void onInterstitialAdClosed(final String instanceId) {
            log("Interstitial ad closed for instance ID: " + instanceId);
            onAdHidden(getInterstitialRouterIdentifier(instanceId));
        }

        @Override // com.ironsource.mediationsdk.demandOnly.ISDemandOnlyInterstitialListener
        public void onInterstitialAdShowFailed(final String instanceId, final IronSourceError ironSourceError) {
            MaxAdapterError maxAdapterError = new MaxAdapterError(MaxAdapterError.ERROR_CODE_AD_DISPLAY_FAILED, "Ad Display Failed", ironSourceError.getErrorCode(), ironSourceError.getErrorMessage());
            log("Interstitial ad failed to show for instance ID: " + instanceId + " with error: " + maxAdapterError);
            onAdDisplayFailed(getInterstitialRouterIdentifier(instanceId), maxAdapterError);
        }

        @Override // com.ironsource.mediationsdk.demandOnly.ISDemandOnlyInterstitialListener
        public void onInterstitialAdClicked(final String instanceId) {
            log("Interstitial ad clicked for instance ID: " + instanceId);
            onAdClicked(getInterstitialRouterIdentifier(instanceId));
        }

        @Override // com.ironsource.mediationsdk.demandOnly.ISDemandOnlyRewardedVideoListener
        public void onRewardedVideoAdOpened(final String instanceId) {
            log("Rewarded ad shown for instance ID: " + instanceId);
            String rewardedVideoRouterIdentifier = getRewardedVideoRouterIdentifier(instanceId);
            onAdDisplayed(rewardedVideoRouterIdentifier);
            onRewardedAdVideoStarted(rewardedVideoRouterIdentifier);
        }

        @Override // com.ironsource.mediationsdk.demandOnly.ISDemandOnlyRewardedVideoListener
        public void onRewardedVideoAdClosed(final String instanceId) {
            String rewardedVideoRouterIdentifier = getRewardedVideoRouterIdentifier(instanceId);
            if (this.hasGrantedReward || shouldAlwaysRewardUser(rewardedVideoRouterIdentifier)) {
                MaxReward reward = getReward(rewardedVideoRouterIdentifier);
                log("Rewarded  ad rewarded user with reward: " + reward + " for instance ID: " + instanceId);
                onUserRewarded(rewardedVideoRouterIdentifier, reward);
                this.hasGrantedReward = false;
            }
            log("Rewarded ad hidden for instance ID: " + instanceId);
            onAdHidden(rewardedVideoRouterIdentifier);
        }

        @Override // com.ironsource.mediationsdk.demandOnly.ISDemandOnlyRewardedVideoListener
        public void onRewardedVideoAdLoadSuccess(final String instanceId) {
            log("Rewarded ad loaded for instance ID: " + instanceId);
            onAdLoaded(getRewardedVideoRouterIdentifier(instanceId));
        }

        @Override // com.ironsource.mediationsdk.demandOnly.ISDemandOnlyRewardedVideoListener
        public void onRewardedVideoAdLoadFailed(final String instanceId, final IronSourceError ironSourceError) {
            log("Rewarded ad failed to load for instance ID: " + instanceId);
            onAdLoadFailed(getRewardedVideoRouterIdentifier(instanceId), toMaxError(ironSourceError));
        }

        @Override // com.ironsource.mediationsdk.demandOnly.ISDemandOnlyRewardedVideoListener
        public void onRewardedVideoAdRewarded(final String instanceId) {
            log("Rewarded ad granted reward for instance ID: " + instanceId);
            onRewardedAdVideoCompleted(getRewardedVideoRouterIdentifier(instanceId));
            this.hasGrantedReward = true;
        }

        @Override // com.ironsource.mediationsdk.demandOnly.ISDemandOnlyRewardedVideoListener
        public void onRewardedVideoAdShowFailed(final String instanceId, final IronSourceError ironSourceError) {
            MaxAdapterError maxAdapterError = new MaxAdapterError(MaxAdapterError.ERROR_CODE_AD_DISPLAY_FAILED, "Ad Display Failed", ironSourceError.getErrorCode(), ironSourceError.getErrorMessage());
            log("Rewarded ad failed to show for instance ID: " + instanceId + " with error: " + maxAdapterError);
            onAdDisplayFailed(getRewardedVideoRouterIdentifier(instanceId), maxAdapterError);
        }

        @Override // com.ironsource.mediationsdk.demandOnly.ISDemandOnlyRewardedVideoListener
        public void onRewardedVideoAdClicked(final String instanceId) {
            log("Rewarded ad clicked for instance ID: " + instanceId);
            onAdClicked(getRewardedVideoRouterIdentifier(instanceId));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:28:0x003f  */
        /* JADX WARN: Removed duplicated region for block: B:31:0x0048  */
        /* JADX WARN: Removed duplicated region for block: B:32:0x004b  */
        /* JADX WARN: Removed duplicated region for block: B:33:0x004e  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static com.applovin.mediation.adapter.MaxAdapterError toMaxError(final com.ironsource.mediationsdk.logger.IronSourceError r4) {
            /*
                int r0 = r4.getErrorCode()
                com.applovin.mediation.adapter.MaxAdapterError r1 = com.applovin.mediation.adapter.MaxAdapterError.UNSPECIFIED
                r2 = 501(0x1f5, float:7.02E-43)
                if (r0 == r2) goto L5a
                r2 = 502(0x1f6, float:7.03E-43)
                if (r0 == r2) goto L5a
                r2 = 505(0x1f9, float:7.08E-43)
                if (r0 == r2) goto L5a
                r2 = 506(0x1fa, float:7.09E-43)
                if (r0 == r2) goto L5a
                r2 = 526(0x20e, float:7.37E-43)
                if (r0 == r2) goto L57
                r2 = 527(0x20f, float:7.38E-43)
                if (r0 == r2) goto L54
                r2 = 1060(0x424, float:1.485E-42)
                if (r0 == r2) goto L54
                r2 = 1061(0x425, float:1.487E-42)
                if (r0 == r2) goto L54
                switch(r0) {
                    case 1: goto L54;
                    case 520: goto L51;
                    case 524: goto L57;
                    case 600: goto L4e;
                    case 601: goto L4e;
                    case 602: goto L4e;
                    case 603: goto L4e;
                    case 604: goto L57;
                    case 605: goto L54;
                    case 606: goto L4b;
                    case 607: goto L4e;
                    case 608: goto L48;
                    case 609: goto L48;
                    case 610: goto L54;
                    case 611: goto L54;
                    case 612: goto L4e;
                    case 613: goto L54;
                    case 614: goto L54;
                    case 615: goto L5a;
                    case 616: goto L5a;
                    case 1010: goto L4e;
                    case 1158: goto L4b;
                    default: goto L29;
                }
            L29:
                switch(r0) {
                    case 508: goto L4e;
                    case 509: goto L4b;
                    case 510: goto L45;
                    default: goto L2c;
                }
            L2c:
                switch(r0) {
                    case 1000: goto L54;
                    case 1001: goto L54;
                    case 1002: goto L54;
                    case 1003: goto L54;
                    case 1004: goto L54;
                    case 1005: goto L54;
                    case 1006: goto L42;
                    case 1007: goto L54;
                    case 1008: goto L54;
                    default: goto L2f;
                }
            L2f:
                switch(r0) {
                    case 1020: goto L5a;
                    case 1021: goto L5a;
                    case 1022: goto L3f;
                    case 1023: goto L3f;
                    case 1024: goto L4b;
                    default: goto L32;
                }
            L32:
                switch(r0) {
                    case 1026: goto L3f;
                    case 1027: goto L3f;
                    case 1028: goto L54;
                    case 1029: goto L5a;
                    case 1030: goto L54;
                    case 1031: goto L5a;
                    case 1032: goto L48;
                    case 1033: goto L48;
                    case 1034: goto L54;
                    case 1035: goto L4b;
                    case 1036: goto L3f;
                    case 1037: goto L3f;
                    case 1038: goto L54;
                    case 1039: goto L54;
                    case 1040: goto L54;
                    case 1041: goto L54;
                    default: goto L35;
                }
            L35:
                switch(r0) {
                    case 1050: goto L3f;
                    case 1051: goto L3c;
                    case 1052: goto L48;
                    case 1053: goto L3f;
                    case 1054: goto L3c;
                    case 1055: goto L48;
                    case 1056: goto L3f;
                    case 1057: goto L39;
                    case 1058: goto L4b;
                    default: goto L38;
                }
            L38:
                goto L5c
            L39:
                com.applovin.mediation.adapter.MaxAdapterError r1 = com.applovin.mediation.adapter.MaxAdapterError.AD_EXPIRED
                goto L5c
            L3c:
                com.applovin.mediation.adapter.MaxAdapterError r1 = com.applovin.mediation.adapter.MaxAdapterError.AD_NOT_READY
                goto L5c
            L3f:
                com.applovin.mediation.adapter.MaxAdapterError r1 = com.applovin.mediation.adapter.MaxAdapterError.INVALID_LOAD_STATE
                goto L5c
            L42:
                com.applovin.mediation.adapter.MaxAdapterError r1 = com.applovin.mediation.adapter.MaxAdapterError.SIGNAL_COLLECTION_TIMEOUT
                goto L5c
            L45:
                com.applovin.mediation.adapter.MaxAdapterError r1 = com.applovin.mediation.adapter.MaxAdapterError.UNSPECIFIED
                goto L5c
            L48:
                com.applovin.mediation.adapter.MaxAdapterError r1 = com.applovin.mediation.adapter.MaxAdapterError.TIMEOUT
                goto L5c
            L4b:
                com.applovin.mediation.adapter.MaxAdapterError r1 = com.applovin.mediation.adapter.MaxAdapterError.NO_FILL
                goto L5c
            L4e:
                com.applovin.mediation.adapter.MaxAdapterError r1 = com.applovin.mediation.adapter.MaxAdapterError.NOT_INITIALIZED
                goto L5c
            L51:
                com.applovin.mediation.adapter.MaxAdapterError r1 = com.applovin.mediation.adapter.MaxAdapterError.NO_CONNECTION
                goto L5c
            L54:
                com.applovin.mediation.adapter.MaxAdapterError r1 = com.applovin.mediation.adapter.MaxAdapterError.INTERNAL_ERROR
                goto L5c
            L57:
                com.applovin.mediation.adapter.MaxAdapterError r1 = com.applovin.mediation.adapter.MaxAdapterError.AD_FREQUENCY_CAPPED
                goto L5c
            L5a:
                com.applovin.mediation.adapter.MaxAdapterError r1 = com.applovin.mediation.adapter.MaxAdapterError.INVALID_CONFIGURATION
            L5c:
                com.applovin.mediation.adapter.MaxAdapterError r2 = new com.applovin.mediation.adapter.MaxAdapterError
                int r3 = r1.getErrorCode()
                java.lang.String r1 = r1.getErrorMessage()
                java.lang.String r4 = r4.getErrorMessage()
                r2.<init>(r3, r1, r0, r4)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.applovin.mediation.adapters.IronSourceMediationAdapter.IronSourceRouter.toMaxError(com.ironsource.mediationsdk.logger.IronSourceError):com.applovin.mediation.adapter.MaxAdapterError");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static String getInterstitialRouterIdentifier(final String instanceId) {
            return instanceId + "-" + IronSource.AD_UNIT.INTERSTITIAL.toString();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static String getRewardedVideoRouterIdentifier(final String instanceId) {
            return instanceId + "-" + IronSource.AD_UNIT.REWARDED_VIDEO.toString();
        }
    }

    private class AdViewListener implements ISDemandOnlyBannerListener {
        private final MaxAdViewAdapterListener listener;

        AdViewListener(final MaxAdViewAdapterListener listener) {
            this.listener = listener;
        }

        @Override // com.ironsource.mediationsdk.demandOnly.ISDemandOnlyBannerListener
        public void onBannerAdLoaded(final String instanceId) {
            IronSourceMediationAdapter.this.log("AdView loaded for instance ID: " + instanceId);
            this.listener.onAdViewAdLoaded(IronSourceMediationAdapter.this.adView);
        }

        @Override // com.ironsource.mediationsdk.demandOnly.ISDemandOnlyBannerListener
        public void onBannerAdLoadFailed(String instanceId, IronSourceError ironSourceError) {
            MaxAdapterError maxError = IronSourceRouter.toMaxError(ironSourceError);
            IronSourceMediationAdapter.this.log("AdView ad failed to load for instance ID: " + instanceId + " with error: " + maxError);
            this.listener.onAdViewAdLoadFailed(maxError);
        }

        @Override // com.ironsource.mediationsdk.demandOnly.ISDemandOnlyBannerListener
        public void onBannerAdShown(String instanceId) {
            IronSourceMediationAdapter.this.log("AdView ad displayed for instance ID: " + instanceId);
            this.listener.onAdViewAdDisplayed();
        }

        @Override // com.ironsource.mediationsdk.demandOnly.ISDemandOnlyBannerListener
        public void onBannerAdClicked(String instanceId) {
            IronSourceMediationAdapter.this.log("AdView ad clicked for instance ID: " + instanceId);
            this.listener.onAdViewAdClicked();
        }

        @Override // com.ironsource.mediationsdk.demandOnly.ISDemandOnlyBannerListener
        public void onBannerAdLeftApplication(String instanceId) {
            IronSourceMediationAdapter.this.log("AdView ad left application for instance ID: " + instanceId);
        }
    }
}
