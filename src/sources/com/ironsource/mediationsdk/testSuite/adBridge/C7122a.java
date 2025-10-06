package com.ironsource.mediationsdk.testSuite.adBridge;

import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.mediationsdk.sdk.LevelPlayBannerListener;
import com.ironsource.mediationsdk.sdk.LevelPlayInterstitialListener;
import com.ironsource.mediationsdk.sdk.LevelPlayRewardedVideoBaseListener;
import com.ironsource.mediationsdk.sdk.LevelPlayRewardedVideoListener;
import com.ironsource.mediationsdk.sdk.LevelPlayRewardedVideoManualListener;
import com.ironsource.mediationsdk.testSuite.C7127e;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p437n.InterfaceC8849b;
import p438o.C8850a;

@Metadata(m29323d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0011\u0010\u0012J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J(\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\tH\u0002J\u0006\u0010\f\u001a\u00020\u0002J\u0006\u0010\u000b\u001a\u00020\u0002R\u0014\u0010\u000f\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u000e¨\u0006\u0013"}, m29324d2 = {"Lcom/ironsource/mediationsdk/testSuite/adBridge/a;", "", "", "b", ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM, "", "callbackName", "Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;", "adUnit", "", "args", "a", "d", "Ln/b;", "Ln/b;", "mJavaScriptEvaluator", "javaScriptEvaluator", "<init>", "(Ln/b;)V", "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
/* renamed from: com.ironsource.mediationsdk.testSuite.adBridge.a */
/* loaded from: classes3.dex */
public final class C7122a {

    /* renamed from: a, reason: from kotlin metadata */
    private final InterfaceC8849b mJavaScriptEvaluator;

    @Metadata(m29323d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016J\u0012\u0010\t\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\n\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u001c\u0010\u000b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\f\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\r\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\u000e"}, m29324d2 = {"com/ironsource/mediationsdk/testSuite/adBridge/a$a", "Lcom/ironsource/mediationsdk/sdk/LevelPlayInterstitialListener;", "Lcom/ironsource/mediationsdk/adunit/adapter/utility/AdInfo;", "adInfo", "", C7123b.f16621a, "Lcom/ironsource/mediationsdk/logger/IronSourceError;", "error", C7123b.f16622b, C7123b.f16623c, C7123b.f16624d, C7123b.f16625e, C7123b.f16626f, C7123b.f16627g, "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
    /* renamed from: com.ironsource.mediationsdk.testSuite.adBridge.a$a */
    public static final class a implements LevelPlayInterstitialListener {
        a() {
        }

        @Override // com.ironsource.mediationsdk.sdk.LevelPlayInterstitialListener
        public void onAdClicked(AdInfo adInfo) {
            C7122a.this.m22433a(C7123b.f16626f, IronSource.AD_UNIT.INTERSTITIAL, C8850a.f25105a.m29385a(adInfo));
        }

        @Override // com.ironsource.mediationsdk.sdk.LevelPlayInterstitialListener
        public void onAdClosed(AdInfo adInfo) {
            C7122a.this.m22433a(C7123b.f16627g, IronSource.AD_UNIT.INTERSTITIAL, C8850a.f25105a.m29385a(adInfo));
        }

        @Override // com.ironsource.mediationsdk.sdk.LevelPlayInterstitialListener
        public void onAdLoadFailed(IronSourceError error) {
            C7122a c7122a = C7122a.this;
            IronSource.AD_UNIT ad_unit = IronSource.AD_UNIT.INTERSTITIAL;
            C8850a c8850a = C8850a.f25105a;
            Object[] objArr = new Object[1];
            objArr[0] = error != null ? error.getErrorMessage() : null;
            c7122a.m22433a(C7123b.f16622b, ad_unit, c8850a.m29385a(objArr));
        }

        @Override // com.ironsource.mediationsdk.sdk.LevelPlayInterstitialListener
        public void onAdOpened(AdInfo adInfo) {
            C7122a.this.m22433a(C7123b.f16623c, IronSource.AD_UNIT.INTERSTITIAL, C8850a.f25105a.m29385a(adInfo));
        }

        @Override // com.ironsource.mediationsdk.sdk.LevelPlayInterstitialListener
        public void onAdReady(AdInfo adInfo) {
            C7122a.this.m22433a(C7123b.f16621a, IronSource.AD_UNIT.INTERSTITIAL, C8850a.f25105a.m29385a(adInfo));
        }

        @Override // com.ironsource.mediationsdk.sdk.LevelPlayInterstitialListener
        public void onAdShowFailed(IronSourceError error, AdInfo adInfo) {
            C7122a c7122a = C7122a.this;
            IronSource.AD_UNIT ad_unit = IronSource.AD_UNIT.INTERSTITIAL;
            C8850a c8850a = C8850a.f25105a;
            Object[] objArr = new Object[2];
            objArr[0] = error != null ? error.getErrorMessage() : null;
            objArr[1] = adInfo;
            c7122a.m22433a(C7123b.f16625e, ad_unit, c8850a.m29385a(objArr));
        }

        @Override // com.ironsource.mediationsdk.sdk.LevelPlayInterstitialListener
        public void onAdShowSucceeded(AdInfo adInfo) {
            C7122a.this.m22433a(C7123b.f16624d, IronSource.AD_UNIT.INTERSTITIAL, C8850a.f25105a.m29385a(adInfo));
        }
    }

    @Metadata(m29323d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u0012\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016J\u0012\u0010\t\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\u0012\u0010\n\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016J\b\u0010\u000b\u001a\u00020\u0005H\u0016J\u0012\u0010\f\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016J\u001c\u0010\r\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016J\u001c\u0010\u0010\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016J\u001c\u0010\u0011\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016J\u0012\u0010\u0012\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016¨\u0006\u0013"}, m29324d2 = {"com/ironsource/mediationsdk/testSuite/adBridge/a$b", "Lcom/ironsource/mediationsdk/sdk/LevelPlayRewardedVideoManualListener;", "Lcom/ironsource/mediationsdk/sdk/LevelPlayRewardedVideoListener;", "Lcom/ironsource/mediationsdk/adunit/adapter/utility/AdInfo;", "adInfo", "", C7123b.f16621a, "Lcom/ironsource/mediationsdk/logger/IronSourceError;", "error", C7123b.f16622b, C7123b.f16628h, C7123b.f16634n, C7123b.f16623c, C7123b.f16625e, "Lcom/ironsource/mediationsdk/model/Placement;", "placement", C7123b.f16626f, C7123b.f16629i, C7123b.f16627g, "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
    /* renamed from: com.ironsource.mediationsdk.testSuite.adBridge.a$b */
    public static final class b implements LevelPlayRewardedVideoManualListener, LevelPlayRewardedVideoListener {
        b() {
        }

        @Override // com.ironsource.mediationsdk.sdk.LevelPlayRewardedVideoListener
        public void onAdAvailable(AdInfo adInfo) {
            C7122a.this.m22433a(C7123b.f16628h, IronSource.AD_UNIT.REWARDED_VIDEO, C8850a.f25105a.m29385a(adInfo));
        }

        @Override // com.ironsource.mediationsdk.sdk.LevelPlayRewardedVideoBaseListener
        public void onAdClicked(Placement placement, AdInfo adInfo) {
            C7122a.this.m22433a(C7123b.f16626f, IronSource.AD_UNIT.REWARDED_VIDEO, C8850a.f25105a.m29385a(C7127e.f16655a.m22449a(placement), adInfo));
        }

        @Override // com.ironsource.mediationsdk.sdk.LevelPlayRewardedVideoBaseListener
        public void onAdClosed(AdInfo adInfo) {
            C7122a.this.m22433a(C7123b.f16627g, IronSource.AD_UNIT.REWARDED_VIDEO, C8850a.f25105a.m29385a(adInfo));
        }

        @Override // com.ironsource.mediationsdk.sdk.LevelPlayRewardedVideoManualListener
        public void onAdLoadFailed(IronSourceError error) {
            C7122a c7122a = C7122a.this;
            IronSource.AD_UNIT ad_unit = IronSource.AD_UNIT.REWARDED_VIDEO;
            C8850a c8850a = C8850a.f25105a;
            Object[] objArr = new Object[1];
            objArr[0] = error != null ? error.getErrorMessage() : null;
            c7122a.m22433a(C7123b.f16622b, ad_unit, c8850a.m29385a(objArr));
        }

        @Override // com.ironsource.mediationsdk.sdk.LevelPlayRewardedVideoBaseListener
        public void onAdOpened(AdInfo adInfo) {
            C7122a.this.m22433a(C7123b.f16623c, IronSource.AD_UNIT.REWARDED_VIDEO, C8850a.f25105a.m29385a(adInfo));
        }

        @Override // com.ironsource.mediationsdk.sdk.LevelPlayRewardedVideoManualListener
        public void onAdReady(AdInfo adInfo) {
            C7122a.this.m22433a(C7123b.f16621a, IronSource.AD_UNIT.REWARDED_VIDEO, C8850a.f25105a.m29385a(adInfo));
        }

        @Override // com.ironsource.mediationsdk.sdk.LevelPlayRewardedVideoBaseListener
        public void onAdRewarded(Placement placement, AdInfo adInfo) {
            C7122a.this.m22433a(C7123b.f16629i, IronSource.AD_UNIT.REWARDED_VIDEO, C8850a.f25105a.m29385a(C7127e.f16655a.m22449a(placement), adInfo));
        }

        @Override // com.ironsource.mediationsdk.sdk.LevelPlayRewardedVideoBaseListener
        public void onAdShowFailed(IronSourceError error, AdInfo adInfo) {
            C7122a c7122a = C7122a.this;
            IronSource.AD_UNIT ad_unit = IronSource.AD_UNIT.REWARDED_VIDEO;
            C8850a c8850a = C8850a.f25105a;
            Object[] objArr = new Object[2];
            objArr[0] = error != null ? error.getErrorMessage() : null;
            objArr[1] = adInfo;
            c7122a.m22433a(C7123b.f16625e, ad_unit, c8850a.m29385a(objArr));
        }

        @Override // com.ironsource.mediationsdk.sdk.LevelPlayRewardedVideoListener
        public void onAdUnavailable() {
            C7122a.this.m22433a(C7123b.f16634n, IronSource.AD_UNIT.REWARDED_VIDEO, C8850a.f25105a.m29385a(new Object[0]));
        }
    }

    @Metadata(m29323d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016J\u0012\u0010\t\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\n\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u000b\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\f\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\r"}, m29324d2 = {"com/ironsource/mediationsdk/testSuite/adBridge/a$c", "Lcom/ironsource/mediationsdk/sdk/LevelPlayBannerListener;", "Lcom/ironsource/mediationsdk/adunit/adapter/utility/AdInfo;", "adInfo", "", C7123b.f16630j, "Lcom/ironsource/mediationsdk/logger/IronSourceError;", "error", C7123b.f16622b, C7123b.f16626f, C7123b.f16631k, C7123b.f16632l, C7123b.f16633m, "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
    /* renamed from: com.ironsource.mediationsdk.testSuite.adBridge.a$c */
    public static final class c implements LevelPlayBannerListener {
        c() {
        }

        @Override // com.ironsource.mediationsdk.sdk.LevelPlayBannerListener
        public void onAdClicked(AdInfo adInfo) {
            C7122a.this.m22433a(C7123b.f16626f, IronSource.AD_UNIT.BANNER, C8850a.f25105a.m29385a(adInfo));
        }

        @Override // com.ironsource.mediationsdk.sdk.LevelPlayBannerListener
        public void onAdLeftApplication(AdInfo adInfo) {
            C7122a.this.m22433a(C7123b.f16631k, IronSource.AD_UNIT.BANNER, C8850a.f25105a.m29385a(adInfo));
        }

        @Override // com.ironsource.mediationsdk.sdk.LevelPlayBannerListener
        public void onAdLoadFailed(IronSourceError error) {
            C7122a c7122a = C7122a.this;
            IronSource.AD_UNIT ad_unit = IronSource.AD_UNIT.BANNER;
            C8850a c8850a = C8850a.f25105a;
            Object[] objArr = new Object[1];
            objArr[0] = error != null ? error.getErrorMessage() : null;
            c7122a.m22433a(C7123b.f16622b, ad_unit, c8850a.m29385a(objArr));
        }

        @Override // com.ironsource.mediationsdk.sdk.LevelPlayBannerListener
        public void onAdLoaded(AdInfo adInfo) {
            C7122a.this.m22433a(C7123b.f16630j, IronSource.AD_UNIT.BANNER, C8850a.f25105a.m29385a(adInfo));
        }

        @Override // com.ironsource.mediationsdk.sdk.LevelPlayBannerListener
        public void onAdScreenDismissed(AdInfo adInfo) {
            C7122a.this.m22433a(C7123b.f16633m, IronSource.AD_UNIT.BANNER, C8850a.f25105a.m29385a(adInfo));
        }

        @Override // com.ironsource.mediationsdk.sdk.LevelPlayBannerListener
        public void onAdScreenPresented(AdInfo adInfo) {
            C7122a.this.m22433a(C7123b.f16632l, IronSource.AD_UNIT.BANNER, C8850a.f25105a.m29385a(adInfo));
        }
    }

    public C7122a(InterfaceC8849b javaScriptEvaluator) {
        Intrinsics.checkNotNullParameter(javaScriptEvaluator, "javaScriptEvaluator");
        this.mJavaScriptEvaluator = javaScriptEvaluator;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m22433a(String callbackName, IronSource.AD_UNIT adUnit, List<? extends Object> args) {
        this.mJavaScriptEvaluator.mo22494a(callbackName, adUnit, args);
    }

    /* renamed from: b */
    private final void m22434b() {
        C7127e c7127e = C7127e.f16655a;
        c7127e.m22457a((LevelPlayInterstitialListener) null);
        c7127e.m22458a((LevelPlayRewardedVideoBaseListener) null);
        c7127e.m22456a((LevelPlayBannerListener) null);
    }

    /* renamed from: c */
    private final void m22435c() {
        C7127e.f16655a.m22472i();
    }

    /* renamed from: a */
    public final void m22436a() {
        m22434b();
        m22435c();
    }

    /* renamed from: d */
    public final void m22437d() {
        C7127e c7127e = C7127e.f16655a;
        c7127e.m22457a(new a());
        c7127e.m22458a(new b());
        c7127e.m22456a(new c());
    }
}
