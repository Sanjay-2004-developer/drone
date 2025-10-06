package com.ironsource.mediationsdk.demandOnly;

import android.text.TextUtils;
import android.util.Log;
import com.ironsource.environment.ContextProvider;
import com.ironsource.eventsmodule.C6924b;
import com.ironsource.mediationsdk.AbstractAdapter;
import com.ironsource.mediationsdk.C7043g;
import com.ironsource.mediationsdk.C7044g0;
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
import com.ironsource.mediationsdk.demandOnly.InterfaceC7015o;
import com.ironsource.mediationsdk.demandOnly.InterfaceC7019s;
import com.ironsource.mediationsdk.demandOnly.InterfaceC7026z;
import com.ironsource.mediationsdk.events.C7038i;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.C7070a;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener;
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

/* renamed from: com.ironsource.mediationsdk.demandOnly.q */
/* loaded from: classes3.dex */
public class C7017q extends C7018r implements InterfaceC7019s.b, RewardedVideoSmashListener, InterfaceC6983b {

    /* renamed from: n */
    private C7143e f15578n;

    /* renamed from: o */
    private C7143e f15579o;

    /* renamed from: p */
    private ISDemandOnlyRewardedVideoListener f15580p;

    /* renamed from: q */
    private C7067m f15581q;

    /* renamed from: r */
    private C7048h f15582r;

    /* renamed from: s */
    private InterfaceC7026z f15583s;

    /* renamed from: t */
    private final InterfaceC7303d f15584t;

    /* renamed from: u */
    private final InterfaceC7303d.a f15585u;

    /* renamed from: com.ironsource.mediationsdk.demandOnly.q$a */
    class a extends TimerTask {
        a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            IronLog.INTERNAL.verbose("load timed out state=" + C7017q.this.m21370k());
            C7017q.this.m21351a(new IronSourceError(1055, "load timed out"));
        }
    }

    C7017q(String str, String str2, NetworkSettings networkSettings, ISDemandOnlyRewardedVideoListener iSDemandOnlyRewardedVideoListener, long j2, AbstractAdapter abstractAdapter, C7048h c7048h) {
        super(new C7070a(networkSettings, networkSettings.getRewardedVideoSettings(), IronSource.AD_UNIT.REWARDED_VIDEO), abstractAdapter);
        this.f15583s = new InterfaceC7026z.b();
        this.f15584t = C7304e.m23953e().mo23948b();
        this.f15585u = C7304e.m23952d().mo23947a();
        this.f15580p = iSDemandOnlyRewardedVideoListener;
        this.f15592f = j2;
        this.f15582r = c7048h;
        this.f15587a.initRewardedVideoForDemandOnly(str, str2, this.f15589c, this);
    }

    /* renamed from: a */
    private void m21339a(int i2, Object[][] objArr) {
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
        C7038i.m21482i().mo20696a(new C6924b(i2, new JSONObject(mo21295j)));
    }

    /* renamed from: a */
    private void m21340a(IronSourceError ironSourceError, long j2) {
        if (ironSourceError.getErrorCode() == 1058) {
            m21339a(1213, new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(j2)}, new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(ironSourceError.getErrorCode())}});
        } else {
            m21339a(1200, new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(j2)}, new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(ironSourceError.getErrorCode())}, new Object[]{"reason", ironSourceError.getErrorMessage()}});
        }
    }

    /* renamed from: a */
    private void m21341a(List<String> list, String str) {
        m21358a(list, m21368h(), m21369i(), this.f15596j, str);
    }

    /* renamed from: c */
    private void m21342c(InterfaceC7025y interfaceC7025y) {
        this.f15578n = new C7143e();
        m21359a(m21346s());
        if (!m21373n()) {
            m21351a(new IronSourceError(InterfaceC7015o.a.LOAD_ERROR, "loadRewardedVideoWithAdm: must be called by bidder instance"));
            return;
        }
        try {
            C7043g.a aVar = (C7043g.a) interfaceC7025y.mo21387a(new C7020t());
            C7098p mo21276a = new InterfaceC7004d.a(aVar.m21534h()).mo21276a(m21368h());
            if (mo21276a == null) {
                IronSourceError buildLoadFailedError = ErrorBuilder.buildLoadFailedError("loadRewardedVideoWithAdm invalid enriched adm");
                m21339a(InterfaceC7015o.a.LOAD_ERROR, (Object[][]) null);
                m21351a(buildLoadFailedError);
                return;
            }
            String m22215j = mo21276a.m22215j();
            if (m22215j == null) {
                IronLog.INTERNAL.error("serverData is null");
                m21351a(new IronSourceError(1062, "No available ad to load"));
                return;
            }
            m21365b(m22215j);
            m21357a(aVar.m21527a());
            m21360a(aVar.m21532f());
            m21339a(InterfaceC7015o.c.INSTANCE_LOAD_WITH_ADM, (Object[][]) null);
            this.f15581q.m21876a(mo21276a.m22207b());
            this.f15579o = new C7143e();
            this.f15587a.loadRewardedVideoForBidding(this.f15589c, null, m22215j, this);
        } catch (Exception e2) {
            m21351a(ErrorBuilder.buildLoadFailedError("loadRewardedVideoWithAdm: Exception= " + e2.getMessage()));
        }
    }

    /* renamed from: c */
    private void m21343c(String str) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose();
        if (m21362a(C7018r.a.LOAD_IN_PROGRESS)) {
            if (str == null) {
                ironLog.verbose("serverData is null");
                m21351a(new IronSourceError(1062, "No available ad to load"));
            } else {
                m21339a(InterfaceC7015o.c.INSTANCE_LOAD_WITH_ADM, (Object[][]) null);
                this.f15587a.loadRewardedVideoForBidding(this.f15589c, null, str, this);
            }
        }
    }

    /* renamed from: q */
    private IronSourceError m21344q() {
        return m21362a(C7018r.a.SHOW_IN_PROGRESS) ? new IronSourceError(1067, "showRewardedVideo error: can't show ad while an ad is already showing") : m21362a(C7018r.a.LOAD_IN_PROGRESS) ? new IronSourceError(1068, "showRewardedVideo error: can't show ad while an ad is loading") : new IronSourceError(1069, "showRewardedVideo error: no available ads to show");
    }

    /* renamed from: r */
    private C7096o m21345r() {
        String str = m21369i() + m21368h();
        C7096o c7096o = new C7096o(this.f15599m);
        c7096o.m22184b(IronSourceUtils.isEncryptedResponse());
        c7096o.m22181a(true);
        c7096o.m22186c(true);
        c7096o.m22183b(str);
        c7096o.m22178a(m21371l());
        c7096o.m22173a(this.f15584t.mo23949a(this.f15599m));
        C7094n c7094n = new C7094n(m21368h(), false);
        c7094n.m22115a(this.f15583s.getPlumbus());
        Map<String, Object> rewardedVideoBiddingData = this.f15587a.getRewardedVideoBiddingData(this.f15589c, new JSONObject());
        if (rewardedVideoBiddingData != null) {
            c7094n.m22118b(rewardedVideoBiddingData);
        }
        c7096o.m22177a(c7094n);
        return c7096o;
    }

    /* renamed from: s */
    private TimerTask m21346s() {
        return new a();
    }

    /* renamed from: t */
    private void m21347t() {
        this.f15579o = new C7143e();
        this.f15587a.loadRewardedVideo(this.f15589c, null, this);
    }

    /* renamed from: u */
    private void m21348u() {
        if (!this.f15582r.m21723a()) {
            IronLog.INTERNAL.verbose("can't load the rewarded video the auction isn't enabled");
            m21351a(new IronSourceError(1063, "Missing server configuration"));
            return;
        }
        m21339a(InterfaceC7015o.c.INSTANCE_AUCTION_REQUEST, (Object[][]) null);
        C7096o m21345r = m21345r();
        IronLog.INTERNAL.verbose("auction waterfallString = " + m21345r.getWaterfallString());
        m21339a(InterfaceC7015o.c.INSTANCE_AUCTION_REQUEST_WATERFALL, new Object[][]{new Object[]{IronSourceConstants.EVENTS_EXT1, m21345r.getWaterfallString()}});
        this.f15582r.m21716a(ContextProvider.getInstance().getApplicationContext(), m21345r, this);
    }

    /* renamed from: v */
    private void m21349v() {
        this.f15593g = null;
        this.f15594h = null;
        this.f15596j = null;
        this.f15581q = new C7067m();
    }

    /* renamed from: w */
    private void m21350w() {
        this.f15578n = new C7143e();
        m21359a(m21346s());
        if (m21373n()) {
            IronSourceError buildLoadFailedError = ErrorBuilder.buildLoadFailedError("loadRewardedVideo must be called by non bidder instances");
            m21339a(InterfaceC7015o.a.LOAD_ERROR, (Object[][]) null);
            m21351a(buildLoadFailedError);
        } else if (m21374o()) {
            m21348u();
        } else {
            m21347t();
        }
    }

    @Override // com.ironsource.mediationsdk.InterfaceC7027e
    /* renamed from: a */
    public void mo20975a(int i2, String str, int i3, String str2, long j2) {
        IronLog.INTERNAL.verbose("Auction failed. error " + i2 + " - " + str);
        this.f15593g = null;
        this.f15594h = null;
        m21339a(InterfaceC7015o.c.INSTANCE_AUCTION_FAILED, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(i2)}, new Object[]{"reason", str}, new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(j2)}, new Object[]{IronSourceConstants.EVENTS_EXT1, m21370k()}});
        if (m21362a(C7018r.a.LOAD_IN_PROGRESS)) {
            m21351a(new IronSourceError(InterfaceC7015o.a.INSTANCE_LOAD_AUCTION_FAILED, "No available ad to load"));
        }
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
                this.f15583s = m21533g.mo21133a(m21371l());
            }
            C7098p c7098p = aVar2.get(0);
            this.f15581q.m21876a(c7098p.m22207b());
            this.f15581q.m21880c(c7098p.m22212g());
            this.f15581q.m21878b(c7098p.m22211f());
            str2 = c7098p.m22215j();
            m21365b(str2);
        }
        if (!TextUtils.isEmpty(str)) {
            m21339a(88002, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(i3)}, new Object[]{"reason", str}});
        }
        m21339a(InterfaceC7015o.c.INSTANCE_AUCTION_SUCCESS, new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(j2)}});
        m21339a(InterfaceC7015o.c.INSTANCE_AUCTION_RESPONSE_WATERFALL, new Object[][]{new Object[]{IronSourceConstants.EVENTS_EXT1, aVar2.mo21277a()}});
        if (m21362a(C7018r.a.LOAD_IN_PROGRESS)) {
            if (!aVar2.isEmpty()) {
                m21343c(str2);
                return;
            }
            IronSourceError ironSourceError = new IronSourceError(1058, "There is no available ad to load");
            ironLog.error("rewardedVideo - empty waterfall");
            m21351a(ironSourceError);
        }
    }

    /* renamed from: a */
    void m21351a(IronSourceError ironSourceError) {
        IronLog.INTERNAL.verbose("instanceName = " + m21368h() + ", error = " + ironSourceError.getErrorMessage());
        m21375p();
        if (m21363a(C7018r.a.LOAD_IN_PROGRESS, C7018r.a.NOT_LOADED)) {
            m21340a(ironSourceError, C7143e.m22607a(this.f15578n));
            m21341a(this.f15581q.m21877b(), IronSourceUtils.getCurrentMethodName());
            this.f15580p.onRewardedVideoAdLoadFailed(m21371l(), ironSourceError);
        }
    }

    @Override // com.ironsource.mediationsdk.InterfaceC7027e
    /* renamed from: a */
    public void mo20987a(List<C7098p> list, String str, C7098p c7098p, JSONObject jSONObject, JSONObject jSONObject2, int i2, long j2, int i3, String str2) {
        IronLog.INTERNAL.error("Deprecated: Please use onAuctionSuccess(AuctionDataUtils.AuctionData auctionData, int auctionTrial, long elapsedTime, int troubleshootingErrorCode, String troubleshootingErrorMessage)");
    }

    @Override // com.ironsource.mediationsdk.demandOnly.InterfaceC7019s.b
    /* renamed from: a */
    public boolean mo21352a() {
        boolean z = false;
        if (!m21362a(C7018r.a.LOADED)) {
            return false;
        }
        try {
            z = this.f15587a.isRewardedVideoAvailable(this.f15589c);
            m21339a(z ? 1210 : 1211, (Object[][]) null);
        } catch (Exception e2) {
            IronLog.INTERNAL.error("exception=" + e2.getMessage());
        }
        return z;
    }

    @Override // com.ironsource.mediationsdk.demandOnly.InterfaceC7019s.b
    /* renamed from: b */
    public void mo21353b(InterfaceC7025y interfaceC7025y) {
        IronLog.INTERNAL.verbose("state=" + m21370k());
        C7018r.a aVar = C7018r.a.NOT_LOADED;
        C7018r.a aVar2 = C7018r.a.LOADED;
        C7018r.a aVar3 = C7018r.a.LOAD_IN_PROGRESS;
        C7018r.a m21356a = m21356a(new C7018r.a[]{aVar, aVar2}, aVar3);
        if (m21356a != aVar && m21356a != aVar2) {
            m21351a(new IronSourceError(1053, m21356a == aVar3 ? "load already in progress" : "cannot load because show is in progress"));
            return;
        }
        m21349v();
        m21339a(1001, (Object[][]) null);
        m21342c(interfaceC7025y);
    }

    @Override // com.ironsource.mediationsdk.demandOnly.InterfaceC7019s.b
    /* renamed from: d */
    public void mo21354d() {
        IronLog.INTERNAL.verbose("state=" + m21370k());
        C7018r.a aVar = C7018r.a.NOT_LOADED;
        C7018r.a aVar2 = C7018r.a.LOADED;
        C7018r.a aVar3 = C7018r.a.LOAD_IN_PROGRESS;
        C7018r.a m21356a = m21356a(new C7018r.a[]{aVar, aVar2}, aVar3);
        if (m21356a != aVar && m21356a != aVar2) {
            this.f15580p.onRewardedVideoAdLoadFailed(m21371l(), new IronSourceError(1053, m21356a == aVar3 ? "load already in progress" : "cannot load because show is in progress"));
            return;
        }
        m21349v();
        m21339a(1001, (Object[][]) null);
        m21350w();
    }

    @Override // com.ironsource.mediationsdk.demandOnly.InterfaceC7019s.b
    /* renamed from: e */
    public void mo21355e() {
        IronLog.INTERNAL.verbose("instanceName = " + m21368h() + ", state=" + m21370k());
        m21339a(1201, (Object[][]) null);
        if (m21363a(C7018r.a.LOADED, C7018r.a.SHOW_IN_PROGRESS)) {
            this.f15587a.showRewardedVideo(this.f15589c, this);
        } else {
            onRewardedVideoAdShowFailed(m21344q());
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoAdClicked() {
        IronLog.ADAPTER_CALLBACK.verbose("instance name= " + m21368h());
        m21339a(1006, new Object[0][]);
        this.f15580p.onRewardedVideoAdClicked(m21371l());
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoAdClosed() {
        m21364b(C7018r.a.NOT_LOADED);
        IronLog.ADAPTER_CALLBACK.verbose("instance name= " + m21368h());
        m21339a(1203, new Object[][]{new Object[]{"sessionDepth", Integer.valueOf(this.f15584t.mo23949a(this.f15599m))}});
        this.f15585u.mo23950b(this.f15599m);
        this.f15580p.onRewardedVideoAdClosed(m21371l());
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoAdEnded() {
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoAdOpened() {
        IronLog.ADAPTER_CALLBACK.verbose("instance name= " + m21368h());
        m21339a(1005, new Object[0][]);
        m21341a(this.f15581q.m21875a(), IronSourceUtils.getCurrentMethodName());
        this.f15580p.onRewardedVideoAdOpened(m21371l());
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoAdRewarded() {
        IronLog.ADAPTER_CALLBACK.verbose("instance name= " + m21368h());
        Map<String, Object> mo21295j = mo21295j();
        if (!TextUtils.isEmpty(C7044g0.m21602o().m21678n())) {
            mo21295j.put(IronSourceConstants.EVENTS_DYNAMIC_USER_ID, C7044g0.m21602o().m21678n());
        }
        if (C7044g0.m21602o().m21684s() != null) {
            for (String str : C7044g0.m21602o().m21684s().keySet()) {
                mo21295j.put("custom_" + str, C7044g0.m21602o().m21684s().get(str));
            }
        }
        Placement m22084a = C7044g0.m21602o().m21677k().m22708b().getRewardedVideoConfigurations().m22084a();
        if (m22084a != null) {
            mo21295j.put("placement", m22084a.getPlacementName());
            mo21295j.put(IronSourceConstants.EVENTS_REWARD_NAME, m22084a.getCom.ironsource.mediationsdk.utils.IronSourceConstants.EVENTS_REWARD_NAME java.lang.String());
            mo21295j.put(IronSourceConstants.EVENTS_REWARD_AMOUNT, Integer.valueOf(m22084a.getRewardAmount()));
        } else {
            IronLog.INTERNAL.error("defaultPlacement is null");
        }
        C6924b c6924b = new C6924b(1010, new JSONObject(mo21295j));
        c6924b.m20690a(IronSourceConstants.EVENTS_TRANS_ID, IronSourceUtils.getTransId(c6924b.m20693d(), m21368h()));
        C7038i.m21482i().mo20696a(c6924b);
        this.f15580p.onRewardedVideoAdRewarded(m21371l());
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoAdShowFailed(IronSourceError ironSourceError) {
        IronLog.ADAPTER_CALLBACK.verbose("error=" + ironSourceError.toString() + " instance name= " + m21368h() + " state=" + m21370k());
        m21364b(C7018r.a.NOT_LOADED);
        m21339a(1202, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(ironSourceError.getErrorCode())}, new Object[]{"reason", ironSourceError.getErrorMessage()}});
        this.f15580p.onRewardedVideoAdShowFailed(m21371l(), ironSourceError);
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoAdStarted() {
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoAdVisible() {
        IronLog.ADAPTER_CALLBACK.verbose("instance name= " + m21368h());
        m21339a(1206, new Object[0][]);
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoAvailabilityChanged(boolean z) {
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoInitFailed(IronSourceError ironSourceError) {
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoInitSuccess() {
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoLoadFailed(IronSourceError ironSourceError) {
        IronLog.ADAPTER_CALLBACK.verbose("error=" + ironSourceError.getErrorMessage() + "instance name= " + m21368h() + " state=" + m21370k());
        m21339a(InterfaceC7015o.c.INSTANCE_LOAD_FAILED, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(ironSourceError.getErrorCode())}, new Object[]{"reason", ironSourceError.getErrorMessage()}, new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(C7143e.m22607a(this.f15579o))}});
        m21351a(ironSourceError);
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoLoadSuccess() {
        IronLog.ADAPTER_CALLBACK.verbose("instance name= " + m21368h() + " state=" + m21370k());
        m21375p();
        m21339a(InterfaceC7015o.c.INSTANCE_LOAD_SUCCESS, new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(C7143e.m22607a(this.f15579o))}});
        if (m21363a(C7018r.a.LOAD_IN_PROGRESS, C7018r.a.LOADED)) {
            m21339a(1002, new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(C7143e.m22607a(this.f15578n))}});
            m21341a(this.f15581q.m21879c(), IronSourceUtils.getCurrentMethodName());
            this.f15580p.onRewardedVideoAdLoadSuccess(m21371l());
        }
    }
}
