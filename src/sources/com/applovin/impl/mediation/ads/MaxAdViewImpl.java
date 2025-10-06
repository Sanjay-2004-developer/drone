package com.applovin.impl.mediation.ads;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.amazon.aps.shared.util.APSSharedUtil;
import com.applovin.impl.mediation.C1579d;
import com.applovin.impl.mediation.MaxErrorImpl;
import com.applovin.impl.mediation.ads.AbstractC1558a;
import com.applovin.impl.mediation.p077b.C1562b;
import com.applovin.impl.mediation.p096e.C1637c;
import com.applovin.impl.sdk.C1688ac;
import com.applovin.impl.sdk.C1689ad;
import com.applovin.impl.sdk.C1721e;
import com.applovin.impl.sdk.C1752f;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1787r;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.p103c.C1708a;
import com.applovin.impl.sdk.p105e.C1724ab;
import com.applovin.impl.sdk.utils.AbstractC1812u;
import com.applovin.impl.sdk.utils.AppLovinSdkExtraParameterKey;
import com.applovin.impl.sdk.utils.C1794c;
import com.applovin.impl.sdk.utils.C1799h;
import com.applovin.impl.sdk.utils.C1804m;
import com.applovin.impl.sdk.utils.C1813v;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxAdListener;
import com.applovin.mediation.MaxAdRevenueListener;
import com.applovin.mediation.MaxAdViewAdListener;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.ads.MaxAdView;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.objectweb.asm.Opcodes;

/* loaded from: classes.dex */
public class MaxAdViewImpl extends AbstractC1558a implements C1689ad.a, C1721e.a, C1752f.a {

    /* renamed from: E */
    private final Context f5589E;
    private boolean agJ;
    private final String ajW;
    private String amN;
    private final MaxAdView amO;
    private final View amP;
    private long amQ;
    private C1562b amR;
    private String amS;
    private final C1548a amT;
    private final C1550c amU;
    private final C1721e amV;
    private final C1688ac amW;
    private final C1689ad amX;
    private final Object amY;
    private C1562b amZ;
    private boolean ana;
    private boolean anb;
    private boolean anc;
    private boolean and;
    private boolean ane;
    private boolean anf;
    private boolean ang;
    private boolean anh;
    private boolean ani;
    private boolean anj;

    public MaxAdViewImpl(String str, MaxAdFormat maxAdFormat, MaxAdView maxAdView, View view, C1760n c1760n, Context context) {
        super(str, maxAdFormat, "MaxAdView", c1760n);
        this.ajW = UUID.randomUUID().toString().toLowerCase(Locale.US);
        this.amQ = Long.MAX_VALUE;
        this.amY = new Object();
        this.amZ = null;
        this.agJ = false;
        if (context == null) {
            throw new IllegalArgumentException("No context specified");
        }
        this.f5589E = context.getApplicationContext();
        this.amO = maxAdView;
        this.amP = view;
        this.amT = new C1548a();
        this.amU = new C1550c();
        this.amV = new C1721e(c1760n, this);
        this.amW = new C1688ac(maxAdView, c1760n);
        this.amX = new C1689ad(maxAdView, c1760n, this);
        c1760n.m9159Cv().m8970a(this);
        C1820x c1820x = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10033f(this.tag, "Created new MaxAdView (" + this + ")");
        }
    }

    public void setPlacement(String str) {
        if (this.amZ != null) {
            C1820x c1820x = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10035h(this.tag, "Setting placement (" + str + ") for Ad Unit ID (" + this.adUnitId + ") after an ad has been loaded already.");
            }
        }
        this.amN = str;
    }

    public String getPlacement() {
        return this.amN;
    }

    public void setCustomData(String str) {
        if (this.amZ != null) {
            C1820x c1820x = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10035h(this.tag, "Setting custom data (" + str + ") for Ad Unit ID (" + this.adUnitId + ") after an ad has been loaded already.");
            }
        }
        AbstractC1812u.m9888N(str, this.tag);
        this.amS = str;
    }

    public MaxAdFormat getAdFormat() {
        return this.adFormat;
    }

    public void setPublisherBackgroundColor(int i2) {
        this.amQ = i2;
    }

    public void stopAutoRefresh() {
        if (this.amZ != null) {
            C1820x c1820x = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10033f(this.tag, "Pausing auto-refresh with remaining time: " + this.amV.m8797AH() + "ms");
            }
            this.amV.m8799AJ();
            return;
        }
        if (this.ane || ((Boolean) this.sdk.m9165a(C1708a.aJx)).booleanValue()) {
            this.anb = true;
        } else {
            C1820x.m10021F(this.tag, "Stopping auto-refresh has no effect until after the first ad has been loaded.");
        }
    }

    public void startAutoRefresh() {
        this.anb = false;
        if (this.amV.m8801AL()) {
            this.amV.m8800AK();
            C1820x c1820x = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10033f(this.tag, "Resumed auto-refresh with remaining time: " + this.amV.m8797AH() + "ms");
                return;
            }
            return;
        }
        C1820x c1820x2 = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10033f(this.tag, "Ignoring call to startAutoRefresh() - ad refresh is not paused");
        }
    }

    public void loadAd() {
        loadAd(C1579d.a.PUBLISHER_INITIATED);
    }

    public void loadAd(C1579d.a aVar) {
        C1820x c1820x = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10033f(this.tag, "" + this + " Loading ad for " + this.adUnitId + APSSharedUtil.TRUNCATE_SEPARATOR);
        }
        boolean z = this.ane || ((Boolean) this.sdk.m9165a(C1708a.aJx)).booleanValue();
        if (z && !this.amV.m8801AL() && this.amV.m8796AG()) {
            C1820x.m10024H(this.tag, "Unable to load a new ad. An ad refresh has already been scheduled in " + TimeUnit.MILLISECONDS.toSeconds(this.amV.m8797AH()) + " seconds.");
            return;
        }
        if (z) {
            if (this.amR != null) {
                C1820x c1820x2 = this.logger;
                if (C1820x.m10022Fn()) {
                    this.logger.m10033f(this.tag, "Rendering cached ad");
                }
                m7336up();
                return;
            }
            if (this.and) {
                C1820x c1820x3 = this.logger;
                if (C1820x.m10022Fn()) {
                    this.logger.m10033f(this.tag, "Waiting for precache ad to load to render");
                }
                this.anc = true;
                return;
            }
            C1820x c1820x4 = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10033f(this.tag, "Loading ad...");
            }
            m7319a(aVar, this.amT);
            return;
        }
        C1820x c1820x5 = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10033f(this.tag, "Loading ad...");
        }
        m7319a(aVar, this.amT);
    }

    /* renamed from: a */
    private void m7319a(final C1579d.a aVar, final AbstractC1558a.a aVar2) {
        if (m7338ur()) {
            boolean m9946b = AbstractC1812u.m9946b(C1760n.getApplicationContext(), this.sdk);
            this.sdk.m9156Cs().m9558a(C1787r.a.INTEGRATION_ERROR, "attemptingToLoadDestroyedAdView", "debug=" + m9946b);
            if (m9946b) {
                throw new IllegalStateException("Failed to load new ad - this instance is already destroyed for ad unit ID: " + this.adUnitId);
            }
            C1820x.m10024H(this.tag, "Failed to load new ad - this instance is already destroyed");
            return;
        }
        AppLovinSdkUtils.runOnUiThread(true, new Runnable() { // from class: com.applovin.impl.mediation.ads.MaxAdViewImpl$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                MaxAdViewImpl.this.m7316a(aVar2, aVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m7316a(AbstractC1558a.a aVar, C1579d.a aVar2) {
        C1562b c1562b = this.amZ;
        if (c1562b != null) {
            long m8495a = this.amW.m8495a(c1562b);
            this.extraParameters.put("visible_ad_ad_unit_id", this.amZ.getAdUnitId());
            this.extraParameters.put("viewability_flags", Long.valueOf(m8495a));
        } else {
            this.extraParameters.remove("visible_ad_ad_unit_id");
            this.extraParameters.remove("viewability_flags");
        }
        int pxToDp = AppLovinSdkUtils.pxToDp(this.amO.getContext(), this.amO.getWidth());
        int pxToDp2 = AppLovinSdkUtils.pxToDp(this.amO.getContext(), this.amO.getHeight());
        this.extraParameters.put("viewport_width", Integer.valueOf(pxToDp));
        this.extraParameters.put("viewport_height", Integer.valueOf(pxToDp2));
        this.extraParameters.put("auto_refresh_stopped", Boolean.valueOf(this.amV.m8801AL() || this.anb));
        this.extraParameters.put("auto_retries_disabled", Boolean.valueOf(this.anf));
        C1820x c1820x = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10033f(this.tag, "Loading " + this.adFormat.getLabel().toLowerCase(Locale.ENGLISH) + " ad for '" + this.adUnitId + "' and notifying " + aVar + APSSharedUtil.TRUNCATE_SEPARATOR);
        }
        this.sdk.m9162Cy().loadAd(this.adUnitId, this.ajW, this.adFormat, aVar2, this.localExtraParameters, this.extraParameters, this.f5589E, aVar);
    }

    @Override // com.applovin.impl.mediation.ads.AbstractC1558a
    public void setExtraParameter(String str, String str2) {
        super.setExtraParameter(str, str2);
        m7333r(str, str2);
    }

    /* renamed from: r */
    private void m7333r(String str, String str2) {
        if (AppLovinSdkExtraParameterKey.ALLOW_IMMEDIATE_AUTO_REFRESH_PAUSE.equalsIgnoreCase(str)) {
            C1820x c1820x = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10033f(this.tag, "Updated allow immediate auto-refresh pause and ad load to: " + str2);
            }
            this.ane = Boolean.parseBoolean(str2);
            return;
        }
        if (AppLovinSdkExtraParameterKey.DISABLE_AUTO_RETRIES.equalsIgnoreCase(str)) {
            C1820x c1820x2 = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10033f(this.tag, "Updated disable auto-retries to: " + str2);
            }
            this.anf = Boolean.parseBoolean(str2);
            return;
        }
        if (AppLovinSdkExtraParameterKey.DISABLE_PRECACHE.equalsIgnoreCase(str)) {
            C1820x c1820x3 = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10033f(this.tag, "Updated precached disabled to: " + str2);
            }
            this.ang = Boolean.parseBoolean(str2);
            return;
        }
        if (AppLovinSdkExtraParameterKey.DISABLE_AUTO_REFRESH_ON_AD_EXPAND.equals(str)) {
            C1820x c1820x4 = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10033f(this.tag, "Updated should stop auto-refresh on ad expand to: " + str2);
            }
            this.anh = Boolean.parseBoolean(str2);
            return;
        }
        if (AppLovinSdkExtraParameterKey.FORCE_PRECACHE.equals(str)) {
            C1820x c1820x5 = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10033f(this.tag, "Updated force precache to: " + str2);
            }
            this.ani = Boolean.parseBoolean(str2);
            return;
        }
        if (AppLovinSdkExtraParameterKey.IS_ADAPTIVE_BANNER.equalsIgnoreCase(str)) {
            C1820x c1820x6 = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10033f(this.tag, "Updated is adaptive banner to: " + str2);
            }
            this.anj = Boolean.parseBoolean(str2);
            setLocalExtraParameter(str, str2);
        }
    }

    @Override // com.applovin.impl.mediation.ads.AbstractC1558a
    public void destroy() {
        m7334un();
        if (this.amR != null) {
            this.sdk.m9162Cy().destroyAd(this.amR);
        }
        synchronized (this.amY) {
            this.agJ = true;
        }
        this.amV.m8798AI();
        this.sdk.m9159Cv().m8971b(this);
        this.sdk.m9132CD().m7623o(this.adUnitId, this.ajW);
        super.destroy();
    }

    public void onWindowVisibilityChanged(int i2) {
        if (((Boolean) this.sdk.m9165a(C1708a.aJv)).booleanValue() && this.amV.m8796AG()) {
            if (C1813v.m9978gZ(i2)) {
                C1820x c1820x = this.logger;
                if (C1820x.m10022Fn()) {
                    this.logger.m10033f(this.tag, "Ad view visible");
                }
                this.amV.m8795AC();
                return;
            }
            C1820x c1820x2 = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10033f(this.tag, "Ad view hidden");
            }
            this.amV.m8794AB();
        }
    }

    /* renamed from: un */
    private void m7334un() {
        C1562b c1562b;
        MaxAdView maxAdView = this.amO;
        if (maxAdView != null) {
            C1794c.m9625a(maxAdView, this.amP);
        }
        this.amX.m8503Fw();
        synchronized (this.amY) {
            c1562b = this.amZ;
        }
        if (c1562b != null) {
            this.sdk.m9162Cy().destroyAd(c1562b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m7317a(final C1562b c1562b) {
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.mediation.ads.MaxAdViewImpl$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                MaxAdViewImpl.this.m7325c(c1562b);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public /* synthetic */ void m7325c(final C1562b c1562b) {
        View adView = c1562b.getAdView();
        String str = adView == null ? "MaxAdView does not have a loaded ad view" : null;
        MaxAdView maxAdView = this.amO;
        if (maxAdView == null) {
            str = "MaxAdView does not have a parent view";
        }
        if (str != null) {
            C1820x c1820x = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10036i(this.tag, str);
            }
            MaxErrorImpl maxErrorImpl = new MaxErrorImpl(-1, str);
            C1820x c1820x2 = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10033f(this.tag, "MaxAdListener.onAdDisplayFailed(ad=" + c1562b + ", error=" + maxErrorImpl + "), listener=" + this.adListener);
            }
            C1804m.m9716a(this.adListener, (MaxAd) c1562b, (MaxError) maxErrorImpl, true, true);
            this.sdk.m9162Cy().processAdDisplayErrorPostbackForUserError(maxErrorImpl, c1562b);
            return;
        }
        m7334un();
        m7389g(c1562b);
        if (c1562b.m7466yw()) {
            this.amX.m8505b(c1562b);
        }
        maxAdView.setDescendantFocusability(Opcodes.ASM6);
        if (c1562b.m7434xV() != Long.MAX_VALUE) {
            this.amP.setBackgroundColor((int) c1562b.m7434xV());
        } else {
            long j2 = this.amQ;
            if (j2 != Long.MAX_VALUE) {
                this.amP.setBackgroundColor((int) j2);
            } else {
                this.amP.setBackgroundColor(0);
            }
        }
        maxAdView.addView(adView);
        m7312a(adView, c1562b);
        this.sdk.m9152Co().m6732V(c1562b);
        m7320b(c1562b);
        synchronized (this.amY) {
            this.amZ = c1562b;
        }
        C1820x c1820x3 = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10033f(this.tag, "Scheduling impression for ad manually...");
        }
        this.sdk.m9162Cy().processRawAdImpressionPostback(c1562b, this.amT);
        if (StringUtils.isValidString(this.amZ.getAdReviewCreativeId())) {
            C1804m.m9729a(this.adReviewListener, this.amZ.getAdReviewCreativeId(), (MaxAd) this.amZ, true);
        }
        AppLovinSdkUtils.runOnUiThreadDelayed(new Runnable() { // from class: com.applovin.impl.mediation.ads.MaxAdViewImpl$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                MaxAdViewImpl.this.m7327d(c1562b);
            }
        }, c1562b.m7430xR());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public /* synthetic */ void m7327d(C1562b c1562b) {
        long m8495a = this.amW.m8495a(c1562b);
        if (!c1562b.m7466yw()) {
            m7318a(c1562b, m8495a);
        }
        m7323bH(m8495a);
    }

    /* renamed from: uo */
    private void m7335uo() {
        if (m7337uq()) {
            C1820x c1820x = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10033f(this.tag, "Scheduling refresh precache request now");
            }
            this.and = true;
            this.sdk.m9106BO().m8929a(new C1724ab(this.sdk, "loadMaxAdForPrecacheRequest", new Runnable() { // from class: com.applovin.impl.mediation.ads.MaxAdViewImpl$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    MaxAdViewImpl.this.m7339us();
                }
            }), C1637c.m8116f(this.adFormat));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: us */
    public /* synthetic */ void m7339us() {
        C1820x c1820x = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10033f(this.tag, "Loading ad for pre-cache request...");
        }
        m7319a(C1579d.a.SEQUENTIAL_OR_PRECACHE, this.amU);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m7321b(MaxError maxError) {
        if (m7338ur()) {
            C1820x c1820x = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10033f(this.tag, "Ad load failure with ad unit ID '" + this.adUnitId + "' occured after MaxAdView was destroyed.");
                return;
            }
            return;
        }
        if (this.sdk.m9178b(C1708a.aJr).contains(String.valueOf(maxError.getCode()))) {
            this.sdk.m9105BN();
            if (C1820x.m10022Fn()) {
                this.sdk.m9105BN().m10033f(this.tag, "Ignoring banner ad refresh for error code " + maxError.getCode());
                return;
            }
            return;
        }
        if (this.anb || this.amV.m8801AL()) {
            if (this.and) {
                C1820x c1820x2 = this.logger;
                if (C1820x.m10022Fn()) {
                    this.logger.m10033f(this.tag, "Refresh pre-cache failed when auto-refresh is stopped");
                }
                this.and = false;
            }
            if (this.anc) {
                C1820x c1820x3 = this.logger;
                if (C1820x.m10022Fn()) {
                    this.logger.m10033f(this.tag, "Refresh pre-cache failed - MaxAdListener.onAdLoadFailed(adUnitId=" + this.adUnitId + ", error=" + maxError + "), listener=" + this.adListener);
                }
                C1804m.m9722a(this.adListener, this.adUnitId, maxError, true, true);
                return;
            }
            return;
        }
        this.ana = true;
        this.and = false;
        long longValue = ((Long) this.sdk.m9165a(C1708a.aJq)).longValue();
        if (longValue >= 0) {
            this.sdk.m9105BN();
            if (C1820x.m10022Fn()) {
                this.sdk.m9105BN().m10033f(this.tag, "Scheduling failed banner ad refresh " + longValue + " milliseconds from now for '" + this.adUnitId + "'...");
            }
            this.amV.m8802bK(longValue);
        }
    }

    /* renamed from: a */
    private void m7312a(View view, C1562b c1562b) {
        int width = c1562b.getWidth();
        int height = c1562b.getHeight();
        int dpToPx = width == -1 ? -1 : AppLovinSdkUtils.dpToPx(view.getContext(), width);
        int dpToPx2 = height != -1 ? AppLovinSdkUtils.dpToPx(view.getContext(), height) : -1;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new RelativeLayout.LayoutParams(dpToPx, dpToPx2);
        } else {
            layoutParams.width = dpToPx;
            layoutParams.height = dpToPx2;
        }
        if (layoutParams instanceof RelativeLayout.LayoutParams) {
            C1820x c1820x = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10033f(this.tag, "Pinning ad view to MAX ad view with width: " + dpToPx + " and height: " + dpToPx2 + ".");
            }
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
            for (int i2 : C1813v.m9980m(this.amO.getGravity(), 10, 14)) {
                layoutParams2.addRule(i2);
            }
        }
        view.setLayoutParams(layoutParams);
    }

    /* renamed from: b */
    private void m7320b(C1562b c1562b) {
        int height = this.amO.getHeight();
        int width = this.amO.getWidth();
        if (height > 0 || width > 0) {
            int pxToDp = AppLovinSdkUtils.pxToDp(this.f5589E, height);
            int pxToDp2 = AppLovinSdkUtils.pxToDp(this.f5589E, width);
            MaxAdFormat format = c1562b.getFormat();
            int height2 = (this.anj ? format.getAdaptiveSize(pxToDp2, this.amO.getContext()) : format.getSize()).getHeight();
            int min = Math.min(format.getSize().getWidth(), C1799h.m9661Y(this.f5589E).x);
            if (pxToDp < height2 || pxToDp2 < min) {
                StringBuilder sb = new StringBuilder("\n**************************************************\n`MaxAdView` size ");
                sb.append(pxToDp2);
                sb.append("x");
                sb.append(pxToDp);
                sb.append(" dp smaller than required ");
                sb.append(this.anj ? "adaptive " : "");
                sb.append("size: ");
                sb.append(min);
                sb.append("x");
                sb.append(height2);
                sb.append(" dp\nSome mediated networks (e.g. Google Ad Manager) may not render correctly\n**************************************************\n");
                String sb2 = sb.toString();
                C1820x c1820x = this.logger;
                if (C1820x.m10022Fn()) {
                    this.logger.m10036i("AppLovinSdk", sb2);
                }
            }
        }
    }

    @Override // com.applovin.impl.sdk.C1721e.a
    public void onAdRefresh() {
        this.anc = false;
        if (this.amR != null) {
            m7336up();
            return;
        }
        if (m7337uq()) {
            if (this.ana) {
                C1820x c1820x = this.logger;
                if (C1820x.m10022Fn()) {
                    this.logger.m10033f(this.tag, "Refreshing ad from network due to viewability requirements not met for refresh request...");
                }
                loadAd(C1579d.a.REFRESH);
                return;
            }
            C1820x c1820x2 = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10036i(this.tag, "Ignoring attempt to refresh ad - either still waiting for precache or did not attempt request due to visibility requirement not met");
            }
            this.anc = true;
            return;
        }
        C1820x c1820x3 = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10033f(this.tag, "Refreshing ad from network...");
        }
        loadAd(C1579d.a.REFRESH);
    }

    /* renamed from: up */
    private void m7336up() {
        C1820x c1820x = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10033f(this.tag, "Rendering for cached ad: " + this.amR + APSSharedUtil.TRUNCATE_SEPARATOR);
        }
        this.amT.onAdLoaded(this.amR);
        this.amR = null;
    }

    @Override // com.applovin.impl.sdk.C1689ad.a
    public void onLogVisibilityImpression() {
        m7318a(this.amZ, this.amW.m8495a(this.amZ));
    }

    /* renamed from: a */
    private void m7318a(C1562b c1562b, long j2) {
        C1820x c1820x = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10033f(this.tag, "Scheduling viewability impression for ad...");
        }
        this.sdk.m9162Cy().processViewabilityAdImpressionPostback(c1562b, j2, this.amT);
    }

    /* renamed from: bH */
    private void m7323bH(long j2) {
        if (AbstractC1812u.m9873E(j2, ((Long) this.sdk.m9165a(C1708a.aJB)).longValue()) && !this.ani) {
            C1820x c1820x = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10033f(this.tag, "Undesired flags matched - current: " + Long.toBinaryString(j2) + ", undesired: " + Long.toBinaryString(j2));
            }
            C1820x c1820x2 = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10033f(this.tag, "Waiting for refresh timer to manually fire request");
            }
            this.ana = true;
            return;
        }
        C1820x c1820x3 = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10033f(this.tag, "No undesired viewability flags matched or forcing pre-cache - scheduling viewability");
        }
        this.ana = false;
        m7335uo();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m7326c(MaxAd maxAd) {
        this.and = false;
        if (this.anc) {
            this.anc = false;
            C1820x c1820x = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10033f(this.tag, "Rendering precache request ad: " + maxAd.getAdUnitId() + APSSharedUtil.TRUNCATE_SEPARATOR);
            }
            this.amT.onAdLoaded(maxAd);
            return;
        }
        C1820x c1820x2 = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10033f(this.tag, "Saving pre-cache ad...");
        }
        C1562b c1562b = (C1562b) maxAd;
        this.amR = c1562b;
        c1562b.setPlacement(this.amN);
        this.amR.setCustomData(this.amS);
    }

    /* renamed from: uq */
    private boolean m7337uq() {
        if (this.ang) {
            return false;
        }
        return ((Boolean) this.sdk.m9165a(C1708a.aJC)).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ur */
    public boolean m7338ur() {
        boolean z;
        synchronized (this.amY) {
            z = this.agJ;
        }
        return z;
    }

    @Override // com.applovin.impl.sdk.C1752f.a
    public void onCreativeIdGenerated(String str, String str2) {
        C1562b c1562b = this.amZ;
        if (c1562b != null && c1562b.m7406xA().equalsIgnoreCase(str)) {
            this.amZ.m7402bV(str2);
            C1804m.m9728a(this.adReviewListener, str2, this.amZ);
            return;
        }
        C1562b c1562b2 = this.amR;
        if (c1562b2 == null || !c1562b2.m7406xA().equalsIgnoreCase(str)) {
            return;
        }
        this.amR.m7402bV(str2);
    }

    /* renamed from: com.applovin.impl.mediation.ads.MaxAdViewImpl$b */
    private abstract class AbstractC1549b implements AbstractC1558a.a, MaxAdListener, MaxAdRevenueListener, MaxAdViewAdListener {
        private boolean anl;

        private AbstractC1549b() {
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdDisplayed(MaxAd maxAd) {
            if (maxAd.equals(MaxAdViewImpl.this.amZ)) {
                C1820x c1820x = MaxAdViewImpl.this.logger;
                if (C1820x.m10022Fn()) {
                    MaxAdViewImpl.this.logger.m10033f(MaxAdViewImpl.this.tag, "MaxAdListener.onAdDisplayed(ad=" + maxAd + "), listener=" + MaxAdViewImpl.this.adListener);
                }
                C1804m.m9758b(MaxAdViewImpl.this.adListener, maxAd, true, true);
            }
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdHidden(MaxAd maxAd) {
            if (maxAd.equals(MaxAdViewImpl.this.amZ)) {
                C1820x c1820x = MaxAdViewImpl.this.logger;
                if (C1820x.m10022Fn()) {
                    MaxAdViewImpl.this.logger.m10033f(MaxAdViewImpl.this.tag, "MaxAdListener.onAdHidden(ad=" + maxAd + "), listener=" + MaxAdViewImpl.this.adListener);
                }
                C1804m.m9777c(MaxAdViewImpl.this.adListener, maxAd, true, true);
            }
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdClicked(MaxAd maxAd) {
            if (maxAd.equals(MaxAdViewImpl.this.amZ)) {
                C1820x c1820x = MaxAdViewImpl.this.logger;
                if (C1820x.m10022Fn()) {
                    MaxAdViewImpl.this.logger.m10033f(MaxAdViewImpl.this.tag, "MaxAdListener.onAdClicked(ad=" + maxAd + "), listener=" + MaxAdViewImpl.this.adListener);
                }
                C1804m.m9783d(MaxAdViewImpl.this.adListener, maxAd, true, true);
            }
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdDisplayFailed(MaxAd maxAd, MaxError maxError) {
            if (maxAd.equals(MaxAdViewImpl.this.amZ)) {
                C1820x c1820x = MaxAdViewImpl.this.logger;
                if (C1820x.m10022Fn()) {
                    MaxAdViewImpl.this.logger.m10033f(MaxAdViewImpl.this.tag, "MaxAdListener.onAdDisplayFailed(ad=" + maxAd + ", error=" + maxError + "), listener=" + MaxAdViewImpl.this.adListener);
                }
                C1804m.m9716a(MaxAdViewImpl.this.adListener, maxAd, maxError, true, true);
            }
        }

        @Override // com.applovin.mediation.MaxAdRevenueListener
        public void onAdRevenuePaid(MaxAd maxAd) {
            C1820x c1820x = MaxAdViewImpl.this.logger;
            if (C1820x.m10022Fn()) {
                MaxAdViewImpl.this.logger.m10033f(MaxAdViewImpl.this.tag, "MaxAdRevenueListener.onAdRevenuePaid(ad=" + maxAd + "), listener=" + MaxAdViewImpl.this.revenueListener);
            }
            C1804m.m9727a(MaxAdViewImpl.this.revenueListener, maxAd, true, true);
        }

        @Override // com.applovin.mediation.MaxAdRequestListener
        public void onAdRequestStarted(String str) {
            C1820x c1820x = MaxAdViewImpl.this.logger;
            if (C1820x.m10022Fn()) {
                MaxAdViewImpl.this.logger.m10033f(MaxAdViewImpl.this.tag, "MaxAdRequestListener.onAdRequestStarted(adUnitId=" + str + "), listener=" + MaxAdViewImpl.this.requestListener);
            }
            C1804m.m9724a(MaxAdViewImpl.this.requestListener, str, true, true);
        }

        @Override // com.applovin.mediation.MaxAdViewAdListener
        public void onAdExpanded(MaxAd maxAd) {
            if (maxAd.equals(MaxAdViewImpl.this.amZ)) {
                if ((MaxAdViewImpl.this.amZ.m7433xU() || MaxAdViewImpl.this.anh) && !MaxAdViewImpl.this.amV.m8801AL()) {
                    this.anl = true;
                    MaxAdViewImpl.this.stopAutoRefresh();
                }
                C1820x c1820x = MaxAdViewImpl.this.logger;
                if (C1820x.m10022Fn()) {
                    MaxAdViewImpl.this.logger.m10033f(MaxAdViewImpl.this.tag, "MaxAdViewAdListener.onAdExpanded(ad=" + maxAd + "), listener=" + MaxAdViewImpl.this.adListener);
                }
                C1804m.m9799g(MaxAdViewImpl.this.adListener, maxAd, true, true);
            }
        }

        @Override // com.applovin.mediation.MaxAdViewAdListener
        public void onAdCollapsed(MaxAd maxAd) {
            if (maxAd.equals(MaxAdViewImpl.this.amZ)) {
                if ((MaxAdViewImpl.this.amZ.m7433xU() || MaxAdViewImpl.this.anh) && this.anl) {
                    this.anl = false;
                    MaxAdViewImpl.this.startAutoRefresh();
                }
                C1820x c1820x = MaxAdViewImpl.this.logger;
                if (C1820x.m10022Fn()) {
                    MaxAdViewImpl.this.logger.m10033f(MaxAdViewImpl.this.tag, "MaxAdViewAdListener.onAdCollapsed(ad=" + maxAd + "), listener=" + MaxAdViewImpl.this.adListener);
                }
                C1804m.m9803h(MaxAdViewImpl.this.adListener, maxAd, true, true);
            }
        }
    }

    /* renamed from: com.applovin.impl.mediation.ads.MaxAdViewImpl$a */
    private class C1548a extends AbstractC1549b {
        private C1548a() {
            super();
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdLoaded(MaxAd maxAd) {
            if (MaxAdViewImpl.this.m7338ur()) {
                C1820x c1820x = MaxAdViewImpl.this.logger;
                if (C1820x.m10022Fn()) {
                    MaxAdViewImpl.this.logger.m10033f(MaxAdViewImpl.this.tag, "Precache ad with ad unit ID '" + MaxAdViewImpl.this.adUnitId + "' loaded after MaxAdView was destroyed. Destroying the ad.");
                }
                MaxAdViewImpl.this.sdk.m9162Cy().destroyAd(maxAd);
                return;
            }
            C1562b c1562b = (C1562b) maxAd;
            c1562b.setPlacement(MaxAdViewImpl.this.amN);
            c1562b.setCustomData(MaxAdViewImpl.this.amS);
            if (c1562b.getAdView() != null) {
                Boolean bool = (Boolean) MaxAdViewImpl.this.sdk.m9165a(C1708a.aJD);
                if (!bool.booleanValue()) {
                    MaxAdViewImpl.this.m7317a(c1562b);
                }
                if (c1562b.m7431xS()) {
                    long m7432xT = c1562b.m7432xT();
                    MaxAdViewImpl.this.sdk.m9105BN();
                    if (C1820x.m10022Fn()) {
                        MaxAdViewImpl.this.sdk.m9105BN().m10033f(MaxAdViewImpl.this.tag, "Scheduling banner ad refresh " + m7432xT + " milliseconds from now for '" + MaxAdViewImpl.this.adUnitId + "'...");
                    }
                    MaxAdViewImpl.this.amV.m8802bK(m7432xT);
                    if (MaxAdViewImpl.this.amV.m8801AL() || MaxAdViewImpl.this.anb) {
                        C1820x c1820x2 = MaxAdViewImpl.this.logger;
                        if (C1820x.m10022Fn()) {
                            MaxAdViewImpl.this.logger.m10033f(MaxAdViewImpl.this.tag, "Pausing ad refresh for publisher");
                        }
                        MaxAdViewImpl.this.amV.m8799AJ();
                    }
                }
                C1820x c1820x3 = MaxAdViewImpl.this.logger;
                if (C1820x.m10022Fn()) {
                    MaxAdViewImpl.this.logger.m10033f(MaxAdViewImpl.this.tag, "MaxAdListener.onAdLoaded(ad=" + maxAd + "), listener=" + MaxAdViewImpl.this.adListener);
                }
                C1804m.m9719a(MaxAdViewImpl.this.adListener, maxAd, true, true);
                if (bool.booleanValue()) {
                    MaxAdViewImpl.this.m7317a(c1562b);
                    return;
                }
                return;
            }
            MaxAdViewImpl.this.sdk.m9162Cy().destroyAd(c1562b);
            onAdLoadFailed(c1562b.getAdUnitId(), new MaxErrorImpl(-5001, "Ad view not fully loaded"));
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdLoadFailed(String str, MaxError maxError) {
            C1820x c1820x = MaxAdViewImpl.this.logger;
            if (C1820x.m10022Fn()) {
                MaxAdViewImpl.this.logger.m10033f(MaxAdViewImpl.this.tag, "MaxAdListener.onAdLoadFailed(adUnitId=" + str + ", error=" + maxError + "), listener=" + MaxAdViewImpl.this.adListener);
            }
            C1804m.m9722a(MaxAdViewImpl.this.adListener, str, maxError, true, true);
            MaxAdViewImpl.this.m7321b(maxError);
        }
    }

    /* renamed from: com.applovin.impl.mediation.ads.MaxAdViewImpl$c */
    private class C1550c extends AbstractC1549b {
        private C1550c() {
            super();
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdLoaded(MaxAd maxAd) {
            if (MaxAdViewImpl.this.agJ) {
                C1820x c1820x = MaxAdViewImpl.this.logger;
                if (C1820x.m10022Fn()) {
                    MaxAdViewImpl.this.logger.m10033f(MaxAdViewImpl.this.tag, "Ad with ad unit ID '" + MaxAdViewImpl.this.adUnitId + "' loaded after MaxAdView was destroyed. Destroying the ad.");
                }
                MaxAdViewImpl.this.sdk.m9162Cy().destroyAd(maxAd);
                return;
            }
            C1820x c1820x2 = MaxAdViewImpl.this.logger;
            if (C1820x.m10022Fn()) {
                MaxAdViewImpl.this.logger.m10033f(MaxAdViewImpl.this.tag, "Successfully pre-cached ad for refresh");
            }
            MaxAdViewImpl.this.m7326c(maxAd);
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdLoadFailed(String str, MaxError maxError) {
            C1820x c1820x = MaxAdViewImpl.this.logger;
            if (C1820x.m10022Fn()) {
                MaxAdViewImpl.this.logger.m10033f(MaxAdViewImpl.this.tag, "Failed to precache ad for refresh with error code: " + maxError.getCode());
            }
            MaxAdViewImpl.this.m7321b(maxError);
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("MaxAdView{adUnitId='");
        sb.append(this.adUnitId);
        sb.append("', adListener=");
        sb.append(this.adListener == this.amO ? "this" : this.adListener);
        sb.append(", isDestroyed=");
        sb.append(m7338ur());
        sb.append(AbstractJsonLexerKt.END_OBJ);
        return sb.toString();
    }
}
