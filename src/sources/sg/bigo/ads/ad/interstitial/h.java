package sg.bigo.ads.ad.interstitial;

import android.graphics.Point;
import android.text.TextUtils;
import java.util.concurrent.atomic.AtomicBoolean;
import sg.bigo.ads.ad.b;
import sg.bigo.ads.api.InterstitialAd;

/* loaded from: classes4.dex */
public final class h extends e {

    /* renamed from: o, reason: collision with root package name */
    final sg.bigo.ads.ad.banner.c<h> f17878o;

    /* renamed from: p, reason: collision with root package name */
    sg.bigo.ads.ad.banner.f f17879p;

    /* renamed from: q, reason: collision with root package name */
    private final boolean f17880q;

    /* renamed from: r, reason: collision with root package name */
    private boolean f17881r;

    /* renamed from: s, reason: collision with root package name */
    private final AtomicBoolean f17882s;

    public h(sg.bigo.ads.api.core.g gVar) {
        super(gVar);
        if (!(gVar.f18298a instanceof sg.bigo.ads.api.core.i)) {
            throw new IllegalArgumentException("Error data type for ad!");
        }
        this.f17882s = new AtomicBoolean(false);
        sg.bigo.ads.api.core.i iVar = (sg.bigo.ads.api.core.i) gVar.f18298a;
        boolean ac = iVar.ac();
        this.f17880q = ac;
        sg.bigo.ads.ad.banner.c<h> cVar = new sg.bigo.ads.ad.banner.c<>(sg.bigo.ads.common.b.a.f18332a, this, iVar, sg.bigo.ads.core.mraid.n.INTERSTITIAL, new sg.bigo.ads.ad.banner.f() { // from class: sg.bigo.ads.ad.interstitial.h.1
            @Override // sg.bigo.ads.ad.banner.f
            public final void a() {
                if (h.this.f17879p != null) {
                    h.this.f17879p.a();
                }
            }

            @Override // sg.bigo.ads.ad.banner.f
            public final void a(Point point, sg.bigo.ads.api.core.e eVar) {
                h.this.a(point, eVar);
            }

            @Override // sg.bigo.ads.ad.banner.f
            public final void a(String str) {
                sg.bigo.ads.common.k.a.a(0, 3, "InterstitialBannerAd", "InterstitialBannerAd onCustomJsOmImpression, adSessionId=".concat(String.valueOf(str)));
                h.this.u();
                sg.bigo.ads.core.d.a.b(h.this.f17602b.f18298a, (String) h.this.b("show_proportion", ""), h.this.e(), ((Integer) h.this.b("render_style", 0)).intValue());
            }

            @Override // sg.bigo.ads.ad.banner.f
            public final void b() {
                h.e(h.this);
                if (h.this.i()) {
                    h.this.u();
                }
            }
        }, ac);
        this.f17878o = cVar;
        cVar.f17632b = 0;
    }

    static /* synthetic */ boolean e(h hVar) {
        hVar.f17881r = true;
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u() {
        if (this.f17882s.compareAndSet(false, true)) {
            sg.bigo.ads.common.k.a.a(0, 3, "InterstitialBannerAd", "InterstitialBannerAd report impression AdEvent");
            super.g();
        }
    }

    @Override // sg.bigo.ads.ad.interstitial.e
    protected final void b(b.a<InterstitialAd> aVar) {
        sg.bigo.ads.api.core.c cVar = this.f17602b.f18298a;
        if (!(cVar instanceof sg.bigo.ads.api.core.i)) {
            aVar.a(this, 1005, 1250, "InterstitialBannerAd with invalid AdData class type.");
            return;
        }
        sg.bigo.ads.api.core.i iVar = (sg.bigo.ads.api.core.i) cVar;
        if (iVar.u() != 3) {
            aVar.a(this, 1005, 1251, "Unmatched ad type.");
        } else if (iVar.ad() == null || TextUtils.isEmpty(iVar.ad().c())) {
            aVar.a(this, 1005, 1252, "Empty content.");
        } else {
            this.f17878o.a(new b.InterfaceC0327b() { // from class: sg.bigo.ads.ad.interstitial.h.2
                @Override // sg.bigo.ads.ad.b.InterfaceC0327b
                public final void a() {
                }

                @Override // sg.bigo.ads.ad.b.InterfaceC0327b
                public final void a(sg.bigo.ads.api.core.d dVar) {
                }
            });
            aVar.a(this);
        }
    }

    @Override // sg.bigo.ads.ad.b
    public final void d() {
        super.d();
        sg.bigo.ads.ad.banner.c<h> cVar = this.f17878o;
        if (cVar != null) {
            cVar.d();
        }
    }

    @Override // sg.bigo.ads.ad.interstitial.e, sg.bigo.ads.ad.c, sg.bigo.ads.ad.b, sg.bigo.ads.api.Ad
    public final void destroy() {
        if (this.f17609i) {
            return;
        }
        this.f17879p = null;
        super.destroy();
        this.f17878o.a();
    }

    @Override // sg.bigo.ads.ad.b
    public final void g() {
        if (!this.f17880q || this.f17881r) {
            u();
        } else {
            sg.bigo.ads.common.k.a.a(0, 3, "InterstitialBannerAd", "BannerAd report impression AdEvent depend on om callback.");
        }
    }

    @Override // sg.bigo.ads.api.Ad
    public final String getCreativeId() {
        sg.bigo.ads.ad.banner.c<h> cVar = this.f17878o;
        return cVar != null ? cVar.c() : "";
    }

    @Override // sg.bigo.ads.ad.b
    public final void h() {
        super.h();
        u();
    }

    @Override // sg.bigo.ads.ad.interstitial.e
    protected final boolean r() {
        return false;
    }

    @Override // sg.bigo.ads.ad.interstitial.e
    protected final Class<? extends sg.bigo.ads.controller.f.b<?>> t() {
        return g.class;
    }
}
