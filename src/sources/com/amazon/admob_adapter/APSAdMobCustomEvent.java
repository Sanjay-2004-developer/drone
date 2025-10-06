package com.amazon.admob_adapter;

import android.content.Context;
import com.amazon.aps.ads.ApsLog;
import com.amazon.aps.shared.APSAnalytics;
import com.amazon.aps.shared.analytics.APSEventSeverity;
import com.amazon.aps.shared.analytics.APSEventType;
import com.amazon.aps.shared.metrics.ApsMetricsPerfEventModelBuilder;
import com.amazon.aps.shared.metrics.model.ApsMetricsResult;
import com.amazon.device.ads.AdRegistration;
import com.google.android.gms.ads.mediation.Adapter;
import com.google.android.gms.ads.mediation.InitializationCompleteCallback;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationBannerAd;
import com.google.android.gms.ads.mediation.MediationBannerAdCallback;
import com.google.android.gms.ads.mediation.MediationBannerAdConfiguration;
import com.google.android.gms.ads.mediation.MediationConfiguration;
import com.google.android.gms.ads.mediation.MediationInterstitialAd;
import com.google.android.gms.ads.mediation.MediationInterstitialAdCallback;
import com.google.android.gms.ads.mediation.MediationInterstitialAdConfiguration;
import com.google.android.gms.ads.mediation.MediationRewardedAd;
import com.google.android.gms.ads.mediation.MediationRewardedAdCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAdConfiguration;
import com.google.android.gms.ads.mediation.VersionInfo;
import java.util.List;
import java.util.UUID;

/* loaded from: classes.dex */
public class APSAdMobCustomEvent extends Adapter {
    private APSAdMobBannerCustomEventLoader bannerLoader;
    private APSAdMobInterstitialCustomEventLoader interstitialLoader;
    private APSAdMobRewardedCustomEventLoader rewardedLoader;
    private String correlationId = null;
    private final ApsMetricsPerfEventModelBuilder metricsBuilder = new ApsMetricsPerfEventModelBuilder();

    @Override // com.google.android.gms.ads.mediation.Adapter
    public VersionInfo getSDKVersionInfo() {
        try {
            return getVersionInfoFromString(AdRegistration.getVersion().split("-")[2]);
        } catch (RuntimeException e2) {
            APSAnalytics.logEvent(APSEventSeverity.FATAL, APSEventType.EXCEPTION, "Fail to execute getSDKVersionInfo method during runtime in APSAdMobCustomEvent class", e2);
            return new VersionInfo(0, 0, 0);
        }
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    public VersionInfo getVersionInfo() {
        try {
            return getVersionInfoFromString(APSAdMobAdapter.getVersion());
        } catch (RuntimeException e2) {
            APSAnalytics.logEvent(APSEventSeverity.FATAL, APSEventType.EXCEPTION, "Fail to execute getVersionInfo method during runtime in APSAdMobCustomEvent class", e2);
            return new VersionInfo(0, 0, 0);
        }
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    public void initialize(Context context, InitializationCompleteCallback initializationCompleteCallback, List<MediationConfiguration> list) {
        try {
            initializationCompleteCallback.onInitializationSucceeded();
            APSAdMobAdapterUtil.setupMetricsAndRemoteLogs();
        } catch (RuntimeException e2) {
            APSAnalytics.logEvent(APSEventSeverity.FATAL, APSEventType.EXCEPTION, "Fail to execute initialize method during runtime in APSAdMobCustomEvent class", e2);
        }
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    public void loadBannerAd(MediationBannerAdConfiguration mediationBannerAdConfiguration, MediationAdLoadCallback<MediationBannerAd, MediationBannerAdCallback> mediationAdLoadCallback) {
        try {
            this.metricsBuilder.withAdapterStartTime(System.currentTimeMillis());
            this.correlationId = UUID.randomUUID().toString();
            APSAdMobBannerCustomEventLoader aPSAdMobBannerCustomEventLoader = new APSAdMobBannerCustomEventLoader(mediationBannerAdConfiguration, mediationAdLoadCallback);
            this.bannerLoader = aPSAdMobBannerCustomEventLoader;
            aPSAdMobBannerCustomEventLoader.loadAd(this.metricsBuilder, this.correlationId);
        } catch (RuntimeException e2) {
            APSAdMobUtil.captureAdapterEndEvent(ApsMetricsResult.Failure, this.metricsBuilder, this.correlationId);
            APSAnalytics.logEvent(APSEventSeverity.FATAL, APSEventType.EXCEPTION, "Fail to execute loadBannerAd method during runtime in APSAdMobCustomEvent class", e2);
        }
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    public void loadInterstitialAd(MediationInterstitialAdConfiguration mediationInterstitialAdConfiguration, MediationAdLoadCallback<MediationInterstitialAd, MediationInterstitialAdCallback> mediationAdLoadCallback) {
        try {
            this.metricsBuilder.withAdapterStartTime(System.currentTimeMillis());
            this.correlationId = UUID.randomUUID().toString();
            APSAdMobInterstitialCustomEventLoader aPSAdMobInterstitialCustomEventLoader = new APSAdMobInterstitialCustomEventLoader(mediationInterstitialAdConfiguration, mediationAdLoadCallback);
            this.interstitialLoader = aPSAdMobInterstitialCustomEventLoader;
            aPSAdMobInterstitialCustomEventLoader.loadAd(this.metricsBuilder, this.correlationId);
        } catch (RuntimeException e2) {
            APSAdMobUtil.captureAdapterEndEvent(ApsMetricsResult.Failure, this.metricsBuilder, this.correlationId);
            APSAnalytics.logEvent(APSEventSeverity.FATAL, APSEventType.EXCEPTION, "Fail to execute loadInterstitialAd method during runtime in APSAdMobCustomEvent class", e2);
        }
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    public void loadRewardedAd(MediationRewardedAdConfiguration mediationRewardedAdConfiguration, MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> mediationAdLoadCallback) {
        try {
            this.metricsBuilder.withAdapterStartTime(System.currentTimeMillis());
            this.correlationId = UUID.randomUUID().toString();
            APSAdMobRewardedCustomEventLoader aPSAdMobRewardedCustomEventLoader = new APSAdMobRewardedCustomEventLoader(mediationRewardedAdConfiguration, mediationAdLoadCallback);
            this.rewardedLoader = aPSAdMobRewardedCustomEventLoader;
            aPSAdMobRewardedCustomEventLoader.loadAd(this.metricsBuilder, this.correlationId);
        } catch (RuntimeException e2) {
            APSAdMobUtil.captureAdapterEndEvent(ApsMetricsResult.Failure, this.metricsBuilder, this.correlationId);
            APSAnalytics.logEvent(APSEventSeverity.FATAL, APSEventType.EXCEPTION, "Fail to execute loadRewardedAd method during runtime in APSAdMobCustomEvent class", e2);
        }
    }

    private VersionInfo getVersionInfoFromString(String str) {
        String[] split = str.split("\\.");
        if (split.length >= 3) {
            return new VersionInfo(Integer.parseInt(split[0]), Integer.parseInt(split[1]), Integer.parseInt(split[2]));
        }
        ApsLog.m1098e(APSAnalytics.TAG, String.format("Unexpected version format: %s. Returning 0.0.0 for version.", str));
        return new VersionInfo(0, 0, 0);
    }
}
