package com.ironsource.mediationsdk.demandOnly;

import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import com.ironsource.environment.ContextProvider;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.eventsmodule.C6924b;
import com.ironsource.mediationsdk.AbstractAdapter;
import com.ironsource.mediationsdk.C7043g;
import com.ironsource.mediationsdk.C7048h;
import com.ironsource.mediationsdk.C7067m;
import com.ironsource.mediationsdk.C7096o;
import com.ironsource.mediationsdk.C7098p;
import com.ironsource.mediationsdk.C7119t;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.auction.InterfaceC6983b;
import com.ironsource.mediationsdk.demandOnly.C7018r;
import com.ironsource.mediationsdk.demandOnly.InterfaceC7004d;
import com.ironsource.mediationsdk.demandOnly.InterfaceC7005e;
import com.ironsource.mediationsdk.events.C7034e;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.C7070a;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.sdk.BannerSmashListener;
import com.ironsource.mediationsdk.utils.C7143e;
import com.ironsource.mediationsdk.utils.ErrorBuilder;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.ironsource.services.C7304e;
import com.ironsource.services.InterfaceC7303d;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TimerTask;
import org.json.JSONObject;

/* renamed from: com.ironsource.mediationsdk.demandOnly.g */
/* loaded from: classes3.dex */
public class C7007g extends C7018r implements BannerSmashListener, InterfaceC6983b {

    /* renamed from: n */
    private C7143e f15454n;

    /* renamed from: o */
    private C7143e f15455o;

    /* renamed from: p */
    private String f15456p;

    /* renamed from: q */
    private String f15457q;

    /* renamed from: r */
    private C7067m f15458r;

    /* renamed from: s */
    private C7048h f15459s;

    /* renamed from: t */
    private ISDemandOnlyBannerLayout f15460t;

    /* renamed from: u */
    private final InterfaceC7303d f15461u;

    /* renamed from: v */
    private final InterfaceC7303d.a f15462v;

    /* renamed from: com.ironsource.mediationsdk.demandOnly.g$a */
    class a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ C7096o f15463a;

        a(C7096o c7096o) {
            this.f15463a = c7096o;
        }

        @Override // java.lang.Runnable
        public void run() {
            C7007g.this.m21282a(InterfaceC7005e.c.TROUBLESHOOTING_INSTANCE_AUCTION_REQUEST, (Object[][]) null);
            IronLog.INTERNAL.verbose("auction waterfallString = " + this.f15463a.getWaterfallString());
            C7007g.this.m21282a(InterfaceC7005e.c.TROUBLESHOOTING_INSTANCE_AUCTION_REQUEST_WATERFALL, new Object[][]{new Object[]{IronSourceConstants.EVENTS_EXT1, this.f15463a.getWaterfallString()}});
            C7007g.this.f15459s.m21716a(ContextProvider.getInstance().getApplicationContext(), this.f15463a, C7007g.this);
        }
    }

    /* renamed from: com.ironsource.mediationsdk.demandOnly.g$b */
    class b extends TimerTask {
        b() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            IronLog.INTERNAL.verbose("load timed out state=" + C7007g.this.m21370k());
            C7007g.this.m21285a(new IronSourceError(608, "load timed out"));
        }
    }

    public C7007g(String str, String str2, NetworkSettings networkSettings, long j2, AbstractAdapter abstractAdapter, C7048h c7048h) {
        super(new C7070a(networkSettings, networkSettings.getBannerSettings(), IronSource.AD_UNIT.BANNER), abstractAdapter);
        this.f15461u = C7304e.m23953e().mo23948b();
        this.f15462v = C7304e.m23952d().mo23947a();
        this.f15592f = j2;
        this.f15456p = str;
        this.f15457q = str2;
        this.f15458r = new C7067m();
        this.f15587a.initBannerForBidding(str, str2, this.f15589c, this);
        this.f15459s = c7048h;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m21282a(int i2, Object[][] objArr) {
        Map<String, Object> mo21295j = mo21295j();
        if (objArr != null) {
            try {
                for (Object[] objArr2 : objArr) {
                    if (objArr2[1] != null) {
                        mo21295j.put(objArr2[0].toString(), objArr2[1]);
                    }
                }
            } catch (Exception e2) {
                IronLog.INTERNAL.error(e2.getMessage());
            }
        }
        C7034e.m21481i().mo20696a(new C6924b(i2, new JSONObject(mo21295j)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m21285a(IronSourceError ironSourceError) {
        IronLog.INTERNAL.verbose("error = " + ironSourceError.getErrorMessage() + " smash - " + m21298s());
        if (m21363a(C7018r.a.LOAD_IN_PROGRESS, C7018r.a.NOT_LOADED)) {
            m21375p();
            m21286a(ironSourceError, C7143e.m22607a(this.f15454n));
            m21287a(this.f15458r.m21877b(), IronSourceUtils.getCurrentMethodName());
            if (m21289t()) {
                return;
            }
            this.f15460t.getListener().m21256a(m21371l(), ironSourceError);
        }
    }

    /* renamed from: a */
    private void m21286a(IronSourceError ironSourceError, long j2) {
        if (ironSourceError.getErrorCode() == 606) {
            m21282a(3306, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(ironSourceError.getErrorCode())}, new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(j2)}});
        } else {
            m21282a(3300, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(ironSourceError.getErrorCode())}, new Object[]{"reason", ironSourceError.getErrorMessage()}, new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(j2)}});
        }
    }

    /* renamed from: a */
    private void m21287a(List<String> list, String str) {
        m21358a(list, m21368h(), m21369i(), this.f15596j, str);
    }

    /* renamed from: c */
    private void m21288c(String str) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose();
        if (m21362a(C7018r.a.LOAD_IN_PROGRESS)) {
            if (str == null) {
                ironLog.verbose("serverData is null");
                m21285a(new IronSourceError(618, "No available ad to load"));
            } else {
                m21282a(InterfaceC7005e.c.TROUBLESHOOTING_INSTANCE_LOAD_WITH_ADM, (Object[][]) null);
                this.f15455o = new C7143e();
                this.f15587a.initBannerForBidding(this.f15456p, this.f15457q, this.f15589c, this);
                this.f15587a.loadBannerForDemandOnlyForBidding(this.f15589c, str, this.f15460t, this);
            }
        }
    }

    /* renamed from: t */
    private boolean m21289t() {
        ISDemandOnlyBannerLayout iSDemandOnlyBannerLayout = this.f15460t;
        return iSDemandOnlyBannerLayout == null || iSDemandOnlyBannerLayout.isDestroyed();
    }

    /* renamed from: u */
    private void m21290u() {
        IronLog.INTERNAL.verbose();
        IronSourceThreadManager.INSTANCE.postMediationBackgroundTask(new a(m21296q()));
    }

    /* renamed from: v */
    private void m21291v() {
        this.f15593g = null;
        this.f15594h = null;
        this.f15458r = new C7067m();
    }

    /* renamed from: w */
    private void m21292w() {
        IronLog.INTERNAL.verbose();
        m21359a(new b());
    }

    @Override // com.ironsource.mediationsdk.InterfaceC7027e
    /* renamed from: a */
    public void mo20975a(int i2, String str, int i3, String str2, long j2) {
        IronLog.INTERNAL.verbose("Auction failed. error " + i2 + " - " + str);
        this.f15593g = null;
        this.f15594h = null;
        m21282a(InterfaceC7005e.c.TROUBLESHOOTING_INSTANCE_AUCTION_FAILED, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(i2)}, new Object[]{"reason", str}, new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(j2)}, new Object[]{IronSourceConstants.EVENTS_EXT1, m21370k()}});
        if (m21362a(C7018r.a.LOAD_IN_PROGRESS)) {
            m21285a(new IronSourceError(621, "No available ad to load"));
        }
    }

    /* renamed from: a */
    public void m21293a(ISDemandOnlyBannerLayout iSDemandOnlyBannerLayout) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("state=" + m21370k());
        if (iSDemandOnlyBannerLayout == null) {
            m21282a(InterfaceC7005e.c.TROUBLESHOOTING_INSTANCE_UNABLE_TO_START_LOADING, new Object[][]{new Object[]{"reason", "bannerLayout is null | state: " + m21370k()}});
            return;
        }
        C7018r.a[] aVarArr = {C7018r.a.NOT_LOADED, C7018r.a.LOADED};
        C7018r.a aVar = C7018r.a.LOAD_IN_PROGRESS;
        C7018r.a m21356a = m21356a(aVarArr, aVar);
        if (m21356a == aVar || m21356a == C7018r.a.SHOW_IN_PROGRESS) {
            if (iSDemandOnlyBannerLayout.isDestroyed()) {
                m21282a(InterfaceC7005e.c.TROUBLESHOOTING_INSTANCE_UNABLE_TO_START_LOADING, new Object[][]{new Object[]{"reason", "bannerLayout is destroyed | state: " + m21370k()}});
                return;
            } else {
                String str = "banner layout in blocking state | state: " + m21370k();
                iSDemandOnlyBannerLayout.getListener().m21256a(m21371l(), new IronSourceError(619, str));
                m21282a(InterfaceC7005e.c.TROUBLESHOOTING_INSTANCE_UNABLE_TO_START_LOADING, new Object[][]{new Object[]{"reason", str}});
                return;
            }
        }
        m21291v();
        m21282a(3002, (Object[][]) null);
        if (!m21374o()) {
            ironLog.verbose("can't load banner when isOneFlow = false");
            m21285a(new IronSourceError(1063, "Missing configuration settings"));
            return;
        }
        this.f15460t = iSDemandOnlyBannerLayout;
        this.f15454n = new C7143e();
        m21292w();
        if (this.f15459s.m21723a()) {
            m21290u();
        } else {
            ironLog.verbose("can't load the banner the auction isn't enabled");
            m21285a(new IronSourceError(1063, "Missing server configuration"));
        }
    }

    /* renamed from: a */
    public void m21294a(ISDemandOnlyBannerLayout iSDemandOnlyBannerLayout, InterfaceC7025y interfaceC7025y) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("state=" + m21370k());
        if (iSDemandOnlyBannerLayout == null) {
            m21282a(InterfaceC7005e.c.TROUBLESHOOTING_INSTANCE_UNABLE_TO_START_LOADING, new Object[][]{new Object[]{"reason", "bannerLayout is null | state: " + m21370k()}});
            return;
        }
        C7018r.a[] aVarArr = {C7018r.a.NOT_LOADED, C7018r.a.LOADED};
        C7018r.a aVar = C7018r.a.LOAD_IN_PROGRESS;
        C7018r.a m21356a = m21356a(aVarArr, aVar);
        if (m21356a == aVar || m21356a == C7018r.a.SHOW_IN_PROGRESS) {
            if (iSDemandOnlyBannerLayout.isDestroyed()) {
                m21282a(InterfaceC7005e.c.TROUBLESHOOTING_INSTANCE_UNABLE_TO_START_LOADING, new Object[][]{new Object[]{"reason", "bannerLayout is destroyed | state: " + m21370k()}});
                return;
            } else {
                String str = "banner layout in blocking state | state: " + m21370k();
                iSDemandOnlyBannerLayout.getListener().m21256a(m21371l(), new IronSourceError(619, str));
                m21282a(InterfaceC7005e.c.TROUBLESHOOTING_INSTANCE_UNABLE_TO_START_LOADING, new Object[][]{new Object[]{"reason", str}});
                return;
            }
        }
        m21291v();
        m21282a(3002, (Object[][]) null);
        if (iSDemandOnlyBannerLayout.isDestroyed()) {
            m21285a(new IronSourceError(610, "bannerLayout is destroyed"));
            return;
        }
        this.f15460t = iSDemandOnlyBannerLayout;
        if (!m21373n()) {
            IronSourceError buildLoadFailedError = ErrorBuilder.buildLoadFailedError("loadBannerForBidder in IAB flow must be called by bidder instances");
            m21282a(3300, (Object[][]) null);
            m21285a(buildLoadFailedError);
            return;
        }
        try {
            C7043g.a aVar2 = (C7043g.a) interfaceC7025y.mo21387a(new C7020t());
            C7098p mo21276a = new InterfaceC7004d.a(aVar2.m21534h()).mo21276a(m21368h());
            if (mo21276a == null) {
                IronSourceError buildLoadFailedError2 = ErrorBuilder.buildLoadFailedError("loadBannerForBidder invalid enriched ADM");
                m21282a(3300, (Object[][]) null);
                m21285a(buildLoadFailedError2);
                return;
            }
            String m22215j = mo21276a.m22215j();
            if (m22215j == null) {
                ironLog.error("serverData is null");
                m21285a(new IronSourceError(618, "No available ad to load"));
                return;
            }
            m21365b(m22215j);
            m21357a(aVar2.m21527a());
            m21360a(aVar2.m21532f());
            m21282a(InterfaceC7005e.c.TROUBLESHOOTING_INSTANCE_LOAD_WITH_ADM, (Object[][]) null);
            this.f15458r.m21876a(mo21276a.m22207b());
            this.f15454n = new C7143e();
            m21292w();
            this.f15587a.initBannerForBidding(this.f15456p, this.f15457q, this.f15589c, this);
            this.f15587a.loadBannerForDemandOnlyForBidding(this.f15589c, m22215j, iSDemandOnlyBannerLayout, this);
        } catch (Exception e2) {
            m21285a(ErrorBuilder.buildLoadFailedError("loadBannerForBidder: Exception= " + e2.getMessage()));
        }
    }

    @Override // com.ironsource.mediationsdk.auction.InterfaceC6983b
    /* renamed from: a */
    public void mo21134a(C7043g.a aVar, int i2, long j2, int i3, String str) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose();
        this.f15593g = aVar.m21527a();
        this.f15594h = aVar.m21532f();
        InterfaceC7004d.a aVar2 = new InterfaceC7004d.a(aVar.m21534h());
        if (!TextUtils.isEmpty(str)) {
            m21282a(88002, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(i3)}, new Object[]{"reason", str}});
        }
        m21282a(InterfaceC7005e.c.TROUBLESHOOTING_INSTANCE_AUCTION_SUCCESS, new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(j2)}});
        m21282a(InterfaceC7005e.c.TROUBLESHOOTING_INSTANCE_AUCTION_RESPONSE_WATERFALL, new Object[][]{new Object[]{IronSourceConstants.EVENTS_EXT1, aVar2.mo21277a()}});
        if (m21362a(C7018r.a.LOAD_IN_PROGRESS)) {
            if (aVar2.isEmpty()) {
                IronSourceError ironSourceError = new IronSourceError(3306, "There is no available ad to load");
                ironLog.error("loadBanner - empty waterfall");
                m21285a(ironSourceError);
                return;
            }
            C7098p c7098p = aVar2.get(0);
            this.f15458r.m21876a(c7098p.m22207b());
            this.f15458r.m21880c(c7098p.m22212g());
            this.f15458r.m21878b(c7098p.m22211f());
            String m22215j = c7098p.m22215j();
            m21365b(m22215j);
            m21288c(m22215j);
        }
    }

    @Override // com.ironsource.mediationsdk.InterfaceC7027e
    /* renamed from: a */
    public void mo20987a(List<C7098p> list, String str, C7098p c7098p, JSONObject jSONObject, JSONObject jSONObject2, int i2, long j2, int i3, String str2) {
        IronLog.INTERNAL.error("onAuctionSuccess - Deprecated: Please use onAuctionSuccess(AuctionDataUtils.AuctionData auctionData, int auctionTrial, long elapsedTime, int troubleshootingErrorCode, String troubleshootingErrorMessage)");
    }

    @Override // com.ironsource.mediationsdk.demandOnly.C7018r
    /* renamed from: j */
    public Map<String, Object> mo21295j() {
        HashMap hashMap = new HashMap();
        try {
            if (m21289t()) {
                hashMap.put("reason", "banner is destroyed");
            } else {
                C7119t.m22390a(hashMap, this.f15460t.getSize());
            }
            AbstractAdapter abstractAdapter = this.f15587a;
            hashMap.put(IronSourceConstants.EVENTS_PROVIDER_ADAPTER_VERSION, abstractAdapter != null ? abstractAdapter.getVersion() : "");
            AbstractAdapter abstractAdapter2 = this.f15587a;
            hashMap.put(IronSourceConstants.EVENTS_PROVIDER_SDK_VERSION, abstractAdapter2 != null ? abstractAdapter2.getCoreSDKVersion() : "");
            hashMap.put(IronSourceConstants.EVENTS_SUB_PROVIDER_ID, this.f15588b.m21889i());
            hashMap.put(IronSourceConstants.EVENTS_PROVIDER, this.f15588b.m21881a());
            hashMap.put("isDemandOnly", 1);
            if (m21374o()) {
                hashMap.put("isOneFlow", 1);
            }
            hashMap.put(IronSourceConstants.EVENTS_PROGRAMMATIC, 1);
            hashMap.put("instanceType", Integer.valueOf(this.f15588b.m21884d()));
            if (!TextUtils.isEmpty(this.f15593g)) {
                hashMap.put("auctionId", this.f15593g);
            }
            JSONObject jSONObject = this.f15594h;
            if (jSONObject != null && jSONObject.length() > 0) {
                hashMap.put("genericParams", this.f15594h);
            }
            if (!TextUtils.isEmpty(this.f15596j)) {
                hashMap.put(IronSourceConstants.EVENTS_DYNAMIC_DEMAND_SOURCE_ID, this.f15596j);
            }
        } catch (Exception e2) {
            IronLog.INTERNAL.error("Instance: " + m21368h() + " " + e2.getMessage());
        }
        return hashMap;
    }

    @Override // com.ironsource.mediationsdk.sdk.BannerSmashListener
    public void onBannerAdClicked() {
        IronLog.INTERNAL.verbose("smash - " + m21298s());
        m21282a(3008, (Object[][]) null);
        if (m21289t()) {
            return;
        }
        this.f15460t.getListener().m21255a(m21371l());
    }

    @Override // com.ironsource.mediationsdk.sdk.BannerSmashListener
    public void onBannerAdLeftApplication() {
        IronLog.INTERNAL.verbose("smash - " + m21298s());
        m21282a(3304, (Object[][]) null);
        if (m21289t()) {
            return;
        }
        this.f15460t.getListener().m21257b(m21371l());
    }

    @Override // com.ironsource.mediationsdk.sdk.BannerSmashListener
    public void onBannerAdLoadFailed(IronSourceError ironSourceError) {
        IronLog.INTERNAL.verbose("smash - " + m21298s());
        m21282a(InterfaceC7005e.c.TROUBLESHOOTING_INSTANCE_LOAD_FAILED, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(ironSourceError.getErrorCode())}, new Object[]{"reason", ironSourceError.getErrorMessage()}, new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(C7143e.m22607a(this.f15455o))}});
        m21285a(ironSourceError);
    }

    @Override // com.ironsource.mediationsdk.sdk.BannerSmashListener
    public void onBannerAdLoaded(View view, FrameLayout.LayoutParams layoutParams) {
        IronLog.INTERNAL.verbose("smash = " + m21298s());
        InterfaceC7303d interfaceC7303d = this.f15461u;
        IronSource.AD_UNIT ad_unit = IronSource.AD_UNIT.BANNER;
        int mo23949a = interfaceC7303d.mo23949a(ad_unit);
        m21282a(InterfaceC7005e.c.TROUBLESHOOTING_INSTANCE_LOAD_SUCCESS, new Object[][]{new Object[]{"sessionDepth", Integer.valueOf(mo23949a)}, new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(C7143e.m22607a(this.f15455o))}});
        if (m21363a(C7018r.a.LOAD_IN_PROGRESS, C7018r.a.LOADED)) {
            m21375p();
            if (!m21289t()) {
                this.f15460t.m21250a(view, layoutParams);
            }
            m21282a(3005, new Object[][]{new Object[]{"sessionDepth", Integer.valueOf(mo23949a)}, new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(C7143e.m22607a(this.f15454n))}});
            this.f15462v.mo23950b(ad_unit);
            m21287a(this.f15458r.m21879c(), IronSourceUtils.getCurrentMethodName());
            if (m21289t()) {
                return;
            }
            this.f15460t.getListener().m21258c(m21371l());
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.BannerSmashListener
    public void onBannerAdScreenDismissed() {
    }

    @Override // com.ironsource.mediationsdk.sdk.BannerSmashListener
    public void onBannerAdScreenPresented() {
    }

    @Override // com.ironsource.mediationsdk.sdk.BannerSmashListener
    public void onBannerAdShown() {
        if (m21363a(C7018r.a.LOADED, C7018r.a.SHOW_IN_PROGRESS)) {
            IronLog.INTERNAL.verbose("smash - " + m21298s());
            m21282a(3009, (Object[][]) null);
            m21287a(this.f15458r.m21875a(), IronSourceUtils.getCurrentMethodName());
            if (m21289t()) {
                return;
            }
            this.f15460t.getListener().m21259d(m21371l());
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.BannerSmashListener
    public void onBannerInitFailed(IronSourceError ironSourceError) {
        IronLog.INTERNAL.verbose("smash - " + m21298s() + " " + ironSourceError.toString());
    }

    @Override // com.ironsource.mediationsdk.sdk.BannerSmashListener
    public void onBannerInitSuccess() {
        IronLog.INTERNAL.verbose("smash - " + m21298s());
    }

    /* renamed from: q */
    C7096o m21296q() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(m21368h());
        String str = "" + m21369i() + m21368h();
        C7096o c7096o = new C7096o(IronSource.AD_UNIT.BANNER);
        c7096o.m22179a(arrayList);
        c7096o.m22183b(str);
        c7096o.m22178a(m21371l());
        c7096o.m22184b(IronSourceUtils.isEncryptedResponse());
        c7096o.m22181a(true);
        c7096o.m22186c(true);
        c7096o.m22174a(this.f15460t.getSize());
        return c7096o;
    }

    /* renamed from: r */
    public void m21297r() {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose();
        m21356a(new C7018r.a[]{C7018r.a.LOADED, C7018r.a.LOAD_IN_PROGRESS, C7018r.a.SHOW_IN_PROGRESS}, C7018r.a.NOT_LOADED);
        if (m21289t()) {
            ironLog.error("Banner is null or already destroyed and can't be used anymore");
            return;
        }
        m21375p();
        ISDemandOnlyBannerLayout iSDemandOnlyBannerLayout = this.f15460t;
        if (iSDemandOnlyBannerLayout != null) {
            iSDemandOnlyBannerLayout.m21249a();
        }
        this.f15460t = null;
        AbstractAdapter abstractAdapter = this.f15587a;
        if (abstractAdapter == null) {
            ironLog.error("can't destroy adapter. mAdapter == null");
        } else {
            abstractAdapter.destroyBanner(this.f15589c);
        }
        m21282a(3305, (Object[][]) null);
        ironLog.verbose("banner layout was destroyed. bannerId: " + m21371l());
    }

    /* renamed from: s */
    public String m21298s() {
        return this.f15588b.m21888h().isMultipleInstances() ? this.f15588b.m21888h().getProviderTypeForReflection() : this.f15588b.m21888h().getProviderName();
    }
}
