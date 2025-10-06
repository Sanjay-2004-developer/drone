package com.ironsource.mediationsdk;

import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import com.ironsource.eventsmodule.C6924b;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.bidding.BiddingDataCallback;
import com.ironsource.mediationsdk.bidding.InterfaceC6990c;
import com.ironsource.mediationsdk.config.ConfigFile;
import com.ironsource.mediationsdk.events.C7034e;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.C7070a;
import com.ironsource.mediationsdk.model.C7078i;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.sdk.BannerSmashListener;
import com.ironsource.mediationsdk.timer.C7135c;
import com.ironsource.mediationsdk.utils.C7143e;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.Map;
import org.json.JSONObject;
import p441p.C8903c;

/* renamed from: com.ironsource.mediationsdk.t0 */
/* loaded from: classes3.dex */
public class C7120t0 extends AbstractC7161x0 implements BannerSmashListener, C7135c.a, InterfaceC6990c {

    /* renamed from: h */
    private C7104s f16587h;

    /* renamed from: i */
    private C7135c f16588i;

    /* renamed from: j */
    private a f16589j;

    /* renamed from: k */
    private InterfaceC7105s0 f16590k;

    /* renamed from: l */
    private IronSourceBannerLayout f16591l;

    /* renamed from: m */
    private String f16592m;

    /* renamed from: n */
    private JSONObject f16593n;

    /* renamed from: o */
    private int f16594o;

    /* renamed from: p */
    private String f16595p;

    /* renamed from: q */
    private C7078i f16596q;

    /* renamed from: r */
    private final Object f16597r;

    /* renamed from: s */
    private C7143e f16598s;

    /* renamed from: t */
    private boolean f16599t;

    /* renamed from: u */
    private boolean f16600u;

    /* renamed from: v */
    private JSONObject f16601v;

    /* renamed from: com.ironsource.mediationsdk.t0$a */
    protected enum a {
        NONE,
        INIT_IN_PROGRESS,
        READY_TO_LOAD,
        LOADING,
        LOADED,
        LOAD_FAILED,
        DESTROYED
    }

    C7120t0(C7104s c7104s, InterfaceC7105s0 interfaceC7105s0, NetworkSettings networkSettings, AbstractAdapter abstractAdapter, int i2, String str, JSONObject jSONObject, int i3, String str2, boolean z) {
        super(new C7070a(networkSettings, networkSettings.getBannerSettings(), IronSource.AD_UNIT.BANNER), abstractAdapter);
        this.f16597r = new Object();
        this.f16589j = a.NONE;
        this.f16587h = c7104s;
        this.f16588i = new C7135c(c7104s.m22337e());
        this.f16590k = interfaceC7105s0;
        this.f17054f = i2;
        this.f16592m = str;
        this.f16594o = i3;
        this.f16595p = str2;
        this.f16593n = jSONObject;
        this.f16599t = z;
        this.f16601v = null;
        if (m22782r()) {
            m22402u();
        }
    }

    C7120t0(C7104s c7104s, InterfaceC7105s0 interfaceC7105s0, NetworkSettings networkSettings, AbstractAdapter abstractAdapter, int i2, boolean z) {
        this(c7104s, interfaceC7105s0, networkSettings, abstractAdapter, i2, "", null, 0, "", z);
    }

    /* renamed from: A */
    private void m22393A() {
        IronLog.INTERNAL.verbose();
        m22398a(a.INIT_IN_PROGRESS);
        m22396D();
        try {
            if (this.f17049a != null) {
                if (m22781p()) {
                    this.f17049a.initBannerForBidding(this.f16587h.m22333a(), this.f16587h.m22342j(), this.f17052d, this);
                } else {
                    this.f17049a.initBanners(this.f16587h.m22333a(), this.f16587h.m22342j(), this.f17052d, this);
                }
            }
        } catch (Throwable th) {
            IronLog.INTERNAL.error("Exception while trying to init banner from " + this.f17049a.getProviderName() + ", exception =  " + th.getLocalizedMessage());
            th.printStackTrace();
            onBannerInitFailed(new IronSourceError(IronSourceError.ERROR_BN_INSTANCE_INIT_EXCEPTION, th.getLocalizedMessage()));
            m22404a(IronSourceConstants.TROUBLESHOOTING_BN_SMASH_UNEXPECTED_EXCEPTION, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(IronSourceConstants.errorCode_initFailed)}, new Object[]{"reason", th.getLocalizedMessage()}});
        }
    }

    /* renamed from: B */
    private boolean m22394B() {
        boolean z;
        synchronized (this.f16597r) {
            z = this.f16589j == a.DESTROYED;
        }
        return z;
    }

    /* renamed from: C */
    private boolean m22395C() {
        boolean z;
        synchronized (this.f16597r) {
            z = this.f16589j == a.LOADED;
        }
        return z;
    }

    /* renamed from: D */
    private void m22396D() {
        if (this.f17049a == null) {
            return;
        }
        try {
            String pluginType = ConfigFile.getConfigFile().getPluginType();
            if (TextUtils.isEmpty(pluginType)) {
                return;
            }
            this.f17049a.setPluginData(pluginType);
        } catch (Throwable th) {
            IronLog.INTERNAL.error("Exception while trying to set custom params from " + this.f17049a.getProviderName() + ", exception =  " + th.getLocalizedMessage());
            th.printStackTrace();
            m22404a(IronSourceConstants.TROUBLESHOOTING_BN_SMASH_UNEXPECTED_EXCEPTION, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(IronSourceConstants.errorCode_internal)}, new Object[]{"reason", th.getLocalizedMessage()}});
        }
    }

    /* renamed from: a */
    private void m22397a(IronSourceError ironSourceError) {
        boolean z = ironSourceError.getErrorCode() == 606;
        boolean z2 = this.f16599t;
        if (z) {
            m22404a(z2 ? IronSourceConstants.BN_INSTANCE_RELOAD_NO_FILL : 3306, new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(C7143e.m22607a(this.f16598s))}});
        } else {
            m22404a(z2 ? IronSourceConstants.BN_INSTANCE_RELOAD_ERROR : 3300, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(ironSourceError.getErrorCode())}, new Object[]{"reason", ironSourceError.getErrorMessage()}, new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(C7143e.m22607a(this.f16598s))}});
        }
        InterfaceC7105s0 interfaceC7105s0 = this.f16590k;
        if (interfaceC7105s0 != null) {
            interfaceC7105s0.mo22322a(ironSourceError, this, z);
        }
    }

    /* renamed from: a */
    private void m22398a(a aVar) {
        IronLog.INTERNAL.verbose(m22411y() + "state = " + aVar.name());
        synchronized (this.f16597r) {
            this.f16589j = aVar;
        }
    }

    /* renamed from: a */
    private void m22399a(String str, JSONObject jSONObject) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(m22773f());
        if (!m22400a(a.READY_TO_LOAD, a.LOADING)) {
            ironLog.error("wrong state - state = " + this.f16589j);
            return;
        }
        this.f16598s = new C7143e();
        m22403a(this.f16599t ? IronSourceConstants.BN_INSTANCE_RELOAD : 3002);
        if (this.f17049a != null) {
            try {
                if (m22781p()) {
                    this.f17049a.loadBannerForBidding(this.f17052d, this.f16601v, str, this.f16591l, this);
                } else {
                    this.f17049a.loadBanner(this.f17052d, this.f16601v, this.f16591l, this);
                }
            } catch (Throwable th) {
                IronLog.INTERNAL.error("Exception while trying to load banner from " + this.f17049a.getProviderName() + ", exception =  " + th.getLocalizedMessage());
                th.printStackTrace();
                onBannerAdLoadFailed(new IronSourceError(IronSourceError.ERROR_BN_LOAD_EXCEPTION, th.getLocalizedMessage()));
                m22404a(IronSourceConstants.TROUBLESHOOTING_BN_SMASH_UNEXPECTED_EXCEPTION, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(IronSourceConstants.errorCode_loadException)}, new Object[]{"reason", th.getLocalizedMessage()}});
            }
        }
    }

    /* renamed from: a */
    private boolean m22400a(a aVar, a aVar2) {
        boolean z;
        synchronized (this.f16597r) {
            if (this.f16589j == aVar) {
                IronLog.INTERNAL.verbose(m22411y() + "set state from '" + this.f16589j + "' to '" + aVar2 + "'");
                this.f16589j = aVar2;
                z = true;
            } else {
                z = false;
            }
        }
        return z;
    }

    /* renamed from: b */
    private boolean m22401b(int i2) {
        return i2 == 3005 || i2 == 3002 || i2 == 3012 || i2 == 3015 || i2 == 3008 || i2 == 3305 || i2 == 3300 || i2 == 3306 || i2 == 3307 || i2 == 3302 || i2 == 3303 || i2 == 3304 || i2 == 3009;
    }

    /* renamed from: u */
    private void m22402u() {
        IronLog.INTERNAL.verbose("isBidder = " + m22781p() + ", shouldEarlyInit = " + m22783s());
        this.f16600u = true;
        m22393A();
    }

    @Override // com.ironsource.mediationsdk.bidding.InterfaceC6990c
    /* renamed from: a */
    public Map<String, Object> mo21182a(AdData adData) {
        AbstractAdapter abstractAdapter;
        JSONObject m29414a = adData != null ? C8903c.m29414a(adData.getAdUnitData()) : null;
        if (!m22781p() || (abstractAdapter = this.f17049a) == null) {
            return null;
        }
        return abstractAdapter.getBannerBiddingData(this.f17052d, m29414a);
    }

    @Override // com.ironsource.mediationsdk.timer.C7135c.a
    /* renamed from: a */
    public void mo21075a() {
        IronSourceError ironSourceError;
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(m22773f());
        a aVar = a.INIT_IN_PROGRESS;
        a aVar2 = a.LOAD_FAILED;
        if (m22400a(aVar, aVar2)) {
            ironLog.verbose("init timed out");
            ironSourceError = new IronSourceError(IronSourceError.ERROR_BN_INSTANCE_INIT_TIMEOUT, "Timed out");
        } else {
            if (!m22400a(a.LOADING, aVar2)) {
                ironLog.error("unexpected state - " + this.f16589j);
                return;
            }
            ironLog.verbose("load timed out");
            ironSourceError = new IronSourceError(608, "Timed out");
        }
        m22397a(ironSourceError);
    }

    /* renamed from: a */
    public void m22403a(int i2) {
        m22404a(i2, (Object[][]) null);
    }

    /* renamed from: a */
    public void m22404a(int i2, Object[][] objArr) {
        Map<String, Object> m22778m = m22778m();
        if (m22394B()) {
            m22778m.put("reason", "banner is destroyed");
        } else {
            IronSourceBannerLayout ironSourceBannerLayout = this.f16591l;
            if (ironSourceBannerLayout != null) {
                C7119t.m22390a(m22778m, ironSourceBannerLayout.getSize());
            }
        }
        if (!TextUtils.isEmpty(this.f16592m)) {
            m22778m.put("auctionId", this.f16592m);
        }
        JSONObject jSONObject = this.f16593n;
        if (jSONObject != null && jSONObject.length() > 0) {
            m22778m.put("genericParams", this.f16593n);
        }
        C7078i c7078i = this.f16596q;
        if (c7078i != null) {
            m22778m.put("placement", c7078i.getPlacementName());
        }
        if (m22401b(i2)) {
            C7034e.m21481i().m21457a(m22778m, this.f16594o, this.f16595p);
        }
        m22778m.put("sessionDepth", Integer.valueOf(this.f17054f));
        if (objArr != null) {
            try {
                for (Object[] objArr2 : objArr) {
                    m22778m.put(objArr2[0].toString(), objArr2[1]);
                }
            } catch (Exception e2) {
                IronLog.INTERNAL.error(mo21080c() + " smash: BN sendMediationEvent " + Log.getStackTraceString(e2));
            }
        }
        C7034e.m21481i().mo20696a(new C6924b(i2, new JSONObject(m22778m)));
    }

    /* renamed from: a */
    public void m22405a(IronSourceBannerLayout ironSourceBannerLayout, C7078i c7078i, String str, JSONObject jSONObject) {
        InterfaceC7105s0 interfaceC7105s0;
        IronSourceError ironSourceError;
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(m22773f());
        this.f16596q = c7078i;
        this.f16601v = jSONObject;
        if (!C7119t.m22391b(ironSourceBannerLayout)) {
            String str2 = ironSourceBannerLayout == null ? "banner is null" : "banner is destroyed";
            ironLog.verbose(str2);
            interfaceC7105s0 = this.f16590k;
            ironSourceError = new IronSourceError(610, str2);
        } else {
            if (this.f17049a != null) {
                this.f16591l = ironSourceBannerLayout;
                this.f16588i.m22507a((C7135c.a) this);
                try {
                    if (m22781p()) {
                        m22399a(str, this.f16601v);
                    } else {
                        m22393A();
                    }
                    return;
                } catch (Throwable th) {
                    IronLog.INTERNAL.error("exception = " + th.getLocalizedMessage());
                    th.printStackTrace();
                    onBannerAdLoadFailed(new IronSourceError(IronSourceError.ERROR_BN_LOAD_EXCEPTION, th.getLocalizedMessage()));
                    return;
                }
            }
            ironLog.verbose("mAdapter is null");
            interfaceC7105s0 = this.f16590k;
            ironSourceError = new IronSourceError(IronSourceError.ERROR_BN_INSTANCE_LOAD_EMPTY_ADAPTER, "mAdapter is null");
        }
        interfaceC7105s0.mo22322a(ironSourceError, this, false);
    }

    @Override // com.ironsource.mediationsdk.bidding.InterfaceC6990c
    /* renamed from: a */
    public void mo21183a(AdData adData, BiddingDataCallback biddingDataCallback) {
        m22403a(IronSourceConstants.BN_INSTANCE_COLLECT_TOKEN);
        try {
            this.f17049a.collectBannerBiddingData(this.f17052d, adData != null ? C8903c.m29414a(adData.getAdUnitData()) : null, biddingDataCallback);
        } catch (Throwable th) {
            IronLog.INTERNAL.error("Exception while trying to collectBannerBiddingData from " + this.f17049a.getProviderName() + ", exception =  " + th.getLocalizedMessage());
            th.printStackTrace();
        }
    }

    @Override // com.ironsource.mediationsdk.AbstractC7161x0
    /* renamed from: d */
    public IronSource.AD_UNIT mo21824d() {
        return IronSource.AD_UNIT.BANNER;
    }

    @Override // com.ironsource.mediationsdk.AbstractC7161x0
    /* renamed from: k */
    public String mo21825k() {
        return "ProgBannerSmash";
    }

    @Override // com.ironsource.mediationsdk.sdk.BannerSmashListener
    public void onBannerAdClicked() {
        IronLog.INTERNAL.verbose(m22773f());
        m22403a(3008);
        InterfaceC7105s0 interfaceC7105s0 = this.f16590k;
        if (interfaceC7105s0 != null) {
            interfaceC7105s0.mo22325b(this);
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.BannerSmashListener
    public void onBannerAdLeftApplication() {
        IronLog.INTERNAL.verbose(m22773f());
        m22403a(3304);
        InterfaceC7105s0 interfaceC7105s0 = this.f16590k;
        if (interfaceC7105s0 != null) {
            interfaceC7105s0.mo22326c(this);
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.BannerSmashListener
    public void onBannerAdLoadFailed(IronSourceError ironSourceError) {
        IronLog.INTERNAL.verbose(m22411y() + "error = " + ironSourceError);
        this.f16588i.m22508e();
        if (m22400a(a.LOADING, a.LOAD_FAILED)) {
            m22397a(ironSourceError);
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.BannerSmashListener
    public void onBannerAdLoaded(View view, FrameLayout.LayoutParams layoutParams) {
        IronLog.INTERNAL.verbose(m22773f());
        this.f16588i.m22508e();
        if (!m22400a(a.LOADING, a.LOADED)) {
            m22403a(this.f16599t ? IronSourceConstants.BN_INSTANCE_UNEXPECTED_RELOAD_SUCCESS : IronSourceConstants.BN_INSTANCE_UNEXPECTED_LOAD_SUCCESS);
            return;
        }
        m22404a(this.f16599t ? IronSourceConstants.BN_INSTANCE_RELOAD_SUCCESS : 3005, new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(C7143e.m22607a(this.f16598s))}});
        InterfaceC7105s0 interfaceC7105s0 = this.f16590k;
        if (interfaceC7105s0 != null) {
            interfaceC7105s0.mo22324a(this, view, layoutParams);
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.BannerSmashListener
    public void onBannerAdScreenDismissed() {
        IronLog.INTERNAL.verbose(m22773f());
        m22403a(IronSourceConstants.BN_INSTANCE_DISMISS_SCREEN);
        InterfaceC7105s0 interfaceC7105s0 = this.f16590k;
        if (interfaceC7105s0 != null) {
            interfaceC7105s0.mo22328e(this);
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.BannerSmashListener
    public void onBannerAdScreenPresented() {
        IronLog.INTERNAL.verbose(m22773f());
        m22403a(IronSourceConstants.BN_INSTANCE_PRESENT_SCREEN);
        InterfaceC7105s0 interfaceC7105s0 = this.f16590k;
        if (interfaceC7105s0 != null) {
            interfaceC7105s0.mo22327d(this);
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.BannerSmashListener
    public void onBannerAdShown() {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(m22773f());
        if (m22395C()) {
            m22403a(3009);
            InterfaceC7105s0 interfaceC7105s0 = this.f16590k;
            if (interfaceC7105s0 != null) {
                interfaceC7105s0.mo22323a(this);
                return;
            }
            return;
        }
        ironLog.warning("wrong state - mState = " + this.f16589j);
        m22404a(IronSourceConstants.TROUBLESHOOTING_BN_SMASH_UNEXPECTED_STATE, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, 1}, new Object[]{"reason", "Wrong State - " + this.f16589j}, new Object[]{IronSourceConstants.EVENTS_EXT1, mo21080c()}});
    }

    @Override // com.ironsource.mediationsdk.sdk.BannerSmashListener
    public void onBannerInitFailed(IronSourceError ironSourceError) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(m22411y() + "error = " + ironSourceError);
        this.f16588i.m22508e();
        if (!m22400a(a.INIT_IN_PROGRESS, a.NONE)) {
            ironLog.warning("wrong state - mState = " + this.f16589j);
        } else {
            InterfaceC7105s0 interfaceC7105s0 = this.f16590k;
            if (interfaceC7105s0 != null) {
                interfaceC7105s0.mo22322a(ironSourceError, this, false);
            }
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.BannerSmashListener
    public void onBannerInitSuccess() {
        IronLog.INTERNAL.verbose(m22773f());
        if (m22400a(a.INIT_IN_PROGRESS, a.READY_TO_LOAD)) {
            if (this.f16600u) {
                this.f16600u = false;
            } else {
                if (m22781p()) {
                    return;
                }
                if (C7119t.m22391b(this.f16591l)) {
                    m22399a((String) null, this.f16601v);
                } else {
                    this.f16590k.mo22322a(new IronSourceError(IronSourceError.ERROR_BN_LOAD_EXCEPTION, this.f16591l == null ? "banner is null" : "banner is destroyed"), this, false);
                }
            }
        }
    }

    @Override // com.ironsource.mediationsdk.AbstractC7161x0
    /* renamed from: q */
    public void mo22406q() {
        this.f16588i.m22503d();
        super.mo22406q();
    }

    /* renamed from: t */
    public void m22407t() {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(m22773f());
        m22403a(3305);
        m22398a(a.DESTROYED);
        AbstractAdapter abstractAdapter = this.f17049a;
        if (abstractAdapter == null) {
            ironLog.warning("mAdapter == null");
            return;
        }
        try {
            abstractAdapter.destroyBanner(this.f17050b.m21888h().getBannerSettings());
        } catch (Throwable th) {
            IronLog.INTERNAL.error("Exception while trying to destroy banner from " + this.f17049a.getProviderName() + ", exception =  " + th.getLocalizedMessage());
            th.printStackTrace();
            m22404a(IronSourceConstants.TROUBLESHOOTING_BN_SMASH_UNEXPECTED_EXCEPTION, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(IronSourceConstants.errorCode_destroy)}, new Object[]{"reason", th.getLocalizedMessage()}});
        }
    }

    /* renamed from: v */
    public String m22408v() {
        return !TextUtils.isEmpty(this.f17050b.m21888h().getAdSourceNameForEvents()) ? this.f17050b.m21888h().getAdSourceNameForEvents() : m22776i();
    }

    /* renamed from: w */
    public AbstractAdapter m22409w() {
        return this.f17049a;
    }

    /* renamed from: x */
    public String m22410x() {
        return this.f16592m;
    }

    /* renamed from: y */
    public String m22411y() {
        return String.format("%s - ", m22773f());
    }

    /* renamed from: z */
    public String m22412z() {
        return this.f17050b.m21889i();
    }
}
