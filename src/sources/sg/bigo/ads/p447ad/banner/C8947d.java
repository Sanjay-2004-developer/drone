package sg.bigo.ads.p447ad.banner;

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
import sg.bigo.ads.api.AbstractC9003b;
import sg.bigo.ads.api.AdError;
import sg.bigo.ads.api.BannerAd;
import sg.bigo.ads.api.core.C9008d;
import sg.bigo.ads.api.core.C9009e;
import sg.bigo.ads.api.core.C9011g;
import sg.bigo.ads.api.core.InterfaceC9007c;
import sg.bigo.ads.api.core.InterfaceC9013i;
import sg.bigo.ads.api.p454a.InterfaceC8999i;
import sg.bigo.ads.common.p456b.C9025a;
import sg.bigo.ads.common.p465f.C9060c;
import sg.bigo.ads.common.p470k.C9080a;
import sg.bigo.ads.common.utils.C9135t;
import sg.bigo.ads.controller.InterfaceC9157b;
import sg.bigo.ads.controller.loader.AbstractAdLoader;
import sg.bigo.ads.core.mraid.EnumC9326n;
import sg.bigo.ads.core.p498d.C9252a;
import sg.bigo.ads.p447ad.AbstractC8940b;
import sg.bigo.ads.p447ad.AbstractC8950c;
import sg.bigo.ads.p447ad.banner.C8948e;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: sg.bigo.ads.ad.banner.d */
/* loaded from: classes4.dex */
public final class C8947d extends AbstractC8950c<BannerAd> implements BannerAd {

    /* renamed from: n */
    private C8946c<BannerAd> f25380n;

    /* renamed from: o */
    private a f25381o;

    /* renamed from: p */
    private FrameLayout f25382p;

    /* renamed from: q */
    private AbstractAdLoader f25383q;

    /* renamed from: r */
    private boolean f25384r;

    /* renamed from: s */
    private boolean f25385s;

    /* renamed from: t */
    private final AtomicBoolean f25386t;

    /* renamed from: u */
    private boolean f25387u;

    /* renamed from: v */
    private AdError[] f25388v;

    /* renamed from: sg.bigo.ads.ad.banner.d$a */
    class a {

        /* renamed from: a */
        int f25403a = 20000;

        /* renamed from: b */
        final Handler f25404b = new Handler(Looper.getMainLooper());

        /* renamed from: c */
        boolean f25405c;

        public a() {
            C9080a.m30531a(0, 3, "BannerAd", "Enable bigo adx banner auto refreshing");
        }
    }

    public C8947d(C9011g c9011g) {
        super(c9011g);
        this.f25388v = new AdError[1];
        this.f25386t = new AtomicBoolean(false);
        C8946c<BannerAd> m29640a = m29640a(c9011g, this.f25388v);
        this.f25380n = m29640a;
        if (m29640a == null || c9011g.f26071b.mo30026v() || !c9011g.f26071b.mo30013i()) {
            return;
        }
        a aVar = new a();
        this.f25381o = aVar;
        int mo30014j = c9011g.f26071b.mo30014j();
        if (mo30014j >= 10) {
            aVar.f25403a = mo30014j * 1000;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public C8946c<BannerAd> m29640a(C9011g c9011g, AdError[] adErrorArr) {
        if (!(c9011g.f26070a instanceof InterfaceC9013i)) {
            adErrorArr[0] = new AdError(1200, "Unable to init banner ad due to invalid ad data");
            return null;
        }
        InterfaceC9013i interfaceC9013i = (InterfaceC9013i) c9011g.f26070a;
        this.f25384r = interfaceC9013i.mo30158ac();
        return new C8946c<>(C9025a.f26104a, this, interfaceC9013i, m29642a(c9011g.f26072c.mo29969c()), new InterfaceC8949f() { // from class: sg.bigo.ads.ad.banner.d.1
            @Override // sg.bigo.ads.p447ad.banner.InterfaceC8949f
            /* renamed from: a */
            public final void mo29670a() {
            }

            @Override // sg.bigo.ads.p447ad.banner.InterfaceC8949f
            /* renamed from: a */
            public final void mo29671a(Point point, C9009e c9009e) {
                C8947d.this.m29553a(point, c9009e);
            }

            @Override // sg.bigo.ads.p447ad.banner.InterfaceC8949f
            /* renamed from: a */
            public final void mo29672a(String str) {
                C9080a.m30531a(0, 3, "BannerAd", "BannerAd onCustomJsOmImpression, adSessionId=".concat(String.valueOf(str)));
                C8947d.this.m29667t();
                C9252a.m31165b(C8947d.this.f25308b.f26070a, (String) C8947d.this.mo29555b("show_proportion", ""), C8947d.this.m29558e(), ((Integer) C8947d.this.mo29555b("render_style", (String) 0)).intValue());
            }

            @Override // sg.bigo.ads.p447ad.banner.InterfaceC8949f
            /* renamed from: b */
            public final void mo29673b() {
                C8947d.m29650d(C8947d.this);
                if (C8947d.this.mo29562i()) {
                    C8947d.this.m29667t();
                }
            }
        }, this.f25384r);
    }

    /* renamed from: a */
    private static EnumC9326n m29642a(int i2) {
        return (i2 == 3 || i2 == 4) ? EnumC9326n.INTERSTITIAL : EnumC9326n.INLINE;
    }

    /* renamed from: a */
    private void m29645a(boolean z) {
        if (this.f25380n == null) {
            return;
        }
        final long elapsedRealtime = SystemClock.elapsedRealtime();
        final AbstractC8940b.b bVar = new AbstractC8940b.b() { // from class: sg.bigo.ads.ad.banner.d.3
            @Override // sg.bigo.ads.p447ad.AbstractC8940b.b
            /* renamed from: a */
            public final void mo29574a() {
                C9252a.m31150a(C8947d.this.f25308b.f26070a, "banner_load_cost", SystemClock.elapsedRealtime() - elapsedRealtime, 1, (Map<String, String>) null);
                C9080a.m30531a(0, 3, "BannerAd", "banner load success");
            }

            @Override // sg.bigo.ads.p447ad.AbstractC8940b.b
            /* renamed from: a */
            public final void mo29575a(C9008d c9008d) {
                C9252a.m31150a(C8947d.this.f25308b.f26070a, "banner_load_cost", SystemClock.elapsedRealtime() - elapsedRealtime, 0, (Map<String, String>) null);
                C9080a.m30531a(1, 5, "BannerAd", "Failed to load banner media.");
            }
        };
        if (z) {
            C9080a.m30531a(0, 3, "BannerAd", "Banner load when onAdLoaded() ");
            this.f25380n.m29617a(bVar);
        } else {
            C9080a.m30531a(0, 3, "BannerAd", "Banner load when adView() ");
            C9060c.m30445b(new Runnable() { // from class: sg.bigo.ads.ad.banner.d.4
                @Override // java.lang.Runnable
                public final void run() {
                    if (C8947d.this.f25380n.m29619b(bVar)) {
                        return;
                    }
                    bVar.mo29575a(new C9008d(3001, IjkMediaPlayer.PROP_FLOAT_VIDEO_FORCE_FRAMERATE, "Adx media load error when load"));
                }
            });
        }
    }

    /* renamed from: d */
    static /* synthetic */ boolean m29650d(C8947d c8947d) {
        c8947d.f25385s = true;
        return true;
    }

    /* renamed from: m */
    static /* synthetic */ void m29659m(C8947d c8947d) {
        C9060c.m30445b(new Runnable() { // from class: sg.bigo.ads.ad.banner.d.6
            @Override // java.lang.Runnable
            public final void run() {
                if (C8947d.this.f25382p == null || C8947d.this.f25380n == null) {
                    return;
                }
                C8947d.m29661o(C8947d.this);
                C8947d.this.mo29556b();
                C8947d.this.m29664r();
                C9080a.m30531a(0, 3, "BannerAd", "Start impression check for auto refreshed banner ad.");
            }
        });
    }

    /* renamed from: o */
    static /* synthetic */ void m29661o(C8947d c8947d) {
        a aVar = c8947d.f25381o;
        if (aVar != null) {
            aVar.f25405c = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: r */
    public View m29664r() {
        if (!this.f25380n.f25358q) {
            m29645a(false);
        }
        View m29618b = this.f25380n.m29618b();
        if (this.f25382p == null) {
            this.f25382p = new FrameLayout(m29618b.getContext());
        }
        this.f25382p.removeAllViews();
        this.f25382p.addView(m29618b);
        m29568p();
        m29683a(this.f25382p, m29668u());
        return this.f25382p;
    }

    /* renamed from: r */
    static /* synthetic */ void m29665r(C8947d c8947d) {
        AbstractC9003b mo29967a = c8947d.f25308b.f26072c.mo29967a();
        if (mo29967a != null) {
            mo29967a.f26029c = 1;
            BigoAdSdk.m29432a(mo29967a, new InterfaceC9157b() { // from class: sg.bigo.ads.ad.banner.d.5
                @Override // sg.bigo.ads.controller.InterfaceC9185d
                /* renamed from: a */
                public final /* synthetic */ void mo29674a(int i2, int i3, int i4, String str, Pair<AbstractC9003b, InterfaceC8999i> pair) {
                    AbstractC9003b abstractC9003b;
                    Pair<AbstractC9003b, InterfaceC8999i> pair2 = pair;
                    C9080a.m30532a(2, "BannerAd", "Banner auto-refresh failed");
                    if (pair2 == null || (abstractC9003b = (AbstractC9003b) pair2.first) == null) {
                        return;
                    }
                    abstractC9003b.f26033g.f26045l = System.currentTimeMillis();
                }

                @Override // sg.bigo.ads.controller.InterfaceC9185d
                /* renamed from: a */
                public final /* synthetic */ void mo29675a(int i2, C9011g c9011g) {
                    C9011g c9011g2 = c9011g;
                    c9011g2.f26072c.f26033g.f26045l = System.currentTimeMillis();
                    InterfaceC9007c interfaceC9007c = c9011g2.f26070a;
                    if (interfaceC9007c instanceof InterfaceC9013i) {
                        ((InterfaceC9013i) interfaceC9007c).mo30161af();
                    }
                    final boolean z = C8947d.this.f25384r;
                    final C9011g c9011g3 = C8947d.this.f25308b;
                    final C8946c c8946c = C8947d.this.f25380n;
                    final boolean z2 = C8947d.this.f25386t.get();
                    C8947d.this.f25308b = c9011g2;
                    C8947d c8947d2 = C8947d.this;
                    c8947d2.f25380n = c8947d2.m29640a(c9011g2, c8947d2.f25388v);
                    C8947d.this.f25386t.set(false);
                    C8947d.this.mo29510a(new AbstractC8940b.a<BannerAd>() { // from class: sg.bigo.ads.ad.banner.d.5.1
                        @Override // sg.bigo.ads.p447ad.AbstractC8940b.a
                        /* renamed from: a */
                        public final /* synthetic */ void mo29497a(BannerAd bannerAd) {
                            BannerAd bannerAd2 = bannerAd;
                            if (C8947d.this.f25383q != null) {
                                C8947d.this.f25383q.mo29497a((AbstractAdLoader) bannerAd2);
                            }
                            C8947d.m29659m(C8947d.this);
                            C9060c.m30445b(new Runnable() { // from class: sg.bigo.ads.ad.banner.d.5.1.1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    c8946c.m29616a();
                                }
                            });
                            C9080a.m30531a(0, 3, "BannerAd", "Banner auto refresh successfully");
                        }

                        @Override // sg.bigo.ads.p447ad.AbstractC8940b.a
                        /* renamed from: a */
                        public final /* synthetic */ void mo29498a(BannerAd bannerAd, int i3, int i4, String str) {
                            C8947d.super.m29549a(i3, i4, str);
                            C8947d.this.f25380n = c8946c;
                            C8947d.this.f25308b = c9011g3;
                            C8947d.this.f25384r = z;
                            C8947d.this.f25386t.set(z2);
                            C9080a.m30532a(2, "BannerAd", "Banner auto-refresh failed");
                        }

                        @Override // sg.bigo.ads.p447ad.AbstractC8940b.a
                        /* renamed from: a */
                        public final /* bridge */ /* synthetic */ void mo29499a(BannerAd bannerAd, int i3, int i4, String str, boolean z3) {
                        }
                    });
                }
            });
        }
        C9080a.m30531a(0, 3, "BannerAd", "Start auto refreshing for bigo adx banner");
    }

    /* renamed from: s */
    private void m29666s() {
        if (!this.f25387u) {
            this.f25387u = true;
        }
        C9060c.m30439a(3, new Runnable() { // from class: sg.bigo.ads.ad.banner.d.2
            @Override // java.lang.Runnable
            public final void run() {
                C8948e c8948e;
                c8948e = C8948e.a.f25409a;
                c8948e.m29677b(C8947d.this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: t */
    public void m29667t() {
        if (this.f25386t.compareAndSet(false, true)) {
            C9080a.m30531a(0, 3, "BannerAd", "BannerAd report impression AdEvent");
            super.mo29560g();
        }
    }

    /* renamed from: u */
    private boolean m29668u() {
        a aVar = this.f25381o;
        return aVar != null && aVar.f25405c;
    }

    /* renamed from: a */
    final void m29669a(long j2) {
        m29554a("attach_render_cost", Long.valueOf(j2));
    }

    @Override // sg.bigo.ads.p447ad.AbstractC8940b
    /* renamed from: a */
    public final void mo29510a(AbstractC8940b.a<BannerAd> aVar) {
        C8948e c8948e;
        String str;
        super.mo29510a(aVar);
        if (this.f25383q == null && (aVar instanceof AbstractAdLoader)) {
            this.f25383q = (AbstractAdLoader) aVar;
        }
        this.f25387u = false;
        AdError adError = null;
        if (this.f25380n == null) {
            AdError[] adErrorArr = this.f25388v;
            AdError adError2 = adErrorArr[0];
            if (adError2 != null) {
                adErrorArr[0] = null;
                adError = adError2;
            } else {
                adError = new AdError(1201, "Failed to create html ads.");
            }
        } else {
            InterfaceC9007c interfaceC9007c = this.f25308b.f26070a;
            if (interfaceC9007c instanceof InterfaceC9013i) {
                InterfaceC9013i interfaceC9013i = (InterfaceC9013i) interfaceC9007c;
                if (interfaceC9013i.mo30159ad() == null || TextUtils.isEmpty(interfaceC9013i.mo30159ad().mo30169c())) {
                    adError = new AdError(1202, "Empty content.");
                }
            } else {
                adError = new AdError(1200, "BannerAd with invalid AdData class type.");
            }
        }
        if (adError != null) {
            aVar.mo29498a(this, 1005, adError.getCode(), adError.getMessage());
            return;
        }
        InterfaceC9013i.a mo30160ae = this.f25380n.f25353l.mo30160ae();
        if (mo30160ae != null && mo30160ae.mo30165a()) {
            InterfaceC9007c o2 = mo29513o();
            if (!(o2 instanceof InterfaceC9013i ? ((InterfaceC9013i) o2).mo30162ag() : false)) {
                InterfaceC9007c o3 = mo29513o();
                if (o3 == null) {
                    str = "Banner preload, adData is null.";
                } else if (o3 instanceof InterfaceC9013i) {
                    InterfaceC9013i interfaceC9013i2 = (InterfaceC9013i) o3;
                    C9080a.m30531a(0, 3, "BannerAd", "Banner load when onAdLoaded() ");
                    c8948e = C8948e.a.f25409a;
                    if (c8948e.m29676a(this)) {
                        this.f25387u = true;
                        interfaceC9013i2.mo30163ah();
                        m29645a(true);
                    } else {
                        str = "Banner preload limit 3 BannerAds.";
                    }
                } else {
                    str = "Banner preload, not BannerAdData type.";
                }
                C9080a.m30531a(0, 5, "BannerAd", str);
            }
        }
        aVar.mo29497a(this);
    }

    @Override // sg.bigo.ads.api.BannerAd
    public final View adView() {
        String str;
        if (!C9060c.m30446b()) {
            C9135t.m30804a("adView() must run on UI thread");
        }
        if (isExpired()) {
            str = "The ad is expired.";
        } else {
            if (!this.f25315i) {
                FrameLayout frameLayout = this.f25382p;
                if (frameLayout != null) {
                    return frameLayout;
                }
                if (this.f25380n == null) {
                    return null;
                }
                return m29664r();
            }
            str = "The ad is destroyed.";
        }
        m29550a(2000, str);
        return null;
    }

    @Override // sg.bigo.ads.p447ad.AbstractC8940b
    /* renamed from: d */
    public final void mo29512d() {
        C8946c<BannerAd> c8946c = this.f25380n;
        if (c8946c != null) {
            C8945b.m29609g(c8946c);
            if (c8946c.f25352k instanceof C8947d) {
                ((C8947d) c8946c.f25352k).m29669a(C8945b.m29611i(c8946c));
            }
        }
        super.mo29512d();
        C8946c<BannerAd> c8946c2 = this.f25380n;
        if (c8946c2 != null) {
            c8946c2.m29621d();
        }
        final a aVar = this.f25381o;
        if (aVar != null) {
            C9080a.m30531a(0, 3, "BannerAd", "Start auto refreshing after " + (aVar.f25403a / 1000) + " s");
            aVar.f25404b.removeCallbacksAndMessages(null);
            aVar.f25404b.postDelayed(new Runnable() { // from class: sg.bigo.ads.ad.banner.d.a.1
                @Override // java.lang.Runnable
                public final void run() {
                    C8947d.m29665r(C8947d.this);
                }
            }, (long) aVar.f25403a);
        }
        m29666s();
    }

    @Override // sg.bigo.ads.p447ad.AbstractC8950c, sg.bigo.ads.p447ad.AbstractC8940b, sg.bigo.ads.api.InterfaceC8983Ad
    public final void destroy() {
        if (this.f25315i) {
            return;
        }
        super.destroy();
        C8946c<BannerAd> c8946c = this.f25380n;
        if (c8946c != null) {
            c8946c.m29616a();
        }
        a aVar = this.f25381o;
        if (aVar != null) {
            C9080a.m30531a(0, 3, "BannerAd", "bigo adx banner auto refreshing stop");
            aVar.f25404b.removeCallbacksAndMessages(null);
        }
        m29666s();
    }

    @Override // sg.bigo.ads.p447ad.AbstractC8940b
    /* renamed from: g */
    public final void mo29560g() {
        if (!this.f25384r || this.f25385s) {
            m29667t();
        } else {
            C9080a.m30531a(0, 3, "BannerAd", "BannerAd report impression AdEvent depend on om callback.");
        }
    }

    @Override // sg.bigo.ads.api.InterfaceC8983Ad
    public final String getCreativeId() {
        C8946c<BannerAd> c8946c = this.f25380n;
        return c8946c != null ? c8946c.m29620c() : "";
    }

    @Override // sg.bigo.ads.p447ad.AbstractC8940b
    /* renamed from: h */
    public final void mo29561h() {
        super.mo29561h();
        m29667t();
    }
}
