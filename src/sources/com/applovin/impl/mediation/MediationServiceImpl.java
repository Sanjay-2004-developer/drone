package com.applovin.impl.mediation;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import com.amazon.aps.shared.util.APSSharedUtil;
import com.applovin.impl.mediation.C1579d;
import com.applovin.impl.mediation.MediationServiceImpl;
import com.applovin.impl.mediation.ads.AbstractC1558a;
import com.applovin.impl.mediation.p077b.AbstractC1561a;
import com.applovin.impl.mediation.p077b.AbstractC1565e;
import com.applovin.impl.mediation.p077b.C1563c;
import com.applovin.impl.mediation.p077b.C1566f;
import com.applovin.impl.mediation.p077b.C1567g;
import com.applovin.impl.mediation.p077b.C1568h;
import com.applovin.impl.mediation.p081d.C1583d;
import com.applovin.impl.mediation.p081d.C1586g;
import com.applovin.impl.mediation.p081d.C1587h;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1790u;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.p103c.C1708a;
import com.applovin.impl.sdk.p103c.C1709b;
import com.applovin.impl.sdk.p104d.C1719f;
import com.applovin.impl.sdk.p105e.C1742q;
import com.applovin.impl.sdk.utils.C1804m;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxAdListener;
import com.applovin.mediation.MaxAdRequestListener;
import com.applovin.mediation.MaxAdRevenueListener;
import com.applovin.mediation.MaxAdViewAdListener;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.MaxReward;
import com.applovin.mediation.MaxRewardedAdListener;
import com.applovin.mediation.adapter.MaxAdapter;
import com.applovin.mediation.adapter.MaxAdapterError;
import com.applovin.mediation.adapter.listeners.MaxSignalCollectionListener;
import com.applovin.sdk.AppLovinSdkUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class MediationServiceImpl implements AppLovinBroadcastManager.Receiver {
    private final AtomicReference<JSONObject> amE = new AtomicReference<>();
    private final C1820x logger;
    private final C1760n sdk;

    public MediationServiceImpl(C1760n c1760n) {
        this.sdk = c1760n;
        this.logger = c1760n.m9105BN();
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.render_process_gone"));
    }

    public void loadAd(String str, String str2, MaxAdFormat maxAdFormat, C1579d.a aVar, Map<String, Object> map, Map<String, Object> map2, Context context, AbstractC1558a.a aVar2) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("No Ad Unit ID specified");
        }
        if (context == null) {
            throw new IllegalArgumentException("No context specified");
        }
        if (aVar2 == null) {
            throw new IllegalArgumentException("No listener specified");
        }
        if (TextUtils.isEmpty(this.sdk.getMediationProvider())) {
            C1820x.m10024H("AppLovinSdk", "Mediation provider is null. Please set AppLovin SDK mediation provider via AppLovinSdk.getInstance(context).setMediationProvider()");
        }
        if (!this.sdk.isEnabled()) {
            C1820x.m10021F("AppLovinSdk", "Attempted to load ad before SDK initialization. Please wait until after the SDK has initialized, e.g. AppLovinSdk.initializeSdk(Context, SdkInitializationListener).");
        }
        this.sdk.m9117Bl();
        if (str.length() != 16 && !str.startsWith("test_mode") && !this.sdk.getSdkKey().startsWith("05TMD")) {
            C1820x.m10024H("MediationService", "Please double-check the ad unit " + str + " for " + maxAdFormat.getLabel() + " : " + Log.getStackTraceString(new Throwable("")));
        }
        if (this.sdk.m9184g(maxAdFormat)) {
            C1820x.m10024H("MediationService", "Ad load failed due to disabled ad format " + maxAdFormat.getLabel());
            C1804m.m9720a(aVar2, str, new MaxErrorImpl(-1, "Disabled ad format " + maxAdFormat.getLabel()));
            return;
        }
        this.sdk.m9100BH();
        C1804m.m9724a((MaxAdRequestListener) aVar2, str, true, true);
        this.sdk.m9132CD().m7619a(str, str2, maxAdFormat, aVar, map, map2, context, aVar2);
    }

    public void showFullscreenAd(final C1563c c1563c, final Activity activity, final AbstractC1558a.a aVar) {
        if (c1563c == null) {
            throw new IllegalArgumentException("No ad specified");
        }
        if (activity == null && MaxAdFormat.APP_OPEN != c1563c.getFormat()) {
            throw new IllegalArgumentException("No activity specified");
        }
        this.sdk.m9143Cf().m9604aM(true);
        final C1639g m7284g = m7284g(c1563c);
        long m7443yb = c1563c.m7443yb();
        if (C1820x.m10022Fn()) {
            this.logger.m10034g("MediationService", "Showing ad " + c1563c.getAdUnitId() + " with delay of " + m7443yb + "ms...");
        }
        AppLovinSdkUtils.runOnUiThreadDelayed(new Runnable() { // from class: com.applovin.impl.mediation.MediationServiceImpl$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                MediationServiceImpl.this.m7270a(c1563c, m7284g, activity, aVar);
            }
        }, m7443yb);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m7270a(C1563c c1563c, C1639g c1639g, Activity activity, AbstractC1558a.a aVar) {
        c1563c.m7437aH(true);
        m7285h(c1563c);
        c1639g.m8169a(c1563c, activity);
        m7269a(c1563c, aVar);
    }

    public void showFullscreenAd(final C1563c c1563c, final ViewGroup viewGroup, final Lifecycle lifecycle, final Activity activity, final AbstractC1558a.a aVar) {
        if (c1563c == null) {
            throw new IllegalArgumentException("No ad specified");
        }
        if (activity == null) {
            throw new IllegalArgumentException("No activity specified");
        }
        this.sdk.m9143Cf().m9604aM(true);
        final C1639g m7284g = m7284g(c1563c);
        long m7443yb = c1563c.m7443yb();
        if (C1820x.m10022Fn()) {
            this.logger.m10034g("MediationService", "Showing ad " + c1563c.getAdUnitId() + " with delay of " + m7443yb + "ms...");
        }
        AppLovinSdkUtils.runOnUiThreadDelayed(new Runnable() { // from class: com.applovin.impl.mediation.MediationServiceImpl$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                MediationServiceImpl.this.m7271a(c1563c, m7284g, viewGroup, lifecycle, activity, aVar);
            }
        }, m7443yb);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m7271a(C1563c c1563c, C1639g c1639g, ViewGroup viewGroup, Lifecycle lifecycle, Activity activity, AbstractC1558a.a aVar) {
        c1563c.m7437aH(true);
        m7285h(c1563c);
        c1639g.m8170a(c1563c, viewGroup, lifecycle, activity);
        m7269a(c1563c, aVar);
    }

    /* renamed from: g */
    private C1639g m7284g(C1563c c1563c) {
        C1639g xC = c1563c.m7408xC();
        if (xC != null) {
            return xC;
        }
        this.sdk.m9143Cf().m9604aM(false);
        if (C1820x.m10022Fn()) {
            this.logger.m10035h("MediationService", "Failed to show " + c1563c + ": adapter not found");
        }
        C1820x.m10024H("MediationService", "There may be an integration problem with the adapter for Ad Unit ID '" + c1563c.getAdUnitId() + "'. Please check if you have a supported version of that SDK integrated into your project.");
        throw new IllegalStateException("Could not find adapter for provided ad");
    }

    /* renamed from: h */
    private void m7285h(C1563c c1563c) {
        if (c1563c.getFormat() == MaxAdFormat.REWARDED || c1563c.getFormat() == MaxAdFormat.REWARDED_INTERSTITIAL) {
            this.sdk.m9106BO().m8929a(new C1587h(c1563c, this.sdk), C1742q.b.MEDIATION_REWARD);
        }
    }

    /* renamed from: a */
    private void m7269a(C1563c c1563c, AbstractC1558a.a aVar) {
        this.sdk.m9143Cf().m9604aM(false);
        m7272a(c1563c, (MaxAdListener) aVar);
        if (C1820x.m10022Fn()) {
            this.logger.m10033f("MediationService", "Scheduling impression for ad manually...");
        }
        processRawAdImpressionPostback(c1563c, aVar);
    }

    public void destroyAd(MaxAd maxAd) {
        if (maxAd instanceof AbstractC1561a) {
            if (C1820x.m10022Fn()) {
                this.logger.m10034g("MediationService", "Destroying " + maxAd);
            }
            AbstractC1561a abstractC1561a = (AbstractC1561a) maxAd;
            C1639g m7408xC = abstractC1561a.m7408xC();
            if (m7408xC != null) {
                m7408xC.destroy();
                abstractC1561a.m7421xQ();
            }
            this.sdk.m9159Cv().m8973cv(abstractC1561a.m7406xA());
        }
    }

    public void loadThirdPartyMediatedAd(String str, AbstractC1561a abstractC1561a, Activity activity, AbstractC1558a.a aVar) {
        if (abstractC1561a == null) {
            throw new IllegalArgumentException("No mediated ad specified");
        }
        if (C1820x.m10022Fn()) {
            this.logger.m10033f("MediationService", "Loading " + abstractC1561a + APSSharedUtil.TRUNCATE_SEPARATOR);
        }
        this.sdk.m9145Ch().m9021a(abstractC1561a, "WILL_LOAD");
        C1639g m8123c = this.sdk.m9160Cw().m8123c(abstractC1561a);
        if (m8123c != null) {
            MaxAdapterParametersImpl m7259a = MaxAdapterParametersImpl.m7259a(abstractC1561a);
            this.sdk.m9161Cx().m8096a(abstractC1561a, activity);
            AbstractC1561a mo7405k = abstractC1561a.mo7405k(m8123c);
            m8123c.m8174a(str, mo7405k);
            mo7405k.m7416xL();
            m8123c.m8175a(str, m7259a, mo7405k, activity, new C1541a(mo7405k, aVar));
            return;
        }
        String str2 = "Failed to load " + abstractC1561a + ": adapter not loaded";
        C1820x.m10024H("MediationService", str2);
        m7268a(abstractC1561a, new MaxErrorImpl(-5001, str2), aVar);
    }

    public void collectSignal(final String str, MaxAdFormat maxAdFormat, final C1568h c1568h, Context context, final C1567g.a aVar) {
        if (c1568h == null) {
            throw new IllegalArgumentException("No spec specified");
        }
        if (context == null) {
            throw new IllegalArgumentException("No context specified");
        }
        if (aVar == null) {
            throw new IllegalArgumentException("No callback specified");
        }
        final C1639g m8121a = this.sdk.m9160Cw().m8121a(c1568h, c1568h.m7500yL());
        if (m8121a != null) {
            Activity m9134CF = context instanceof Activity ? (Activity) context : this.sdk.m9134CF();
            MaxAdapterParametersImpl m7261a = MaxAdapterParametersImpl.m7261a(c1568h, str, maxAdFormat);
            this.sdk.m9161Cx().m8096a(c1568h, m9134CF);
            final long elapsedRealtime = SystemClock.elapsedRealtime();
            MaxSignalCollectionListener maxSignalCollectionListener = new MaxSignalCollectionListener() { // from class: com.applovin.impl.mediation.MediationServiceImpl.1
                @Override // com.applovin.mediation.adapter.listeners.MaxSignalCollectionListener
                public void onSignalCollected(String str2) {
                    C1820x unused = MediationServiceImpl.this.logger;
                    if (C1820x.m10022Fn()) {
                        MediationServiceImpl.this.logger.m10033f("MediationService", "Signal collection successful from: " + m8121a.getName() + " for Ad Unit ID: " + str + " with signal: \"" + str2 + "\"");
                    }
                    aVar.mo7498a(C1567g.m7492a(c1568h, m8121a, str2, SystemClock.elapsedRealtime() - elapsedRealtime));
                    m8121a.destroy();
                }

                @Override // com.applovin.mediation.adapter.listeners.MaxSignalCollectionListener
                public void onSignalCollectionFailed(String str2) {
                    C1820x unused = MediationServiceImpl.this.logger;
                    if (C1820x.m10022Fn()) {
                        MediationServiceImpl.this.logger.m10036i("MediationService", "Signal collection failed from: " + m8121a.getName() + " for Ad Unit ID: " + str + " with error message: \"" + str2 + "\"");
                    }
                    MediationServiceImpl.this.m7276a(str2, c1568h, m8121a);
                    aVar.mo7498a(C1567g.m7494b(c1568h, m8121a, str2, SystemClock.elapsedRealtime() - elapsedRealtime));
                    m8121a.destroy();
                }
            };
            if (c1568h.m7499yK()) {
                if (this.sdk.m9161Cx().m8100b(c1568h)) {
                    if (C1820x.m10022Fn()) {
                        this.logger.m10033f("MediationService", "Collecting signal for now-initialized adapter: " + m8121a.getName());
                    }
                    m8121a.m8172a(m7261a, c1568h, m9134CF, maxSignalCollectionListener);
                    return;
                }
                if (C1820x.m10022Fn()) {
                    this.logger.m10036i("MediationService", "Skip collecting signal for not-initialized adapter: " + m8121a.getName());
                }
                aVar.mo7498a(C1567g.m7493a(c1568h, "Adapter not initialized yet"));
                return;
            }
            if (C1820x.m10022Fn()) {
                this.logger.m10033f("MediationService", "Collecting signal for adapter: " + m8121a.getName());
            }
            m8121a.m8172a(m7261a, c1568h, m9134CF, maxSignalCollectionListener);
            return;
        }
        aVar.mo7498a(C1567g.m7493a(c1568h, "Could not load adapter"));
    }

    /* renamed from: a */
    private void m7272a(final C1563c c1563c, final MaxAdListener maxAdListener) {
        final Long l2 = (Long) this.sdk.m9165a(C1708a.aJL);
        if (l2.longValue() <= 0) {
            return;
        }
        AppLovinSdkUtils.runOnUiThreadDelayed(new Runnable() { // from class: com.applovin.impl.mediation.MediationServiceImpl$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                MediationServiceImpl.this.m7273a(c1563c, l2, maxAdListener);
            }
        }, l2.longValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m7273a(C1563c c1563c, Long l2, MaxAdListener maxAdListener) {
        if (c1563c.m7419xO().get()) {
            return;
        }
        String str = "Ad (" + c1563c.m7485yB() + ") has not been displayed after " + l2 + "ms. Failing ad display...";
        C1820x.m10024H("MediationService", str);
        m7282b(c1563c, new MaxErrorImpl(-1, str), maxAdListener);
        this.sdk.m9143Cf().m9606ac(c1563c);
    }

    public void setCustomPostBodyData(JSONObject jSONObject) {
        this.amE.set(jSONObject);
    }

    public JSONObject getAndResetCustomPostBodyData() {
        return this.amE.getAndSet(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m7268a(AbstractC1561a abstractC1561a, MaxError maxError, MaxAdListener maxAdListener) {
        m7274a(maxError, abstractC1561a);
        destroyAd(abstractC1561a);
        C1804m.m9720a(maxAdListener, abstractC1561a.getAdUnitId(), maxError);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m7282b(AbstractC1561a abstractC1561a, MaxError maxError, MaxAdListener maxAdListener) {
        this.sdk.m9145Ch().m9021a(abstractC1561a, "DID_FAIL_DISPLAY");
        m7275a(maxError, abstractC1561a, true);
        if (abstractC1561a.m7419xO().compareAndSet(false, true)) {
            C1804m.m9714a(maxAdListener, abstractC1561a, maxError);
        }
    }

    public void processAdLossPostback(AbstractC1561a abstractC1561a, Float f2) {
        String f3 = f2 != null ? f2.toString() : "";
        HashMap hashMap = new HashMap(1);
        hashMap.put("{MBR}", f3);
        m7277a("mloss", hashMap, abstractC1561a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m7283d(AbstractC1561a abstractC1561a) {
        this.sdk.m9145Ch().m9021a(abstractC1561a, "DID_LOAD");
        if (abstractC1561a.m7429xz().endsWith("load")) {
            this.sdk.m9145Ch().m9028j(abstractC1561a);
        }
        HashMap hashMap = new HashMap(3);
        hashMap.put("{LOAD_TIME_MS}", String.valueOf(abstractC1561a.m7415xJ()));
        if (abstractC1561a.getFormat().isFullscreenAd()) {
            C1790u.a m9608cH = this.sdk.m9143Cf().m9608cH(abstractC1561a.getAdUnitId());
            hashMap.put("{SHOW_ATTEMPT_COUNT}", String.valueOf(m9608cH.m9613Ff()));
            hashMap.put("{SHOW_ATTEMPT_TIMESTAMP_MS}", String.valueOf(m9608cH.m9612Fe()));
        }
        m7277a("load", hashMap, abstractC1561a);
    }

    /* renamed from: a */
    private void m7274a(MaxError maxError, AbstractC1561a abstractC1561a) {
        HashMap hashMap = new HashMap(3);
        hashMap.put("{LOAD_TIME_MS}", String.valueOf(abstractC1561a.m7415xJ()));
        if (abstractC1561a.getFormat().isFullscreenAd()) {
            C1790u.a m9608cH = this.sdk.m9143Cf().m9608cH(abstractC1561a.getAdUnitId());
            hashMap.put("{SHOW_ATTEMPT_COUNT}", String.valueOf(m9608cH.m9613Ff()));
            hashMap.put("{SHOW_ATTEMPT_TIMESTAMP_MS}", String.valueOf(m9608cH.m9612Fe()));
        }
        m7278a("mlerr", hashMap, maxError, abstractC1561a);
    }

    public void processAdapterInitializationPostback(C1566f c1566f, long j2, MaxAdapter.InitializationStatus initializationStatus, String str) {
        HashMap hashMap = new HashMap(2);
        hashMap.put("{INIT_STATUS}", String.valueOf(initializationStatus.getCode()));
        hashMap.put("{INIT_TIME_MS}", String.valueOf(j2));
        m7278a("minit", hashMap, new MaxErrorImpl(str), c1566f);
    }

    public void processRawAdImpressionPostback(AbstractC1561a abstractC1561a, AbstractC1558a.a aVar) {
        this.sdk.m9145Ch().m9021a(abstractC1561a, "WILL_DISPLAY");
        if (abstractC1561a.m7429xz().endsWith("mimp")) {
            this.sdk.m9145Ch().m9028j(abstractC1561a);
            C1804m.m9725a((MaxAdRevenueListener) aVar, (MaxAd) abstractC1561a);
        }
        HashMap hashMap = new HashMap(2);
        if (abstractC1561a instanceof C1563c) {
            hashMap.put("{TIME_TO_SHOW_MS}", String.valueOf(((C1563c) abstractC1561a).m7442ya()));
        }
        String emptyIfNull = StringUtils.emptyIfNull(this.sdk.m9128Bz());
        if (!((Boolean) this.sdk.m9165a(C1709b.aOA)).booleanValue()) {
            emptyIfNull = "";
        }
        hashMap.put("{CUID}", emptyIfNull);
        m7277a("mimp", hashMap, abstractC1561a);
    }

    public void processViewabilityAdImpressionPostback(AbstractC1565e abstractC1565e, long j2, AbstractC1558a.a aVar) {
        if (abstractC1565e.m7429xz().endsWith("vimp")) {
            this.sdk.m9145Ch().m9028j(abstractC1565e);
            C1804m.m9725a((MaxAdRevenueListener) aVar, (MaxAd) abstractC1565e);
        }
        HashMap hashMap = new HashMap(3);
        hashMap.put("{VIEWABILITY_FLAGS}", String.valueOf(j2));
        hashMap.put("{USED_VIEWABILITY_TIMER}", String.valueOf(abstractC1565e.m7466yw()));
        String emptyIfNull = StringUtils.emptyIfNull(this.sdk.m9128Bz());
        if (!((Boolean) this.sdk.m9165a(C1709b.aOA)).booleanValue()) {
            emptyIfNull = "";
        }
        hashMap.put("{CUID}", emptyIfNull);
        m7277a("mvimp", hashMap, abstractC1565e);
    }

    public void processCallbackAdImpressionPostback(AbstractC1561a abstractC1561a, AbstractC1558a.a aVar) {
        if (abstractC1561a.m7429xz().endsWith("cimp")) {
            this.sdk.m9145Ch().m9028j(abstractC1561a);
            C1804m.m9725a((MaxAdRevenueListener) aVar, (MaxAd) abstractC1561a);
        }
        HashMap hashMap = new HashMap(1);
        String emptyIfNull = StringUtils.emptyIfNull(this.sdk.m9128Bz());
        if (!((Boolean) this.sdk.m9165a(C1709b.aOA)).booleanValue()) {
            emptyIfNull = "";
        }
        hashMap.put("{CUID}", emptyIfNull);
        m7277a("mcimp", hashMap, abstractC1561a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m7267a(AbstractC1561a abstractC1561a, AbstractC1558a.a aVar) {
        this.sdk.m9145Ch().m9021a(abstractC1561a, "DID_CLICKED");
        this.sdk.m9145Ch().m9021a(abstractC1561a, "DID_CLICK");
        if (abstractC1561a.m7429xz().endsWith(CampaignEx.JSON_NATIVE_VIDEO_CLICK)) {
            this.sdk.m9145Ch().m9028j(abstractC1561a);
            C1804m.m9725a((MaxAdRevenueListener) aVar, (MaxAd) abstractC1561a);
        }
        HashMap hashMap = new HashMap(1);
        String emptyIfNull = StringUtils.emptyIfNull(this.sdk.m9128Bz());
        if (!((Boolean) this.sdk.m9165a(C1709b.aOA)).booleanValue()) {
            emptyIfNull = "";
        }
        hashMap.put("{CUID}", emptyIfNull);
        m7277a("mclick", hashMap, abstractC1561a);
    }

    public void processAdDisplayErrorPostbackForUserError(MaxError maxError, AbstractC1561a abstractC1561a) {
        m7275a(maxError, abstractC1561a, false);
    }

    /* renamed from: a */
    private void m7275a(MaxError maxError, AbstractC1561a abstractC1561a, boolean z) {
        m7279a("mierr", Collections.EMPTY_MAP, maxError, abstractC1561a, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m7276a(String str, C1568h c1568h, C1639g c1639g) {
        HashMap hashMap = new HashMap(2);
        CollectionUtils.putStringIfValid("{ADAPTER_VERSION}", c1639g.getAdapterVersion(), hashMap);
        CollectionUtils.putStringIfValid("{SDK_VERSION}", c1639g.getSdkVersion(), hashMap);
        m7278a("serr", hashMap, new MaxErrorImpl(str), c1568h);
    }

    /* renamed from: a */
    private void m7277a(String str, Map<String, String> map, C1566f c1566f) {
        m7278a(str, map, (MaxError) null, c1566f);
    }

    /* renamed from: a */
    private void m7278a(String str, Map<String, String> map, MaxError maxError, C1566f c1566f) {
        m7279a(str, map, maxError, c1566f, true);
    }

    /* renamed from: a */
    private void m7279a(String str, Map<String, String> map, MaxError maxError, C1566f c1566f, boolean z) {
        Map map2 = CollectionUtils.map(map);
        map2.put("{PLACEMENT}", z ? StringUtils.emptyIfNull(c1566f.getPlacement()) : "");
        map2.put("{CUSTOM_DATA}", z ? StringUtils.emptyIfNull(c1566f.m7489yG()) : "");
        if (c1566f instanceof AbstractC1561a) {
            map2.put("{CREATIVE_ID}", z ? StringUtils.emptyIfNull(((AbstractC1561a) c1566f).getCreativeId()) : "");
        }
        this.sdk.m9106BO().m8929a(new C1583d(str, map2, maxError, c1566f, this.sdk, z), C1742q.b.MEDIATION_POSTBACKS);
    }

    @Override // com.applovin.impl.sdk.AppLovinBroadcastManager.Receiver
    public void onReceive(Intent intent, Map<String, Object> map) {
        if ("com.applovin.render_process_gone".equals(intent.getAction())) {
            Object m9603Fd = this.sdk.m9143Cf().m9603Fd();
            if (m9603Fd instanceof AbstractC1561a) {
                m7275a((MaxError) MaxAdapterError.WEBVIEW_ERROR, (AbstractC1561a) m9603Fd, true);
            }
        }
    }

    /* renamed from: com.applovin.impl.mediation.MediationServiceImpl$a */
    public class C1541a implements AbstractC1558a.a, MaxAdListener, MaxAdRevenueListener, MaxAdViewAdListener, MaxRewardedAdListener {
        private final AbstractC1561a amK;
        private AbstractC1558a.a amL;

        @Override // com.applovin.mediation.MaxAdRequestListener
        public void onAdRequestStarted(String str) {
        }

        @Override // com.applovin.mediation.MaxAdRevenueListener
        public void onAdRevenuePaid(MaxAd maxAd) {
        }

        public C1541a(AbstractC1561a abstractC1561a, AbstractC1558a.a aVar) {
            this.amK = abstractC1561a;
            this.amL = aVar;
        }

        /* renamed from: a */
        public void m7287a(AbstractC1558a.a aVar) {
            this.amL = aVar;
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdLoaded(MaxAd maxAd) {
            m7288a(maxAd, null);
        }

        /* renamed from: a */
        public void m7288a(MaxAd maxAd, Bundle bundle) {
            this.amK.m7400S(bundle);
            this.amK.m7418xN();
            MediationServiceImpl.this.m7283d(this.amK);
            C1804m.m9713a((MaxAdListener) this.amL, maxAd);
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdLoadFailed(String str, MaxError maxError) {
            this.amK.m7418xN();
            MediationServiceImpl.this.m7268a(this.amK, maxError, this.amL);
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdDisplayed(MaxAd maxAd) {
            m7291b(maxAd, null);
        }

        /* renamed from: b */
        public void m7291b(MaxAd maxAd, Bundle bundle) {
            this.amK.m7400S(bundle);
            C1820x unused = MediationServiceImpl.this.logger;
            if (C1820x.m10022Fn()) {
                MediationServiceImpl.this.logger.m10033f("MediationService", "Scheduling impression for ad via callback...");
            }
            MediationServiceImpl.this.processCallbackAdImpressionPostback(this.amK, this.amL);
            MediationServiceImpl.this.sdk.m9109BR().m8783a(C1719f.aSU);
            MediationServiceImpl.this.sdk.m9109BR().m8783a(C1719f.aSX);
            if (!maxAd.getFormat().isFullscreenAd()) {
                MediationServiceImpl.this.sdk.m9145Ch().m9021a(this.amK, "DID_DISPLAY");
                C1804m.m9757b(this.amL, maxAd);
                return;
            }
            C1563c c1563c = (C1563c) maxAd;
            if (c1563c.m7451yk()) {
                MediationServiceImpl.this.sdk.m9145Ch().m9021a(this.amK, "DID_DISPLAY");
                MediationServiceImpl.this.sdk.m9143Cf().m9605ab(this.amK);
                C1804m.m9757b(this.amL, maxAd);
            } else {
                C1820x unused2 = MediationServiceImpl.this.logger;
                if (C1820x.m10022Fn()) {
                    MediationServiceImpl.this.logger.m10035h("MediationService", "Received ad display callback before attempting show".concat(c1563c.m7411xF() ? " for hybrid ad" : ""));
                }
            }
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdHidden(MaxAd maxAd) {
            m7292c(maxAd, null);
        }

        /* renamed from: c */
        public void m7292c(final MaxAd maxAd, Bundle bundle) {
            this.amK.m7400S(bundle);
            MediationServiceImpl.this.sdk.m9145Ch().m9021a((AbstractC1561a) maxAd, "DID_HIDE");
            AppLovinSdkUtils.runOnUiThreadDelayed(new Runnable() { // from class: com.applovin.impl.mediation.MediationServiceImpl$a$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    MediationServiceImpl.C1541a.this.m7286a(maxAd);
                }
            }, maxAd instanceof C1563c ? ((C1563c) maxAd).m7444yc() : 0L);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m7286a(MaxAd maxAd) {
            if (maxAd.getFormat().isFullscreenAd()) {
                MediationServiceImpl.this.sdk.m9143Cf().m9606ac(maxAd);
            }
            C1804m.m9776c(this.amL, maxAd);
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdClicked(MaxAd maxAd) {
            m7293d(maxAd, null);
        }

        /* renamed from: d */
        public void m7293d(MaxAd maxAd, Bundle bundle) {
            this.amK.m7400S(bundle);
            MediationServiceImpl.this.m7267a(this.amK, this.amL);
            C1804m.m9782d(this.amL, maxAd);
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdDisplayFailed(MaxAd maxAd, MaxError maxError) {
            m7289a(maxAd, maxError, (Bundle) null);
        }

        /* renamed from: a */
        public void m7289a(MaxAd maxAd, MaxError maxError, Bundle bundle) {
            this.amK.m7400S(bundle);
            MediationServiceImpl.this.m7282b(this.amK, maxError, this.amL);
            if ((maxAd.getFormat() == MaxAdFormat.REWARDED || maxAd.getFormat() == MaxAdFormat.REWARDED_INTERSTITIAL) && (maxAd instanceof C1563c)) {
                ((C1563c) maxAd).m7448yg();
            }
        }

        @Override // com.applovin.mediation.MaxRewardedAdListener
        public void onRewardedVideoStarted(MaxAd maxAd) {
            C1804m.m9788e(this.amL, maxAd);
        }

        @Override // com.applovin.mediation.MaxRewardedAdListener
        public void onRewardedVideoCompleted(MaxAd maxAd) {
            C1804m.m9793f(this.amL, maxAd);
        }

        @Override // com.applovin.mediation.MaxRewardedAdListener
        public void onUserRewarded(MaxAd maxAd, MaxReward maxReward) {
            m7290a(maxAd, maxReward, (Bundle) null);
        }

        /* renamed from: a */
        public void m7290a(MaxAd maxAd, MaxReward maxReward, Bundle bundle) {
            this.amK.m7400S(bundle);
            C1804m.m9717a(this.amL, maxAd, maxReward);
            MediationServiceImpl.this.sdk.m9106BO().m8929a(new C1586g((C1563c) maxAd, MediationServiceImpl.this.sdk), C1742q.b.MEDIATION_REWARD);
        }

        @Override // com.applovin.mediation.MaxAdViewAdListener
        public void onAdExpanded(MaxAd maxAd) {
            m7294e(maxAd, null);
        }

        /* renamed from: e */
        public void m7294e(MaxAd maxAd, Bundle bundle) {
            this.amK.m7400S(bundle);
            C1804m.m9798g(this.amL, maxAd);
        }

        @Override // com.applovin.mediation.MaxAdViewAdListener
        public void onAdCollapsed(MaxAd maxAd) {
            m7295f(maxAd, null);
        }

        /* renamed from: f */
        public void m7295f(MaxAd maxAd, Bundle bundle) {
            this.amK.m7400S(bundle);
            C1804m.m9802h(this.amL, maxAd);
        }
    }
}
