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
import com.adcolony.sdk.C0666e0;
import com.adcolony.sdk.C0688o;
import com.adcolony.sdk.C0702v;
import com.adcolony.sdk.RunnableC0696s;
import com.applovin.sdk.AppLovinEventTypes;
import com.google.ads.mediation.adcolony.AdColonyAdapterUtils;
import com.iab.omid.library.adcolony.Omid;
import com.iab.omid.library.adcolony.adsession.Partner;
import com.ironsource.mediationsdk.utils.C7152n;
import com.ironsource.sdk.constants.C7199b;
import com.mbridge.msdk.interstitial.view.MBInterstitialActivity;
import com.vungle.ads.internal.p424ui.AdActivity;
import java.io.File;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;

/* renamed from: com.adcolony.sdk.k */
/* loaded from: classes.dex */
class C0680k {

    /* renamed from: Z */
    static String f536Z = "https://adc3-launch.adcolony.com/v4/launch";

    /* renamed from: a0 */
    private static volatile String f537a0 = "";

    /* renamed from: A */
    private boolean f538A;

    /* renamed from: B */
    private boolean f539B;

    /* renamed from: C */
    private boolean f540C;

    /* renamed from: E */
    private boolean f542E;

    /* renamed from: F */
    private boolean f543F;

    /* renamed from: G */
    private boolean f544G;

    /* renamed from: H */
    private boolean f545H;

    /* renamed from: I */
    private boolean f546I;

    /* renamed from: J */
    private boolean f547J;

    /* renamed from: K */
    private boolean f548K;

    /* renamed from: L */
    private boolean f549L;

    /* renamed from: M */
    private int f550M;

    /* renamed from: O */
    private Application.ActivityLifecycleCallbacks f552O;

    /* renamed from: T */
    private boolean f557T;

    /* renamed from: X */
    private int f561X;

    /* renamed from: a */
    private C0677i0 f563a;

    /* renamed from: b */
    private C0698t f564b;

    /* renamed from: c */
    private C0699t0 f565c;

    /* renamed from: d */
    private C0662d f566d;

    /* renamed from: e */
    private C0694r f567e;

    /* renamed from: f */
    private C0704w f568f;

    /* renamed from: g */
    private C0707x0 f569g;

    /* renamed from: h */
    private C0703v0 f570h;

    /* renamed from: i */
    private C0672g0 f571i;

    /* renamed from: j */
    private C0692q f572j;

    /* renamed from: k */
    private C0685m0 f573k;

    /* renamed from: l */
    private C0659c f574l;

    /* renamed from: m */
    private C0710z f575m;

    /* renamed from: n */
    private AdColonyAdView f576n;

    /* renamed from: o */
    private AdColonyInterstitial f577o;

    /* renamed from: p */
    private AdColonyRewardListener f578p;

    /* renamed from: r */
    private AdColonyAppOptions f580r;

    /* renamed from: s */
    private C0675h0 f581s;

    /* renamed from: t */
    private C0670f1 f582t;

    /* renamed from: w */
    private String f585w;

    /* renamed from: x */
    private String f586x;

    /* renamed from: y */
    private String f587y;

    /* renamed from: q */
    private HashMap<String, AdColonyCustomMessageListener> f579q = new HashMap<>();

    /* renamed from: u */
    private HashMap<String, AdColonyZone> f583u = new HashMap<>();

    /* renamed from: v */
    private HashMap<Integer, C0661c1> f584v = new HashMap<>();

    /* renamed from: z */
    private String f588z = "";

    /* renamed from: D */
    private C0668f f541D = new C0668f();

    /* renamed from: N */
    private int f551N = 1;

    /* renamed from: P */
    private Partner f553P = null;

    /* renamed from: Q */
    private C0670f1 f554Q = new C0670f1();

    /* renamed from: R */
    private long f555R = 500;

    /* renamed from: S */
    private long f556S = 500;

    /* renamed from: U */
    private long f558U = 20000;

    /* renamed from: V */
    private long f559V = PeriodicWorkRequest.MIN_PERIODIC_FLEX_MILLIS;

    /* renamed from: W */
    private long f560W = MBInterstitialActivity.WEB_LOAD_TIME;

    /* renamed from: Y */
    private boolean f562Y = false;

    /* renamed from: com.adcolony.sdk.k$a */
    class a implements InterfaceC0679j0 {
        a(C0680k c0680k) {
        }

        @Override // com.adcolony.sdk.InterfaceC0679j0
        /* renamed from: a */
        public void mo174a(C0675h0 c0675h0) {
            C0670f1 m323b = C0660c0.m323b();
            C0660c0.m327b(m323b, "crc32", C0711z0.m1043a(C0660c0.m337h(c0675h0.m537a(), "data")));
            c0675h0.m538a(m323b).m541c();
        }
    }

    /* renamed from: com.adcolony.sdk.k$a0 */
    class a0 implements InterfaceC0679j0 {
        a0() {
        }

        @Override // com.adcolony.sdk.InterfaceC0679j0
        /* renamed from: a */
        public void mo174a(C0675h0 c0675h0) {
            C0680k.this.m589a(true, true);
        }
    }

    /* renamed from: com.adcolony.sdk.k$b */
    class b implements InterfaceC0679j0 {
        b(C0680k c0680k) {
        }

        @Override // com.adcolony.sdk.InterfaceC0679j0
        /* renamed from: a */
        public void mo174a(C0675h0 c0675h0) {
            int m333d = C0660c0.m333d(c0675h0.m537a(), "number");
            C0670f1 m323b = C0660c0.m323b();
            C0660c0.m318a(m323b, "uuids", C0711z0.m1045a(m333d));
            c0675h0.m538a(m323b).m541c();
        }
    }

    /* renamed from: com.adcolony.sdk.k$b0 */
    class b0 implements InterfaceC0679j0 {
        b0(C0680k c0680k) {
        }

        @Override // com.adcolony.sdk.InterfaceC0679j0
        /* renamed from: a */
        public void mo174a(C0675h0 c0675h0) {
            C0670f1 m323b = C0660c0.m323b();
            C0660c0.m320a(m323b, "sha1", C0711z0.m1068b(C0660c0.m337h(c0675h0.m537a(), "data")));
            c0675h0.m538a(m323b).m541c();
        }
    }

    /* renamed from: com.adcolony.sdk.k$c */
    class c implements InterfaceC0679j0 {

        /* renamed from: com.adcolony.sdk.k$c$a */
        class a implements InterfaceC0708y<String> {

            /* renamed from: a */
            final /* synthetic */ C0675h0 f591a;

            a(C0675h0 c0675h0) {
                this.f591a = c0675h0;
            }

            @Override // com.adcolony.sdk.InterfaceC0708y
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public void mo676a(String str) {
                C0670f1 m323b = C0660c0.m323b();
                C0660c0.m320a(m323b, "advertiser_id", C0680k.this.m663n().m833f());
                C0660c0.m329b(m323b, "limit_ad_tracking", C0680k.this.m663n().m798A());
                this.f591a.m538a(m323b).m541c();
            }

            @Override // com.adcolony.sdk.InterfaceC0708y
            /* renamed from: a */
            public void mo677a(Throwable th) {
                new C0666e0.a().m427a("Device.query_advertiser_info").m427a(" failed with error: ").m427a(Log.getStackTraceString(th)).m428a(C0666e0.f462g);
            }
        }

        c() {
        }

        @Override // com.adcolony.sdk.InterfaceC0679j0
        /* renamed from: a */
        public void mo174a(C0675h0 c0675h0) {
            C0680k.this.m663n().m817a(C0653a.m152a(), new a(c0675h0));
        }
    }

    /* renamed from: com.adcolony.sdk.k$d */
    class d implements InterfaceC0679j0 {
        d() {
        }

        @Override // com.adcolony.sdk.InterfaceC0679j0
        /* renamed from: a */
        public void mo174a(C0675h0 c0675h0) {
            C0697s0 m515a = C0680k.this.m666q().m515a();
            C0680k.this.m663n().m829c(C0660c0.m337h(c0675h0.m537a(), "version"));
            if (m515a != null) {
                m515a.m886e(C0680k.this.m663n().m842o());
            }
        }
    }

    /* renamed from: com.adcolony.sdk.k$e */
    class e implements InterfaceC0679j0 {
        e() {
        }

        @Override // com.adcolony.sdk.InterfaceC0679j0
        /* renamed from: a */
        public void mo174a(C0675h0 c0675h0) {
            C0680k.this.f554Q = C0660c0.m335f(c0675h0.m537a(), "signals");
        }
    }

    /* renamed from: com.adcolony.sdk.k$f */
    class f implements InterfaceC0679j0 {

        /* renamed from: com.adcolony.sdk.k$f$a */
        class a implements InterfaceC0706x<C0688o.b> {

            /* renamed from: a */
            final /* synthetic */ C0675h0 f596a;

            a(f fVar, C0675h0 c0675h0) {
                this.f596a = c0675h0;
            }

            @Override // com.adcolony.sdk.InterfaceC0706x
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public void mo678a(C0688o.b bVar) {
                C0670f1 m323b = C0660c0.m323b();
                if (bVar != null) {
                    C0660c0.m319a(m323b, "odt", bVar.m746b());
                }
                this.f596a.m538a(m323b).m541c();
            }
        }

        f() {
        }

        @Override // com.adcolony.sdk.InterfaceC0679j0
        /* renamed from: a */
        public void mo174a(C0675h0 c0675h0) {
            if (C0680k.this.m627G()) {
                C0689o0.m767c().m774a(new a(this, c0675h0), C0680k.this.m656g());
                return;
            }
            C0688o.b m775b = C0689o0.m767c().m775b();
            C0670f1 m323b = C0660c0.m323b();
            if (m775b != null) {
                C0660c0.m319a(m323b, "odt", m775b.m746b());
            }
            c0675h0.m538a(m323b).m541c();
        }
    }

    /* renamed from: com.adcolony.sdk.k$g */
    class g implements InterfaceC0679j0 {
        g(C0680k c0680k) {
        }

        @Override // com.adcolony.sdk.InterfaceC0679j0
        /* renamed from: a */
        public void mo174a(C0675h0 c0675h0) {
            C0689o0.m767c().m769a();
        }
    }

    /* renamed from: com.adcolony.sdk.k$h */
    class h implements InterfaceC0679j0 {
        h() {
        }

        @Override // com.adcolony.sdk.InterfaceC0679j0
        /* renamed from: a */
        public void mo174a(C0675h0 c0675h0) {
            C0680k.this.f575m.m1037a(c0675h0);
        }
    }

    /* renamed from: com.adcolony.sdk.k$i */
    class i implements Runnable {
        i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Context m152a = C0653a.m152a();
            if (!C0680k.this.f549L && m152a != null) {
                try {
                    Omid.activate(m152a.getApplicationContext());
                    C0680k.this.f549L = true;
                } catch (IllegalArgumentException unused) {
                    new C0666e0.a().m427a("IllegalArgumentException when activating Omid").m428a(C0666e0.f464i);
                    C0680k.this.f549L = false;
                }
            }
            if (C0680k.this.f549L && C0680k.this.f553P == null) {
                try {
                    C0680k.this.f553P = Partner.createPartner("AdColony", "4.8.0");
                } catch (IllegalArgumentException unused2) {
                    new C0666e0.a().m427a("IllegalArgumentException when creating Omid Partner").m428a(C0666e0.f464i);
                    C0680k.this.f549L = false;
                }
            }
        }
    }

    /* renamed from: com.adcolony.sdk.k$j */
    class j implements Runnable {

        /* renamed from: com.adcolony.sdk.k$j$a */
        class a implements RunnableC0696s.a {
            a() {
            }

            @Override // com.adcolony.sdk.RunnableC0696s.a
            /* renamed from: a */
            public void mo679a(RunnableC0696s runnableC0696s, C0675h0 c0675h0, Map<String, List<String>> map) {
                C0680k.this.m581a(runnableC0696s);
            }
        }

        j() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C0670f1 m323b = C0660c0.m323b();
            C0660c0.m320a(m323b, "url", C0680k.f536Z);
            C0660c0.m320a(m323b, "content_type", C7199b.f17714J);
            C0660c0.m320a(m323b, AppLovinEventTypes.USER_VIEWED_CONTENT, C0680k.this.m663n().m847t().toString());
            C0660c0.m320a(m323b, "url", C0680k.f536Z);
            if (C0680k.this.f562Y) {
                C0670f1 m323b2 = C0660c0.m323b();
                C0660c0.m320a(m323b2, AdActivity.REQUEST_KEY_EXTRA, BuildConfig.LAUNCH_REQ_DICT_ID);
                C0660c0.m320a(m323b2, C7152n.f16851Y1, BuildConfig.LAUNCH_RESP_DICT_ID);
                C0660c0.m319a(m323b, "dictionaries_mapping", m323b2);
            }
            C0680k.this.f564b.m892a(new RunnableC0696s(new C0675h0("WebServices.post", 0, m323b), new a()));
        }
    }

    /* renamed from: com.adcolony.sdk.k$k */
    class k implements C0702v.c {
        k(C0680k c0680k) {
        }

        @Override // com.adcolony.sdk.C0702v.c
        /* renamed from: a */
        public void mo680a() {
            C0689o0.m767c().m776d();
        }
    }

    /* renamed from: com.adcolony.sdk.k$l */
    class l implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Context f601a;

        /* renamed from: b */
        final /* synthetic */ C0675h0 f602b;

        l(Context context, C0675h0 c0675h0) {
            this.f601a = context;
            this.f602b = c0675h0;
        }

        @Override // java.lang.Runnable
        public void run() {
            C0678j m568a = C0678j.m568a(this.f601a.getApplicationContext(), this.f602b);
            C0680k.this.f584v.put(Integer.valueOf(m568a.getAdc3ModuleId()), m568a);
        }
    }

    /* renamed from: com.adcolony.sdk.k$m */
    class m implements Runnable {
        m() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C0653a.m159b().m673x().m913f()) {
                C0680k.this.m571K();
            }
        }
    }

    /* renamed from: com.adcolony.sdk.k$n */
    class n implements RunnableC0696s.a {
        n() {
        }

        @Override // com.adcolony.sdk.RunnableC0696s.a
        /* renamed from: a */
        public void mo679a(RunnableC0696s runnableC0696s, C0675h0 c0675h0, Map<String, List<String>> map) {
            C0680k.this.m574N();
        }
    }

    /* renamed from: com.adcolony.sdk.k$o */
    class o implements Runnable {
        o() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C0680k.this.m572L();
        }
    }

    /* renamed from: com.adcolony.sdk.k$p */
    class p implements AdColonyInterstitial.InterfaceC0651f {
        p() {
        }

        @Override // com.adcolony.sdk.AdColonyInterstitial.InterfaceC0651f
        /* renamed from: a */
        public void mo141a() {
            C0680k.this.m591b();
        }
    }

    /* renamed from: com.adcolony.sdk.k$q */
    class q implements AdColonyAdView.InterfaceC0644c {
        q() {
        }

        @Override // com.adcolony.sdk.AdColonyAdView.InterfaceC0644c
        /* renamed from: a */
        public void mo79a() {
            C0680k.this.m591b();
        }
    }

    /* renamed from: com.adcolony.sdk.k$r */
    class r implements InterfaceC0706x<C0687n0> {
        r(C0680k c0680k) {
        }

        @Override // com.adcolony.sdk.InterfaceC0706x
        /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public void mo678a(C0687n0 c0687n0) {
            C0689o0.m767c().m771a(c0687n0);
        }
    }

    /* renamed from: com.adcolony.sdk.k$s */
    class s implements Runnable {

        /* renamed from: a */
        final /* synthetic */ C0675h0 f609a;

        s(C0675h0 c0675h0) {
            this.f609a = c0675h0;
        }

        @Override // java.lang.Runnable
        public void run() {
            C0680k.this.f578p.onReward(new AdColonyReward(this.f609a));
        }
    }

    /* renamed from: com.adcolony.sdk.k$t */
    class t implements Application.ActivityLifecycleCallbacks {

        /* renamed from: a */
        private final Set<Integer> f611a = new HashSet();

        t() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            if (!C0680k.this.f565c.m913f()) {
                C0680k.this.f565c.m907c(true);
            }
            C0653a.m154a(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            C0653a.f209d = false;
            C0680k.this.f565c.m909d(false);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            ScheduledExecutorService scheduledExecutorService;
            this.f611a.add(Integer.valueOf(activity.hashCode()));
            C0653a.f209d = true;
            C0653a.m154a(activity);
            C0697s0 m515a = C0680k.this.m666q().m515a();
            Context m152a = C0653a.m152a();
            if (m152a == null || !C0680k.this.f565c.m911e() || !(m152a instanceof ActivityC0656b) || ((ActivityC0656b) m152a).f284d) {
                C0653a.m154a(activity);
                if (C0680k.this.f581s != null) {
                    if (!Objects.equals(C0660c0.m337h(C0680k.this.f581s.m537a(), "m_origin"), "")) {
                        C0680k.this.f581s.m538a(C0680k.this.f581s.m537a()).m541c();
                    }
                    C0680k.this.f581s = null;
                }
                C0680k.this.f539B = false;
                C0680k.this.f565c.m914g(false);
                if (C0680k.this.f542E && !C0680k.this.f565c.m913f()) {
                    C0680k.this.f565c.m907c(true);
                }
                C0680k.this.f565c.m909d(true);
                C0680k.this.f567e.m869c();
                if (m515a == null || (scheduledExecutorService = m515a.f771b) == null || scheduledExecutorService.isShutdown() || m515a.f771b.isTerminated()) {
                    AdColony.m56a(activity, C0653a.m159b().f580r);
                }
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            C0680k.this.f565c.m910e(true);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            this.f611a.remove(Integer.valueOf(activity.hashCode()));
            if (this.f611a.isEmpty()) {
                C0680k.this.f565c.m910e(false);
            }
        }
    }

    /* renamed from: com.adcolony.sdk.k$u */
    class u implements InterfaceC0679j0 {
        u() {
        }

        @Override // com.adcolony.sdk.InterfaceC0679j0
        /* renamed from: a */
        public void mo174a(C0675h0 c0675h0) {
            C0680k.this.m598c(c0675h0);
        }
    }

    /* renamed from: com.adcolony.sdk.k$v */
    class v implements InterfaceC0679j0 {
        v() {
        }

        @Override // com.adcolony.sdk.InterfaceC0679j0
        /* renamed from: a */
        public void mo174a(C0675h0 c0675h0) {
            C0680k.this.m579a(c0675h0);
        }
    }

    /* renamed from: com.adcolony.sdk.k$w */
    class w implements InterfaceC0679j0 {
        w() {
        }

        @Override // com.adcolony.sdk.InterfaceC0679j0
        /* renamed from: a */
        public void mo174a(C0675h0 c0675h0) {
            C0697s0 m515a = C0680k.this.m666q().m515a();
            C0680k.this.f541D.m443a(true);
            if (C0680k.this.f547J) {
                C0670f1 m323b = C0660c0.m323b();
                C0670f1 m323b2 = C0660c0.m323b();
                C0660c0.m320a(m323b2, "app_version", C0711z0.m1074c());
                C0660c0.m319a(m323b, "app_bundle_info", m323b2);
                new C0675h0("AdColony.on_update", 1, m323b).m541c();
                C0680k.this.f547J = false;
            }
            if (C0680k.this.f548K) {
                new C0675h0("AdColony.on_install", 1).m541c();
            }
            C0670f1 m537a = c0675h0.m537a();
            if (m515a != null) {
                m515a.m887f(C0660c0.m337h(m537a, "app_session_id"));
            }
            if (AdColonyEventTracker.m96a()) {
                AdColonyEventTracker.m98b();
            }
            Integer m486i = m537a.m486i("base_download_threads");
            if (m486i != null) {
                C0680k.this.f564b.m891a(m486i.intValue());
            }
            Integer m486i2 = m537a.m486i("concurrent_requests");
            if (m486i2 != null) {
                C0680k.this.f564b.m893b(m486i2.intValue());
            }
            Integer m486i3 = m537a.m486i("threads_keep_alive_time");
            if (m486i3 != null) {
                C0680k.this.f564b.m894c(m486i3.intValue());
            }
            double m485h = m537a.m485h("thread_pool_scaling_factor");
            if (!Double.isNaN(m485h)) {
                C0680k.this.f564b.m890a(m485h);
            }
            C0680k.this.f575m.m1038b();
            C0680k.this.m573M();
        }
    }

    /* renamed from: com.adcolony.sdk.k$x */
    class x implements InterfaceC0679j0 {
        x() {
        }

        @Override // com.adcolony.sdk.InterfaceC0679j0
        /* renamed from: a */
        public void mo174a(C0675h0 c0675h0) {
            C0680k.this.m593b(c0675h0);
        }
    }

    /* renamed from: com.adcolony.sdk.k$y */
    class y implements InterfaceC0679j0 {
        y() {
        }

        @Override // com.adcolony.sdk.InterfaceC0679j0
        /* renamed from: a */
        public void mo174a(C0675h0 c0675h0) {
            C0680k.this.m654e(c0675h0);
        }
    }

    /* renamed from: com.adcolony.sdk.k$z */
    class z implements InterfaceC0679j0 {
        z() {
        }

        @Override // com.adcolony.sdk.InterfaceC0679j0
        /* renamed from: a */
        public void mo174a(C0675h0 c0675h0) {
            C0680k.this.m605f(c0675h0);
        }
    }

    C0680k() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: K */
    public void m571K() {
        new Thread(new j()).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: L */
    public boolean m572L() {
        this.f563a.m555a();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: M */
    public void m573M() {
        C0670f1 m323b = C0660c0.m323b();
        C0660c0.m320a(m323b, "type", "AdColony.on_configuration_completed");
        C0667e1 c0667e1 = new C0667e1();
        Iterator<String> it = m623C().keySet().iterator();
        while (it.hasNext()) {
            c0667e1.m435b(it.next());
        }
        C0670f1 m323b2 = C0660c0.m323b();
        C0660c0.m318a(m323b2, AdColonyAdapterUtils.KEY_ZONE_IDS, c0667e1);
        C0660c0.m319a(m323b, "message", m323b2);
        new C0675h0("CustomMessage.controller_send", 0, m323b).m541c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: N */
    public void m574N() {
        if (!m587a(this.f586x) && !C0682l.f620H) {
            new C0666e0.a().m427a("Downloaded controller sha1 does not match, retrying.").m428a(C0666e0.f461f);
            m576S();
            return;
        }
        if (!this.f543F && !this.f546I) {
            C0711z0.m1071b(new o());
        }
        if (this.f543F && this.f546I) {
            m632Q();
        }
    }

    /* renamed from: O */
    private void m575O() {
        Context m152a = C0653a.m152a();
        if (m152a == null || this.f552O != null) {
            return;
        }
        this.f552O = new t();
        (m152a instanceof Application ? (Application) m152a : ((Activity) m152a).getApplication()).registerActivityLifecycleCallbacks(this.f552O);
    }

    /* renamed from: S */
    private void m576S() {
        if (!C0653a.m159b().m673x().m913f()) {
            new C0666e0.a().m427a("Max launch server download attempts hit, or AdColony is no longer").m427a(" active.").m428a(C0666e0.f462g);
            return;
        }
        int i2 = this.f550M + 1;
        this.f550M = i2;
        this.f551N = Math.min(this.f551N * i2, 120);
        C0711z0.m1056a(new m(), this.f551N * 1000);
    }

    /* renamed from: A */
    C0707x0 m621A() {
        if (this.f569g == null) {
            C0707x0 c0707x0 = new C0707x0();
            this.f569g = c0707x0;
            c0707x0.m1004a();
        }
        return this.f569g;
    }

    /* renamed from: B */
    HashMap<Integer, C0661c1> m622B() {
        return this.f584v;
    }

    /* renamed from: C */
    HashMap<String, AdColonyZone> m623C() {
        return this.f583u;
    }

    /* renamed from: D */
    boolean m624D() {
        return this.f580r != null;
    }

    /* renamed from: E */
    boolean m625E() {
        return this.f539B;
    }

    /* renamed from: F */
    boolean m626F() {
        return this.f540C;
    }

    /* renamed from: G */
    boolean m627G() {
        return this.f557T;
    }

    /* renamed from: H */
    boolean m628H() {
        return this.f562Y;
    }

    /* renamed from: I */
    boolean m629I() {
        return this.f541D.m444a();
    }

    /* renamed from: J */
    boolean m630J() {
        return this.f538A;
    }

    /* renamed from: P */
    void m631P() {
        this.f541D.m443a(false);
        this.f566d.m405b();
        Object option = this.f580r.getOption("force_ad_id");
        if ((option instanceof String) && !((String) option).isEmpty()) {
            m633R();
        }
        AdColony.m56a(C0653a.m152a(), this.f580r);
        m634T();
        this.f583u.clear();
        this.f563a.m555a();
    }

    /* renamed from: Q */
    void m632Q() {
        this.f561X = 0;
        for (AdColonyInterstitial adColonyInterstitial : this.f566d.m412f().values()) {
            if (adColonyInterstitial.m131m()) {
                this.f561X++;
                adColonyInterstitial.m110a(new p());
            }
        }
        for (AdColonyAdView adColonyAdView : this.f566d.m409d().values()) {
            this.f561X++;
            adColonyAdView.setOnDestroyListenerOrCall(new q());
        }
        if (this.f561X == 0) {
            m631P();
        }
    }

    /* renamed from: R */
    void m633R() {
        synchronized (this.f566d.m412f()) {
            Iterator<AdColonyInterstitial> it = this.f566d.m412f().values().iterator();
            while (it.hasNext()) {
                it.next().m134p();
            }
            this.f566d.m412f().clear();
        }
    }

    /* renamed from: T */
    void m634T() {
        m643a(1);
        Iterator<C0661c1> it = this.f584v.values().iterator();
        while (it.hasNext()) {
            this.f563a.m559b(it.next());
        }
        this.f584v.clear();
    }

    /* renamed from: u */
    AdColonyAppOptions m670u() {
        if (this.f580r == null) {
            this.f580r = new AdColonyAppOptions();
        }
        return this.f580r;
    }

    /* renamed from: v */
    String m671v() {
        return f537a0;
    }

    /* renamed from: w */
    AdColonyRewardListener m672w() {
        return this.f578p;
    }

    /* renamed from: x */
    C0699t0 m673x() {
        if (this.f565c == null) {
            C0699t0 c0699t0 = new C0699t0();
            this.f565c = c0699t0;
            c0699t0.m908d();
        }
        return this.f565c;
    }

    /* renamed from: y */
    long m674y() {
        return this.f555R;
    }

    /* renamed from: z */
    C0703v0 m675z() {
        if (this.f570h == null) {
            C0703v0 c0703v0 = new C0703v0();
            this.f570h = c0703v0;
            c0703v0.m961e();
        }
        return this.f570h;
    }

    /* renamed from: f */
    String m655f() {
        return this.f588z;
    }

    /* renamed from: g */
    long m656g() {
        return this.f556S;
    }

    /* renamed from: h */
    long m657h() {
        return this.f559V;
    }

    /* renamed from: i */
    long m658i() {
        return this.f560W;
    }

    /* renamed from: j */
    AdColonyInterstitial m659j() {
        return this.f577o;
    }

    /* renamed from: k */
    AdColonyAdView m660k() {
        return this.f576n;
    }

    /* renamed from: l */
    C0659c m661l() {
        return this.f574l;
    }

    /* renamed from: m */
    HashMap<String, AdColonyCustomMessageListener> m662m() {
        return this.f579q;
    }

    /* renamed from: n */
    C0692q m663n() {
        if (this.f572j == null) {
            C0692q c0692q = new C0692q();
            this.f572j = c0692q;
            c0692q.m810M();
        }
        return this.f572j;
    }

    /* renamed from: o */
    C0694r m664o() {
        if (this.f567e == null) {
            this.f567e = new C0694r();
        }
        return this.f567e;
    }

    /* renamed from: p */
    C0704w m665p() {
        if (this.f568f == null) {
            C0704w c0704w = new C0704w();
            this.f568f = c0704w;
            c0704w.m991b();
        }
        return this.f568f;
    }

    /* renamed from: q */
    C0672g0 m666q() {
        if (this.f571i == null) {
            C0672g0 c0672g0 = new C0672g0();
            this.f571i = c0672g0;
            c0672g0.m523c();
        }
        return this.f571i;
    }

    /* renamed from: r */
    C0677i0 m667r() {
        if (this.f563a == null) {
            C0677i0 c0677i0 = new C0677i0();
            this.f563a = c0677i0;
            c0677i0.m555a();
        }
        return this.f563a;
    }

    /* renamed from: s */
    C0685m0 m668s() {
        if (this.f573k == null) {
            this.f573k = new C0685m0();
        }
        return this.f573k;
    }

    /* renamed from: t */
    Partner m669t() {
        return this.f553P;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m605f(C0675h0 c0675h0) {
        AdColonyZone adColonyZone;
        if (this.f540C) {
            return;
        }
        String m337h = C0660c0.m337h(c0675h0.m537a(), AdColonyAdapterUtils.KEY_ZONE_ID);
        if (this.f583u.containsKey(m337h)) {
            adColonyZone = this.f583u.get(m337h);
        } else {
            AdColonyZone adColonyZone2 = new AdColonyZone(m337h);
            this.f583u.put(m337h, adColonyZone2);
            adColonyZone = adColonyZone2;
        }
        adColonyZone.m149a(c0675h0);
    }

    /* renamed from: d */
    void m650d(C0675h0 c0675h0) {
        this.f581s = c0675h0;
    }

    /* renamed from: e */
    boolean m654e(C0675h0 c0675h0) {
        if (this.f578p == null) {
            return false;
        }
        C0711z0.m1071b(new s(c0675h0));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public boolean m598c(C0675h0 c0675h0) {
        Context m152a = C0653a.m152a();
        if (m152a == null) {
            return false;
        }
        try {
            int m487j = c0675h0.m537a().m487j("id");
            if (m487j > 0) {
                m643a(m487j);
            }
            C0711z0.m1071b(new l(m152a, c0675h0));
            return true;
        } catch (RuntimeException e2) {
            new C0666e0.a().m427a(e2.toString() + ": during WebView initialization.").m427a(" Disabling AdColony.").m428a(C0666e0.f463h);
            AdColony.disable();
            return false;
        }
    }

    /* renamed from: b */
    void m646b(boolean z2) {
        this.f541D.m443a(false);
        this.f540C = z2;
    }

    /* renamed from: d */
    void m651d(boolean z2) {
        this.f542E = z2;
    }

    /* renamed from: d */
    long m649d() {
        return this.f558U;
    }

    /* renamed from: e */
    void m653e(boolean z2) {
        this.f538A = z2;
    }

    /* renamed from: e */
    C0670f1 m652e() {
        return this.f554Q;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m593b(C0675h0 c0675h0) {
        C0670f1 m91b = this.f580r.m91b();
        C0660c0.m320a(m91b, "app_id", this.f580r.m90a());
        C0670f1 m323b = C0660c0.m323b();
        C0660c0.m319a(m323b, "options", m91b);
        c0675h0.m538a(m323b).m541c();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x010f  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    void m639a(com.adcolony.sdk.AdColonyAppOptions r5, boolean r6) {
        /*
            Method dump skipped, instructions count: 497
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adcolony.sdk.C0680k.m639a(com.adcolony.sdk.AdColonyAppOptions, boolean):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m591b() {
        int i2 = this.f561X - 1;
        this.f561X = i2;
        if (i2 == 0) {
            m631P();
        }
    }

    /* renamed from: b */
    private void m592b(C0670f1 c0670f1) {
        if (!C0682l.f620H) {
            C0670f1 m335f = C0660c0.m335f(c0670f1, "logging");
            C0672g0.f485h = C0660c0.m307a(m335f, "send_level", 1);
            C0672g0.f483f = C0660c0.m326b(m335f, "log_private");
            C0672g0.f484g = C0660c0.m307a(m335f, "print_level", 3);
            this.f571i.m522b(C0660c0.m310a(m335f, "modules"));
            this.f571i.m524c(C0660c0.m334e(m335f, "included_fields"));
        }
        C0670f1 m335f2 = C0660c0.m335f(c0670f1, "metadata");
        m663n().m818a(m335f2);
        m673x().m902a(C0660c0.m333d(m335f2, "session_timeout"));
        f537a0 = C0660c0.m337h(c0670f1, "pie");
        this.f588z = C0660c0.m337h(C0660c0.m335f(c0670f1, "controller"), "version");
        this.f555R = C0660c0.m308a(m335f2, "signals_timeout", this.f555R);
        this.f556S = C0660c0.m308a(m335f2, "calculate_odt_timeout", this.f556S);
        this.f557T = C0660c0.m321a(m335f2, "async_odt_query", this.f557T);
        this.f558U = C0660c0.m308a(m335f2, "ad_request_timeout", this.f558U);
        this.f559V = C0660c0.m308a(m335f2, "controller_heartbeat_interval", this.f559V);
        this.f560W = C0660c0.m308a(m335f2, "controller_heartbeat_timeout", this.f560W);
        this.f562Y = C0660c0.m321a(m335f2, "enable_compression", false);
        C0702v.m939a().m946a(m335f2.m491n("odt_config"), new r(this));
    }

    /* renamed from: c */
    private boolean m597c(C0670f1 c0670f1) {
        if (c0670f1 == null) {
            return false;
        }
        try {
            try {
                C0670f1 m335f = C0660c0.m335f(c0670f1, "controller");
                this.f585w = C0660c0.m337h(m335f, "url");
                this.f586x = C0660c0.m337h(m335f, "sha1");
                this.f587y = C0660c0.m337h(c0670f1, "status");
                m592b(c0670f1);
                if (AdColonyEventTracker.m96a()) {
                    AdColonyEventTracker.m98b();
                }
            } catch (Exception unused) {
            }
        } catch (Exception unused2) {
            new File(this.f570h.m956a() + "026ae9c9824b3e483fa6c71fa88f57ae27816141").delete();
        }
        if (this.f587y.equals("disable") && !C0682l.f620H) {
            try {
                new File(this.f570h.m956a() + "7bf3a1e7bbd31e612eda3310c2cdb8075c43c6b5").delete();
            } catch (Exception unused3) {
            }
            new C0666e0.a().m427a("Launch server response with disabled status. Disabling AdColony ").m427a("until next launch.").m428a(C0666e0.f462g);
            AdColony.disable();
            return false;
        }
        if ((!this.f585w.equals("") && !this.f587y.equals("")) || C0682l.f620H) {
            return true;
        }
        new C0666e0.a().m427a("Missing controller status or URL. Disabling AdColony until next ").m427a("launch.").m428a(C0666e0.f464i);
        return false;
    }

    /* renamed from: b */
    void m645b(AdColonyAppOptions adColonyAppOptions) {
        this.f580r = adColonyAppOptions;
    }

    /* renamed from: c */
    void m648c(boolean z2) {
        this.f539B = z2;
    }

    /* renamed from: c */
    C0662d m647c() {
        if (this.f566d == null) {
            C0662d c0662d = new C0662d();
            this.f566d = c0662d;
            c0662d.m414h();
        }
        return this.f566d;
    }

    /* renamed from: a */
    private boolean m588a(boolean z2) {
        return m589a(z2, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public boolean m589a(boolean z2, boolean z3) {
        if (!C0653a.m161c()) {
            return false;
        }
        this.f546I = z3;
        this.f543F = z2;
        if (z2 && !z3) {
            if (!m572L()) {
                return false;
            }
            this.f546I = true;
        }
        m571K();
        return true;
    }

    /* renamed from: a */
    private boolean m582a(C0670f1 c0670f1) {
        if (!this.f543F) {
            return true;
        }
        C0670f1 c0670f12 = this.f582t;
        if (c0670f12 != null && C0660c0.m337h(C0660c0.m335f(c0670f12, "controller"), "sha1").equals(C0660c0.m337h(C0660c0.m335f(c0670f1, "controller"), "sha1"))) {
            return false;
        }
        new C0666e0.a().m427a("Controller sha1 does not match, downloading new controller.").m428a(C0666e0.f462g);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m579a(C0675h0 c0675h0) {
        m643a(C0660c0.m333d(c0675h0.m537a(), "id"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m581a(RunnableC0696s runnableC0696s) {
        if (runnableC0696s.f767n) {
            C0670f1 m313a = C0660c0.m313a(runnableC0696s.f766m, "Parsing launch response");
            C0660c0.m320a(m313a, "sdkVersion", m663n().m806I());
            C0660c0.m339j(m313a, this.f570h.m956a() + "026ae9c9824b3e483fa6c71fa88f57ae27816141");
            if (!m597c(m313a)) {
                if (this.f543F) {
                    return;
                }
                new C0666e0.a().m427a("Incomplete or disabled launch server response. ").m427a("Disabling AdColony until next launch.").m428a(C0666e0.f463h);
                m646b(true);
                return;
            }
            if (m582a(m313a)) {
                C0670f1 m323b = C0660c0.m323b();
                C0660c0.m320a(m323b, "url", this.f585w);
                C0660c0.m320a(m323b, "filepath", this.f570h.m956a() + "7bf3a1e7bbd31e612eda3310c2cdb8075c43c6b5");
                this.f564b.m892a(new RunnableC0696s(new C0675h0("WebServices.download", 0, m323b), new n()));
            }
            this.f582t = m313a;
            return;
        }
        m576S();
    }

    /* renamed from: a */
    private boolean m587a(String str) {
        Context m152a = C0653a.m152a();
        if (m152a == null) {
            return false;
        }
        File file = new File(m152a.getFilesDir().getAbsolutePath() + "/adc3/7bf3a1e7bbd31e612eda3310c2cdb8075c43c6b5");
        if (file.exists()) {
            return C0711z0.m1058a(str, file);
        }
        return false;
    }

    /* renamed from: a */
    void m635a() {
        this.f566d.m397a();
        m631P();
    }

    /* renamed from: a */
    void m638a(AdColonyAppOptions adColonyAppOptions) {
        this.f541D.m443a(false);
        this.f566d.m405b();
        m633R();
        AdColony.m56a(C0653a.m152a(), adColonyAppOptions);
        m634T();
        this.f583u.clear();
        this.f580r = adColonyAppOptions;
        this.f563a.m555a();
        m589a(true, true);
    }

    /* renamed from: a */
    boolean m644a(InterfaceC0681k0 interfaceC0681k0) {
        this.f584v.remove(Integer.valueOf(interfaceC0681k0.getAdc3ModuleId()));
        return this.f563a.m559b(interfaceC0681k0);
    }

    /* renamed from: a */
    boolean m643a(int i2) {
        this.f584v.remove(Integer.valueOf(i2));
        return this.f563a.m558b(i2);
    }

    /* renamed from: a */
    void m641a(AdColonyRewardListener adColonyRewardListener) {
        this.f578p = adColonyRewardListener;
    }

    /* renamed from: a */
    void m642a(C0659c c0659c) {
        this.f574l = c0659c;
    }

    /* renamed from: a */
    void m637a(AdColonyAdView adColonyAdView) {
        this.f576n = adColonyAdView;
    }

    /* renamed from: a */
    void m640a(AdColonyInterstitial adColonyInterstitial) {
        this.f577o = adColonyInterstitial;
    }

    /* renamed from: a */
    void m636a(long j2) {
        this.f541D.m442a(j2);
    }
}
