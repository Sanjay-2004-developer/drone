package com.ironsource.mediationsdk.demandOnly;

import android.text.TextUtils;
import android.util.Log;
import com.ironsource.environment.ContextProvider;
import com.ironsource.eventsmodule.C6924b;
import com.ironsource.mediationsdk.AbstractAdapter;
import com.ironsource.mediationsdk.C7043g;
import com.ironsource.mediationsdk.C7048h;
import com.ironsource.mediationsdk.C7067m;
import com.ironsource.mediationsdk.C7094n;
import com.ironsource.mediationsdk.C7096o;
import com.ironsource.mediationsdk.C7098p;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.auction.InterfaceC6982a;
import com.ironsource.mediationsdk.auction.InterfaceC6983b;
import com.ironsource.mediationsdk.demandOnly.C7018r;
import com.ironsource.mediationsdk.demandOnly.InterfaceC7004d;
import com.ironsource.mediationsdk.demandOnly.InterfaceC7010j;
import com.ironsource.mediationsdk.demandOnly.InterfaceC7019s;
import com.ironsource.mediationsdk.demandOnly.InterfaceC7026z;
import com.ironsource.mediationsdk.events.C7034e;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.C7070a;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.sdk.InterstitialSmashListener;
import com.ironsource.mediationsdk.utils.C7143e;
import com.ironsource.mediationsdk.utils.ErrorBuilder;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.ironsource.services.C7304e;
import com.ironsource.services.InterfaceC7303d;
import java.util.List;
import java.util.Map;
import java.util.TimerTask;
import org.json.JSONObject;

/* renamed from: com.ironsource.mediationsdk.demandOnly.l */
/* loaded from: classes3.dex */
public class C7012l extends C7018r implements InterfaceC7019s.a, InterstitialSmashListener, InterfaceC6983b {

    /* renamed from: n */
    private C7143e f15513n;

    /* renamed from: o */
    private C7143e f15514o;

    /* renamed from: p */
    private ISDemandOnlyInterstitialListener f15515p;

    /* renamed from: q */
    private C7067m f15516q;

    /* renamed from: r */
    private C7048h f15517r;

    /* renamed from: s */
    private InterfaceC7026z f15518s;

    /* renamed from: t */
    private final InterfaceC7303d f15519t;

    /* renamed from: u */
    private final InterfaceC7303d.a f15520u;

    /* renamed from: com.ironsource.mediationsdk.demandOnly.l$a */
    class a extends TimerTask {
        a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            IronLog.INTERNAL.verbose("load timed out state=" + C7012l.this.m21370k());
            C7012l.this.m21317a(new IronSourceError(1052, "load timed out"));
        }
    }

    /* renamed from: com.ironsource.mediationsdk.demandOnly.l$b */
    class b extends TimerTask {
        b() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            IronLog.INTERNAL.verbose("load timed out state=" + C7012l.this.m21370k());
            C7012l.this.m21317a(new IronSourceError(1052, "load timed out"));
        }
    }

    public C7012l(String str, String str2, NetworkSettings networkSettings, ISDemandOnlyInterstitialListener iSDemandOnlyInterstitialListener, long j2, AbstractAdapter abstractAdapter, C7048h c7048h) {
        super(new C7070a(networkSettings, networkSettings.getInterstitialSettings(), IronSource.AD_UNIT.INTERSTITIAL), abstractAdapter);
        this.f15518s = new InterfaceC7026z.b();
        this.f15519t = C7304e.m23953e().mo23948b();
        this.f15520u = C7304e.m23952d().mo23947a();
        this.f15515p = iSDemandOnlyInterstitialListener;
        this.f15592f = j2;
        this.f15517r = c7048h;
        this.f15587a.initInterstitial(str, str2, this.f15589c, this);
    }

    /* renamed from: a */
    private void m21306a(int i2, Object[][] objArr) {
        Map<String, Object> mo21295j = mo21295j();
        if (objArr != null) {
            try {
                for (Object[] objArr2 : objArr) {
                    mo21295j.put(objArr2[0].toString(), objArr2[1]);
                }
            } catch (Exception e2) {
                IronLog.INTERNAL.error("Exception: " + Log.getStackTraceString(e2));
            }
        }
        C7034e.m21481i().mo20696a(new C6924b(i2, new JSONObject(mo21295j)));
    }

    /* renamed from: a */
    private void m21307a(IronSourceError ironSourceError, long j2) {
        if (ironSourceError.getErrorCode() == 1158) {
            m21306a(2213, new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(j2)}, new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(ironSourceError.getErrorCode())}});
        } else {
            m21306a(2200, new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(j2)}, new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(ironSourceError.getErrorCode())}, new Object[]{"reason", ironSourceError.getErrorMessage()}});
        }
    }

    /* renamed from: a */
    private void m21308a(List<String> list, String str) {
        m21358a(list, m21368h(), m21369i(), this.f15596j, str);
    }

    /* renamed from: c */
    private void m21309c(InterfaceC7025y interfaceC7025y) {
        this.f15513n = new C7143e();
        m21359a(new a());
        if (!m21373n()) {
            m21317a(new IronSourceError(2303, "loadInterstitialWithAdm: must be called by bidder instance"));
            return;
        }
        try {
            C7043g.a aVar = (C7043g.a) interfaceC7025y.mo21387a(new C7020t());
            C7098p mo21276a = new InterfaceC7004d.a(aVar.m21534h()).mo21276a(m21368h());
            if (mo21276a == null) {
                IronSourceError buildLoadFailedError = ErrorBuilder.buildLoadFailedError("loadInterstitialWithAdm invalid enriched adm");
                m21306a(2303, (Object[][]) null);
                m21317a(buildLoadFailedError);
                return;
            }
            String m22215j = mo21276a.m22215j();
            if (m22215j == null) {
                IronLog.INTERNAL.error("serverData is null");
                m21317a(new IronSourceError(InterfaceC7010j.a.ERROR_INSTANCE_LOAD_EMPTY_SERVER_DATA, "No available ad to load"));
                return;
            }
            m21365b(m22215j);
            m21357a(aVar.m21527a());
            m21360a(aVar.m21532f());
            m21306a(InterfaceC7010j.c.TROUBLESHOOTING_INSTANCE_LOAD_WITH_ADM, (Object[][]) null);
            this.f15516q.m21876a(mo21276a.m22207b());
            this.f15514o = new C7143e();
            this.f15587a.loadInterstitialForBidding(this.f15589c, null, m22215j, this);
        } catch (Exception e2) {
            m21317a(ErrorBuilder.buildLoadFailedError("loadInterstitialWithAdm: Exception= " + e2.getMessage()));
        }
    }

    /* renamed from: c */
    private void m21310c(String str) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose();
        if (m21362a(C7018r.a.LOAD_IN_PROGRESS)) {
            if (str == null) {
                ironLog.verbose("serverData is null");
                m21317a(new IronSourceError(InterfaceC7010j.a.ERROR_INSTANCE_LOAD_EMPTY_SERVER_DATA, "No available ad to load"));
            } else {
                m21306a(InterfaceC7010j.c.TROUBLESHOOTING_INSTANCE_LOAD_WITH_ADM, (Object[][]) null);
                this.f15587a.loadInterstitialForBidding(this.f15589c, null, str, this);
            }
        }
    }

    /* renamed from: q */
    private C7096o m21311q() {
        String str = m21369i() + m21368h();
        C7096o c7096o = new C7096o(this.f15599m);
        c7096o.m22184b(IronSourceUtils.isEncryptedResponse());
        c7096o.m22181a(true);
        c7096o.m22186c(true);
        c7096o.m22183b(str);
        c7096o.m22178a(m21371l());
        c7096o.m22173a(this.f15519t.mo23949a(this.f15599m));
        C7094n c7094n = new C7094n(m21368h(), false);
        c7094n.m22115a(this.f15518s.getPlumbus());
        Map<String, Object> interstitialBiddingData = this.f15587a.getInterstitialBiddingData(this.f15589c, new JSONObject());
        if (interstitialBiddingData != null) {
            c7094n.m22118b(interstitialBiddingData);
        }
        c7096o.m22177a(c7094n);
        return c7096o;
    }

    /* renamed from: r */
    private void m21312r() {
        this.f15514o = new C7143e();
        this.f15587a.loadInterstitial(this.f15589c, null, this);
    }

    /* renamed from: s */
    private void m21313s() {
        if (!this.f15517r.m21723a()) {
            IronLog.INTERNAL.verbose("can't load the interstitial the auction isn't enabled");
            m21317a(new IronSourceError(1063, "Missing server configuration"));
            return;
        }
        m21306a(InterfaceC7010j.c.TROUBLESHOOTING_INSTANCE_AUCTION_REQUEST, (Object[][]) null);
        C7096o m21311q = m21311q();
        IronLog.INTERNAL.verbose("auction waterfallString = " + m21311q.getWaterfallString());
        m21306a(InterfaceC7010j.c.TROUBLESHOOTING_INSTANCE_AUCTION_REQUEST_WATERFALL, new Object[][]{new Object[]{IronSourceConstants.EVENTS_EXT1, m21311q.getWaterfallString()}});
        this.f15517r.m21716a(ContextProvider.getInstance().getApplicationContext(), m21311q, this);
    }

    /* renamed from: t */
    private void m21314t() {
        this.f15593g = null;
        this.f15594h = null;
        this.f15596j = null;
        this.f15516q = new C7067m();
    }

    /* renamed from: u */
    private void m21315u() {
        this.f15513n = new C7143e();
        m21359a(new b());
        if (m21373n()) {
            IronSourceError buildLoadFailedError = ErrorBuilder.buildLoadFailedError("loadInterstitial must be called by non bidder instances");
            m21306a(2303, (Object[][]) null);
            m21317a(buildLoadFailedError);
        } else if (m21374o()) {
            m21313s();
        } else {
            m21312r();
        }
    }

    @Override // com.ironsource.mediationsdk.InterfaceC7027e
    /* renamed from: a */
    public void mo20975a(int i2, String str, int i3, String str2, long j2) {
        IronLog.INTERNAL.verbose("error " + i2 + " - " + str);
        this.f15593g = null;
        this.f15594h = null;
        m21306a(InterfaceC7010j.c.TROUBLESHOOTING_INSTANCE_AUCTION_FAILED, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(i2)}, new Object[]{"reason", str}, new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(j2)}, new Object[]{IronSourceConstants.EVENTS_EXT1, m21370k()}});
        if (m21362a(C7018r.a.LOAD_IN_PROGRESS)) {
            m21317a(new IronSourceError(InterfaceC7010j.a.ERROR_INSTANCE_LOAD_AUCTION_FAILED, "No available ad to load"));
        }
    }

    @Override // com.ironsource.mediationsdk.demandOnly.InterfaceC7019s.a
    /* renamed from: a */
    public void mo21316a(InterfaceC7025y interfaceC7025y) {
        IronLog.INTERNAL.verbose("state=" + m21370k());
        C7018r.a aVar = C7018r.a.NOT_LOADED;
        C7018r.a aVar2 = C7018r.a.LOADED;
        C7018r.a aVar3 = C7018r.a.LOAD_IN_PROGRESS;
        C7018r.a m21356a = m21356a(new C7018r.a[]{aVar, aVar2}, aVar3);
        if (m21356a != aVar && m21356a != aVar2) {
            m21317a(new IronSourceError(1050, m21356a == aVar3 ? "load already in progress" : "cannot load because show is in progress"));
            return;
        }
        m21314t();
        m21306a(2002, (Object[][]) null);
        m21309c(interfaceC7025y);
    }

    @Override // com.ironsource.mediationsdk.auction.InterfaceC6983b
    /* renamed from: a */
    public void mo21134a(C7043g.a aVar, int i2, long j2, int i3, String str) {
        String str2;
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose();
        this.f15593g = aVar.m21527a();
        this.f15594h = aVar.m21532f();
        InterfaceC7004d.a aVar2 = new InterfaceC7004d.a(aVar.m21534h());
        if (aVar2.isEmpty()) {
            str2 = "";
        } else {
            InterfaceC6982a m21533g = aVar.m21533g();
            if (m21533g != null) {
                this.f15518s = m21533g.mo21133a(m21371l());
            }
            C7098p c7098p = aVar2.get(0);
            this.f15516q.m21876a(c7098p.m22207b());
            this.f15516q.m21880c(c7098p.m22212g());
            this.f15516q.m21878b(c7098p.m22211f());
            str2 = c7098p.m22215j();
            m21365b(str2);
        }
        if (!TextUtils.isEmpty(str)) {
            m21306a(88002, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(i3)}, new Object[]{"reason", str}});
        }
        m21306a(InterfaceC7010j.c.TROUBLESHOOTING_INSTANCE_AUCTION_SUCCESS, new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(j2)}});
        m21306a(InterfaceC7010j.c.TROUBLESHOOTING_INSTANCE_AUCTION_RESPONSE_WATERFALL, new Object[][]{new Object[]{IronSourceConstants.EVENTS_EXT1, aVar2.mo21277a()}});
        if (m21362a(C7018r.a.LOAD_IN_PROGRESS)) {
            if (!aVar2.isEmpty()) {
                m21310c(str2);
                return;
            }
            IronSourceError ironSourceError = new IronSourceError(1158, "There is no available ad to load");
            ironLog.error("interstitial - empty waterfall");
            m21317a(ironSourceError);
        }
    }

    /* renamed from: a */
    void m21317a(IronSourceError ironSourceError) {
        IronLog.INTERNAL.verbose("instanceName = " + m21368h() + ", error = " + ironSourceError.getErrorMessage());
        m21375p();
        if (m21363a(C7018r.a.LOAD_IN_PROGRESS, C7018r.a.NOT_LOADED)) {
            m21307a(ironSourceError, C7143e.m22607a(this.f15513n));
            m21308a(this.f15516q.m21877b(), IronSourceUtils.getCurrentMethodName());
            this.f15515p.onInterstitialAdLoadFailed(m21371l(), ironSourceError);
        }
    }

    @Override // com.ironsource.mediationsdk.InterfaceC7027e
    /* renamed from: a */
    public void mo20987a(List<C7098p> list, String str, C7098p c7098p, JSONObject jSONObject, JSONObject jSONObject2, int i2, long j2, int i3, String str2) {
        IronLog.INTERNAL.error("Deprecated: Please use onAuctionSuccess(AuctionDataUtils.AuctionData auctionData, int auctionTrial, long elapsedTime, int troubleshootingErrorCode, String troubleshootingErrorMessage)");
    }

    @Override // com.ironsource.mediationsdk.demandOnly.InterfaceC7019s.a
    /* renamed from: a */
    public boolean mo21318a() {
        boolean z = false;
        if (!m21362a(C7018r.a.LOADED)) {
            return false;
        }
        try {
            z = this.f15587a.isInterstitialReady(this.f15589c);
            m21306a(z ? 2211 : 2212, (Object[][]) null);
        } catch (Exception e2) {
            IronLog.INTERNAL.error("exception=" + e2.getMessage());
        }
        return z;
    }

    @Override // com.ironsource.mediationsdk.demandOnly.InterfaceC7019s.a
    /* renamed from: b */
    public void mo21319b() {
        IronLog.INTERNAL.verbose("instanceName = " + m21368h() + ", state=" + m21370k());
        m21306a(2201, (Object[][]) null);
        C7018r.a aVar = C7018r.a.LOADED;
        C7018r.a aVar2 = C7018r.a.SHOW_IN_PROGRESS;
        if (m21363a(aVar, aVar2)) {
            this.f15587a.showInterstitial(this.f15589c, this);
        } else {
            onInterstitialAdShowFailed(m21362a(aVar2) ? new IronSourceError(1064, "showInterstitial error: can't show ad while an ad is already showing") : m21362a(C7018r.a.LOAD_IN_PROGRESS) ? new IronSourceError(1065, "showInterstitial error: can't show ad while an ad is loading") : new IronSourceError(1066, "showInterstitial error: no available ads to show"));
        }
    }

    @Override // com.ironsource.mediationsdk.demandOnly.InterfaceC7019s.a
    /* renamed from: c */
    public void mo21320c() {
        IronLog.INTERNAL.verbose("state=" + m21370k());
        C7018r.a aVar = C7018r.a.NOT_LOADED;
        C7018r.a aVar2 = C7018r.a.LOADED;
        C7018r.a aVar3 = C7018r.a.LOAD_IN_PROGRESS;
        C7018r.a m21356a = m21356a(new C7018r.a[]{aVar, aVar2}, aVar3);
        if (m21356a != aVar && m21356a != aVar2) {
            this.f15515p.onInterstitialAdLoadFailed(m21371l(), new IronSourceError(1050, m21356a == aVar3 ? "load already in progress" : "cannot load because show is in progress"));
            return;
        }
        m21314t();
        m21306a(2002, (Object[][]) null);
        m21315u();
    }

    @Override // com.ironsource.mediationsdk.sdk.InterstitialSmashListener
    public void onInterstitialAdClicked() {
        IronLog.ADAPTER_CALLBACK.verbose("instance name= " + m21368h());
        m21306a(2006, new Object[0][]);
        this.f15515p.onInterstitialAdClicked(m21371l());
    }

    @Override // com.ironsource.mediationsdk.sdk.InterstitialSmashListener
    public void onInterstitialAdClosed() {
        m21364b(C7018r.a.NOT_LOADED);
        IronLog.ADAPTER_CALLBACK.verbose("instance name= " + m21368h());
        m21306a(2204, new Object[][]{new Object[]{"sessionDepth", Integer.valueOf(this.f15519t.mo23949a(this.f15599m))}});
        this.f15520u.mo23950b(this.f15599m);
        this.f15515p.onInterstitialAdClosed(m21371l());
    }

    @Override // com.ironsource.mediationsdk.sdk.InterstitialSmashListener
    public void onInterstitialAdLoadFailed(IronSourceError ironSourceError) {
        IronLog.ADAPTER_CALLBACK.verbose("error=" + ironSourceError.getErrorMessage() + " instance name= " + m21368h() + " state=" + m21370k());
        m21306a(InterfaceC7010j.c.TROUBLESHOOTING_INSTANCE_LOAD_FAILED, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(ironSourceError.getErrorCode())}, new Object[]{"reason", ironSourceError.getErrorMessage()}, new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(C7143e.m22607a(this.f15514o))}});
        m21317a(ironSourceError);
    }

    @Override // com.ironsource.mediationsdk.sdk.InterstitialSmashListener
    public void onInterstitialAdOpened() {
        IronLog.ADAPTER_CALLBACK.verbose("instance name= " + m21368h());
        m21306a(2005, new Object[0][]);
        m21308a(this.f15516q.m21875a(), IronSourceUtils.getCurrentMethodName());
        this.f15515p.onInterstitialAdOpened(m21371l());
    }

    @Override // com.ironsource.mediationsdk.sdk.InterstitialSmashListener
    public void onInterstitialAdReady() {
        IronLog.ADAPTER_CALLBACK.verbose("instance name= " + m21368h() + " state=" + m21370k());
        m21375p();
        m21306a(InterfaceC7010j.c.TROUBLESHOOTING_INSTANCE_LOAD_SUCCESS, new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(C7143e.m22607a(this.f15514o))}});
        if (m21363a(C7018r.a.LOAD_IN_PROGRESS, C7018r.a.LOADED)) {
            m21306a(2003, new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(C7143e.m22607a(this.f15513n))}});
            m21308a(this.f15516q.m21879c(), IronSourceUtils.getCurrentMethodName());
            this.f15515p.onInterstitialAdReady(m21371l());
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.InterstitialSmashListener
    public void onInterstitialAdShowFailed(IronSourceError ironSourceError) {
        IronLog.ADAPTER_CALLBACK.verbose("error=" + ironSourceError.toString() + " instance name= " + m21368h() + " state=" + m21370k());
        m21364b(C7018r.a.NOT_LOADED);
        m21306a(2203, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(ironSourceError.getErrorCode())}, new Object[]{"reason", ironSourceError.getErrorMessage()}});
        this.f15515p.onInterstitialAdShowFailed(m21371l(), ironSourceError);
    }

    @Override // com.ironsource.mediationsdk.sdk.InterstitialSmashListener
    public void onInterstitialAdShowSucceeded() {
    }

    @Override // com.ironsource.mediationsdk.sdk.InterstitialSmashListener
    public void onInterstitialAdVisible() {
        IronLog.ADAPTER_CALLBACK.verbose("instance name= " + m21368h());
        m21306a(2210, new Object[0][]);
    }

    @Override // com.ironsource.mediationsdk.sdk.InterstitialSmashListener
    public void onInterstitialInitFailed(IronSourceError ironSourceError) {
    }

    @Override // com.ironsource.mediationsdk.sdk.InterstitialSmashListener
    public void onInterstitialInitSuccess() {
    }
}
