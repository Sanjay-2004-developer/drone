package com.ironsource.mediationsdk;

import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.mediationsdk.sdk.LevelPlayRewardedVideoBaseListener;
import com.ironsource.mediationsdk.sdk.LevelPlayRewardedVideoListener;
import com.ironsource.mediationsdk.sdk.LevelPlayRewardedVideoManualListener;
import com.ironsource.mediationsdk.sdk.RewardedVideoListener;
import com.ironsource.mediationsdk.sdk.RewardedVideoManualListener;

/* loaded from: classes3.dex */
public class y0 extends com.ironsource.mediationsdk.sdk.a {

    /* renamed from: e, reason: collision with root package name */
    private static final y0 f10746e = new y0();

    /* renamed from: b, reason: collision with root package name */
    private RewardedVideoListener f10747b = null;

    /* renamed from: c, reason: collision with root package name */
    private LevelPlayRewardedVideoBaseListener f10748c;

    /* renamed from: d, reason: collision with root package name */
    private LevelPlayRewardedVideoBaseListener f10749d;

    class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ AdInfo f10750a;

        a(AdInfo adInfo) {
            this.f10750a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (y0.this.f10749d != null) {
                y0.this.f10749d.onAdClosed(y0.this.a(this.f10750a));
                IronLog.CALLBACK.info("onAdClosed() adInfo = " + y0.this.a(this.f10750a));
            }
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (y0.this.f10747b != null) {
                y0.this.f10747b.onRewardedVideoAdClosed();
                y0.this.a("onRewardedVideoAdClosed()");
            }
        }
    }

    class c implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ AdInfo f10753a;

        c(AdInfo adInfo) {
            this.f10753a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (y0.this.f10748c != null) {
                y0.this.f10748c.onAdClosed(y0.this.a(this.f10753a));
                IronLog.CALLBACK.info("onAdClosed() adInfo = " + y0.this.a(this.f10753a));
            }
        }
    }

    class d implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f10755a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ AdInfo f10756b;

        d(boolean z, AdInfo adInfo) {
            this.f10755a = z;
            this.f10756b = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            IronLog ironLog;
            String str;
            if (y0.this.f10749d != null) {
                if (this.f10755a) {
                    ((LevelPlayRewardedVideoListener) y0.this.f10749d).onAdAvailable(y0.this.a(this.f10756b));
                    ironLog = IronLog.CALLBACK;
                    str = "onAdAvailable() adInfo = " + y0.this.a(this.f10756b);
                } else {
                    ((LevelPlayRewardedVideoListener) y0.this.f10749d).onAdUnavailable();
                    ironLog = IronLog.CALLBACK;
                    str = "onAdUnavailable()";
                }
                ironLog.info(str);
            }
        }
    }

    class e implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f10758a;

        e(boolean z) {
            this.f10758a = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (y0.this.f10747b != null) {
                y0.this.f10747b.onRewardedVideoAvailabilityChanged(this.f10758a);
                y0.this.a("onRewardedVideoAvailabilityChanged() available=" + this.f10758a);
            }
        }
    }

    class f implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f10760a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ AdInfo f10761b;

        f(boolean z, AdInfo adInfo) {
            this.f10760a = z;
            this.f10761b = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            IronLog ironLog;
            String str;
            if (y0.this.f10748c != null) {
                if (this.f10760a) {
                    ((LevelPlayRewardedVideoListener) y0.this.f10748c).onAdAvailable(y0.this.a(this.f10761b));
                    ironLog = IronLog.CALLBACK;
                    str = "onAdAvailable() adInfo = " + y0.this.a(this.f10761b);
                } else {
                    ((LevelPlayRewardedVideoListener) y0.this.f10748c).onAdUnavailable();
                    ironLog = IronLog.CALLBACK;
                    str = "onAdUnavailable()";
                }
                ironLog.info(str);
            }
        }
    }

    class g implements Runnable {
        g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (y0.this.f10747b != null) {
                y0.this.f10747b.onRewardedVideoAdStarted();
                y0.this.a("onRewardedVideoAdStarted()");
            }
        }
    }

    class h implements Runnable {
        h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (y0.this.f10747b != null) {
                y0.this.f10747b.onRewardedVideoAdEnded();
                y0.this.a("onRewardedVideoAdEnded()");
            }
        }
    }

    class i implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Placement f10765a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ AdInfo f10766b;

        i(Placement placement, AdInfo adInfo) {
            this.f10765a = placement;
            this.f10766b = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (y0.this.f10749d != null) {
                y0.this.f10749d.onAdRewarded(this.f10765a, y0.this.a(this.f10766b));
                IronLog.CALLBACK.info("onAdRewarded() placement = " + this.f10765a + ", adInfo = " + y0.this.a(this.f10766b));
            }
        }
    }

    class j implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Placement f10768a;

        j(Placement placement) {
            this.f10768a = placement;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (y0.this.f10747b != null) {
                y0.this.f10747b.onRewardedVideoAdRewarded(this.f10768a);
                y0.this.a("onRewardedVideoAdRewarded(" + this.f10768a + ")");
            }
        }
    }

    class k implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ AdInfo f10770a;

        k(AdInfo adInfo) {
            this.f10770a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (y0.this.f10749d != null) {
                ((LevelPlayRewardedVideoManualListener) y0.this.f10749d).onAdReady(y0.this.a(this.f10770a));
                IronLog.CALLBACK.info("onAdReady() adInfo = " + y0.this.a(this.f10770a));
            }
        }
    }

    class l implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Placement f10772a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ AdInfo f10773b;

        l(Placement placement, AdInfo adInfo) {
            this.f10772a = placement;
            this.f10773b = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (y0.this.f10748c != null) {
                y0.this.f10748c.onAdRewarded(this.f10772a, y0.this.a(this.f10773b));
                IronLog.CALLBACK.info("onAdRewarded() placement = " + this.f10772a + ", adInfo = " + y0.this.a(this.f10773b));
            }
        }
    }

    class m implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ IronSourceError f10775a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ AdInfo f10776b;

        m(IronSourceError ironSourceError, AdInfo adInfo) {
            this.f10775a = ironSourceError;
            this.f10776b = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (y0.this.f10749d != null) {
                y0.this.f10749d.onAdShowFailed(this.f10775a, y0.this.a(this.f10776b));
                IronLog.CALLBACK.info("onAdShowFailed() adInfo = " + y0.this.a(this.f10776b) + ", error = " + this.f10775a.getErrorMessage());
            }
        }
    }

    class n implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ IronSourceError f10778a;

        n(IronSourceError ironSourceError) {
            this.f10778a = ironSourceError;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (y0.this.f10747b != null) {
                y0.this.f10747b.onRewardedVideoAdShowFailed(this.f10778a);
                y0.this.a("onRewardedVideoAdShowFailed() error=" + this.f10778a.getErrorMessage());
            }
        }
    }

    class o implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ IronSourceError f10780a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ AdInfo f10781b;

        o(IronSourceError ironSourceError, AdInfo adInfo) {
            this.f10780a = ironSourceError;
            this.f10781b = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (y0.this.f10748c != null) {
                y0.this.f10748c.onAdShowFailed(this.f10780a, y0.this.a(this.f10781b));
                IronLog.CALLBACK.info("onAdShowFailed() adInfo = " + y0.this.a(this.f10781b) + ", error = " + this.f10780a.getErrorMessage());
            }
        }
    }

    class p implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Placement f10783a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ AdInfo f10784b;

        p(Placement placement, AdInfo adInfo) {
            this.f10783a = placement;
            this.f10784b = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (y0.this.f10749d != null) {
                y0.this.f10749d.onAdClicked(this.f10783a, y0.this.a(this.f10784b));
                IronLog.CALLBACK.info("onAdClicked() placement = " + this.f10783a + ", adInfo = " + y0.this.a(this.f10784b));
            }
        }
    }

    class q implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Placement f10786a;

        q(Placement placement) {
            this.f10786a = placement;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (y0.this.f10747b != null) {
                y0.this.f10747b.onRewardedVideoAdClicked(this.f10786a);
                y0.this.a("onRewardedVideoAdClicked(" + this.f10786a + ")");
            }
        }
    }

    class r implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Placement f10788a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ AdInfo f10789b;

        r(Placement placement, AdInfo adInfo) {
            this.f10788a = placement;
            this.f10789b = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (y0.this.f10748c != null) {
                y0.this.f10748c.onAdClicked(this.f10788a, y0.this.a(this.f10789b));
                IronLog.CALLBACK.info("onAdClicked() placement = " + this.f10788a + ", adInfo = " + y0.this.a(this.f10789b));
            }
        }
    }

    class s implements Runnable {
        s() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (y0.this.f10747b != null) {
                ((RewardedVideoManualListener) y0.this.f10747b).onRewardedVideoAdReady();
                y0.this.a("onRewardedVideoAdReady()");
            }
        }
    }

    class t implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ AdInfo f10792a;

        t(AdInfo adInfo) {
            this.f10792a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (y0.this.f10748c != null) {
                ((LevelPlayRewardedVideoManualListener) y0.this.f10748c).onAdReady(y0.this.a(this.f10792a));
                IronLog.CALLBACK.info("onAdReady() adInfo = " + y0.this.a(this.f10792a));
            }
        }
    }

    class u implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ IronSourceError f10794a;

        u(IronSourceError ironSourceError) {
            this.f10794a = ironSourceError;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (y0.this.f10749d != null) {
                ((LevelPlayRewardedVideoManualListener) y0.this.f10749d).onAdLoadFailed(this.f10794a);
                IronLog.CALLBACK.info("onAdLoadFailed() error = " + this.f10794a.getErrorMessage());
            }
        }
    }

    class v implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ IronSourceError f10796a;

        v(IronSourceError ironSourceError) {
            this.f10796a = ironSourceError;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (y0.this.f10747b != null) {
                ((RewardedVideoManualListener) y0.this.f10747b).onRewardedVideoAdLoadFailed(this.f10796a);
                y0.this.a("onRewardedVideoAdLoadFailed() error=" + this.f10796a.getErrorMessage());
            }
        }
    }

    class w implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ IronSourceError f10798a;

        w(IronSourceError ironSourceError) {
            this.f10798a = ironSourceError;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (y0.this.f10748c != null) {
                ((LevelPlayRewardedVideoManualListener) y0.this.f10748c).onAdLoadFailed(this.f10798a);
                IronLog.CALLBACK.info("onAdLoadFailed() error = " + this.f10798a.getErrorMessage());
            }
        }
    }

    class x implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ AdInfo f10800a;

        x(AdInfo adInfo) {
            this.f10800a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (y0.this.f10749d != null) {
                y0.this.f10749d.onAdOpened(y0.this.a(this.f10800a));
                IronLog.CALLBACK.info("onAdOpened() adInfo = " + y0.this.a(this.f10800a));
            }
        }
    }

    class y implements Runnable {
        y() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (y0.this.f10747b != null) {
                y0.this.f10747b.onRewardedVideoAdOpened();
                y0.this.a("onRewardedVideoAdOpened()");
            }
        }
    }

    class z implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ AdInfo f10803a;

        z(AdInfo adInfo) {
            this.f10803a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (y0.this.f10748c != null) {
                y0.this.f10748c.onAdOpened(y0.this.a(this.f10803a));
                IronLog.CALLBACK.info("onAdOpened() adInfo = " + y0.this.a(this.f10803a));
            }
        }
    }

    private y0() {
    }

    public static y0 a() {
        return f10746e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str) {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.CALLBACK, str, 1);
    }

    public void a(IronSourceError ironSourceError) {
        if (this.f10749d != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new u(ironSourceError));
            return;
        }
        RewardedVideoListener rewardedVideoListener = this.f10747b;
        if (rewardedVideoListener != null && (rewardedVideoListener instanceof RewardedVideoManualListener)) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new v(ironSourceError));
        }
        LevelPlayRewardedVideoBaseListener levelPlayRewardedVideoBaseListener = this.f10748c;
        if (levelPlayRewardedVideoBaseListener == null || !(levelPlayRewardedVideoBaseListener instanceof LevelPlayRewardedVideoManualListener)) {
            return;
        }
        IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new w(ironSourceError));
    }

    public void a(IronSourceError ironSourceError, AdInfo adInfo) {
        if (this.f10749d != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new m(ironSourceError, adInfo));
            return;
        }
        if (this.f10747b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new n(ironSourceError));
        }
        if (this.f10748c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new o(ironSourceError, adInfo));
        }
    }

    public void a(Placement placement, AdInfo adInfo) {
        if (this.f10749d != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new p(placement, adInfo));
            return;
        }
        if (this.f10747b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new q(placement));
        }
        if (this.f10748c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new r(placement, adInfo));
        }
    }

    public void a(LevelPlayRewardedVideoBaseListener levelPlayRewardedVideoBaseListener) {
        this.f10748c = levelPlayRewardedVideoBaseListener;
    }

    public void a(RewardedVideoListener rewardedVideoListener) {
        this.f10747b = rewardedVideoListener;
    }

    public void a(boolean z2, AdInfo adInfo) {
        if (this.f10749d != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new d(z2, adInfo));
            return;
        }
        if (this.f10747b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new e(z2));
        }
        LevelPlayRewardedVideoBaseListener levelPlayRewardedVideoBaseListener = this.f10748c;
        if (levelPlayRewardedVideoBaseListener == null || !(levelPlayRewardedVideoBaseListener instanceof LevelPlayRewardedVideoListener)) {
            return;
        }
        IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new f(z2, adInfo));
    }

    public void b() {
        if (this.f10749d == null && this.f10747b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new h());
        }
    }

    public void b(AdInfo adInfo) {
        if (this.f10749d != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new a(adInfo));
            return;
        }
        if (this.f10747b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new b());
        }
        if (this.f10748c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new c(adInfo));
        }
    }

    public void b(Placement placement, AdInfo adInfo) {
        if (this.f10749d != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new i(placement, adInfo));
            return;
        }
        if (this.f10747b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new j(placement));
        }
        if (this.f10748c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new l(placement, adInfo));
        }
    }

    public void b(LevelPlayRewardedVideoBaseListener levelPlayRewardedVideoBaseListener) {
        this.f10749d = levelPlayRewardedVideoBaseListener;
    }

    public void c() {
        if (this.f10749d == null && this.f10747b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new g());
        }
    }

    public void c(AdInfo adInfo) {
        if (this.f10749d != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new x(adInfo));
            return;
        }
        if (this.f10747b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new y());
        }
        if (this.f10748c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new z(adInfo));
        }
    }

    public void d(AdInfo adInfo) {
        if (this.f10749d != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new k(adInfo));
            return;
        }
        RewardedVideoListener rewardedVideoListener = this.f10747b;
        if (rewardedVideoListener != null && (rewardedVideoListener instanceof RewardedVideoManualListener)) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new s());
        }
        LevelPlayRewardedVideoBaseListener levelPlayRewardedVideoBaseListener = this.f10748c;
        if (levelPlayRewardedVideoBaseListener == null || !(levelPlayRewardedVideoBaseListener instanceof LevelPlayRewardedVideoManualListener)) {
            return;
        }
        IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new t(adInfo));
    }
}
