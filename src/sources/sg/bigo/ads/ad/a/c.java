package sg.bigo.ads.ad.a;

import android.graphics.Bitmap;
import android.graphics.Point;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.List;
import sg.bigo.ads.ad.b;
import sg.bigo.ads.api.AdIconView;
import sg.bigo.ads.api.AdOptionsView;
import sg.bigo.ads.api.MediaView;
import sg.bigo.ads.api.NativeAd;
import sg.bigo.ads.api.NativeAdView;
import sg.bigo.ads.api.VideoController;
import sg.bigo.ads.api.core.c;
import sg.bigo.ads.api.core.m;
import sg.bigo.ads.api.core.n;
import sg.bigo.ads.common.utils.q;
import sg.bigo.ads.core.adview.g;
import sg.bigo.ads.core.c.c;

/* loaded from: classes4.dex */
public class c extends e<NativeAd> implements NativeAd, g {

    /* renamed from: n, reason: collision with root package name */
    private sg.bigo.ads.common.h.e f17575n;

    /* renamed from: q, reason: collision with root package name */
    protected final n f17576q;

    /* renamed from: r, reason: collision with root package name */
    protected sg.bigo.ads.core.c.b f17577r;

    /* renamed from: s, reason: collision with root package name */
    protected ViewGroup f17578s;
    protected MediaView t;
    public int u;

    public c(sg.bigo.ads.api.core.g gVar) {
        super(gVar);
        this.f17575n = null;
        this.u = 0;
        this.f17576q = (n) gVar.f18298a;
    }

    private void a(Point point, int i2, int i3) {
        c.b K = this.f17576q.K();
        sg.bigo.ads.api.core.e a2 = sg.bigo.ads.controller.g.d.a(sg.bigo.ads.common.b.a.f18332a, K.b(), K.a(), K.f(), this.f17576q.a(2), K.c(), this);
        l();
        a(point, i3, i2, a2);
        sg.bigo.ads.core.c.b bVar = this.f17577r;
        if (bVar != null) {
            bVar.a(com.iab.omid.library.bigosg.b.a.a.CLICK);
        }
    }

    private static void a(ViewGroup viewGroup, View view) {
        Object tag = view.getTag();
        if (tag == null) {
            throw new IllegalStateException("Have you added a valid tag in AdComponentView?");
        }
        if (viewGroup.findViewWithTag(tag) == null) {
            throw new IllegalStateException("The target AdComponentView must be contained in NativeAdView.");
        }
    }

    private boolean a(ViewGroup viewGroup) {
        if (viewGroup == null) {
            a(2001, "NativeAdView cannot be null.");
            return false;
        }
        if (isExpired()) {
            a(2000, "The ad is expired.");
            return false;
        }
        if (!this.f17609i) {
            return true;
        }
        a(2000, "The ad is destroyed.");
        return false;
    }

    public final void a(int i2) {
        this.f17576q.d(i2);
    }

    @Override // sg.bigo.ads.core.adview.g
    public final void a(int i2, int i3, int i4, int i5) {
        a(new Point(i2, i3), i4, i5);
    }

    public final void a(long j2) {
        this.f17576q.b(j2);
    }

    protected void a(ViewGroup viewGroup, MediaView mediaView, View view, AdOptionsView adOptionsView, List<View> list, int i2, View... viewArr) {
        sg.bigo.ads.core.c.c cVar;
        this.f17578s = viewGroup;
        viewGroup.setTag(11);
        int i3 = 1;
        if (view != null) {
            view.setTag(1);
            a(viewGroup, view);
            n.a ac = this.f17576q.ac();
            if (ac != null) {
                if (view instanceof ImageView) {
                    new sg.bigo.ads.common.h.a((ImageView) view).a(ac.a(), this.f17576q.aa());
                } else if (view instanceof AdIconView) {
                    ((AdIconView) view).a(ac.a(), this.f17576q.aa());
                }
            }
            a.a(viewGroup, view, i2, this, this.u);
            i3 = 5;
        }
        if (adOptionsView != null) {
            adOptionsView.setTag(4);
            a(viewGroup, adOptionsView);
            n nVar = this.f17576q;
            adOptionsView.a(nVar, nVar.i());
            i3 |= 8;
        }
        if (mediaView != null) {
            mediaView.setTag(5);
            a(viewGroup, mediaView);
            a(mediaView);
            a.a(viewGroup, mediaView, i2, this, this.u);
            i3 |= 2;
            this.t = mediaView;
        }
        for (View view2 : a.b(list)) {
            if (view2 != null) {
                a.a(viewGroup, view2, i2, this, this.u);
            }
        }
        cVar = c.a.f19466a;
        this.f17577r = cVar.a(u(), v(), this.f17578s, viewArr);
        a("render_style", Integer.valueOf(i3));
        p();
        this.f17603c = viewGroup;
        q();
    }

    public void a(ViewGroup viewGroup, MediaView mediaView, ImageView imageView, AdOptionsView adOptionsView, List<View> list, int i2, View... viewArr) {
        a(viewGroup, mediaView, (View) imageView, adOptionsView, list, i2, viewArr);
    }

    @Override // sg.bigo.ads.ad.b
    public final void a(b.a<NativeAd> aVar) {
        super.a(aVar);
        a(aVar, this.f17602b.f18299b.d());
    }

    public void a(final b.a<NativeAd> aVar, int i2) {
        final String aB = this.f17576q.aB();
        if (q.a((CharSequence) aB)) {
            aVar.a(this, 1006, IronSourceConstants.RV_AUCTION_REQUEST, "Missing media image.");
            return;
        }
        final long elapsedRealtime = SystemClock.elapsedRealtime();
        if (i2 == 0) {
            sg.bigo.ads.common.h.c.a(aB, this.f17576q.aa(), new sg.bigo.ads.common.h.e() { // from class: sg.bigo.ads.ad.a.c.1
                @Override // sg.bigo.ads.common.h.e
                public final void a(int i3, String str, String str2) {
                    c.this.f17576q.b(str2);
                    aVar.a(c.this, 1006, i3, "Failed to download media image: ".concat(String.valueOf(str)));
                    sg.bigo.ads.core.d.a.a((sg.bigo.ads.api.core.c) c.this.f17576q, aB, str, SystemClock.elapsedRealtime() - elapsedRealtime, 0L, 1, str2, false);
                }

                @Override // sg.bigo.ads.common.h.e
                public final void a(Bitmap bitmap, sg.bigo.ads.common.h.d dVar) {
                    c.this.f17576q.b(dVar.f18537b);
                    m mVar = new m();
                    mVar.f18310a = bitmap.getWidth();
                    mVar.f18311b = bitmap.getHeight();
                    mVar.f18313d = dVar.f18538c;
                    c.this.f17576q.a(mVar);
                    c.this.a(bitmap);
                    c.this.a("is_cache", Boolean.valueOf(dVar.f18536a != 1));
                    aVar.a(c.this);
                    sg.bigo.ads.core.d.a.a((sg.bigo.ads.api.core.c) c.this.f17576q, aB, dVar.f18536a, SystemClock.elapsedRealtime() - elapsedRealtime, dVar.f18538c, 0, 1, dVar.f18537b, false);
                }
            });
            return;
        }
        if (i2 == 1) {
            sg.bigo.ads.common.h.c.a(aB, this.f17576q.aa(), new sg.bigo.ads.common.h.e() { // from class: sg.bigo.ads.ad.a.c.2
                @Override // sg.bigo.ads.common.h.e
                public final void a(int i3, String str, String str2) {
                    c.this.f17576q.b(str2);
                    sg.bigo.ads.core.d.a.a((sg.bigo.ads.api.core.c) c.this.f17576q, aB, str, SystemClock.elapsedRealtime() - elapsedRealtime, 0L, 1, str2, false);
                }

                @Override // sg.bigo.ads.common.h.e
                public final void a(Bitmap bitmap, sg.bigo.ads.common.h.d dVar) {
                    c.this.f17576q.b(dVar.f18537b);
                    m mVar = new m();
                    mVar.f18310a = bitmap.getWidth();
                    mVar.f18311b = bitmap.getHeight();
                    mVar.f18313d = dVar.f18538c;
                    c.this.f17576q.a(mVar);
                    c.this.a(bitmap);
                    sg.bigo.ads.core.d.a.a((sg.bigo.ads.api.core.c) c.this.f17576q, aB, dVar.f18536a, SystemClock.elapsedRealtime() - elapsedRealtime, dVar.f18538c, 0, 1, dVar.f18537b, false);
                }
            });
        }
        aVar.a(this);
    }

    protected void a(MediaView mediaView) {
        if (this.f17602b.f18299b.d() == 2) {
            final long elapsedRealtime = SystemClock.elapsedRealtime();
            this.f17575n = new sg.bigo.ads.common.h.e() { // from class: sg.bigo.ads.ad.a.c.3
                @Override // sg.bigo.ads.common.h.e
                public final void a(int i2, String str, String str2) {
                    sg.bigo.ads.core.d.a.a((sg.bigo.ads.api.core.c) c.this.f17576q, c.this.f17576q.aB(), str, SystemClock.elapsedRealtime() - elapsedRealtime, 0L, 1, str2, false);
                }

                @Override // sg.bigo.ads.common.h.e
                public final void a(Bitmap bitmap, sg.bigo.ads.common.h.d dVar) {
                    sg.bigo.ads.core.d.a.a((sg.bigo.ads.api.core.c) c.this.f17576q, c.this.f17576q.aB(), dVar.f18536a, SystemClock.elapsedRealtime() - elapsedRealtime, dVar.f18538c, 0, 1, dVar.f18537b, false);
                }
            };
        }
        mediaView.a(this.f17576q, this.f17575n);
    }

    @Override // sg.bigo.ads.ad.b
    public void d() {
        super.d();
        sg.bigo.ads.core.c.b bVar = this.f17577r;
        if (bVar != null) {
            bVar.a();
        }
    }

    @Override // sg.bigo.ads.ad.c, sg.bigo.ads.ad.b, sg.bigo.ads.api.Ad
    public void destroy() {
        super.destroy();
        sg.bigo.ads.core.c.b bVar = this.f17577r;
        if (bVar != null) {
            bVar.b();
        }
        this.f17603c = null;
        this.f17578s = null;
        MediaView mediaView = this.t;
        if (mediaView != null) {
            mediaView.c();
            this.t = null;
        }
        this.f17611k = -1;
        this.f17575n = null;
    }

    @Override // sg.bigo.ads.api.NativeAd
    public String getAdvertiser() {
        return this.f17576q.f();
    }

    @Override // sg.bigo.ads.api.NativeAd
    public String getCallToAction() {
        return this.f17576q.r();
    }

    @Override // sg.bigo.ads.api.Ad
    public String getCreativeId() {
        n nVar = this.f17576q;
        return nVar != null ? nVar.w() : "";
    }

    @Override // sg.bigo.ads.api.NativeAd
    public NativeAd.CreativeType getCreativeType() {
        return NativeAd.CreativeType.IMAGE;
    }

    @Override // sg.bigo.ads.api.NativeAd
    public String getDescription() {
        return this.f17576q.q();
    }

    @Override // sg.bigo.ads.api.NativeAd
    public c.d getPopPage() {
        return this.f17576q.n();
    }

    @Override // sg.bigo.ads.api.NativeAd
    public String getTitle() {
        return this.f17576q.p();
    }

    @Override // sg.bigo.ads.api.NativeAd
    public VideoController getVideoController() {
        return null;
    }

    @Override // sg.bigo.ads.api.NativeAd
    public String getWarning() {
        c.e y = this.f17576q.y();
        return y != null ? y.c() : "";
    }

    @Override // sg.bigo.ads.api.NativeAd
    public boolean hasIcon() {
        n.a ac = this.f17576q.ac();
        return (ac == null || q.a((CharSequence) ac.a())) ? false : true;
    }

    @Override // sg.bigo.ads.ad.b
    public final /* bridge */ /* synthetic */ sg.bigo.ads.api.core.c o() {
        return this.f17576q;
    }

    @Override // sg.bigo.ads.api.NativeAd
    public void registerViewForInteraction(ViewGroup viewGroup, MediaView mediaView, ImageView imageView, AdOptionsView adOptionsView, List<View> list) {
        if (a(viewGroup)) {
            a(viewGroup, mediaView, (View) imageView, adOptionsView, list, 1, null);
        }
    }

    @Override // sg.bigo.ads.api.NativeAd
    public void registerViewForInteraction(NativeAdView nativeAdView, MediaView mediaView, AdIconView adIconView, AdOptionsView adOptionsView, List<View> list) {
        if (a(nativeAdView)) {
            a(nativeAdView, mediaView, adIconView, adOptionsView, list, 1, null);
        }
    }

    public final n t() {
        return this.f17576q;
    }

    protected List<sg.bigo.ads.core.c.a> u() {
        return a.a(this.f17576q.D());
    }

    protected boolean v() {
        return false;
    }

    public final void w() {
        a((Point) null, 8, 22);
    }
}
