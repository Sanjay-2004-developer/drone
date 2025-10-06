package com.ironsource.mediationsdk.sdk;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.ironsource.eventsmodule.C6924b;
import com.ironsource.mediationsdk.events.C7034e;
import com.ironsource.mediationsdk.events.C7038i;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import com.ironsource.mediationsdk.model.InterstitialPlacement;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import java.util.Date;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.ironsource.mediationsdk.sdk.h */
/* loaded from: classes3.dex */
public class C7113h implements RewardedVideoListener, InterstitialListener, InterfaceC7111f, SegmentListener {

    /* renamed from: a */
    private RewardedVideoListener f16516a;

    /* renamed from: b */
    private InterstitialListener f16517b;

    /* renamed from: c */
    private OfferwallListener f16518c;

    /* renamed from: d */
    private SegmentListener f16519d;

    /* renamed from: e */
    private v f16520e;

    /* renamed from: f */
    private InterstitialPlacement f16521f = null;

    /* renamed from: g */
    private String f16522g = null;

    /* renamed from: h */
    protected long f16523h;

    /* renamed from: com.ironsource.mediationsdk.sdk.h$a */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C7113h.this.f16517b.onInterstitialAdReady();
        }
    }

    /* renamed from: com.ironsource.mediationsdk.sdk.h$b */
    class b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ IronSourceError f16525a;

        b(IronSourceError ironSourceError) {
            this.f16525a = ironSourceError;
        }

        @Override // java.lang.Runnable
        public void run() {
            C7113h.this.f16517b.onInterstitialAdLoadFailed(this.f16525a);
        }
    }

    /* renamed from: com.ironsource.mediationsdk.sdk.h$c */
    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C7113h.this.f16517b.onInterstitialAdOpened();
        }
    }

    /* renamed from: com.ironsource.mediationsdk.sdk.h$d */
    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C7113h.this.f16517b.onInterstitialAdShowSucceeded();
        }
    }

    /* renamed from: com.ironsource.mediationsdk.sdk.h$e */
    class e implements Runnable {

        /* renamed from: a */
        final /* synthetic */ IronSourceError f16529a;

        e(IronSourceError ironSourceError) {
            this.f16529a = ironSourceError;
        }

        @Override // java.lang.Runnable
        public void run() {
            C7113h.this.f16517b.onInterstitialAdShowFailed(this.f16529a);
        }
    }

    /* renamed from: com.ironsource.mediationsdk.sdk.h$f */
    class f implements Runnable {
        f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C7113h.this.f16517b.onInterstitialAdClicked();
        }
    }

    /* renamed from: com.ironsource.mediationsdk.sdk.h$g */
    class g implements Runnable {
        g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C7113h.this.f16517b.onInterstitialAdClosed();
        }
    }

    /* renamed from: com.ironsource.mediationsdk.sdk.h$h */
    class h implements Runnable {
        h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C7113h.this.f16518c.onOfferwallOpened();
        }
    }

    /* renamed from: com.ironsource.mediationsdk.sdk.h$i */
    class i implements Runnable {

        /* renamed from: a */
        final /* synthetic */ IronSourceError f16534a;

        i(IronSourceError ironSourceError) {
            this.f16534a = ironSourceError;
        }

        @Override // java.lang.Runnable
        public void run() {
            C7113h.this.f16518c.onOfferwallShowFailed(this.f16534a);
        }
    }

    /* renamed from: com.ironsource.mediationsdk.sdk.h$j */
    class j implements Runnable {

        /* renamed from: a */
        final /* synthetic */ IronSourceError f16536a;

        j(IronSourceError ironSourceError) {
            this.f16536a = ironSourceError;
        }

        @Override // java.lang.Runnable
        public void run() {
            C7113h.this.f16518c.onGetOfferwallCreditsFailed(this.f16536a);
        }
    }

    /* renamed from: com.ironsource.mediationsdk.sdk.h$k */
    class k implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f16538a;

        k(String str) {
            this.f16538a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (TextUtils.isEmpty(this.f16538a)) {
                return;
            }
            C7113h.this.f16519d.onSegmentReceived(this.f16538a);
        }
    }

    /* renamed from: com.ironsource.mediationsdk.sdk.h$l */
    class l implements Runnable {
        l() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C7113h.this.f16518c.onOfferwallClosed();
        }
    }

    /* renamed from: com.ironsource.mediationsdk.sdk.h$m */
    class m implements Runnable {

        /* renamed from: a */
        final /* synthetic */ boolean f16541a;

        m(boolean z) {
            this.f16541a = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            C7113h.this.f16518c.onOfferwallAvailable(this.f16541a);
        }
    }

    /* renamed from: com.ironsource.mediationsdk.sdk.h$n */
    class n implements Runnable {
        n() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C7113h.this.f16516a.onRewardedVideoAdOpened();
        }
    }

    /* renamed from: com.ironsource.mediationsdk.sdk.h$o */
    class o implements Runnable {
        o() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C7113h.this.f16516a.onRewardedVideoAdClosed();
        }
    }

    /* renamed from: com.ironsource.mediationsdk.sdk.h$p */
    class p implements Runnable {

        /* renamed from: a */
        final /* synthetic */ boolean f16545a;

        p(boolean z) {
            this.f16545a = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            C7113h.this.f16516a.onRewardedVideoAvailabilityChanged(this.f16545a);
        }
    }

    /* renamed from: com.ironsource.mediationsdk.sdk.h$q */
    class q implements Runnable {
        q() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C7113h.this.f16516a.onRewardedVideoAdStarted();
        }
    }

    /* renamed from: com.ironsource.mediationsdk.sdk.h$r */
    class r implements Runnable {
        r() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C7113h.this.f16516a.onRewardedVideoAdEnded();
        }
    }

    /* renamed from: com.ironsource.mediationsdk.sdk.h$s */
    class s implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Placement f16549a;

        s(Placement placement) {
            this.f16549a = placement;
        }

        @Override // java.lang.Runnable
        public void run() {
            C7113h.this.f16516a.onRewardedVideoAdRewarded(this.f16549a);
        }
    }

    /* renamed from: com.ironsource.mediationsdk.sdk.h$t */
    class t implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Placement f16551a;

        t(Placement placement) {
            this.f16551a = placement;
        }

        @Override // java.lang.Runnable
        public void run() {
            C7113h.this.f16516a.onRewardedVideoAdClicked(this.f16551a);
        }
    }

    /* renamed from: com.ironsource.mediationsdk.sdk.h$u */
    class u implements Runnable {

        /* renamed from: a */
        final /* synthetic */ IronSourceError f16553a;

        u(IronSourceError ironSourceError) {
            this.f16553a = ironSourceError;
        }

        @Override // java.lang.Runnable
        public void run() {
            C7113h.this.f16516a.onRewardedVideoAdShowFailed(this.f16553a);
        }
    }

    /* renamed from: com.ironsource.mediationsdk.sdk.h$v */
    private class v extends Thread {

        /* renamed from: a */
        private Handler f16555a;

        private v() {
        }

        /* synthetic */ v(C7113h c7113h, k kVar) {
            this();
        }

        /* renamed from: a */
        public Handler m22379a() {
            return this.f16555a;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            Looper.prepare();
            this.f16555a = new Handler();
            Looper.loop();
        }
    }

    public C7113h() {
        v vVar = new v(this, null);
        this.f16520e = vVar;
        vVar.start();
        this.f16523h = new Date().getTime();
    }

    /* renamed from: a */
    public void m22369a(IronSourceError ironSourceError, Map<String, Object> map) {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, "onRewardedVideoAdShowFailed(" + ironSourceError.toString() + ")", 1);
        JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(false);
        try {
            mediationAdditionalData.put(IronSourceConstants.EVENTS_ERROR_CODE, ironSourceError.getErrorCode());
            mediationAdditionalData.put("reason", ironSourceError.getErrorMessage());
            if (!TextUtils.isEmpty(this.f16522g)) {
                mediationAdditionalData.put("placement", this.f16522g);
            }
            if (map != null) {
                for (String str : map.keySet()) {
                    mediationAdditionalData.put(str, map.get(str));
                }
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        C7038i.m21482i().mo20696a(new C6924b(IronSourceConstants.RV_CALLBACK_SHOW_FAILED, mediationAdditionalData));
        if (m22378a((Object) this.f16516a)) {
            m22375a((Runnable) new u(ironSourceError));
        }
    }

    /* renamed from: a */
    public void m22370a(InterstitialPlacement interstitialPlacement) {
        this.f16521f = interstitialPlacement;
    }

    /* renamed from: a */
    public void m22371a(InterstitialListener interstitialListener) {
        this.f16517b = interstitialListener;
    }

    /* renamed from: a */
    public void m22372a(OfferwallListener offerwallListener) {
        this.f16518c = offerwallListener;
    }

    /* renamed from: a */
    public void m22373a(RewardedVideoListener rewardedVideoListener) {
        this.f16516a = rewardedVideoListener;
    }

    /* renamed from: a */
    public void m22374a(SegmentListener segmentListener) {
        this.f16519d = segmentListener;
    }

    /* renamed from: a */
    protected void m22375a(Runnable runnable) {
        Handler m22379a;
        v vVar = this.f16520e;
        if (vVar == null || (m22379a = vVar.m22379a()) == null) {
            return;
        }
        m22379a.post(runnable);
    }

    /* renamed from: a */
    public void m22376a(String str) {
        this.f16522g = str;
    }

    @Override // com.ironsource.mediationsdk.sdk.InterfaceC7111f
    /* renamed from: a */
    public void mo22258a(boolean z, IronSourceError ironSourceError) {
        String str = "onOfferwallAvailable(isAvailable: " + z + ")";
        if (ironSourceError != null) {
            str = str + ", error: " + ironSourceError.getErrorMessage();
        }
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.CALLBACK, str, 1);
        JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(false);
        try {
            mediationAdditionalData.put("status", String.valueOf(z));
            if (ironSourceError != null) {
                mediationAdditionalData.put(IronSourceConstants.EVENTS_ERROR_CODE, ironSourceError.getErrorCode());
                mediationAdditionalData.put("reason", ironSourceError.getErrorMessage());
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        C7038i.m21482i().mo20696a(new C6924b(302, mediationAdditionalData));
        if (m22378a((Object) this.f16518c)) {
            m22375a((Runnable) new m(z));
        }
    }

    /* renamed from: a */
    public void m22377a(boolean z, Map<String, Object> map) {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.CALLBACK, "onRewardedVideoAvailabilityChanged(available:" + z + ")", 1);
        long time = new Date().getTime() - this.f16523h;
        this.f16523h = new Date().getTime();
        JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(false);
        try {
            mediationAdditionalData.put(IronSourceConstants.EVENTS_DURATION, time);
            if (map != null) {
                for (String str : map.keySet()) {
                    mediationAdditionalData.put(str, map.get(str));
                }
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        C7038i.m21482i().mo20696a(new C6924b(z ? IronSourceConstants.RV_CALLBACK_AVAILABILITY_TRUE : IronSourceConstants.RV_CALLBACK_AVAILABILITY_FALSE, mediationAdditionalData));
        if (m22378a((Object) this.f16516a)) {
            m22375a((Runnable) new p(z));
        }
    }

    /* renamed from: a */
    protected boolean m22378a(Object obj) {
        return (obj == null || this.f16520e == null) ? false : true;
    }

    @Override // com.ironsource.mediationsdk.sdk.OfferwallListener
    public void onGetOfferwallCreditsFailed(IronSourceError ironSourceError) {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.CALLBACK, "onGetOfferwallCreditsFailed(" + ironSourceError + ")", 1);
        if (m22378a((Object) this.f16518c)) {
            m22375a((Runnable) new j(ironSourceError));
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.InterstitialListener
    public void onInterstitialAdClicked() {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.CALLBACK, "onInterstitialAdClicked()", 1);
        if (m22378a((Object) this.f16517b)) {
            m22375a((Runnable) new f());
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.InterstitialListener
    public void onInterstitialAdClosed() {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.CALLBACK, "onInterstitialAdClosed()", 1);
        if (m22378a((Object) this.f16517b)) {
            m22375a((Runnable) new g());
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.InterstitialListener
    public void onInterstitialAdLoadFailed(IronSourceError ironSourceError) {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.CALLBACK, "onInterstitialAdLoadFailed(" + ironSourceError + ")", 1);
        if (m22378a((Object) this.f16517b)) {
            m22375a((Runnable) new b(ironSourceError));
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.InterstitialListener
    public void onInterstitialAdOpened() {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.CALLBACK, "onInterstitialAdOpened()", 1);
        if (m22378a((Object) this.f16517b)) {
            m22375a((Runnable) new c());
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.InterstitialListener
    public void onInterstitialAdReady() {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.CALLBACK, "onInterstitialAdReady()", 1);
        if (m22378a((Object) this.f16517b)) {
            m22375a((Runnable) new a());
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.InterstitialListener
    public void onInterstitialAdShowFailed(IronSourceError ironSourceError) {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.CALLBACK, "onInterstitialAdShowFailed(" + ironSourceError + ")", 1);
        JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(false);
        try {
            mediationAdditionalData.put(IronSourceConstants.EVENTS_ERROR_CODE, ironSourceError.getErrorCode());
            InterstitialPlacement interstitialPlacement = this.f16521f;
            if (interstitialPlacement != null && !TextUtils.isEmpty(interstitialPlacement.getPlacementName())) {
                mediationAdditionalData.put("placement", this.f16521f.getPlacementName());
            }
            if (ironSourceError.getErrorMessage() != null) {
                mediationAdditionalData.put("reason", ironSourceError.getErrorMessage());
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        C7034e.m21481i().mo20696a(new C6924b(IronSourceConstants.IS_CALLBACK_AD_SHOW_ERROR, mediationAdditionalData));
        if (m22378a((Object) this.f16517b)) {
            m22375a((Runnable) new e(ironSourceError));
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.InterstitialListener
    public void onInterstitialAdShowSucceeded() {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.CALLBACK, "onInterstitialAdShowSucceeded()", 1);
        if (m22378a((Object) this.f16517b)) {
            m22375a((Runnable) new d());
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.OfferwallListener
    public boolean onOfferwallAdCredited(int i2, int i3, boolean z) {
        OfferwallListener offerwallListener = this.f16518c;
        boolean onOfferwallAdCredited = offerwallListener != null ? offerwallListener.onOfferwallAdCredited(i2, i3, z) : false;
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.CALLBACK, "onOfferwallAdCredited(credits:" + i2 + ", totalCredits:" + i3 + ", totalCreditsFlag:" + z + "):" + onOfferwallAdCredited, 1);
        return onOfferwallAdCredited;
    }

    @Override // com.ironsource.mediationsdk.sdk.OfferwallListener
    public void onOfferwallAvailable(boolean z) {
        mo22258a(z, (IronSourceError) null);
    }

    @Override // com.ironsource.mediationsdk.sdk.OfferwallListener
    public void onOfferwallClosed() {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.CALLBACK, "onOfferwallClosed()", 1);
        if (m22378a((Object) this.f16518c)) {
            m22375a((Runnable) new l());
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.OfferwallListener
    public void onOfferwallOpened() {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.CALLBACK, "onOfferwallOpened()", 1);
        if (m22378a((Object) this.f16518c)) {
            m22375a((Runnable) new h());
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.OfferwallListener
    public void onOfferwallShowFailed(IronSourceError ironSourceError) {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.CALLBACK, "onOfferwallShowFailed(" + ironSourceError + ")", 1);
        if (m22378a((Object) this.f16518c)) {
            m22375a((Runnable) new i(ironSourceError));
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoListener
    public void onRewardedVideoAdClicked(Placement placement) {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.CALLBACK, "onRewardedVideoAdClicked(" + placement.getPlacementName() + ")", 1);
        if (m22378a((Object) this.f16516a)) {
            m22375a((Runnable) new t(placement));
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoListener
    public void onRewardedVideoAdClosed() {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.CALLBACK, "onRewardedVideoAdClosed()", 1);
        if (m22378a((Object) this.f16516a)) {
            m22375a((Runnable) new o());
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoListener
    public void onRewardedVideoAdEnded() {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.CALLBACK, "onRewardedVideoAdEnded()", 1);
        if (m22378a((Object) this.f16516a)) {
            m22375a((Runnable) new r());
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoListener
    public void onRewardedVideoAdOpened() {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.CALLBACK, "onRewardedVideoAdOpened()", 1);
        if (m22378a((Object) this.f16516a)) {
            m22375a((Runnable) new n());
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoListener
    public void onRewardedVideoAdRewarded(Placement placement) {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.CALLBACK, "onRewardedVideoAdRewarded(" + placement.toString() + ")", 1);
        if (m22378a((Object) this.f16516a)) {
            m22375a((Runnable) new s(placement));
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoListener
    public void onRewardedVideoAdShowFailed(IronSourceError ironSourceError) {
        m22369a(ironSourceError, (Map<String, Object>) null);
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoListener
    public void onRewardedVideoAdStarted() {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.CALLBACK, "onRewardedVideoAdStarted()", 1);
        if (m22378a((Object) this.f16516a)) {
            m22375a((Runnable) new q());
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoListener
    public void onRewardedVideoAvailabilityChanged(boolean z) {
        m22377a(z, (Map<String, Object>) null);
    }

    @Override // com.ironsource.mediationsdk.sdk.SegmentListener
    public void onSegmentReceived(String str) {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.CALLBACK, "onSegmentReceived(" + str + ")", 1);
        if (m22378a((Object) this.f16519d)) {
            m22375a((Runnable) new k(str));
        }
    }
}
