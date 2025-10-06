package com.applovin.impl.sdk.nativeAd;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import com.applovin.impl.adview.AppLovinTouchToClickListener;
import com.applovin.impl.adview.C1498d;
import com.applovin.impl.p075b.C1521a;
import com.applovin.impl.sdk.AppLovinAdBase;
import com.applovin.impl.sdk.C1689ad;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.array.ArrayService;
import com.applovin.impl.sdk.network.C1783i;
import com.applovin.impl.sdk.p100a.C1683e;
import com.applovin.impl.sdk.p103c.C1709b;
import com.applovin.impl.sdk.p104d.C1714a;
import com.applovin.impl.sdk.utils.AbstractC1812u;
import com.applovin.impl.sdk.utils.C1799h;
import com.applovin.impl.sdk.utils.C1804m;
import com.applovin.impl.sdk.utils.C1810s;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinSdkUtils;
import com.iab.omid.library.applovin.adsession.VerificationScriptResource;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class AppLovinNativeAdImpl extends AppLovinAdBase implements View.OnClickListener, AppLovinTouchToClickListener.OnClickListener, AppLovinNativeAd {
    private static final String AD_RESPONSE_TYPE_APPLOVIN = "applovin";
    private static final String AD_RESPONSE_TYPE_ORTB = "ortb";
    private static final String AD_RESPONSE_TYPE_UNDEFINED = "undefined";
    private static final String DEFAULT_APPLOVIN_PRIVACY_URL = "https://www.applovin.com/privacy/";
    private static final float MINIMUM_STARS_TO_RENDER = 3.0f;
    private static final String TAG = "AppLovinNativeAd";
    private static final int VIEWABLE_MRC100_PERCENTAGE = 100;
    private static final int VIEWABLE_MRC50_PERCENTAGE = 50;
    private static final int VIEWABLE_MRC_REQUIRED_SECONDS = 1;
    private static final int VIEWABLE_VIDEO_MRC_REQUIRED_SECONDS = 2;
    private final C1683e adEventTracker;
    private final String advertiser;
    private final String body;
    private final String callToAction;
    private final Uri clickDestinationBackupUri;
    private final Uri clickDestinationUri;
    private final List<String> clickTrackingUrls;
    private AppLovinNativeAdEventListener eventListener;
    private Uri iconUri;
    private final List<C1783i> impressionRequests;
    private final AtomicBoolean impressionTracked;
    private final List<String> jsTrackers;
    private Uri mainImageUri;
    private AppLovinMediaView mediaView;
    private ViewGroup nativeAdView;
    private final ViewOnAttachStateChangeListenerC1762a onAttachStateChangeHandler;
    private AppLovinOptionsView optionsView;
    private Uri privacyDestinationUri;
    private Uri privacyIconUri;
    private final List<View> registeredViews;
    private final Double starRating;
    private final String tag;
    private final String title;
    private final C1521a vastAd;
    private View videoView;
    private final C1763b viewableMRC100Callback;
    private C1689ad viewableMRC100Tracker;
    private final C1763b viewableMRC50Callback;
    private C1689ad viewableMRC50Tracker;
    private C1763b viewableVideoMRC50Callback;
    private C1689ad viewableVideoMRC50Tracker;

    public boolean shouldInjectOpenMeasurementScriptDuringCaching() {
        return false;
    }

    public C1521a getVastAd() {
        return this.vastAd;
    }

    public void setEventListener(AppLovinNativeAdEventListener appLovinNativeAdEventListener) {
        this.eventListener = appLovinNativeAdEventListener;
    }

    public void setIconUri(Uri uri) {
        this.iconUri = uri;
    }

    public Uri getMainImageUri() {
        return this.mainImageUri;
    }

    public void setMainImageUri(Uri uri) {
        this.mainImageUri = uri;
    }

    public Uri getPrivacyIconUri() {
        return this.privacyIconUri;
    }

    public void setPrivacyIconUri(Uri uri) {
        this.privacyIconUri = uri;
    }

    public Uri getPrivacyDestinationUri() {
        return this.privacyDestinationUri;
    }

    public void setVideoView(View view) {
        this.videoView = view;
    }

    private AppLovinNativeAdImpl(Builder builder) {
        super(builder.adObject, builder.fullResponse, builder.sdk);
        this.impressionTracked = new AtomicBoolean();
        this.registeredViews = new ArrayList();
        this.onAttachStateChangeHandler = new ViewOnAttachStateChangeListenerC1762a(this);
        this.adEventTracker = new C1683e(this);
        this.title = builder.title;
        this.advertiser = builder.advertiser;
        this.body = builder.body;
        this.callToAction = builder.callToAction;
        this.iconUri = builder.iconUri;
        this.mainImageUri = builder.mainImageUri;
        this.privacyIconUri = builder.privacyIconUri;
        C1521a c1521a = builder.vastAd;
        this.vastAd = c1521a;
        this.clickDestinationUri = builder.clickDestinationUri;
        this.clickDestinationBackupUri = builder.clickDestinationBackupUri;
        this.clickTrackingUrls = builder.clickTrackingUrls;
        this.jsTrackers = builder.jsTrackers;
        this.impressionRequests = builder.impressionRequests;
        Double d2 = builder.starRating;
        this.starRating = (d2 == null || d2.doubleValue() < 3.0d) ? null : d2;
        if (builder.privacyDestinationUri == null) {
            if (!isDspAd() || getSdk().m9133CE().isEnabled()) {
                this.privacyDestinationUri = Uri.parse(DEFAULT_APPLOVIN_PRIVACY_URL);
            }
        } else {
            this.privacyDestinationUri = builder.privacyDestinationUri;
        }
        this.viewableMRC50Callback = new C1763b(builder.viewableMRC50Requests);
        this.viewableMRC100Callback = new C1763b(builder.viewableMRC100Requests);
        if (c1521a != null && c1521a.hasVideoUrl()) {
            this.viewableVideoMRC50Callback = new C1763b(builder.viewableVideo50Requests);
        }
        this.tag = "AppLovinNativeAd:" + getAdIdNumber();
    }

    @Override // com.applovin.impl.sdk.nativeAd.AppLovinNativeAd
    public void registerViewsForInteraction(List<View> list, ViewGroup viewGroup) {
        this.nativeAdView = viewGroup;
        if (C1799h.m9650KW() && this.nativeAdView.isAttachedToWindow()) {
            maybeHandleOnAttachedToWindow(this.nativeAdView);
        } else if (!C1799h.m9650KW() && this.nativeAdView.getParent() != null) {
            maybeHandleOnAttachedToWindow(this.nativeAdView);
        } else {
            this.nativeAdView.addOnAttachStateChangeListener(this.onAttachStateChangeHandler);
        }
        this.sdk.m9105BN();
        if (C1820x.m10022Fn()) {
            this.sdk.m9105BN().m10033f(this.tag, "Registered ad view for impressions: " + this.nativeAdView);
        }
        if (this.clickDestinationUri == null && this.clickDestinationBackupUri == null) {
            this.sdk.m9105BN();
            if (C1820x.m10022Fn()) {
                this.sdk.m9105BN().m10033f(this.tag, "Skipping click registration - no click URLs provided");
                return;
            }
            return;
        }
        for (View view : list) {
            if (view.hasOnClickListeners()) {
                this.sdk.m9105BN();
                if (C1820x.m10022Fn()) {
                    this.sdk.m9105BN().m10035h(this.tag, "View has an onClickListener already - " + view);
                }
            }
            if (!view.isClickable()) {
                this.sdk.m9105BN();
                if (C1820x.m10022Fn()) {
                    this.sdk.m9105BN().m10035h(this.tag, "View is not clickable - " + view);
                }
            }
            if (!view.isEnabled()) {
                this.sdk.m9105BN();
                if (C1820x.m10022Fn()) {
                    this.sdk.m9105BN().m10036i(this.tag, "View is not enabled - " + view);
                }
            }
            if (view instanceof Button) {
                this.sdk.m9105BN();
                if (C1820x.m10022Fn()) {
                    this.sdk.m9105BN().m10033f(this.tag, "Registering click for button: " + view);
                }
            } else {
                this.sdk.m9105BN();
                if (C1820x.m10022Fn()) {
                    this.sdk.m9105BN().m10033f(this.tag, "Registering click for view: " + view);
                }
            }
            if (((Boolean) this.sdk.m9165a(C1709b.aNB)).booleanValue()) {
                view.setOnTouchListener(new AppLovinTouchToClickListener(this.sdk, C1709b.aLp, viewGroup.getContext(), this));
            } else {
                view.setOnClickListener(this);
            }
            this.registeredViews.add(view);
        }
        this.sdk.m9105BN();
        if (C1820x.m10022Fn()) {
            this.sdk.m9105BN().m10033f(this.tag, "Registered views: " + this.registeredViews);
        }
    }

    @Override // com.applovin.impl.sdk.nativeAd.AppLovinNativeAd
    public void unregisterViewsForInteraction() {
        for (View view : this.registeredViews) {
            view.setOnTouchListener(null);
            view.setOnClickListener(null);
        }
        this.sdk.m9105BN();
        if (C1820x.m10022Fn()) {
            this.sdk.m9105BN().m10033f(this.tag, "Unregistered views: " + this.registeredViews);
        }
        this.registeredViews.clear();
        C1689ad c1689ad = this.viewableMRC50Tracker;
        if (c1689ad != null) {
            c1689ad.m8503Fw();
        }
        C1689ad c1689ad2 = this.viewableMRC100Tracker;
        if (c1689ad2 != null) {
            c1689ad2.m8503Fw();
        }
        C1689ad c1689ad3 = this.viewableVideoMRC50Tracker;
        if (c1689ad3 != null) {
            c1689ad3.m8503Fw();
        }
        ViewGroup viewGroup = this.nativeAdView;
        if (viewGroup != null) {
            viewGroup.removeOnAttachStateChangeListener(this.onAttachStateChangeHandler);
            this.nativeAdView = null;
        }
        AppLovinMediaView appLovinMediaView = this.mediaView;
        if (appLovinMediaView != null) {
            appLovinMediaView.destroy();
        }
        AppLovinOptionsView appLovinOptionsView = this.optionsView;
        if (appLovinOptionsView != null) {
            appLovinOptionsView.destroy();
        }
    }

    @Override // com.applovin.impl.sdk.nativeAd.AppLovinNativeAd
    public void destroy() {
        unregisterViewsForInteraction();
        this.eventListener = null;
        this.adEventTracker.m8433IM();
    }

    public void setUpNativeAdViewComponents() {
        C1521a c1521a = this.vastAd;
        if (c1521a != null && c1521a.hasVideoUrl()) {
            try {
                C1760n c1760n = this.sdk;
                C1760n c1760n2 = this.sdk;
                this.mediaView = new AppLovinVastMediaView(this, c1760n, C1760n.getApplicationContext());
            } catch (Throwable th) {
                this.sdk.m9105BN();
                if (C1820x.m10022Fn()) {
                    this.sdk.m9105BN().m10031b(this.tag, "Failed to create ExoPlayer VAST media view. Falling back to static image for media view.", th);
                }
                this.sdk.m9156Cs().m9562d(TAG, "createExoPlayerVASTMediaView", th);
                C1760n c1760n3 = this.sdk;
                C1760n c1760n4 = this.sdk;
                this.mediaView = new AppLovinMediaView(this, c1760n3, C1760n.getApplicationContext());
            }
        } else {
            C1760n c1760n5 = this.sdk;
            C1760n c1760n6 = this.sdk;
            this.mediaView = new AppLovinMediaView(this, c1760n5, C1760n.getApplicationContext());
        }
        if (this.privacyDestinationUri != null) {
            C1760n c1760n7 = this.sdk;
            C1760n c1760n8 = this.sdk;
            this.optionsView = new AppLovinOptionsView(this, c1760n7, C1760n.getApplicationContext());
        } else {
            this.sdk.m9105BN();
            if (C1820x.m10022Fn()) {
                this.sdk.m9105BN().m10033f(this.tag, "Privacy icon will not render because no native ad privacy URL is provided.");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void maybeHandleOnAttachedToWindow(View view) {
        if (this.impressionTracked.compareAndSet(false, true)) {
            C1689ad c1689ad = new C1689ad(this.nativeAdView, this.sdk, this.viewableMRC50Callback);
            this.viewableMRC50Tracker = c1689ad;
            c1689ad.m8504a(0, 50.0f, 50.0f, TimeUnit.SECONDS.toMillis(1L), this.nativeAdView);
            C1689ad c1689ad2 = new C1689ad(this.nativeAdView, this.sdk, this.viewableMRC100Callback);
            this.viewableMRC100Tracker = c1689ad2;
            c1689ad2.m8504a(0, 100.0f, 100.0f, TimeUnit.SECONDS.toMillis(1L), this.nativeAdView);
            C1521a c1521a = this.vastAd;
            if (c1521a != null && c1521a.hasVideoUrl()) {
                C1689ad c1689ad3 = new C1689ad(this.nativeAdView, this.sdk, this.viewableVideoMRC50Callback);
                this.viewableVideoMRC50Tracker = c1689ad3;
                c1689ad3.m8504a(0, 50.0f, 50.0f, TimeUnit.SECONDS.toMillis(2L), this.videoView);
            }
            List<String> list = this.jsTrackers;
            if (list != null && list.size() > 0) {
                if (((Boolean) this.sdk.m9165a(C1709b.aQL)).booleanValue()) {
                    Iterator<String> it = this.jsTrackers.iterator();
                    while (it.hasNext()) {
                        this.sdk.m9144Cg().m8647cM(it.next());
                    }
                } else {
                    String str = this.jsTrackers.get(0);
                    if (StringUtils.isValidString(str)) {
                        final C1498d c1498d = new C1498d(null, this.sdk, view.getContext());
                        c1498d.loadData(str, "text/html", C7963C.UTF8_NAME);
                        AppLovinSdkUtils.runOnUiThreadDelayed(new Runnable() { // from class: com.applovin.impl.sdk.nativeAd.AppLovinNativeAdImpl$$ExternalSyntheticLambda0
                            @Override // java.lang.Runnable
                            public final void run() {
                                C1498d.this.stopLoading();
                            }
                        }, TimeUnit.SECONDS.toMillis(5L));
                    }
                }
            }
            Iterator<C1783i> it2 = this.impressionRequests.iterator();
            while (it2.hasNext()) {
                this.sdk.m9157Ct().dispatchPostbackRequest(it2.next(), null);
            }
            this.adEventTracker.m8440x(view);
            this.adEventTracker.m8432IL();
            if (this.sdk.m9113BW() != null) {
                this.sdk.m9113BW().m8487I(getPrivacySandboxImpressionAttributionUrls());
            }
        }
    }

    private List<String> getPrivacySandboxImpressionAttributionUrls() {
        return getStringListFromAdObject("privacy_sandbox_impression_attribution_urls", Collections.emptyList());
    }

    private List<C1714a> getDirectClickTrackingPostbacks() {
        List<C1714a> m9907a;
        synchronized (this.adObjectLock) {
            m9907a = AbstractC1812u.m9907a("click_tracking_urls", this.adObject, getClCode(), getStringFromAdObject("click_tracking_url", null), this.sdk);
        }
        return m9907a;
    }

    private List<String> getPrivacySandboxClickAttributionUrls() {
        return getStringListFromAdObject("privacy_sandbox_click_attribution_urls", Collections.emptyList());
    }

    private boolean isDspAd() {
        return AD_RESPONSE_TYPE_ORTB.equalsIgnoreCase(getType());
    }

    public String getType() {
        return getStringFromAdObject("type", "undefined");
    }

    @Override // com.applovin.impl.sdk.AppLovinAdBase, com.applovin.sdk.AppLovinAd
    public long getAdIdNumber() {
        return getLongFromAdObject("ad_id", -1L);
    }

    @Override // com.applovin.impl.sdk.nativeAd.AppLovinNativeAd
    public String getTitle() {
        return this.title;
    }

    @Override // com.applovin.impl.sdk.nativeAd.AppLovinNativeAd
    public String getAdvertiser() {
        return this.advertiser;
    }

    @Override // com.applovin.impl.sdk.nativeAd.AppLovinNativeAd
    public String getBody() {
        return this.body;
    }

    @Override // com.applovin.impl.sdk.nativeAd.AppLovinNativeAd
    public String getCallToAction() {
        return this.callToAction;
    }

    @Override // com.applovin.impl.sdk.nativeAd.AppLovinNativeAd
    public Double getStarRating() {
        return this.starRating;
    }

    @Override // com.applovin.impl.sdk.nativeAd.AppLovinNativeAd
    public Uri getIconUri() {
        return this.iconUri;
    }

    @Override // com.applovin.impl.sdk.nativeAd.AppLovinNativeAd
    public AppLovinMediaView getMediaView() {
        return this.mediaView;
    }

    @Override // com.applovin.impl.sdk.nativeAd.AppLovinNativeAd
    public AppLovinOptionsView getOptionsView() {
        return this.optionsView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.sdk.m9105BN();
        if (C1820x.m10022Fn()) {
            this.sdk.m9105BN().m10033f(this.tag, "Handle view clicked");
        }
        this.sdk.m9096BD().maybeSubmitPersistentPostbacks(getDirectClickTrackingPostbacks());
        handleNativeAdClick(this.clickDestinationUri, this.clickDestinationBackupUri, view.getContext());
    }

    @Override // com.applovin.impl.adview.AppLovinTouchToClickListener.OnClickListener
    public void onClick(View view, MotionEvent motionEvent) {
        this.sdk.m9105BN();
        if (C1820x.m10022Fn()) {
            this.sdk.m9105BN().m10033f(this.tag, "Handle view clicked");
        }
        this.sdk.m9096BD().maybeSubmitPersistentPostbacks(getDirectClickTrackingPostbacks());
        handleNativeAdClick(this.clickDestinationUri, this.clickDestinationBackupUri, motionEvent, view.getContext());
    }

    protected void handleNativeAdClick(Uri uri, Uri uri2, MotionEvent motionEvent, Context context) {
        if (this.sdk.m9113BW() != null) {
            this.sdk.m9113BW().m8488a(getPrivacySandboxClickAttributionUrls(), motionEvent);
        }
        handleNativeAdClick(uri, uri2, context);
    }

    private void handleNativeAdClick(final Uri uri, final Uri uri2, final Context context) {
        Iterator<String> it = this.clickTrackingUrls.iterator();
        while (it.hasNext()) {
            this.sdk.m9157Ct().dispatchPostbackAsync(it.next(), null);
        }
        C1804m.m9710a(this.eventListener, this);
        if (isDirectDownloadEnabled()) {
            this.sdk.m9155Cr().startDirectInstallOrDownloadProcess(this, null, new ArrayService.DirectDownloadListener() { // from class: com.applovin.impl.sdk.nativeAd.AppLovinNativeAdImpl.1
                @Override // com.applovin.impl.sdk.array.ArrayService.DirectDownloadListener
                public void onAppDetailsDismissed() {
                }

                @Override // com.applovin.impl.sdk.array.ArrayService.DirectDownloadListener
                public void onAppDetailsDisplayed() {
                }

                @Override // com.applovin.impl.sdk.array.ArrayService.DirectDownloadListener
                public void onFailure() {
                    AppLovinNativeAdImpl.this.launchUri(uri, uri2, context);
                }
            });
        } else {
            launchUri(uri, uri2, context);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void launchUri(Uri uri, Uri uri2, Context context) {
        if (C1810s.m9858a(uri, context, this.sdk)) {
            this.sdk.m9105BN();
            if (C1820x.m10022Fn()) {
                this.sdk.m9105BN().m10033f(this.tag, "Opening URL: " + uri);
                return;
            }
            return;
        }
        if (C1810s.m9858a(uri2, context, this.sdk)) {
            this.sdk.m9105BN();
            if (C1820x.m10022Fn()) {
                this.sdk.m9105BN().m10033f(this.tag, "Opening backup URL: " + uri2);
            }
        }
    }

    public String getCachePrefix() {
        return getStringFromAdObject("cache_prefix", null);
    }

    public C1683e getAdEventTracker() {
        return this.adEventTracker;
    }

    @Override // com.applovin.impl.sdk.p100a.InterfaceC1679a
    public boolean isOpenMeasurementEnabled() {
        return getBooleanFromAdObject("omsdk_enabled", false);
    }

    @Override // com.applovin.impl.sdk.p100a.InterfaceC1679a
    public String getOpenMeasurementContentUrl() {
        return getStringFromAdObject("omid_content_url", null);
    }

    @Override // com.applovin.impl.sdk.p100a.InterfaceC1679a
    public String getOpenMeasurementCustomReferenceData() {
        return getStringFromAdObject("omid_custom_ref_data", "");
    }

    @Override // com.applovin.impl.sdk.p100a.InterfaceC1679a
    public List<VerificationScriptResource> getOpenMeasurementVerificationScriptResources() {
        ArrayList arrayList = new ArrayList();
        synchronized (this.adObjectLock) {
            JSONArray jSONArray = JsonUtils.getJSONArray(this.adObject, "omid_verification_script_resources", null);
            if (jSONArray != null) {
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    JSONObject jSONObject = JsonUtils.getJSONObject(jSONArray, i2, (JSONObject) null);
                    try {
                        URL url = new URL(JsonUtils.getString(jSONObject, "url", null));
                        String string = JsonUtils.getString(jSONObject, "vendor_key", null);
                        String string2 = JsonUtils.getString(jSONObject, "parameters", null);
                        if (StringUtils.isValidString(string) && StringUtils.isValidString(string2)) {
                            arrayList.add(VerificationScriptResource.createVerificationScriptResourceWithParameters(string, url, string2));
                        } else {
                            arrayList.add(VerificationScriptResource.createVerificationScriptResourceWithoutParameters(url));
                        }
                    } catch (Throwable th) {
                        this.sdk.m9105BN();
                        if (C1820x.m10022Fn()) {
                            this.sdk.m9105BN().m10032c(this.tag, "Failed to parse OMID verification script resource", th);
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    @Override // com.applovin.impl.sdk.array.ArrayDirectDownloadAd
    public boolean isDirectDownloadEnabled() {
        return StringUtils.isValidString(getDirectDownloadToken());
    }

    @Override // com.applovin.impl.sdk.array.ArrayDirectDownloadAd
    public String getDirectDownloadToken() {
        return getStringFromAdObject("ah_dd_token", null);
    }

    @Override // com.applovin.impl.sdk.array.ArrayDirectDownloadAd
    public Bundle getDirectDownloadParameters() {
        return JsonUtils.toBundle(getJsonObjectFromAdObject("ah_parameters", null));
    }

    /* renamed from: com.applovin.impl.sdk.nativeAd.AppLovinNativeAdImpl$b */
    private class C1763b implements C1689ad.a {
        private final List<C1783i> aHf;

        public C1763b(List<C1783i> list) {
            this.aHf = list;
        }

        protected boolean canEqual(Object obj) {
            return obj instanceof C1763b;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof C1763b)) {
                return false;
            }
            C1763b c1763b = (C1763b) obj;
            if (!c1763b.canEqual(this)) {
                return false;
            }
            List<C1783i> m9188HG = m9188HG();
            List<C1783i> m9188HG2 = c1763b.m9188HG();
            return m9188HG != null ? m9188HG.equals(m9188HG2) : m9188HG2 == null;
        }

        public int hashCode() {
            List<C1783i> m9188HG = m9188HG();
            return 59 + (m9188HG == null ? 43 : m9188HG.hashCode());
        }

        public String toString() {
            return "AppLovinNativeAdImpl.VisibilityCallback(requests=" + m9188HG() + ")";
        }

        /* renamed from: HG */
        public List<C1783i> m9188HG() {
            return this.aHf;
        }

        @Override // com.applovin.impl.sdk.C1689ad.a
        public void onLogVisibilityImpression() {
            Iterator<C1783i> it = this.aHf.iterator();
            while (it.hasNext()) {
                AppLovinNativeAdImpl.this.sdk.m9157Ct().dispatchPostbackRequest(it.next(), null);
            }
        }
    }

    /* renamed from: com.applovin.impl.sdk.nativeAd.AppLovinNativeAdImpl$a */
    private static class ViewOnAttachStateChangeListenerC1762a implements View.OnAttachStateChangeListener {
        private final AppLovinNativeAdImpl aHe;

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }

        public ViewOnAttachStateChangeListenerC1762a(AppLovinNativeAdImpl appLovinNativeAdImpl) {
            this.aHe = appLovinNativeAdImpl;
        }

        protected boolean canEqual(Object obj) {
            return obj instanceof ViewOnAttachStateChangeListenerC1762a;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof ViewOnAttachStateChangeListenerC1762a)) {
                return false;
            }
            ViewOnAttachStateChangeListenerC1762a viewOnAttachStateChangeListenerC1762a = (ViewOnAttachStateChangeListenerC1762a) obj;
            if (!viewOnAttachStateChangeListenerC1762a.canEqual(this)) {
                return false;
            }
            AppLovinNativeAdImpl m9187HF = m9187HF();
            AppLovinNativeAdImpl m9187HF2 = viewOnAttachStateChangeListenerC1762a.m9187HF();
            return m9187HF != null ? m9187HF.equals(m9187HF2) : m9187HF2 == null;
        }

        public int hashCode() {
            AppLovinNativeAdImpl m9187HF = m9187HF();
            return 59 + (m9187HF == null ? 43 : m9187HF.hashCode());
        }

        public String toString() {
            return "AppLovinNativeAdImpl.OnAttachStateChangeHandler(ad=" + m9187HF() + ")";
        }

        /* renamed from: HF */
        public AppLovinNativeAdImpl m9187HF() {
            return this.aHe;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            this.aHe.maybeHandleOnAttachedToWindow(view);
        }
    }

    public String toString() {
        return "AppLovinNativeAd{adIdNumber=" + getAdIdNumber() + " - " + getTitle() + "}";
    }

    public static class Builder {
        private final JSONObject adObject;
        private String advertiser;
        private String body;
        private String callToAction;
        private Uri clickDestinationBackupUri;
        private Uri clickDestinationUri;
        private List<String> clickTrackingUrls;
        private final JSONObject fullResponse;
        private Uri iconUri;
        private List<C1783i> impressionRequests;
        private List<String> jsTrackers;
        private Uri mainImageUri;
        private Uri privacyDestinationUri;
        private Uri privacyIconUri;
        private final C1760n sdk;
        private Double starRating;
        private String title;
        private C1521a vastAd;
        private List<C1783i> viewableMRC100Requests;
        private List<C1783i> viewableMRC50Requests;
        private List<C1783i> viewableVideo50Requests;

        public Builder(JSONObject jSONObject, JSONObject jSONObject2, C1760n c1760n) {
            this.adObject = jSONObject;
            this.fullResponse = jSONObject2;
            this.sdk = c1760n;
        }

        public Builder setTitle(String str) {
            this.title = str;
            return this;
        }

        public Builder setAdvertiser(String str) {
            this.advertiser = str;
            return this;
        }

        public Builder setBody(String str) {
            this.body = str;
            return this;
        }

        public Builder setCallToAction(String str) {
            this.callToAction = str;
            return this;
        }

        public Builder setStarRating(Double d2) {
            this.starRating = d2;
            return this;
        }

        public Builder setIconUri(Uri uri) {
            this.iconUri = uri;
            return this;
        }

        public Builder setMainImageUri(Uri uri) {
            this.mainImageUri = uri;
            return this;
        }

        public Builder setPrivacyIconUri(Uri uri) {
            this.privacyIconUri = uri;
            return this;
        }

        public Builder setVastAd(C1521a c1521a) {
            this.vastAd = c1521a;
            return this;
        }

        public Builder setPrivacyDestinationUri(Uri uri) {
            this.privacyDestinationUri = uri;
            return this;
        }

        public Builder setClickDestinationUri(Uri uri) {
            this.clickDestinationUri = uri;
            return this;
        }

        public Builder setClickDestinationBackupUri(Uri uri) {
            this.clickDestinationBackupUri = uri;
            return this;
        }

        public Builder setClickTrackingUrls(List<String> list) {
            this.clickTrackingUrls = list;
            return this;
        }

        public Builder setJsTrackers(List<String> list) {
            this.jsTrackers = list;
            return this;
        }

        public Builder setImpressionRequests(List<C1783i> list) {
            this.impressionRequests = list;
            return this;
        }

        public Builder setViewableMRC50Requests(List<C1783i> list) {
            this.viewableMRC50Requests = list;
            return this;
        }

        public Builder setViewableMRC100Requests(List<C1783i> list) {
            this.viewableMRC100Requests = list;
            return this;
        }

        public Builder setViewableVideo50Requests(List<C1783i> list) {
            this.viewableVideo50Requests = list;
            return this;
        }

        public AppLovinNativeAdImpl build() {
            return new AppLovinNativeAdImpl(this);
        }
    }
}
