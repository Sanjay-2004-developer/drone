package com.ironsource.mediationsdk;

import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.sdk.BannerListener;
import com.ironsource.mediationsdk.sdk.C7106a;
import com.ironsource.mediationsdk.sdk.LevelPlayBannerListener;

/* renamed from: com.ironsource.mediationsdk.q */
/* loaded from: classes3.dex */
public class C7100q extends C7106a {

    /* renamed from: e */
    private static final C7100q f16412e = new C7100q();

    /* renamed from: b */
    private BannerListener f16413b = null;

    /* renamed from: c */
    private LevelPlayBannerListener f16414c = null;

    /* renamed from: d */
    private LevelPlayBannerListener f16415d = null;

    /* renamed from: com.ironsource.mediationsdk.q$a */
    class a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ AdInfo f16416a;

        a(AdInfo adInfo) {
            this.f16416a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C7100q.this.f16415d != null) {
                C7100q.this.f16415d.onAdScreenDismissed(C7100q.this.m22344a(this.f16416a));
                IronLog.CALLBACK.info("onAdScreenDismissed() adInfo = " + C7100q.this.m22344a(this.f16416a));
            }
        }
    }

    /* renamed from: com.ironsource.mediationsdk.q$b */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C7100q.this.f16413b != null) {
                C7100q.this.f16413b.onBannerAdScreenDismissed();
                IronLog.CALLBACK.info("onBannerAdScreenDismissed()");
            }
        }
    }

    /* renamed from: com.ironsource.mediationsdk.q$c */
    class c implements Runnable {

        /* renamed from: a */
        final /* synthetic */ AdInfo f16419a;

        c(AdInfo adInfo) {
            this.f16419a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C7100q.this.f16414c != null) {
                C7100q.this.f16414c.onAdScreenDismissed(C7100q.this.m22344a(this.f16419a));
                IronLog.CALLBACK.info("onAdScreenDismissed() adInfo = " + C7100q.this.m22344a(this.f16419a));
            }
        }
    }

    /* renamed from: com.ironsource.mediationsdk.q$d */
    class d implements Runnable {

        /* renamed from: a */
        final /* synthetic */ AdInfo f16421a;

        d(AdInfo adInfo) {
            this.f16421a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C7100q.this.f16415d != null) {
                C7100q.this.f16415d.onAdLeftApplication(C7100q.this.m22344a(this.f16421a));
                IronLog.CALLBACK.info("onAdLeftApplication() adInfo = " + C7100q.this.m22344a(this.f16421a));
            }
        }
    }

    /* renamed from: com.ironsource.mediationsdk.q$e */
    class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C7100q.this.f16413b != null) {
                C7100q.this.f16413b.onBannerAdLeftApplication();
                IronLog.CALLBACK.info("onBannerAdLeftApplication()");
            }
        }
    }

    /* renamed from: com.ironsource.mediationsdk.q$f */
    class f implements Runnable {

        /* renamed from: a */
        final /* synthetic */ AdInfo f16424a;

        f(AdInfo adInfo) {
            this.f16424a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C7100q.this.f16414c != null) {
                C7100q.this.f16414c.onAdLeftApplication(C7100q.this.m22344a(this.f16424a));
                IronLog.CALLBACK.info("onAdLeftApplication() adInfo = " + C7100q.this.m22344a(this.f16424a));
            }
        }
    }

    /* renamed from: com.ironsource.mediationsdk.q$g */
    class g implements Runnable {

        /* renamed from: a */
        final /* synthetic */ AdInfo f16426a;

        g(AdInfo adInfo) {
            this.f16426a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C7100q.this.f16415d != null) {
                C7100q.this.f16415d.onAdClicked(C7100q.this.m22344a(this.f16426a));
                IronLog.CALLBACK.info("onAdClicked() adInfo = " + C7100q.this.m22344a(this.f16426a));
            }
        }
    }

    /* renamed from: com.ironsource.mediationsdk.q$h */
    class h implements Runnable {
        h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C7100q.this.f16413b != null) {
                C7100q.this.f16413b.onBannerAdClicked();
                IronLog.CALLBACK.info("onBannerAdClicked()");
            }
        }
    }

    /* renamed from: com.ironsource.mediationsdk.q$i */
    class i implements Runnable {

        /* renamed from: a */
        final /* synthetic */ AdInfo f16429a;

        i(AdInfo adInfo) {
            this.f16429a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C7100q.this.f16414c != null) {
                C7100q.this.f16414c.onAdClicked(C7100q.this.m22344a(this.f16429a));
                IronLog.CALLBACK.info("onAdClicked() adInfo = " + C7100q.this.m22344a(this.f16429a));
            }
        }
    }

    /* renamed from: com.ironsource.mediationsdk.q$j */
    class j implements Runnable {

        /* renamed from: a */
        final /* synthetic */ AdInfo f16431a;

        j(AdInfo adInfo) {
            this.f16431a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C7100q.this.f16415d != null) {
                C7100q.this.f16415d.onAdLoaded(C7100q.this.m22344a(this.f16431a));
                IronLog.CALLBACK.info("onAdLoaded() adInfo = " + C7100q.this.m22344a(this.f16431a));
            }
        }
    }

    /* renamed from: com.ironsource.mediationsdk.q$k */
    class k implements Runnable {
        k() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C7100q.this.f16413b != null) {
                C7100q.this.f16413b.onBannerAdLoaded();
                IronLog.CALLBACK.info("onBannerAdLoaded()");
            }
        }
    }

    /* renamed from: com.ironsource.mediationsdk.q$l */
    class l implements Runnable {

        /* renamed from: a */
        final /* synthetic */ AdInfo f16434a;

        l(AdInfo adInfo) {
            this.f16434a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C7100q.this.f16414c != null) {
                C7100q.this.f16414c.onAdLoaded(C7100q.this.m22344a(this.f16434a));
                IronLog.CALLBACK.info("onAdLoaded() adInfo = " + C7100q.this.m22344a(this.f16434a));
            }
        }
    }

    /* renamed from: com.ironsource.mediationsdk.q$m */
    class m implements Runnable {

        /* renamed from: a */
        final /* synthetic */ IronSourceError f16436a;

        m(IronSourceError ironSourceError) {
            this.f16436a = ironSourceError;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C7100q.this.f16415d != null) {
                C7100q.this.f16415d.onAdLoadFailed(this.f16436a);
                IronLog.CALLBACK.info("onAdLoadFailed() error = " + this.f16436a.getErrorMessage());
            }
        }
    }

    /* renamed from: com.ironsource.mediationsdk.q$n */
    class n implements Runnable {

        /* renamed from: a */
        final /* synthetic */ IronSourceError f16438a;

        n(IronSourceError ironSourceError) {
            this.f16438a = ironSourceError;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C7100q.this.f16413b != null) {
                C7100q.this.f16413b.onBannerAdLoadFailed(this.f16438a);
                IronLog.CALLBACK.info("onBannerAdLoadFailed() error = " + this.f16438a.getErrorMessage());
            }
        }
    }

    /* renamed from: com.ironsource.mediationsdk.q$o */
    class o implements Runnable {

        /* renamed from: a */
        final /* synthetic */ IronSourceError f16440a;

        o(IronSourceError ironSourceError) {
            this.f16440a = ironSourceError;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C7100q.this.f16414c != null) {
                C7100q.this.f16414c.onAdLoadFailed(this.f16440a);
                IronLog.CALLBACK.info("onAdLoadFailed() error = " + this.f16440a.getErrorMessage());
            }
        }
    }

    /* renamed from: com.ironsource.mediationsdk.q$p */
    class p implements Runnable {

        /* renamed from: a */
        final /* synthetic */ AdInfo f16442a;

        p(AdInfo adInfo) {
            this.f16442a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C7100q.this.f16415d != null) {
                C7100q.this.f16415d.onAdScreenPresented(C7100q.this.m22344a(this.f16442a));
                IronLog.CALLBACK.info("onAdScreenPresented() adInfo = " + C7100q.this.m22344a(this.f16442a));
            }
        }
    }

    /* renamed from: com.ironsource.mediationsdk.q$q */
    class q implements Runnable {
        q() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C7100q.this.f16413b != null) {
                C7100q.this.f16413b.onBannerAdScreenPresented();
                IronLog.CALLBACK.info("onBannerAdScreenPresented()");
            }
        }
    }

    /* renamed from: com.ironsource.mediationsdk.q$r */
    class r implements Runnable {

        /* renamed from: a */
        final /* synthetic */ AdInfo f16445a;

        r(AdInfo adInfo) {
            this.f16445a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C7100q.this.f16414c != null) {
                C7100q.this.f16414c.onAdScreenPresented(C7100q.this.m22344a(this.f16445a));
                IronLog.CALLBACK.info("onAdScreenPresented() adInfo = " + C7100q.this.m22344a(this.f16445a));
            }
        }
    }

    private C7100q() {
    }

    /* renamed from: a */
    public static C7100q m22220a() {
        return f16412e;
    }

    /* renamed from: a */
    public void m22243a(AdInfo adInfo, boolean z) {
        if (this.f16415d != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new j(adInfo));
            return;
        }
        if (this.f16413b != null && !z) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new k());
        }
        if (this.f16414c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new l(adInfo));
        }
    }

    /* renamed from: a */
    public void m22244a(IronSourceError ironSourceError, boolean z) {
        if (this.f16415d != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new m(ironSourceError));
            return;
        }
        if (this.f16413b != null && !z) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new n(ironSourceError));
        }
        if (this.f16414c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new o(ironSourceError));
        }
    }

    /* renamed from: a */
    public void m22245a(BannerListener bannerListener) {
        this.f16413b = bannerListener;
    }

    /* renamed from: a */
    public void m22246a(LevelPlayBannerListener levelPlayBannerListener) {
        this.f16414c = levelPlayBannerListener;
    }

    /* renamed from: b */
    public LevelPlayBannerListener m22247b() {
        return this.f16414c;
    }

    /* renamed from: b */
    public void m22248b(AdInfo adInfo) {
        if (this.f16415d != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new g(adInfo));
            return;
        }
        if (this.f16413b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new h());
        }
        if (this.f16414c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new i(adInfo));
        }
    }

    /* renamed from: b */
    public void m22249b(LevelPlayBannerListener levelPlayBannerListener) {
        this.f16415d = levelPlayBannerListener;
    }

    /* renamed from: c */
    public BannerListener m22250c() {
        return this.f16413b;
    }

    /* renamed from: c */
    public void m22251c(AdInfo adInfo) {
        if (this.f16415d != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new d(adInfo));
            return;
        }
        if (this.f16413b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new e());
        }
        if (this.f16414c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new f(adInfo));
        }
    }

    /* renamed from: d */
    public void m22252d(AdInfo adInfo) {
        if (this.f16415d != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new a(adInfo));
            return;
        }
        if (this.f16413b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new b());
        }
        if (this.f16414c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new c(adInfo));
        }
    }

    /* renamed from: e */
    public void m22253e(AdInfo adInfo) {
        if (this.f16415d != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new p(adInfo));
            return;
        }
        if (this.f16413b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new q());
        }
        if (this.f16414c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new r(adInfo));
        }
    }
}
