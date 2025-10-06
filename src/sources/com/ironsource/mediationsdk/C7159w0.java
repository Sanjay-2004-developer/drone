package com.ironsource.mediationsdk;

import android.text.TextUtils;
import com.ironsource.eventsmodule.C6924b;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.bidding.BiddingDataCallback;
import com.ironsource.mediationsdk.bidding.InterfaceC6990c;
import com.ironsource.mediationsdk.config.ConfigFile;
import com.ironsource.mediationsdk.events.C7034e;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import com.ironsource.mediationsdk.model.C7070a;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.sdk.InterstitialSmashListener;
import com.ironsource.mediationsdk.utils.ErrorBuilder;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.sdk.constants.C7198a;
import java.util.Date;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import org.json.JSONObject;
import p441p.C8903c;

/* renamed from: com.ironsource.mediationsdk.w0 */
/* loaded from: classes3.dex */
public class C7159w0 extends AbstractC7161x0 implements InterstitialSmashListener, InterfaceC6990c {

    /* renamed from: h */
    private b f17031h;

    /* renamed from: i */
    private InterfaceC7157v0 f17032i;

    /* renamed from: j */
    private Timer f17033j;

    /* renamed from: k */
    private int f17034k;

    /* renamed from: l */
    private String f17035l;

    /* renamed from: m */
    private String f17036m;

    /* renamed from: n */
    private long f17037n;

    /* renamed from: o */
    private JSONObject f17038o;

    /* renamed from: p */
    private final Object f17039p;

    /* renamed from: q */
    private boolean f17040q;

    /* renamed from: com.ironsource.mediationsdk.w0$a */
    class a extends TimerTask {
        a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            C7159w0.this.m22768a("timed out state=" + C7159w0.this.f17031h.name() + " isBidder=" + C7159w0.this.m22781p());
            if (C7159w0.this.f17031h == b.INIT_IN_PROGRESS && C7159w0.this.m22781p()) {
                C7159w0.this.m22753a(b.NO_INIT);
                return;
            }
            C7159w0.this.m22753a(b.LOAD_FAILED);
            C7159w0.this.f17032i.mo22564a(ErrorBuilder.buildLoadFailedError("timed out"), C7159w0.this, new Date().getTime() - C7159w0.this.f17037n);
        }
    }

    /* renamed from: com.ironsource.mediationsdk.w0$b */
    protected enum b {
        NO_INIT,
        INIT_IN_PROGRESS,
        INIT_SUCCESS,
        LOAD_IN_PROGRESS,
        LOADED,
        LOAD_FAILED
    }

    public C7159w0(String str, String str2, NetworkSettings networkSettings, InterfaceC7157v0 interfaceC7157v0, int i2, AbstractAdapter abstractAdapter) {
        super(new C7070a(networkSettings, networkSettings.getInterstitialSettings(), IronSource.AD_UNIT.INTERSTITIAL), abstractAdapter);
        this.f17039p = new Object();
        this.f17031h = b.NO_INIT;
        this.f17035l = str;
        this.f17036m = str2;
        this.f17032i = interfaceC7157v0;
        this.f17033j = null;
        this.f17034k = i2;
        this.f17038o = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m22753a(b bVar) {
        m22768a("current state=" + this.f17031h + ", new state=" + bVar);
        this.f17031h = bVar;
    }

    /* renamed from: d */
    private void m22757d(String str) {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.ADAPTER_CALLBACK, "ProgIsSmash " + mo21080c() + " : " + str, 0);
    }

    /* renamed from: w */
    private void m22758w() {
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

    /* renamed from: y */
    private void m22759y() {
        synchronized (this.f17039p) {
            m22768a("start timer");
            m22760z();
            Timer timer = new Timer();
            this.f17033j = timer;
            timer.schedule(new a(), this.f17034k * 1000);
        }
    }

    /* renamed from: z */
    private void m22760z() {
        synchronized (this.f17039p) {
            Timer timer = this.f17033j;
            if (timer != null) {
                timer.cancel();
                this.f17033j = null;
            }
        }
    }

    @Override // com.ironsource.mediationsdk.bidding.InterfaceC6990c
    /* renamed from: a */
    public Map<String, Object> mo21182a(AdData adData) {
        JSONObject m29414a = adData != null ? C8903c.m29414a(adData.getAdUnitData()) : null;
        if (m22781p()) {
            return this.f17049a.getInterstitialBiddingData(this.f17052d, m29414a);
        }
        return null;
    }

    /* renamed from: a */
    public void m22761a(int i2, Object[][] objArr) {
        Map<String, Object> m22778m = m22778m();
        if (objArr != null) {
            try {
                for (Object[] objArr2 : objArr) {
                    m22778m.put(objArr2[0].toString(), objArr2[1]);
                }
            } catch (Exception e2) {
                m22770b("IS sendProviderEvent " + e2.getMessage());
            }
        }
        C7034e.m21481i().mo20696a(new C6924b(i2, new JSONObject(m22778m)));
    }

    @Override // com.ironsource.mediationsdk.bidding.InterfaceC6990c
    /* renamed from: a */
    public void mo21183a(AdData adData, BiddingDataCallback biddingDataCallback) {
        m22761a(IronSourceConstants.IS_INSTANCE_COLLECT_TOKEN, (Object[][]) null);
        try {
            this.f17049a.collectInterstitialBiddingData(this.f17052d, adData != null ? C8903c.m29414a(adData.getAdUnitData()) : null, biddingDataCallback);
        } catch (Throwable th) {
            m22770b("collectBiddingData exception: " + th.getLocalizedMessage());
            th.printStackTrace();
        }
    }

    /* renamed from: a */
    public void m22762a(String str, JSONObject jSONObject) {
        try {
            this.f17037n = new Date().getTime();
            this.f17038o = jSONObject;
            m22768a(C7198a.g.f17495K);
            m22769a(false);
            if (m22781p()) {
                m22759y();
                m22753a(b.LOAD_IN_PROGRESS);
                this.f17049a.loadInterstitialForBidding(this.f17052d, jSONObject, str, this);
            } else if (this.f17031h != b.NO_INIT) {
                m22759y();
                m22753a(b.LOAD_IN_PROGRESS);
                this.f17049a.loadInterstitial(this.f17052d, jSONObject, this);
            } else {
                m22759y();
                m22753a(b.INIT_IN_PROGRESS);
                m22758w();
                this.f17049a.initInterstitial(this.f17035l, this.f17036m, this.f17052d, this);
            }
        } catch (Throwable th) {
            m22770b("loadInterstitial exception: " + th.getLocalizedMessage());
            th.printStackTrace();
            onInterstitialAdLoadFailed(new IronSourceError(IronSourceConstants.errorCode_loadException, th.getLocalizedMessage()));
        }
    }

    @Override // com.ironsource.mediationsdk.AbstractC7161x0
    /* renamed from: d */
    public IronSource.AD_UNIT mo21824d() {
        return IronSource.AD_UNIT.INTERSTITIAL;
    }

    @Override // com.ironsource.mediationsdk.AbstractC7161x0
    /* renamed from: k */
    public String mo21825k() {
        return "ProgIsSmash";
    }

    @Override // com.ironsource.mediationsdk.sdk.InterstitialSmashListener
    public void onInterstitialAdClicked() {
        m22757d("onInterstitialAdClicked");
        this.f17032i.mo22570d(this);
    }

    @Override // com.ironsource.mediationsdk.sdk.InterstitialSmashListener
    public void onInterstitialAdClosed() {
        m22757d("onInterstitialAdClosed");
        this.f17032i.mo22569c(this);
    }

    @Override // com.ironsource.mediationsdk.sdk.InterstitialSmashListener
    public void onInterstitialAdLoadFailed(IronSourceError ironSourceError) {
        m22757d("onInterstitialAdLoadFailed error=" + ironSourceError.getErrorMessage() + " state=" + this.f17031h.name());
        m22760z();
        if (this.f17031h != b.LOAD_IN_PROGRESS) {
            return;
        }
        m22753a(b.LOAD_FAILED);
        this.f17032i.mo22564a(ironSourceError, this, new Date().getTime() - this.f17037n);
    }

    @Override // com.ironsource.mediationsdk.sdk.InterstitialSmashListener
    public void onInterstitialAdOpened() {
        m22757d("onInterstitialAdOpened");
        this.f17032i.mo22565a(this);
    }

    @Override // com.ironsource.mediationsdk.sdk.InterstitialSmashListener
    public void onInterstitialAdReady() {
        m22757d("onInterstitialAdReady state=" + this.f17031h.name());
        m22760z();
        if (this.f17031h != b.LOAD_IN_PROGRESS) {
            return;
        }
        m22753a(b.LOADED);
        this.f17032i.mo22566a(this, new Date().getTime() - this.f17037n);
    }

    @Override // com.ironsource.mediationsdk.sdk.InterstitialSmashListener
    public void onInterstitialAdShowFailed(IronSourceError ironSourceError) {
        m22757d("onInterstitialAdShowFailed error=" + ironSourceError.getErrorMessage());
        this.f17032i.mo22567b(ironSourceError, this);
    }

    @Override // com.ironsource.mediationsdk.sdk.InterstitialSmashListener
    public void onInterstitialAdShowSucceeded() {
        m22757d("onInterstitialAdShowSucceeded");
        this.f17032i.mo22572f(this);
    }

    @Override // com.ironsource.mediationsdk.sdk.InterstitialSmashListener
    public void onInterstitialAdVisible() {
        m22757d("onInterstitialAdVisible");
        this.f17032i.mo22571e(this);
    }

    @Override // com.ironsource.mediationsdk.sdk.InterstitialSmashListener
    public void onInterstitialInitFailed(IronSourceError ironSourceError) {
        m22757d("onInterstitialInitFailed error" + ironSourceError.getErrorMessage() + " state=" + this.f17031h.name());
        if (this.f17031h != b.INIT_IN_PROGRESS) {
            return;
        }
        m22760z();
        m22753a(b.NO_INIT);
        this.f17032i.mo22563a(ironSourceError, this);
        if (m22781p()) {
            return;
        }
        this.f17032i.mo22564a(ironSourceError, this, new Date().getTime() - this.f17037n);
    }

    @Override // com.ironsource.mediationsdk.sdk.InterstitialSmashListener
    public void onInterstitialInitSuccess() {
        m22757d("onInterstitialInitSuccess state=" + this.f17031h.name());
        if (this.f17031h != b.INIT_IN_PROGRESS) {
            return;
        }
        m22760z();
        if (m22781p() || this.f17040q) {
            this.f17040q = false;
            m22753a(b.INIT_SUCCESS);
        } else {
            m22753a(b.LOAD_IN_PROGRESS);
            m22759y();
            try {
                this.f17049a.loadInterstitial(this.f17052d, this.f17038o, this);
            } catch (Throwable th) {
                m22770b("onInterstitialInitSuccess exception: " + th.getLocalizedMessage());
                th.printStackTrace();
                onInterstitialAdLoadFailed(new IronSourceError(IronSourceConstants.errorCode_loadException, th.getLocalizedMessage()));
            }
        }
        this.f17032i.mo22568b(this);
    }

    /* renamed from: t */
    public void m22763t() {
        m22768a("isBidder = " + m22781p() + ", shouldEarlyInit = " + m22783s());
        this.f17040q = true;
        m22753a(b.INIT_IN_PROGRESS);
        m22758w();
        try {
            if (m22781p()) {
                this.f17049a.initInterstitialForBidding(this.f17035l, this.f17036m, this.f17052d, this);
            } else {
                this.f17049a.initInterstitial(this.f17035l, this.f17036m, this.f17052d, this);
            }
        } catch (Throwable th) {
            m22770b(mo21080c() + " initForBidding exception : " + th.getLocalizedMessage());
            th.printStackTrace();
            onInterstitialInitFailed(new IronSourceError(IronSourceError.ERROR_IS_INSTANCE_INIT_EXCEPTION, th.getLocalizedMessage()));
        }
    }

    /* renamed from: u */
    public boolean m22764u() {
        b bVar = this.f17031h;
        return bVar == b.INIT_IN_PROGRESS || bVar == b.LOAD_IN_PROGRESS;
    }

    /* renamed from: v */
    public boolean m22765v() {
        if (this.f17031h != b.LOADED) {
            return false;
        }
        try {
            return this.f17049a.isInterstitialReady(this.f17052d);
        } catch (Throwable th) {
            m22770b("isReadyToShow exception: " + th.getLocalizedMessage());
            th.printStackTrace();
            m22761a(IronSourceConstants.TROUBLESHOOTING_IS_SMASH_UNEXPECTED_EXCEPTION, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(IronSourceConstants.errorCode_isReadyException)}, new Object[]{"reason", th.getLocalizedMessage()}});
            return false;
        }
    }

    /* renamed from: x */
    public void m22766x() {
        try {
            this.f17049a.showInterstitial(this.f17052d, this);
        } catch (Throwable th) {
            m22770b(mo21080c() + "showInterstitial exception : " + th.getLocalizedMessage());
            th.printStackTrace();
            onInterstitialAdShowFailed(new IronSourceError(IronSourceError.ERROR_IS_SHOW_EXCEPTION, th.getLocalizedMessage()));
        }
    }
}
