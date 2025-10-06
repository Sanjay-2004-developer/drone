package com.applovin.impl.mediation.ads;

import android.app.Activity;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import com.amazon.aps.shared.util.APSSharedUtil;
import com.applovin.impl.mediation.C1560b;
import com.applovin.impl.mediation.C1579d;
import com.applovin.impl.mediation.C1641i;
import com.applovin.impl.mediation.MaxErrorImpl;
import com.applovin.impl.mediation.ads.AbstractC1558a;
import com.applovin.impl.mediation.ads.MaxFullscreenAdImpl;
import com.applovin.impl.mediation.p077b.AbstractC1561a;
import com.applovin.impl.mediation.p077b.C1563c;
import com.applovin.impl.sdk.C1703b;
import com.applovin.impl.sdk.C1752f;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1787r;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.p101ad.InterfaceC1696g;
import com.applovin.impl.sdk.p103c.C1708a;
import com.applovin.impl.sdk.p105e.C1724ab;
import com.applovin.impl.sdk.p105e.C1742q;
import com.applovin.impl.sdk.utils.AbstractC1812u;
import com.applovin.impl.sdk.utils.AppLovinSdkExtraParameterKey;
import com.applovin.impl.sdk.utils.C1800i;
import com.applovin.impl.sdk.utils.C1804m;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxAdListener;
import com.applovin.mediation.MaxAdRevenueListener;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.MaxReward;
import com.applovin.mediation.MaxRewardedAdListener;
import com.applovin.mediation.adapter.MaxAdapterError;
import com.applovin.sdk.AppLovinSdkUtils;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes.dex */
public class MaxFullscreenAdImpl extends AbstractC1558a implements C1703b.a, C1752f.a {
    private final Object amY;
    private final InterfaceC1552a anm;
    private final C1560b ann;
    private C1563c ano;
    private EnumC1554c anp;
    private final AtomicBoolean anq;
    private final AtomicBoolean anr;
    private boolean ans;
    private boolean ant;
    private WeakReference<Activity> anu;
    private WeakReference<ViewGroup> anv;
    private WeakReference<Lifecycle> anw;
    protected final C1553b listenerWrapper;

    /* renamed from: com.applovin.impl.mediation.ads.MaxFullscreenAdImpl$a */
    public interface InterfaceC1552a {
        Activity getActivity();
    }

    /* renamed from: com.applovin.impl.mediation.ads.MaxFullscreenAdImpl$c */
    public enum EnumC1554c {
        IDLE,
        LOADING,
        READY,
        SHOWING,
        DESTROYED
    }

    public MaxFullscreenAdImpl(String str, MaxAdFormat maxAdFormat, InterfaceC1552a interfaceC1552a, String str2, C1760n c1760n) {
        super(str, maxAdFormat, str2, c1760n);
        this.amY = new Object();
        this.ano = null;
        this.anp = EnumC1554c.IDLE;
        this.anq = new AtomicBoolean();
        this.anr = new AtomicBoolean();
        this.anu = new WeakReference<>(null);
        this.anv = new WeakReference<>(null);
        this.anw = new WeakReference<>(null);
        this.anm = interfaceC1552a;
        this.listenerWrapper = new C1553b();
        this.ann = new C1560b(c1760n);
        c1760n.m9159Cv().m8970a(this);
        C1820x.m10019D(str2, "Created new " + str2 + " (" + this + ")");
    }

    public boolean isReady() {
        boolean z;
        synchronized (this.amY) {
            C1563c c1563c = this.ano;
            z = c1563c != null && c1563c.isReady() && this.anp == EnumC1554c.READY;
        }
        if (!z) {
            this.sdk.m9143Cf().m9607cG(this.adUnitId);
        }
        return z;
    }

    @Override // com.applovin.impl.mediation.ads.AbstractC1558a
    public void destroy() {
        m7342a(EnumC1554c.DESTROYED, new Runnable() { // from class: com.applovin.impl.mediation.ads.MaxFullscreenAdImpl$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                MaxFullscreenAdImpl.this.m7366uw();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: uw */
    public /* synthetic */ void m7366uw() {
        synchronized (this.amY) {
            if (this.ano != null) {
                C1820x c1820x = this.logger;
                if (C1820x.m10022Fn()) {
                    this.logger.m10033f(this.tag, "Destroying ad for '" + this.adUnitId + "'; current ad: " + this.ano + APSSharedUtil.TRUNCATE_SEPARATOR);
                }
                this.sdk.m9162Cy().destroyAd(this.ano);
            }
        }
        this.sdk.m9159Cv().m8971b(this);
        this.ann.m7397tS();
        super.destroy();
    }

    public void loadAd(Activity activity) {
        loadAd(activity, C1579d.a.PUBLISHER_INITIATED);
    }

    public void loadAd(final Activity activity, final C1579d.a aVar) {
        C1820x c1820x = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10033f(this.tag, "Loading ad for '" + this.adUnitId + "'...");
        }
        if (this.anp == EnumC1554c.DESTROYED) {
            boolean m9946b = AbstractC1812u.m9946b(C1760n.getApplicationContext(), this.sdk);
            this.sdk.m9156Cs().m9558a(C1787r.a.INTEGRATION_ERROR, "attemptingToLoadDestroyedAd", "debug=" + m9946b);
            if (m9946b) {
                throw new IllegalStateException("Failed to load new ad - this instance is already destroyed for ad unit ID: " + this.adUnitId);
            }
        }
        if (isReady()) {
            C1820x c1820x2 = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10033f(this.tag, "An ad is already loaded for '" + this.adUnitId + "'");
            }
            C1820x c1820x3 = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10033f(this.tag, "MaxAdListener.onAdLoaded(ad=" + this.ano + "), listener=" + this.adListener);
            }
            C1804m.m9719a(this.adListener, (MaxAd) this.ano, true, true);
            return;
        }
        m7342a(EnumC1554c.LOADING, new Runnable() { // from class: com.applovin.impl.mediation.ads.MaxFullscreenAdImpl$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                MaxFullscreenAdImpl.this.m7341a(activity, aVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v3, types: [android.content.Context] */
    /* renamed from: a */
    public /* synthetic */ void m7341a(Activity activity, C1579d.a aVar) {
        Activity activity2 = activity;
        if (activity == null) {
            if (this.sdk.m9134CF() != null) {
                activity2 = this.sdk.m9134CF();
            } else {
                activity2 = C1760n.getApplicationContext();
            }
        }
        this.sdk.m9162Cy().loadAd(this.adUnitId, null, this.adFormat, aVar, this.localExtraParameters, this.extraParameters, activity2, this.listenerWrapper);
    }

    public void showAd(final String str, final String str2, final Activity activity) {
        List<String> m8092xk = this.sdk.m9133CE().m8092xk();
        if (this.sdk.m9133CE().m8091xj() && m8092xk != null && !m8092xk.contains(this.ano.m7484yA())) {
            final String str3 = "Attempting to show ad from <" + this.ano.m7484yA() + "> which is not in the list of selected ad networks " + m8092xk;
            C1820x.m10024H(this.tag, str3);
            m7342a(EnumC1554c.IDLE, new Runnable() { // from class: com.applovin.impl.mediation.ads.MaxFullscreenAdImpl$$ExternalSyntheticLambda5
                @Override // java.lang.Runnable
                public final void run() {
                    MaxFullscreenAdImpl.this.m7352bE(str3);
                }
            });
            return;
        }
        if (activity == null) {
            activity = this.sdk.m9134CF();
        }
        if (m7348a(activity, str)) {
            m7342a(EnumC1554c.SHOWING, new Runnable() { // from class: com.applovin.impl.mediation.ads.MaxFullscreenAdImpl$$ExternalSyntheticLambda6
                @Override // java.lang.Runnable
                public final void run() {
                    MaxFullscreenAdImpl.this.m7346a(str, str2, activity);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: bE */
    public /* synthetic */ void m7352bE(String str) {
        C1563c c1563c = this.ano;
        m7355d(c1563c);
        MaxErrorImpl maxErrorImpl = new MaxErrorImpl(MaxAdapterError.ERROR_CODE_AD_DISPLAY_FAILED, str);
        C1820x c1820x = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10033f(this.tag, "MaxAdListener.onAdDisplayFailed(ad=" + c1563c + ", error=" + maxErrorImpl + "), listener=" + this.adListener);
        }
        C1804m.m9716a(this.adListener, (MaxAd) c1563c, (MaxError) maxErrorImpl, true, true);
        this.sdk.m9162Cy().processAdDisplayErrorPostbackForUserError(maxErrorImpl, c1563c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m7346a(String str, String str2, Activity activity) {
        m7362s(str, str2);
        this.ans = false;
        this.anu = new WeakReference<>(activity);
        this.sdk.m9162Cy().showFullscreenAd(this.ano, activity, this.listenerWrapper);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showAd() {
        Activity activity = this.anu.get();
        if (activity == null) {
            activity = this.sdk.m9134CF();
        }
        Activity activity2 = activity;
        if (this.ans) {
            showAd(this.ano.getPlacement(), this.ano.m7489yG(), this.anv.get(), this.anw.get(), activity2);
        } else {
            showAd(this.ano.getPlacement(), this.ano.m7489yG(), activity2);
        }
    }

    public void showAd(final String str, final String str2, final ViewGroup viewGroup, final Lifecycle lifecycle, Activity activity) {
        if (viewGroup == null || lifecycle == null) {
            C1820x.m10024H(this.tag, "Attempting to show ad with null containerView or lifecycle.");
            MaxErrorImpl maxErrorImpl = new MaxErrorImpl(-1, "Attempting to show ad with null containerView or lifecycle.");
            C1820x c1820x = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10033f(this.tag, "MaxAdListener.onAdDisplayFailed(ad=" + this.ano + ", error=" + maxErrorImpl + "), listener=" + this.adListener);
            }
            C1804m.m9716a(this.adListener, (MaxAd) this.ano, (MaxError) maxErrorImpl, true, true);
            this.sdk.m9162Cy().processAdDisplayErrorPostbackForUserError(maxErrorImpl, this.ano);
            return;
        }
        if (!viewGroup.isShown() && ((Boolean) this.sdk.m9165a(C1708a.aJY)).booleanValue()) {
            C1820x.m10024H(this.tag, "Attempting to show ad when containerView and/or its ancestors are not visible");
            MaxErrorImpl maxErrorImpl2 = new MaxErrorImpl(-1, "Attempting to show ad when containerView and/or its ancestors are not visible");
            C1804m.m9716a(this.adListener, (MaxAd) this.ano, (MaxError) maxErrorImpl2, true, true);
            this.sdk.m9162Cy().processAdDisplayErrorPostbackForUserError(maxErrorImpl2, this.ano);
            return;
        }
        List<String> m8092xk = this.sdk.m9133CE().m8092xk();
        if (this.sdk.m9133CE().m8091xj() && m8092xk != null && !m8092xk.contains(this.ano.m7484yA())) {
            final String str3 = "Attempting to show ad from <" + this.ano.m7484yA() + "> which is not in the list of selected ad networks " + m8092xk;
            C1820x.m10024H(this.tag, str3);
            m7342a(EnumC1554c.IDLE, new Runnable() { // from class: com.applovin.impl.mediation.ads.MaxFullscreenAdImpl$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    MaxFullscreenAdImpl.this.m7351bD(str3);
                }
            });
            return;
        }
        if (activity == null) {
            activity = this.sdk.m9134CF();
        }
        final Activity activity2 = activity;
        if (m7348a(activity2, str)) {
            m7342a(EnumC1554c.SHOWING, new Runnable() { // from class: com.applovin.impl.mediation.ads.MaxFullscreenAdImpl$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    MaxFullscreenAdImpl.this.m7347a(str, str2, activity2, viewGroup, lifecycle);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: bD */
    public /* synthetic */ void m7351bD(String str) {
        C1563c c1563c = this.ano;
        m7355d(c1563c);
        MaxErrorImpl maxErrorImpl = new MaxErrorImpl(MaxAdapterError.ERROR_CODE_AD_DISPLAY_FAILED, str);
        C1820x c1820x = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10033f(this.tag, "MaxAdListener.onAdDisplayFailed(ad=" + c1563c + ", error=" + maxErrorImpl + "), listener=" + this.adListener);
        }
        C1804m.m9716a(this.adListener, (MaxAd) c1563c, (MaxError) maxErrorImpl, true, true);
        this.sdk.m9162Cy().processAdDisplayErrorPostbackForUserError(maxErrorImpl, c1563c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m7347a(String str, String str2, Activity activity, ViewGroup viewGroup, Lifecycle lifecycle) {
        m7362s(str, str2);
        this.ans = true;
        this.anu = new WeakReference<>(activity);
        this.anv = new WeakReference<>(viewGroup);
        this.anw = new WeakReference<>(lifecycle);
        this.sdk.m9162Cy().showFullscreenAd(this.ano, viewGroup, lifecycle, activity, this.listenerWrapper);
    }

    /* renamed from: a */
    private boolean m7348a(Activity activity, String str) {
        if (activity == null && MaxAdFormat.APP_OPEN != this.adFormat) {
            throw new IllegalArgumentException("Attempting to show ad without a valid activity.");
        }
        if (this.anp == EnumC1554c.DESTROYED) {
            boolean m9946b = AbstractC1812u.m9946b(C1760n.getApplicationContext(), this.sdk);
            this.sdk.m9156Cs().m9558a(C1787r.a.INTEGRATION_ERROR, "attemptingToShowDestroyedAd", "debug=" + m9946b);
            if (m9946b) {
                throw new IllegalStateException("Attempting to show ad that is destroyed for ad unit ID: " + this.adUnitId);
            }
        }
        if (!isReady()) {
            String str2 = "Attempting to show ad before it is ready - please check ad readiness using " + this.tag + "#isReady()";
            C1820x.m10024H(this.tag, str2);
            MaxErrorImpl maxErrorImpl = new MaxErrorImpl(-24, str2);
            C1641i c1641i = new C1641i(this.adUnitId, this.adFormat, str);
            C1820x c1820x = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10033f(this.tag, "MaxAdListener.onAdDisplayFailed(ad=" + c1641i + ", error=" + maxErrorImpl + "), listener=" + this.adListener);
            }
            C1804m.m9716a(this.adListener, (MaxAd) c1641i, (MaxError) maxErrorImpl, true, true);
            if (this.ano != null) {
                this.sdk.m9162Cy().processAdDisplayErrorPostbackForUserError(maxErrorImpl, this.ano);
            }
            return false;
        }
        Long l2 = (Long) this.sdk.m9165a(C1708a.aJM);
        Long l3 = (Long) this.sdk.m9165a(C1708a.aJG);
        if (l2.longValue() > 0 && (this.ano.getTimeToLiveMillis() < l3.longValue() || this.anq.get())) {
            this.anr.set(true);
            this.sdk.m9106BO().m8930a(new C1724ab(this.sdk, "handleShowOnLoadTimeoutError", new Runnable() { // from class: com.applovin.impl.mediation.ads.MaxFullscreenAdImpl$$ExternalSyntheticLambda4
                @Override // java.lang.Runnable
                public final void run() {
                    MaxFullscreenAdImpl.this.m7365uv();
                }
            }), C1742q.b.BACKGROUND, l2.longValue());
            return false;
        }
        if (AbstractC1812u.m9934ai(C1760n.getApplicationContext()) != 0 && this.sdk.getSettings().shouldFailAdDisplayIfDontKeepActivitiesIsEnabled()) {
            if (AbstractC1812u.m9946b(C1760n.getApplicationContext(), this.sdk)) {
                throw new IllegalStateException("Ad failed to display! Please disable the \"Don't Keep Activities\" setting in your developer settings!");
            }
            if (((Boolean) this.sdk.m9165a(C1708a.aJX)).booleanValue()) {
                C1820x.m10024H(this.tag, "Ad failed to display! Please disable the \"Don't Keep Activities\" setting in your developer settings!");
                MaxErrorImpl maxErrorImpl2 = new MaxErrorImpl(-5602, "Ad failed to display! Please disable the \"Don't Keep Activities\" setting in your developer settings!");
                C1820x c1820x2 = this.logger;
                if (C1820x.m10022Fn()) {
                    this.logger.m10033f(this.tag, "MaxAdListener.onAdDisplayFailed(ad=" + this.ano + ", error=" + maxErrorImpl2 + "), listener=" + this.adListener);
                }
                C1804m.m9716a(this.adListener, (MaxAd) this.ano, (MaxError) maxErrorImpl2, true, true);
                this.sdk.m9162Cy().processAdDisplayErrorPostbackForUserError(maxErrorImpl2, this.ano);
                return false;
            }
        }
        if (this.sdk.m9143Cf().m9601Fb() || this.sdk.m9143Cf().m9602Fc()) {
            C1820x.m10024H(this.tag, "Attempting to show ad when another fullscreen ad is already showing");
            MaxErrorImpl maxErrorImpl3 = new MaxErrorImpl(-23, "Attempting to show ad when another fullscreen ad is already showing");
            C1820x c1820x3 = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10033f(this.tag, "MaxAdListener.onAdDisplayFailed(ad=" + this.ano + ", error=" + maxErrorImpl3 + "), listener=" + this.adListener);
            }
            C1804m.m9716a(this.adListener, (MaxAd) this.ano, (MaxError) maxErrorImpl3, true, true);
            this.sdk.m9162Cy().processAdDisplayErrorPostbackForUserError(maxErrorImpl3, this.ano);
            return false;
        }
        if (((Boolean) this.sdk.m9165a(C1708a.aJE)).booleanValue() && !C1800i.m9685aa(C1760n.getApplicationContext())) {
            C1820x.m10024H(this.tag, "Attempting to show ad with no internet connection");
            MaxErrorImpl maxErrorImpl4 = new MaxErrorImpl(-1009);
            C1820x c1820x4 = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10033f(this.tag, "MaxAdListener.onAdDisplayFailed(ad=" + this.ano + ", error=" + maxErrorImpl4 + "), listener=" + this.adListener);
            }
            C1804m.m9716a(this.adListener, (MaxAd) this.ano, (MaxError) maxErrorImpl4, true, true);
            this.sdk.m9162Cy().processAdDisplayErrorPostbackForUserError(maxErrorImpl4, this.ano);
            return false;
        }
        String str3 = this.sdk.getSettings().getExtraParameters().get(AppLovinSdkExtraParameterKey.BLOCK_FULLSCREEN_ADS_SHOWING_IF_ACTIVITY_FINISHING);
        if ((!(StringUtils.isValidString(str3) && Boolean.valueOf(str3).booleanValue()) && !((Boolean) this.sdk.m9165a(C1708a.aJF)).booleanValue()) || activity == null || !activity.isFinishing()) {
            return true;
        }
        C1820x.m10024H(this.tag, "Attempting to show ad when activity is finishing");
        MaxErrorImpl maxErrorImpl5 = new MaxErrorImpl(-5601, "Attempting to show ad when activity is finishing");
        C1820x c1820x5 = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10033f(this.tag, "MaxAdListener.onAdDisplayFailed(ad=" + this.ano + ", error=" + maxErrorImpl5 + "), listener=" + this.adListener);
        }
        C1804m.m9716a(this.adListener, (MaxAd) this.ano, (MaxError) maxErrorImpl5, true, true);
        this.sdk.m9162Cy().processAdDisplayErrorPostbackForUserError(maxErrorImpl5, this.ano);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: uv */
    public /* synthetic */ void m7365uv() {
        if (this.anr.compareAndSet(true, false)) {
            C1820x.m10024H(this.tag, "Failed to show an ad. Failed to load an ad in time to show.");
            this.sdk.m9143Cf().m9607cG(this.adUnitId);
            MaxErrorImpl maxErrorImpl = new MaxErrorImpl(-24, "Failed to show an ad. Failed to load an ad in time to show.");
            C1641i c1641i = new C1641i(this.adUnitId, this.adFormat, this.ano.getPlacement());
            C1820x c1820x = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10033f(this.tag, "MaxAdListener.onAdDisplayFailed(ad=" + c1641i + ", error=" + maxErrorImpl + "), listener=" + this.adListener);
            }
            C1804m.m9716a(this.adListener, (MaxAd) c1641i, (MaxError) maxErrorImpl, true, true);
            if (this.ano != null) {
                this.sdk.m9162Cy().processAdDisplayErrorPostbackForUserError(maxErrorImpl, this.ano);
            }
        }
    }

    /* renamed from: s */
    private void m7362s(String str, String str2) {
        this.ann.m7395b(this.ano);
        this.ano.setPlacement(str);
        this.ano.setCustomData(str2);
        this.sdk.m9152Co().m6732V(this.ano);
        C1820x c1820x = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10033f(this.tag, "Showing ad for '" + this.adUnitId + "'; loaded ad: " + this.ano + APSSharedUtil.TRUNCATE_SEPARATOR);
        }
        m7389g(this.ano);
    }

    /* renamed from: ut */
    private void m7363ut() {
        C1563c c1563c;
        synchronized (this.amY) {
            c1563c = this.ano;
            this.ano = null;
        }
        this.sdk.m9162Cy().destroyAd(c1563c);
    }

    @Override // com.applovin.impl.sdk.C1703b.a
    public void onAdExpired(InterfaceC1696g interfaceC1696g) {
        C1820x c1820x = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10033f(this.tag, "Ad expired " + getAdUnitId());
        }
        this.anq.set(true);
        InterfaceC1552a interfaceC1552a = this.anm;
        Activity activity = interfaceC1552a != null ? interfaceC1552a.getActivity() : null;
        if (activity == null && (activity = this.sdk.m9104BM().m8419Az()) == null) {
            m7364uu();
            this.listenerWrapper.onAdLoadFailed(this.adUnitId, MaxAdapterError.MISSING_ACTIVITY);
        } else {
            this.extraParameters.put("expired_ad_ad_unit_id", getAdUnitId());
            this.sdk.m9162Cy().loadAd(this.adUnitId, null, this.adFormat, C1579d.a.EXPIRED, this.localExtraParameters, this.extraParameters, activity, this.listenerWrapper);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public void m7361i(C1563c c1563c) {
        if (this.sdk.m9139Cb().m8659a(c1563c, this)) {
            C1820x c1820x = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10033f(this.tag, "Handle ad loaded for regular ad: " + c1563c);
            }
            this.ano = c1563c;
            return;
        }
        C1820x c1820x2 = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10033f(this.tag, "Loaded an expired ad, running expire logic...");
        }
        onAdExpired(c1563c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: uu */
    public void m7364uu() {
        C1563c c1563c;
        if (this.anq.compareAndSet(true, false)) {
            synchronized (this.amY) {
                c1563c = this.ano;
                this.ano = null;
            }
            this.sdk.m9162Cy().destroyAd(c1563c);
            this.extraParameters.remove("expired_ad_ad_unit_id");
        }
    }

    @Override // com.applovin.impl.sdk.C1752f.a
    public void onCreativeIdGenerated(String str, String str2) {
        C1563c c1563c = this.ano;
        if (c1563c == null || !c1563c.m7406xA().equalsIgnoreCase(str)) {
            return;
        }
        this.ano.m7402bV(str2);
        C1804m.m9728a(this.adReviewListener, str2, this.ano);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0179 A[Catch: all -> 0x01d4, TryCatch #0 {, blocks: (B:4:0x0013, B:6:0x0019, B:10:0x0179, B:12:0x0181, B:13:0x01a3, B:14:0x01cb, B:23:0x01a6, B:25:0x01ae, B:26:0x001f, B:29:0x0025, B:31:0x0029, B:33:0x0031, B:35:0x0039, B:36:0x004d, B:38:0x0051, B:41:0x0057, B:43:0x005b, B:44:0x0065, B:47:0x006b, B:49:0x006f, B:50:0x0077, B:53:0x007d, B:55:0x0085, B:56:0x0099, B:58:0x009d, B:61:0x00a3, B:63:0x00a7, B:64:0x00af, B:66:0x00b3, B:68:0x00bb, B:69:0x00c5, B:72:0x00cb, B:75:0x00d1, B:77:0x00d9, B:78:0x00ee, B:80:0x00f2, B:83:0x00f8, B:85:0x00fc, B:86:0x0105, B:88:0x0109, B:90:0x0111, B:91:0x011c, B:93:0x0120, B:94:0x0129, B:97:0x012e, B:99:0x0136, B:100:0x014b, B:102:0x014f, B:103:0x0158, B:105:0x0160), top: B:3:0x0013 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x01a6 A[Catch: all -> 0x01d4, TryCatch #0 {, blocks: (B:4:0x0013, B:6:0x0019, B:10:0x0179, B:12:0x0181, B:13:0x01a3, B:14:0x01cb, B:23:0x01a6, B:25:0x01ae, B:26:0x001f, B:29:0x0025, B:31:0x0029, B:33:0x0031, B:35:0x0039, B:36:0x004d, B:38:0x0051, B:41:0x0057, B:43:0x005b, B:44:0x0065, B:47:0x006b, B:49:0x006f, B:50:0x0077, B:53:0x007d, B:55:0x0085, B:56:0x0099, B:58:0x009d, B:61:0x00a3, B:63:0x00a7, B:64:0x00af, B:66:0x00b3, B:68:0x00bb, B:69:0x00c5, B:72:0x00cb, B:75:0x00d1, B:77:0x00d9, B:78:0x00ee, B:80:0x00f2, B:83:0x00f8, B:85:0x00fc, B:86:0x0105, B:88:0x0109, B:90:0x0111, B:91:0x011c, B:93:0x0120, B:94:0x0129, B:97:0x012e, B:99:0x0136, B:100:0x014b, B:102:0x014f, B:103:0x0158, B:105:0x0160), top: B:3:0x0013 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m7342a(com.applovin.impl.mediation.ads.MaxFullscreenAdImpl.EnumC1554c r13, java.lang.Runnable r14) {
        /*
            Method dump skipped, instructions count: 471
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.mediation.ads.MaxFullscreenAdImpl.m7342a(com.applovin.impl.mediation.ads.MaxFullscreenAdImpl$c, java.lang.Runnable):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m7355d(MaxAd maxAd) {
        this.sdk.m9139Cb().m8657a((C1563c) maxAd);
        this.ann.m7397tS();
        m7363ut();
        this.sdk.m9131CC().m10040m((AbstractC1561a) maxAd);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.tag);
        sb.append("{adUnitId='");
        sb.append(this.adUnitId);
        sb.append("', adListener=");
        sb.append(this.adListener == this.anm ? "this" : this.adListener);
        sb.append(", revenueListener=");
        sb.append(this.revenueListener);
        sb.append(", requestListener");
        sb.append(this.requestListener);
        sb.append(", adReviewListener");
        sb.append(this.adReviewListener);
        sb.append(", isReady=");
        sb.append(isReady());
        sb.append(AbstractJsonLexerKt.END_OBJ);
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.applovin.impl.mediation.ads.MaxFullscreenAdImpl$b */
    class C1553b implements AbstractC1558a.a, MaxAdListener, MaxAdRevenueListener, MaxRewardedAdListener {
        private C1553b() {
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdLoaded(final MaxAd maxAd) {
            C1563c c1563c;
            synchronized (MaxFullscreenAdImpl.this.amY) {
                c1563c = MaxFullscreenAdImpl.this.ano;
            }
            MaxFullscreenAdImpl.this.sdk.m9143Cf().m9609cI(MaxFullscreenAdImpl.this.adUnitId);
            MaxFullscreenAdImpl.this.m7361i((C1563c) maxAd);
            if (!MaxFullscreenAdImpl.this.anq.compareAndSet(true, false)) {
                MaxFullscreenAdImpl.this.m7342a(EnumC1554c.READY, new Runnable() { // from class: com.applovin.impl.mediation.ads.MaxFullscreenAdImpl$b$$ExternalSyntheticLambda2
                    @Override // java.lang.Runnable
                    public final void run() {
                        MaxFullscreenAdImpl.C1553b.this.m7370f(maxAd);
                    }
                });
                return;
            }
            MaxFullscreenAdImpl.this.extraParameters.remove("expired_ad_ad_unit_id");
            if (MaxFullscreenAdImpl.this.anr.compareAndSet(true, false)) {
                MaxFullscreenAdImpl.this.showAd();
            }
            C1820x c1820x = MaxFullscreenAdImpl.this.logger;
            if (C1820x.m10022Fn()) {
                MaxFullscreenAdImpl.this.logger.m10033f(MaxFullscreenAdImpl.this.tag, "MaxAdListener.onExpiredAdReloaded(expiredAd=" + c1563c + ", newAd=" + maxAd + "), listener=" + MaxFullscreenAdImpl.this.expirationListener);
            }
            C1804m.m9712a(MaxFullscreenAdImpl.this.expirationListener, (MaxAd) c1563c, maxAd, true, true);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: f */
        public /* synthetic */ void m7370f(MaxAd maxAd) {
            if (MaxFullscreenAdImpl.this.ant) {
                MaxFullscreenAdImpl.this.showAd();
                return;
            }
            C1820x c1820x = MaxFullscreenAdImpl.this.logger;
            if (C1820x.m10022Fn()) {
                MaxFullscreenAdImpl.this.logger.m10033f(MaxFullscreenAdImpl.this.tag, "MaxAdListener.onAdLoaded(ad=" + maxAd + "), listener=" + MaxFullscreenAdImpl.this.adListener);
            }
            C1804m.m9719a(MaxFullscreenAdImpl.this.adListener, maxAd, true, true);
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdLoadFailed(final String str, final MaxError maxError) {
            MaxFullscreenAdImpl.this.m7364uu();
            MaxFullscreenAdImpl.this.m7342a(EnumC1554c.IDLE, new Runnable() { // from class: com.applovin.impl.mediation.ads.MaxFullscreenAdImpl$b$$ExternalSyntheticLambda4
                @Override // java.lang.Runnable
                public final void run() {
                    MaxFullscreenAdImpl.C1553b.this.m7368b(str, maxError);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public /* synthetic */ void m7368b(String str, MaxError maxError) {
            C1820x c1820x = MaxFullscreenAdImpl.this.logger;
            if (C1820x.m10022Fn()) {
                MaxFullscreenAdImpl.this.logger.m10033f(MaxFullscreenAdImpl.this.tag, "MaxAdListener.onAdLoadFailed(adUnitId=" + str + ", error=" + maxError + "), listener=" + MaxFullscreenAdImpl.this.adListener);
            }
            C1804m.m9722a(MaxFullscreenAdImpl.this.adListener, str, maxError, true, true);
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdDisplayed(MaxAd maxAd) {
            MaxFullscreenAdImpl.this.ant = false;
            MaxFullscreenAdImpl.this.sdk.m9139Cb().m8657a((C1563c) maxAd);
            C1820x c1820x = MaxFullscreenAdImpl.this.logger;
            if (C1820x.m10022Fn()) {
                MaxFullscreenAdImpl.this.logger.m10033f(MaxFullscreenAdImpl.this.tag, "MaxAdListener.onAdDisplayed(ad=" + maxAd + "), listener=" + MaxFullscreenAdImpl.this.adListener);
            }
            C1804m.m9758b(MaxFullscreenAdImpl.this.adListener, maxAd, true, true);
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdHidden(final MaxAd maxAd) {
            MaxFullscreenAdImpl.this.ant = false;
            MaxFullscreenAdImpl.this.m7342a(EnumC1554c.IDLE, new Runnable() { // from class: com.applovin.impl.mediation.ads.MaxFullscreenAdImpl$b$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    MaxFullscreenAdImpl.C1553b.this.m7369e(maxAd);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: e */
        public /* synthetic */ void m7369e(MaxAd maxAd) {
            MaxFullscreenAdImpl.this.m7355d(maxAd);
            C1820x c1820x = MaxFullscreenAdImpl.this.logger;
            if (C1820x.m10022Fn()) {
                MaxFullscreenAdImpl.this.logger.m10033f(MaxFullscreenAdImpl.this.tag, "MaxAdListener.onAdHidden(ad=" + maxAd + "), listener=" + MaxFullscreenAdImpl.this.adListener);
            }
            C1804m.m9777c(MaxFullscreenAdImpl.this.adListener, maxAd, true, true);
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdClicked(MaxAd maxAd) {
            C1820x c1820x = MaxFullscreenAdImpl.this.logger;
            if (C1820x.m10022Fn()) {
                MaxFullscreenAdImpl.this.logger.m10033f(MaxFullscreenAdImpl.this.tag, "MaxAdListener.onAdClicked(ad=" + maxAd + "), listener=" + MaxFullscreenAdImpl.this.adListener);
            }
            C1804m.m9783d(MaxFullscreenAdImpl.this.adListener, maxAd, true, true);
        }

        @Override // com.applovin.mediation.MaxAdRevenueListener
        public void onAdRevenuePaid(MaxAd maxAd) {
            C1820x c1820x = MaxFullscreenAdImpl.this.logger;
            if (C1820x.m10022Fn()) {
                MaxFullscreenAdImpl.this.logger.m10033f(MaxFullscreenAdImpl.this.tag, "MaxAdRevenueListener.onAdRevenuePaid(ad=" + maxAd + "), listener=" + MaxFullscreenAdImpl.this.revenueListener);
            }
            C1804m.m9726a(MaxFullscreenAdImpl.this.revenueListener, maxAd, true);
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdDisplayFailed(final MaxAd maxAd, final MaxError maxError) {
            final boolean z = MaxFullscreenAdImpl.this.ant;
            MaxFullscreenAdImpl.this.ant = false;
            final C1563c c1563c = (C1563c) maxAd;
            MaxFullscreenAdImpl.this.m7342a(EnumC1554c.IDLE, new Runnable() { // from class: com.applovin.impl.mediation.ads.MaxFullscreenAdImpl$b$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    MaxFullscreenAdImpl.C1553b.this.m7367a(maxAd, z, c1563c, maxError);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m7367a(MaxAd maxAd, boolean z, C1563c c1563c, MaxError maxError) {
            MaxFullscreenAdImpl.this.m7355d(maxAd);
            if (!z && c1563c.m7445yd() && MaxFullscreenAdImpl.this.sdk.m9132CD().m7621bw(MaxFullscreenAdImpl.this.adUnitId)) {
                AppLovinSdkUtils.runOnUiThread(true, new Runnable() { // from class: com.applovin.impl.mediation.ads.MaxFullscreenAdImpl$b$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        MaxFullscreenAdImpl.C1553b.this.m7371ux();
                    }
                });
                return;
            }
            C1820x c1820x = MaxFullscreenAdImpl.this.logger;
            if (C1820x.m10022Fn()) {
                MaxFullscreenAdImpl.this.logger.m10033f(MaxFullscreenAdImpl.this.tag, "MaxAdListener.onAdDisplayFailed(ad=" + maxAd + ", error=" + maxError + "), listener=" + MaxFullscreenAdImpl.this.adListener);
            }
            C1804m.m9716a(MaxFullscreenAdImpl.this.adListener, maxAd, maxError, true, true);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: ux */
        public /* synthetic */ void m7371ux() {
            MaxFullscreenAdImpl.this.ant = true;
            MaxFullscreenAdImpl.this.loadAd(MaxFullscreenAdImpl.this.anm != null ? MaxFullscreenAdImpl.this.anm.getActivity() : null);
        }

        @Override // com.applovin.mediation.MaxRewardedAdListener
        public void onRewardedVideoStarted(MaxAd maxAd) {
            C1820x c1820x = MaxFullscreenAdImpl.this.logger;
            if (C1820x.m10022Fn()) {
                MaxFullscreenAdImpl.this.logger.m10033f(MaxFullscreenAdImpl.this.tag, "MaxRewardedAdListener.onRewardedVideoStarted(ad=" + maxAd + "), listener=" + MaxFullscreenAdImpl.this.adListener);
            }
            C1804m.m9789e(MaxFullscreenAdImpl.this.adListener, maxAd, true, true);
        }

        @Override // com.applovin.mediation.MaxRewardedAdListener
        public void onRewardedVideoCompleted(MaxAd maxAd) {
            C1820x c1820x = MaxFullscreenAdImpl.this.logger;
            if (C1820x.m10022Fn()) {
                MaxFullscreenAdImpl.this.logger.m10033f(MaxFullscreenAdImpl.this.tag, "MaxRewardedAdListener.onRewardedVideoCompleted(ad=" + maxAd + "), listener=" + MaxFullscreenAdImpl.this.adListener);
            }
            C1804m.m9794f(MaxFullscreenAdImpl.this.adListener, maxAd, true, true);
        }

        @Override // com.applovin.mediation.MaxRewardedAdListener
        public void onUserRewarded(MaxAd maxAd, MaxReward maxReward) {
            C1820x c1820x = MaxFullscreenAdImpl.this.logger;
            if (C1820x.m10022Fn()) {
                MaxFullscreenAdImpl.this.logger.m10033f(MaxFullscreenAdImpl.this.tag, "MaxRewardedAdListener.onUserRewarded(ad=" + maxAd + ", reward=" + maxReward + "), listener=" + MaxFullscreenAdImpl.this.adListener);
            }
            C1804m.m9718a(MaxFullscreenAdImpl.this.adListener, maxAd, maxReward, true, true);
        }

        @Override // com.applovin.mediation.MaxAdRequestListener
        public void onAdRequestStarted(String str) {
            C1820x c1820x = MaxFullscreenAdImpl.this.logger;
            if (C1820x.m10022Fn()) {
                MaxFullscreenAdImpl.this.logger.m10033f(MaxFullscreenAdImpl.this.tag, "MaxAdRequestListener.onAdRequestStarted(adUnitId=" + str + "), listener=" + MaxFullscreenAdImpl.this.requestListener);
            }
            C1804m.m9724a(MaxFullscreenAdImpl.this.requestListener, str, true, true);
        }
    }
}
