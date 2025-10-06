package com.ironsource.mediationsdk.demandOnly;

import com.ironsource.mediationsdk.demandOnly.InterfaceC7021u;
import com.ironsource.mediationsdk.logger.IronSourceError;

/* renamed from: com.ironsource.mediationsdk.demandOnly.v */
/* loaded from: classes3.dex */
public class C7022v extends InterfaceC7021u.a<ISDemandOnlyInterstitialListener> implements ISDemandOnlyInterstitialListener {

    /* renamed from: com.ironsource.mediationsdk.demandOnly.v$a */
    class a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f15607a;

        /* renamed from: b */
        final /* synthetic */ ISDemandOnlyInterstitialListener f15608b;

        a(String str, ISDemandOnlyInterstitialListener iSDemandOnlyInterstitialListener) {
            this.f15607a = str;
            this.f15608b = iSDemandOnlyInterstitialListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            C7022v.this.m21381a(this.f15607a, "onInterstitialAdReady()");
            this.f15608b.onInterstitialAdReady(this.f15607a);
        }
    }

    /* renamed from: com.ironsource.mediationsdk.demandOnly.v$b */
    class b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f15610a;

        /* renamed from: b */
        final /* synthetic */ IronSourceError f15611b;

        /* renamed from: c */
        final /* synthetic */ ISDemandOnlyInterstitialListener f15612c;

        b(String str, IronSourceError ironSourceError, ISDemandOnlyInterstitialListener iSDemandOnlyInterstitialListener) {
            this.f15610a = str;
            this.f15611b = ironSourceError;
            this.f15612c = iSDemandOnlyInterstitialListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            C7022v.this.m21381a(this.f15610a, "onInterstitialAdLoadFailed() error = " + this.f15611b.getErrorMessage());
            this.f15612c.onInterstitialAdLoadFailed(this.f15610a, this.f15611b);
        }
    }

    /* renamed from: com.ironsource.mediationsdk.demandOnly.v$c */
    class c implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f15614a;

        /* renamed from: b */
        final /* synthetic */ ISDemandOnlyInterstitialListener f15615b;

        c(String str, ISDemandOnlyInterstitialListener iSDemandOnlyInterstitialListener) {
            this.f15614a = str;
            this.f15615b = iSDemandOnlyInterstitialListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            C7022v.this.m21381a(this.f15614a, "onInterstitialAdOpened()");
            this.f15615b.onInterstitialAdOpened(this.f15614a);
        }
    }

    /* renamed from: com.ironsource.mediationsdk.demandOnly.v$d */
    class d implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f15617a;

        /* renamed from: b */
        final /* synthetic */ IronSourceError f15618b;

        /* renamed from: c */
        final /* synthetic */ ISDemandOnlyInterstitialListener f15619c;

        d(String str, IronSourceError ironSourceError, ISDemandOnlyInterstitialListener iSDemandOnlyInterstitialListener) {
            this.f15617a = str;
            this.f15618b = ironSourceError;
            this.f15619c = iSDemandOnlyInterstitialListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            C7022v.this.m21381a(this.f15617a, "onInterstitialAdShowFailed() error = " + this.f15618b.getErrorMessage());
            this.f15619c.onInterstitialAdShowFailed(this.f15617a, this.f15618b);
        }
    }

    /* renamed from: com.ironsource.mediationsdk.demandOnly.v$e */
    class e implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f15621a;

        /* renamed from: b */
        final /* synthetic */ ISDemandOnlyInterstitialListener f15622b;

        e(String str, ISDemandOnlyInterstitialListener iSDemandOnlyInterstitialListener) {
            this.f15621a = str;
            this.f15622b = iSDemandOnlyInterstitialListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            C7022v.this.m21381a(this.f15621a, "onInterstitialAdClicked()");
            this.f15622b.onInterstitialAdClicked(this.f15621a);
        }
    }

    /* renamed from: com.ironsource.mediationsdk.demandOnly.v$f */
    class f implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f15624a;

        /* renamed from: b */
        final /* synthetic */ ISDemandOnlyInterstitialListener f15625b;

        f(String str, ISDemandOnlyInterstitialListener iSDemandOnlyInterstitialListener) {
            this.f15624a = str;
            this.f15625b = iSDemandOnlyInterstitialListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            C7022v.this.m21381a(this.f15624a, "onInterstitialAdClosed()");
            this.f15625b.onInterstitialAdClosed(this.f15624a);
        }
    }

    C7022v() {
    }

    C7022v(ISDemandOnlyInterstitialListener iSDemandOnlyInterstitialListener) {
        m21379a(iSDemandOnlyInterstitialListener);
    }

    @Override // com.ironsource.mediationsdk.demandOnly.ISDemandOnlyInterstitialListener
    public void onInterstitialAdClicked(String str) {
        ISDemandOnlyInterstitialListener m21378a = m21378a();
        m21380a(new e(str, m21378a), m21378a != null);
    }

    @Override // com.ironsource.mediationsdk.demandOnly.ISDemandOnlyInterstitialListener
    public void onInterstitialAdClosed(String str) {
        ISDemandOnlyInterstitialListener m21378a = m21378a();
        m21380a(new f(str, m21378a), m21378a != null);
    }

    @Override // com.ironsource.mediationsdk.demandOnly.ISDemandOnlyInterstitialListener
    public void onInterstitialAdLoadFailed(String str, IronSourceError ironSourceError) {
        ISDemandOnlyInterstitialListener m21378a = m21378a();
        m21380a(new b(str, ironSourceError, m21378a), m21378a != null);
    }

    @Override // com.ironsource.mediationsdk.demandOnly.ISDemandOnlyInterstitialListener
    public void onInterstitialAdOpened(String str) {
        ISDemandOnlyInterstitialListener m21378a = m21378a();
        m21380a(new c(str, m21378a), m21378a != null);
    }

    @Override // com.ironsource.mediationsdk.demandOnly.ISDemandOnlyInterstitialListener
    public void onInterstitialAdReady(String str) {
        ISDemandOnlyInterstitialListener m21378a = m21378a();
        m21380a(new a(str, m21378a), m21378a != null);
    }

    @Override // com.ironsource.mediationsdk.demandOnly.ISDemandOnlyInterstitialListener
    public void onInterstitialAdShowFailed(String str, IronSourceError ironSourceError) {
        ISDemandOnlyInterstitialListener m21378a = m21378a();
        m21380a(new d(str, ironSourceError, m21378a), m21378a != null);
    }
}
