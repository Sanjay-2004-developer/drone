package com.adcolony.sdk;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import androidx.work.PeriodicWorkRequest;
import com.adcolony.adcolonysdk.BuildConfig;
import com.adcolony.sdk.AdColonyAdView;
import com.adcolony.sdk.AdColonyInterstitial;
import com.adcolony.sdk.e0;
import com.adcolony.sdk.o;
import com.adcolony.sdk.s;
import com.adcolony.sdk.v;
import com.applovin.sdk.AppLovinEventTypes;
import com.google.ads.mediation.adcolony.AdColonyAdapterUtils;
import com.iab.omid.library.adcolony.Omid;
import com.iab.omid.library.adcolony.adsession.Partner;
import com.mbridge.msdk.interstitial.view.MBInterstitialActivity;
import com.vungle.ads.internal.ui.AdActivity;
import java.io.File;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;

/* loaded from: classes.dex */
class k {
    static String Z = "https://adc3-launch.adcolony.com/v4/launch";
    private static volatile String a0 = "";
    private boolean A;
    private boolean B;
    private boolean C;
    private boolean E;
    private boolean F;
    private boolean G;
    private boolean H;
    private boolean I;
    private boolean J;
    private boolean K;
    private boolean L;
    private int M;
    private Application.ActivityLifecycleCallbacks O;
    private boolean T;
    private int X;

    /* renamed from: a, reason: collision with root package name */
    private i0 f437a;

    /* renamed from: b, reason: collision with root package name */
    private com.adcolony.sdk.t f438b;

    /* renamed from: c, reason: collision with root package name */
    private t0 f439c;

    /* renamed from: d, reason: collision with root package name */
    private com.adcolony.sdk.d f440d;

    /* renamed from: e, reason: collision with root package name */
    private com.adcolony.sdk.r f441e;

    /* renamed from: f, reason: collision with root package name */
    private com.adcolony.sdk.w f442f;

    /* renamed from: g, reason: collision with root package name */
    private x0 f443g;

    /* renamed from: h, reason: collision with root package name */
    private v0 f444h;

    /* renamed from: i, reason: collision with root package name */
    private g0 f445i;

    /* renamed from: j, reason: collision with root package name */
    private com.adcolony.sdk.q f446j;

    /* renamed from: k, reason: collision with root package name */
    private m0 f447k;

    /* renamed from: l, reason: collision with root package name */
    private com.adcolony.sdk.c f448l;

    /* renamed from: m, reason: collision with root package name */
    private com.adcolony.sdk.z f449m;

    /* renamed from: n, reason: collision with root package name */
    private AdColonyAdView f450n;

    /* renamed from: o, reason: collision with root package name */
    private AdColonyInterstitial f451o;

    /* renamed from: p, reason: collision with root package name */
    private AdColonyRewardListener f452p;

    /* renamed from: r, reason: collision with root package name */
    private AdColonyAppOptions f454r;

    /* renamed from: s, reason: collision with root package name */
    private h0 f455s;
    private f1 t;
    private String w;
    private String x;
    private String y;

    /* renamed from: q, reason: collision with root package name */
    private HashMap<String, AdColonyCustomMessageListener> f453q = new HashMap<>();
    private HashMap<String, AdColonyZone> u = new HashMap<>();
    private HashMap<Integer, c1> v = new HashMap<>();
    private String z = "";
    private com.adcolony.sdk.f D = new com.adcolony.sdk.f();
    private int N = 1;
    private Partner P = null;
    private f1 Q = new f1();
    private long R = 500;
    private long S = 500;
    private long U = 20000;
    private long V = PeriodicWorkRequest.MIN_PERIODIC_FLEX_MILLIS;
    private long W = MBInterstitialActivity.WEB_LOAD_TIME;
    private boolean Y = false;

    class a implements j0 {
        a(k kVar) {
        }

        @Override // com.adcolony.sdk.j0
        public void a(h0 h0Var) {
            f1 b2 = c0.b();
            c0.b(b2, "crc32", z0.a(c0.h(h0Var.a(), "data")));
            h0Var.a(b2).c();
        }
    }

    class a0 implements j0 {
        a0() {
        }

        @Override // com.adcolony.sdk.j0
        public void a(h0 h0Var) {
            k.this.a(true, true);
        }
    }

    class b implements j0 {
        b(k kVar) {
        }

        @Override // com.adcolony.sdk.j0
        public void a(h0 h0Var) {
            int d2 = c0.d(h0Var.a(), "number");
            f1 b2 = c0.b();
            c0.a(b2, "uuids", z0.a(d2));
            h0Var.a(b2).c();
        }
    }

    class b0 implements j0 {
        b0(k kVar) {
        }

        @Override // com.adcolony.sdk.j0
        public void a(h0 h0Var) {
            f1 b2 = c0.b();
            c0.a(b2, "sha1", z0.b(c0.h(h0Var.a(), "data")));
            h0Var.a(b2).c();
        }
    }

    class c implements j0 {

        class a implements com.adcolony.sdk.y<String> {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ h0 f458a;

            a(h0 h0Var) {
                this.f458a = h0Var;
            }

            @Override // com.adcolony.sdk.y
            public void a(String str) {
                f1 b2 = c0.b();
                c0.a(b2, "advertiser_id", k.this.n().f());
                c0.b(b2, "limit_ad_tracking", k.this.n().A());
                this.f458a.a(b2).c();
            }

            @Override // com.adcolony.sdk.y
            public void a(Throwable th) {
                new e0.a().a("Device.query_advertiser_info").a(" failed with error: ").a(Log.getStackTraceString(th)).a(e0.f364g);
            }
        }

        c() {
        }

        @Override // com.adcolony.sdk.j0
        public void a(h0 h0Var) {
            k.this.n().a(com.adcolony.sdk.a.a(), new a(h0Var));
        }
    }

    class d implements j0 {
        d() {
        }

        @Override // com.adcolony.sdk.j0
        public void a(h0 h0Var) {
            s0 a2 = k.this.q().a();
            k.this.n().c(c0.h(h0Var.a(), "version"));
            if (a2 != null) {
                a2.e(k.this.n().o());
            }
        }
    }

    class e implements j0 {
        e() {
        }

        @Override // com.adcolony.sdk.j0
        public void a(h0 h0Var) {
            k.this.Q = c0.f(h0Var.a(), "signals");
        }
    }

    class f implements j0 {

        class a implements com.adcolony.sdk.x<o.b> {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ h0 f463a;

            a(f fVar, h0 h0Var) {
                this.f463a = h0Var;
            }

            @Override // com.adcolony.sdk.x
            public void a(o.b bVar) {
                f1 b2 = c0.b();
                if (bVar != null) {
                    c0.a(b2, "odt", bVar.b());
                }
                this.f463a.a(b2).c();
            }
        }

        f() {
        }

        @Override // com.adcolony.sdk.j0
        public void a(h0 h0Var) {
            if (k.this.G()) {
                o0.c().a(new a(this, h0Var), k.this.g());
                return;
            }
            o.b b2 = o0.c().b();
            f1 b3 = c0.b();
            if (b2 != null) {
                c0.a(b3, "odt", b2.b());
            }
            h0Var.a(b3).c();
        }
    }

    class g implements j0 {
        g(k kVar) {
        }

        @Override // com.adcolony.sdk.j0
        public void a(h0 h0Var) {
            o0.c().a();
        }
    }

    class h implements j0 {
        h() {
        }

        @Override // com.adcolony.sdk.j0
        public void a(h0 h0Var) {
            k.this.f449m.a(h0Var);
        }
    }

    class i implements Runnable {
        i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Context a2 = com.adcolony.sdk.a.a();
            if (!k.this.L && a2 != null) {
                try {
                    Omid.activate(a2.getApplicationContext());
                    k.this.L = true;
                } catch (IllegalArgumentException unused) {
                    new e0.a().a("IllegalArgumentException when activating Omid").a(e0.f366i);
                    k.this.L = false;
                }
            }
            if (k.this.L && k.this.P == null) {
                try {
                    k.this.P = Partner.createPartner("AdColony", "4.8.0");
                } catch (IllegalArgumentException unused2) {
                    new e0.a().a("IllegalArgumentException when creating Omid Partner").a(e0.f366i);
                    k.this.L = false;
                }
            }
        }
    }

    class j implements Runnable {

        class a implements s.a {
            a() {
            }

            @Override // com.adcolony.sdk.s.a
            public void a(com.adcolony.sdk.s sVar, h0 h0Var, Map<String, List<String>> map) {
                k.this.a(sVar);
            }
        }

        j() {
        }

        @Override // java.lang.Runnable
        public void run() {
            f1 b2 = c0.b();
            c0.a(b2, "url", k.Z);
            c0.a(b2, "content_type", com.ironsource.sdk.constants.b.J);
            c0.a(b2, AppLovinEventTypes.USER_VIEWED_CONTENT, k.this.n().t().toString());
            c0.a(b2, "url", k.Z);
            if (k.this.Y) {
                f1 b3 = c0.b();
                c0.a(b3, AdActivity.REQUEST_KEY_EXTRA, BuildConfig.LAUNCH_REQ_DICT_ID);
                c0.a(b3, com.ironsource.mediationsdk.utils.n.Y1, BuildConfig.LAUNCH_RESP_DICT_ID);
                c0.a(b2, "dictionaries_mapping", b3);
            }
            k.this.f438b.a(new com.adcolony.sdk.s(new h0("WebServices.post", 0, b2), new a()));
        }
    }

    /* renamed from: com.adcolony.sdk.k$k, reason: collision with other inner class name */
    class C0009k implements v.c {
        C0009k(k kVar) {
        }

        @Override // com.adcolony.sdk.v.c
        public void a() {
            o0.c().d();
        }
    }

    class l implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f468a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ h0 f469b;

        l(Context context, h0 h0Var) {
            this.f468a = context;
            this.f469b = h0Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.adcolony.sdk.j a2 = com.adcolony.sdk.j.a(this.f468a.getApplicationContext(), this.f469b);
            k.this.v.put(Integer.valueOf(a2.getAdc3ModuleId()), a2);
        }
    }

    class m implements Runnable {
        m() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (com.adcolony.sdk.a.b().x().f()) {
                k.this.K();
            }
        }
    }

    class n implements s.a {
        n() {
        }

        @Override // com.adcolony.sdk.s.a
        public void a(com.adcolony.sdk.s sVar, h0 h0Var, Map<String, List<String>> map) {
            k.this.N();
        }
    }

    class o implements Runnable {
        o() {
        }

        @Override // java.lang.Runnable
        public void run() {
            k.this.L();
        }
    }

    class p implements AdColonyInterstitial.f {
        p() {
        }

        @Override // com.adcolony.sdk.AdColonyInterstitial.f
        public void a() {
            k.this.b();
        }
    }

    class q implements AdColonyAdView.c {
        q() {
        }

        @Override // com.adcolony.sdk.AdColonyAdView.c
        public void a() {
            k.this.b();
        }
    }

    class r implements com.adcolony.sdk.x<n0> {
        r(k kVar) {
        }

        @Override // com.adcolony.sdk.x
        public void a(n0 n0Var) {
            o0.c().a(n0Var);
        }
    }

    class s implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ h0 f476a;

        s(h0 h0Var) {
            this.f476a = h0Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            k.this.f452p.onReward(new AdColonyReward(this.f476a));
        }
    }

    class t implements Application.ActivityLifecycleCallbacks {

        /* renamed from: a, reason: collision with root package name */
        private final Set<Integer> f478a = new HashSet();

        t() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            if (!k.this.f439c.f()) {
                k.this.f439c.c(true);
            }
            com.adcolony.sdk.a.a(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            com.adcolony.sdk.a.f157d = false;
            k.this.f439c.d(false);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            ScheduledExecutorService scheduledExecutorService;
            this.f478a.add(Integer.valueOf(activity.hashCode()));
            com.adcolony.sdk.a.f157d = true;
            com.adcolony.sdk.a.a(activity);
            s0 a2 = k.this.q().a();
            Context a3 = com.adcolony.sdk.a.a();
            if (a3 == null || !k.this.f439c.e() || !(a3 instanceof com.adcolony.sdk.b) || ((com.adcolony.sdk.b) a3).f207d) {
                com.adcolony.sdk.a.a(activity);
                if (k.this.f455s != null) {
                    if (!Objects.equals(c0.h(k.this.f455s.a(), "m_origin"), "")) {
                        k.this.f455s.a(k.this.f455s.a()).c();
                    }
                    k.this.f455s = null;
                }
                k.this.B = false;
                k.this.f439c.g(false);
                if (k.this.E && !k.this.f439c.f()) {
                    k.this.f439c.c(true);
                }
                k.this.f439c.d(true);
                k.this.f441e.c();
                if (a2 == null || (scheduledExecutorService = a2.f628b) == null || scheduledExecutorService.isShutdown() || a2.f628b.isTerminated()) {
                    AdColony.a(activity, com.adcolony.sdk.a.b().f454r);
                }
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            k.this.f439c.e(true);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            this.f478a.remove(Integer.valueOf(activity.hashCode()));
            if (this.f478a.isEmpty()) {
                k.this.f439c.e(false);
            }
        }
    }

    class u implements j0 {
        u() {
        }

        @Override // com.adcolony.sdk.j0
        public void a(h0 h0Var) {
            k.this.c(h0Var);
        }
    }

    class v implements j0 {
        v() {
        }

        @Override // com.adcolony.sdk.j0
        public void a(h0 h0Var) {
            k.this.a(h0Var);
        }
    }

    class w implements j0 {
        w() {
        }

        @Override // com.adcolony.sdk.j0
        public void a(h0 h0Var) {
            s0 a2 = k.this.q().a();
            k.this.D.a(true);
            if (k.this.J) {
                f1 b2 = c0.b();
                f1 b3 = c0.b();
                c0.a(b3, "app_version", z0.c());
                c0.a(b2, "app_bundle_info", b3);
                new h0("AdColony.on_update", 1, b2).c();
                k.this.J = false;
            }
            if (k.this.K) {
                new h0("AdColony.on_install", 1).c();
            }
            f1 a3 = h0Var.a();
            if (a2 != null) {
                a2.f(c0.h(a3, "app_session_id"));
            }
            if (AdColonyEventTracker.a()) {
                AdColonyEventTracker.b();
            }
            Integer i2 = a3.i("base_download_threads");
            if (i2 != null) {
                k.this.f438b.a(i2.intValue());
            }
            Integer i3 = a3.i("concurrent_requests");
            if (i3 != null) {
                k.this.f438b.b(i3.intValue());
            }
            Integer i4 = a3.i("threads_keep_alive_time");
            if (i4 != null) {
                k.this.f438b.c(i4.intValue());
            }
            double h2 = a3.h("thread_pool_scaling_factor");
            if (!Double.isNaN(h2)) {
                k.this.f438b.a(h2);
            }
            k.this.f449m.b();
            k.this.M();
        }
    }

    class x implements j0 {
        x() {
        }

        @Override // com.adcolony.sdk.j0
        public void a(h0 h0Var) {
            k.this.b(h0Var);
        }
    }

    class y implements j0 {
        y() {
        }

        @Override // com.adcolony.sdk.j0
        public void a(h0 h0Var) {
            k.this.e(h0Var);
        }
    }

    class z implements j0 {
        z() {
        }

        @Override // com.adcolony.sdk.j0
        public void a(h0 h0Var) {
            k.this.f(h0Var);
        }
    }

    k() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K() {
        new Thread(new j()).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean L() {
        this.f437a.a();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M() {
        f1 b2 = c0.b();
        c0.a(b2, "type", "AdColony.on_configuration_completed");
        e1 e1Var = new e1();
        Iterator<String> it = C().keySet().iterator();
        while (it.hasNext()) {
            e1Var.b(it.next());
        }
        f1 b3 = c0.b();
        c0.a(b3, AdColonyAdapterUtils.KEY_ZONE_IDS, e1Var);
        c0.a(b2, "message", b3);
        new h0("CustomMessage.controller_send", 0, b2).c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void N() {
        if (!a(this.x) && !com.adcolony.sdk.l.H) {
            new e0.a().a("Downloaded controller sha1 does not match, retrying.").a(e0.f363f);
            S();
            return;
        }
        if (!this.F && !this.I) {
            z0.b(new o());
        }
        if (this.F && this.I) {
            Q();
        }
    }

    private void O() {
        Context a2 = com.adcolony.sdk.a.a();
        if (a2 == null || this.O != null) {
            return;
        }
        this.O = new t();
        (a2 instanceof Application ? (Application) a2 : ((Activity) a2).getApplication()).registerActivityLifecycleCallbacks(this.O);
    }

    private void S() {
        if (!com.adcolony.sdk.a.b().x().f()) {
            new e0.a().a("Max launch server download attempts hit, or AdColony is no longer").a(" active.").a(e0.f364g);
            return;
        }
        int i2 = this.M + 1;
        this.M = i2;
        this.N = Math.min(this.N * i2, 120);
        z0.a(new m(), this.N * 1000);
    }

    x0 A() {
        if (this.f443g == null) {
            x0 x0Var = new x0();
            this.f443g = x0Var;
            x0Var.a();
        }
        return this.f443g;
    }

    HashMap<Integer, c1> B() {
        return this.v;
    }

    HashMap<String, AdColonyZone> C() {
        return this.u;
    }

    boolean D() {
        return this.f454r != null;
    }

    boolean E() {
        return this.B;
    }

    boolean F() {
        return this.C;
    }

    boolean G() {
        return this.T;
    }

    boolean H() {
        return this.Y;
    }

    boolean I() {
        return this.D.a();
    }

    boolean J() {
        return this.A;
    }

    void P() {
        this.D.a(false);
        this.f440d.b();
        Object option = this.f454r.getOption("force_ad_id");
        if ((option instanceof String) && !((String) option).isEmpty()) {
            R();
        }
        AdColony.a(com.adcolony.sdk.a.a(), this.f454r);
        T();
        this.u.clear();
        this.f437a.a();
    }

    void Q() {
        this.X = 0;
        for (AdColonyInterstitial adColonyInterstitial : this.f440d.f().values()) {
            if (adColonyInterstitial.m()) {
                this.X++;
                adColonyInterstitial.a(new p());
            }
        }
        for (AdColonyAdView adColonyAdView : this.f440d.d().values()) {
            this.X++;
            adColonyAdView.setOnDestroyListenerOrCall(new q());
        }
        if (this.X == 0) {
            P();
        }
    }

    void R() {
        synchronized (this.f440d.f()) {
            Iterator<AdColonyInterstitial> it = this.f440d.f().values().iterator();
            while (it.hasNext()) {
                it.next().p();
            }
            this.f440d.f().clear();
        }
    }

    void T() {
        a(1);
        Iterator<c1> it = this.v.values().iterator();
        while (it.hasNext()) {
            this.f437a.b(it.next());
        }
        this.v.clear();
    }

    AdColonyAppOptions u() {
        if (this.f454r == null) {
            this.f454r = new AdColonyAppOptions();
        }
        return this.f454r;
    }

    String v() {
        return a0;
    }

    AdColonyRewardListener w() {
        return this.f452p;
    }

    t0 x() {
        if (this.f439c == null) {
            t0 t0Var = new t0();
            this.f439c = t0Var;
            t0Var.d();
        }
        return this.f439c;
    }

    long y() {
        return this.R;
    }

    v0 z() {
        if (this.f444h == null) {
            v0 v0Var = new v0();
            this.f444h = v0Var;
            v0Var.e();
        }
        return this.f444h;
    }

    String f() {
        return this.z;
    }

    long g() {
        return this.S;
    }

    long h() {
        return this.V;
    }

    long i() {
        return this.W;
    }

    AdColonyInterstitial j() {
        return this.f451o;
    }

    AdColonyAdView k() {
        return this.f450n;
    }

    com.adcolony.sdk.c l() {
        return this.f448l;
    }

    HashMap<String, AdColonyCustomMessageListener> m() {
        return this.f453q;
    }

    com.adcolony.sdk.q n() {
        if (this.f446j == null) {
            com.adcolony.sdk.q qVar = new com.adcolony.sdk.q();
            this.f446j = qVar;
            qVar.M();
        }
        return this.f446j;
    }

    com.adcolony.sdk.r o() {
        if (this.f441e == null) {
            this.f441e = new com.adcolony.sdk.r();
        }
        return this.f441e;
    }

    com.adcolony.sdk.w p() {
        if (this.f442f == null) {
            com.adcolony.sdk.w wVar = new com.adcolony.sdk.w();
            this.f442f = wVar;
            wVar.b();
        }
        return this.f442f;
    }

    g0 q() {
        if (this.f445i == null) {
            g0 g0Var = new g0();
            this.f445i = g0Var;
            g0Var.c();
        }
        return this.f445i;
    }

    i0 r() {
        if (this.f437a == null) {
            i0 i0Var = new i0();
            this.f437a = i0Var;
            i0Var.a();
        }
        return this.f437a;
    }

    m0 s() {
        if (this.f447k == null) {
            this.f447k = new m0();
        }
        return this.f447k;
    }

    Partner t() {
        return this.P;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f(h0 h0Var) {
        AdColonyZone adColonyZone;
        if (this.C) {
            return;
        }
        String h2 = c0.h(h0Var.a(), AdColonyAdapterUtils.KEY_ZONE_ID);
        if (this.u.containsKey(h2)) {
            adColonyZone = this.u.get(h2);
        } else {
            AdColonyZone adColonyZone2 = new AdColonyZone(h2);
            this.u.put(h2, adColonyZone2);
            adColonyZone = adColonyZone2;
        }
        adColonyZone.a(h0Var);
    }

    void d(h0 h0Var) {
        this.f455s = h0Var;
    }

    boolean e(h0 h0Var) {
        if (this.f452p == null) {
            return false;
        }
        z0.b(new s(h0Var));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean c(h0 h0Var) {
        Context a2 = com.adcolony.sdk.a.a();
        if (a2 == null) {
            return false;
        }
        try {
            int j2 = h0Var.a().j("id");
            if (j2 > 0) {
                a(j2);
            }
            z0.b(new l(a2, h0Var));
            return true;
        } catch (RuntimeException e2) {
            new e0.a().a(e2.toString() + ": during WebView initialization.").a(" Disabling AdColony.").a(e0.f365h);
            AdColony.disable();
            return false;
        }
    }

    void b(boolean z2) {
        this.D.a(false);
        this.C = z2;
    }

    void d(boolean z2) {
        this.E = z2;
    }

    long d() {
        return this.U;
    }

    void e(boolean z2) {
        this.A = z2;
    }

    f1 e() {
        return this.Q;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(h0 h0Var) {
        f1 b2 = this.f454r.b();
        c0.a(b2, "app_id", this.f454r.a());
        f1 b3 = c0.b();
        c0.a(b3, "options", b2);
        h0Var.a(b3).c();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x010f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    void a(com.adcolony.sdk.AdColonyAppOptions r5, boolean r6) {
        /*
            Method dump skipped, instructions count: 497
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adcolony.sdk.k.a(com.adcolony.sdk.AdColonyAppOptions, boolean):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        int i2 = this.X - 1;
        this.X = i2;
        if (i2 == 0) {
            P();
        }
    }

    private void b(f1 f1Var) {
        if (!com.adcolony.sdk.l.H) {
            f1 f2 = c0.f(f1Var, "logging");
            g0.f387h = c0.a(f2, "send_level", 1);
            g0.f385f = c0.b(f2, "log_private");
            g0.f386g = c0.a(f2, "print_level", 3);
            this.f445i.b(c0.a(f2, "modules"));
            this.f445i.c(c0.e(f2, "included_fields"));
        }
        f1 f3 = c0.f(f1Var, "metadata");
        n().a(f3);
        x().a(c0.d(f3, "session_timeout"));
        a0 = c0.h(f1Var, "pie");
        this.z = c0.h(c0.f(f1Var, "controller"), "version");
        this.R = c0.a(f3, "signals_timeout", this.R);
        this.S = c0.a(f3, "calculate_odt_timeout", this.S);
        this.T = c0.a(f3, "async_odt_query", this.T);
        this.U = c0.a(f3, "ad_request_timeout", this.U);
        this.V = c0.a(f3, "controller_heartbeat_interval", this.V);
        this.W = c0.a(f3, "controller_heartbeat_timeout", this.W);
        this.Y = c0.a(f3, "enable_compression", false);
        com.adcolony.sdk.v.a().a(f3.n("odt_config"), new r(this));
    }

    private boolean c(f1 f1Var) {
        if (f1Var == null) {
            return false;
        }
        try {
            try {
                f1 f2 = c0.f(f1Var, "controller");
                this.w = c0.h(f2, "url");
                this.x = c0.h(f2, "sha1");
                this.y = c0.h(f1Var, "status");
                b(f1Var);
                if (AdColonyEventTracker.a()) {
                    AdColonyEventTracker.b();
                }
            } catch (Exception unused) {
            }
        } catch (Exception unused2) {
            new File(this.f444h.a() + "026ae9c9824b3e483fa6c71fa88f57ae27816141").delete();
        }
        if (this.y.equals("disable") && !com.adcolony.sdk.l.H) {
            try {
                new File(this.f444h.a() + "7bf3a1e7bbd31e612eda3310c2cdb8075c43c6b5").delete();
            } catch (Exception unused3) {
            }
            new e0.a().a("Launch server response with disabled status. Disabling AdColony ").a("until next launch.").a(e0.f364g);
            AdColony.disable();
            return false;
        }
        if ((!this.w.equals("") && !this.y.equals("")) || com.adcolony.sdk.l.H) {
            return true;
        }
        new e0.a().a("Missing controller status or URL. Disabling AdColony until next ").a("launch.").a(e0.f366i);
        return false;
    }

    void b(AdColonyAppOptions adColonyAppOptions) {
        this.f454r = adColonyAppOptions;
    }

    void c(boolean z2) {
        this.B = z2;
    }

    com.adcolony.sdk.d c() {
        if (this.f440d == null) {
            com.adcolony.sdk.d dVar = new com.adcolony.sdk.d();
            this.f440d = dVar;
            dVar.h();
        }
        return this.f440d;
    }

    private boolean a(boolean z2) {
        return a(z2, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(boolean z2, boolean z3) {
        if (!com.adcolony.sdk.a.c()) {
            return false;
        }
        this.I = z3;
        this.F = z2;
        if (z2 && !z3) {
            if (!L()) {
                return false;
            }
            this.I = true;
        }
        K();
        return true;
    }

    private boolean a(f1 f1Var) {
        if (!this.F) {
            return true;
        }
        f1 f1Var2 = this.t;
        if (f1Var2 != null && c0.h(c0.f(f1Var2, "controller"), "sha1").equals(c0.h(c0.f(f1Var, "controller"), "sha1"))) {
            return false;
        }
        new e0.a().a("Controller sha1 does not match, downloading new controller.").a(e0.f364g);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(h0 h0Var) {
        a(c0.d(h0Var.a(), "id"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.adcolony.sdk.s sVar) {
        if (sVar.f624n) {
            f1 a2 = c0.a(sVar.f623m, "Parsing launch response");
            c0.a(a2, "sdkVersion", n().I());
            c0.j(a2, this.f444h.a() + "026ae9c9824b3e483fa6c71fa88f57ae27816141");
            if (!c(a2)) {
                if (this.F) {
                    return;
                }
                new e0.a().a("Incomplete or disabled launch server response. ").a("Disabling AdColony until next launch.").a(e0.f365h);
                b(true);
                return;
            }
            if (a(a2)) {
                f1 b2 = c0.b();
                c0.a(b2, "url", this.w);
                c0.a(b2, "filepath", this.f444h.a() + "7bf3a1e7bbd31e612eda3310c2cdb8075c43c6b5");
                this.f438b.a(new com.adcolony.sdk.s(new h0("WebServices.download", 0, b2), new n()));
            }
            this.t = a2;
            return;
        }
        S();
    }

    private boolean a(String str) {
        Context a2 = com.adcolony.sdk.a.a();
        if (a2 == null) {
            return false;
        }
        File file = new File(a2.getFilesDir().getAbsolutePath() + "/adc3/7bf3a1e7bbd31e612eda3310c2cdb8075c43c6b5");
        if (file.exists()) {
            return z0.a(str, file);
        }
        return false;
    }

    void a() {
        this.f440d.a();
        P();
    }

    void a(AdColonyAppOptions adColonyAppOptions) {
        this.D.a(false);
        this.f440d.b();
        R();
        AdColony.a(com.adcolony.sdk.a.a(), adColonyAppOptions);
        T();
        this.u.clear();
        this.f454r = adColonyAppOptions;
        this.f437a.a();
        a(true, true);
    }

    boolean a(k0 k0Var) {
        this.v.remove(Integer.valueOf(k0Var.getAdc3ModuleId()));
        return this.f437a.b(k0Var);
    }

    boolean a(int i2) {
        this.v.remove(Integer.valueOf(i2));
        return this.f437a.b(i2);
    }

    void a(AdColonyRewardListener adColonyRewardListener) {
        this.f452p = adColonyRewardListener;
    }

    void a(com.adcolony.sdk.c cVar) {
        this.f448l = cVar;
    }

    void a(AdColonyAdView adColonyAdView) {
        this.f450n = adColonyAdView;
    }

    void a(AdColonyInterstitial adColonyInterstitial) {
        this.f451o = adColonyInterstitial;
    }

    void a(long j2) {
        this.D.a(j2);
    }
}
