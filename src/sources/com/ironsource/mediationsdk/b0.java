package com.ironsource.mediationsdk;

import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import com.ironsource.mediationsdk.sdk.InterstitialListener;
import com.ironsource.mediationsdk.sdk.LevelPlayInterstitialListener;

/* loaded from: classes3.dex */
public class b0 extends com.ironsource.mediationsdk.sdk.a {

    /* renamed from: e, reason: collision with root package name */
    private static final b0 f9350e = new b0();

    /* renamed from: b, reason: collision with root package name */
    private InterstitialListener f9351b = null;

    /* renamed from: c, reason: collision with root package name */
    private LevelPlayInterstitialListener f9352c;

    /* renamed from: d, reason: collision with root package name */
    private LevelPlayInterstitialListener f9353d;

    class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ AdInfo f9354a;

        a(AdInfo adInfo) {
            this.f9354a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (b0.this.f9353d != null) {
                b0.this.f9353d.onAdClosed(b0.this.a(this.f9354a));
                IronLog.CALLBACK.info("onAdClosed() adInfo = " + b0.this.a(this.f9354a));
            }
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (b0.this.f9351b != null) {
                b0.this.f9351b.onInterstitialAdClosed();
                b0.this.a("onInterstitialAdClosed()");
            }
        }
    }

    class c implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ AdInfo f9357a;

        c(AdInfo adInfo) {
            this.f9357a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (b0.this.f9352c != null) {
                b0.this.f9352c.onAdClosed(b0.this.a(this.f9357a));
                IronLog.CALLBACK.info("onAdClosed() adInfo = " + b0.this.a(this.f9357a));
            }
        }
    }

    class d implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ AdInfo f9359a;

        d(AdInfo adInfo) {
            this.f9359a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (b0.this.f9353d != null) {
                b0.this.f9353d.onAdShowSucceeded(b0.this.a(this.f9359a));
                IronLog.CALLBACK.info("onAdShowSucceeded() adInfo = " + b0.this.a(this.f9359a));
            }
        }
    }

    class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (b0.this.f9351b != null) {
                b0.this.f9351b.onInterstitialAdShowSucceeded();
                b0.this.a("onInterstitialAdShowSucceeded()");
            }
        }
    }

    class f implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ AdInfo f9362a;

        f(AdInfo adInfo) {
            this.f9362a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (b0.this.f9352c != null) {
                b0.this.f9352c.onAdShowSucceeded(b0.this.a(this.f9362a));
                IronLog.CALLBACK.info("onAdShowSucceeded() adInfo = " + b0.this.a(this.f9362a));
            }
        }
    }

    class g implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ IronSourceError f9364a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ AdInfo f9365b;

        g(IronSourceError ironSourceError, AdInfo adInfo) {
            this.f9364a = ironSourceError;
            this.f9365b = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (b0.this.f9353d != null) {
                b0.this.f9353d.onAdShowFailed(this.f9364a, b0.this.a(this.f9365b));
                IronLog.CALLBACK.info("onAdShowFailed() adInfo = " + b0.this.a(this.f9365b) + ", error = " + this.f9364a.getErrorMessage());
            }
        }
    }

    class h implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ IronSourceError f9367a;

        h(IronSourceError ironSourceError) {
            this.f9367a = ironSourceError;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (b0.this.f9351b != null) {
                b0.this.f9351b.onInterstitialAdShowFailed(this.f9367a);
                b0.this.a("onInterstitialAdShowFailed() error=" + this.f9367a.getErrorMessage());
            }
        }
    }

    class i implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ IronSourceError f9369a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ AdInfo f9370b;

        i(IronSourceError ironSourceError, AdInfo adInfo) {
            this.f9369a = ironSourceError;
            this.f9370b = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (b0.this.f9352c != null) {
                b0.this.f9352c.onAdShowFailed(this.f9369a, b0.this.a(this.f9370b));
                IronLog.CALLBACK.info("onAdShowFailed() adInfo = " + b0.this.a(this.f9370b) + ", error = " + this.f9369a.getErrorMessage());
            }
        }
    }

    class j implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ AdInfo f9372a;

        j(AdInfo adInfo) {
            this.f9372a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (b0.this.f9353d != null) {
                b0.this.f9353d.onAdClicked(b0.this.a(this.f9372a));
                IronLog.CALLBACK.info("onAdClicked() adInfo = " + b0.this.a(this.f9372a));
            }
        }
    }

    class k implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ AdInfo f9374a;

        k(AdInfo adInfo) {
            this.f9374a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (b0.this.f9353d != null) {
                b0.this.f9353d.onAdReady(b0.this.a(this.f9374a));
                IronLog.CALLBACK.info("onAdReady() adInfo = " + b0.this.a(this.f9374a));
            }
        }
    }

    class l implements Runnable {
        l() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (b0.this.f9351b != null) {
                b0.this.f9351b.onInterstitialAdClicked();
                b0.this.a("onInterstitialAdClicked()");
            }
        }
    }

    class m implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ AdInfo f9377a;

        m(AdInfo adInfo) {
            this.f9377a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (b0.this.f9352c != null) {
                b0.this.f9352c.onAdClicked(b0.this.a(this.f9377a));
                IronLog.CALLBACK.info("onAdClicked() adInfo = " + b0.this.a(this.f9377a));
            }
        }
    }

    class n implements Runnable {
        n() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (b0.this.f9351b != null) {
                b0.this.f9351b.onInterstitialAdReady();
                b0.this.a("onInterstitialAdReady()");
            }
        }
    }

    class o implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ AdInfo f9380a;

        o(AdInfo adInfo) {
            this.f9380a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (b0.this.f9352c != null) {
                b0.this.f9352c.onAdReady(b0.this.a(this.f9380a));
                IronLog.CALLBACK.info("onAdReady() adInfo = " + b0.this.a(this.f9380a));
            }
        }
    }

    class p implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ IronSourceError f9382a;

        p(IronSourceError ironSourceError) {
            this.f9382a = ironSourceError;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (b0.this.f9353d != null) {
                b0.this.f9353d.onAdLoadFailed(this.f9382a);
                IronLog.CALLBACK.info("onAdLoadFailed() error = " + this.f9382a.getErrorMessage());
            }
        }
    }

    class q implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ IronSourceError f9384a;

        q(IronSourceError ironSourceError) {
            this.f9384a = ironSourceError;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (b0.this.f9351b != null) {
                b0.this.f9351b.onInterstitialAdLoadFailed(this.f9384a);
                b0.this.a("onInterstitialAdLoadFailed() error=" + this.f9384a.getErrorMessage());
            }
        }
    }

    class r implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ IronSourceError f9386a;

        r(IronSourceError ironSourceError) {
            this.f9386a = ironSourceError;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (b0.this.f9352c != null) {
                b0.this.f9352c.onAdLoadFailed(this.f9386a);
                IronLog.CALLBACK.info("onAdLoadFailed() error = " + this.f9386a.getErrorMessage());
            }
        }
    }

    class s implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ AdInfo f9388a;

        s(AdInfo adInfo) {
            this.f9388a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (b0.this.f9353d != null) {
                b0.this.f9353d.onAdOpened(b0.this.a(this.f9388a));
                IronLog.CALLBACK.info("onAdOpened() adInfo = " + b0.this.a(this.f9388a));
            }
        }
    }

    class t implements Runnable {
        t() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (b0.this.f9351b != null) {
                b0.this.f9351b.onInterstitialAdOpened();
                b0.this.a("onInterstitialAdOpened()");
            }
        }
    }

    class u implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ AdInfo f9391a;

        u(AdInfo adInfo) {
            this.f9391a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (b0.this.f9352c != null) {
                b0.this.f9352c.onAdOpened(b0.this.a(this.f9391a));
                IronLog.CALLBACK.info("onAdOpened() adInfo = " + b0.this.a(this.f9391a));
            }
        }
    }

    private b0() {
    }

    public static synchronized b0 a() {
        b0 b0Var;
        synchronized (b0.class) {
            b0Var = f9350e;
        }
        return b0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str) {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.CALLBACK, str, 1);
    }

    public void a(IronSourceError ironSourceError) {
        if (this.f9353d != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new p(ironSourceError));
            return;
        }
        if (this.f9351b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new q(ironSourceError));
        }
        if (this.f9352c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new r(ironSourceError));
        }
    }

    public void a(IronSourceError ironSourceError, AdInfo adInfo) {
        if (this.f9353d != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new g(ironSourceError, adInfo));
            return;
        }
        if (this.f9351b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new h(ironSourceError));
        }
        if (this.f9352c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new i(ironSourceError, adInfo));
        }
    }

    public synchronized void a(InterstitialListener interstitialListener) {
        this.f9351b = interstitialListener;
    }

    public synchronized void a(LevelPlayInterstitialListener levelPlayInterstitialListener) {
        this.f9352c = levelPlayInterstitialListener;
    }

    public synchronized InterstitialListener b() {
        return this.f9351b;
    }

    public void b(AdInfo adInfo) {
        if (this.f9353d != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new j(adInfo));
            return;
        }
        if (this.f9351b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new l());
        }
        if (this.f9352c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new m(adInfo));
        }
    }

    public synchronized void b(LevelPlayInterstitialListener levelPlayInterstitialListener) {
        this.f9353d = levelPlayInterstitialListener;
    }

    public void c(AdInfo adInfo) {
        if (this.f9353d != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new a(adInfo));
            return;
        }
        if (this.f9351b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new b());
        }
        if (this.f9352c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new c(adInfo));
        }
    }

    public void d(AdInfo adInfo) {
        if (this.f9353d != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new s(adInfo));
            return;
        }
        if (this.f9351b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new t());
        }
        if (this.f9352c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new u(adInfo));
        }
    }

    public void e(AdInfo adInfo) {
        if (this.f9353d != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new k(adInfo));
            return;
        }
        if (this.f9351b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new n());
        }
        if (this.f9352c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new o(adInfo));
        }
    }

    public void f(AdInfo adInfo) {
        if (this.f9353d != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new d(adInfo));
            return;
        }
        if (this.f9351b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new e());
        }
        if (this.f9352c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new f(adInfo));
        }
    }
}
