package com.applovin.impl.mediation;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import com.amazon.aps.shared.util.APSSharedUtil;
import com.applovin.impl.mediation.C1639g;
import com.applovin.impl.mediation.MediationServiceImpl;
import com.applovin.impl.mediation.p077b.AbstractC1561a;
import com.applovin.impl.mediation.p077b.C1563c;
import com.applovin.impl.mediation.p077b.C1566f;
import com.applovin.impl.mediation.p077b.C1568h;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.p105e.AbstractRunnableC1729d;
import com.applovin.impl.sdk.p105e.C1742q;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxAdListener;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.MaxReward;
import com.applovin.mediation.adapter.MaxAdViewAdapter;
import com.applovin.mediation.adapter.MaxAdapter;
import com.applovin.mediation.adapter.MaxAdapterError;
import com.applovin.mediation.adapter.MaxAppOpenAdapter;
import com.applovin.mediation.adapter.MaxInterstitialAdViewAdapter;
import com.applovin.mediation.adapter.MaxInterstitialAdapter;
import com.applovin.mediation.adapter.MaxRewardedAdViewAdapter;
import com.applovin.mediation.adapter.MaxRewardedAdapter;
import com.applovin.mediation.adapter.MaxRewardedInterstitialAdapter;
import com.applovin.mediation.adapter.MaxSignalProvider;
import com.applovin.mediation.adapter.listeners.MaxAdViewAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxAppOpenAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxInterstitialAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxNativeAdAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxRewardedInterstitialAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxSignalCollectionListener;
import com.applovin.mediation.adapter.parameters.MaxAdapterInitializationParameters;
import com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters;
import com.applovin.mediation.adapter.parameters.MaxAdapterSignalCollectionParameters;
import com.applovin.mediation.adapters.MediationAdapterBase;
import com.applovin.mediation.nativeAds.MaxNativeAd;
import com.applovin.mediation.nativeAds.MaxNativeAdView;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.applovin.impl.mediation.g */
/* loaded from: classes.dex */
public class C1639g {
    private String adUnitId;
    private final C1566f ami;
    private final String amj;
    private MaxAdapter amk;
    private AbstractC1561a aml;
    private View amm;
    private MaxNativeAd amn;
    private MaxNativeAdView amo;
    private ViewGroup amp;
    private MaxAdapterResponseParameters amr;
    private final boolean amv;
    private final C1820x logger;
    private final String name;
    private final C1760n sdk;
    private final Handler acG = new Handler(Looper.getMainLooper());
    private final a amq = new a();
    private final AtomicBoolean ams = new AtomicBoolean(true);
    private final AtomicBoolean amt = new AtomicBoolean(false);
    private final AtomicBoolean amu = new AtomicBoolean(false);

    C1639g(C1566f c1566f, MaxAdapter maxAdapter, boolean z, C1760n c1760n) {
        if (c1566f == null) {
            throw new IllegalArgumentException("No adapter name specified");
        }
        if (maxAdapter == null) {
            throw new IllegalArgumentException("No adapter specified");
        }
        if (c1760n == null) {
            throw new IllegalArgumentException("No sdk specified");
        }
        this.name = c1566f.m7484yA();
        this.amk = maxAdapter;
        this.sdk = c1760n;
        this.logger = c1760n.m9105BN();
        this.ami = c1566f;
        this.amj = maxAdapter.getClass().getSimpleName();
        this.amv = z;
    }

    /* renamed from: a */
    void m8171a(final MaxAdapterInitializationParameters maxAdapterInitializationParameters, final Activity activity, final Runnable runnable) {
        m8147b("initialize", new Runnable() { // from class: com.applovin.impl.mediation.g$$ExternalSyntheticLambda18
            @Override // java.lang.Runnable
            public final void run() {
                C1639g.this.m8137a(runnable, maxAdapterInitializationParameters, activity);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m8137a(Runnable runnable, MaxAdapterInitializationParameters maxAdapterInitializationParameters, Activity activity) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (C1820x.m10022Fn()) {
            this.logger.m10033f("MediationAdapterWrapper", "Initializing " + this.amj + " on thread: " + Thread.currentThread() + " with 'run_on_ui_thread' value: " + this.ami.m7486yC());
        }
        this.amk.initialize(maxAdapterInitializationParameters, activity, new b(this.sdk, this.ami, elapsedRealtime, runnable));
    }

    /* renamed from: a */
    void m8174a(String str, AbstractC1561a abstractC1561a) {
        this.adUnitId = str;
        this.aml = abstractC1561a;
    }

    /* renamed from: ub */
    public View m8177ub() {
        return this.amm;
    }

    /* renamed from: uc */
    public MaxNativeAd m8178uc() {
        return this.amn;
    }

    /* renamed from: a */
    public void m8173a(MaxNativeAdView maxNativeAdView) {
        this.amo = maxNativeAdView;
    }

    /* renamed from: ud */
    public MaxNativeAdView m8179ud() {
        return this.amo;
    }

    /* renamed from: b */
    public void m8176b(ViewGroup viewGroup) {
        this.amp = viewGroup;
    }

    /* renamed from: ue */
    public ViewGroup m8180ue() {
        return this.amp;
    }

    public String getName() {
        return this.name;
    }

    /* renamed from: uf */
    public MediationServiceImpl.C1541a m8181uf() {
        return this.amq.amy;
    }

    /* renamed from: a */
    public void m8175a(String str, final MaxAdapterResponseParameters maxAdapterResponseParameters, final AbstractC1561a abstractC1561a, final Activity activity, MediationServiceImpl.C1541a c1541a) {
        final Runnable runnable;
        if (abstractC1561a == null) {
            throw new IllegalArgumentException("No mediated ad specified");
        }
        if (!this.ams.get()) {
            String str2 = "Mediation adapter '" + this.amj + "' was disabled due to earlier failures. Loading ads with this adapter is disabled.";
            C1820x.m10024H("MediationAdapterWrapper", str2);
            c1541a.onAdLoadFailed(str, new MaxErrorImpl(-1, str2));
            return;
        }
        this.amr = maxAdapterResponseParameters;
        this.amq.m8194a(c1541a);
        final MaxAdFormat m7410xE = abstractC1561a.m7411xF() ? abstractC1561a.m7410xE() : abstractC1561a.getFormat();
        if (m7410xE == MaxAdFormat.INTERSTITIAL) {
            runnable = new Runnable() { // from class: com.applovin.impl.mediation.g$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    C1639g.this.m8160e(maxAdapterResponseParameters, activity);
                }
            };
        } else if (m7410xE == MaxAdFormat.APP_OPEN) {
            runnable = new Runnable() { // from class: com.applovin.impl.mediation.g$$ExternalSyntheticLambda4
                @Override // java.lang.Runnable
                public final void run() {
                    C1639g.this.m8157d(maxAdapterResponseParameters, activity);
                }
            };
        } else if (m7410xE == MaxAdFormat.REWARDED) {
            runnable = new Runnable() { // from class: com.applovin.impl.mediation.g$$ExternalSyntheticLambda5
                @Override // java.lang.Runnable
                public final void run() {
                    C1639g.this.m8153c(maxAdapterResponseParameters, activity);
                }
            };
        } else if (m7410xE == MaxAdFormat.REWARDED_INTERSTITIAL) {
            runnable = new Runnable() { // from class: com.applovin.impl.mediation.g$$ExternalSyntheticLambda6
                @Override // java.lang.Runnable
                public final void run() {
                    C1639g.this.m8144b(maxAdapterResponseParameters, activity);
                }
            };
        } else if (m7410xE == MaxAdFormat.NATIVE) {
            runnable = new Runnable() { // from class: com.applovin.impl.mediation.g$$ExternalSyntheticLambda7
                @Override // java.lang.Runnable
                public final void run() {
                    C1639g.this.m8134a(maxAdapterResponseParameters, activity);
                }
            };
        } else if (m7410xE.isAdViewAd()) {
            runnable = new Runnable() { // from class: com.applovin.impl.mediation.g$$ExternalSyntheticLambda8
                @Override // java.lang.Runnable
                public final void run() {
                    C1639g.this.m8135a(maxAdapterResponseParameters, m7410xE, activity);
                }
            };
        } else {
            throw new IllegalStateException("Failed to load " + abstractC1561a + ": " + abstractC1561a.getFormat() + " (" + abstractC1561a.m7410xE() + ") is not a supported ad format");
        }
        m8139a("load_ad", m7410xE, new Runnable() { // from class: com.applovin.impl.mediation.g$$ExternalSyntheticLambda9
            @Override // java.lang.Runnable
            public final void run() {
                C1639g.this.m8145b(runnable, abstractC1561a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public /* synthetic */ void m8160e(MaxAdapterResponseParameters maxAdapterResponseParameters, Activity activity) {
        ((MaxInterstitialAdapter) this.amk).loadInterstitialAd(maxAdapterResponseParameters, activity, this.amq);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public /* synthetic */ void m8157d(MaxAdapterResponseParameters maxAdapterResponseParameters, Activity activity) {
        ((MaxAppOpenAdapter) this.amk).loadAppOpenAd(maxAdapterResponseParameters, activity, this.amq);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public /* synthetic */ void m8153c(MaxAdapterResponseParameters maxAdapterResponseParameters, Activity activity) {
        ((MaxRewardedAdapter) this.amk).loadRewardedAd(maxAdapterResponseParameters, activity, this.amq);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m8144b(MaxAdapterResponseParameters maxAdapterResponseParameters, Activity activity) {
        ((MaxRewardedInterstitialAdapter) this.amk).loadRewardedInterstitialAd(maxAdapterResponseParameters, activity, this.amq);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m8134a(MaxAdapterResponseParameters maxAdapterResponseParameters, Activity activity) {
        ((MediationAdapterBase) this.amk).loadNativeAd(maxAdapterResponseParameters, activity, this.amq);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m8135a(MaxAdapterResponseParameters maxAdapterResponseParameters, MaxAdFormat maxAdFormat, Activity activity) {
        ((MaxAdViewAdapter) this.amk).loadAdViewAd(maxAdapterResponseParameters, maxAdFormat, activity, this.amq);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m8145b(Runnable runnable, AbstractC1561a abstractC1561a) {
        try {
            runnable.run();
        } catch (Throwable th) {
            String str = "Failed to start loading ad for " + this.name + " due to: " + th;
            C1820x.m10024H("MediationAdapterWrapper", str);
            this.amq.m8204a("load_ad", new MaxErrorImpl(-1, str));
            this.sdk.m9156Cs().m9562d("MediationAdapterWrapper", "load_ad:" + this.ami.m7482vt(), th);
            m8149bC("load_ad");
            this.sdk.m9160Cw().m8122a(this.ami.m7482vt(), "load_ad", this.aml);
        }
        if (this.amt.get()) {
            return;
        }
        long m7487yE = this.ami.m7487yE();
        if (m7487yE > 0) {
            if (C1820x.m10022Fn()) {
                this.logger.m10033f("MediationAdapterWrapper", "Setting timeout " + m7487yE + "ms. for " + abstractC1561a);
            }
            this.sdk.m9106BO().m8930a(new d(), C1742q.b.MEDIATION_TIMEOUT, m7487yE);
            return;
        }
        if (C1820x.m10022Fn()) {
            this.logger.m10033f("MediationAdapterWrapper", "Negative timeout set for " + abstractC1561a + ", not scheduling a timeout");
        }
    }

    /* renamed from: a */
    public void m8169a(final AbstractC1561a abstractC1561a, final Activity activity) {
        Runnable runnable;
        if (m8148b(abstractC1561a, activity)) {
            if (abstractC1561a.m7411xF()) {
                runnable = new Runnable() { // from class: com.applovin.impl.mediation.g$$ExternalSyntheticLambda11
                    @Override // java.lang.Runnable
                    public final void run() {
                        C1639g.this.m8152c(abstractC1561a, activity);
                    }
                };
            } else if (abstractC1561a.getFormat() == MaxAdFormat.INTERSTITIAL) {
                runnable = new Runnable() { // from class: com.applovin.impl.mediation.g$$ExternalSyntheticLambda12
                    @Override // java.lang.Runnable
                    public final void run() {
                        C1639g.this.m8162f(activity);
                    }
                };
            } else if (abstractC1561a.getFormat() == MaxAdFormat.APP_OPEN) {
                runnable = new Runnable() { // from class: com.applovin.impl.mediation.g$$ExternalSyntheticLambda13
                    @Override // java.lang.Runnable
                    public final void run() {
                        C1639g.this.m8159e(activity);
                    }
                };
            } else if (abstractC1561a.getFormat() == MaxAdFormat.REWARDED) {
                runnable = new Runnable() { // from class: com.applovin.impl.mediation.g$$ExternalSyntheticLambda14
                    @Override // java.lang.Runnable
                    public final void run() {
                        C1639g.this.m8156d(activity);
                    }
                };
            } else if (abstractC1561a.getFormat() == MaxAdFormat.REWARDED_INTERSTITIAL) {
                runnable = new Runnable() { // from class: com.applovin.impl.mediation.g$$ExternalSyntheticLambda15
                    @Override // java.lang.Runnable
                    public final void run() {
                        C1639g.this.m8151c(activity);
                    }
                };
            } else {
                throw new IllegalStateException("Failed to show " + abstractC1561a + ": " + abstractC1561a.getFormat() + " is not a supported ad format");
            }
            m8136a(runnable, abstractC1561a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public /* synthetic */ void m8152c(AbstractC1561a abstractC1561a, Activity activity) {
        this.sdk.m9163Cz().m7310a((C1563c) abstractC1561a, activity, this.amq);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public /* synthetic */ void m8162f(Activity activity) {
        ((MaxInterstitialAdapter) this.amk).showInterstitialAd(this.amr, activity, this.amq);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public /* synthetic */ void m8159e(Activity activity) {
        ((MaxAppOpenAdapter) this.amk).showAppOpenAd(this.amr, activity, this.amq);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public /* synthetic */ void m8156d(Activity activity) {
        ((MaxRewardedAdapter) this.amk).showRewardedAd(this.amr, activity, this.amq);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public /* synthetic */ void m8151c(Activity activity) {
        ((MaxRewardedInterstitialAdapter) this.amk).showRewardedInterstitialAd(this.amr, activity, this.amq);
    }

    /* renamed from: a */
    public void m8170a(AbstractC1561a abstractC1561a, final ViewGroup viewGroup, final Lifecycle lifecycle, final Activity activity) {
        Runnable runnable;
        if (m8148b(abstractC1561a, activity)) {
            if (abstractC1561a.getFormat() == MaxAdFormat.INTERSTITIAL) {
                runnable = new Runnable() { // from class: com.applovin.impl.mediation.g$$ExternalSyntheticLambda16
                    @Override // java.lang.Runnable
                    public final void run() {
                        C1639g.this.m8142b(viewGroup, lifecycle, activity);
                    }
                };
            } else if (abstractC1561a.getFormat() == MaxAdFormat.REWARDED) {
                runnable = new Runnable() { // from class: com.applovin.impl.mediation.g$$ExternalSyntheticLambda17
                    @Override // java.lang.Runnable
                    public final void run() {
                        C1639g.this.m8131a(viewGroup, lifecycle, activity);
                    }
                };
            } else {
                throw new IllegalStateException("Failed to show " + abstractC1561a + ": " + abstractC1561a.getFormat() + " is not a supported ad format");
            }
            m8136a(runnable, abstractC1561a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m8142b(ViewGroup viewGroup, Lifecycle lifecycle, Activity activity) {
        ((MaxInterstitialAdViewAdapter) this.amk).showInterstitialAd(this.amr, viewGroup, lifecycle, activity, this.amq);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m8131a(ViewGroup viewGroup, Lifecycle lifecycle, Activity activity) {
        ((MaxRewardedAdViewAdapter) this.amk).showRewardedAd(this.amr, viewGroup, lifecycle, activity, this.amq);
    }

    /* renamed from: b */
    private boolean m8148b(AbstractC1561a abstractC1561a, Activity activity) {
        if (abstractC1561a == null) {
            throw new IllegalArgumentException("No mediated ad specified");
        }
        if (abstractC1561a.m7408xC() == null) {
            C1820x.m10024H("MediationAdapterWrapper", "Adapter has been garbage collected");
            this.amq.m8205a("ad_show", new MaxErrorImpl(-1, "Adapter has been garbage collected"), (Bundle) null);
            return false;
        }
        if (abstractC1561a.m7408xC() != this) {
            throw new IllegalArgumentException("Mediated ad belongs to a different adapter");
        }
        if (activity == null && MaxAdFormat.APP_OPEN != abstractC1561a.getFormat()) {
            throw new IllegalArgumentException("No activity specified");
        }
        if (!this.ams.get()) {
            String str = "Mediation adapter '" + this.amj + "' is disabled. Showing ads with this adapter is disabled.";
            C1820x.m10024H("MediationAdapterWrapper", str);
            this.amq.m8205a("ad_show", new MaxErrorImpl(-1, str), (Bundle) null);
            return false;
        }
        if (m8182ug()) {
            return true;
        }
        throw new IllegalStateException("Mediation adapter '" + this.amj + "' does not have an ad loaded. Please load an ad first");
    }

    /* renamed from: a */
    private void m8136a(final Runnable runnable, AbstractC1561a abstractC1561a) {
        m8139a("show_ad", abstractC1561a.getFormat(), new Runnable() { // from class: com.applovin.impl.mediation.g$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                C1639g.this.m8164g(runnable);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public /* synthetic */ void m8164g(Runnable runnable) {
        try {
            runnable.run();
        } catch (Throwable th) {
            String str = "Failed to start displaying ad for " + this.name + " due to: " + th;
            C1820x.m10024H("MediationAdapterWrapper", str);
            this.amq.m8205a("show_ad", new MaxErrorImpl(-1, str), (Bundle) null);
            this.sdk.m9156Cs().m9562d("MediationAdapterWrapper", "show_ad:" + this.ami.m7482vt(), th);
            m8149bC("show_ad");
            this.sdk.m9160Cw().m8122a(this.ami.m7482vt(), "show_ad", this.aml);
        }
    }

    public boolean isEnabled() {
        return this.ams.get();
    }

    /* renamed from: ug */
    public boolean m8182ug() {
        return this.amt.get() && this.amu.get();
    }

    public String getSdkVersion() {
        MaxAdapter maxAdapter = this.amk;
        if (maxAdapter == null) {
            return null;
        }
        try {
            return maxAdapter.getSdkVersion();
        } catch (Throwable th) {
            C1820x.m10027e("MediationAdapterWrapper", "Failed to get adapter's SDK version for " + this.name, th);
            this.sdk.m9156Cs().m9562d("MediationAdapterWrapper", "sdk_version:" + this.ami.m7482vt(), th);
            m8149bC("sdk_version");
            this.sdk.m9160Cw().m8122a(this.ami.m7482vt(), "sdk_version", this.aml);
            return null;
        }
    }

    public String getAdapterVersion() {
        MaxAdapter maxAdapter = this.amk;
        if (maxAdapter == null) {
            return null;
        }
        try {
            return maxAdapter.getAdapterVersion();
        } catch (Throwable th) {
            C1820x.m10027e("MediationAdapterWrapper", "Failed to get adapter version for " + this.name, th);
            this.sdk.m9156Cs().m9562d("MediationAdapterWrapper", "adapter_version:" + this.ami.m7482vt(), th);
            m8149bC("adapter_version");
            this.sdk.m9160Cw().m8122a(this.ami.m7482vt(), "adapter_version", this.aml);
            return null;
        }
    }

    /* renamed from: a */
    void m8172a(final MaxAdapterSignalCollectionParameters maxAdapterSignalCollectionParameters, final C1568h c1568h, final Activity activity, MaxSignalCollectionListener maxSignalCollectionListener) {
        if (maxSignalCollectionListener == null) {
            throw new IllegalArgumentException("No callback specified");
        }
        if (!this.ams.get()) {
            C1820x.m10024H("MediationAdapterWrapper", "Mediation adapter '" + this.amj + "' is disabled. Signal collection ads with this adapter is disabled.");
            maxSignalCollectionListener.onSignalCollectionFailed("The adapter (" + this.amj + ") is disabled");
            return;
        }
        final c cVar = new c(c1568h, maxSignalCollectionListener);
        MaxAdapter maxAdapter = this.amk;
        if (maxAdapter instanceof MaxSignalProvider) {
            final MaxSignalProvider maxSignalProvider = (MaxSignalProvider) maxAdapter;
            m8147b("collect_signal", new Runnable() { // from class: com.applovin.impl.mediation.g$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    C1639g.this.m8133a(maxSignalProvider, maxAdapterSignalCollectionParameters, activity, cVar, c1568h);
                }
            });
        } else {
            m8146b("The adapter (" + this.amj + ") does not support signal collection", cVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m8133a(MaxSignalProvider maxSignalProvider, MaxAdapterSignalCollectionParameters maxAdapterSignalCollectionParameters, Activity activity, final c cVar, C1568h c1568h) {
        try {
            maxSignalProvider.collectSignal(maxAdapterSignalCollectionParameters, activity, new MaxSignalCollectionListener() { // from class: com.applovin.impl.mediation.g.1
                @Override // com.applovin.mediation.adapter.listeners.MaxSignalCollectionListener
                public void onSignalCollected(String str) {
                    C1639g.this.m8138a(str, cVar);
                }

                @Override // com.applovin.mediation.adapter.listeners.MaxSignalCollectionListener
                public void onSignalCollectionFailed(String str) {
                    C1639g.this.m8146b(str, cVar);
                }
            });
        } catch (Throwable th) {
            String str = "Failed signal collection for " + this.name + " due to: " + th;
            C1820x.m10024H("MediationAdapterWrapper", str);
            m8146b(str, cVar);
            this.sdk.m9156Cs().m9562d("MediationAdapterWrapper", "collect_signal:" + this.ami.m7482vt(), th);
            m8149bC("collect_signal");
            this.sdk.m9160Cw().m8122a(this.ami.m7482vt(), "collect_signal", this.aml);
        }
        if (cVar.amC.get()) {
            return;
        }
        if (c1568h.m7487yE() == 0) {
            if (C1820x.m10022Fn()) {
                this.logger.m10033f("MediationAdapterWrapper", "Failing signal collection " + c1568h + " since it has 0 timeout");
            }
            m8146b("The adapter (" + this.amj + ") has 0 timeout", cVar);
            return;
        }
        if (c1568h.m7487yE() > 0) {
            if (C1820x.m10022Fn()) {
                this.logger.m10033f("MediationAdapterWrapper", "Setting timeout " + c1568h.m7487yE() + "ms. for " + c1568h);
            }
            this.sdk.m9106BO().m8930a(new e(cVar), C1742q.b.MEDIATION_TIMEOUT, c1568h.m7487yE());
            return;
        }
        if (C1820x.m10022Fn()) {
            this.logger.m10033f("MediationAdapterWrapper", "Negative timeout set for " + c1568h + ", not scheduling a timeout");
        }
    }

    void destroy() {
        if (this.amv) {
            return;
        }
        m8147b("destroy", new Runnable() { // from class: com.applovin.impl.mediation.g$$ExternalSyntheticLambda10
            @Override // java.lang.Runnable
            public final void run() {
                C1639g.this.m8168uh();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: uh */
    public /* synthetic */ void m8168uh() {
        m8149bC("destroy");
        this.amk.onDestroy();
        this.amk = null;
        this.amm = null;
        this.amn = null;
        this.amo = null;
        this.amp = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m8138a(String str, c cVar) {
        if (!cVar.amC.compareAndSet(false, true) || cVar.amB == null) {
            return;
        }
        cVar.amB.onSignalCollected(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m8146b(String str, c cVar) {
        if (!cVar.amC.compareAndSet(false, true) || cVar.amB == null) {
            return;
        }
        cVar.amB.onSignalCollectionFailed(str);
    }

    /* renamed from: bC */
    private void m8149bC(String str) {
        if (C1820x.m10022Fn()) {
            this.logger.m10034g("MediationAdapterWrapper", "Marking " + this.amj + " as disabled due to: " + str);
        }
        this.ams.set(false);
    }

    /* renamed from: b */
    private void m8147b(String str, Runnable runnable) {
        m8139a(str, (MaxAdFormat) null, runnable);
    }

    /* renamed from: a */
    private void m8139a(final String str, MaxAdFormat maxAdFormat, final Runnable runnable) {
        Runnable runnable2 = new Runnable() { // from class: com.applovin.impl.mediation.g$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                C1639g.this.m8154c(str, runnable);
            }
        };
        if (m8140a(str, maxAdFormat)) {
            this.acG.post(runnable2);
        } else {
            runnable2.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public /* synthetic */ void m8154c(String str, Runnable runnable) {
        try {
            if (C1820x.m10022Fn()) {
                this.logger.m10033f("MediationAdapterWrapper", this.amj + ": running " + str + APSSharedUtil.TRUNCATE_SEPARATOR);
            }
            runnable.run();
            if (C1820x.m10022Fn()) {
                this.logger.m10033f("MediationAdapterWrapper", this.amj + ": finished " + str + "");
            }
        } catch (Throwable th) {
            C1820x.m10027e("MediationAdapterWrapper", "Failed operation " + str + " for " + this.name, th);
            StringBuilder sb = new StringBuilder("fail_");
            sb.append(str);
            m8149bC(sb.toString());
            if (str.equals("destroy")) {
                return;
            }
            this.sdk.m9160Cw().m8122a(this.ami.m7482vt(), str, this.aml);
            this.sdk.m9156Cs().m9562d("MediationAdapterWrapper", "outer:" + str + ":" + this.ami.m7482vt(), th);
        }
    }

    /* renamed from: a */
    private boolean m8140a(String str, MaxAdFormat maxAdFormat) {
        Boolean shouldShowAdsOnUiThread;
        MaxAdapter maxAdapter = this.amk;
        if (maxAdapter == null) {
            return this.ami.m7486yC();
        }
        if ("initialize".equals(str)) {
            Boolean shouldInitializeOnUiThread = maxAdapter.shouldInitializeOnUiThread();
            if (shouldInitializeOnUiThread != null) {
                return shouldInitializeOnUiThread.booleanValue();
            }
        } else if ("collect_signal".equals(str)) {
            Boolean shouldCollectSignalsOnUiThread = maxAdapter.shouldCollectSignalsOnUiThread();
            if (shouldCollectSignalsOnUiThread != null) {
                return shouldCollectSignalsOnUiThread.booleanValue();
            }
        } else if ("load_ad".equals(str) && maxAdFormat != null) {
            Boolean shouldLoadAdsOnUiThread = maxAdapter.shouldLoadAdsOnUiThread(maxAdFormat);
            if (shouldLoadAdsOnUiThread != null) {
                return shouldLoadAdsOnUiThread.booleanValue();
            }
        } else if ("show_ad".equals(str) && maxAdFormat != null && (shouldShowAdsOnUiThread = maxAdapter.shouldShowAdsOnUiThread(maxAdFormat)) != null) {
            return shouldShowAdsOnUiThread.booleanValue();
        }
        return this.ami.m7486yC();
    }

    public String toString() {
        return "MediationAdapterWrapper{adapterTag='" + this.amj + "'}";
    }

    /* renamed from: com.applovin.impl.mediation.g$d */
    private class d extends AbstractRunnableC1729d {
        private d() {
            super("TaskTimeoutMediatedAd", C1639g.this.sdk);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C1639g.this.amt.get()) {
                return;
            }
            if (C1639g.this.aml.m7409xD()) {
                C1820x c1820x = this.logger;
                if (C1820x.m10022Fn()) {
                    this.logger.m10033f(this.tag, C1639g.this.amj + " is timing out, considering JS Tag ad loaded: " + C1639g.this.aml);
                }
                m8217c(C1639g.this.aml);
                return;
            }
            C1820x c1820x2 = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10036i(this.tag, C1639g.this.amj + " is timing out " + C1639g.this.aml + APSSharedUtil.TRUNCATE_SEPARATOR);
            }
            m8217c(C1639g.this.aml);
            C1639g.this.amq.m8204a(this.tag, new MaxErrorImpl(-5101, "Adapter timed out"));
        }

        /* renamed from: c */
        private void m8217c(AbstractC1561a abstractC1561a) {
            if (abstractC1561a != null) {
                this.sdk.m9129CA().m8220e(abstractC1561a);
            }
        }
    }

    /* renamed from: com.applovin.impl.mediation.g$e */
    private class e extends AbstractRunnableC1729d {
        private final c amD;

        private e(c cVar) {
            super("TaskTimeoutSignalCollection", C1639g.this.sdk);
            this.amD = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.amD.amC.get()) {
                return;
            }
            C1820x c1820x = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10036i(this.tag, C1639g.this.amj + " is timing out " + this.amD.amA + APSSharedUtil.TRUNCATE_SEPARATOR);
            }
            C1639g.this.m8146b("The adapter (" + C1639g.this.amj + ") timed out", this.amD);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.applovin.impl.mediation.g$a */
    class a implements MaxAdViewAdapterListener, MaxAppOpenAdapterListener, MaxInterstitialAdapterListener, MaxNativeAdAdapterListener, MaxRewardedAdapterListener, MaxRewardedInterstitialAdapterListener {
        private MediationServiceImpl.C1541a amy;

        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m8194a(MediationServiceImpl.C1541a c1541a) {
            if (c1541a == null) {
                throw new IllegalArgumentException("No listener specified");
            }
            this.amy = c1541a;
        }

        /* renamed from: a */
        private void m8202a(String str, final Bundle bundle) {
            if (C1639g.this.aml.m7420xP().get()) {
                C1820x unused = C1639g.this.logger;
                if (C1820x.m10022Fn()) {
                    C1639g.this.logger.m10036i("MediationAdapterWrapper", C1639g.this.amj + ": blocking ad loaded callback for " + C1639g.this.aml + " since onAdHidden() has been called");
                }
                C1639g.this.sdk.m9145Ch().m9024b(C1639g.this.aml, str);
                return;
            }
            C1639g.this.amu.set(true);
            m8203a(str, this.amy, new Runnable() { // from class: com.applovin.impl.mediation.g$a$$ExternalSyntheticLambda8
                @Override // java.lang.Runnable
                public final void run() {
                    C1639g.a.this.m8192R(bundle);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: R */
        public /* synthetic */ void m8192R(Bundle bundle) {
            if (C1639g.this.amt.compareAndSet(false, true)) {
                this.amy.m7288a(C1639g.this.aml, bundle);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m8204a(String str, final MaxError maxError) {
            if (C1639g.this.aml.m7420xP().get()) {
                C1820x unused = C1639g.this.logger;
                if (C1820x.m10022Fn()) {
                    C1639g.this.logger.m10036i("MediationAdapterWrapper", C1639g.this.amj + ": blocking ad load failed callback for " + C1639g.this.aml + " since onAdHidden() has been called");
                }
                C1639g.this.sdk.m9145Ch().m9024b(C1639g.this.aml, str);
                return;
            }
            m8203a(str, this.amy, new Runnable() { // from class: com.applovin.impl.mediation.g$a$$ExternalSyntheticLambda17
                @Override // java.lang.Runnable
                public final void run() {
                    C1639g.a.this.m8199a(maxError);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m8199a(MaxError maxError) {
            if (C1639g.this.amt.compareAndSet(false, true)) {
                this.amy.onAdLoadFailed(C1639g.this.adUnitId, maxError);
            }
        }

        /* renamed from: b */
        private void m8206b(String str, final Bundle bundle) {
            if (C1639g.this.aml.m7420xP().get()) {
                C1820x unused = C1639g.this.logger;
                if (C1820x.m10022Fn()) {
                    C1639g.this.logger.m10036i("MediationAdapterWrapper", C1639g.this.amj + ": blocking ad displayed callback for " + C1639g.this.aml + " since onAdHidden() has been called");
                }
                C1639g.this.sdk.m9145Ch().m9024b(C1639g.this.aml, str);
                return;
            }
            if (C1639g.this.aml.m7419xO().compareAndSet(false, true)) {
                m8203a(str, this.amy, new Runnable() { // from class: com.applovin.impl.mediation.g$a$$ExternalSyntheticLambda2
                    @Override // java.lang.Runnable
                    public final void run() {
                        C1639g.a.this.m8191Q(bundle);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: Q */
        public /* synthetic */ void m8191Q(Bundle bundle) {
            this.amy.m7291b(C1639g.this.aml, bundle);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m8205a(String str, final MaxError maxError, final Bundle bundle) {
            if (C1639g.this.aml.m7420xP().get()) {
                C1820x unused = C1639g.this.logger;
                if (C1820x.m10022Fn()) {
                    C1639g.this.logger.m10036i("MediationAdapterWrapper", C1639g.this.amj + ": blocking ad display failed callback for " + C1639g.this.aml + " since onAdHidden() has been called");
                }
                C1639g.this.sdk.m9145Ch().m9024b(C1639g.this.aml, str);
                return;
            }
            m8203a(str, this.amy, new Runnable() { // from class: com.applovin.impl.mediation.g$a$$ExternalSyntheticLambda9
                @Override // java.lang.Runnable
                public final void run() {
                    C1639g.a.this.m8200a(maxError, bundle);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m8200a(MaxError maxError, Bundle bundle) {
            this.amy.m7289a(C1639g.this.aml, maxError, bundle);
        }

        /* renamed from: c */
        private void m8207c(String str, final Bundle bundle) {
            if (C1639g.this.aml.m7420xP().compareAndSet(false, true)) {
                m8203a(str, this.amy, new Runnable() { // from class: com.applovin.impl.mediation.g$a$$ExternalSyntheticLambda18
                    @Override // java.lang.Runnable
                    public final void run() {
                        C1639g.a.this.m8190P(bundle);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: P */
        public /* synthetic */ void m8190P(Bundle bundle) {
            this.amy.m7292c(C1639g.this.aml, bundle);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxInterstitialAdapterListener
        public void onInterstitialAdLoaded() {
            onInterstitialAdLoaded(null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxInterstitialAdapterListener
        public void onInterstitialAdLoaded(Bundle bundle) {
            C1820x unused = C1639g.this.logger;
            if (C1820x.m10022Fn()) {
                C1639g.this.logger.m10034g("MediationAdapterWrapper", C1639g.this.amj + ": interstitial ad loaded with extra info: " + bundle);
            }
            m8202a("onInterstitialAdLoaded", bundle);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxInterstitialAdapterListener
        public void onInterstitialAdLoadFailed(MaxAdapterError maxAdapterError) {
            C1820x unused = C1639g.this.logger;
            if (C1820x.m10022Fn()) {
                C1639g.this.logger.m10035h("MediationAdapterWrapper", C1639g.this.amj + ": interstitial ad failed to load with error " + maxAdapterError);
            }
            m8204a("onInterstitialAdLoadFailed", maxAdapterError);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxInterstitialAdapterListener
        public void onInterstitialAdDisplayed() {
            onInterstitialAdDisplayed(null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxInterstitialAdapterListener
        public void onInterstitialAdDisplayed(Bundle bundle) {
            C1820x unused = C1639g.this.logger;
            if (C1820x.m10022Fn()) {
                C1639g.this.logger.m10034g("MediationAdapterWrapper", C1639g.this.amj + ": interstitial ad displayed with extra info: " + bundle);
            }
            m8206b("onInterstitialAdDisplayed", bundle);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxInterstitialAdapterListener
        public void onInterstitialAdClicked() {
            onInterstitialAdClicked(null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxInterstitialAdapterListener
        public void onInterstitialAdClicked(final Bundle bundle) {
            C1820x unused = C1639g.this.logger;
            if (C1820x.m10022Fn()) {
                C1639g.this.logger.m10034g("MediationAdapterWrapper", C1639g.this.amj + ": interstitial ad clicked with extra info: " + bundle);
            }
            m8203a("onInterstitialAdClicked", this.amy, new Runnable() { // from class: com.applovin.impl.mediation.g$a$$ExternalSyntheticLambda5
                @Override // java.lang.Runnable
                public final void run() {
                    C1639g.a.this.m8189O(bundle);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: O */
        public /* synthetic */ void m8189O(Bundle bundle) {
            this.amy.m7293d(C1639g.this.aml, bundle);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxInterstitialAdapterListener
        public void onInterstitialAdHidden() {
            onInterstitialAdHidden(null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxInterstitialAdapterListener
        public void onInterstitialAdHidden(Bundle bundle) {
            C1820x unused = C1639g.this.logger;
            if (C1820x.m10022Fn()) {
                C1639g.this.logger.m10034g("MediationAdapterWrapper", C1639g.this.amj + ": interstitial ad hidden with extra info " + bundle);
            }
            m8207c("onInterstitialAdHidden", bundle);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxInterstitialAdapterListener
        public void onInterstitialAdDisplayFailed(MaxAdapterError maxAdapterError) {
            onInterstitialAdDisplayFailed(maxAdapterError, null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxInterstitialAdapterListener
        public void onInterstitialAdDisplayFailed(MaxAdapterError maxAdapterError, Bundle bundle) {
            C1820x unused = C1639g.this.logger;
            if (C1820x.m10022Fn()) {
                C1639g.this.logger.m10035h("MediationAdapterWrapper", C1639g.this.amj + ": interstitial ad failed to display with error " + maxAdapterError);
            }
            m8205a("onInterstitialAdDisplayFailed", maxAdapterError, bundle);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener
        public void onRewardedAdLoaded() {
            onRewardedAdLoaded(null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener
        public void onRewardedAdLoaded(Bundle bundle) {
            C1820x unused = C1639g.this.logger;
            if (C1820x.m10022Fn()) {
                C1639g.this.logger.m10034g("MediationAdapterWrapper", C1639g.this.amj + ": rewarded ad loaded with extra info: " + bundle);
            }
            m8202a("onRewardedAdLoaded", bundle);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener
        public void onRewardedAdLoadFailed(MaxAdapterError maxAdapterError) {
            C1820x unused = C1639g.this.logger;
            if (C1820x.m10022Fn()) {
                C1639g.this.logger.m10035h("MediationAdapterWrapper", C1639g.this.amj + ": rewarded ad failed to load with error: " + maxAdapterError);
            }
            m8204a("onRewardedAdLoadFailed", maxAdapterError);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener
        public void onRewardedAdDisplayed() {
            onRewardedAdDisplayed(null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener
        public void onRewardedAdDisplayed(Bundle bundle) {
            C1820x unused = C1639g.this.logger;
            if (C1820x.m10022Fn()) {
                C1639g.this.logger.m10034g("MediationAdapterWrapper", C1639g.this.amj + ": rewarded ad displayed with extra info: " + bundle);
            }
            m8206b("onRewardedAdDisplayed", bundle);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener
        public void onRewardedAdClicked() {
            onRewardedAdClicked(null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener
        public void onRewardedAdClicked(final Bundle bundle) {
            C1820x unused = C1639g.this.logger;
            if (C1820x.m10022Fn()) {
                C1639g.this.logger.m10034g("MediationAdapterWrapper", C1639g.this.amj + ": rewarded ad clicked with extra info: " + bundle);
            }
            m8203a("onRewardedAdClicked", this.amy, new Runnable() { // from class: com.applovin.impl.mediation.g$a$$ExternalSyntheticLambda12
                @Override // java.lang.Runnable
                public final void run() {
                    C1639g.a.this.m8188N(bundle);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: N */
        public /* synthetic */ void m8188N(Bundle bundle) {
            this.amy.m7293d(C1639g.this.aml, bundle);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener
        public void onRewardedAdHidden() {
            onRewardedAdHidden(null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener
        public void onRewardedAdHidden(Bundle bundle) {
            C1820x unused = C1639g.this.logger;
            if (C1820x.m10022Fn()) {
                C1639g.this.logger.m10034g("MediationAdapterWrapper", C1639g.this.amj + ": rewarded ad hidden with extra info: " + bundle);
            }
            m8207c("onRewardedAdHidden", bundle);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener, com.applovin.mediation.adapter.listeners.MaxRewardedInterstitialAdapterListener
        public void onUserRewarded(MaxReward maxReward) {
            onUserRewarded(maxReward, null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener, com.applovin.mediation.adapter.listeners.MaxRewardedInterstitialAdapterListener
        public void onUserRewarded(final MaxReward maxReward, final Bundle bundle) {
            if (C1639g.this.aml instanceof C1563c) {
                final C1563c c1563c = (C1563c) C1639g.this.aml;
                if (c1563c.m7450yi().compareAndSet(false, true)) {
                    C1820x unused = C1639g.this.logger;
                    if (C1820x.m10022Fn()) {
                        C1639g.this.logger.m10034g("MediationAdapterWrapper", C1639g.this.amj + ": user was rewarded: " + maxReward);
                    }
                    m8203a("onUserRewarded", this.amy, new Runnable() { // from class: com.applovin.impl.mediation.g$a$$ExternalSyntheticLambda14
                        @Override // java.lang.Runnable
                        public final void run() {
                            C1639g.a.this.m8195a(c1563c, maxReward, bundle);
                        }
                    });
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m8195a(C1563c c1563c, MaxReward maxReward, Bundle bundle) {
            this.amy.m7290a(c1563c, maxReward, bundle);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener
        public void onRewardedAdVideoStarted() {
            C1820x unused = C1639g.this.logger;
            if (C1820x.m10022Fn()) {
                C1639g.this.logger.m10034g("MediationAdapterWrapper", C1639g.this.amj + ": rewarded video started");
            }
            m8203a("onRewardedAdVideoStarted", this.amy, new Runnable() { // from class: com.applovin.impl.mediation.g$a$$ExternalSyntheticLambda4
                @Override // java.lang.Runnable
                public final void run() {
                    C1639g.a.this.m8212um();
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: um */
        public /* synthetic */ void m8212um() {
            this.amy.onRewardedVideoStarted(C1639g.this.aml);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener
        public void onRewardedAdVideoCompleted() {
            C1820x unused = C1639g.this.logger;
            if (C1820x.m10022Fn()) {
                C1639g.this.logger.m10034g("MediationAdapterWrapper", C1639g.this.amj + ": rewarded video completed");
            }
            m8203a("onRewardedAdVideoCompleted", this.amy, new Runnable() { // from class: com.applovin.impl.mediation.g$a$$ExternalSyntheticLambda15
                @Override // java.lang.Runnable
                public final void run() {
                    C1639g.a.this.m8211ul();
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: ul */
        public /* synthetic */ void m8211ul() {
            this.amy.onRewardedVideoCompleted(C1639g.this.aml);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener
        public void onRewardedAdDisplayFailed(MaxAdapterError maxAdapterError) {
            onRewardedAdDisplayFailed(maxAdapterError, null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener
        public void onRewardedAdDisplayFailed(MaxAdapterError maxAdapterError, Bundle bundle) {
            C1820x unused = C1639g.this.logger;
            if (C1820x.m10022Fn()) {
                C1639g.this.logger.m10035h("MediationAdapterWrapper", C1639g.this.amj + ": rewarded ad display failed with error: " + maxAdapterError);
            }
            m8205a("onRewardedAdDisplayFailed", maxAdapterError, bundle);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedInterstitialAdapterListener
        public void onRewardedInterstitialAdLoaded() {
            onRewardedInterstitialAdLoaded(null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedInterstitialAdapterListener
        public void onRewardedInterstitialAdLoaded(Bundle bundle) {
            C1820x unused = C1639g.this.logger;
            if (C1820x.m10022Fn()) {
                C1639g.this.logger.m10034g("MediationAdapterWrapper", C1639g.this.amj + ": rewarded interstitial ad loaded with extra info: " + bundle);
            }
            m8202a("onRewardedInterstitialAdLoaded", bundle);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedInterstitialAdapterListener
        public void onRewardedInterstitialAdLoadFailed(MaxAdapterError maxAdapterError) {
            C1820x unused = C1639g.this.logger;
            if (C1820x.m10022Fn()) {
                C1639g.this.logger.m10035h("MediationAdapterWrapper", C1639g.this.amj + ": rewarded ad failed to load with error: " + maxAdapterError);
            }
            m8204a("onRewardedInterstitialAdLoadFailed", maxAdapterError);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedInterstitialAdapterListener
        public void onRewardedInterstitialAdDisplayed() {
            onRewardedInterstitialAdDisplayed(null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedInterstitialAdapterListener
        public void onRewardedInterstitialAdDisplayed(Bundle bundle) {
            C1820x unused = C1639g.this.logger;
            if (C1820x.m10022Fn()) {
                C1639g.this.logger.m10034g("MediationAdapterWrapper", C1639g.this.amj + ": rewarded interstitial ad displayed with extra info: " + bundle);
            }
            m8206b("onRewardedInterstitialAdDisplayed", bundle);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedInterstitialAdapterListener
        public void onRewardedInterstitialAdDisplayFailed(MaxAdapterError maxAdapterError) {
            onRewardedInterstitialAdDisplayFailed(maxAdapterError, null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedInterstitialAdapterListener
        public void onRewardedInterstitialAdDisplayFailed(MaxAdapterError maxAdapterError, Bundle bundle) {
            C1820x unused = C1639g.this.logger;
            if (C1820x.m10022Fn()) {
                C1639g.this.logger.m10035h("MediationAdapterWrapper", C1639g.this.amj + ": rewarded interstitial ad display failed with error: " + maxAdapterError);
            }
            m8205a("onRewardedInterstitialAdDisplayFailed", maxAdapterError, bundle);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedInterstitialAdapterListener
        public void onRewardedInterstitialAdClicked() {
            onRewardedInterstitialAdClicked(null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedInterstitialAdapterListener
        public void onRewardedInterstitialAdClicked(final Bundle bundle) {
            C1820x unused = C1639g.this.logger;
            if (C1820x.m10022Fn()) {
                C1639g.this.logger.m10034g("MediationAdapterWrapper", C1639g.this.amj + ": rewarded interstitial ad clicked with extra info: " + bundle);
            }
            m8203a("onRewardedInterstitialAdClicked", this.amy, new Runnable() { // from class: com.applovin.impl.mediation.g$a$$ExternalSyntheticLambda13
                @Override // java.lang.Runnable
                public final void run() {
                    C1639g.a.this.m8187M(bundle);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: M */
        public /* synthetic */ void m8187M(Bundle bundle) {
            this.amy.m7293d(C1639g.this.aml, bundle);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedInterstitialAdapterListener
        public void onRewardedInterstitialAdHidden() {
            onRewardedInterstitialAdHidden(null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedInterstitialAdapterListener
        public void onRewardedInterstitialAdHidden(Bundle bundle) {
            C1820x unused = C1639g.this.logger;
            if (C1820x.m10022Fn()) {
                C1639g.this.logger.m10034g("MediationAdapterWrapper", C1639g.this.amj + ": rewarded interstitial ad hidden with extra info: " + bundle);
            }
            m8207c("onRewardedInterstitialAdHidden", bundle);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedInterstitialAdapterListener
        public void onRewardedInterstitialAdVideoStarted() {
            C1820x unused = C1639g.this.logger;
            if (C1820x.m10022Fn()) {
                C1639g.this.logger.m10034g("MediationAdapterWrapper", C1639g.this.amj + ": rewarded interstitial started");
            }
            m8203a("onRewardedInterstitialAdVideoStarted", this.amy, new Runnable() { // from class: com.applovin.impl.mediation.g$a$$ExternalSyntheticLambda7
                @Override // java.lang.Runnable
                public final void run() {
                    C1639g.a.this.m8210uk();
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: uk */
        public /* synthetic */ void m8210uk() {
            this.amy.onRewardedVideoStarted(C1639g.this.aml);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxRewardedInterstitialAdapterListener
        public void onRewardedInterstitialAdVideoCompleted() {
            C1820x unused = C1639g.this.logger;
            if (C1820x.m10022Fn()) {
                C1639g.this.logger.m10034g("MediationAdapterWrapper", C1639g.this.amj + ": rewarded interstitial completed");
            }
            m8203a("onRewardedInterstitialAdVideoCompleted", this.amy, new Runnable() { // from class: com.applovin.impl.mediation.g$a$$ExternalSyntheticLambda6
                @Override // java.lang.Runnable
                public final void run() {
                    C1639g.a.this.m8209uj();
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: uj */
        public /* synthetic */ void m8209uj() {
            this.amy.onRewardedVideoCompleted(C1639g.this.aml);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAppOpenAdapterListener
        public void onAppOpenAdLoaded() {
            onAppOpenAdLoaded(null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAppOpenAdapterListener
        public void onAppOpenAdLoaded(Bundle bundle) {
            C1820x unused = C1639g.this.logger;
            if (C1820x.m10022Fn()) {
                C1639g.this.logger.m10034g("MediationAdapterWrapper", C1639g.this.amj + ": app open ad loaded with extra info: " + bundle);
            }
            m8202a("onAppOpenAdLoaded", bundle);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAppOpenAdapterListener
        public void onAppOpenAdLoadFailed(MaxAdapterError maxAdapterError) {
            C1820x unused = C1639g.this.logger;
            if (C1820x.m10022Fn()) {
                C1639g.this.logger.m10035h("MediationAdapterWrapper", C1639g.this.amj + ": app open ad failed to load with error: " + maxAdapterError);
            }
            m8204a("onAppOpenAdLoadFailed", maxAdapterError);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAppOpenAdapterListener
        public void onAppOpenAdDisplayed() {
            onAppOpenAdDisplayed(null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAppOpenAdapterListener
        public void onAppOpenAdDisplayed(Bundle bundle) {
            C1820x unused = C1639g.this.logger;
            if (C1820x.m10022Fn()) {
                C1639g.this.logger.m10034g("MediationAdapterWrapper", C1639g.this.amj + ": app open ad displayed with extra info: " + bundle);
            }
            m8206b("onAppOpenAdDisplayed", bundle);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAppOpenAdapterListener
        public void onAppOpenAdDisplayFailed(MaxAdapterError maxAdapterError) {
            onAppOpenAdDisplayFailed(maxAdapterError, null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAppOpenAdapterListener
        public void onAppOpenAdDisplayFailed(MaxAdapterError maxAdapterError, Bundle bundle) {
            C1820x unused = C1639g.this.logger;
            if (C1820x.m10022Fn()) {
                C1639g.this.logger.m10035h("MediationAdapterWrapper", C1639g.this.amj + ": app open ad display failed with error: " + maxAdapterError);
            }
            m8205a("onAppOpenAdDisplayFailed", maxAdapterError, bundle);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAppOpenAdapterListener
        public void onAppOpenAdClicked() {
            onAppOpenAdClicked(null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAppOpenAdapterListener
        public void onAppOpenAdClicked(final Bundle bundle) {
            C1820x unused = C1639g.this.logger;
            if (C1820x.m10022Fn()) {
                C1639g.this.logger.m10034g("MediationAdapterWrapper", C1639g.this.amj + ": app open ad clicked with extra info: " + bundle);
            }
            m8203a("onAppOpenAdClicked", this.amy, new Runnable() { // from class: com.applovin.impl.mediation.g$a$$ExternalSyntheticLambda11
                @Override // java.lang.Runnable
                public final void run() {
                    C1639g.a.this.m8186L(bundle);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: L */
        public /* synthetic */ void m8186L(Bundle bundle) {
            this.amy.m7293d(C1639g.this.aml, bundle);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAppOpenAdapterListener
        public void onAppOpenAdHidden() {
            onAppOpenAdHidden(null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAppOpenAdapterListener
        public void onAppOpenAdHidden(Bundle bundle) {
            C1820x unused = C1639g.this.logger;
            if (C1820x.m10022Fn()) {
                C1639g.this.logger.m10034g("MediationAdapterWrapper", C1639g.this.amj + ": app open ad hidden with extra info: " + bundle);
            }
            m8207c("onAppOpenAdHidden", bundle);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAdViewAdapterListener
        public void onAdViewAdLoaded(View view) {
            onAdViewAdLoaded(view, null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAdViewAdapterListener
        public void onAdViewAdLoaded(View view, Bundle bundle) {
            C1820x unused = C1639g.this.logger;
            if (C1820x.m10022Fn()) {
                C1639g.this.logger.m10034g("MediationAdapterWrapper", C1639g.this.amj + ": adview ad loaded with extra info: " + bundle);
            }
            C1639g.this.amm = view;
            m8202a("onAdViewAdLoaded", bundle);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAdViewAdapterListener
        public void onAdViewAdLoadFailed(MaxAdapterError maxAdapterError) {
            C1820x unused = C1639g.this.logger;
            if (C1820x.m10022Fn()) {
                C1639g.this.logger.m10035h("MediationAdapterWrapper", C1639g.this.amj + ": adview ad ad failed to load with error: " + maxAdapterError);
            }
            m8204a("onAdViewAdLoadFailed", maxAdapterError);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAdViewAdapterListener
        public void onAdViewAdDisplayed() {
            onAdViewAdDisplayed(null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAdViewAdapterListener
        public void onAdViewAdDisplayed(Bundle bundle) {
            if (C1639g.this.aml.m7411xF()) {
                return;
            }
            C1820x unused = C1639g.this.logger;
            if (C1820x.m10022Fn()) {
                C1639g.this.logger.m10034g("MediationAdapterWrapper", C1639g.this.amj + ": adview ad displayed with extra info: " + bundle);
            }
            m8206b("onAdViewAdDisplayed", bundle);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAdViewAdapterListener
        public void onAdViewAdClicked() {
            onAdViewAdClicked(null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAdViewAdapterListener
        public void onAdViewAdClicked(final Bundle bundle) {
            C1820x unused = C1639g.this.logger;
            if (C1820x.m10022Fn()) {
                C1639g.this.logger.m10034g("MediationAdapterWrapper", C1639g.this.amj + ": adview ad clicked with extra info: " + bundle);
            }
            m8203a("onAdViewAdClicked", this.amy, new Runnable() { // from class: com.applovin.impl.mediation.g$a$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    C1639g.a.this.m8185K(bundle);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: K */
        public /* synthetic */ void m8185K(Bundle bundle) {
            this.amy.m7293d(C1639g.this.aml, bundle);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAdViewAdapterListener
        public void onAdViewAdHidden() {
            onAdViewAdHidden(null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAdViewAdapterListener
        public void onAdViewAdHidden(Bundle bundle) {
            C1820x unused = C1639g.this.logger;
            if (C1820x.m10022Fn()) {
                C1639g.this.logger.m10034g("MediationAdapterWrapper", C1639g.this.amj + ": adview ad hidden with extra info: " + bundle);
            }
            m8207c("onAdViewAdHidden", bundle);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAdViewAdapterListener
        public void onAdViewAdExpanded() {
            onAdViewAdExpanded(null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAdViewAdapterListener
        public void onAdViewAdExpanded(final Bundle bundle) {
            C1820x unused = C1639g.this.logger;
            if (C1820x.m10022Fn()) {
                C1639g.this.logger.m10034g("MediationAdapterWrapper", C1639g.this.amj + ": adview ad expanded");
            }
            m8203a("onAdViewAdExpanded", this.amy, new Runnable() { // from class: com.applovin.impl.mediation.g$a$$ExternalSyntheticLambda16
                @Override // java.lang.Runnable
                public final void run() {
                    C1639g.a.this.m8184J(bundle);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: J */
        public /* synthetic */ void m8184J(Bundle bundle) {
            this.amy.m7294e(C1639g.this.aml, bundle);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAdViewAdapterListener
        public void onAdViewAdCollapsed() {
            onAdViewAdCollapsed(null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAdViewAdapterListener
        public void onAdViewAdCollapsed(Bundle bundle) {
            C1820x unused = C1639g.this.logger;
            if (C1820x.m10022Fn()) {
                C1639g.this.logger.m10034g("MediationAdapterWrapper", C1639g.this.amj + ": adview ad collapsed");
            }
            m8203a("onAdViewAdCollapsed", this.amy, new Runnable() { // from class: com.applovin.impl.mediation.g$a$$ExternalSyntheticLambda10
                @Override // java.lang.Runnable
                public final void run() {
                    C1639g.a.this.m8208ui();
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: ui */
        public /* synthetic */ void m8208ui() {
            this.amy.onAdCollapsed(C1639g.this.aml);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAdViewAdapterListener
        public void onAdViewAdDisplayFailed(MaxAdapterError maxAdapterError) {
            onAdViewAdDisplayFailed(maxAdapterError, null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxAdViewAdapterListener
        public void onAdViewAdDisplayFailed(MaxAdapterError maxAdapterError, Bundle bundle) {
            C1820x unused = C1639g.this.logger;
            if (C1820x.m10022Fn()) {
                C1639g.this.logger.m10035h("MediationAdapterWrapper", C1639g.this.amj + ": adview ad failed to display with error: " + maxAdapterError);
            }
            m8205a("onAdViewAdDisplayFailed", maxAdapterError, bundle);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxNativeAdAdapterListener
        public void onNativeAdLoaded(MaxNativeAd maxNativeAd, Bundle bundle) {
            C1820x unused = C1639g.this.logger;
            if (C1820x.m10022Fn()) {
                C1639g.this.logger.m10034g("MediationAdapterWrapper", C1639g.this.amj + ": native ad loaded with extra info: " + bundle);
            }
            C1639g.this.amn = maxNativeAd;
            m8202a("onNativeAdLoaded", bundle);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxNativeAdAdapterListener
        public void onNativeAdLoadFailed(MaxAdapterError maxAdapterError) {
            C1820x unused = C1639g.this.logger;
            if (C1820x.m10022Fn()) {
                C1639g.this.logger.m10035h("MediationAdapterWrapper", C1639g.this.amj + ": native ad ad failed to load with error: " + maxAdapterError);
            }
            m8204a("onNativeAdLoadFailed", maxAdapterError);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxNativeAdAdapterListener
        public void onNativeAdDisplayed(Bundle bundle) {
            if (C1639g.this.aml.m7411xF()) {
                return;
            }
            C1820x unused = C1639g.this.logger;
            if (C1820x.m10022Fn()) {
                C1639g.this.logger.m10034g("MediationAdapterWrapper", C1639g.this.amj + ": native ad displayed with extra info: " + bundle);
            }
            m8206b("onNativeAdDisplayed", bundle);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxNativeAdAdapterListener
        public void onNativeAdClicked() {
            onNativeAdClicked(null);
        }

        @Override // com.applovin.mediation.adapter.listeners.MaxNativeAdAdapterListener
        public void onNativeAdClicked(final Bundle bundle) {
            C1820x unused = C1639g.this.logger;
            if (C1820x.m10022Fn()) {
                C1639g.this.logger.m10034g("MediationAdapterWrapper", C1639g.this.amj + ": native ad clicked");
            }
            m8203a("onNativeAdClicked", this.amy, new Runnable() { // from class: com.applovin.impl.mediation.g$a$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    C1639g.a.this.m8183I(bundle);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: I */
        public /* synthetic */ void m8183I(Bundle bundle) {
            this.amy.m7293d(C1639g.this.aml, bundle);
        }

        /* renamed from: a */
        private void m8203a(final String str, final MaxAdListener maxAdListener, final Runnable runnable) {
            C1639g.this.acG.post(new Runnable() { // from class: com.applovin.impl.mediation.g$a$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    C1639g.a.this.m8201a(runnable, maxAdListener, str);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m8201a(Runnable runnable, MaxAdListener maxAdListener, String str) {
            try {
                runnable.run();
            } catch (Throwable th) {
                C1820x.m10027e("MediationAdapterWrapper", "Failed to forward call (" + str + ") to " + (maxAdListener != null ? maxAdListener.getClass().getName() : null), th);
                C1639g.this.sdk.m9156Cs().m9562d("MediationAdapterWrapper", str + ":" + C1639g.this.ami.m7482vt(), th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.applovin.impl.mediation.g$c */
    static class c {
        private final C1568h amA;
        private final MaxSignalCollectionListener amB;
        private final AtomicBoolean amC = new AtomicBoolean();

        c(C1568h c1568h, MaxSignalCollectionListener maxSignalCollectionListener) {
            this.amA = c1568h;
            this.amB = maxSignalCollectionListener;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.applovin.impl.mediation.g$b */
    static class b implements MaxAdapter.OnCompletionListener {
        private final C1566f ami;
        private final Runnable amz;
        private final C1760n sdk;
        private final long startTimeMillis;

        public b(C1760n c1760n, C1566f c1566f, long j2, Runnable runnable) {
            this.sdk = c1760n;
            this.ami = c1566f;
            this.startTimeMillis = j2;
            this.amz = runnable;
        }

        @Override // com.applovin.mediation.adapter.MaxAdapter.OnCompletionListener
        public void onCompletion(final MaxAdapter.InitializationStatus initializationStatus, final String str) {
            AppLovinSdkUtils.runOnUiThreadDelayed(new Runnable() { // from class: com.applovin.impl.mediation.g$b$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    C1639g.b.this.m8213a(initializationStatus, str);
                }
            }, this.ami.m7488yF());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m8213a(MaxAdapter.InitializationStatus initializationStatus, String str) {
            this.sdk.m9161Cx().m8095a(this.ami, SystemClock.elapsedRealtime() - this.startTimeMillis, initializationStatus, str);
            Runnable runnable = this.amz;
            if (runnable != null) {
                runnable.run();
            }
        }
    }
}
