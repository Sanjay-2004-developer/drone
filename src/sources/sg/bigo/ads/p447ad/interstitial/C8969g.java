package sg.bigo.ads.p447ad.interstitial;

import android.app.Activity;
import android.graphics.Point;
import android.view.View;
import android.widget.RelativeLayout;
import sg.bigo.ads.C8922R;
import sg.bigo.ads.api.core.C9009e;
import sg.bigo.ads.common.p465f.C9060c;
import sg.bigo.ads.common.utils.C9135t;
import sg.bigo.ads.common.utils.C9136u;
import sg.bigo.ads.p447ad.banner.InterfaceC8949f;

/* renamed from: sg.bigo.ads.ad.interstitial.g */
/* loaded from: classes4.dex */
public class C8969g extends AbstractC8965c<C8970h> {

    /* renamed from: a */
    private RelativeLayout f25606a;

    protected C8969g(Activity activity) {
        super(activity);
    }

    @Override // sg.bigo.ads.p447ad.interstitial.AbstractC8965c
    /* renamed from: C */
    protected final int mo29801C() {
        return C8922R.layout.bigo_ad_activity_interstitial_banner;
    }

    @Override // sg.bigo.ads.p447ad.interstitial.AbstractC8965c
    /* renamed from: D */
    protected final boolean mo29802D() {
        return false;
    }

    @Override // sg.bigo.ads.p447ad.interstitial.AbstractC8965c
    /* renamed from: c */
    protected final boolean mo29726c() {
        return false;
    }

    @Override // sg.bigo.ads.p447ad.interstitial.AbstractC8965c
    /* renamed from: f */
    protected final void mo29729f() {
    }

    @Override // sg.bigo.ads.p447ad.interstitial.AbstractC8965c
    /* renamed from: g */
    protected final void mo29593g() {
        if (this.f25579v == 0) {
            m29806a("Illegal InterstitialAd.");
            return;
        }
        ((C8970h) this.f25579v).f25609p = new InterfaceC8949f() { // from class: sg.bigo.ads.ad.interstitial.g.1
            @Override // sg.bigo.ads.p447ad.banner.InterfaceC8949f
            /* renamed from: a */
            public final void mo29670a() {
                C8969g.this.mo29723a(true);
            }

            @Override // sg.bigo.ads.p447ad.banner.InterfaceC8949f
            /* renamed from: a */
            public final void mo29671a(Point point, C9009e c9009e) {
            }

            @Override // sg.bigo.ads.p447ad.banner.InterfaceC8949f
            /* renamed from: a */
            public final void mo29672a(String str) {
            }

            @Override // sg.bigo.ads.p447ad.banner.InterfaceC8949f
            /* renamed from: b */
            public final void mo29673b() {
            }
        };
        this.f25606a = (RelativeLayout) this.f25580w.findViewById(C8922R.id.inter_banner_container);
        C8970h c8970h = (C8970h) this.f25579v;
        if (!C9060c.m30446b()) {
            C9135t.m30804a("adView() must run on UI thread");
        }
        View m29618b = c8970h.f25608o.m29618b();
        c8970h.m29683a(m29618b, false);
        if (m29618b != null) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            layoutParams.addRule(13);
            C9136u.m30810a(m29618b, this.f25606a, layoutParams, 0);
        }
    }

    @Override // sg.bigo.ads.p447ad.interstitial.AbstractC8965c, sg.bigo.ads.controller.p487f.AbstractC9194b, sg.bigo.ads.api.core.BaseAdActivityImpl
    /* renamed from: x */
    public final void mo29744x() {
        super.mo29744x();
        RelativeLayout relativeLayout = this.f25606a;
        if (relativeLayout != null) {
            relativeLayout.removeAllViews();
        }
    }
}
