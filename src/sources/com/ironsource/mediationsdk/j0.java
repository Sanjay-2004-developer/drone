package com.ironsource.mediationsdk;

import android.text.TextUtils;
import android.util.Log;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.bidding.BiddingDataCallback;
import com.ironsource.mediationsdk.config.ConfigFile;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.ironsource.services.d;
import java.util.Date;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class j0 extends x0 implements RewardedVideoSmashListener, com.ironsource.mediationsdk.bidding.c {

    /* renamed from: h, reason: collision with root package name */
    private b f9925h;

    /* renamed from: i, reason: collision with root package name */
    private k0 f9926i;

    /* renamed from: j, reason: collision with root package name */
    private Timer f9927j;

    /* renamed from: k, reason: collision with root package name */
    private int f9928k;

    /* renamed from: l, reason: collision with root package name */
    private String f9929l;

    /* renamed from: m, reason: collision with root package name */
    private String f9930m;

    /* renamed from: n, reason: collision with root package name */
    private Placement f9931n;

    /* renamed from: o, reason: collision with root package name */
    private long f9932o;

    /* renamed from: p, reason: collision with root package name */
    private String f9933p;

    /* renamed from: q, reason: collision with root package name */
    private JSONObject f9934q;

    /* renamed from: r, reason: collision with root package name */
    private int f9935r;

    /* renamed from: s, reason: collision with root package name */
    private String f9936s;
    private final Object t;
    private final Object u;
    private long v;
    private final d.a w;

    class a extends TimerTask {
        a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            int i2;
            boolean z;
            b bVar = j0.this.f9925h;
            b bVar2 = b.LOAD_IN_PROGRESS;
            String str = "Rewarded Video - load instance time out";
            if (bVar == bVar2 || j0.this.f9925h == b.INIT_IN_PROGRESS) {
                if (j0.this.f9925h == bVar2) {
                    i2 = 1025;
                } else {
                    i2 = IronSourceError.ERROR_RV_INIT_FAILED_TIMEOUT;
                    str = "Rewarded Video - init instance time out";
                }
                j0.this.a(b.NOT_LOADED);
                z = true;
            } else {
                i2 = 510;
                z = false;
            }
            j0.this.a(str);
            if (!z) {
                j0.this.a(IronSourceConstants.RV_INSTANCE_AVAILABILITY_FALSE, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, 1025}, new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(j0.this.v())}, new Object[]{IronSourceConstants.EVENTS_EXT1, j0.this.f9925h.name()}});
                return;
            }
            j0.this.a(1200, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(i2)}, new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(j0.this.v())}});
            j0.this.a(IronSourceConstants.RV_INSTANCE_LOAD_FAILED_REASON, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(i2)}, new Object[]{"reason", str}, new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(j0.this.v())}});
            j0.this.f9926i.c(j0.this);
        }
    }

    protected enum b {
        NO_INIT,
        INIT_IN_PROGRESS,
        NOT_LOADED,
        LOAD_IN_PROGRESS,
        LOADED,
        SHOW_IN_PROGRESS,
        ENDED
    }

    public j0(j0 j0Var, k0 k0Var, AbstractAdapter abstractAdapter, int i2, String str, JSONObject jSONObject, int i3, String str2) {
        this(j0Var.f9929l, j0Var.f9930m, j0Var.f10734b.h(), k0Var, j0Var.f9928k, abstractAdapter, i2);
        this.f9933p = str;
        this.f9934q = jSONObject;
        this.f9935r = i3;
        this.f9936s = str2;
    }

    public j0(String str, String str2, NetworkSettings networkSettings, k0 k0Var, int i2, AbstractAdapter abstractAdapter, int i3) {
        super(new com.ironsource.mediationsdk.model.a(networkSettings, networkSettings.getRewardedVideoSettings(), IronSource.AD_UNIT.REWARDED_VIDEO), abstractAdapter);
        this.t = new Object();
        this.u = new Object();
        this.w = com.ironsource.services.e.d().a();
        this.f9929l = str;
        this.f9930m = str2;
        this.f9926i = k0Var;
        this.f9927j = null;
        this.f9928k = i2;
        this.f10738f = i3;
        this.f9925h = b.NO_INIT;
        this.v = 0L;
        if (r()) {
            t();
        }
    }

    private void C() {
        try {
            String pluginType = ConfigFile.getConfigFile().getPluginType();
            if (TextUtils.isEmpty(pluginType)) {
                return;
            }
            this.f10733a.setPluginData(pluginType);
        } catch (Throwable th) {
            a("setCustomParams() " + th.getMessage());
        }
    }

    private void D() {
        synchronized (this.u) {
            Timer timer = new Timer();
            this.f9927j = timer;
            timer.schedule(new a(), this.f9928k * 1000);
        }
    }

    private void E() {
        synchronized (this.u) {
            Timer timer = this.f9927j;
            if (timer != null) {
                timer.cancel();
                this.f9927j = null;
            }
        }
    }

    private void a(int i2, Object[][] objArr, boolean z) {
        Placement placement;
        Map<String, Object> m2 = m();
        if (!TextUtils.isEmpty(this.f9933p)) {
            m2.put("auctionId", this.f9933p);
        }
        JSONObject jSONObject = this.f9934q;
        if (jSONObject != null && jSONObject.length() > 0) {
            m2.put("genericParams", this.f9934q);
        }
        if (z && (placement = this.f9931n) != null && !TextUtils.isEmpty(placement.getPlacementName())) {
            m2.put("placement", this.f9931n.getPlacementName());
        }
        if (c(i2)) {
            com.ironsource.mediationsdk.events.i.i().a(m2, this.f9935r, this.f9936s);
        }
        m2.put("sessionDepth", Integer.valueOf(this.f10738f));
        if (objArr != null) {
            try {
                for (Object[] objArr2 : objArr) {
                    m2.put(objArr2[0].toString(), objArr2[1]);
                }
            } catch (Exception e2) {
                IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, c() + " smash: RV sendProviderEvent " + Log.getStackTraceString(e2), 3);
            }
        }
        com.ironsource.mediationsdk.events.i.i().a(new com.ironsource.eventsmodule.b(i2, new JSONObject(m2)));
        if (i2 == 1203) {
            this.w.b(IronSource.AD_UNIT.REWARDED_VIDEO);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(b bVar) {
        a("current state=" + this.f9925h + ", new state=" + bVar);
        synchronized (this.t) {
            this.f9925h = bVar;
        }
    }

    private void b(int i2) {
        b(i2, null);
    }

    private boolean c(int i2) {
        return i2 == 1001 || i2 == 1002 || i2 == 1200 || i2 == 1212 || i2 == 1213 || i2 == 1005 || i2 == 1203 || i2 == 1201 || i2 == 1202 || i2 == 1006 || i2 == 1010;
    }

    private void t() {
        a("isBidder = " + p() + ", shouldEarlyInit = " + s());
        a(b.INIT_IN_PROGRESS);
        C();
        try {
            this.f10733a.initRewardedVideoWithCallback(this.f9929l, this.f9930m, this.f10736d, this);
        } catch (Throwable th) {
            b("initForBidding exception: " + th.getLocalizedMessage());
            th.printStackTrace();
            onRewardedVideoInitFailed(new IronSourceError(IronSourceError.ERROR_RV_INSTANCE_INIT_EXCEPTION, th.getLocalizedMessage()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long v() {
        return new Date().getTime() - this.f9932o;
    }

    public boolean A() {
        if (this.f9925h != b.LOADED) {
            return false;
        }
        try {
            return this.f10733a.isRewardedVideoAvailable(this.f10736d);
        } catch (Throwable th) {
            b("isReadyToShow exception: " + th.getLocalizedMessage());
            th.printStackTrace();
            a(IronSourceConstants.TROUBLESHOOTING_RV_SMASH_UNEXPECTED_EXCEPTION, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(IronSourceConstants.errorCode_isReadyException)}, new Object[]{"reason", th.getLocalizedMessage()}});
            return false;
        }
    }

    public void B() {
        a(IronSourceConstants.RV_CAP_SESSION);
    }

    @Override // com.ironsource.mediationsdk.bidding.c
    public Map<String, Object> a(AdData adData) {
        JSONObject a2 = adData != null ? p.c.a(adData.getAdUnitData()) : null;
        if (p()) {
            return this.f10733a.getRewardedVideoBiddingData(this.f10736d, a2);
        }
        return null;
    }

    public void a(int i2) {
        a(i2, null, false);
    }

    public void a(int i2, Object[][] objArr) {
        a(i2, objArr, false);
    }

    @Override // com.ironsource.mediationsdk.bidding.c
    public void a(AdData adData, BiddingDataCallback biddingDataCallback) {
        a(1020);
        try {
            this.f10733a.collectRewardedVideoBiddingData(this.f10736d, adData != null ? p.c.a(adData.getAdUnitData()) : null, biddingDataCallback);
        } catch (Throwable th) {
            b("collectBiddingData exception: " + th.getLocalizedMessage());
            th.printStackTrace();
        }
    }

    public void a(Placement placement) {
        E();
        a("showVideo()");
        this.f9931n = placement;
        a(b.SHOW_IN_PROGRESS);
        b(1201);
        try {
            this.f10733a.showRewardedVideo(this.f10736d, this);
        } catch (Throwable th) {
            b("showVideo exception: " + th.getLocalizedMessage());
            th.printStackTrace();
            onRewardedVideoAdShowFailed(new IronSourceError(IronSourceError.ERROR_RV_SHOW_EXCEPTION, th.getLocalizedMessage()));
        }
    }

    public void a(String str, JSONObject jSONObject) {
        b bVar;
        b bVar2;
        a("loadVideo() auctionId: " + this.f9933p + " state: " + this.f9925h);
        this.f10739g = null;
        a(false);
        synchronized (this.t) {
            bVar = this.f9925h;
            bVar2 = b.LOAD_IN_PROGRESS;
            if (bVar != bVar2 && bVar != b.SHOW_IN_PROGRESS) {
                a(bVar2);
            }
        }
        if (bVar == bVar2) {
            a(IronSourceConstants.RV_SMASH_UNEXPECTED_STATE, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(IronSourceConstants.errorCode_loadInProgress)}, new Object[]{"reason", "load during load"}});
            return;
        }
        if (bVar == b.SHOW_IN_PROGRESS) {
            a(IronSourceConstants.RV_SMASH_UNEXPECTED_STATE, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(IronSourceConstants.errorCode_showInProgress)}, new Object[]{"reason", "load during show"}});
            return;
        }
        D();
        this.f9932o = new Date().getTime();
        a(1001);
        try {
            if (p()) {
                this.f10733a.loadRewardedVideoForBidding(this.f10736d, jSONObject, str, this);
            } else {
                C();
                this.f10733a.initAndLoadRewardedVideo(this.f9929l, this.f9930m, this.f10736d, jSONObject, this);
            }
        } catch (Throwable th) {
            b("loadVideo exception: " + th.getLocalizedMessage());
            th.printStackTrace();
            a(IronSourceConstants.TROUBLESHOOTING_RV_SMASH_UNEXPECTED_EXCEPTION, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(p() ? IronSourceConstants.errorCode_loadException : IronSourceConstants.errorCode_initFailed)}, new Object[]{"reason", th.getLocalizedMessage()}});
        }
    }

    public void b(int i2, Object[][] objArr) {
        a(i2, objArr, true);
    }

    public void b(boolean z) {
        Object[][] objArr = new Object[1][];
        Object[] objArr2 = new Object[2];
        objArr2[0] = "status";
        objArr2[1] = z ? com.ironsource.mediationsdk.metadata.a.f10009e : "false";
        objArr[0] = objArr2;
        b(IronSourceConstants.RV_INSTANCE_SHOW_CHANCE, objArr);
    }

    @Override // com.ironsource.mediationsdk.x0
    public IronSource.AD_UNIT d() {
        return IronSource.AD_UNIT.REWARDED_VIDEO;
    }

    @Override // com.ironsource.mediationsdk.x0
    public String k() {
        return "LWSProgRvSmash";
    }

    @Override // com.ironsource.mediationsdk.x0
    public int l() {
        return 2;
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoAdClicked() {
        a("onRewardedVideoAdClicked");
        this.f9926i.b(this, this.f9931n);
        b(1006);
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoAdClosed() {
        a("onRewardedVideoAdClosed");
        synchronized (this.t) {
            if (this.f9925h == b.SHOW_IN_PROGRESS) {
                a(b.ENDED);
                this.v = new Date().getTime();
                this.f9926i.b(this);
            } else {
                b(1203);
                a(IronSourceConstants.RV_SMASH_UNEXPECTED_STATE, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(IronSourceConstants.errorCode_adClosed)}, new Object[]{"reason", "adClosed: " + this.f9925h}});
            }
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoAdEnded() {
        a("onRewardedVideoAdEnded");
        this.f9926i.f(this);
        b(IronSourceConstants.RV_INSTANCE_ENDED);
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoAdOpened() {
        a("onRewardedVideoAdOpened");
        this.f9926i.d(this);
        b(1005);
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoAdRewarded() {
        a("onRewardedVideoAdRewarded");
        long time = new Date().getTime();
        this.f9926i.a(this, this.f9931n);
        Map<String, Object> m2 = m();
        Placement placement = this.f9931n;
        if (placement != null) {
            m2.put("placement", placement.getPlacementName());
            m2.put(IronSourceConstants.EVENTS_REWARD_NAME, this.f9931n.getCom.ironsource.mediationsdk.utils.IronSourceConstants.EVENTS_REWARD_NAME java.lang.String());
            m2.put(IronSourceConstants.EVENTS_REWARD_AMOUNT, Integer.valueOf(this.f9931n.getRewardAmount()));
        }
        if (!TextUtils.isEmpty(g0.o().n())) {
            m2.put(IronSourceConstants.EVENTS_DYNAMIC_USER_ID, g0.o().n());
        }
        if (g0.o().s() != null) {
            for (String str : g0.o().s().keySet()) {
                m2.put("custom_" + str, g0.o().s().get(str));
            }
        }
        if (!TextUtils.isEmpty(this.f9933p)) {
            m2.put("auctionId", this.f9933p);
        }
        JSONObject jSONObject = this.f9934q;
        if (jSONObject != null && jSONObject.length() > 0) {
            m2.put("genericParams", this.f9934q);
        }
        if (c(1010)) {
            com.ironsource.mediationsdk.events.i.i().a(m2, this.f9935r, this.f9936s);
        }
        m2.put("sessionDepth", Integer.valueOf(this.f10738f));
        com.ironsource.eventsmodule.b bVar = new com.ironsource.eventsmodule.b(1010, new JSONObject(m2));
        bVar.a(IronSourceConstants.EVENTS_TRANS_ID, IronSourceUtils.getTransId(bVar.d(), c()));
        long j2 = this.v;
        if (j2 != 0) {
            long j3 = time - j2;
            a("onRewardedVideoAdRewarded timeAfterClosed=" + j3);
            bVar.a(IronSourceConstants.EVENTS_DURATION, Long.valueOf(j3));
        }
        com.ironsource.mediationsdk.events.i.i().a(bVar);
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoAdShowFailed(IronSourceError ironSourceError) {
        a("onRewardedVideoAdShowFailed error=" + ironSourceError.getErrorMessage());
        b(1202, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(ironSourceError.getErrorCode())}, new Object[]{"reason", ironSourceError.getErrorMessage()}});
        synchronized (this.t) {
            if (this.f9925h == b.SHOW_IN_PROGRESS) {
                a(b.ENDED);
                this.f9926i.a(ironSourceError, this);
            } else {
                a(IronSourceConstants.RV_SMASH_UNEXPECTED_STATE, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(IronSourceConstants.errorCode_showFailed)}, new Object[]{"reason", "showFailed: " + this.f9925h}});
            }
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoAdStarted() {
        a("onRewardedVideoAdStarted");
        this.f9926i.a(this);
        b(IronSourceConstants.RV_INSTANCE_STARTED);
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoAdVisible() {
        a("onRewardedVideoAdVisible");
        b(1206);
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoAvailabilityChanged(boolean z) {
        boolean z2;
        a("onRewardedVideoAvailabilityChanged available=" + z + " state=" + this.f9925h.name());
        synchronized (this.t) {
            if (this.f9925h == b.LOAD_IN_PROGRESS) {
                a(z ? b.LOADED : b.NOT_LOADED);
                z2 = false;
            } else {
                z2 = true;
            }
        }
        if (z2) {
            if (z) {
                a(IronSourceConstants.RV_INSTANCE_AVAILABILITY_TRUE, new Object[][]{new Object[]{IronSourceConstants.EVENTS_EXT1, this.f9925h.name()}});
                return;
            } else {
                a(IronSourceConstants.RV_INSTANCE_AVAILABILITY_FALSE, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(IronSourceError.ERROR_RV_LOAD_UNEXPECTED_CALLBACK)}, new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(v())}, new Object[]{IronSourceConstants.EVENTS_EXT1, this.f9925h.name()}});
                return;
            }
        }
        E();
        a(z ? 1002 : 1200, new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(v())}});
        if (z) {
            this.f9926i.e(this);
        } else {
            this.f9926i.c(this);
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoInitFailed(IronSourceError ironSourceError) {
        a("onRewardedVideoInitFailed error=" + ironSourceError.getErrorMessage());
        E();
        a(1200, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(IronSourceError.ERROR_RV_LOAD_FAIL_DUE_TO_INIT)}, new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(v())}});
        a(IronSourceConstants.RV_INSTANCE_LOAD_FAILED_REASON, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(ironSourceError.getErrorCode())}, new Object[]{"reason", ironSourceError.getErrorMessage()}, new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(v())}});
        synchronized (this.t) {
            if (this.f9925h == b.INIT_IN_PROGRESS) {
                a(b.NO_INIT);
                this.f9926i.c(this);
            } else {
                a(IronSourceConstants.RV_SMASH_UNEXPECTED_STATE, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(IronSourceConstants.errorCode_initFailed)}, new Object[]{"reason", "initFailed: " + this.f9925h}});
            }
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoInitSuccess() {
        a("onRewardedVideoInitSuccess");
        synchronized (this.t) {
            if (this.f9925h == b.INIT_IN_PROGRESS) {
                a(b.NOT_LOADED);
                return;
            }
            a(IronSourceConstants.RV_SMASH_UNEXPECTED_STATE, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(IronSourceConstants.errorCode_initSuccess)}, new Object[]{"reason", "initSuccess: " + this.f9925h}});
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoLoadFailed(IronSourceError ironSourceError) {
        if (ironSourceError.getErrorCode() == 1058) {
            a(1213, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(ironSourceError.getErrorCode())}, new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(v())}});
            return;
        }
        if (ironSourceError.getErrorCode() == 1057) {
            this.f10739g = Long.valueOf(System.currentTimeMillis());
        }
        a(IronSourceConstants.RV_INSTANCE_LOAD_FAILED_REASON, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(ironSourceError.getErrorCode())}, new Object[]{"reason", ironSourceError.getErrorMessage()}, new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(v())}});
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoLoadSuccess() {
    }

    public String u() {
        return this.f9933p;
    }

    public LoadWhileShowSupportState w() {
        try {
            return this.f10733a.getLoadWhileShowSupportState(this.f10736d);
        } catch (Throwable th) {
            b("Exception while calling adapter.getLoadWhileShowSupportState() - " + th.getLocalizedMessage());
            return LoadWhileShowSupportState.NONE;
        }
    }

    public Placement x() {
        return this.f9931n;
    }

    public boolean y() {
        return this.f9925h == b.LOADED;
    }

    public boolean z() {
        b bVar = this.f9925h;
        return bVar == b.INIT_IN_PROGRESS || bVar == b.LOAD_IN_PROGRESS;
    }
}
