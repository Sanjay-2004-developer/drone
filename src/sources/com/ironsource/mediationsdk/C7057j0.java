package com.ironsource.mediationsdk;

import android.text.TextUtils;
import android.util.Log;
import com.ironsource.eventsmodule.C6924b;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.bidding.BiddingDataCallback;
import com.ironsource.mediationsdk.bidding.InterfaceC6990c;
import com.ironsource.mediationsdk.config.ConfigFile;
import com.ironsource.mediationsdk.events.C7038i;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import com.ironsource.mediationsdk.metadata.C7069a;
import com.ironsource.mediationsdk.model.C7070a;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.ironsource.services.C7304e;
import com.ironsource.services.InterfaceC7303d;
import java.util.Date;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import org.json.JSONObject;
import p441p.C8903c;

/* renamed from: com.ironsource.mediationsdk.j0 */
/* loaded from: classes3.dex */
public class C7057j0 extends AbstractC7161x0 implements RewardedVideoSmashListener, InterfaceC6990c {

    /* renamed from: h */
    private b f16038h;

    /* renamed from: i */
    private InterfaceC7059k0 f16039i;

    /* renamed from: j */
    private Timer f16040j;

    /* renamed from: k */
    private int f16041k;

    /* renamed from: l */
    private String f16042l;

    /* renamed from: m */
    private String f16043m;

    /* renamed from: n */
    private Placement f16044n;

    /* renamed from: o */
    private long f16045o;

    /* renamed from: p */
    private String f16046p;

    /* renamed from: q */
    private JSONObject f16047q;

    /* renamed from: r */
    private int f16048r;

    /* renamed from: s */
    private String f16049s;

    /* renamed from: t */
    private final Object f16050t;

    /* renamed from: u */
    private final Object f16051u;

    /* renamed from: v */
    private long f16052v;

    /* renamed from: w */
    private final InterfaceC7303d.a f16053w;

    /* renamed from: com.ironsource.mediationsdk.j0$a */
    class a extends TimerTask {
        a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            int i2;
            boolean z;
            b bVar = C7057j0.this.f16038h;
            b bVar2 = b.LOAD_IN_PROGRESS;
            String str = "Rewarded Video - load instance time out";
            if (bVar == bVar2 || C7057j0.this.f16038h == b.INIT_IN_PROGRESS) {
                if (C7057j0.this.f16038h == bVar2) {
                    i2 = 1025;
                } else {
                    i2 = IronSourceError.ERROR_RV_INIT_FAILED_TIMEOUT;
                    str = "Rewarded Video - init instance time out";
                }
                C7057j0.this.m21808a(b.NOT_LOADED);
                z = true;
            } else {
                i2 = 510;
                z = false;
            }
            C7057j0.this.m22768a(str);
            if (!z) {
                C7057j0.this.m21819a(IronSourceConstants.RV_INSTANCE_AVAILABILITY_FALSE, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, 1025}, new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(C7057j0.this.m21815v())}, new Object[]{IronSourceConstants.EVENTS_EXT1, C7057j0.this.f16038h.name()}});
                return;
            }
            C7057j0.this.m21819a(1200, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(i2)}, new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(C7057j0.this.m21815v())}});
            C7057j0.this.m21819a(IronSourceConstants.RV_INSTANCE_LOAD_FAILED_REASON, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(i2)}, new Object[]{"reason", str}, new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(C7057j0.this.m21815v())}});
            C7057j0.this.f16039i.mo21790c(C7057j0.this);
        }
    }

    /* renamed from: com.ironsource.mediationsdk.j0$b */
    protected enum b {
        NO_INIT,
        INIT_IN_PROGRESS,
        NOT_LOADED,
        LOAD_IN_PROGRESS,
        LOADED,
        SHOW_IN_PROGRESS,
        ENDED
    }

    public C7057j0(C7057j0 c7057j0, InterfaceC7059k0 interfaceC7059k0, AbstractAdapter abstractAdapter, int i2, String str, JSONObject jSONObject, int i3, String str2) {
        this(c7057j0.f16042l, c7057j0.f16043m, c7057j0.f17050b.m21888h(), interfaceC7059k0, c7057j0.f16041k, abstractAdapter, i2);
        this.f16046p = str;
        this.f16047q = jSONObject;
        this.f16048r = i3;
        this.f16049s = str2;
    }

    public C7057j0(String str, String str2, NetworkSettings networkSettings, InterfaceC7059k0 interfaceC7059k0, int i2, AbstractAdapter abstractAdapter, int i3) {
        super(new C7070a(networkSettings, networkSettings.getRewardedVideoSettings(), IronSource.AD_UNIT.REWARDED_VIDEO), abstractAdapter);
        this.f16050t = new Object();
        this.f16051u = new Object();
        this.f16053w = C7304e.m23952d().mo23947a();
        this.f16042l = str;
        this.f16043m = str2;
        this.f16039i = interfaceC7059k0;
        this.f16040j = null;
        this.f16041k = i2;
        this.f17054f = i3;
        this.f16038h = b.NO_INIT;
        this.f16052v = 0L;
        if (m22782r()) {
            m21814t();
        }
    }

    /* renamed from: C */
    private void m21803C() {
        try {
            String pluginType = ConfigFile.getConfigFile().getPluginType();
            if (TextUtils.isEmpty(pluginType)) {
                return;
            }
            this.f17049a.setPluginData(pluginType);
        } catch (Throwable th) {
            m22768a("setCustomParams() " + th.getMessage());
        }
    }

    /* renamed from: D */
    private void m21804D() {
        synchronized (this.f16051u) {
            Timer timer = new Timer();
            this.f16040j = timer;
            timer.schedule(new a(), this.f16041k * 1000);
        }
    }

    /* renamed from: E */
    private void m21805E() {
        synchronized (this.f16051u) {
            Timer timer = this.f16040j;
            if (timer != null) {
                timer.cancel();
                this.f16040j = null;
            }
        }
    }

    /* renamed from: a */
    private void m21807a(int i2, Object[][] objArr, boolean z) {
        Placement placement;
        Map<String, Object> m22778m = m22778m();
        if (!TextUtils.isEmpty(this.f16046p)) {
            m22778m.put("auctionId", this.f16046p);
        }
        JSONObject jSONObject = this.f16047q;
        if (jSONObject != null && jSONObject.length() > 0) {
            m22778m.put("genericParams", this.f16047q);
        }
        if (z && (placement = this.f16044n) != null && !TextUtils.isEmpty(placement.getPlacementName())) {
            m22778m.put("placement", this.f16044n.getPlacementName());
        }
        if (m21813c(i2)) {
            C7038i.m21482i().m21457a(m22778m, this.f16048r, this.f16049s);
        }
        m22778m.put("sessionDepth", Integer.valueOf(this.f17054f));
        if (objArr != null) {
            try {
                for (Object[] objArr2 : objArr) {
                    m22778m.put(objArr2[0].toString(), objArr2[1]);
                }
            } catch (Exception e2) {
                IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, mo21080c() + " smash: RV sendProviderEvent " + Log.getStackTraceString(e2), 3);
            }
        }
        C7038i.m21482i().mo20696a(new C6924b(i2, new JSONObject(m22778m)));
        if (i2 == 1203) {
            this.f16053w.mo23950b(IronSource.AD_UNIT.REWARDED_VIDEO);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m21808a(b bVar) {
        m22768a("current state=" + this.f16038h + ", new state=" + bVar);
        synchronized (this.f16050t) {
            this.f16038h = bVar;
        }
    }

    /* renamed from: b */
    private void m21811b(int i2) {
        m21822b(i2, null);
    }

    /* renamed from: c */
    private boolean m21813c(int i2) {
        return i2 == 1001 || i2 == 1002 || i2 == 1200 || i2 == 1212 || i2 == 1213 || i2 == 1005 || i2 == 1203 || i2 == 1201 || i2 == 1202 || i2 == 1006 || i2 == 1010;
    }

    /* renamed from: t */
    private void m21814t() {
        m22768a("isBidder = " + m22781p() + ", shouldEarlyInit = " + m22783s());
        m21808a(b.INIT_IN_PROGRESS);
        m21803C();
        try {
            this.f17049a.initRewardedVideoWithCallback(this.f16042l, this.f16043m, this.f17052d, this);
        } catch (Throwable th) {
            m22770b("initForBidding exception: " + th.getLocalizedMessage());
            th.printStackTrace();
            onRewardedVideoInitFailed(new IronSourceError(IronSourceError.ERROR_RV_INSTANCE_INIT_EXCEPTION, th.getLocalizedMessage()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: v */
    public long m21815v() {
        return new Date().getTime() - this.f16045o;
    }

    /* renamed from: A */
    public boolean m21816A() {
        if (this.f16038h != b.LOADED) {
            return false;
        }
        try {
            return this.f17049a.isRewardedVideoAvailable(this.f17052d);
        } catch (Throwable th) {
            m22770b("isReadyToShow exception: " + th.getLocalizedMessage());
            th.printStackTrace();
            m21819a(IronSourceConstants.TROUBLESHOOTING_RV_SMASH_UNEXPECTED_EXCEPTION, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(IronSourceConstants.errorCode_isReadyException)}, new Object[]{"reason", th.getLocalizedMessage()}});
            return false;
        }
    }

    /* renamed from: B */
    public void m21817B() {
        m21818a(IronSourceConstants.RV_CAP_SESSION);
    }

    @Override // com.ironsource.mediationsdk.bidding.InterfaceC6990c
    /* renamed from: a */
    public Map<String, Object> mo21182a(AdData adData) {
        JSONObject m29414a = adData != null ? C8903c.m29414a(adData.getAdUnitData()) : null;
        if (m22781p()) {
            return this.f17049a.getRewardedVideoBiddingData(this.f17052d, m29414a);
        }
        return null;
    }

    /* renamed from: a */
    public void m21818a(int i2) {
        m21807a(i2, null, false);
    }

    /* renamed from: a */
    public void m21819a(int i2, Object[][] objArr) {
        m21807a(i2, objArr, false);
    }

    @Override // com.ironsource.mediationsdk.bidding.InterfaceC6990c
    /* renamed from: a */
    public void mo21183a(AdData adData, BiddingDataCallback biddingDataCallback) {
        m21818a(1020);
        try {
            this.f17049a.collectRewardedVideoBiddingData(this.f17052d, adData != null ? C8903c.m29414a(adData.getAdUnitData()) : null, biddingDataCallback);
        } catch (Throwable th) {
            m22770b("collectBiddingData exception: " + th.getLocalizedMessage());
            th.printStackTrace();
        }
    }

    /* renamed from: a */
    public void m21820a(Placement placement) {
        m21805E();
        m22768a("showVideo()");
        this.f16044n = placement;
        m21808a(b.SHOW_IN_PROGRESS);
        m21811b(1201);
        try {
            this.f17049a.showRewardedVideo(this.f17052d, this);
        } catch (Throwable th) {
            m22770b("showVideo exception: " + th.getLocalizedMessage());
            th.printStackTrace();
            onRewardedVideoAdShowFailed(new IronSourceError(IronSourceError.ERROR_RV_SHOW_EXCEPTION, th.getLocalizedMessage()));
        }
    }

    /* renamed from: a */
    public void m21821a(String str, JSONObject jSONObject) {
        b bVar;
        b bVar2;
        m22768a("loadVideo() auctionId: " + this.f16046p + " state: " + this.f16038h);
        this.f17055g = null;
        m22769a(false);
        synchronized (this.f16050t) {
            bVar = this.f16038h;
            bVar2 = b.LOAD_IN_PROGRESS;
            if (bVar != bVar2 && bVar != b.SHOW_IN_PROGRESS) {
                m21808a(bVar2);
            }
        }
        if (bVar == bVar2) {
            m21819a(IronSourceConstants.RV_SMASH_UNEXPECTED_STATE, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(IronSourceConstants.errorCode_loadInProgress)}, new Object[]{"reason", "load during load"}});
            return;
        }
        if (bVar == b.SHOW_IN_PROGRESS) {
            m21819a(IronSourceConstants.RV_SMASH_UNEXPECTED_STATE, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(IronSourceConstants.errorCode_showInProgress)}, new Object[]{"reason", "load during show"}});
            return;
        }
        m21804D();
        this.f16045o = new Date().getTime();
        m21818a(1001);
        try {
            if (m22781p()) {
                this.f17049a.loadRewardedVideoForBidding(this.f17052d, jSONObject, str, this);
            } else {
                m21803C();
                this.f17049a.initAndLoadRewardedVideo(this.f16042l, this.f16043m, this.f17052d, jSONObject, this);
            }
        } catch (Throwable th) {
            m22770b("loadVideo exception: " + th.getLocalizedMessage());
            th.printStackTrace();
            m21819a(IronSourceConstants.TROUBLESHOOTING_RV_SMASH_UNEXPECTED_EXCEPTION, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(m22781p() ? IronSourceConstants.errorCode_loadException : IronSourceConstants.errorCode_initFailed)}, new Object[]{"reason", th.getLocalizedMessage()}});
        }
    }

    /* renamed from: b */
    public void m21822b(int i2, Object[][] objArr) {
        m21807a(i2, objArr, true);
    }

    /* renamed from: b */
    public void m21823b(boolean z) {
        Object[][] objArr = new Object[1][];
        Object[] objArr2 = new Object[2];
        objArr2[0] = "status";
        objArr2[1] = z ? C7069a.f16126e : "false";
        objArr[0] = objArr2;
        m21822b(IronSourceConstants.RV_INSTANCE_SHOW_CHANCE, objArr);
    }

    @Override // com.ironsource.mediationsdk.AbstractC7161x0
    /* renamed from: d */
    public IronSource.AD_UNIT mo21824d() {
        return IronSource.AD_UNIT.REWARDED_VIDEO;
    }

    @Override // com.ironsource.mediationsdk.AbstractC7161x0
    /* renamed from: k */
    public String mo21825k() {
        return "LWSProgRvSmash";
    }

    @Override // com.ironsource.mediationsdk.AbstractC7161x0
    /* renamed from: l */
    public int mo21826l() {
        return 2;
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoAdClicked() {
        m22768a("onRewardedVideoAdClicked");
        this.f16039i.mo21789b(this, this.f16044n);
        m21811b(1006);
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoAdClosed() {
        m22768a("onRewardedVideoAdClosed");
        synchronized (this.f16050t) {
            if (this.f16038h == b.SHOW_IN_PROGRESS) {
                m21808a(b.ENDED);
                this.f16052v = new Date().getTime();
                this.f16039i.mo21788b(this);
            } else {
                m21811b(1203);
                m21819a(IronSourceConstants.RV_SMASH_UNEXPECTED_STATE, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(IronSourceConstants.errorCode_adClosed)}, new Object[]{"reason", "adClosed: " + this.f16038h}});
            }
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoAdEnded() {
        m22768a("onRewardedVideoAdEnded");
        this.f16039i.mo21793f(this);
        m21811b(IronSourceConstants.RV_INSTANCE_ENDED);
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoAdOpened() {
        m22768a("onRewardedVideoAdOpened");
        this.f16039i.mo21791d(this);
        m21811b(1005);
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoAdRewarded() {
        m22768a("onRewardedVideoAdRewarded");
        long time = new Date().getTime();
        this.f16039i.mo21786a(this, this.f16044n);
        Map<String, Object> m22778m = m22778m();
        Placement placement = this.f16044n;
        if (placement != null) {
            m22778m.put("placement", placement.getPlacementName());
            m22778m.put(IronSourceConstants.EVENTS_REWARD_NAME, this.f16044n.getCom.ironsource.mediationsdk.utils.IronSourceConstants.EVENTS_REWARD_NAME java.lang.String());
            m22778m.put(IronSourceConstants.EVENTS_REWARD_AMOUNT, Integer.valueOf(this.f16044n.getRewardAmount()));
        }
        if (!TextUtils.isEmpty(C7044g0.m21602o().m21678n())) {
            m22778m.put(IronSourceConstants.EVENTS_DYNAMIC_USER_ID, C7044g0.m21602o().m21678n());
        }
        if (C7044g0.m21602o().m21684s() != null) {
            for (String str : C7044g0.m21602o().m21684s().keySet()) {
                m22778m.put("custom_" + str, C7044g0.m21602o().m21684s().get(str));
            }
        }
        if (!TextUtils.isEmpty(this.f16046p)) {
            m22778m.put("auctionId", this.f16046p);
        }
        JSONObject jSONObject = this.f16047q;
        if (jSONObject != null && jSONObject.length() > 0) {
            m22778m.put("genericParams", this.f16047q);
        }
        if (m21813c(1010)) {
            C7038i.m21482i().m21457a(m22778m, this.f16048r, this.f16049s);
        }
        m22778m.put("sessionDepth", Integer.valueOf(this.f17054f));
        C6924b c6924b = new C6924b(1010, new JSONObject(m22778m));
        c6924b.m20690a(IronSourceConstants.EVENTS_TRANS_ID, IronSourceUtils.getTransId(c6924b.m20693d(), mo21080c()));
        long j2 = this.f16052v;
        if (j2 != 0) {
            long j3 = time - j2;
            m22768a("onRewardedVideoAdRewarded timeAfterClosed=" + j3);
            c6924b.m20690a(IronSourceConstants.EVENTS_DURATION, Long.valueOf(j3));
        }
        C7038i.m21482i().mo20696a(c6924b);
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoAdShowFailed(IronSourceError ironSourceError) {
        m22768a("onRewardedVideoAdShowFailed error=" + ironSourceError.getErrorMessage());
        m21822b(1202, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(ironSourceError.getErrorCode())}, new Object[]{"reason", ironSourceError.getErrorMessage()}});
        synchronized (this.f16050t) {
            if (this.f16038h == b.SHOW_IN_PROGRESS) {
                m21808a(b.ENDED);
                this.f16039i.mo21787a(ironSourceError, this);
            } else {
                m21819a(IronSourceConstants.RV_SMASH_UNEXPECTED_STATE, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(IronSourceConstants.errorCode_showFailed)}, new Object[]{"reason", "showFailed: " + this.f16038h}});
            }
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoAdStarted() {
        m22768a("onRewardedVideoAdStarted");
        this.f16039i.mo21785a(this);
        m21811b(IronSourceConstants.RV_INSTANCE_STARTED);
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoAdVisible() {
        m22768a("onRewardedVideoAdVisible");
        m21811b(1206);
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoAvailabilityChanged(boolean z) {
        boolean z2;
        m22768a("onRewardedVideoAvailabilityChanged available=" + z + " state=" + this.f16038h.name());
        synchronized (this.f16050t) {
            if (this.f16038h == b.LOAD_IN_PROGRESS) {
                m21808a(z ? b.LOADED : b.NOT_LOADED);
                z2 = false;
            } else {
                z2 = true;
            }
        }
        if (z2) {
            if (z) {
                m21819a(IronSourceConstants.RV_INSTANCE_AVAILABILITY_TRUE, new Object[][]{new Object[]{IronSourceConstants.EVENTS_EXT1, this.f16038h.name()}});
                return;
            } else {
                m21819a(IronSourceConstants.RV_INSTANCE_AVAILABILITY_FALSE, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(IronSourceError.ERROR_RV_LOAD_UNEXPECTED_CALLBACK)}, new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(m21815v())}, new Object[]{IronSourceConstants.EVENTS_EXT1, this.f16038h.name()}});
                return;
            }
        }
        m21805E();
        m21819a(z ? 1002 : 1200, new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(m21815v())}});
        if (z) {
            this.f16039i.mo21792e(this);
        } else {
            this.f16039i.mo21790c(this);
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoInitFailed(IronSourceError ironSourceError) {
        m22768a("onRewardedVideoInitFailed error=" + ironSourceError.getErrorMessage());
        m21805E();
        m21819a(1200, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(IronSourceError.ERROR_RV_LOAD_FAIL_DUE_TO_INIT)}, new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(m21815v())}});
        m21819a(IronSourceConstants.RV_INSTANCE_LOAD_FAILED_REASON, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(ironSourceError.getErrorCode())}, new Object[]{"reason", ironSourceError.getErrorMessage()}, new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(m21815v())}});
        synchronized (this.f16050t) {
            if (this.f16038h == b.INIT_IN_PROGRESS) {
                m21808a(b.NO_INIT);
                this.f16039i.mo21790c(this);
            } else {
                m21819a(IronSourceConstants.RV_SMASH_UNEXPECTED_STATE, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(IronSourceConstants.errorCode_initFailed)}, new Object[]{"reason", "initFailed: " + this.f16038h}});
            }
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoInitSuccess() {
        m22768a("onRewardedVideoInitSuccess");
        synchronized (this.f16050t) {
            if (this.f16038h == b.INIT_IN_PROGRESS) {
                m21808a(b.NOT_LOADED);
                return;
            }
            m21819a(IronSourceConstants.RV_SMASH_UNEXPECTED_STATE, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(IronSourceConstants.errorCode_initSuccess)}, new Object[]{"reason", "initSuccess: " + this.f16038h}});
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoLoadFailed(IronSourceError ironSourceError) {
        if (ironSourceError.getErrorCode() == 1058) {
            m21819a(1213, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(ironSourceError.getErrorCode())}, new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(m21815v())}});
            return;
        }
        if (ironSourceError.getErrorCode() == 1057) {
            this.f17055g = Long.valueOf(System.currentTimeMillis());
        }
        m21819a(IronSourceConstants.RV_INSTANCE_LOAD_FAILED_REASON, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(ironSourceError.getErrorCode())}, new Object[]{"reason", ironSourceError.getErrorMessage()}, new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(m21815v())}});
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoLoadSuccess() {
    }

    /* renamed from: u */
    public String m21827u() {
        return this.f16046p;
    }

    /* renamed from: w */
    public LoadWhileShowSupportState m21828w() {
        try {
            return this.f17049a.getLoadWhileShowSupportState(this.f17052d);
        } catch (Throwable th) {
            m22770b("Exception while calling adapter.getLoadWhileShowSupportState() - " + th.getLocalizedMessage());
            return LoadWhileShowSupportState.NONE;
        }
    }

    /* renamed from: x */
    public Placement m21829x() {
        return this.f16044n;
    }

    /* renamed from: y */
    public boolean m21830y() {
        return this.f16038h == b.LOADED;
    }

    /* renamed from: z */
    public boolean m21831z() {
        b bVar = this.f16038h;
        return bVar == b.INIT_IN_PROGRESS || bVar == b.LOAD_IN_PROGRESS;
    }
}
