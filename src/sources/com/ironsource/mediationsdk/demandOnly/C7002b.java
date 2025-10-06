package com.ironsource.mediationsdk.demandOnly;

import com.ironsource.mediationsdk.demandOnly.InterfaceC7021u;
import com.ironsource.mediationsdk.logger.IronSourceError;

/* renamed from: com.ironsource.mediationsdk.demandOnly.b */
/* loaded from: classes3.dex */
public class C7002b extends InterfaceC7021u.a<ISDemandOnlyBannerListener> {

    /* renamed from: com.ironsource.mediationsdk.demandOnly.b$a */
    class a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f15407a;

        /* renamed from: b */
        final /* synthetic */ IronSourceError f15408b;

        /* renamed from: c */
        final /* synthetic */ ISDemandOnlyBannerListener f15409c;

        a(String str, IronSourceError ironSourceError, ISDemandOnlyBannerListener iSDemandOnlyBannerListener) {
            this.f15407a = str;
            this.f15408b = ironSourceError;
            this.f15409c = iSDemandOnlyBannerListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            C7002b.this.m21381a(this.f15407a, "onBannerAdLoadFailed() error = " + this.f15408b.getErrorMessage());
            this.f15409c.onBannerAdLoadFailed(this.f15407a, this.f15408b);
        }
    }

    /* renamed from: com.ironsource.mediationsdk.demandOnly.b$b */
    class b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f15411a;

        /* renamed from: b */
        final /* synthetic */ ISDemandOnlyBannerListener f15412b;

        b(String str, ISDemandOnlyBannerListener iSDemandOnlyBannerListener) {
            this.f15411a = str;
            this.f15412b = iSDemandOnlyBannerListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            C7002b.this.m21381a(this.f15411a, "onBannerAdLoaded()");
            this.f15412b.onBannerAdLoaded(this.f15411a);
        }
    }

    /* renamed from: com.ironsource.mediationsdk.demandOnly.b$c */
    class c implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f15414a;

        /* renamed from: b */
        final /* synthetic */ ISDemandOnlyBannerListener f15415b;

        c(String str, ISDemandOnlyBannerListener iSDemandOnlyBannerListener) {
            this.f15414a = str;
            this.f15415b = iSDemandOnlyBannerListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            C7002b.this.m21381a(this.f15414a, "onBannerAdShown()");
            this.f15415b.onBannerAdShown(this.f15414a);
        }
    }

    /* renamed from: com.ironsource.mediationsdk.demandOnly.b$d */
    class d implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f15417a;

        /* renamed from: b */
        final /* synthetic */ ISDemandOnlyBannerListener f15418b;

        d(String str, ISDemandOnlyBannerListener iSDemandOnlyBannerListener) {
            this.f15417a = str;
            this.f15418b = iSDemandOnlyBannerListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            C7002b.this.m21381a(this.f15417a, "onBannerAdClicked()");
            this.f15418b.onBannerAdClicked(this.f15417a);
        }
    }

    /* renamed from: com.ironsource.mediationsdk.demandOnly.b$e */
    class e implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f15420a;

        /* renamed from: b */
        final /* synthetic */ ISDemandOnlyBannerListener f15421b;

        e(String str, ISDemandOnlyBannerListener iSDemandOnlyBannerListener) {
            this.f15420a = str;
            this.f15421b = iSDemandOnlyBannerListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            C7002b.this.m21381a(this.f15420a, "onBannerAdLeftApplication()");
            this.f15421b.onBannerAdLeftApplication(this.f15420a);
        }
    }

    /* renamed from: a */
    public void m21255a(String str) {
        ISDemandOnlyBannerListener m21378a = m21378a();
        m21380a(new d(str, m21378a), m21378a != null);
    }

    /* renamed from: a */
    public void m21256a(String str, IronSourceError ironSourceError) {
        ISDemandOnlyBannerListener m21378a = m21378a();
        m21380a(new a(str, ironSourceError, m21378a), m21378a != null);
    }

    /* renamed from: b */
    public void m21257b(String str) {
        ISDemandOnlyBannerListener m21378a = m21378a();
        m21380a(new e(str, m21378a), m21378a != null);
    }

    /* renamed from: c */
    public void m21258c(String str) {
        ISDemandOnlyBannerListener m21378a = m21378a();
        m21380a(new b(str, m21378a), m21378a != null);
    }

    /* renamed from: d */
    public void m21259d(String str) {
        ISDemandOnlyBannerListener m21378a = m21378a();
        m21380a(new c(str, m21378a), m21378a != null);
    }
}
