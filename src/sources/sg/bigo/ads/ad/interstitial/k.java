package sg.bigo.ads.ad.interstitial;

import android.app.Activity;
import android.view.ViewGroup;
import android.widget.Button;
import sg.bigo.ads.R;
import sg.bigo.ads.api.VideoController;

/* loaded from: classes4.dex */
public abstract class k extends c<m> {
    protected Button A;

    /* renamed from: a, reason: collision with root package name */
    private n f18110a;
    protected sg.bigo.ads.ad.a.c y;
    protected ViewGroup z;

    protected k(Activity activity) {
        super(activity);
    }

    protected int I() {
        return 1;
    }

    protected final n J() {
        if (this.f18110a == null) {
            this.f18110a = new n(this.y);
        }
        return this.f18110a;
    }

    protected final VideoController K() {
        sg.bigo.ads.ad.a.c cVar = this.y;
        if (cVar != null) {
            return cVar.getVideoController();
        }
        return null;
    }

    protected final boolean L() {
        return this.v != 0 && ((m) this.v).r();
    }

    @Override // sg.bigo.ads.ad.interstitial.c, sg.bigo.ads.controller.f.b, sg.bigo.ads.api.core.BaseAdActivityImpl
    public void d() {
    }

    @Override // sg.bigo.ads.ad.interstitial.c, sg.bigo.ads.controller.f.b, sg.bigo.ads.api.core.BaseAdActivityImpl
    public void e() {
        if (L()) {
            return;
        }
        super.e();
    }

    @Override // sg.bigo.ads.ad.interstitial.c
    protected void g() {
        this.y = ((m) this.v).f18111o;
        ViewGroup viewGroup = (ViewGroup) e(R.id.inter_native_ad_view);
        this.z = viewGroup;
        if (viewGroup == null) {
            a("can not find ad root view.");
        }
    }

    @Override // sg.bigo.ads.ad.interstitial.c, sg.bigo.ads.controller.f.b, sg.bigo.ads.api.core.BaseAdActivityImpl
    public void x() {
        super.x();
        VideoController K = K();
        if (K != null) {
            K.setVideoLifeCallback(null);
            K.setLoadHTMLCallback(null);
            K.setProgressChangeListener(null);
        }
    }
}
