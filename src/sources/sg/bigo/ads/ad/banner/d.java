package sg.bigo.ads.ad.banner;

import android.graphics.Point;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import sg.bigo.ads.BigoAdSdk;
import sg.bigo.ads.ad.b;
import sg.bigo.ads.ad.banner.e;
import sg.bigo.ads.api.AdError;
import sg.bigo.ads.api.BannerAd;
import sg.bigo.ads.api.core.g;
import sg.bigo.ads.api.core.i;
import sg.bigo.ads.common.utils.t;
import sg.bigo.ads.controller.loader.AbstractAdLoader;
import sg.bigo.ads.core.mraid.n;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* loaded from: classes4.dex */
public final class d extends sg.bigo.ads.ad.c<BannerAd> implements BannerAd {

    /* renamed from: n, reason: collision with root package name */
    private c<BannerAd> f17666n;

    /* renamed from: o, reason: collision with root package name */
    private a f17667o;

    /* renamed from: p, reason: collision with root package name */
    private FrameLayout f17668p;

    /* renamed from: q, reason: collision with root package name */
    private AbstractAdLoader f17669q;

    /* renamed from: r, reason: collision with root package name */
    private boolean f17670r;

    /* renamed from: s, reason: collision with root package name */
    private boolean f17671s;
    private final AtomicBoolean t;
    private boolean u;
    private AdError[] v;

    class a {

        /* renamed from: a, reason: collision with root package name */
        int f17686a = 20000;

        /* renamed from: b, reason: collision with root package name */
        final Handler f17687b = new Handler(Looper.getMainLooper());

        /* renamed from: c, reason: collision with root package name */
        boolean f17688c;

        public a() {
            sg.bigo.ads.common.k.a.a(0, 3, "BannerAd", "Enable bigo adx banner auto refreshing");
        }
    }

    public d(g gVar) {
        super(gVar);
        this.v = new AdError[1];
        this.t = new AtomicBoolean(false);
        c<BannerAd> a2 = a(gVar, this.v);
        this.f17666n = a2;
        if (a2 == null || gVar.f18299b.v() || !gVar.f18299b.i()) {
            return;
        }
        a aVar = new a();
        this.f17667o = aVar;
        int j2 = gVar.f18299b.j();
        if (j2 >= 10) {
            aVar.f17686a = j2 * 1000;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public c<BannerAd> a(g gVar, AdError[] adErrorArr) {
        if (!(gVar.f18298a instanceof i)) {
            adErrorArr[0] = new AdError(1200, "Unable to init banner ad due to invalid ad data");
            return null;
        }
        i iVar = (i) gVar.f18298a;
        this.f17670r = iVar.ac();
        return new c<>(sg.bigo.ads.common.b.a.f18332a, this, iVar, a(gVar.f18300c.c()), new f() { // from class: sg.bigo.ads.ad.banner.d.1
            @Override // sg.bigo.ads.ad.banner.f
            public final void a() {
            }

            @Override // sg.bigo.ads.ad.banner.f
            public final void a(Point point, sg.bigo.ads.api.core.e eVar) {
                d.this.a(point, eVar);
            }

            @Override // sg.bigo.ads.ad.banner.f
            public final void a(String str) {
                sg.bigo.ads.common.k.a.a(0, 3, "BannerAd", "BannerAd onCustomJsOmImpression, adSessionId=".concat(String.valueOf(str)));
                d.this.t();
                sg.bigo.ads.core.d.a.b(d.this.f17602b.f18298a, (String) d.this.b("show_proportion", ""), d.this.e(), ((Integer) d.this.b("render_style", (String) 0)).intValue());
            }

            @Override // sg.bigo.ads.ad.banner.f
            public final void b() {
                d.d(d.this);
                if (d.this.i()) {
                    d.this.t();
                }
            }
        }, this.f17670r);
    }

    private static n a(int i2) {
        return (i2 == 3 || i2 == 4) ? n.INTERSTITIAL : n.INLINE;
    }

    private void a(boolean z) {
        if (this.f17666n == null) {
            return;
        }
        final long elapsedRealtime = SystemClock.elapsedRealtime();
        final b.InterfaceC0327b interfaceC0327b = new b.InterfaceC0327b() { // from class: sg.bigo.ads.ad.banner.d.3
            @Override // sg.bigo.ads.ad.b.InterfaceC0327b
            public final void a() {
                sg.bigo.ads.core.d.a.a(d.this.f17602b.f18298a, "banner_load_cost", SystemClock.elapsedRealtime() - elapsedRealtime, 1, (Map<String, String>) null);
                sg.bigo.ads.common.k.a.a(0, 3, "BannerAd", "banner load success");
            }

            @Override // sg.bigo.ads.ad.b.InterfaceC0327b
            public final void a(sg.bigo.ads.api.core.d dVar) {
                sg.bigo.ads.core.d.a.a(d.this.f17602b.f18298a, "banner_load_cost", SystemClock.elapsedRealtime() - elapsedRealtime, 0, (Map<String, String>) null);
                sg.bigo.ads.common.k.a.a(1, 5, "BannerAd", "Failed to load banner media.");
            }
        };
        if (z) {
            sg.bigo.ads.common.k.a.a(0, 3, "BannerAd", "Banner load when onAdLoaded() ");
            this.f17666n.a(interfaceC0327b);
        } else {
            sg.bigo.ads.common.k.a.a(0, 3, "BannerAd", "Banner load when adView() ");
            sg.bigo.ads.common.f.c.b(new Runnable() { // from class: sg.bigo.ads.ad.banner.d.4
                @Override // java.lang.Runnable
                public final void run() {
                    if (d.this.f17666n.b(interfaceC0327b)) {
                        return;
                    }
                    interfaceC0327b.a(new sg.bigo.ads.api.core.d(3001, IjkMediaPlayer.PROP_FLOAT_VIDEO_FORCE_FRAMERATE, "Adx media load error when load"));
                }
            });
        }
    }

    static /* synthetic */ boolean d(d dVar) {
        dVar.f17671s = true;
        return true;
    }

    static /* synthetic */ void m(d dVar) {
        sg.bigo.ads.common.f.c.b(new Runnable() { // from class: sg.bigo.ads.ad.banner.d.6
            @Override // java.lang.Runnable
            public final void run() {
                if (d.this.f17668p == null || d.this.f17666n == null) {
                    return;
                }
                d.o(d.this);
                d.this.b();
                d.this.r();
                sg.bigo.ads.common.k.a.a(0, 3, "BannerAd", "Start impression check for auto refreshed banner ad.");
            }
        });
    }

    static /* synthetic */ void o(d dVar) {
        a aVar = dVar.f17667o;
        if (aVar != null) {
            aVar.f17688c = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public View r() {
        if (!this.f17666n.f17647q) {
            a(false);
        }
        View b2 = this.f17666n.b();
        if (this.f17668p == null) {
            this.f17668p = new FrameLayout(b2.getContext());
        }
        this.f17668p.removeAllViews();
        this.f17668p.addView(b2);
        p();
        a(this.f17668p, u());
        return this.f17668p;
    }

    static /* synthetic */ void r(d dVar) {
        sg.bigo.ads.api.b a2 = dVar.f17602b.f18300c.a();
        if (a2 != null) {
            a2.f18258c = 1;
            BigoAdSdk.a(a2, new sg.bigo.ads.controller.b() { // from class: sg.bigo.ads.ad.banner.d.5
                @Override // sg.bigo.ads.controller.d
                public final /* synthetic */ void a(int i2, int i3, int i4, String str, Pair<sg.bigo.ads.api.b, sg.bigo.ads.api.a.i> pair) {
                    sg.bigo.ads.api.b bVar;
                    Pair<sg.bigo.ads.api.b, sg.bigo.ads.api.a.i> pair2 = pair;
                    sg.bigo.ads.common.k.a.a(2, "BannerAd", "Banner auto-refresh failed");
                    if (pair2 == null || (bVar = (sg.bigo.ads.api.b) pair2.first) == null) {
                        return;
                    }
                    bVar.f18262g.f18274l = System.currentTimeMillis();
                }

                @Override // sg.bigo.ads.controller.d
                public final /* synthetic */ void a(int i2, g gVar) {
                    g gVar2 = gVar;
                    gVar2.f18300c.f18262g.f18274l = System.currentTimeMillis();
                    sg.bigo.ads.api.core.c cVar = gVar2.f18298a;
                    if (cVar instanceof i) {
                        ((i) cVar).af();
                    }
                    final boolean z = d.this.f17670r;
                    final g gVar3 = d.this.f17602b;
                    final c cVar2 = d.this.f17666n;
                    final boolean z2 = d.this.t.get();
                    d.this.f17602b = gVar2;
                    d dVar2 = d.this;
                    dVar2.f17666n = dVar2.a(gVar2, dVar2.v);
                    d.this.t.set(false);
                    d.this.a(new b.a<BannerAd>() { // from class: sg.bigo.ads.ad.banner.d.5.1
                        @Override // sg.bigo.ads.ad.b.a
                        public final /* synthetic */ void a(BannerAd bannerAd) {
                            BannerAd bannerAd2 = bannerAd;
                            if (d.this.f17669q != null) {
                                d.this.f17669q.a((AbstractAdLoader) bannerAd2);
                            }
                            d.m(d.this);
                            sg.bigo.ads.common.f.c.b(new Runnable() { // from class: sg.bigo.ads.ad.banner.d.5.1.1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    cVar2.a();
                                }
                            });
                            sg.bigo.ads.common.k.a.a(0, 3, "BannerAd", "Banner auto refresh successfully");
                        }

                        @Override // sg.bigo.ads.ad.b.a
                        public final /* synthetic */ void a(BannerAd bannerAd, int i3, int i4, String str) {
                            d.super.a(i3, i4, str);
                            d.this.f17666n = cVar2;
                            d.this.f17602b = gVar3;
                            d.this.f17670r = z;
                            d.this.t.set(z2);
                            sg.bigo.ads.common.k.a.a(2, "BannerAd", "Banner auto-refresh failed");
                        }

                        @Override // sg.bigo.ads.ad.b.a
                        public final /* bridge */ /* synthetic */ void a(BannerAd bannerAd, int i3, int i4, String str, boolean z3) {
                        }
                    });
                }
            });
        }
        sg.bigo.ads.common.k.a.a(0, 3, "BannerAd", "Start auto refreshing for bigo adx banner");
    }

    private void s() {
        if (!this.u) {
            this.u = true;
        }
        sg.bigo.ads.common.f.c.a(3, new Runnable() { // from class: sg.bigo.ads.ad.banner.d.2
            @Override // java.lang.Runnable
            public final void run() {
                e eVar;
                eVar = e.a.f17692a;
                eVar.b(d.this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t() {
        if (this.t.compareAndSet(false, true)) {
            sg.bigo.ads.common.k.a.a(0, 3, "BannerAd", "BannerAd report impression AdEvent");
            super.g();
        }
    }

    private boolean u() {
        a aVar = this.f17667o;
        return aVar != null && aVar.f17688c;
    }

    final void a(long j2) {
        a("attach_render_cost", Long.valueOf(j2));
    }

    @Override // sg.bigo.ads.ad.b
    public final void a(b.a<BannerAd> aVar) {
        e eVar;
        String str;
        super.a(aVar);
        if (this.f17669q == null && (aVar instanceof AbstractAdLoader)) {
            this.f17669q = (AbstractAdLoader) aVar;
        }
        this.u = false;
        AdError adError = null;
        if (this.f17666n == null) {
            AdError[] adErrorArr = this.v;
            AdError adError2 = adErrorArr[0];
            if (adError2 != null) {
                adErrorArr[0] = null;
                adError = adError2;
            } else {
                adError = new AdError(1201, "Failed to create html ads.");
            }
        } else {
            sg.bigo.ads.api.core.c cVar = this.f17602b.f18298a;
            if (cVar instanceof i) {
                i iVar = (i) cVar;
                if (iVar.ad() == null || TextUtils.isEmpty(iVar.ad().c())) {
                    adError = new AdError(1202, "Empty content.");
                }
            } else {
                adError = new AdError(1200, "BannerAd with invalid AdData class type.");
            }
        }
        if (adError != null) {
            aVar.a(this, 1005, adError.getCode(), adError.getMessage());
            return;
        }
        i.a ae = this.f17666n.f17642l.ae();
        if (ae != null && ae.a()) {
            sg.bigo.ads.api.core.c o2 = o();
            if (!(o2 instanceof i ? ((i) o2).ag() : false)) {
                sg.bigo.ads.api.core.c o3 = o();
                if (o3 == null) {
                    str = "Banner preload, adData is null.";
                } else if (o3 instanceof i) {
                    i iVar2 = (i) o3;
                    sg.bigo.ads.common.k.a.a(0, 3, "BannerAd", "Banner load when onAdLoaded() ");
                    eVar = e.a.f17692a;
                    if (eVar.a(this)) {
                        this.u = true;
                        iVar2.ah();
                        a(true);
                    } else {
                        str = "Banner preload limit 3 BannerAds.";
                    }
                } else {
                    str = "Banner preload, not BannerAdData type.";
                }
                sg.bigo.ads.common.k.a.a(0, 5, "BannerAd", str);
            }
        }
        aVar.a(this);
    }

    @Override // sg.bigo.ads.api.BannerAd
    public final View adView() {
        String str;
        if (!sg.bigo.ads.common.f.c.b()) {
            t.a("adView() must run on UI thread");
        }
        if (isExpired()) {
            str = "The ad is expired.";
        } else {
            if (!this.f17609i) {
                FrameLayout frameLayout = this.f17668p;
                if (frameLayout != null) {
                    return frameLayout;
                }
                if (this.f17666n == null) {
                    return null;
                }
                return r();
            }
            str = "The ad is destroyed.";
        }
        a(2000, str);
        return null;
    }

    @Override // sg.bigo.ads.ad.b
    public final void d() {
        c<BannerAd> cVar = this.f17666n;
        if (cVar != null) {
            b.g(cVar);
            if (cVar.f17641k instanceof d) {
                ((d) cVar.f17641k).a(b.i(cVar));
            }
        }
        super.d();
        c<BannerAd> cVar2 = this.f17666n;
        if (cVar2 != null) {
            cVar2.d();
        }
        final a aVar = this.f17667o;
        if (aVar != null) {
            sg.bigo.ads.common.k.a.a(0, 3, "BannerAd", "Start auto refreshing after " + (aVar.f17686a / 1000) + " s");
            aVar.f17687b.removeCallbacksAndMessages(null);
            aVar.f17687b.postDelayed(new Runnable() { // from class: sg.bigo.ads.ad.banner.d.a.1
                @Override // java.lang.Runnable
                public final void run() {
                    d.r(d.this);
                }
            }, (long) aVar.f17686a);
        }
        s();
    }

    @Override // sg.bigo.ads.ad.c, sg.bigo.ads.ad.b, sg.bigo.ads.api.Ad
    public final void destroy() {
        if (this.f17609i) {
            return;
        }
        super.destroy();
        c<BannerAd> cVar = this.f17666n;
        if (cVar != null) {
            cVar.a();
        }
        a aVar = this.f17667o;
        if (aVar != null) {
            sg.bigo.ads.common.k.a.a(0, 3, "BannerAd", "bigo adx banner auto refreshing stop");
            aVar.f17687b.removeCallbacksAndMessages(null);
        }
        s();
    }

    @Override // sg.bigo.ads.ad.b
    public final void g() {
        if (!this.f17670r || this.f17671s) {
            t();
        } else {
            sg.bigo.ads.common.k.a.a(0, 3, "BannerAd", "BannerAd report impression AdEvent depend on om callback.");
        }
    }

    @Override // sg.bigo.ads.api.Ad
    public final String getCreativeId() {
        c<BannerAd> cVar = this.f17666n;
        return cVar != null ? cVar.c() : "";
    }

    @Override // sg.bigo.ads.ad.b
    public final void h() {
        super.h();
        t();
    }
}
