package com.applovin.impl.mediation.debugger.p088ui.testmode;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.Switch;
import android.widget.TextView;
import com.amazon.aps.ads.ApsConstants;
import com.amazon.device.ads.AdError;
import com.amazon.device.ads.AdRegistration;
import com.amazon.device.ads.DTBAdResponse;
import com.applovin.impl.mediation.debugger.p082a.C1589a;
import com.applovin.impl.mediation.debugger.p083b.p086c.C1601b;
import com.applovin.impl.mediation.debugger.p088ui.AbstractActivityC1606a;
import com.applovin.impl.mediation.debugger.p088ui.testmode.AdControlButton;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.utils.AbstractC1812u;
import com.applovin.impl.sdk.utils.AppLovinSdkExtraParameterKey;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxAdRevenueListener;
import com.applovin.mediation.MaxAdViewAdListener;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.MaxReward;
import com.applovin.mediation.MaxRewardedAdListener;
import com.applovin.mediation.ads.MaxAdView;
import com.applovin.mediation.ads.MaxAppOpenAd;
import com.applovin.mediation.ads.MaxInterstitialAd;
import com.applovin.mediation.ads.MaxRewardedAd;
import com.applovin.mediation.ads.MaxRewardedInterstitialAd;
import com.applovin.mediation.nativeAds.MaxNativeAdListener;
import com.applovin.mediation.nativeAds.MaxNativeAdLoader;
import com.applovin.mediation.nativeAds.MaxNativeAdView;
import com.applovin.sdk.AppLovinSdkUtils;
import com.applovin.sdk.C1872R;
import com.ironsource.mediationsdk.metadata.C7069a;
import com.ironsource.mediationsdk.testSuite.adBridge.C7123b;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.applovin.impl.mediation.debugger.ui.testmode.a */
/* loaded from: classes.dex */
public class ActivityC1631a extends AbstractActivityC1606a implements C1589a.a, AdControlButton.InterfaceC1629a, MaxAdRevenueListener, MaxAdViewAdListener, MaxRewardedAdListener {
    private MaxInterstitialAd apY;
    private MaxAppOpenAd apZ;
    private MaxRewardedInterstitialAd aqa;
    private MaxRewardedAd aqb;
    private MaxNativeAdLoader aqc;
    private MaxAd aqd;
    private List<String> aqf;
    private C1601b arV;
    private MaxAdView atS;
    private MaxAdView atT;
    private String atU;
    private AdControlButton atV;
    private AdControlButton atW;
    private AdControlButton atX;
    private AdControlButton atY;
    private AdControlButton atZ;
    private AdControlButton aua;
    private AdControlButton aub;
    private Button auc;
    private Button aud;
    private FrameLayout aue;
    private FrameLayout auf;
    private Switch aug;
    private Switch auh;
    private Map<MaxAdFormat, C1589a> aui;
    private C1760n sdk;

    public void initialize(C1601b c1601b) {
        this.arV = c1601b;
        this.sdk = c1601b.getSdk();
    }

    @Override // com.applovin.impl.mediation.debugger.p088ui.AbstractActivityC1606a
    protected C1760n getSdk() {
        return this.sdk;
    }

    @Override // com.applovin.impl.mediation.debugger.p088ui.AbstractActivityC1606a, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (this.arV == null) {
            C1820x.m10024H("MaxDebuggerMultiAdActivity", "Failed to initialize activity with a network model.");
            return;
        }
        setContentView(C1872R.layout.mediation_debugger_multi_ad_activity);
        setTitle(this.arV.getDisplayName() + " Test Ads");
        this.aqf = this.sdk.m9133CE().m8092xk();
        m8078xe();
        m8079xf();
        m8080xg();
        m8081xh();
        m8082xi();
        findViewById(C1872R.id.rewarded_interstitial_control_view).setVisibility(8);
        findViewById(C1872R.id.app_open_ad_control_view).setVisibility(8);
        this.auc = (Button) findViewById(C1872R.id.show_mrec_button);
        this.aud = (Button) findViewById(C1872R.id.show_native_button);
        if (!this.arV.m7854vz() || !this.arV.m7853vy().contains(MaxAdFormat.MREC)) {
            this.auc.setVisibility(8);
            this.aud.setVisibility(8);
        } else {
            this.auf.setVisibility(8);
            this.auc.setBackgroundColor(-1);
            this.aud.setBackgroundColor(-3355444);
            this.auc.setOnClickListener(new View.OnClickListener() { // from class: com.applovin.impl.mediation.debugger.ui.testmode.a$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ActivityC1631a.this.m8074o(view);
                }
            });
            this.aud.setOnClickListener(new View.OnClickListener() { // from class: com.applovin.impl.mediation.debugger.ui.testmode.a$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ActivityC1631a.this.m8075p(view);
                }
            });
        }
        this.aug = (Switch) findViewById(C1872R.id.native_banner_switch);
        this.auh = (Switch) findViewById(C1872R.id.native_mrec_switch);
        if (this.arV.m7828vA()) {
            this.aug.setOnClickListener(new View.OnClickListener() { // from class: com.applovin.impl.mediation.debugger.ui.testmode.a$$ExternalSyntheticLambda2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ActivityC1631a.this.m8077s(view);
                }
            });
            this.auh.setOnClickListener(new View.OnClickListener() { // from class: com.applovin.impl.mediation.debugger.ui.testmode.a$$ExternalSyntheticLambda3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ActivityC1631a.this.m8076r(view);
                }
            });
        } else {
            this.aug.setVisibility(8);
            this.auh.setVisibility(8);
        }
        if (StringUtils.isValidString(this.arV.m7838vK()) && this.arV.m7839vL() != null && this.arV.m7839vL().size() > 0) {
            AdRegistration.getInstance(this.arV.m7838vK(), this);
            AdRegistration.enableTesting(true);
            AdRegistration.enableLogging(true);
            HashMap hashMap = new HashMap(this.arV.m7839vL().size());
            for (MaxAdFormat maxAdFormat : this.arV.m7839vL().keySet()) {
                hashMap.put(maxAdFormat, new C1589a(this.arV.m7839vL().get(maxAdFormat), maxAdFormat, this));
            }
            this.aui = hashMap;
        }
        try {
            setRequestedOrientation(7);
        } catch (Throwable th) {
            C1820x.m10027e("AppLovinSdk", "Failed to set portrait orientation", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o */
    public /* synthetic */ void m8074o(View view) {
        this.aue.setVisibility(0);
        this.auf.setVisibility(8);
        this.auc.setBackgroundColor(-1);
        this.aud.setBackgroundColor(-3355444);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: p */
    public /* synthetic */ void m8075p(View view) {
        this.auf.setVisibility(0);
        this.aue.setVisibility(8);
        this.aud.setBackgroundColor(-1);
        this.auc.setBackgroundColor(-3355444);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: s */
    public /* synthetic */ void m8077s(View view) {
        this.atS.removeAllViews();
        this.atV.setControlState(AdControlButton.EnumC1630b.LOAD);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: r */
    public /* synthetic */ void m8076r(View view) {
        this.atT.removeAllViews();
        this.atW.setControlState(AdControlButton.EnumC1630b.LOAD);
    }

    @Override // com.applovin.impl.mediation.debugger.p088ui.AbstractActivityC1606a, android.app.Activity
    protected void onDestroy() {
        MaxAd maxAd;
        super.onDestroy();
        this.sdk.m9133CE().m8088C(this.aqf);
        MaxAdView maxAdView = this.atS;
        if (maxAdView != null) {
            maxAdView.destroy();
        }
        MaxAdView maxAdView2 = this.atT;
        if (maxAdView2 != null) {
            maxAdView2.destroy();
        }
        MaxInterstitialAd maxInterstitialAd = this.apY;
        if (maxInterstitialAd != null) {
            maxInterstitialAd.destroy();
        }
        MaxRewardedAd maxRewardedAd = this.aqb;
        if (maxRewardedAd != null) {
            maxRewardedAd.destroy();
        }
        MaxNativeAdLoader maxNativeAdLoader = this.aqc;
        if (maxNativeAdLoader == null || (maxAd = this.aqd) == null) {
            return;
        }
        maxNativeAdLoader.destroy(maxAd);
    }

    /* renamed from: xe */
    private void m8078xe() {
        MaxAdFormat maxAdFormat;
        String str;
        boolean isTablet = AppLovinSdkUtils.isTablet(this);
        FrameLayout frameLayout = (FrameLayout) findViewById(C1872R.id.banner_ad_view_container);
        if (isTablet) {
            maxAdFormat = MaxAdFormat.LEADER;
            ((TextView) findViewById(C1872R.id.banner_label)).setText("Leader");
            str = "test_mode_leader";
        } else {
            maxAdFormat = MaxAdFormat.BANNER;
            str = "test_mode_banner";
        }
        if (this.arV.m7853vy().contains(maxAdFormat)) {
            MaxAdView maxAdView = new MaxAdView(str, maxAdFormat, this.sdk.getWrappingSdk(), this);
            this.atS = maxAdView;
            maxAdView.setExtraParameter(AppLovinSdkExtraParameterKey.IS_ADAPTIVE_BANNER, "false");
            this.atS.setExtraParameter(AppLovinSdkExtraParameterKey.DISABLE_AUTO_RETRIES, C7069a.f16126e);
            this.atS.setExtraParameter(AppLovinSdkExtraParameterKey.DISABLE_PRECACHE, C7069a.f16126e);
            this.atS.setExtraParameter(AppLovinSdkExtraParameterKey.ALLOW_IMMEDIATE_AUTO_REFRESH_PAUSE, C7069a.f16126e);
            this.atS.stopAutoRefresh();
            this.atS.setListener(this);
            frameLayout.addView(this.atS, new FrameLayout.LayoutParams(AppLovinSdkUtils.dpToPx(this, maxAdFormat.getSize().getWidth()), AppLovinSdkUtils.dpToPx(this, maxAdFormat.getSize().getHeight())));
            AdControlButton adControlButton = (AdControlButton) findViewById(C1872R.id.banner_control_button);
            this.atV = adControlButton;
            adControlButton.setOnClickListener(this);
            this.atV.setFormat(maxAdFormat);
            return;
        }
        findViewById(C1872R.id.banner_control_view).setVisibility(8);
        frameLayout.setVisibility(8);
    }

    /* renamed from: xf */
    private void m8079xf() {
        this.aue = (FrameLayout) findViewById(C1872R.id.mrec_ad_view_container);
        if (this.arV.m7853vy().contains(MaxAdFormat.MREC)) {
            MaxAdView maxAdView = new MaxAdView("test_mode_mrec", MaxAdFormat.MREC, this.sdk.getWrappingSdk(), this);
            this.atT = maxAdView;
            maxAdView.setExtraParameter(AppLovinSdkExtraParameterKey.DISABLE_AUTO_RETRIES, C7069a.f16126e);
            this.atT.setExtraParameter(AppLovinSdkExtraParameterKey.DISABLE_PRECACHE, C7069a.f16126e);
            this.atT.setExtraParameter(AppLovinSdkExtraParameterKey.ALLOW_IMMEDIATE_AUTO_REFRESH_PAUSE, C7069a.f16126e);
            this.atT.stopAutoRefresh();
            this.atT.setListener(this);
            this.aue.addView(this.atT, new FrameLayout.LayoutParams(-1, -1));
            AdControlButton adControlButton = (AdControlButton) findViewById(C1872R.id.mrec_control_button);
            this.atW = adControlButton;
            adControlButton.setOnClickListener(this);
            this.atW.setFormat(MaxAdFormat.MREC);
            return;
        }
        findViewById(C1872R.id.mrec_control_view).setVisibility(8);
        this.aue.setVisibility(8);
    }

    /* renamed from: xg */
    private void m8080xg() {
        if (this.arV.m7853vy().contains(MaxAdFormat.INTERSTITIAL)) {
            MaxInterstitialAd maxInterstitialAd = new MaxInterstitialAd("test_mode_interstitial", this.sdk.getWrappingSdk(), this);
            this.apY = maxInterstitialAd;
            maxInterstitialAd.setExtraParameter(AppLovinSdkExtraParameterKey.DISABLE_AUTO_RETRIES, C7069a.f16126e);
            this.apY.setListener(this);
            AdControlButton adControlButton = (AdControlButton) findViewById(C1872R.id.interstitial_control_button);
            this.atX = adControlButton;
            adControlButton.setOnClickListener(this);
            this.atX.setFormat(MaxAdFormat.INTERSTITIAL);
            return;
        }
        findViewById(C1872R.id.interstitial_control_view).setVisibility(8);
    }

    /* renamed from: xh */
    private void m8081xh() {
        if (this.arV.m7853vy().contains(MaxAdFormat.REWARDED)) {
            String str = "test_mode_rewarded_" + this.arV.getName();
            this.atU = str;
            MaxRewardedAd maxRewardedAd = MaxRewardedAd.getInstance(str, this.sdk.getWrappingSdk(), this);
            this.aqb = maxRewardedAd;
            maxRewardedAd.setExtraParameter(AppLovinSdkExtraParameterKey.DISABLE_AUTO_RETRIES, C7069a.f16126e);
            this.aqb.setListener(this);
            AdControlButton adControlButton = (AdControlButton) findViewById(C1872R.id.rewarded_control_button);
            this.aua = adControlButton;
            adControlButton.setOnClickListener(this);
            this.aua.setFormat(MaxAdFormat.REWARDED);
            return;
        }
        findViewById(C1872R.id.rewarded_control_view).setVisibility(8);
    }

    /* renamed from: xi */
    private void m8082xi() {
        this.auf = (FrameLayout) findViewById(C1872R.id.native_ad_view_container);
        if (this.arV.m7854vz()) {
            MaxNativeAdLoader maxNativeAdLoader = new MaxNativeAdLoader("test_mode_native", this.sdk.getWrappingSdk(), this);
            this.aqc = maxNativeAdLoader;
            maxNativeAdLoader.setExtraParameter(AppLovinSdkExtraParameterKey.DISABLE_AUTO_RETRIES, C7069a.f16126e);
            this.aqc.setNativeAdListener(new MaxNativeAdListener() { // from class: com.applovin.impl.mediation.debugger.ui.testmode.a.1
                @Override // com.applovin.mediation.nativeAds.MaxNativeAdListener
                public void onNativeAdLoaded(MaxNativeAdView maxNativeAdView, MaxAd maxAd) {
                    if (ActivityC1631a.this.aqd != null) {
                        ActivityC1631a.this.aqc.destroy(ActivityC1631a.this.aqd);
                    }
                    ActivityC1631a.this.aqd = maxAd;
                    ActivityC1631a.this.auf.removeAllViews();
                    ActivityC1631a.this.auf.addView(maxNativeAdView);
                    ActivityC1631a.this.onAdLoaded(maxAd);
                }

                @Override // com.applovin.mediation.nativeAds.MaxNativeAdListener
                public void onNativeAdLoadFailed(String str, MaxError maxError) {
                    ActivityC1631a.this.onAdLoadFailed(str, maxError);
                }

                @Override // com.applovin.mediation.nativeAds.MaxNativeAdListener
                public void onNativeAdClicked(MaxAd maxAd) {
                    ActivityC1631a.this.onAdClicked(maxAd);
                }
            });
            this.aqc.setRevenueListener(this);
            AdControlButton adControlButton = (AdControlButton) findViewById(C1872R.id.native_control_button);
            this.aub = adControlButton;
            adControlButton.setOnClickListener(this);
            this.aub.setFormat(MaxAdFormat.NATIVE);
            return;
        }
        findViewById(C1872R.id.native_control_view).setVisibility(8);
        this.auf.setVisibility(8);
    }

    /* renamed from: b */
    private void m8070b(MaxAdFormat maxAdFormat) {
        boolean z = (MaxAdFormat.BANNER == maxAdFormat || MaxAdFormat.LEADER == maxAdFormat) && this.aug.isChecked();
        boolean z2 = MaxAdFormat.MREC == maxAdFormat && this.auh.isChecked();
        if (z || z2) {
            this.sdk.m9133CE().m8089bT(this.arV.m7849vu());
        } else {
            this.sdk.m9133CE().m8089bT(getTestModeNetwork(maxAdFormat));
        }
        if (MaxAdFormat.BANNER == maxAdFormat || MaxAdFormat.LEADER == maxAdFormat) {
            this.atS.loadAd();
            return;
        }
        if (MaxAdFormat.MREC == maxAdFormat) {
            this.atT.loadAd();
            this.auc.callOnClick();
            return;
        }
        if (MaxAdFormat.INTERSTITIAL == maxAdFormat) {
            this.apY.loadAd();
            return;
        }
        if (MaxAdFormat.APP_OPEN == maxAdFormat) {
            this.apZ.loadAd();
            return;
        }
        if (MaxAdFormat.REWARDED_INTERSTITIAL == maxAdFormat) {
            this.aqa.loadAd();
            return;
        }
        if (MaxAdFormat.REWARDED == maxAdFormat) {
            this.aqb.loadAd();
        } else if (MaxAdFormat.NATIVE == maxAdFormat) {
            this.aqc.loadAd();
            this.aud.callOnClick();
        }
    }

    /* renamed from: c */
    private void m8073c(MaxAdFormat maxAdFormat) {
        if (MaxAdFormat.INTERSTITIAL == maxAdFormat) {
            this.apY.showAd();
            return;
        }
        if (MaxAdFormat.APP_OPEN == maxAdFormat) {
            this.apZ.showAd();
        } else if (MaxAdFormat.REWARDED_INTERSTITIAL == maxAdFormat) {
            this.aqa.showAd();
        } else if (MaxAdFormat.REWARDED == maxAdFormat) {
            this.aqb.showAd();
        }
    }

    public String getTestModeNetwork(MaxAdFormat maxAdFormat) {
        if (this.arV.m7833vF() != null && this.arV.m7833vF().containsKey(maxAdFormat)) {
            return this.arV.m7833vF().get(maxAdFormat);
        }
        return this.arV.getName();
    }

    @Override // com.applovin.impl.mediation.debugger.p088ui.testmode.AdControlButton.InterfaceC1629a
    public void onClick(AdControlButton adControlButton) {
        MaxAdFormat format = adControlButton.getFormat();
        if (AdControlButton.EnumC1630b.LOAD == adControlButton.getControlState()) {
            adControlButton.setControlState(AdControlButton.EnumC1630b.LOADING);
            Map<MaxAdFormat, C1589a> map = this.aui;
            if (map != null && map.get(format) != null) {
                this.aui.get(format).loadAd();
                return;
            } else {
                m8070b(format);
                return;
            }
        }
        if (AdControlButton.EnumC1630b.SHOW == adControlButton.getControlState()) {
            adControlButton.setControlState(AdControlButton.EnumC1630b.LOAD);
            m8073c(format);
        }
    }

    /* renamed from: bS */
    private AdControlButton m8071bS(String str) {
        if (str.equals("test_mode_banner") || str.equals("test_mode_leader")) {
            return this.atV;
        }
        if (str.equals("test_mode_mrec")) {
            return this.atW;
        }
        if (str.equals("test_mode_interstitial")) {
            return this.atX;
        }
        if (str.equals("test_mode_app_open")) {
            return this.atY;
        }
        if (str.equals("test_mode_rewarded_interstitial")) {
            return this.atZ;
        }
        if (str.equals(this.atU)) {
            return this.aua;
        }
        if (str.equals("test_mode_native")) {
            return this.aub;
        }
        throw new IllegalArgumentException("Invalid test mode ad unit identifier provided " + str);
    }

    @Override // com.applovin.mediation.MaxAdListener
    public void onAdLoaded(MaxAd maxAd) {
        AdControlButton m8071bS = m8071bS(maxAd.getAdUnitId());
        if (maxAd.getFormat().isAdViewAd() || maxAd.getFormat().equals(MaxAdFormat.NATIVE)) {
            m8071bS.setControlState(AdControlButton.EnumC1630b.LOAD);
        } else {
            m8071bS.setControlState(AdControlButton.EnumC1630b.SHOW);
        }
    }

    @Override // com.applovin.mediation.MaxAdListener
    public void onAdLoadFailed(String str, MaxError maxError) {
        AdControlButton m8071bS = m8071bS(str);
        m8071bS.setControlState(AdControlButton.EnumC1630b.LOAD);
        AbstractC1812u.m9916a(maxError, m8071bS.getFormat().getLabel(), this);
    }

    @Override // com.applovin.mediation.MaxAdListener
    public void onAdDisplayed(MaxAd maxAd) {
        AbstractC1812u.m9918a("onAdDisplayed", maxAd, this);
    }

    @Override // com.applovin.mediation.MaxAdListener
    public void onAdHidden(MaxAd maxAd) {
        AbstractC1812u.m9918a("onAdHidden", maxAd, this);
    }

    @Override // com.applovin.mediation.MaxAdListener
    public void onAdClicked(MaxAd maxAd) {
        AbstractC1812u.m9918a(C7123b.f16626f, maxAd, this);
    }

    @Override // com.applovin.mediation.MaxAdRevenueListener
    public void onAdRevenuePaid(MaxAd maxAd) {
        AbstractC1812u.m9918a("onAdRevenuePaid", maxAd, this);
    }

    @Override // com.applovin.mediation.MaxAdListener
    public void onAdDisplayFailed(MaxAd maxAd, MaxError maxError) {
        m8071bS(maxAd.getAdUnitId()).setControlState(AdControlButton.EnumC1630b.LOAD);
        AbstractC1812u.m9920a("Failed to display " + maxAd.getFormat().getDisplayName(), "MAX Error\nCode: " + maxError.getCode() + "\nMessage: " + maxError.getMessage() + "\n\n" + maxAd.getNetworkName() + " Display Error\nCode: " + maxError.getMediatedNetworkErrorCode() + "\nMessage: " + maxError.getMediatedNetworkErrorMessage(), this);
    }

    @Override // com.applovin.mediation.MaxRewardedAdListener
    public void onRewardedVideoStarted(MaxAd maxAd) {
        AbstractC1812u.m9918a("onRewardedVideoStarted", maxAd, this);
    }

    @Override // com.applovin.mediation.MaxRewardedAdListener
    public void onRewardedVideoCompleted(MaxAd maxAd) {
        AbstractC1812u.m9918a("onRewardedVideoCompleted", maxAd, this);
    }

    @Override // com.applovin.mediation.MaxRewardedAdListener
    public void onUserRewarded(MaxAd maxAd, MaxReward maxReward) {
        AbstractC1812u.m9918a("onUserRewarded", maxAd, this);
    }

    @Override // com.applovin.mediation.MaxAdViewAdListener
    public void onAdExpanded(MaxAd maxAd) {
        AbstractC1812u.m9918a("onAdExpanded", maxAd, this);
    }

    @Override // com.applovin.mediation.MaxAdViewAdListener
    public void onAdCollapsed(MaxAd maxAd) {
        AbstractC1812u.m9918a("onAdCollapsed", maxAd, this);
    }

    @Override // com.applovin.impl.mediation.debugger.p082a.C1589a.a
    public void onAdResponseLoaded(DTBAdResponse dTBAdResponse, MaxAdFormat maxAdFormat) {
        if (MaxAdFormat.BANNER == maxAdFormat || MaxAdFormat.LEADER == maxAdFormat) {
            this.atS.setLocalExtraParameter(ApsConstants.AMAZON_SUCCESS_RESPONSE, dTBAdResponse);
        } else if (MaxAdFormat.MREC == maxAdFormat) {
            this.atT.setLocalExtraParameter(ApsConstants.AMAZON_SUCCESS_RESPONSE, dTBAdResponse);
        } else if (MaxAdFormat.INTERSTITIAL == maxAdFormat) {
            this.apY.setLocalExtraParameter(ApsConstants.AMAZON_SUCCESS_RESPONSE, dTBAdResponse);
        } else if (MaxAdFormat.APP_OPEN == maxAdFormat) {
            this.apZ.setLocalExtraParameter(ApsConstants.AMAZON_SUCCESS_RESPONSE, dTBAdResponse);
        } else if (MaxAdFormat.REWARDED_INTERSTITIAL == maxAdFormat) {
            this.aqa.setLocalExtraParameter(ApsConstants.AMAZON_SUCCESS_RESPONSE, dTBAdResponse);
        } else if (MaxAdFormat.REWARDED == maxAdFormat) {
            this.aqb.setLocalExtraParameter(ApsConstants.AMAZON_SUCCESS_RESPONSE, dTBAdResponse);
        } else if (MaxAdFormat.NATIVE == maxAdFormat) {
            this.aqc.setLocalExtraParameter(ApsConstants.AMAZON_SUCCESS_RESPONSE, dTBAdResponse);
        }
        m8070b(maxAdFormat);
    }

    @Override // com.applovin.impl.mediation.debugger.p082a.C1589a.a
    public void onAdLoadFailed(AdError adError, MaxAdFormat maxAdFormat) {
        if (MaxAdFormat.BANNER == maxAdFormat || MaxAdFormat.LEADER == maxAdFormat) {
            this.atS.setLocalExtraParameter(ApsConstants.AMAZON_ERROR_RESPONSE, adError);
        } else if (MaxAdFormat.MREC == maxAdFormat) {
            this.atT.setLocalExtraParameter(ApsConstants.AMAZON_ERROR_RESPONSE, adError);
        } else if (MaxAdFormat.INTERSTITIAL == maxAdFormat) {
            this.apY.setLocalExtraParameter(ApsConstants.AMAZON_ERROR_RESPONSE, adError);
        } else if (MaxAdFormat.APP_OPEN == maxAdFormat) {
            this.apZ.setLocalExtraParameter(ApsConstants.AMAZON_ERROR_RESPONSE, adError);
        } else if (MaxAdFormat.REWARDED_INTERSTITIAL == maxAdFormat) {
            this.aqa.setLocalExtraParameter(ApsConstants.AMAZON_ERROR_RESPONSE, adError);
        } else if (MaxAdFormat.REWARDED == maxAdFormat) {
            this.aqb.setLocalExtraParameter(ApsConstants.AMAZON_ERROR_RESPONSE, adError);
        } else if (MaxAdFormat.NATIVE == maxAdFormat) {
            this.aqc.setLocalExtraParameter(ApsConstants.AMAZON_ERROR_RESPONSE, adError);
        }
        m8070b(maxAdFormat);
    }
}
