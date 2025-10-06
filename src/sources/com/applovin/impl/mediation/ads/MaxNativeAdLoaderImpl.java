package com.applovin.impl.mediation.ads;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.amazon.aps.shared.util.APSSharedUtil;
import com.applovin.impl.mediation.C1579d;
import com.applovin.impl.mediation.MaxErrorImpl;
import com.applovin.impl.mediation.ads.AbstractC1558a;
import com.applovin.impl.mediation.ads.MaxNativeAdLoaderImpl;
import com.applovin.impl.mediation.p077b.C1564d;
import com.applovin.impl.sdk.C1703b;
import com.applovin.impl.sdk.C1752f;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.p101ad.InterfaceC1696g;
import com.applovin.impl.sdk.p103c.C1708a;
import com.applovin.impl.sdk.p105e.C1724ab;
import com.applovin.impl.sdk.p105e.C1742q;
import com.applovin.impl.sdk.utils.AbstractC1812u;
import com.applovin.impl.sdk.utils.C1799h;
import com.applovin.impl.sdk.utils.C1804m;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.nativeAds.MaxNativeAd;
import com.applovin.mediation.nativeAds.MaxNativeAdListener;
import com.applovin.mediation.nativeAds.MaxNativeAdView;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes.dex */
public class MaxNativeAdLoaderImpl extends AbstractC1558a implements C1703b.a, C1752f.a {
    public static final String KEY_EXTRA_PARAMETER_AD_REQUEST_TYPE = "ad_request_type";
    private String amN;
    private String amS;
    private final Object amY;
    private final C1557a anE;
    private C1579d.a anF;
    private MaxNativeAdListener anG;
    private final Map<String, MaxNativeAdView> anH;
    private final Set<C1564d> anI;

    public MaxNativeAdLoaderImpl(String str, C1760n c1760n) {
        super(str, MaxAdFormat.NATIVE, "MaxNativeAdLoader", c1760n);
        this.anE = new C1557a();
        this.anF = C1579d.a.PUBLISHER_INITIATED;
        this.amY = new Object();
        this.anH = new HashMap();
        this.anI = new HashSet();
        c1760n.m9159Cv().m8970a(this);
        C1820x c1820x = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10033f(this.tag, "Created new MaxNativeAdLoader (" + this + ")");
        }
    }

    public void loadAd(MaxNativeAdView maxNativeAdView) {
        C1820x c1820x = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10033f(this.tag, "Loading native ad for '" + this.adUnitId + "' into '" + maxNativeAdView + "' and notifying " + this.anE + APSSharedUtil.TRUNCATE_SEPARATOR);
        }
        this.extraParameters.put("integration_type", maxNativeAdView != null ? "custom_ad_view" : "no_ad_view");
        String lowerCase = UUID.randomUUID().toString().toLowerCase(Locale.US);
        m7379a(lowerCase, maxNativeAdView);
        this.sdk.m9162Cy().loadAd(this.adUnitId, lowerCase, MaxAdFormat.NATIVE, this.anF, this.localExtraParameters, this.extraParameters, C1760n.getApplicationContext(), this.anE);
    }

    public boolean render(MaxNativeAdView maxNativeAdView, MaxAd maxAd) {
        if (!(maxAd instanceof C1564d)) {
            C1820x.m10024H(this.tag, "Failed to render native ad. `ad` needs to be of type `MediatedNativeAd` to render.");
            return false;
        }
        if (maxNativeAdView == null) {
            C1820x.m10024H(this.tag, "Failed to render native ad. `adView` to render cannot be null.");
            return false;
        }
        C1564d c1564d = (C1564d) maxAd;
        MaxNativeAd nativeAd = c1564d.getNativeAd();
        if (nativeAd == null) {
            C1820x c1820x = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10036i(this.tag, "Failed to render native ad. Could not retrieve MaxNativeAd. The ad may have already been destroyed.");
            }
            return false;
        }
        if (nativeAd.isExpired() && !((Boolean) this.sdk.m9165a(C1708a.aJJ)).booleanValue()) {
            C1820x.m10024H(this.tag, "Cancelled rendering for expired native ad. Check if an ad is expired before displaying using `MaxAd.getNativeAd().isExpired()`");
            return false;
        }
        m7378a(maxNativeAdView, c1564d, nativeAd);
        m7381b(maxNativeAdView);
        return true;
    }

    public void registerClickableViews(final List<View> list, final ViewGroup viewGroup, MaxAd maxAd) {
        C1564d c1564d = (C1564d) maxAd;
        final MaxNativeAd nativeAd = c1564d.getNativeAd();
        if (nativeAd == null) {
            C1820x c1820x = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10036i(this.tag, "Failed to register native ad. Could not retrieve MaxNativeAd. The ad may have already been destroyed.");
                return;
            }
            return;
        }
        c1564d.m7453c(viewGroup);
        this.sdk.m9152Co().m6732V(c1564d);
        m7389g(c1564d);
        nativeAd.setClickableViews(list);
        nativeAd.setAdViewTracker(new C1559b(c1564d, viewGroup, this.anE, this.sdk));
        Runnable runnable = new Runnable() { // from class: com.applovin.impl.mediation.ads.MaxNativeAdLoaderImpl.1
            @Override // java.lang.Runnable
            public void run() {
                if (nativeAd.prepareForInteraction(list, viewGroup)) {
                    return;
                }
                C1820x.m10024H(MaxNativeAdLoaderImpl.this.tag, "Failed to prepare native ad for interaction...");
            }
        };
        if (nativeAd.shouldPrepareViewForInteractionOnMainThread()) {
            AppLovinSdkUtils.runOnUiThread(runnable);
        } else {
            this.sdk.m9106BO().m8929a(new C1724ab(this.sdk, "renderMaxNativeAd", runnable), C1742q.b.MEDIATION_MAIN);
        }
    }

    public void handleNativeAdViewRendered(MaxAd maxAd) {
        MaxNativeAd nativeAd = ((C1564d) maxAd).getNativeAd();
        if (nativeAd == null) {
            C1820x c1820x = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10036i(this.tag, "Failed to handle native ad rendered. Could not retrieve MaxNativeAd. The ad may have already been destroyed.");
                return;
            }
            return;
        }
        C1559b adViewTracker = nativeAd.getAdViewTracker();
        if (adViewTracker == null) {
            C1820x c1820x2 = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10036i(this.tag, "Failed to handle native ad rendered. Could not retrieve tracker. Ad might not have been registered via MaxNativeAdLoader.a(...).");
                return;
            }
            return;
        }
        adViewTracker.m7391uy();
    }

    public void setNativeAdListener(MaxNativeAdListener maxNativeAdListener) {
        C1820x c1820x = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10033f(this.tag, "Setting native ad listener: " + maxNativeAdListener);
        }
        this.anG = maxNativeAdListener;
    }

    public void setPlacement(String str) {
        this.amN = str;
    }

    public String getPlacement() {
        return this.amN;
    }

    public void setCustomData(String str) {
        AbstractC1812u.m9888N(str, this.tag);
        this.amS = str;
    }

    @Override // com.applovin.impl.mediation.ads.AbstractC1558a
    public void destroy() {
        this.anG = null;
        this.sdk.m9159Cv().m8971b(this);
        synchronized (this.amY) {
            this.anH.clear();
            this.anI.clear();
        }
        super.destroy();
    }

    public void destroy(MaxAd maxAd) {
        C1559b adViewTracker;
        if (maxAd instanceof C1564d) {
            C1564d c1564d = (C1564d) maxAd;
            if (c1564d.m7454ur()) {
                C1820x c1820x = this.logger;
                if (C1820x.m10022Fn()) {
                    this.logger.m10033f(this.tag, "Native ad (" + c1564d + ") has already been destroyed");
                    return;
                }
                return;
            }
            synchronized (this.amY) {
                this.anI.remove(c1564d);
            }
            MaxNativeAdView m7455yl = c1564d.m7455yl();
            if (m7455yl != null && (adViewTracker = m7455yl.getAdViewTracker()) != null && maxAd.equals(adViewTracker.m7392uz())) {
                m7455yl.recycle();
            }
            MaxNativeAd nativeAd = c1564d.getNativeAd();
            if (nativeAd != null && nativeAd.getAdViewTracker() != null) {
                nativeAd.getAdViewTracker().destroy();
            }
            this.sdk.m9139Cb().m8657a(c1564d);
            this.sdk.m9162Cy().destroyAd(c1564d);
            this.sdk.m9132CD().m7623o(this.adUnitId, c1564d.getLoadTag());
            return;
        }
        C1820x c1820x2 = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10033f(this.tag, "Destroy failed on non-native ad(" + maxAd + ")");
        }
    }

    @Override // com.applovin.impl.mediation.ads.AbstractC1558a
    public void setLocalExtraParameter(String str, Object obj) {
        super.setLocalExtraParameter(str, obj);
        if (KEY_EXTRA_PARAMETER_AD_REQUEST_TYPE.equalsIgnoreCase(str) && (obj instanceof C1579d.a)) {
            this.anF = (C1579d.a) obj;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m7377a(C1564d c1564d) {
        if (c1564d.m7458yo().get()) {
            return;
        }
        this.sdk.m9139Cb().m8659a(c1564d, this);
    }

    @Override // com.applovin.impl.sdk.C1703b.a
    public void onAdExpired(InterfaceC1696g interfaceC1696g) {
        C1820x c1820x = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10033f(this.tag, "Ad expired for ad unit id " + getAdUnitId());
        }
        C1820x c1820x2 = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10033f(this.tag, "MaxNativeAdListener.onNativeAdExpired(nativeAd=" + interfaceC1696g + "), listener=" + this.anG);
        }
        C1804m.m9760b(this.anG, (MaxAd) interfaceC1696g, true, true);
    }

    @Override // com.applovin.impl.sdk.C1752f.a
    public void onCreativeIdGenerated(String str, String str2) {
        C1564d c1564d;
        Iterator<C1564d> it = this.anI.iterator();
        while (true) {
            if (!it.hasNext()) {
                c1564d = null;
                break;
            } else {
                c1564d = it.next();
                if (c1564d.m7406xA().equalsIgnoreCase(str)) {
                    break;
                }
            }
        }
        if (c1564d != null) {
            c1564d.m7402bV(str2);
            C1804m.m9728a(this.adReviewListener, str2, c1564d);
            synchronized (this.amY) {
                this.anI.remove(c1564d);
            }
        }
    }

    /* renamed from: a */
    private void m7379a(String str, MaxNativeAdView maxNativeAdView) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        synchronized (this.amY) {
            this.anH.put(str, maxNativeAdView);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: bF */
    public MaxNativeAdView m7382bF(String str) {
        MaxNativeAdView remove;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        synchronized (this.amY) {
            remove = this.anH.remove(str);
        }
        return remove;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m7378a(final MaxNativeAdView maxNativeAdView, final C1564d c1564d, final MaxNativeAd maxNativeAd) {
        c1564d.setNativeAdView(maxNativeAdView);
        m7389g(c1564d);
        Runnable runnable = new Runnable() { // from class: com.applovin.impl.mediation.ads.MaxNativeAdLoaderImpl.2
            @Override // java.lang.Runnable
            public void run() {
                C1820x c1820x = MaxNativeAdLoaderImpl.this.logger;
                if (C1820x.m10022Fn()) {
                    MaxNativeAdLoaderImpl.this.logger.m10033f(MaxNativeAdLoaderImpl.this.tag, "Rendering native ad view: " + maxNativeAdView);
                }
                maxNativeAdView.render(c1564d, MaxNativeAdLoaderImpl.this.anE, MaxNativeAdLoaderImpl.this.sdk);
                maxNativeAd.setNativeAdView(maxNativeAdView);
                if (maxNativeAd.prepareForInteraction(maxNativeAdView.getClickableViews(), maxNativeAdView)) {
                    return;
                }
                maxNativeAd.prepareViewForInteraction(maxNativeAdView);
            }
        };
        if (maxNativeAd.shouldPrepareViewForInteractionOnMainThread()) {
            AppLovinSdkUtils.runOnUiThread(runnable);
        } else {
            this.sdk.m9106BO().m8929a(new C1724ab(this.sdk, "renderMaxNativeAd", runnable), C1742q.b.MEDIATION_MAIN);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m7381b(MaxNativeAdView maxNativeAdView) {
        C1559b adViewTracker = maxNativeAdView.getAdViewTracker();
        if (adViewTracker != null) {
            if (C1799h.m9650KW()) {
                if (maxNativeAdView.isAttachedToWindow()) {
                    adViewTracker.m7391uy();
                }
            } else if (maxNativeAdView.getParent() != null) {
                adViewTracker.m7391uy();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.applovin.impl.mediation.ads.MaxNativeAdLoaderImpl$a */
    class C1557a implements AbstractC1558a.a {
        @Override // com.applovin.mediation.MaxAdListener
        public void onAdDisplayFailed(MaxAd maxAd, MaxError maxError) {
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdDisplayed(MaxAd maxAd) {
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdHidden(MaxAd maxAd) {
        }

        @Override // com.applovin.mediation.MaxAdRequestListener
        public void onAdRequestStarted(String str) {
        }

        private C1557a() {
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdLoaded(final MaxAd maxAd) {
            AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.mediation.ads.MaxNativeAdLoaderImpl$a$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    MaxNativeAdLoaderImpl.C1557a.this.m7388f(maxAd);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: f */
        public /* synthetic */ void m7388f(MaxAd maxAd) {
            C1820x c1820x = MaxNativeAdLoaderImpl.this.logger;
            if (C1820x.m10022Fn()) {
                MaxNativeAdLoaderImpl.this.logger.m10033f(MaxNativeAdLoaderImpl.this.tag, "Native ad loaded");
            }
            C1564d c1564d = (C1564d) maxAd;
            c1564d.setPlacement(MaxNativeAdLoaderImpl.this.amN);
            c1564d.setCustomData(MaxNativeAdLoaderImpl.this.amS);
            MaxNativeAdLoaderImpl.this.sdk.m9152Co().m6732V(c1564d);
            synchronized (MaxNativeAdLoaderImpl.this.amY) {
                MaxNativeAdLoaderImpl.this.anI.add(c1564d);
            }
            MaxNativeAdView m7382bF = MaxNativeAdLoaderImpl.this.m7382bF(c1564d.getLoadTag());
            if (m7382bF == null) {
                C1820x c1820x2 = MaxNativeAdLoaderImpl.this.logger;
                if (C1820x.m10022Fn()) {
                    MaxNativeAdLoaderImpl.this.logger.m10033f(MaxNativeAdLoaderImpl.this.tag, "No custom view provided, checking template");
                }
                String m7457yn = c1564d.m7457yn();
                if (StringUtils.isValidString(m7457yn)) {
                    C1820x c1820x3 = MaxNativeAdLoaderImpl.this.logger;
                    if (C1820x.m10022Fn()) {
                        MaxNativeAdLoaderImpl.this.logger.m10033f(MaxNativeAdLoaderImpl.this.tag, "Using template: " + m7457yn + APSSharedUtil.TRUNCATE_SEPARATOR);
                    }
                    m7382bF = new MaxNativeAdView(m7457yn, C1760n.getApplicationContext());
                }
            }
            if (m7382bF == null) {
                C1820x c1820x4 = MaxNativeAdLoaderImpl.this.logger;
                if (C1820x.m10022Fn()) {
                    MaxNativeAdLoaderImpl.this.logger.m10033f(MaxNativeAdLoaderImpl.this.tag, "No native ad view to render. Returning the native ad to be rendered later.");
                }
                C1820x c1820x5 = MaxNativeAdLoaderImpl.this.logger;
                if (C1820x.m10022Fn()) {
                    MaxNativeAdLoaderImpl.this.logger.m10033f(MaxNativeAdLoaderImpl.this.tag, "MaxNativeAdListener.onNativeAdLoaded(nativeAdView=null, nativeAd=" + maxAd + "), listener=" + MaxNativeAdLoaderImpl.this.anG);
                }
                C1804m.m9731a(MaxNativeAdLoaderImpl.this.anG, (MaxNativeAdView) null, maxAd, true, true);
                MaxNativeAdLoaderImpl.this.m7377a(c1564d);
                return;
            }
            m7387c(m7382bF);
            MaxNativeAdLoaderImpl.this.m7378a(m7382bF, c1564d, c1564d.getNativeAd());
            C1820x c1820x6 = MaxNativeAdLoaderImpl.this.logger;
            if (C1820x.m10022Fn()) {
                MaxNativeAdLoaderImpl.this.logger.m10033f(MaxNativeAdLoaderImpl.this.tag, "MaxNativeAdListener.onNativeAdLoaded(nativeAdView=" + m7382bF + ", nativeAd=" + maxAd + "), listener=" + MaxNativeAdLoaderImpl.this.anG);
            }
            C1804m.m9731a(MaxNativeAdLoaderImpl.this.anG, m7382bF, maxAd, true, true);
            MaxNativeAdLoaderImpl.this.m7377a(c1564d);
            MaxNativeAdLoaderImpl.this.m7381b(m7382bF);
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdLoadFailed(String str, MaxError maxError) {
            MaxNativeAdLoaderImpl.this.m7382bF(((MaxErrorImpl) maxError).getLoadTag());
            C1820x c1820x = MaxNativeAdLoaderImpl.this.logger;
            if (C1820x.m10022Fn()) {
                MaxNativeAdLoaderImpl.this.logger.m10033f(MaxNativeAdLoaderImpl.this.tag, "MaxNativeAdListener.onNativeAdLoadFailed(adUnitId=" + str + ", error=" + maxError + "), listener=" + MaxNativeAdLoaderImpl.this.anG);
            }
            C1804m.m9732a(MaxNativeAdLoaderImpl.this.anG, str, maxError, true, true);
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdClicked(MaxAd maxAd) {
            C1820x c1820x = MaxNativeAdLoaderImpl.this.logger;
            if (C1820x.m10022Fn()) {
                MaxNativeAdLoaderImpl.this.logger.m10033f(MaxNativeAdLoaderImpl.this.tag, "MaxNativeAdListener.onNativeAdClicked(nativeAd=" + maxAd + "), listener=" + MaxNativeAdLoaderImpl.this.anG);
            }
            C1804m.m9730a(MaxNativeAdLoaderImpl.this.anG, maxAd, true, true);
        }

        @Override // com.applovin.mediation.MaxAdRevenueListener
        public void onAdRevenuePaid(MaxAd maxAd) {
            C1820x c1820x = MaxNativeAdLoaderImpl.this.logger;
            if (C1820x.m10022Fn()) {
                MaxNativeAdLoaderImpl.this.logger.m10033f(MaxNativeAdLoaderImpl.this.tag, "MaxAdRevenueListener.onAdRevenuePaid(ad=" + maxAd + "), listener=" + MaxNativeAdLoaderImpl.this.revenueListener);
            }
            C1804m.m9727a(MaxNativeAdLoaderImpl.this.revenueListener, maxAd, true, true);
        }

        /* renamed from: c */
        private void m7387c(MaxNativeAdView maxNativeAdView) {
            C1564d m7392uz;
            C1559b adViewTracker = maxNativeAdView.getAdViewTracker();
            if (adViewTracker == null || (m7392uz = adViewTracker.m7392uz()) == null) {
                return;
            }
            C1820x c1820x = MaxNativeAdLoaderImpl.this.logger;
            if (C1820x.m10022Fn()) {
                MaxNativeAdLoaderImpl.this.logger.m10033f(MaxNativeAdLoaderImpl.this.tag, "Destroying previous ad");
            }
            MaxNativeAdLoaderImpl.this.destroy(m7392uz);
        }
    }

    public String toString() {
        return "MaxNativeAdLoader{adUnitId='" + this.adUnitId + "', nativeAdListener=" + this.anG + ", revenueListener=" + this.revenueListener + AbstractJsonLexerKt.END_OBJ;
    }
}
