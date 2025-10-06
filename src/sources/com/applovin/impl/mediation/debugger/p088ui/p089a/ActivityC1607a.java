package com.applovin.impl.mediation.debugger.p088ui.p089a;

import android.app.Activity;
import android.content.DialogInterface;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RectShape;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.amazon.aps.ads.ApsConstants;
import com.amazon.device.ads.AdError;
import com.amazon.device.ads.DTBAdResponse;
import com.applovin.impl.mediation.debugger.p082a.C1589a;
import com.applovin.impl.mediation.debugger.p083b.p084a.C1592a;
import com.applovin.impl.mediation.debugger.p083b.p084a.C1593b;
import com.applovin.impl.mediation.debugger.p083b.p084a.C1596e;
import com.applovin.impl.mediation.debugger.p088ui.AbstractActivityC1606a;
import com.applovin.impl.mediation.debugger.p088ui.p089a.C1608b;
import com.applovin.impl.mediation.debugger.p088ui.p093d.AbstractViewOnClickListenerC1622d;
import com.applovin.impl.mediation.debugger.p088ui.p093d.C1619a;
import com.applovin.impl.mediation.debugger.p088ui.p093d.C1621c;
import com.applovin.impl.mediation.debugger.p088ui.testmode.AdControlButton;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.utils.AbstractC1812u;
import com.applovin.impl.sdk.utils.AppLovinSdkExtraParameterKey;
import com.applovin.impl.sdk.utils.C1793b;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxAdRevenueListener;
import com.applovin.mediation.MaxAdViewAdListener;
import com.applovin.mediation.MaxDebuggerAdUnitDetailActivity;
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
import java.util.List;

/* renamed from: com.applovin.impl.mediation.debugger.ui.a.a */
/* loaded from: classes.dex */
public class ActivityC1607a extends AbstractActivityC1606a implements C1589a.a, AdControlButton.InterfaceC1629a, MaxAdRevenueListener, MaxAdViewAdListener, MaxRewardedAdListener {
    private ListView akx;
    private C1592a apU;
    private C1596e apV;
    private C1608b apW;
    private MaxAdView apX;
    private MaxInterstitialAd apY;
    private MaxAppOpenAd apZ;
    private MaxRewardedInterstitialAd aqa;
    private MaxRewardedAd aqb;
    private MaxNativeAdLoader aqc;
    private MaxAd aqd;
    private DialogC1611e aqe;
    private List<String> aqf;
    private View aqg;
    private AdControlButton aqh;
    private TextView aqi;
    private C1589a aqj;
    private MaxNativeAdView nativeAdView;
    private C1760n sdk;

    public void initialize(final C1592a c1592a, final C1593b c1593b, C1596e c1596e, final C1760n c1760n) {
        List<?> m7777bH;
        this.sdk = c1760n;
        this.apU = c1592a;
        this.apV = c1596e;
        this.aqf = c1760n.m9133CE().m8092xk();
        C1608b c1608b = new C1608b(c1592a, c1593b, c1596e, this);
        this.apW = c1608b;
        c1608b.m8035a(new AbstractViewOnClickListenerC1622d.a() { // from class: com.applovin.impl.mediation.debugger.ui.a.a$$ExternalSyntheticLambda2
            @Override // com.applovin.impl.mediation.debugger.p088ui.p093d.AbstractViewOnClickListenerC1622d.a
            public final void onClick(C1619a c1619a, C1621c c1621c) {
                ActivityC1607a.this.m7879a(c1760n, c1592a, c1593b, c1619a, c1621c);
            }
        });
        m7886vT();
        if (c1592a.m7784uG().m7793uN()) {
            if ((c1596e != null && !c1596e.m7799uR().m7796uP().m7827uN()) || (m7777bH = c1760n.m9130CB().m7777bH(c1592a.m7782mQ())) == null || m7777bH.isEmpty()) {
                return;
            }
            this.aqj = new C1589a(m7777bH, c1592a.getFormat(), this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m7879a(final C1760n c1760n, final C1592a c1592a, final C1593b c1593b, C1619a c1619a, final C1621c c1621c) {
        if (c1621c instanceof C1608b.b) {
            C1793b.m9618a(this, MaxDebuggerAdUnitDetailActivity.class, c1760n.m9104BM(), new C1793b.a() { // from class: com.applovin.impl.mediation.debugger.ui.a.a$$ExternalSyntheticLambda1
                @Override // com.applovin.impl.sdk.utils.C1793b.a
                public final void onActivityCreated(Activity activity) {
                    ActivityC1607a.m7878a(C1621c.this, c1592a, c1593b, c1760n, (MaxDebuggerAdUnitDetailActivity) activity);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ void m7878a(C1621c c1621c, C1592a c1592a, C1593b c1593b, C1760n c1760n, MaxDebuggerAdUnitDetailActivity maxDebuggerAdUnitDetailActivity) {
        maxDebuggerAdUnitDetailActivity.initialize(c1592a, c1593b, ((C1608b.b) c1621c).m7898wd(), c1760n);
    }

    @Override // com.applovin.impl.mediation.debugger.p088ui.AbstractActivityC1606a
    protected C1760n getSdk() {
        return this.sdk;
    }

    @Override // com.applovin.impl.mediation.debugger.p088ui.AbstractActivityC1606a, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C1872R.layout.mediation_debugger_ad_unit_detail_activity);
        setTitle(this.apW.getTitle());
        this.akx = (ListView) findViewById(C1872R.id.listView);
        this.aqg = findViewById(C1872R.id.ad_presenter_view);
        this.aqh = (AdControlButton) findViewById(C1872R.id.ad_control_button);
        this.aqi = (TextView) findViewById(C1872R.id.status_textview);
        this.akx.setAdapter((ListAdapter) this.apW);
        this.aqi.setText(m7887vU());
        this.aqi.setTypeface(Typeface.DEFAULT_BOLD);
        this.aqh.setOnClickListener(this);
        ShapeDrawable shapeDrawable = new ShapeDrawable();
        shapeDrawable.setPadding(0, 10, 0, 0);
        shapeDrawable.getPaint().setColor(-1);
        shapeDrawable.getPaint().setShadowLayer(10, 0.0f, -10, 855638016);
        shapeDrawable.setShape(new RectShape());
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{shapeDrawable});
        layerDrawable.setLayerInset(0, 0, 10, 0, 0);
        this.aqg.setBackground(layerDrawable);
    }

    @Override // com.applovin.impl.mediation.debugger.p088ui.AbstractActivityC1606a, android.app.Activity
    protected void onDestroy() {
        MaxAd maxAd;
        super.onDestroy();
        if (this.apV != null) {
            this.sdk.m9133CE().m8088C(this.aqf);
        }
        MaxAdView maxAdView = this.apX;
        if (maxAdView != null) {
            maxAdView.destroy();
        }
        MaxInterstitialAd maxInterstitialAd = this.apY;
        if (maxInterstitialAd != null) {
            maxInterstitialAd.destroy();
        }
        MaxAppOpenAd maxAppOpenAd = this.apZ;
        if (maxAppOpenAd != null) {
            maxAppOpenAd.destroy();
        }
        MaxRewardedInterstitialAd maxRewardedInterstitialAd = this.aqa;
        if (maxRewardedInterstitialAd != null) {
            maxRewardedInterstitialAd.destroy();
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

    /* renamed from: vT */
    private void m7886vT() {
        String m7782mQ = this.apU.m7782mQ();
        if (this.apU.getFormat().isAdViewAd()) {
            MaxAdView maxAdView = new MaxAdView(m7782mQ, this.apU.getFormat(), this.sdk.getWrappingSdk(), this);
            this.apX = maxAdView;
            maxAdView.setExtraParameter(AppLovinSdkExtraParameterKey.IS_ADAPTIVE_BANNER, "false");
            this.apX.setExtraParameter(AppLovinSdkExtraParameterKey.DISABLE_AUTO_RETRIES, C7069a.f16126e);
            this.apX.setExtraParameter(AppLovinSdkExtraParameterKey.DISABLE_PRECACHE, C7069a.f16126e);
            this.apX.setExtraParameter(AppLovinSdkExtraParameterKey.ALLOW_IMMEDIATE_AUTO_REFRESH_PAUSE, C7069a.f16126e);
            this.apX.stopAutoRefresh();
            this.apX.setListener(this);
            return;
        }
        if (MaxAdFormat.INTERSTITIAL == this.apU.getFormat()) {
            MaxInterstitialAd maxInterstitialAd = new MaxInterstitialAd(m7782mQ, this.sdk.getWrappingSdk(), this);
            this.apY = maxInterstitialAd;
            maxInterstitialAd.setExtraParameter(AppLovinSdkExtraParameterKey.DISABLE_AUTO_RETRIES, C7069a.f16126e);
            this.apY.setListener(this);
            return;
        }
        if (MaxAdFormat.APP_OPEN == this.apU.getFormat()) {
            MaxAppOpenAd maxAppOpenAd = new MaxAppOpenAd(m7782mQ, this.sdk.getWrappingSdk());
            this.apZ = maxAppOpenAd;
            maxAppOpenAd.setExtraParameter(AppLovinSdkExtraParameterKey.DISABLE_AUTO_RETRIES, C7069a.f16126e);
            this.apZ.setListener(this);
            return;
        }
        if (MaxAdFormat.REWARDED_INTERSTITIAL == this.apU.getFormat()) {
            MaxRewardedInterstitialAd maxRewardedInterstitialAd = new MaxRewardedInterstitialAd(m7782mQ, this.sdk.getWrappingSdk(), this);
            this.aqa = maxRewardedInterstitialAd;
            maxRewardedInterstitialAd.setExtraParameter(AppLovinSdkExtraParameterKey.DISABLE_AUTO_RETRIES, C7069a.f16126e);
            this.aqa.setListener(this);
            return;
        }
        if (MaxAdFormat.REWARDED == this.apU.getFormat()) {
            MaxRewardedAd maxRewardedAd = MaxRewardedAd.getInstance(m7782mQ, this.sdk.getWrappingSdk(), this);
            this.aqb = maxRewardedAd;
            maxRewardedAd.setExtraParameter(AppLovinSdkExtraParameterKey.DISABLE_AUTO_RETRIES, C7069a.f16126e);
            this.aqb.setListener(this);
            return;
        }
        if (MaxAdFormat.NATIVE == this.apU.getFormat()) {
            MaxNativeAdLoader maxNativeAdLoader = new MaxNativeAdLoader(m7782mQ, this.sdk.getWrappingSdk(), this);
            this.aqc = maxNativeAdLoader;
            maxNativeAdLoader.setExtraParameter(AppLovinSdkExtraParameterKey.DISABLE_AUTO_RETRIES, C7069a.f16126e);
            this.aqc.setNativeAdListener(new MaxNativeAdListener() { // from class: com.applovin.impl.mediation.debugger.ui.a.a.1
                @Override // com.applovin.mediation.nativeAds.MaxNativeAdListener
                public void onNativeAdLoaded(MaxNativeAdView maxNativeAdView, MaxAd maxAd) {
                    if (ActivityC1607a.this.aqd != null) {
                        ActivityC1607a.this.aqc.destroy(ActivityC1607a.this.aqd);
                    }
                    ActivityC1607a.this.aqd = maxAd;
                    if (maxNativeAdView != null) {
                        ActivityC1607a.this.nativeAdView = maxNativeAdView;
                    } else {
                        ActivityC1607a activityC1607a = ActivityC1607a.this;
                        C1760n unused = ActivityC1607a.this.sdk;
                        activityC1607a.nativeAdView = new MaxNativeAdView(MaxNativeAdView.MEDIUM_TEMPLATE_1, C1760n.getApplicationContext());
                        ActivityC1607a.this.aqc.render(ActivityC1607a.this.nativeAdView, maxAd);
                    }
                    ActivityC1607a.this.onAdLoaded(maxAd);
                }

                @Override // com.applovin.mediation.nativeAds.MaxNativeAdListener
                public void onNativeAdLoadFailed(String str, MaxError maxError) {
                    ActivityC1607a.this.onAdLoadFailed(str, maxError);
                }

                @Override // com.applovin.mediation.nativeAds.MaxNativeAdListener
                public void onNativeAdClicked(MaxAd maxAd) {
                    ActivityC1607a.this.onAdClicked(maxAd);
                }
            });
            this.aqc.setRevenueListener(this);
        }
    }

    @Override // com.applovin.impl.mediation.debugger.p088ui.testmode.AdControlButton.InterfaceC1629a
    public void onClick(AdControlButton adControlButton) {
        if (this.sdk.m9133CE().isEnabled()) {
            AbstractC1812u.m9920a("Not Supported", "Ad loads are not supported while Test Mode is enabled. Please restart the app.", this);
            return;
        }
        if (this.apW.m7896vV() != this.apU.m7784uG()) {
            AbstractC1812u.m9920a("Not Supported", "You cannot load an ad from this waterfall because it does not target the current device. To load an ad, please select the targeted waterfall.", this);
            return;
        }
        MaxAdFormat format = this.apU.getFormat();
        if (AdControlButton.EnumC1630b.LOAD == adControlButton.getControlState()) {
            adControlButton.setControlState(AdControlButton.EnumC1630b.LOADING);
            C1589a c1589a = this.aqj;
            if (c1589a != null) {
                c1589a.loadAd();
                return;
            } else {
                m7882b(format);
                return;
            }
        }
        if (AdControlButton.EnumC1630b.SHOW == adControlButton.getControlState()) {
            if (!format.isAdViewAd() && format != MaxAdFormat.NATIVE) {
                adControlButton.setControlState(AdControlButton.EnumC1630b.LOAD);
            }
            m7884c(format);
        }
    }

    /* renamed from: b */
    private void m7882b(MaxAdFormat maxAdFormat) {
        if (this.apV != null) {
            this.sdk.m9133CE().m8088C(this.apV.m7799uR().m7795uO());
        }
        if (maxAdFormat.isAdViewAd()) {
            this.apX.setPlacement("[Mediation Debugger Live Ad]");
            this.apX.loadAd();
            return;
        }
        if (MaxAdFormat.INTERSTITIAL == this.apU.getFormat()) {
            this.apY.loadAd();
            return;
        }
        if (MaxAdFormat.APP_OPEN == this.apU.getFormat()) {
            this.apZ.loadAd();
            return;
        }
        if (MaxAdFormat.REWARDED_INTERSTITIAL == this.apU.getFormat()) {
            this.aqa.loadAd();
            return;
        }
        if (MaxAdFormat.REWARDED == this.apU.getFormat()) {
            this.aqb.loadAd();
        } else if (MaxAdFormat.NATIVE == this.apU.getFormat()) {
            this.aqc.setPlacement("[Mediation Debugger Live Ad]");
            this.aqc.loadAd();
        } else {
            AbstractC1812u.m9964e("Live ads currently unavailable for ad format", this);
        }
    }

    /* renamed from: c */
    private void m7884c(MaxAdFormat maxAdFormat) {
        if (maxAdFormat.isAdViewAd()) {
            m7877a(this.apX, maxAdFormat.getSize());
            return;
        }
        if (MaxAdFormat.INTERSTITIAL == this.apU.getFormat()) {
            this.apY.showAd("[Mediation Debugger Live Ad]");
            return;
        }
        if (MaxAdFormat.APP_OPEN == this.apU.getFormat()) {
            this.apZ.showAd("[Mediation Debugger Live Ad]");
            return;
        }
        if (MaxAdFormat.REWARDED_INTERSTITIAL == this.apU.getFormat()) {
            this.aqa.showAd("[Mediation Debugger Live Ad]");
        } else if (MaxAdFormat.REWARDED == this.apU.getFormat()) {
            this.aqb.showAd("[Mediation Debugger Live Ad]");
        } else if (MaxAdFormat.NATIVE == this.apU.getFormat()) {
            m7877a(this.nativeAdView, MaxAdFormat.MREC.getSize());
        }
    }

    /* renamed from: a */
    private void m7877a(ViewGroup viewGroup, AppLovinSdkUtils.Size size) {
        if (this.aqe != null) {
            return;
        }
        DialogC1611e dialogC1611e = new DialogC1611e(viewGroup, size, this);
        this.aqe = dialogC1611e;
        dialogC1611e.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.applovin.impl.mediation.debugger.ui.a.a$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                ActivityC1607a.this.m7881b(dialogInterface);
            }
        });
        this.aqe.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m7881b(DialogInterface dialogInterface) {
        this.aqe = null;
    }

    @Override // com.applovin.mediation.MaxAdListener
    public void onAdLoaded(MaxAd maxAd) {
        this.aqi.setText(maxAd.getNetworkName() + " ad loaded");
        this.aqh.setControlState(AdControlButton.EnumC1630b.SHOW);
        if (maxAd.getFormat().isAdViewAd()) {
            m7877a(this.apX, maxAd.getFormat().getSize());
        } else if (MaxAdFormat.NATIVE == this.apU.getFormat()) {
            m7877a(this.nativeAdView, MaxAdFormat.MREC.getSize());
        }
    }

    @Override // com.applovin.mediation.MaxAdListener
    public void onAdLoadFailed(String str, MaxError maxError) {
        this.aqh.setControlState(AdControlButton.EnumC1630b.LOAD);
        this.aqi.setText("");
        if (204 == maxError.getCode()) {
            AbstractC1812u.m9920a("No Fill", "No fills often happen in live environments. Please make sure to use the Mediation Debugger test mode before you go live.", this);
            return;
        }
        AbstractC1812u.m9920a("", "Failed to load with error code: " + maxError.getCode(), this);
    }

    @Override // com.applovin.mediation.MaxAdListener
    public void onAdDisplayFailed(MaxAd maxAd, MaxError maxError) {
        this.aqh.setControlState(AdControlButton.EnumC1630b.LOAD);
        this.aqi.setText("");
        AbstractC1812u.m9920a("Failed to display " + maxAd.getFormat().getDisplayName(), "MAX Error\nCode: " + maxError.getCode() + "\nMessage: " + maxError.getMessage() + "\n\n" + maxAd.getNetworkName() + " Display Error\nCode: " + maxError.getMediatedNetworkErrorCode() + "\nMessage: " + maxError.getMediatedNetworkErrorMessage(), this);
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
    public void onAdDisplayed(MaxAd maxAd) {
        AbstractC1812u.m9918a("onAdDisplayed", maxAd, this);
    }

    @Override // com.applovin.mediation.MaxAdListener
    public void onAdHidden(MaxAd maxAd) {
        AbstractC1812u.m9918a("onAdHidden", maxAd, this);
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
        if (maxAdFormat.isAdViewAd()) {
            this.apX.setLocalExtraParameter(ApsConstants.AMAZON_SUCCESS_RESPONSE, dTBAdResponse);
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
        m7882b(maxAdFormat);
    }

    @Override // com.applovin.impl.mediation.debugger.p082a.C1589a.a
    public void onAdLoadFailed(AdError adError, MaxAdFormat maxAdFormat) {
        if (maxAdFormat.isAdViewAd()) {
            this.apX.setLocalExtraParameter(ApsConstants.AMAZON_ERROR_RESPONSE, adError);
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
        m7882b(maxAdFormat);
    }

    /* renamed from: vU */
    private String m7887vU() {
        return this.sdk.m9133CE().isEnabled() ? "Not supported while Test Mode is enabled" : this.apW.m7896vV() != this.apU.m7784uG() ? "This waterfall is not targeted for the current device" : "Tap to load an ad";
    }
}
