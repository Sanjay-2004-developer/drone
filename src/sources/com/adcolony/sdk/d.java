package com.adcolony.sdk;

import android.app.AlertDialog;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import com.adcolony.sdk.e0;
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

/* loaded from: classes.dex */
class d {

    /* renamed from: a, reason: collision with root package name */
    private ConcurrentHashMap<String, Runnable> f304a;

    /* renamed from: b, reason: collision with root package name */
    private HashMap<String, com.adcolony.sdk.c> f305b;

    /* renamed from: c, reason: collision with root package name */
    private ConcurrentHashMap<String, AdColonyInterstitial> f306c;

    /* renamed from: d, reason: collision with root package name */
    private ConcurrentHashMap<String, AdColonyAdViewListener> f307d;

    /* renamed from: e, reason: collision with root package name */
    private ConcurrentHashMap<String, AdColonyAdViewListener> f308e;

    /* renamed from: f, reason: collision with root package name */
    private Map<String, AdColonyAdView> f309f;

    /* renamed from: g, reason: collision with root package name */
    private final Object f310g = new Object();

    class a implements j0 {
        a() {
        }

        @Override // com.adcolony.sdk.j0
        public void a(h0 h0Var) {
            d.this.e(h0Var);
        }
    }

    class b implements j0 {

        class a implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ h0 f313a;

            a(h0 h0Var) {
                this.f313a = h0Var;
            }

            @Override // java.lang.Runnable
            public void run() {
                AdColonyInterstitial adColonyInterstitial = (AdColonyInterstitial) d.this.f306c.get(c0.h(this.f313a.a(), "id"));
                if (adColonyInterstitial == null || adColonyInterstitial.getListener() == null) {
                    return;
                }
                adColonyInterstitial.getListener().onAudioStopped(adColonyInterstitial);
            }
        }

        b() {
        }

        @Override // com.adcolony.sdk.j0
        public void a(h0 h0Var) {
            z0.b(new a(h0Var));
        }
    }

    class c implements j0 {

        class a implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ h0 f316a;

            a(h0 h0Var) {
                this.f316a = h0Var;
            }

            @Override // java.lang.Runnable
            public void run() {
                AdColonyInterstitial adColonyInterstitial = (AdColonyInterstitial) d.this.f306c.get(c0.h(this.f316a.a(), "id"));
                if (adColonyInterstitial == null || adColonyInterstitial.getListener() == null) {
                    return;
                }
                adColonyInterstitial.getListener().onAudioStarted(adColonyInterstitial);
            }
        }

        c() {
        }

        @Override // com.adcolony.sdk.j0
        public void a(h0 h0Var) {
            z0.b(new a(h0Var));
        }
    }

    /* renamed from: com.adcolony.sdk.d$d, reason: collision with other inner class name */
    class C0008d implements j0 {
        C0008d() {
        }

        @Override // com.adcolony.sdk.j0
        public void a(h0 h0Var) {
            d.this.i(h0Var);
        }
    }

    class e implements j0 {
        e() {
        }

        @Override // com.adcolony.sdk.j0
        public void a(h0 h0Var) {
            d.this.h(h0Var);
        }
    }

    class f implements j0 {
        f() {
        }

        @Override // com.adcolony.sdk.j0
        public void a(h0 h0Var) {
            d.this.g(h0Var);
        }
    }

    class g implements j0 {
        g(d dVar) {
        }

        @Override // com.adcolony.sdk.j0
        public void a(h0 h0Var) {
            f1 b2 = c0.b();
            c0.b(b2, "success", true);
            h0Var.a(b2).c();
        }
    }

    class h implements j0 {

        class a implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ h0 f321a;

            a(h hVar, h0 h0Var) {
                this.f321a = h0Var;
            }

            @Override // java.lang.Runnable
            public void run() {
                h0 h0Var = this.f321a;
                h0Var.a(h0Var.a()).c();
            }
        }

        h(d dVar) {
        }

        @Override // com.adcolony.sdk.j0
        public void a(h0 h0Var) {
            z0.b(new a(this, h0Var));
        }
    }

    class i implements j0 {
        i(d dVar) {
        }

        @Override // com.adcolony.sdk.j0
        public void a(h0 h0Var) {
            o0.c().a(h0Var);
        }
    }

    class j implements Runnable {
        j(d dVar) {
        }

        @Override // java.lang.Runnable
        public void run() {
            com.adcolony.sdk.r o2 = com.adcolony.sdk.a.b().o();
            if (o2.a() != null) {
                o2.a().dismiss();
                o2.a((AlertDialog) null);
            }
        }
    }

    class k implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f322a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ h0 f323b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ AdColonyAdViewListener f324c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f325d;

        k(Context context, h0 h0Var, AdColonyAdViewListener adColonyAdViewListener, String str) {
            this.f322a = context;
            this.f323b = h0Var;
            this.f324c = adColonyAdViewListener;
            this.f325d = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            AdColonyAdView adColonyAdView;
            try {
                adColonyAdView = new AdColonyAdView(this.f322a, this.f323b, this.f324c);
            } catch (RuntimeException e2) {
                new e0.a().a(e2.toString()).a(e0.f366i);
                adColonyAdView = null;
            }
            synchronized (d.this.f310g) {
                if (d.this.f308e.remove(this.f325d) == null) {
                    return;
                }
                if (adColonyAdView == null) {
                    d.this.a(this.f324c);
                    return;
                }
                d.this.f309f.put(this.f325d, adColonyAdView);
                adColonyAdView.setOmidManager(this.f324c.b());
                adColonyAdView.e();
                this.f324c.a((p0) null);
                this.f324c.onRequestFilled(adColonyAdView);
            }
        }
    }

    class l implements j0 {

        class a implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ h0 f328a;

            a(h0 h0Var) {
                this.f328a = h0Var;
            }

            @Override // java.lang.Runnable
            public void run() {
                d.this.c(this.f328a);
            }
        }

        l() {
        }

        @Override // com.adcolony.sdk.j0
        public void a(h0 h0Var) {
            z0.b(new a(h0Var));
        }
    }

    class m implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ h0 f330a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ AdColonyInterstitial f331b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ AdColonyInterstitialListener f332c;

        m(d dVar, h0 h0Var, AdColonyInterstitial adColonyInterstitial, AdColonyInterstitialListener adColonyInterstitialListener) {
            this.f330a = h0Var;
            this.f331b = adColonyInterstitial;
            this.f332c = adColonyInterstitialListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            f1 a2 = this.f330a.a();
            if (this.f331b.e() == null) {
                this.f331b.a(c0.f(a2, "iab"));
            }
            this.f331b.a(c0.h(a2, "ad_id"));
            this.f331b.c(c0.h(a2, CampaignEx.JSON_KEY_CREATIVE_ID));
            this.f331b.setViewNetworkPassFilter(c0.h(a2, "view_network_pass_filter"));
            p0 e2 = this.f331b.e();
            if (e2 != null && e2.d() != 2) {
                try {
                    e2.a();
                } catch (IllegalArgumentException unused) {
                    new e0.a().a("IllegalArgumentException when creating omid session").a(e0.f366i);
                }
            }
            this.f332c.onRequestFilled(this.f331b);
        }
    }

    class n implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ AdColonyAdViewListener f333a;

        n(d dVar, AdColonyAdViewListener adColonyAdViewListener) {
            this.f333a = adColonyAdViewListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            AdColonyAdViewListener adColonyAdViewListener = this.f333a;
            adColonyAdViewListener.onRequestNotFilled(AdColony.a(adColonyAdViewListener.c()));
            if (com.adcolony.sdk.a.c()) {
                return;
            }
            new e0.a().a("RequestNotFilled called for AdView due to a missing context. ").a(e0.f366i);
        }
    }

    class o implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f334a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f335b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ long f336c;

        o(String str, String str2, long j2) {
            this.f334a = str;
            this.f335b = str2;
            this.f336c = j2;
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.f304a.remove(this.f334a);
            AdColonyAdViewListener adColonyAdViewListener = (AdColonyAdViewListener) d.this.f307d.remove(this.f334a);
            if (adColonyAdViewListener != null) {
                adColonyAdViewListener.onRequestNotFilled(AdColony.a(this.f335b));
                f1 b2 = c0.b();
                c0.a(b2, "id", this.f334a);
                c0.a(b2, AdColonyAdapterUtils.KEY_ZONE_ID, this.f335b);
                c0.b(b2, "type", 1);
                c0.b(b2, "request_fail_reason", 26);
                new h0("AdSession.on_request_failure", 1, b2).c();
                new e0.a().a("RequestNotFilled called due to a native timeout. ").a("Timeout set to: " + com.adcolony.sdk.a.b().d() + " ms. ").a("AdView request time allowed: " + this.f336c + " ms. ").a("AdView with adSessionId(" + this.f334a + ") - request failed.").a(e0.f366i);
            }
        }
    }

    class p implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f338a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f339b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ long f340c;

        p(String str, String str2, long j2) {
            this.f338a = str;
            this.f339b = str2;
            this.f340c = j2;
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.f304a.remove(this.f338a);
            AdColonyInterstitial adColonyInterstitial = (AdColonyInterstitial) d.this.f306c.remove(this.f338a);
            AdColonyInterstitialListener listener = adColonyInterstitial == null ? null : adColonyInterstitial.getListener();
            if (listener != null) {
                listener.onRequestNotFilled(AdColony.a(this.f339b));
                f1 b2 = c0.b();
                c0.a(b2, "id", this.f338a);
                c0.a(b2, AdColonyAdapterUtils.KEY_ZONE_ID, this.f339b);
                c0.b(b2, "type", 0);
                c0.b(b2, "request_fail_reason", 26);
                new h0("AdSession.on_request_failure", 1, b2).c();
                new e0.a().a("RequestNotFilled called due to a native timeout. ").a("Timeout set to: " + com.adcolony.sdk.a.b().d() + " ms. ").a("Interstitial request time allowed: " + this.f340c + " ms. ").a("Interstitial with adSessionId(" + this.f338a + ") - request failed.").a(e0.f366i);
            }
        }
    }

    class q implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ AdColonyInterstitialListener f342a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ AdColonyInterstitial f343b;

        q(d dVar, AdColonyInterstitialListener adColonyInterstitialListener, AdColonyInterstitial adColonyInterstitial) {
            this.f342a = adColonyInterstitialListener;
            this.f343b = adColonyInterstitial;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.adcolony.sdk.a.b().e(false);
            this.f342a.onClosed(this.f343b);
        }
    }

    class r implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f344a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ b1 f345b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ com.adcolony.sdk.c f346c;

        r(String str, b1 b1Var, com.adcolony.sdk.c cVar) {
            this.f344a = str;
            this.f345b = b1Var;
            this.f346c = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                AdColonyInterstitial adColonyInterstitial = d.this.f().get(this.f344a);
                AdColonyAdView adColonyAdView = d.this.d().get(this.f344a);
                p0 e2 = adColonyInterstitial == null ? null : adColonyInterstitial.e();
                if (e2 == null && adColonyAdView != null) {
                    e2 = adColonyAdView.getOmidManager();
                }
                int d2 = e2 == null ? -1 : e2.d();
                if (e2 == null || d2 != 2) {
                    return;
                }
                e2.a(this.f345b);
                e2.a(this.f346c);
            } catch (IllegalArgumentException unused) {
                new e0.a().a("IllegalArgumentException when creating omid session").a(e0.f366i);
            }
        }
    }

    class s implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.adcolony.sdk.c f348a;

        s(d dVar, com.adcolony.sdk.c cVar) {
            this.f348a = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            for (int i2 = 0; i2 < this.f348a.i().size(); i2++) {
                com.adcolony.sdk.a.b(this.f348a.j().get(i2), this.f348a.i().get(i2));
            }
            this.f348a.j().clear();
            this.f348a.i().clear();
            this.f348a.removeAllViews();
            com.adcolony.sdk.c cVar = this.f348a;
            cVar.z = null;
            cVar.y = null;
            for (b1 b1Var : cVar.n().values()) {
                if (!(b1Var instanceof com.adcolony.sdk.e)) {
                    if (b1Var instanceof c1) {
                        com.adcolony.sdk.a.b().a((c1) b1Var);
                    } else {
                        b1Var.l();
                    }
                }
            }
            for (a1 a1Var : this.f348a.m().values()) {
                a1Var.j();
                a1Var.k();
            }
            this.f348a.m().clear();
            this.f348a.l().clear();
            this.f348a.n().clear();
            this.f348a.h().clear();
            this.f348a.e().clear();
            this.f348a.f().clear();
            this.f348a.g().clear();
            this.f348a.f268m = true;
        }
    }

    class t implements j0 {

        class a implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ h0 f350a;

            a(h0 h0Var) {
                this.f350a = h0Var;
            }

            @Override // java.lang.Runnable
            public void run() {
                d.this.d(this.f350a);
            }
        }

        t() {
        }

        @Override // com.adcolony.sdk.j0
        public void a(h0 h0Var) {
            z0.b(new a(h0Var));
        }
    }

    class u implements j0 {
        u() {
        }

        @Override // com.adcolony.sdk.j0
        public void a(h0 h0Var) {
            d.this.k(h0Var);
        }
    }

    class v implements j0 {
        v() {
        }

        @Override // com.adcolony.sdk.j0
        public void a(h0 h0Var) {
            d.this.j(h0Var);
        }
    }

    class w implements j0 {
        w() {
        }

        @Override // com.adcolony.sdk.j0
        public void a(h0 h0Var) {
            d.this.f(h0Var);
        }
    }

    class x implements j0 {
        x() {
        }

        @Override // com.adcolony.sdk.j0
        public void a(h0 h0Var) {
            d.this.l(h0Var);
        }
    }

    class y implements j0 {
        y() {
        }

        @Override // com.adcolony.sdk.j0
        public void a(h0 h0Var) {
            d.this.b(h0Var);
        }
    }

    class z implements j0 {
        z() {
        }

        @Override // com.adcolony.sdk.j0
        public void a(h0 h0Var) {
            d.this.a(h0Var);
        }
    }

    d() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean g(h0 h0Var) {
        String h2 = c0.h(h0Var.a(), "id");
        f1 b2 = c0.b();
        c0.a(b2, "id", h2);
        Context a2 = com.adcolony.sdk.a.a();
        if (a2 == null) {
            c0.b(b2, "has_audio", false);
            h0Var.a(b2).c();
            return false;
        }
        boolean b3 = z0.b(z0.a(a2));
        double a3 = z0.a(z0.a(a2));
        c0.b(b2, "has_audio", b3);
        c0.a(b2, "volume", a3);
        h0Var.a(b2).c();
        return b3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean j(h0 h0Var) {
        f1 a2 = h0Var.a();
        String b2 = h0Var.b();
        String h2 = c0.h(a2, "ad_session_id");
        int d2 = c0.d(a2, "view_id");
        com.adcolony.sdk.c cVar = this.f305b.get(h2);
        if (cVar == null) {
            a(b2, h2);
            return false;
        }
        View view = cVar.e().get(Integer.valueOf(d2));
        if (view != null) {
            cVar.removeView(view);
            cVar.addView(view, view.getLayoutParams());
            return true;
        }
        a(b2, "" + d2);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean k(h0 h0Var) {
        f1 a2 = h0Var.a();
        String b2 = h0Var.b();
        String h2 = c0.h(a2, "ad_session_id");
        int d2 = c0.d(a2, "view_id");
        com.adcolony.sdk.c cVar = this.f305b.get(h2);
        if (cVar == null) {
            a(b2, h2);
            return false;
        }
        View view = cVar.e().get(Integer.valueOf(d2));
        if (view != null) {
            view.bringToFront();
            return true;
        }
        a(b2, "" + d2);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean l(h0 h0Var) {
        f1 a2 = h0Var.a();
        String h2 = c0.h(a2, "id");
        AdColonyInterstitial adColonyInterstitial = this.f306c.get(h2);
        AdColonyAdView adColonyAdView = this.f309f.get(h2);
        int a3 = c0.a(a2, "orientation", -1);
        boolean z2 = adColonyAdView != null;
        if (adColonyInterstitial == null && !z2) {
            a(h0Var.b(), h2);
            return false;
        }
        c0.a(c0.b(), "id", h2);
        if (adColonyInterstitial != null) {
            adColonyInterstitial.a(a3);
            adColonyInterstitial.n();
        }
        return true;
    }

    void h() {
        this.f304a = new ConcurrentHashMap<>();
        this.f305b = new HashMap<>();
        this.f306c = new ConcurrentHashMap<>();
        this.f307d = new ConcurrentHashMap<>();
        this.f308e = new ConcurrentHashMap<>();
        this.f309f = Collections.synchronizedMap(new HashMap());
        com.adcolony.sdk.a.a("AdContainer.create", new l());
        com.adcolony.sdk.a.a("AdContainer.destroy", new t());
        com.adcolony.sdk.a.a("AdContainer.move_view_to_index", new u());
        com.adcolony.sdk.a.a("AdContainer.move_view_to_front", new v());
        com.adcolony.sdk.a.a("AdSession.finish_fullscreen_ad", new w());
        com.adcolony.sdk.a.a("AdSession.start_fullscreen_ad", new x());
        com.adcolony.sdk.a.a("AdSession.ad_view_available", new y());
        com.adcolony.sdk.a.a("AdSession.ad_view_unavailable", new z());
        com.adcolony.sdk.a.a("AdSession.expiring", new a());
        com.adcolony.sdk.a.a("AdSession.audio_stopped", new b());
        com.adcolony.sdk.a.a("AdSession.audio_started", new c());
        com.adcolony.sdk.a.a("AdSession.interstitial_available", new C0008d());
        com.adcolony.sdk.a.a("AdSession.interstitial_unavailable", new e());
        com.adcolony.sdk.a.a("AdSession.has_audio", new f());
        com.adcolony.sdk.a.a("WebView.prepare", new g(this));
        com.adcolony.sdk.a.a("AdSession.expanded", new h(this));
        com.adcolony.sdk.a.a("AdColony.odt_event", new i(this));
    }

    boolean i(h0 h0Var) {
        f1 a2 = h0Var.a();
        String h2 = c0.h(a2, "id");
        AdColonyInterstitial adColonyInterstitial = this.f306c.get(h2);
        if (adColonyInterstitial == null || adColonyInterstitial.j()) {
            return false;
        }
        AdColonyInterstitialListener listener = adColonyInterstitial.getListener();
        if (listener == null) {
            a(h0Var.b(), h2);
            return false;
        }
        z0.c(this.f304a.remove(h2));
        if (!com.adcolony.sdk.a.c()) {
            a(adColonyInterstitial);
            return false;
        }
        adColonyInterstitial.t();
        adColonyInterstitial.a(c0.h(a2, "ad_id"));
        adColonyInterstitial.c(c0.h(a2, CampaignEx.JSON_KEY_CREATIVE_ID));
        adColonyInterstitial.d(c0.h(a2, "ad_request_id"));
        z0.b(new m(this, h0Var, adColonyInterstitial, listener));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean d(h0 h0Var) {
        String h2 = c0.h(h0Var.a(), "ad_session_id");
        com.adcolony.sdk.c cVar = this.f305b.get(h2);
        if (cVar == null) {
            a(h0Var.b(), h2);
            return false;
        }
        a(cVar);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean f(h0 h0Var) {
        f1 a2 = h0Var.a();
        int d2 = c0.d(a2, "status");
        if (d2 == 5 || d2 == 1 || d2 == 0 || d2 == 6) {
            return false;
        }
        String h2 = c0.h(a2, "id");
        AdColonyInterstitial remove = this.f306c.remove(h2);
        AdColonyInterstitialListener listener = remove == null ? null : remove.getListener();
        if (listener == null) {
            a(h0Var.b(), h2);
            return false;
        }
        z0.b(new q(this, listener, remove));
        remove.o();
        remove.a((com.adcolony.sdk.c) null);
        return true;
    }

    boolean b(h0 h0Var) {
        String h2 = c0.h(h0Var.a(), "id");
        AdColonyAdViewListener remove = this.f307d.remove(h2);
        if (remove == null) {
            a(h0Var.b(), h2);
            return false;
        }
        this.f308e.put(h2, remove);
        z0.c(this.f304a.remove(h2));
        Context a2 = com.adcolony.sdk.a.a();
        if (a2 == null) {
            a(remove);
            return false;
        }
        z0.b(new k(a2, h0Var, remove, h2));
        return true;
    }

    boolean c(h0 h0Var) {
        Context a2 = com.adcolony.sdk.a.a();
        if (a2 == null) {
            return false;
        }
        f1 a3 = h0Var.a();
        String h2 = c0.h(a3, "ad_session_id");
        com.adcolony.sdk.c cVar = new com.adcolony.sdk.c(a2.getApplicationContext(), h2);
        cVar.j(h0Var);
        this.f305b.put(h2, cVar);
        if (c0.d(a3, "width") == 0) {
            AdColonyInterstitial adColonyInterstitial = this.f306c.get(h2);
            if (adColonyInterstitial == null) {
                a(h0Var.b(), h2);
                return false;
            }
            adColonyInterstitial.a(cVar);
        } else {
            cVar.c(false);
        }
        f1 b2 = c0.b();
        c0.b(b2, "success", true);
        h0Var.a(b2).c();
        return true;
    }

    boolean e(h0 h0Var) {
        f1 a2 = h0Var.a();
        String h2 = c0.h(a2, "id");
        if (c0.d(a2, "type") != 0) {
            return true;
        }
        AdColonyInterstitial remove = this.f306c.remove(h2);
        if (com.adcolony.sdk.a.c() && remove != null && remove.p()) {
            z0.b(new j(this));
            return true;
        }
        a(h0Var.b(), h2);
        return true;
    }

    boolean a(h0 h0Var) {
        String h2 = c0.h(h0Var.a(), "id");
        AdColonyAdViewListener remove = this.f307d.remove(h2);
        if (remove == null) {
            a(h0Var.b(), h2);
            return false;
        }
        z0.c(this.f304a.remove(h2));
        a(remove);
        return true;
    }

    Map<String, AdColonyAdView> d() {
        return this.f309f;
    }

    void a() {
        for (AdColonyInterstitial adColonyInterstitial : this.f306c.values()) {
            if (adColonyInterstitial != null && adColonyInterstitial.m()) {
                adColonyInterstitial.e("Controller was reloaded and current ad was closed");
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(AdColonyAdViewListener adColonyAdViewListener) {
        z0.b(new n(this, adColonyAdViewListener));
    }

    private void a(AdColonyInterstitial adColonyInterstitial) {
        adColonyInterstitial.q();
        if (com.adcolony.sdk.a.c()) {
            return;
        }
        new e0.a().a("RequestNotFilled called due to a missing context. ").a("Interstitial with adSessionId(" + adColonyInterstitial.b() + ").").a(e0.f366i);
    }

    List<AdColonyInterstitial> g() {
        ArrayList arrayList = new ArrayList();
        for (AdColonyInterstitial adColonyInterstitial : f().values()) {
            if (!adColonyInterstitial.isExpired()) {
                arrayList.add(adColonyInterstitial);
            }
        }
        return arrayList;
    }

    void b() {
        HashSet hashSet = new HashSet();
        synchronized (this.f310g) {
            Iterator<String> it = this.f308e.keySet().iterator();
            while (it.hasNext()) {
                AdColonyAdViewListener remove = this.f308e.remove(it.next());
                if (remove != null) {
                    hashSet.add(remove);
                }
            }
            Iterator<String> it2 = this.f307d.keySet().iterator();
            while (it2.hasNext()) {
                AdColonyAdViewListener remove2 = this.f307d.remove(it2.next());
                if (remove2 != null) {
                    hashSet.add(remove2);
                }
            }
        }
        Iterator it3 = hashSet.iterator();
        while (it3.hasNext()) {
            a((AdColonyAdViewListener) it3.next());
        }
        for (String str : this.f306c.keySet()) {
            AdColonyInterstitial adColonyInterstitial = this.f306c.get(str);
            if (adColonyInterstitial != null && adColonyInterstitial.l()) {
                this.f306c.remove(str);
                a(adColonyInterstitial);
            }
        }
    }

    ConcurrentHashMap<String, AdColonyAdViewListener> e() {
        return this.f307d;
    }

    void a(String str, AdColonyAdViewListener adColonyAdViewListener, AdColonyAdSize adColonyAdSize, AdColonyAdOptions adColonyAdOptions, long j2) {
        f1 f1Var;
        String a2 = z0.a();
        float s2 = com.adcolony.sdk.a.b().n().s();
        f1 b2 = c0.b();
        c0.a(b2, AdColonyAdapterUtils.KEY_ZONE_ID, str);
        c0.b(b2, "type", 1);
        c0.b(b2, "width_pixels", (int) (adColonyAdSize.getWidth() * s2));
        c0.b(b2, "height_pixels", (int) (adColonyAdSize.getHeight() * s2));
        c0.b(b2, "width", adColonyAdSize.getWidth());
        c0.b(b2, "height", adColonyAdSize.getHeight());
        c0.a(b2, "id", a2);
        if (adColonyAdOptions != null && (f1Var = adColonyAdOptions.f67d) != null) {
            c0.a(b2, "options", f1Var);
        }
        adColonyAdViewListener.a(str);
        adColonyAdViewListener.a(adColonyAdSize);
        this.f307d.put(a2, adColonyAdViewListener);
        this.f304a.put(a2, new o(a2, str, j2));
        new h0("AdSession.on_request", 1, b2).c();
        z0.a(this.f304a.get(a2), j2);
    }

    HashMap<String, com.adcolony.sdk.c> c() {
        return this.f305b;
    }

    ConcurrentHashMap<String, AdColonyInterstitial> f() {
        return this.f306c;
    }

    void a(String str, AdColonyInterstitialListener adColonyInterstitialListener, AdColonyAdOptions adColonyAdOptions, long j2) {
        String a2 = z0.a();
        com.adcolony.sdk.k b2 = com.adcolony.sdk.a.b();
        AdColonyInterstitial adColonyInterstitial = new AdColonyInterstitial(a2, adColonyInterstitialListener, str);
        f1 b3 = c0.b();
        c0.a(b3, AdColonyAdapterUtils.KEY_ZONE_ID, str);
        c0.b(b3, "fullscreen", true);
        Rect w2 = b2.n().w();
        c0.b(b3, "width", w2.width());
        c0.b(b3, "height", w2.height());
        c0.b(b3, "type", 0);
        c0.a(b3, "id", a2);
        if (adColonyAdOptions != null && adColonyAdOptions.f67d != null) {
            adColonyInterstitial.a(adColonyAdOptions);
            c0.a(b3, "options", adColonyAdOptions.f67d);
        }
        this.f306c.put(a2, adColonyInterstitial);
        this.f304a.put(a2, new p(a2, str, j2));
        new h0("AdSession.on_request", 1, b3).c();
        z0.a(this.f304a.get(a2), j2);
    }

    void a(Context context, f1 f1Var, String str) {
        h0 h0Var = new h0("AdSession.finish_fullscreen_ad", 0);
        c0.b(f1Var, "status", 1);
        h0Var.b(f1Var);
        new e0.a().a(str).a(e0.f365h);
        ((com.adcolony.sdk.b) context).a(h0Var);
    }

    void a(b1 b1Var, String str, com.adcolony.sdk.c cVar) {
        z0.b(new r(str, b1Var, cVar));
    }

    void a(com.adcolony.sdk.c cVar) {
        z0.b(new s(this, cVar));
        AdColonyAdView adColonyAdView = this.f309f.get(cVar.a());
        if (adColonyAdView == null || adColonyAdView.d()) {
            this.f305b.remove(cVar.a());
            cVar.y = null;
        }
    }

    boolean h(h0 h0Var) {
        String h2 = c0.h(h0Var.a(), "id");
        AdColonyInterstitial remove = this.f306c.remove(h2);
        if ((remove == null ? null : remove.getListener()) == null) {
            a(h0Var.b(), h2);
            return false;
        }
        z0.c(this.f304a.remove(h2));
        a(remove);
        return true;
    }

    void a(String str, String str2) {
        new e0.a().a("Message '").a(str).a("' sent with invalid id: ").a(str2).a(e0.f365h);
    }

    AdColonyAdView a(String str) {
        AdColonyAdView remove;
        synchronized (this.f310g) {
            remove = this.f309f.remove(str);
        }
        return remove;
    }
}
