package sg.bigo.ads.p447ad.interstitial;

import android.app.Activity;
import android.view.ViewGroup;
import android.widget.Button;
import sg.bigo.ads.C8922R;
import sg.bigo.ads.api.VideoController;
import sg.bigo.ads.p447ad.p448a.C8936c;

/* renamed from: sg.bigo.ads.ad.interstitial.k */
/* loaded from: classes4.dex */
public abstract class AbstractC8973k extends AbstractC8965c<C8975m> {

    /* renamed from: A */
    protected Button f25859A;

    /* renamed from: a */
    private C8976n f25860a;

    /* renamed from: y */
    protected C8936c f25861y;

    /* renamed from: z */
    protected ViewGroup f25862z;

    protected AbstractC8973k(Activity activity) {
        super(activity);
    }

    /* renamed from: I */
    protected int mo29589I() {
        return 1;
    }

    /* renamed from: J */
    protected final C8976n m29883J() {
        if (this.f25860a == null) {
            this.f25860a = new C8976n(this.f25861y);
        }
        return this.f25860a;
    }

    /* renamed from: K */
    protected final VideoController m29884K() {
        C8936c c8936c = this.f25861y;
        if (c8936c != null) {
            return c8936c.getVideoController();
        }
        return null;
    }

    /* renamed from: L */
    protected final boolean m29885L() {
        return this.f25579v != 0 && ((C8975m) this.f25579v).mo29811r();
    }

    @Override // sg.bigo.ads.p447ad.interstitial.AbstractC8965c, sg.bigo.ads.controller.p487f.AbstractC9194b, sg.bigo.ads.api.core.BaseAdActivityImpl
    /* renamed from: d */
    public void mo29727d() {
    }

    @Override // sg.bigo.ads.p447ad.interstitial.AbstractC8965c, sg.bigo.ads.controller.p487f.AbstractC9194b, sg.bigo.ads.api.core.BaseAdActivityImpl
    /* renamed from: e */
    public void mo29728e() {
        if (m29885L()) {
            return;
        }
        super.mo29728e();
    }

    @Override // sg.bigo.ads.p447ad.interstitial.AbstractC8965c
    /* renamed from: g */
    protected void mo29593g() {
        this.f25861y = ((C8975m) this.f25579v).f25863o;
        ViewGroup viewGroup = (ViewGroup) m30059e(C8922R.id.inter_native_ad_view);
        this.f25862z = viewGroup;
        if (viewGroup == null) {
            m29806a("can not find ad root view.");
        }
    }

    @Override // sg.bigo.ads.p447ad.interstitial.AbstractC8965c, sg.bigo.ads.controller.p487f.AbstractC9194b, sg.bigo.ads.api.core.BaseAdActivityImpl
    /* renamed from: x */
    public void mo29744x() {
        super.mo29744x();
        VideoController m29884K = m29884K();
        if (m29884K != null) {
            m29884K.setVideoLifeCallback(null);
            m29884K.setLoadHTMLCallback(null);
            m29884K.setProgressChangeListener(null);
        }
    }
}
