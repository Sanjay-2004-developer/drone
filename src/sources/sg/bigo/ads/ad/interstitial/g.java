package sg.bigo.ads.ad.interstitial;

import android.app.Activity;
import android.graphics.Point;
import android.view.View;
import android.widget.RelativeLayout;
import sg.bigo.ads.R;
import sg.bigo.ads.common.utils.t;
import sg.bigo.ads.common.utils.u;

/* loaded from: classes4.dex */
public class g extends c<h> {

    /* renamed from: a, reason: collision with root package name */
    private RelativeLayout f17876a;

    protected g(Activity activity) {
        super(activity);
    }

    @Override // sg.bigo.ads.ad.interstitial.c
    protected final int C() {
        return R.layout.bigo_ad_activity_interstitial_banner;
    }

    @Override // sg.bigo.ads.ad.interstitial.c
    protected final boolean D() {
        return false;
    }

    @Override // sg.bigo.ads.ad.interstitial.c
    protected final boolean c() {
        return false;
    }

    @Override // sg.bigo.ads.ad.interstitial.c
    protected final void f() {
    }

    @Override // sg.bigo.ads.ad.interstitial.c
    protected final void g() {
        if (this.v == 0) {
            a("Illegal InterstitialAd.");
            return;
        }
        ((h) this.v).f17879p = new sg.bigo.ads.ad.banner.f() { // from class: sg.bigo.ads.ad.interstitial.g.1
            @Override // sg.bigo.ads.ad.banner.f
            public final void a() {
                g.this.a(true);
            }

            @Override // sg.bigo.ads.ad.banner.f
            public final void a(Point point, sg.bigo.ads.api.core.e eVar) {
            }

            @Override // sg.bigo.ads.ad.banner.f
            public final void a(String str) {
            }

            @Override // sg.bigo.ads.ad.banner.f
            public final void b() {
            }
        };
        this.f17876a = (RelativeLayout) this.w.findViewById(R.id.inter_banner_container);
        h hVar = (h) this.v;
        if (!sg.bigo.ads.common.f.c.b()) {
            t.a("adView() must run on UI thread");
        }
        View b2 = hVar.f17878o.b();
        hVar.a(b2, false);
        if (b2 != null) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            layoutParams.addRule(13);
            u.a(b2, this.f17876a, layoutParams, 0);
        }
    }

    @Override // sg.bigo.ads.ad.interstitial.c, sg.bigo.ads.controller.f.b, sg.bigo.ads.api.core.BaseAdActivityImpl
    public final void x() {
        super.x();
        RelativeLayout relativeLayout = this.f17876a;
        if (relativeLayout != null) {
            relativeLayout.removeAllViews();
        }
    }
}
