package com.adcolony.sdk;

import android.app.AlertDialog;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import com.adcolony.sdk.C0666e0;
import com.google.ads.mediation.adcolony.AdColonyAdapterUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: com.adcolony.sdk.d */
/* loaded from: classes.dex */
class C0662d {

    /* renamed from: a */
    private ConcurrentHashMap<String, Runnable> f400a;

    /* renamed from: b */
    private HashMap<String, C0659c> f401b;

    /* renamed from: c */
    private ConcurrentHashMap<String, AdColonyInterstitial> f402c;

    /* renamed from: d */
    private ConcurrentHashMap<String, AdColonyAdViewListener> f403d;

    /* renamed from: e */
    private ConcurrentHashMap<String, AdColonyAdViewListener> f404e;

    /* renamed from: f */
    private Map<String, AdColonyAdView> f405f;

    /* renamed from: g */
    private final Object f406g = new Object();

    /* renamed from: com.adcolony.sdk.d$a */
    class a implements InterfaceC0679j0 {
        a() {
        }

        @Override // com.adcolony.sdk.InterfaceC0679j0
        /* renamed from: a */
        public void mo174a(C0675h0 c0675h0) {
            C0662d.this.m411e(c0675h0);
        }
    }

    /* renamed from: com.adcolony.sdk.d$b */
    class b implements InterfaceC0679j0 {

        /* renamed from: com.adcolony.sdk.d$b$a */
        class a implements Runnable {

            /* renamed from: a */
            final /* synthetic */ C0675h0 f409a;

            a(C0675h0 c0675h0) {
                this.f409a = c0675h0;
            }

            @Override // java.lang.Runnable
            public void run() {
                AdColonyInterstitial adColonyInterstitial = (AdColonyInterstitial) C0662d.this.f402c.get(C0660c0.m337h(this.f409a.m537a(), "id"));
                if (adColonyInterstitial == null || adColonyInterstitial.getListener() == null) {
                    return;
                }
                adColonyInterstitial.getListener().onAudioStopped(adColonyInterstitial);
            }
        }

        b() {
        }

        @Override // com.adcolony.sdk.InterfaceC0679j0
        /* renamed from: a */
        public void mo174a(C0675h0 c0675h0) {
            C0711z0.m1071b(new a(c0675h0));
        }
    }

    /* renamed from: com.adcolony.sdk.d$c */
    class c implements InterfaceC0679j0 {

        /* renamed from: com.adcolony.sdk.d$c$a */
        class a implements Runnable {

            /* renamed from: a */
            final /* synthetic */ C0675h0 f412a;

            a(C0675h0 c0675h0) {
                this.f412a = c0675h0;
            }

            @Override // java.lang.Runnable
            public void run() {
                AdColonyInterstitial adColonyInterstitial = (AdColonyInterstitial) C0662d.this.f402c.get(C0660c0.m337h(this.f412a.m537a(), "id"));
                if (adColonyInterstitial == null || adColonyInterstitial.getListener() == null) {
                    return;
                }
                adColonyInterstitial.getListener().onAudioStarted(adColonyInterstitial);
            }
        }

        c() {
        }

        @Override // com.adcolony.sdk.InterfaceC0679j0
        /* renamed from: a */
        public void mo174a(C0675h0 c0675h0) {
            C0711z0.m1071b(new a(c0675h0));
        }
    }

    /* renamed from: com.adcolony.sdk.d$d */
    class d implements InterfaceC0679j0 {
        d() {
        }

        @Override // com.adcolony.sdk.InterfaceC0679j0
        /* renamed from: a */
        public void mo174a(C0675h0 c0675h0) {
            C0662d.this.m416i(c0675h0);
        }
    }

    /* renamed from: com.adcolony.sdk.d$e */
    class e implements InterfaceC0679j0 {
        e() {
        }

        @Override // com.adcolony.sdk.InterfaceC0679j0
        /* renamed from: a */
        public void mo174a(C0675h0 c0675h0) {
            C0662d.this.m415h(c0675h0);
        }
    }

    /* renamed from: com.adcolony.sdk.d$f */
    class f implements InterfaceC0679j0 {
        f() {
        }

        @Override // com.adcolony.sdk.InterfaceC0679j0
        /* renamed from: a */
        public void mo174a(C0675h0 c0675h0) {
            C0662d.this.m392g(c0675h0);
        }
    }

    /* renamed from: com.adcolony.sdk.d$g */
    class g implements InterfaceC0679j0 {
        g(C0662d c0662d) {
        }

        @Override // com.adcolony.sdk.InterfaceC0679j0
        /* renamed from: a */
        public void mo174a(C0675h0 c0675h0) {
            C0670f1 m323b = C0660c0.m323b();
            C0660c0.m329b(m323b, "success", true);
            c0675h0.m538a(m323b).m541c();
        }
    }

    /* renamed from: com.adcolony.sdk.d$h */
    class h implements InterfaceC0679j0 {

        /* renamed from: com.adcolony.sdk.d$h$a */
        class a implements Runnable {

            /* renamed from: a */
            final /* synthetic */ C0675h0 f417a;

            a(h hVar, C0675h0 c0675h0) {
                this.f417a = c0675h0;
            }

            @Override // java.lang.Runnable
            public void run() {
                C0675h0 c0675h0 = this.f417a;
                c0675h0.m538a(c0675h0.m537a()).m541c();
            }
        }

        h(C0662d c0662d) {
        }

        @Override // com.adcolony.sdk.InterfaceC0679j0
        /* renamed from: a */
        public void mo174a(C0675h0 c0675h0) {
            C0711z0.m1071b(new a(this, c0675h0));
        }
    }

    /* renamed from: com.adcolony.sdk.d$i */
    class i implements InterfaceC0679j0 {
        i(C0662d c0662d) {
        }

        @Override // com.adcolony.sdk.InterfaceC0679j0
        /* renamed from: a */
        public void mo174a(C0675h0 c0675h0) {
            C0689o0.m767c().m770a(c0675h0);
        }
    }

    /* renamed from: com.adcolony.sdk.d$j */
    class j implements Runnable {
        j(C0662d c0662d) {
        }

        @Override // java.lang.Runnable
        public void run() {
            C0694r m664o = C0653a.m159b().m664o();
            if (m664o.m866a() != null) {
                m664o.m866a().dismiss();
                m664o.m867a((AlertDialog) null);
            }
        }
    }

    /* renamed from: com.adcolony.sdk.d$k */
    class k implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Context f418a;

        /* renamed from: b */
        final /* synthetic */ C0675h0 f419b;

        /* renamed from: c */
        final /* synthetic */ AdColonyAdViewListener f420c;

        /* renamed from: d */
        final /* synthetic */ String f421d;

        k(Context context, C0675h0 c0675h0, AdColonyAdViewListener adColonyAdViewListener, String str) {
            this.f418a = context;
            this.f419b = c0675h0;
            this.f420c = adColonyAdViewListener;
            this.f421d = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            AdColonyAdView adColonyAdView;
            try {
                adColonyAdView = new AdColonyAdView(this.f418a, this.f419b, this.f420c);
            } catch (RuntimeException e2) {
                new C0666e0.a().m427a(e2.toString()).m428a(C0666e0.f464i);
                adColonyAdView = null;
            }
            synchronized (C0662d.this.f406g) {
                if (C0662d.this.f404e.remove(this.f421d) == null) {
                    return;
                }
                if (adColonyAdView == null) {
                    C0662d.this.m376a(this.f420c);
                    return;
                }
                C0662d.this.f405f.put(this.f421d, adColonyAdView);
                adColonyAdView.setOmidManager(this.f420c.m86b());
                adColonyAdView.m78e();
                this.f420c.m84a((C0691p0) null);
                this.f420c.onRequestFilled(adColonyAdView);
            }
        }
    }

    /* renamed from: com.adcolony.sdk.d$l */
    class l implements InterfaceC0679j0 {

        /* renamed from: com.adcolony.sdk.d$l$a */
        class a implements Runnable {

            /* renamed from: a */
            final /* synthetic */ C0675h0 f424a;

            a(C0675h0 c0675h0) {
                this.f424a = c0675h0;
            }

            @Override // java.lang.Runnable
            public void run() {
                C0662d.this.m408c(this.f424a);
            }
        }

        l() {
        }

        @Override // com.adcolony.sdk.InterfaceC0679j0
        /* renamed from: a */
        public void mo174a(C0675h0 c0675h0) {
            C0711z0.m1071b(new a(c0675h0));
        }
    }

    /* renamed from: com.adcolony.sdk.d$m */
    class m implements Runnable {

        /* renamed from: a */
        final /* synthetic */ C0675h0 f426a;

        /* renamed from: b */
        final /* synthetic */ AdColonyInterstitial f427b;

        /* renamed from: c */
        final /* synthetic */ AdColonyInterstitialListener f428c;

        m(C0662d c0662d, C0675h0 c0675h0, AdColonyInterstitial adColonyInterstitial, AdColonyInterstitialListener adColonyInterstitialListener) {
            this.f426a = c0675h0;
            this.f427b = adColonyInterstitial;
            this.f428c = adColonyInterstitialListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            C0670f1 m537a = this.f426a.m537a();
            if (this.f427b.m123e() == null) {
                this.f427b.m112a(C0660c0.m335f(m537a, "iab"));
            }
            this.f427b.m113a(C0660c0.m337h(m537a, "ad_id"));
            this.f427b.m120c(C0660c0.m337h(m537a, CampaignEx.JSON_KEY_CREATIVE_ID));
            this.f427b.setViewNetworkPassFilter(C0660c0.m337h(m537a, "view_network_pass_filter"));
            C0691p0 m123e = this.f427b.m123e();
            if (m123e != null && m123e.m794d() != 2) {
                try {
                    m123e.m787a();
                } catch (IllegalArgumentException unused) {
                    new C0666e0.a().m427a("IllegalArgumentException when creating omid session").m428a(C0666e0.f464i);
                }
            }
            this.f428c.onRequestFilled(this.f427b);
        }
    }

    /* renamed from: com.adcolony.sdk.d$n */
    class n implements Runnable {

        /* renamed from: a */
        final /* synthetic */ AdColonyAdViewListener f429a;

        n(C0662d c0662d, AdColonyAdViewListener adColonyAdViewListener) {
            this.f429a = adColonyAdViewListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            AdColonyAdViewListener adColonyAdViewListener = this.f429a;
            adColonyAdViewListener.onRequestNotFilled(AdColony.m50a(adColonyAdViewListener.m87c()));
            if (C0653a.m161c()) {
                return;
            }
            new C0666e0.a().m427a("RequestNotFilled called for AdView due to a missing context. ").m428a(C0666e0.f464i);
        }
    }

    /* renamed from: com.adcolony.sdk.d$o */
    class o implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f430a;

        /* renamed from: b */
        final /* synthetic */ String f431b;

        /* renamed from: c */
        final /* synthetic */ long f432c;

        o(String str, String str2, long j2) {
            this.f430a = str;
            this.f431b = str2;
            this.f432c = j2;
        }

        @Override // java.lang.Runnable
        public void run() {
            C0662d.this.f400a.remove(this.f430a);
            AdColonyAdViewListener adColonyAdViewListener = (AdColonyAdViewListener) C0662d.this.f403d.remove(this.f430a);
            if (adColonyAdViewListener != null) {
                adColonyAdViewListener.onRequestNotFilled(AdColony.m50a(this.f431b));
                C0670f1 m323b = C0660c0.m323b();
                C0660c0.m320a(m323b, "id", this.f430a);
                C0660c0.m320a(m323b, AdColonyAdapterUtils.KEY_ZONE_ID, this.f431b);
                C0660c0.m327b(m323b, "type", 1);
                C0660c0.m327b(m323b, "request_fail_reason", 26);
                new C0675h0("AdSession.on_request_failure", 1, m323b).m541c();
                new C0666e0.a().m427a("RequestNotFilled called due to a native timeout. ").m427a("Timeout set to: " + C0653a.m159b().m649d() + " ms. ").m427a("AdView request time allowed: " + this.f432c + " ms. ").m427a("AdView with adSessionId(" + this.f430a + ") - request failed.").m428a(C0666e0.f464i);
            }
        }
    }

    /* renamed from: com.adcolony.sdk.d$p */
    class p implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f434a;

        /* renamed from: b */
        final /* synthetic */ String f435b;

        /* renamed from: c */
        final /* synthetic */ long f436c;

        p(String str, String str2, long j2) {
            this.f434a = str;
            this.f435b = str2;
            this.f436c = j2;
        }

        @Override // java.lang.Runnable
        public void run() {
            C0662d.this.f400a.remove(this.f434a);
            AdColonyInterstitial adColonyInterstitial = (AdColonyInterstitial) C0662d.this.f402c.remove(this.f434a);
            AdColonyInterstitialListener listener = adColonyInterstitial == null ? null : adColonyInterstitial.getListener();
            if (listener != null) {
                listener.onRequestNotFilled(AdColony.m50a(this.f435b));
                C0670f1 m323b = C0660c0.m323b();
                C0660c0.m320a(m323b, "id", this.f434a);
                C0660c0.m320a(m323b, AdColonyAdapterUtils.KEY_ZONE_ID, this.f435b);
                C0660c0.m327b(m323b, "type", 0);
                C0660c0.m327b(m323b, "request_fail_reason", 26);
                new C0675h0("AdSession.on_request_failure", 1, m323b).m541c();
                new C0666e0.a().m427a("RequestNotFilled called due to a native timeout. ").m427a("Timeout set to: " + C0653a.m159b().m649d() + " ms. ").m427a("Interstitial request time allowed: " + this.f436c + " ms. ").m427a("Interstitial with adSessionId(" + this.f434a + ") - request failed.").m428a(C0666e0.f464i);
            }
        }
    }

    /* renamed from: com.adcolony.sdk.d$q */
    class q implements Runnable {

        /* renamed from: a */
        final /* synthetic */ AdColonyInterstitialListener f438a;

        /* renamed from: b */
        final /* synthetic */ AdColonyInterstitial f439b;

        q(C0662d c0662d, AdColonyInterstitialListener adColonyInterstitialListener, AdColonyInterstitial adColonyInterstitial) {
            this.f438a = adColonyInterstitialListener;
            this.f439b = adColonyInterstitial;
        }

        @Override // java.lang.Runnable
        public void run() {
            C0653a.m159b().m653e(false);
            this.f438a.onClosed(this.f439b);
        }
    }

    /* renamed from: com.adcolony.sdk.d$r */
    class r implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f440a;

        /* renamed from: b */
        final /* synthetic */ C0658b1 f441b;

        /* renamed from: c */
        final /* synthetic */ C0659c f442c;

        r(String str, C0658b1 c0658b1, C0659c c0659c) {
            this.f440a = str;
            this.f441b = c0658b1;
            this.f442c = c0659c;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                AdColonyInterstitial adColonyInterstitial = C0662d.this.m412f().get(this.f440a);
                AdColonyAdView adColonyAdView = C0662d.this.m409d().get(this.f440a);
                C0691p0 m123e = adColonyInterstitial == null ? null : adColonyInterstitial.m123e();
                if (m123e == null && adColonyAdView != null) {
                    m123e = adColonyAdView.getOmidManager();
                }
                int m794d = m123e == null ? -1 : m123e.m794d();
                if (m123e == null || m794d != 2) {
                    return;
                }
                m123e.m788a(this.f441b);
                m123e.m789a(this.f442c);
            } catch (IllegalArgumentException unused) {
                new C0666e0.a().m427a("IllegalArgumentException when creating omid session").m428a(C0666e0.f464i);
            }
        }
    }

    /* renamed from: com.adcolony.sdk.d$s */
    class s implements Runnable {

        /* renamed from: a */
        final /* synthetic */ C0659c f444a;

        s(C0662d c0662d, C0659c c0659c) {
            this.f444a = c0659c;
        }

        @Override // java.lang.Runnable
        public void run() {
            for (int i2 = 0; i2 < this.f444a.m296i().size(); i2++) {
                C0653a.m160b(this.f444a.m298j().get(i2), this.f444a.m296i().get(i2));
            }
            this.f444a.m298j().clear();
            this.f444a.m296i().clear();
            this.f444a.removeAllViews();
            C0659c c0659c = this.f444a;
            c0659c.f360z = null;
            c0659c.f359y = null;
            for (C0658b1 c0658b1 : c0659c.m303n().values()) {
                if (!(c0658b1 instanceof C0665e)) {
                    if (c0658b1 instanceof C0661c1) {
                        C0653a.m159b().m644a((C0661c1) c0658b1);
                    } else {
                        c0658b1.m259l();
                    }
                }
            }
            for (TextureViewSurfaceTextureListenerC0655a1 textureViewSurfaceTextureListenerC0655a1 : this.f444a.m302m().values()) {
                textureViewSurfaceTextureListenerC0655a1.m228j();
                textureViewSurfaceTextureListenerC0655a1.m229k();
            }
            this.f444a.m302m().clear();
            this.f444a.m301l().clear();
            this.f444a.m303n().clear();
            this.f444a.m294h().clear();
            this.f444a.m287e().clear();
            this.f444a.m290f().clear();
            this.f444a.m292g().clear();
            this.f444a.f347m = true;
        }
    }

    /* renamed from: com.adcolony.sdk.d$t */
    class t implements InterfaceC0679j0 {

        /* renamed from: com.adcolony.sdk.d$t$a */
        class a implements Runnable {

            /* renamed from: a */
            final /* synthetic */ C0675h0 f446a;

            a(C0675h0 c0675h0) {
                this.f446a = c0675h0;
            }

            @Override // java.lang.Runnable
            public void run() {
                C0662d.this.m386d(this.f446a);
            }
        }

        t() {
        }

        @Override // com.adcolony.sdk.InterfaceC0679j0
        /* renamed from: a */
        public void mo174a(C0675h0 c0675h0) {
            C0711z0.m1071b(new a(c0675h0));
        }
    }

    /* renamed from: com.adcolony.sdk.d$u */
    class u implements InterfaceC0679j0 {
        u() {
        }

        @Override // com.adcolony.sdk.InterfaceC0679j0
        /* renamed from: a */
        public void mo174a(C0675h0 c0675h0) {
            C0662d.this.m394k(c0675h0);
        }
    }

    /* renamed from: com.adcolony.sdk.d$v */
    class v implements InterfaceC0679j0 {
        v() {
        }

        @Override // com.adcolony.sdk.InterfaceC0679j0
        /* renamed from: a */
        public void mo174a(C0675h0 c0675h0) {
            C0662d.this.m393j(c0675h0);
        }
    }

    /* renamed from: com.adcolony.sdk.d$w */
    class w implements InterfaceC0679j0 {
        w() {
        }

        @Override // com.adcolony.sdk.InterfaceC0679j0
        /* renamed from: a */
        public void mo174a(C0675h0 c0675h0) {
            C0662d.this.m391f(c0675h0);
        }
    }

    /* renamed from: com.adcolony.sdk.d$x */
    class x implements InterfaceC0679j0 {
        x() {
        }

        @Override // com.adcolony.sdk.InterfaceC0679j0
        /* renamed from: a */
        public void mo174a(C0675h0 c0675h0) {
            C0662d.this.m395l(c0675h0);
        }
    }

    /* renamed from: com.adcolony.sdk.d$y */
    class y implements InterfaceC0679j0 {
        y() {
        }

        @Override // com.adcolony.sdk.InterfaceC0679j0
        /* renamed from: a */
        public void mo174a(C0675h0 c0675h0) {
            C0662d.this.m406b(c0675h0);
        }
    }

    /* renamed from: com.adcolony.sdk.d$z */
    class z implements InterfaceC0679j0 {
        z() {
        }

        @Override // com.adcolony.sdk.InterfaceC0679j0
        /* renamed from: a */
        public void mo174a(C0675h0 c0675h0) {
            C0662d.this.m404a(c0675h0);
        }
    }

    C0662d() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public boolean m392g(C0675h0 c0675h0) {
        String m337h = C0660c0.m337h(c0675h0.m537a(), "id");
        C0670f1 m323b = C0660c0.m323b();
        C0660c0.m320a(m323b, "id", m337h);
        Context m152a = C0653a.m152a();
        if (m152a == null) {
            C0660c0.m329b(m323b, "has_audio", false);
            c0675h0.m538a(m323b).m541c();
            return false;
        }
        boolean m1070b = C0711z0.m1070b(C0711z0.m1044a(m152a));
        double m1039a = C0711z0.m1039a(C0711z0.m1044a(m152a));
        C0660c0.m329b(m323b, "has_audio", m1070b);
        C0660c0.m317a(m323b, "volume", m1039a);
        c0675h0.m538a(m323b).m541c();
        return m1070b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public boolean m393j(C0675h0 c0675h0) {
        C0670f1 m537a = c0675h0.m537a();
        String m539b = c0675h0.m539b();
        String m337h = C0660c0.m337h(m537a, "ad_session_id");
        int m333d = C0660c0.m333d(m537a, "view_id");
        C0659c c0659c = this.f401b.get(m337h);
        if (c0659c == null) {
            m403a(m539b, m337h);
            return false;
        }
        View view = c0659c.m287e().get(Integer.valueOf(m333d));
        if (view != null) {
            c0659c.removeView(view);
            c0659c.addView(view, view.getLayoutParams());
            return true;
        }
        m403a(m539b, "" + m333d);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k */
    public boolean m394k(C0675h0 c0675h0) {
        C0670f1 m537a = c0675h0.m537a();
        String m539b = c0675h0.m539b();
        String m337h = C0660c0.m337h(m537a, "ad_session_id");
        int m333d = C0660c0.m333d(m537a, "view_id");
        C0659c c0659c = this.f401b.get(m337h);
        if (c0659c == null) {
            m403a(m539b, m337h);
            return false;
        }
        View view = c0659c.m287e().get(Integer.valueOf(m333d));
        if (view != null) {
            view.bringToFront();
            return true;
        }
        m403a(m539b, "" + m333d);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l */
    public boolean m395l(C0675h0 c0675h0) {
        C0670f1 m537a = c0675h0.m537a();
        String m337h = C0660c0.m337h(m537a, "id");
        AdColonyInterstitial adColonyInterstitial = this.f402c.get(m337h);
        AdColonyAdView adColonyAdView = this.f405f.get(m337h);
        int m307a = C0660c0.m307a(m537a, "orientation", -1);
        boolean z2 = adColonyAdView != null;
        if (adColonyInterstitial == null && !z2) {
            m403a(c0675h0.m539b(), m337h);
            return false;
        }
        C0660c0.m320a(C0660c0.m323b(), "id", m337h);
        if (adColonyInterstitial != null) {
            adColonyInterstitial.m108a(m307a);
            adColonyInterstitial.m132n();
        }
        return true;
    }

    /* renamed from: h */
    void m414h() {
        this.f400a = new ConcurrentHashMap<>();
        this.f401b = new HashMap<>();
        this.f402c = new ConcurrentHashMap<>();
        this.f403d = new ConcurrentHashMap<>();
        this.f404e = new ConcurrentHashMap<>();
        this.f405f = Collections.synchronizedMap(new HashMap());
        C0653a.m158a("AdContainer.create", new l());
        C0653a.m158a("AdContainer.destroy", new t());
        C0653a.m158a("AdContainer.move_view_to_index", new u());
        C0653a.m158a("AdContainer.move_view_to_front", new v());
        C0653a.m158a("AdSession.finish_fullscreen_ad", new w());
        C0653a.m158a("AdSession.start_fullscreen_ad", new x());
        C0653a.m158a("AdSession.ad_view_available", new y());
        C0653a.m158a("AdSession.ad_view_unavailable", new z());
        C0653a.m158a("AdSession.expiring", new a());
        C0653a.m158a("AdSession.audio_stopped", new b());
        C0653a.m158a("AdSession.audio_started", new c());
        C0653a.m158a("AdSession.interstitial_available", new d());
        C0653a.m158a("AdSession.interstitial_unavailable", new e());
        C0653a.m158a("AdSession.has_audio", new f());
        C0653a.m158a("WebView.prepare", new g(this));
        C0653a.m158a("AdSession.expanded", new h(this));
        C0653a.m158a("AdColony.odt_event", new i(this));
    }

    /* renamed from: i */
    boolean m416i(C0675h0 c0675h0) {
        C0670f1 m537a = c0675h0.m537a();
        String m337h = C0660c0.m337h(m537a, "id");
        AdColonyInterstitial adColonyInterstitial = this.f402c.get(m337h);
        if (adColonyInterstitial == null || adColonyInterstitial.m129j()) {
            return false;
        }
        AdColonyInterstitialListener listener = adColonyInterstitial.getListener();
        if (listener == null) {
            m403a(c0675h0.m539b(), m337h);
            return false;
        }
        C0711z0.m1075c(this.f400a.remove(m337h));
        if (!C0653a.m161c()) {
            m377a(adColonyInterstitial);
            return false;
        }
        adColonyInterstitial.m138t();
        adColonyInterstitial.m113a(C0660c0.m337h(m537a, "ad_id"));
        adColonyInterstitial.m120c(C0660c0.m337h(m537a, CampaignEx.JSON_KEY_CREATIVE_ID));
        adColonyInterstitial.m122d(C0660c0.m337h(m537a, "ad_request_id"));
        C0711z0.m1071b(new m(this, c0675h0, adColonyInterstitial, listener));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public boolean m386d(C0675h0 c0675h0) {
        String m337h = C0660c0.m337h(c0675h0.m537a(), "ad_session_id");
        C0659c c0659c = this.f401b.get(m337h);
        if (c0659c == null) {
            m403a(c0675h0.m539b(), m337h);
            return false;
        }
        m400a(c0659c);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public boolean m391f(C0675h0 c0675h0) {
        C0670f1 m537a = c0675h0.m537a();
        int m333d = C0660c0.m333d(m537a, "status");
        if (m333d == 5 || m333d == 1 || m333d == 0 || m333d == 6) {
            return false;
        }
        String m337h = C0660c0.m337h(m537a, "id");
        AdColonyInterstitial remove = this.f402c.remove(m337h);
        AdColonyInterstitialListener listener = remove == null ? null : remove.getListener();
        if (listener == null) {
            m403a(c0675h0.m539b(), m337h);
            return false;
        }
        C0711z0.m1071b(new q(this, listener, remove));
        remove.m133o();
        remove.m111a((C0659c) null);
        return true;
    }

    /* renamed from: b */
    boolean m406b(C0675h0 c0675h0) {
        String m337h = C0660c0.m337h(c0675h0.m537a(), "id");
        AdColonyAdViewListener remove = this.f403d.remove(m337h);
        if (remove == null) {
            m403a(c0675h0.m539b(), m337h);
            return false;
        }
        this.f404e.put(m337h, remove);
        C0711z0.m1075c(this.f400a.remove(m337h));
        Context m152a = C0653a.m152a();
        if (m152a == null) {
            m376a(remove);
            return false;
        }
        C0711z0.m1071b(new k(m152a, c0675h0, remove, m337h));
        return true;
    }

    /* renamed from: c */
    boolean m408c(C0675h0 c0675h0) {
        Context m152a = C0653a.m152a();
        if (m152a == null) {
            return false;
        }
        C0670f1 m537a = c0675h0.m537a();
        String m337h = C0660c0.m337h(m537a, "ad_session_id");
        C0659c c0659c = new C0659c(m152a.getApplicationContext(), m337h);
        c0659c.m299j(c0675h0);
        this.f401b.put(m337h, c0659c);
        if (C0660c0.m333d(m537a, "width") == 0) {
            AdColonyInterstitial adColonyInterstitial = this.f402c.get(m337h);
            if (adColonyInterstitial == null) {
                m403a(c0675h0.m539b(), m337h);
                return false;
            }
            adColonyInterstitial.m111a(c0659c);
        } else {
            c0659c.m283c(false);
        }
        C0670f1 m323b = C0660c0.m323b();
        C0660c0.m329b(m323b, "success", true);
        c0675h0.m538a(m323b).m541c();
        return true;
    }

    /* renamed from: e */
    boolean m411e(C0675h0 c0675h0) {
        C0670f1 m537a = c0675h0.m537a();
        String m337h = C0660c0.m337h(m537a, "id");
        if (C0660c0.m333d(m537a, "type") != 0) {
            return true;
        }
        AdColonyInterstitial remove = this.f402c.remove(m337h);
        if (C0653a.m161c() && remove != null && remove.m134p()) {
            C0711z0.m1071b(new j(this));
            return true;
        }
        m403a(c0675h0.m539b(), m337h);
        return true;
    }

    /* renamed from: a */
    boolean m404a(C0675h0 c0675h0) {
        String m337h = C0660c0.m337h(c0675h0.m537a(), "id");
        AdColonyAdViewListener remove = this.f403d.remove(m337h);
        if (remove == null) {
            m403a(c0675h0.m539b(), m337h);
            return false;
        }
        C0711z0.m1075c(this.f400a.remove(m337h));
        m376a(remove);
        return true;
    }

    /* renamed from: d */
    Map<String, AdColonyAdView> m409d() {
        return this.f405f;
    }

    /* renamed from: a */
    void m397a() {
        for (AdColonyInterstitial adColonyInterstitial : this.f402c.values()) {
            if (adColonyInterstitial != null && adColonyInterstitial.m131m()) {
                adColonyInterstitial.m124e("Controller was reloaded and current ad was closed");
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m376a(AdColonyAdViewListener adColonyAdViewListener) {
        C0711z0.m1071b(new n(this, adColonyAdViewListener));
    }

    /* renamed from: a */
    private void m377a(AdColonyInterstitial adColonyInterstitial) {
        adColonyInterstitial.m135q();
        if (C0653a.m161c()) {
            return;
        }
        new C0666e0.a().m427a("RequestNotFilled called due to a missing context. ").m427a("Interstitial with adSessionId(" + adColonyInterstitial.m116b() + ").").m428a(C0666e0.f464i);
    }

    /* renamed from: g */
    List<AdColonyInterstitial> m413g() {
        ArrayList arrayList = new ArrayList();
        for (AdColonyInterstitial adColonyInterstitial : m412f().values()) {
            if (!adColonyInterstitial.isExpired()) {
                arrayList.add(adColonyInterstitial);
            }
        }
        return arrayList;
    }

    /* renamed from: b */
    void m405b() {
        HashSet hashSet = new HashSet();
        synchronized (this.f406g) {
            Iterator<String> it = this.f404e.keySet().iterator();
            while (it.hasNext()) {
                AdColonyAdViewListener remove = this.f404e.remove(it.next());
                if (remove != null) {
                    hashSet.add(remove);
                }
            }
            Iterator<String> it2 = this.f403d.keySet().iterator();
            while (it2.hasNext()) {
                AdColonyAdViewListener remove2 = this.f403d.remove(it2.next());
                if (remove2 != null) {
                    hashSet.add(remove2);
                }
            }
        }
        Iterator it3 = hashSet.iterator();
        while (it3.hasNext()) {
            m376a((AdColonyAdViewListener) it3.next());
        }
        for (String str : this.f402c.keySet()) {
            AdColonyInterstitial adColonyInterstitial = this.f402c.get(str);
            if (adColonyInterstitial != null && adColonyInterstitial.m130l()) {
                this.f402c.remove(str);
                m377a(adColonyInterstitial);
            }
        }
    }

    /* renamed from: e */
    ConcurrentHashMap<String, AdColonyAdViewListener> m410e() {
        return this.f403d;
    }

    /* renamed from: a */
    void m401a(String str, AdColonyAdViewListener adColonyAdViewListener, AdColonyAdSize adColonyAdSize, AdColonyAdOptions adColonyAdOptions, long j2) {
        C0670f1 c0670f1;
        String m1047a = C0711z0.m1047a();
        float m846s = C0653a.m159b().m663n().m846s();
        C0670f1 m323b = C0660c0.m323b();
        C0660c0.m320a(m323b, AdColonyAdapterUtils.KEY_ZONE_ID, str);
        C0660c0.m327b(m323b, "type", 1);
        C0660c0.m327b(m323b, "width_pixels", (int) (adColonyAdSize.getWidth() * m846s));
        C0660c0.m327b(m323b, "height_pixels", (int) (adColonyAdSize.getHeight() * m846s));
        C0660c0.m327b(m323b, "width", adColonyAdSize.getWidth());
        C0660c0.m327b(m323b, "height", adColonyAdSize.getHeight());
        C0660c0.m320a(m323b, "id", m1047a);
        if (adColonyAdOptions != null && (c0670f1 = adColonyAdOptions.f116d) != null) {
            C0660c0.m319a(m323b, "options", c0670f1);
        }
        adColonyAdViewListener.m85a(str);
        adColonyAdViewListener.m83a(adColonyAdSize);
        this.f403d.put(m1047a, adColonyAdViewListener);
        this.f400a.put(m1047a, new o(m1047a, str, j2));
        new C0675h0("AdSession.on_request", 1, m323b).m541c();
        C0711z0.m1056a(this.f400a.get(m1047a), j2);
    }

    /* renamed from: c */
    HashMap<String, C0659c> m407c() {
        return this.f401b;
    }

    /* renamed from: f */
    ConcurrentHashMap<String, AdColonyInterstitial> m412f() {
        return this.f402c;
    }

    /* renamed from: a */
    void m402a(String str, AdColonyInterstitialListener adColonyInterstitialListener, AdColonyAdOptions adColonyAdOptions, long j2) {
        String m1047a = C0711z0.m1047a();
        C0680k m159b = C0653a.m159b();
        AdColonyInterstitial adColonyInterstitial = new AdColonyInterstitial(m1047a, adColonyInterstitialListener, str);
        C0670f1 m323b = C0660c0.m323b();
        C0660c0.m320a(m323b, AdColonyAdapterUtils.KEY_ZONE_ID, str);
        C0660c0.m329b(m323b, "fullscreen", true);
        Rect m850w = m159b.m663n().m850w();
        C0660c0.m327b(m323b, "width", m850w.width());
        C0660c0.m327b(m323b, "height", m850w.height());
        C0660c0.m327b(m323b, "type", 0);
        C0660c0.m320a(m323b, "id", m1047a);
        if (adColonyAdOptions != null && adColonyAdOptions.f116d != null) {
            adColonyInterstitial.m109a(adColonyAdOptions);
            C0660c0.m319a(m323b, "options", adColonyAdOptions.f116d);
        }
        this.f402c.put(m1047a, adColonyInterstitial);
        this.f400a.put(m1047a, new p(m1047a, str, j2));
        new C0675h0("AdSession.on_request", 1, m323b).m541c();
        C0711z0.m1056a(this.f400a.get(m1047a), j2);
    }

    /* renamed from: a */
    void m398a(Context context, C0670f1 c0670f1, String str) {
        C0675h0 c0675h0 = new C0675h0("AdSession.finish_fullscreen_ad", 0);
        C0660c0.m327b(c0670f1, "status", 1);
        c0675h0.m540b(c0670f1);
        new C0666e0.a().m427a(str).m428a(C0666e0.f463h);
        ((ActivityC0656b) context).mo142a(c0675h0);
    }

    /* renamed from: a */
    void m399a(C0658b1 c0658b1, String str, C0659c c0659c) {
        C0711z0.m1071b(new r(str, c0658b1, c0659c));
    }

    /* renamed from: a */
    void m400a(C0659c c0659c) {
        C0711z0.m1071b(new s(this, c0659c));
        AdColonyAdView adColonyAdView = this.f405f.get(c0659c.m272a());
        if (adColonyAdView == null || adColonyAdView.m77d()) {
            this.f401b.remove(c0659c.m272a());
            c0659c.f359y = null;
        }
    }

    /* renamed from: h */
    boolean m415h(C0675h0 c0675h0) {
        String m337h = C0660c0.m337h(c0675h0.m537a(), "id");
        AdColonyInterstitial remove = this.f402c.remove(m337h);
        if ((remove == null ? null : remove.getListener()) == null) {
            m403a(c0675h0.m539b(), m337h);
            return false;
        }
        C0711z0.m1075c(this.f400a.remove(m337h));
        m377a(remove);
        return true;
    }

    /* renamed from: a */
    void m403a(String str, String str2) {
        new C0666e0.a().m427a("Message '").m427a(str).m427a("' sent with invalid id: ").m427a(str2).m428a(C0666e0.f463h);
    }

    /* renamed from: a */
    AdColonyAdView m396a(String str) {
        AdColonyAdView remove;
        synchronized (this.f406g) {
            remove = this.f405f.remove(str);
        }
        return remove;
    }
}
