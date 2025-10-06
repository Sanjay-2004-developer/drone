package com.ironsource.mediationsdk;

import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.mediationsdk.sdk.C7106a;
import com.ironsource.mediationsdk.sdk.LevelPlayRewardedVideoBaseListener;
import com.ironsource.mediationsdk.sdk.LevelPlayRewardedVideoListener;
import com.ironsource.mediationsdk.sdk.LevelPlayRewardedVideoManualListener;
import com.ironsource.mediationsdk.sdk.RewardedVideoListener;
import com.ironsource.mediationsdk.sdk.RewardedVideoManualListener;

/* renamed from: com.ironsource.mediationsdk.y0 */
/* loaded from: classes3.dex */
public class C7163y0 extends C7106a {

    /* renamed from: e */
    private static final C7163y0 f17062e = new C7163y0();

    /* renamed from: b */
    private RewardedVideoListener f17063b = null;

    /* renamed from: c */
    private LevelPlayRewardedVideoBaseListener f17064c;

    /* renamed from: d */
    private LevelPlayRewardedVideoBaseListener f17065d;

    /* renamed from: com.ironsource.mediationsdk.y0$a */
    class a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ AdInfo f17066a;

        a(AdInfo adInfo) {
            this.f17066a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C7163y0.this.f17065d != null) {
                C7163y0.this.f17065d.onAdClosed(C7163y0.this.m22344a(this.f17066a));
                IronLog.CALLBACK.info("onAdClosed() adInfo = " + C7163y0.this.m22344a(this.f17066a));
            }
        }
    }

    /* renamed from: com.ironsource.mediationsdk.y0$b */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C7163y0.this.f17063b != null) {
                C7163y0.this.f17063b.onRewardedVideoAdClosed();
                C7163y0.this.m22794a("onRewardedVideoAdClosed()");
            }
        }
    }

    /* renamed from: com.ironsource.mediationsdk.y0$c */
    class c implements Runnable {

        /* renamed from: a */
        final /* synthetic */ AdInfo f17069a;

        c(AdInfo adInfo) {
            this.f17069a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C7163y0.this.f17064c != null) {
                C7163y0.this.f17064c.onAdClosed(C7163y0.this.m22344a(this.f17069a));
                IronLog.CALLBACK.info("onAdClosed() adInfo = " + C7163y0.this.m22344a(this.f17069a));
            }
        }
    }

    /* renamed from: com.ironsource.mediationsdk.y0$d */
    class d implements Runnable {

        /* renamed from: a */
        final /* synthetic */ boolean f17071a;

        /* renamed from: b */
        final /* synthetic */ AdInfo f17072b;

        d(boolean z, AdInfo adInfo) {
            this.f17071a = z;
            this.f17072b = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            IronLog ironLog;
            String str;
            if (C7163y0.this.f17065d != null) {
                if (this.f17071a) {
                    ((LevelPlayRewardedVideoListener) C7163y0.this.f17065d).onAdAvailable(C7163y0.this.m22344a(this.f17072b));
                    ironLog = IronLog.CALLBACK;
                    str = "onAdAvailable() adInfo = " + C7163y0.this.m22344a(this.f17072b);
                } else {
                    ((LevelPlayRewardedVideoListener) C7163y0.this.f17065d).onAdUnavailable();
                    ironLog = IronLog.CALLBACK;
                    str = "onAdUnavailable()";
                }
                ironLog.info(str);
            }
        }
    }

    /* renamed from: com.ironsource.mediationsdk.y0$e */
    class e implements Runnable {

        /* renamed from: a */
        final /* synthetic */ boolean f17074a;

        e(boolean z) {
            this.f17074a = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C7163y0.this.f17063b != null) {
                C7163y0.this.f17063b.onRewardedVideoAvailabilityChanged(this.f17074a);
                C7163y0.this.m22794a("onRewardedVideoAvailabilityChanged() available=" + this.f17074a);
            }
        }
    }

    /* renamed from: com.ironsource.mediationsdk.y0$f */
    class f implements Runnable {

        /* renamed from: a */
        final /* synthetic */ boolean f17076a;

        /* renamed from: b */
        final /* synthetic */ AdInfo f17077b;

        f(boolean z, AdInfo adInfo) {
            this.f17076a = z;
            this.f17077b = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            IronLog ironLog;
            String str;
            if (C7163y0.this.f17064c != null) {
                if (this.f17076a) {
                    ((LevelPlayRewardedVideoListener) C7163y0.this.f17064c).onAdAvailable(C7163y0.this.m22344a(this.f17077b));
                    ironLog = IronLog.CALLBACK;
                    str = "onAdAvailable() adInfo = " + C7163y0.this.m22344a(this.f17077b);
                } else {
                    ((LevelPlayRewardedVideoListener) C7163y0.this.f17064c).onAdUnavailable();
                    ironLog = IronLog.CALLBACK;
                    str = "onAdUnavailable()";
                }
                ironLog.info(str);
            }
        }
    }

    /* renamed from: com.ironsource.mediationsdk.y0$g */
    class g implements Runnable {
        g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C7163y0.this.f17063b != null) {
                C7163y0.this.f17063b.onRewardedVideoAdStarted();
                C7163y0.this.m22794a("onRewardedVideoAdStarted()");
            }
        }
    }

    /* renamed from: com.ironsource.mediationsdk.y0$h */
    class h implements Runnable {
        h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C7163y0.this.f17063b != null) {
                C7163y0.this.f17063b.onRewardedVideoAdEnded();
                C7163y0.this.m22794a("onRewardedVideoAdEnded()");
            }
        }
    }

    /* renamed from: com.ironsource.mediationsdk.y0$i */
    class i implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Placement f17081a;

        /* renamed from: b */
        final /* synthetic */ AdInfo f17082b;

        i(Placement placement, AdInfo adInfo) {
            this.f17081a = placement;
            this.f17082b = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C7163y0.this.f17065d != null) {
                C7163y0.this.f17065d.onAdRewarded(this.f17081a, C7163y0.this.m22344a(this.f17082b));
                IronLog.CALLBACK.info("onAdRewarded() placement = " + this.f17081a + ", adInfo = " + C7163y0.this.m22344a(this.f17082b));
            }
        }
    }

    /* renamed from: com.ironsource.mediationsdk.y0$j */
    class j implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Placement f17084a;

        j(Placement placement) {
            this.f17084a = placement;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C7163y0.this.f17063b != null) {
                C7163y0.this.f17063b.onRewardedVideoAdRewarded(this.f17084a);
                C7163y0.this.m22794a("onRewardedVideoAdRewarded(" + this.f17084a + ")");
            }
        }
    }

    /* renamed from: com.ironsource.mediationsdk.y0$k */
    class k implements Runnable {

        /* renamed from: a */
        final /* synthetic */ AdInfo f17086a;

        k(AdInfo adInfo) {
            this.f17086a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C7163y0.this.f17065d != null) {
                ((LevelPlayRewardedVideoManualListener) C7163y0.this.f17065d).onAdReady(C7163y0.this.m22344a(this.f17086a));
                IronLog.CALLBACK.info("onAdReady() adInfo = " + C7163y0.this.m22344a(this.f17086a));
            }
        }
    }

    /* renamed from: com.ironsource.mediationsdk.y0$l */
    class l implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Placement f17088a;

        /* renamed from: b */
        final /* synthetic */ AdInfo f17089b;

        l(Placement placement, AdInfo adInfo) {
            this.f17088a = placement;
            this.f17089b = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C7163y0.this.f17064c != null) {
                C7163y0.this.f17064c.onAdRewarded(this.f17088a, C7163y0.this.m22344a(this.f17089b));
                IronLog.CALLBACK.info("onAdRewarded() placement = " + this.f17088a + ", adInfo = " + C7163y0.this.m22344a(this.f17089b));
            }
        }
    }

    /* renamed from: com.ironsource.mediationsdk.y0$m */
    class m implements Runnable {

        /* renamed from: a */
        final /* synthetic */ IronSourceError f17091a;

        /* renamed from: b */
        final /* synthetic */ AdInfo f17092b;

        m(IronSourceError ironSourceError, AdInfo adInfo) {
            this.f17091a = ironSourceError;
            this.f17092b = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C7163y0.this.f17065d != null) {
                C7163y0.this.f17065d.onAdShowFailed(this.f17091a, C7163y0.this.m22344a(this.f17092b));
                IronLog.CALLBACK.info("onAdShowFailed() adInfo = " + C7163y0.this.m22344a(this.f17092b) + ", error = " + this.f17091a.getErrorMessage());
            }
        }
    }

    /* renamed from: com.ironsource.mediationsdk.y0$n */
    class n implements Runnable {

        /* renamed from: a */
        final /* synthetic */ IronSourceError f17094a;

        n(IronSourceError ironSourceError) {
            this.f17094a = ironSourceError;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C7163y0.this.f17063b != null) {
                C7163y0.this.f17063b.onRewardedVideoAdShowFailed(this.f17094a);
                C7163y0.this.m22794a("onRewardedVideoAdShowFailed() error=" + this.f17094a.getErrorMessage());
            }
        }
    }

    /* renamed from: com.ironsource.mediationsdk.y0$o */
    class o implements Runnable {

        /* renamed from: a */
        final /* synthetic */ IronSourceError f17096a;

        /* renamed from: b */
        final /* synthetic */ AdInfo f17097b;

        o(IronSourceError ironSourceError, AdInfo adInfo) {
            this.f17096a = ironSourceError;
            this.f17097b = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C7163y0.this.f17064c != null) {
                C7163y0.this.f17064c.onAdShowFailed(this.f17096a, C7163y0.this.m22344a(this.f17097b));
                IronLog.CALLBACK.info("onAdShowFailed() adInfo = " + C7163y0.this.m22344a(this.f17097b) + ", error = " + this.f17096a.getErrorMessage());
            }
        }
    }

    /* renamed from: com.ironsource.mediationsdk.y0$p */
    class p implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Placement f17099a;

        /* renamed from: b */
        final /* synthetic */ AdInfo f17100b;

        p(Placement placement, AdInfo adInfo) {
            this.f17099a = placement;
            this.f17100b = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C7163y0.this.f17065d != null) {
                C7163y0.this.f17065d.onAdClicked(this.f17099a, C7163y0.this.m22344a(this.f17100b));
                IronLog.CALLBACK.info("onAdClicked() placement = " + this.f17099a + ", adInfo = " + C7163y0.this.m22344a(this.f17100b));
            }
        }
    }

    /* renamed from: com.ironsource.mediationsdk.y0$q */
    class q implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Placement f17102a;

        q(Placement placement) {
            this.f17102a = placement;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C7163y0.this.f17063b != null) {
                C7163y0.this.f17063b.onRewardedVideoAdClicked(this.f17102a);
                C7163y0.this.m22794a("onRewardedVideoAdClicked(" + this.f17102a + ")");
            }
        }
    }

    /* renamed from: com.ironsource.mediationsdk.y0$r */
    class r implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Placement f17104a;

        /* renamed from: b */
        final /* synthetic */ AdInfo f17105b;

        r(Placement placement, AdInfo adInfo) {
            this.f17104a = placement;
            this.f17105b = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C7163y0.this.f17064c != null) {
                C7163y0.this.f17064c.onAdClicked(this.f17104a, C7163y0.this.m22344a(this.f17105b));
                IronLog.CALLBACK.info("onAdClicked() placement = " + this.f17104a + ", adInfo = " + C7163y0.this.m22344a(this.f17105b));
            }
        }
    }

    /* renamed from: com.ironsource.mediationsdk.y0$s */
    class s implements Runnable {
        s() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C7163y0.this.f17063b != null) {
                ((RewardedVideoManualListener) C7163y0.this.f17063b).onRewardedVideoAdReady();
                C7163y0.this.m22794a("onRewardedVideoAdReady()");
            }
        }
    }

    /* renamed from: com.ironsource.mediationsdk.y0$t */
    class t implements Runnable {

        /* renamed from: a */
        final /* synthetic */ AdInfo f17108a;

        t(AdInfo adInfo) {
            this.f17108a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C7163y0.this.f17064c != null) {
                ((LevelPlayRewardedVideoManualListener) C7163y0.this.f17064c).onAdReady(C7163y0.this.m22344a(this.f17108a));
                IronLog.CALLBACK.info("onAdReady() adInfo = " + C7163y0.this.m22344a(this.f17108a));
            }
        }
    }

    /* renamed from: com.ironsource.mediationsdk.y0$u */
    class u implements Runnable {

        /* renamed from: a */
        final /* synthetic */ IronSourceError f17110a;

        u(IronSourceError ironSourceError) {
            this.f17110a = ironSourceError;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C7163y0.this.f17065d != null) {
                ((LevelPlayRewardedVideoManualListener) C7163y0.this.f17065d).onAdLoadFailed(this.f17110a);
                IronLog.CALLBACK.info("onAdLoadFailed() error = " + this.f17110a.getErrorMessage());
            }
        }
    }

    /* renamed from: com.ironsource.mediationsdk.y0$v */
    class v implements Runnable {

        /* renamed from: a */
        final /* synthetic */ IronSourceError f17112a;

        v(IronSourceError ironSourceError) {
            this.f17112a = ironSourceError;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C7163y0.this.f17063b != null) {
                ((RewardedVideoManualListener) C7163y0.this.f17063b).onRewardedVideoAdLoadFailed(this.f17112a);
                C7163y0.this.m22794a("onRewardedVideoAdLoadFailed() error=" + this.f17112a.getErrorMessage());
            }
        }
    }

    /* renamed from: com.ironsource.mediationsdk.y0$w */
    class w implements Runnable {

        /* renamed from: a */
        final /* synthetic */ IronSourceError f17114a;

        w(IronSourceError ironSourceError) {
            this.f17114a = ironSourceError;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C7163y0.this.f17064c != null) {
                ((LevelPlayRewardedVideoManualListener) C7163y0.this.f17064c).onAdLoadFailed(this.f17114a);
                IronLog.CALLBACK.info("onAdLoadFailed() error = " + this.f17114a.getErrorMessage());
            }
        }
    }

    /* renamed from: com.ironsource.mediationsdk.y0$x */
    class x implements Runnable {

        /* renamed from: a */
        final /* synthetic */ AdInfo f17116a;

        x(AdInfo adInfo) {
            this.f17116a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C7163y0.this.f17065d != null) {
                C7163y0.this.f17065d.onAdOpened(C7163y0.this.m22344a(this.f17116a));
                IronLog.CALLBACK.info("onAdOpened() adInfo = " + C7163y0.this.m22344a(this.f17116a));
            }
        }
    }

    /* renamed from: com.ironsource.mediationsdk.y0$y */
    class y implements Runnable {
        y() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C7163y0.this.f17063b != null) {
                C7163y0.this.f17063b.onRewardedVideoAdOpened();
                C7163y0.this.m22794a("onRewardedVideoAdOpened()");
            }
        }
    }

    /* renamed from: com.ironsource.mediationsdk.y0$z */
    class z implements Runnable {

        /* renamed from: a */
        final /* synthetic */ AdInfo f17119a;

        z(AdInfo adInfo) {
            this.f17119a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C7163y0.this.f17064c != null) {
                C7163y0.this.f17064c.onAdOpened(C7163y0.this.m22344a(this.f17119a));
                IronLog.CALLBACK.info("onAdOpened() adInfo = " + C7163y0.this.m22344a(this.f17119a));
            }
        }
    }

    private C7163y0() {
    }

    /* renamed from: a */
    public static C7163y0 m22792a() {
        return f17062e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m22794a(String str) {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.CALLBACK, str, 1);
    }

    /* renamed from: a */
    public void m22822a(IronSourceError ironSourceError) {
        if (this.f17065d != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new u(ironSourceError));
            return;
        }
        RewardedVideoListener rewardedVideoListener = this.f17063b;
        if (rewardedVideoListener != null && (rewardedVideoListener instanceof RewardedVideoManualListener)) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new v(ironSourceError));
        }
        LevelPlayRewardedVideoBaseListener levelPlayRewardedVideoBaseListener = this.f17064c;
        if (levelPlayRewardedVideoBaseListener == null || !(levelPlayRewardedVideoBaseListener instanceof LevelPlayRewardedVideoManualListener)) {
            return;
        }
        IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new w(ironSourceError));
    }

    /* renamed from: a */
    public void m22823a(IronSourceError ironSourceError, AdInfo adInfo) {
        if (this.f17065d != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new m(ironSourceError, adInfo));
            return;
        }
        if (this.f17063b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new n(ironSourceError));
        }
        if (this.f17064c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new o(ironSourceError, adInfo));
        }
    }

    /* renamed from: a */
    public void m22824a(Placement placement, AdInfo adInfo) {
        if (this.f17065d != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new p(placement, adInfo));
            return;
        }
        if (this.f17063b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new q(placement));
        }
        if (this.f17064c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new r(placement, adInfo));
        }
    }

    /* renamed from: a */
    public void m22825a(LevelPlayRewardedVideoBaseListener levelPlayRewardedVideoBaseListener) {
        this.f17064c = levelPlayRewardedVideoBaseListener;
    }

    /* renamed from: a */
    public void m22826a(RewardedVideoListener rewardedVideoListener) {
        this.f17063b = rewardedVideoListener;
    }

    /* renamed from: a */
    public void m22827a(boolean z2, AdInfo adInfo) {
        if (this.f17065d != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new d(z2, adInfo));
            return;
        }
        if (this.f17063b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new e(z2));
        }
        LevelPlayRewardedVideoBaseListener levelPlayRewardedVideoBaseListener = this.f17064c;
        if (levelPlayRewardedVideoBaseListener == null || !(levelPlayRewardedVideoBaseListener instanceof LevelPlayRewardedVideoListener)) {
            return;
        }
        IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new f(z2, adInfo));
    }

    /* renamed from: b */
    public void m22828b() {
        if (this.f17065d == null && this.f17063b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new h());
        }
    }

    /* renamed from: b */
    public void m22829b(AdInfo adInfo) {
        if (this.f17065d != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new a(adInfo));
            return;
        }
        if (this.f17063b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new b());
        }
        if (this.f17064c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new c(adInfo));
        }
    }

    /* renamed from: b */
    public void m22830b(Placement placement, AdInfo adInfo) {
        if (this.f17065d != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new i(placement, adInfo));
            return;
        }
        if (this.f17063b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new j(placement));
        }
        if (this.f17064c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new l(placement, adInfo));
        }
    }

    /* renamed from: b */
    public void m22831b(LevelPlayRewardedVideoBaseListener levelPlayRewardedVideoBaseListener) {
        this.f17065d = levelPlayRewardedVideoBaseListener;
    }

    /* renamed from: c */
    public void m22832c() {
        if (this.f17065d == null && this.f17063b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new g());
        }
    }

    /* renamed from: c */
    public void m22833c(AdInfo adInfo) {
        if (this.f17065d != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new x(adInfo));
            return;
        }
        if (this.f17063b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new y());
        }
        if (this.f17064c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new z(adInfo));
        }
    }

    /* renamed from: d */
    public void m22834d(AdInfo adInfo) {
        if (this.f17065d != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new k(adInfo));
            return;
        }
        RewardedVideoListener rewardedVideoListener = this.f17063b;
        if (rewardedVideoListener != null && (rewardedVideoListener instanceof RewardedVideoManualListener)) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new s());
        }
        LevelPlayRewardedVideoBaseListener levelPlayRewardedVideoBaseListener = this.f17064c;
        if (levelPlayRewardedVideoBaseListener == null || !(levelPlayRewardedVideoBaseListener instanceof LevelPlayRewardedVideoManualListener)) {
            return;
        }
        IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new t(adInfo));
    }
}
