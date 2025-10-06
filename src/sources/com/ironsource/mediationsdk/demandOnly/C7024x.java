package com.ironsource.mediationsdk.demandOnly;

import com.ironsource.mediationsdk.demandOnly.InterfaceC7021u;
import com.ironsource.mediationsdk.logger.IronSourceError;

/* renamed from: com.ironsource.mediationsdk.demandOnly.x */
/* loaded from: classes3.dex */
public class C7024x extends InterfaceC7021u.a<ISDemandOnlyRewardedVideoListener> implements ISDemandOnlyRewardedVideoListener {

    /* renamed from: com.ironsource.mediationsdk.demandOnly.x$a */
    class a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f15631a;

        /* renamed from: b */
        final /* synthetic */ ISDemandOnlyRewardedVideoListener f15632b;

        a(String str, ISDemandOnlyRewardedVideoListener iSDemandOnlyRewardedVideoListener) {
            this.f15631a = str;
            this.f15632b = iSDemandOnlyRewardedVideoListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            C7024x.this.m21381a(this.f15631a, "onRewardedVideoAdLoadSuccess()");
            this.f15632b.onRewardedVideoAdLoadSuccess(this.f15631a);
        }
    }

    /* renamed from: com.ironsource.mediationsdk.demandOnly.x$b */
    class b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f15634a;

        /* renamed from: b */
        final /* synthetic */ IronSourceError f15635b;

        /* renamed from: c */
        final /* synthetic */ ISDemandOnlyRewardedVideoListener f15636c;

        b(String str, IronSourceError ironSourceError, ISDemandOnlyRewardedVideoListener iSDemandOnlyRewardedVideoListener) {
            this.f15634a = str;
            this.f15635b = ironSourceError;
            this.f15636c = iSDemandOnlyRewardedVideoListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            C7024x.this.m21381a(this.f15634a, "onRewardedVideoAdLoadFailed() error = " + this.f15635b.getErrorMessage());
            this.f15636c.onRewardedVideoAdLoadFailed(this.f15634a, this.f15635b);
        }
    }

    /* renamed from: com.ironsource.mediationsdk.demandOnly.x$c */
    class c implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f15638a;

        /* renamed from: b */
        final /* synthetic */ ISDemandOnlyRewardedVideoListener f15639b;

        c(String str, ISDemandOnlyRewardedVideoListener iSDemandOnlyRewardedVideoListener) {
            this.f15638a = str;
            this.f15639b = iSDemandOnlyRewardedVideoListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            C7024x.this.m21381a(this.f15638a, "onRewardedVideoAdOpened()");
            this.f15639b.onRewardedVideoAdOpened(this.f15638a);
        }
    }

    /* renamed from: com.ironsource.mediationsdk.demandOnly.x$d */
    class d implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f15641a;

        /* renamed from: b */
        final /* synthetic */ IronSourceError f15642b;

        /* renamed from: c */
        final /* synthetic */ ISDemandOnlyRewardedVideoListener f15643c;

        d(String str, IronSourceError ironSourceError, ISDemandOnlyRewardedVideoListener iSDemandOnlyRewardedVideoListener) {
            this.f15641a = str;
            this.f15642b = ironSourceError;
            this.f15643c = iSDemandOnlyRewardedVideoListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            C7024x.this.m21381a(this.f15641a, "onRewardedVideoAdShowFailed() error = " + this.f15642b.getErrorMessage());
            this.f15643c.onRewardedVideoAdShowFailed(this.f15641a, this.f15642b);
        }
    }

    /* renamed from: com.ironsource.mediationsdk.demandOnly.x$e */
    class e implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f15645a;

        /* renamed from: b */
        final /* synthetic */ ISDemandOnlyRewardedVideoListener f15646b;

        e(String str, ISDemandOnlyRewardedVideoListener iSDemandOnlyRewardedVideoListener) {
            this.f15645a = str;
            this.f15646b = iSDemandOnlyRewardedVideoListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            C7024x.this.m21381a(this.f15645a, "onRewardedVideoAdClicked()");
            this.f15646b.onRewardedVideoAdClicked(this.f15645a);
        }
    }

    /* renamed from: com.ironsource.mediationsdk.demandOnly.x$f */
    class f implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f15648a;

        /* renamed from: b */
        final /* synthetic */ ISDemandOnlyRewardedVideoListener f15649b;

        f(String str, ISDemandOnlyRewardedVideoListener iSDemandOnlyRewardedVideoListener) {
            this.f15648a = str;
            this.f15649b = iSDemandOnlyRewardedVideoListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            C7024x.this.m21381a(this.f15648a, "onRewardedVideoAdRewarded()");
            this.f15649b.onRewardedVideoAdRewarded(this.f15648a);
        }
    }

    /* renamed from: com.ironsource.mediationsdk.demandOnly.x$g */
    class g implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f15651a;

        /* renamed from: b */
        final /* synthetic */ ISDemandOnlyRewardedVideoListener f15652b;

        g(String str, ISDemandOnlyRewardedVideoListener iSDemandOnlyRewardedVideoListener) {
            this.f15651a = str;
            this.f15652b = iSDemandOnlyRewardedVideoListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            C7024x.this.m21381a(this.f15651a, "onRewardedVideoAdClosed()");
            this.f15652b.onRewardedVideoAdClosed(this.f15651a);
        }
    }

    C7024x() {
    }

    C7024x(ISDemandOnlyRewardedVideoListener iSDemandOnlyRewardedVideoListener) {
        m21379a(iSDemandOnlyRewardedVideoListener);
    }

    @Override // com.ironsource.mediationsdk.demandOnly.ISDemandOnlyRewardedVideoListener
    public void onRewardedVideoAdClicked(String str) {
        ISDemandOnlyRewardedVideoListener m21378a = m21378a();
        m21380a(new e(str, m21378a), m21378a != null);
    }

    @Override // com.ironsource.mediationsdk.demandOnly.ISDemandOnlyRewardedVideoListener
    public void onRewardedVideoAdClosed(String str) {
        ISDemandOnlyRewardedVideoListener m21378a = m21378a();
        m21380a(new g(str, m21378a), m21378a != null);
    }

    @Override // com.ironsource.mediationsdk.demandOnly.ISDemandOnlyRewardedVideoListener
    public void onRewardedVideoAdLoadFailed(String str, IronSourceError ironSourceError) {
        ISDemandOnlyRewardedVideoListener m21378a = m21378a();
        m21380a(new b(str, ironSourceError, m21378a), m21378a != null);
    }

    @Override // com.ironsource.mediationsdk.demandOnly.ISDemandOnlyRewardedVideoListener
    public void onRewardedVideoAdLoadSuccess(String str) {
        ISDemandOnlyRewardedVideoListener m21378a = m21378a();
        m21380a(new a(str, m21378a), m21378a != null);
    }

    @Override // com.ironsource.mediationsdk.demandOnly.ISDemandOnlyRewardedVideoListener
    public void onRewardedVideoAdOpened(String str) {
        ISDemandOnlyRewardedVideoListener m21378a = m21378a();
        m21380a(new c(str, m21378a), m21378a != null);
    }

    @Override // com.ironsource.mediationsdk.demandOnly.ISDemandOnlyRewardedVideoListener
    public void onRewardedVideoAdRewarded(String str) {
        ISDemandOnlyRewardedVideoListener m21378a = m21378a();
        m21380a(new f(str, m21378a), m21378a != null);
    }

    @Override // com.ironsource.mediationsdk.demandOnly.ISDemandOnlyRewardedVideoListener
    public void onRewardedVideoAdShowFailed(String str, IronSourceError ironSourceError) {
        ISDemandOnlyRewardedVideoListener m21378a = m21378a();
        m21380a(new d(str, ironSourceError, m21378a), m21378a != null);
    }
}
