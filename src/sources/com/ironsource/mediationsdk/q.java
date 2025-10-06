package com.ironsource.mediationsdk;

import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.sdk.BannerListener;
import com.ironsource.mediationsdk.sdk.LevelPlayBannerListener;

/* loaded from: classes3.dex */
public class q extends com.ironsource.mediationsdk.sdk.a {

    /* renamed from: e, reason: collision with root package name */
    private static final q f10280e = new q();

    /* renamed from: b, reason: collision with root package name */
    private BannerListener f10281b = null;

    /* renamed from: c, reason: collision with root package name */
    private LevelPlayBannerListener f10282c = null;

    /* renamed from: d, reason: collision with root package name */
    private LevelPlayBannerListener f10283d = null;

    class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ AdInfo f10284a;

        a(AdInfo adInfo) {
            this.f10284a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (q.this.f10283d != null) {
                q.this.f10283d.onAdScreenDismissed(q.this.a(this.f10284a));
                IronLog.CALLBACK.info("onAdScreenDismissed() adInfo = " + q.this.a(this.f10284a));
            }
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (q.this.f10281b != null) {
                q.this.f10281b.onBannerAdScreenDismissed();
                IronLog.CALLBACK.info("onBannerAdScreenDismissed()");
            }
        }
    }

    class c implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ AdInfo f10287a;

        c(AdInfo adInfo) {
            this.f10287a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (q.this.f10282c != null) {
                q.this.f10282c.onAdScreenDismissed(q.this.a(this.f10287a));
                IronLog.CALLBACK.info("onAdScreenDismissed() adInfo = " + q.this.a(this.f10287a));
            }
        }
    }

    class d implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ AdInfo f10289a;

        d(AdInfo adInfo) {
            this.f10289a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (q.this.f10283d != null) {
                q.this.f10283d.onAdLeftApplication(q.this.a(this.f10289a));
                IronLog.CALLBACK.info("onAdLeftApplication() adInfo = " + q.this.a(this.f10289a));
            }
        }
    }

    class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (q.this.f10281b != null) {
                q.this.f10281b.onBannerAdLeftApplication();
                IronLog.CALLBACK.info("onBannerAdLeftApplication()");
            }
        }
    }

    class f implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ AdInfo f10292a;

        f(AdInfo adInfo) {
            this.f10292a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (q.this.f10282c != null) {
                q.this.f10282c.onAdLeftApplication(q.this.a(this.f10292a));
                IronLog.CALLBACK.info("onAdLeftApplication() adInfo = " + q.this.a(this.f10292a));
            }
        }
    }

    class g implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ AdInfo f10294a;

        g(AdInfo adInfo) {
            this.f10294a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (q.this.f10283d != null) {
                q.this.f10283d.onAdClicked(q.this.a(this.f10294a));
                IronLog.CALLBACK.info("onAdClicked() adInfo = " + q.this.a(this.f10294a));
            }
        }
    }

    class h implements Runnable {
        h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (q.this.f10281b != null) {
                q.this.f10281b.onBannerAdClicked();
                IronLog.CALLBACK.info("onBannerAdClicked()");
            }
        }
    }

    class i implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ AdInfo f10297a;

        i(AdInfo adInfo) {
            this.f10297a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (q.this.f10282c != null) {
                q.this.f10282c.onAdClicked(q.this.a(this.f10297a));
                IronLog.CALLBACK.info("onAdClicked() adInfo = " + q.this.a(this.f10297a));
            }
        }
    }

    class j implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ AdInfo f10299a;

        j(AdInfo adInfo) {
            this.f10299a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (q.this.f10283d != null) {
                q.this.f10283d.onAdLoaded(q.this.a(this.f10299a));
                IronLog.CALLBACK.info("onAdLoaded() adInfo = " + q.this.a(this.f10299a));
            }
        }
    }

    class k implements Runnable {
        k() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (q.this.f10281b != null) {
                q.this.f10281b.onBannerAdLoaded();
                IronLog.CALLBACK.info("onBannerAdLoaded()");
            }
        }
    }

    class l implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ AdInfo f10302a;

        l(AdInfo adInfo) {
            this.f10302a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (q.this.f10282c != null) {
                q.this.f10282c.onAdLoaded(q.this.a(this.f10302a));
                IronLog.CALLBACK.info("onAdLoaded() adInfo = " + q.this.a(this.f10302a));
            }
        }
    }

    class m implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ IronSourceError f10304a;

        m(IronSourceError ironSourceError) {
            this.f10304a = ironSourceError;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (q.this.f10283d != null) {
                q.this.f10283d.onAdLoadFailed(this.f10304a);
                IronLog.CALLBACK.info("onAdLoadFailed() error = " + this.f10304a.getErrorMessage());
            }
        }
    }

    class n implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ IronSourceError f10306a;

        n(IronSourceError ironSourceError) {
            this.f10306a = ironSourceError;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (q.this.f10281b != null) {
                q.this.f10281b.onBannerAdLoadFailed(this.f10306a);
                IronLog.CALLBACK.info("onBannerAdLoadFailed() error = " + this.f10306a.getErrorMessage());
            }
        }
    }

    class o implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ IronSourceError f10308a;

        o(IronSourceError ironSourceError) {
            this.f10308a = ironSourceError;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (q.this.f10282c != null) {
                q.this.f10282c.onAdLoadFailed(this.f10308a);
                IronLog.CALLBACK.info("onAdLoadFailed() error = " + this.f10308a.getErrorMessage());
            }
        }
    }

    class p implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ AdInfo f10310a;

        p(AdInfo adInfo) {
            this.f10310a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (q.this.f10283d != null) {
                q.this.f10283d.onAdScreenPresented(q.this.a(this.f10310a));
                IronLog.CALLBACK.info("onAdScreenPresented() adInfo = " + q.this.a(this.f10310a));
            }
        }
    }

    /* renamed from: com.ironsource.mediationsdk.q$q, reason: collision with other inner class name */
    class RunnableC0233q implements Runnable {
        RunnableC0233q() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (q.this.f10281b != null) {
                q.this.f10281b.onBannerAdScreenPresented();
                IronLog.CALLBACK.info("onBannerAdScreenPresented()");
            }
        }
    }

    class r implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ AdInfo f10313a;

        r(AdInfo adInfo) {
            this.f10313a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (q.this.f10282c != null) {
                q.this.f10282c.onAdScreenPresented(q.this.a(this.f10313a));
                IronLog.CALLBACK.info("onAdScreenPresented() adInfo = " + q.this.a(this.f10313a));
            }
        }
    }

    private q() {
    }

    public static q a() {
        return f10280e;
    }

    public void a(AdInfo adInfo, boolean z) {
        if (this.f10283d != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new j(adInfo));
            return;
        }
        if (this.f10281b != null && !z) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new k());
        }
        if (this.f10282c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new l(adInfo));
        }
    }

    public void a(IronSourceError ironSourceError, boolean z) {
        if (this.f10283d != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new m(ironSourceError));
            return;
        }
        if (this.f10281b != null && !z) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new n(ironSourceError));
        }
        if (this.f10282c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new o(ironSourceError));
        }
    }

    public void a(BannerListener bannerListener) {
        this.f10281b = bannerListener;
    }

    public void a(LevelPlayBannerListener levelPlayBannerListener) {
        this.f10282c = levelPlayBannerListener;
    }

    public LevelPlayBannerListener b() {
        return this.f10282c;
    }

    public void b(AdInfo adInfo) {
        if (this.f10283d != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new g(adInfo));
            return;
        }
        if (this.f10281b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new h());
        }
        if (this.f10282c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new i(adInfo));
        }
    }

    public void b(LevelPlayBannerListener levelPlayBannerListener) {
        this.f10283d = levelPlayBannerListener;
    }

    public BannerListener c() {
        return this.f10281b;
    }

    public void c(AdInfo adInfo) {
        if (this.f10283d != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new d(adInfo));
            return;
        }
        if (this.f10281b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new e());
        }
        if (this.f10282c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new f(adInfo));
        }
    }

    public void d(AdInfo adInfo) {
        if (this.f10283d != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new a(adInfo));
            return;
        }
        if (this.f10281b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new b());
        }
        if (this.f10282c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new c(adInfo));
        }
    }

    public void e(AdInfo adInfo) {
        if (this.f10283d != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new p(adInfo));
            return;
        }
        if (this.f10281b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new RunnableC0233q());
        }
        if (this.f10282c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new r(adInfo));
        }
    }
}
