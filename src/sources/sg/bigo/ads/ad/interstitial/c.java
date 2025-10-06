package sg.bigo.ads.ad.interstitial;

import android.app.Activity;
import android.view.ViewGroup;
import android.view.Window;
import java.util.concurrent.atomic.AtomicBoolean;
import sg.bigo.ads.R;
import sg.bigo.ads.ad.interstitial.AdCountDownButton;
import sg.bigo.ads.ad.interstitial.e;
import sg.bigo.ads.common.utils.s;

/* loaded from: classes4.dex */
public abstract class c<T extends e> extends sg.bigo.ads.controller.f.b<T> implements e.b {

    /* renamed from: a, reason: collision with root package name */
    private final AtomicBoolean f17851a;
    protected T v;
    protected ViewGroup w;
    protected AdCountDownButton x;

    protected c(Activity activity) {
        super(activity);
        this.f17851a = new AtomicBoolean(false);
    }

    private void a() {
        Window window = this.C.getWindow();
        if (window != null) {
            s.a(window);
        }
    }

    private void b() {
        AdCountDownButton adCountDownButton = (AdCountDownButton) e(R.id.inter_btn_close);
        this.x = adCountDownButton;
        if (adCountDownButton != null) {
            adCountDownButton.setOnCloseListener(new AdCountDownButton.a() { // from class: sg.bigo.ads.ad.interstitial.c.1
                @Override // sg.bigo.ads.ad.interstitial.AdCountDownButton.a
                public final void a() {
                    c.this.a(true);
                }
            });
        }
    }

    @Override // sg.bigo.ads.controller.f.b, sg.bigo.ads.api.core.BaseAdActivityImpl
    public void A() {
        super.A();
        try {
            this.v = (T) this.D;
            a();
            d(R.layout.bigo_ad_activity_interstitial);
            if (c()) {
                return;
            }
            B();
        } catch (Exception unused) {
            a("Illegal InterstitialAd.");
        }
    }

    protected final void B() {
        f();
        this.w = (ViewGroup) e(R.id.inter_main);
        Activity activity = this.C;
        int C = C();
        ViewGroup viewGroup = this.w;
        sg.bigo.ads.common.utils.a.a(activity, C, viewGroup, viewGroup != null);
        b();
        g();
        this.v.a(this);
        this.v.s();
    }

    protected abstract int C();

    protected abstract boolean D();

    public final void E() {
        if (this.v != null && this.f17851a.compareAndSet(false, true)) {
            this.v.a(v(), 0);
        }
        M();
    }

    @Override // sg.bigo.ads.controller.f.b, sg.bigo.ads.api.core.BaseAdActivityImpl
    public void F() {
    }

    @Override // sg.bigo.ads.api.core.BaseAdActivityImpl
    public final void G() {
        if (this.v == null || !this.f17851a.compareAndSet(false, true)) {
            return;
        }
        this.v.a(v(), 1);
    }

    @Override // sg.bigo.ads.ad.interstitial.e.b
    public void H() {
    }

    protected final void a(String str) {
        T t = this.v;
        if (t != null) {
            t.a(str);
        }
        M();
    }

    protected void a(boolean z) {
        E();
    }

    protected abstract boolean c();

    @Override // sg.bigo.ads.controller.f.b, sg.bigo.ads.api.core.BaseAdActivityImpl
    public void d() {
        AdCountDownButton adCountDownButton = this.x;
        if (adCountDownButton == null || adCountDownButton.f17712c) {
            return;
        }
        this.x.b();
    }

    @Override // sg.bigo.ads.api.core.BaseAdActivityImpl
    public final void d(boolean z) {
        if (z) {
            a();
        }
    }

    @Override // sg.bigo.ads.controller.f.b, sg.bigo.ads.api.core.BaseAdActivityImpl
    public void e() {
        AdCountDownButton adCountDownButton = this.x;
        if (adCountDownButton == null || adCountDownButton.f17712c) {
            return;
        }
        this.x.a();
    }

    protected abstract void f();

    protected abstract void g();

    protected int v() {
        return 1;
    }

    public void w() {
    }

    @Override // sg.bigo.ads.controller.f.b, sg.bigo.ads.api.core.BaseAdActivityImpl
    public void x() {
        super.x();
        AdCountDownButton adCountDownButton = this.x;
        if (adCountDownButton != null && adCountDownButton.f17711b != null) {
            adCountDownButton.f17711b.b();
        }
        if (this.v != null && this.f17851a.compareAndSet(false, true)) {
            this.v.a(v(), 2);
        }
        T t = this.v;
        if (t != null) {
            t.destroy();
        }
    }
}
