package com.ironsource.mediationsdk;

import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import com.ironsource.mediationsdk.sdk.C7106a;
import com.ironsource.mediationsdk.sdk.InterstitialListener;
import com.ironsource.mediationsdk.sdk.LevelPlayInterstitialListener;

/* renamed from: com.ironsource.mediationsdk.b0 */
/* loaded from: classes3.dex */
public class C6986b0 extends C7106a {

    /* renamed from: e */
    private static final C6986b0 f15313e = new C6986b0();

    /* renamed from: b */
    private InterstitialListener f15314b = null;

    /* renamed from: c */
    private LevelPlayInterstitialListener f15315c;

    /* renamed from: d */
    private LevelPlayInterstitialListener f15316d;

    /* renamed from: com.ironsource.mediationsdk.b0$a */
    class a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ AdInfo f15317a;

        a(AdInfo adInfo) {
            this.f15317a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C6986b0.this.f15316d != null) {
                C6986b0.this.f15316d.onAdClosed(C6986b0.this.m22344a(this.f15317a));
                IronLog.CALLBACK.info("onAdClosed() adInfo = " + C6986b0.this.m22344a(this.f15317a));
            }
        }
    }

    /* renamed from: com.ironsource.mediationsdk.b0$b */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C6986b0.this.f15314b != null) {
                C6986b0.this.f15314b.onInterstitialAdClosed();
                C6986b0.this.m21140a("onInterstitialAdClosed()");
            }
        }
    }

    /* renamed from: com.ironsource.mediationsdk.b0$c */
    class c implements Runnable {

        /* renamed from: a */
        final /* synthetic */ AdInfo f15320a;

        c(AdInfo adInfo) {
            this.f15320a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C6986b0.this.f15315c != null) {
                C6986b0.this.f15315c.onAdClosed(C6986b0.this.m22344a(this.f15320a));
                IronLog.CALLBACK.info("onAdClosed() adInfo = " + C6986b0.this.m22344a(this.f15320a));
            }
        }
    }

    /* renamed from: com.ironsource.mediationsdk.b0$d */
    class d implements Runnable {

        /* renamed from: a */
        final /* synthetic */ AdInfo f15322a;

        d(AdInfo adInfo) {
            this.f15322a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C6986b0.this.f15316d != null) {
                C6986b0.this.f15316d.onAdShowSucceeded(C6986b0.this.m22344a(this.f15322a));
                IronLog.CALLBACK.info("onAdShowSucceeded() adInfo = " + C6986b0.this.m22344a(this.f15322a));
            }
        }
    }

    /* renamed from: com.ironsource.mediationsdk.b0$e */
    class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C6986b0.this.f15314b != null) {
                C6986b0.this.f15314b.onInterstitialAdShowSucceeded();
                C6986b0.this.m21140a("onInterstitialAdShowSucceeded()");
            }
        }
    }

    /* renamed from: com.ironsource.mediationsdk.b0$f */
    class f implements Runnable {

        /* renamed from: a */
        final /* synthetic */ AdInfo f15325a;

        f(AdInfo adInfo) {
            this.f15325a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C6986b0.this.f15315c != null) {
                C6986b0.this.f15315c.onAdShowSucceeded(C6986b0.this.m22344a(this.f15325a));
                IronLog.CALLBACK.info("onAdShowSucceeded() adInfo = " + C6986b0.this.m22344a(this.f15325a));
            }
        }
    }

    /* renamed from: com.ironsource.mediationsdk.b0$g */
    class g implements Runnable {

        /* renamed from: a */
        final /* synthetic */ IronSourceError f15327a;

        /* renamed from: b */
        final /* synthetic */ AdInfo f15328b;

        g(IronSourceError ironSourceError, AdInfo adInfo) {
            this.f15327a = ironSourceError;
            this.f15328b = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C6986b0.this.f15316d != null) {
                C6986b0.this.f15316d.onAdShowFailed(this.f15327a, C6986b0.this.m22344a(this.f15328b));
                IronLog.CALLBACK.info("onAdShowFailed() adInfo = " + C6986b0.this.m22344a(this.f15328b) + ", error = " + this.f15327a.getErrorMessage());
            }
        }
    }

    /* renamed from: com.ironsource.mediationsdk.b0$h */
    class h implements Runnable {

        /* renamed from: a */
        final /* synthetic */ IronSourceError f15330a;

        h(IronSourceError ironSourceError) {
            this.f15330a = ironSourceError;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C6986b0.this.f15314b != null) {
                C6986b0.this.f15314b.onInterstitialAdShowFailed(this.f15330a);
                C6986b0.this.m21140a("onInterstitialAdShowFailed() error=" + this.f15330a.getErrorMessage());
            }
        }
    }

    /* renamed from: com.ironsource.mediationsdk.b0$i */
    class i implements Runnable {

        /* renamed from: a */
        final /* synthetic */ IronSourceError f15332a;

        /* renamed from: b */
        final /* synthetic */ AdInfo f15333b;

        i(IronSourceError ironSourceError, AdInfo adInfo) {
            this.f15332a = ironSourceError;
            this.f15333b = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C6986b0.this.f15315c != null) {
                C6986b0.this.f15315c.onAdShowFailed(this.f15332a, C6986b0.this.m22344a(this.f15333b));
                IronLog.CALLBACK.info("onAdShowFailed() adInfo = " + C6986b0.this.m22344a(this.f15333b) + ", error = " + this.f15332a.getErrorMessage());
            }
        }
    }

    /* renamed from: com.ironsource.mediationsdk.b0$j */
    class j implements Runnable {

        /* renamed from: a */
        final /* synthetic */ AdInfo f15335a;

        j(AdInfo adInfo) {
            this.f15335a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C6986b0.this.f15316d != null) {
                C6986b0.this.f15316d.onAdClicked(C6986b0.this.m22344a(this.f15335a));
                IronLog.CALLBACK.info("onAdClicked() adInfo = " + C6986b0.this.m22344a(this.f15335a));
            }
        }
    }

    /* renamed from: com.ironsource.mediationsdk.b0$k */
    class k implements Runnable {

        /* renamed from: a */
        final /* synthetic */ AdInfo f15337a;

        k(AdInfo adInfo) {
            this.f15337a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C6986b0.this.f15316d != null) {
                C6986b0.this.f15316d.onAdReady(C6986b0.this.m22344a(this.f15337a));
                IronLog.CALLBACK.info("onAdReady() adInfo = " + C6986b0.this.m22344a(this.f15337a));
            }
        }
    }

    /* renamed from: com.ironsource.mediationsdk.b0$l */
    class l implements Runnable {
        l() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C6986b0.this.f15314b != null) {
                C6986b0.this.f15314b.onInterstitialAdClicked();
                C6986b0.this.m21140a("onInterstitialAdClicked()");
            }
        }
    }

    /* renamed from: com.ironsource.mediationsdk.b0$m */
    class m implements Runnable {

        /* renamed from: a */
        final /* synthetic */ AdInfo f15340a;

        m(AdInfo adInfo) {
            this.f15340a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C6986b0.this.f15315c != null) {
                C6986b0.this.f15315c.onAdClicked(C6986b0.this.m22344a(this.f15340a));
                IronLog.CALLBACK.info("onAdClicked() adInfo = " + C6986b0.this.m22344a(this.f15340a));
            }
        }
    }

    /* renamed from: com.ironsource.mediationsdk.b0$n */
    class n implements Runnable {
        n() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C6986b0.this.f15314b != null) {
                C6986b0.this.f15314b.onInterstitialAdReady();
                C6986b0.this.m21140a("onInterstitialAdReady()");
            }
        }
    }

    /* renamed from: com.ironsource.mediationsdk.b0$o */
    class o implements Runnable {

        /* renamed from: a */
        final /* synthetic */ AdInfo f15343a;

        o(AdInfo adInfo) {
            this.f15343a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C6986b0.this.f15315c != null) {
                C6986b0.this.f15315c.onAdReady(C6986b0.this.m22344a(this.f15343a));
                IronLog.CALLBACK.info("onAdReady() adInfo = " + C6986b0.this.m22344a(this.f15343a));
            }
        }
    }

    /* renamed from: com.ironsource.mediationsdk.b0$p */
    class p implements Runnable {

        /* renamed from: a */
        final /* synthetic */ IronSourceError f15345a;

        p(IronSourceError ironSourceError) {
            this.f15345a = ironSourceError;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C6986b0.this.f15316d != null) {
                C6986b0.this.f15316d.onAdLoadFailed(this.f15345a);
                IronLog.CALLBACK.info("onAdLoadFailed() error = " + this.f15345a.getErrorMessage());
            }
        }
    }

    /* renamed from: com.ironsource.mediationsdk.b0$q */
    class q implements Runnable {

        /* renamed from: a */
        final /* synthetic */ IronSourceError f15347a;

        q(IronSourceError ironSourceError) {
            this.f15347a = ironSourceError;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C6986b0.this.f15314b != null) {
                C6986b0.this.f15314b.onInterstitialAdLoadFailed(this.f15347a);
                C6986b0.this.m21140a("onInterstitialAdLoadFailed() error=" + this.f15347a.getErrorMessage());
            }
        }
    }

    /* renamed from: com.ironsource.mediationsdk.b0$r */
    class r implements Runnable {

        /* renamed from: a */
        final /* synthetic */ IronSourceError f15349a;

        r(IronSourceError ironSourceError) {
            this.f15349a = ironSourceError;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C6986b0.this.f15315c != null) {
                C6986b0.this.f15315c.onAdLoadFailed(this.f15349a);
                IronLog.CALLBACK.info("onAdLoadFailed() error = " + this.f15349a.getErrorMessage());
            }
        }
    }

    /* renamed from: com.ironsource.mediationsdk.b0$s */
    class s implements Runnable {

        /* renamed from: a */
        final /* synthetic */ AdInfo f15351a;

        s(AdInfo adInfo) {
            this.f15351a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C6986b0.this.f15316d != null) {
                C6986b0.this.f15316d.onAdOpened(C6986b0.this.m22344a(this.f15351a));
                IronLog.CALLBACK.info("onAdOpened() adInfo = " + C6986b0.this.m22344a(this.f15351a));
            }
        }
    }

    /* renamed from: com.ironsource.mediationsdk.b0$t */
    class t implements Runnable {
        t() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C6986b0.this.f15314b != null) {
                C6986b0.this.f15314b.onInterstitialAdOpened();
                C6986b0.this.m21140a("onInterstitialAdOpened()");
            }
        }
    }

    /* renamed from: com.ironsource.mediationsdk.b0$u */
    class u implements Runnable {

        /* renamed from: a */
        final /* synthetic */ AdInfo f15354a;

        u(AdInfo adInfo) {
            this.f15354a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C6986b0.this.f15315c != null) {
                C6986b0.this.f15315c.onAdOpened(C6986b0.this.m22344a(this.f15354a));
                IronLog.CALLBACK.info("onAdOpened() adInfo = " + C6986b0.this.m22344a(this.f15354a));
            }
        }
    }

    private C6986b0() {
    }

    /* renamed from: a */
    public static synchronized C6986b0 m21137a() {
        C6986b0 c6986b0;
        synchronized (C6986b0.class) {
            c6986b0 = f15313e;
        }
        return c6986b0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m21140a(String str) {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.CALLBACK, str, 1);
    }

    /* renamed from: a */
    public void m21166a(IronSourceError ironSourceError) {
        if (this.f15316d != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new p(ironSourceError));
            return;
        }
        if (this.f15314b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new q(ironSourceError));
        }
        if (this.f15315c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new r(ironSourceError));
        }
    }

    /* renamed from: a */
    public void m21167a(IronSourceError ironSourceError, AdInfo adInfo) {
        if (this.f15316d != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new g(ironSourceError, adInfo));
            return;
        }
        if (this.f15314b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new h(ironSourceError));
        }
        if (this.f15315c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new i(ironSourceError, adInfo));
        }
    }

    /* renamed from: a */
    public synchronized void m21168a(InterstitialListener interstitialListener) {
        this.f15314b = interstitialListener;
    }

    /* renamed from: a */
    public synchronized void m21169a(LevelPlayInterstitialListener levelPlayInterstitialListener) {
        this.f15315c = levelPlayInterstitialListener;
    }

    /* renamed from: b */
    public synchronized InterstitialListener m21170b() {
        return this.f15314b;
    }

    /* renamed from: b */
    public void m21171b(AdInfo adInfo) {
        if (this.f15316d != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new j(adInfo));
            return;
        }
        if (this.f15314b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new l());
        }
        if (this.f15315c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new m(adInfo));
        }
    }

    /* renamed from: b */
    public synchronized void m21172b(LevelPlayInterstitialListener levelPlayInterstitialListener) {
        this.f15316d = levelPlayInterstitialListener;
    }

    /* renamed from: c */
    public void m21173c(AdInfo adInfo) {
        if (this.f15316d != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new a(adInfo));
            return;
        }
        if (this.f15314b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new b());
        }
        if (this.f15315c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new c(adInfo));
        }
    }

    /* renamed from: d */
    public void m21174d(AdInfo adInfo) {
        if (this.f15316d != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new s(adInfo));
            return;
        }
        if (this.f15314b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new t());
        }
        if (this.f15315c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new u(adInfo));
        }
    }

    /* renamed from: e */
    public void m21175e(AdInfo adInfo) {
        if (this.f15316d != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new k(adInfo));
            return;
        }
        if (this.f15314b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new n());
        }
        if (this.f15315c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new o(adInfo));
        }
    }

    /* renamed from: f */
    public void m21176f(AdInfo adInfo) {
        if (this.f15316d != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new d(adInfo));
            return;
        }
        if (this.f15314b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new e());
        }
        if (this.f15315c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new f(adInfo));
        }
    }
}
