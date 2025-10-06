package sg.bigo.ads.p447ad.interstitial;

import android.app.Activity;
import android.view.ViewGroup;
import android.view.Window;
import java.util.concurrent.atomic.AtomicBoolean;
import sg.bigo.ads.C8922R;
import sg.bigo.ads.common.utils.C9116a;
import sg.bigo.ads.common.utils.C9134s;
import sg.bigo.ads.controller.p487f.AbstractC9194b;
import sg.bigo.ads.p447ad.interstitial.AbstractC8967e;
import sg.bigo.ads.p447ad.interstitial.AdCountDownButton;

/* renamed from: sg.bigo.ads.ad.interstitial.c */
/* loaded from: classes4.dex */
public abstract class AbstractC8965c<T extends AbstractC8967e> extends AbstractC9194b<T> implements AbstractC8967e.b {

    /* renamed from: a */
    private final AtomicBoolean f25578a;

    /* renamed from: v */
    protected T f25579v;

    /* renamed from: w */
    protected ViewGroup f25580w;

    /* renamed from: x */
    protected AdCountDownButton f25581x;

    protected AbstractC8965c(Activity activity) {
        super(activity);
        this.f25578a = new AtomicBoolean(false);
    }

    /* renamed from: a */
    private void m29798a() {
        Window window = this.f26047C.getWindow();
        if (window != null) {
            C9134s.m30803a(window);
        }
    }

    /* renamed from: b */
    private void m29799b() {
        AdCountDownButton adCountDownButton = (AdCountDownButton) m30059e(C8922R.id.inter_btn_close);
        this.f25581x = adCountDownButton;
        if (adCountDownButton != null) {
            adCountDownButton.setOnCloseListener(new AdCountDownButton.InterfaceC8953a() { // from class: sg.bigo.ads.ad.interstitial.c.1
                @Override // sg.bigo.ads.p447ad.interstitial.AdCountDownButton.InterfaceC8953a
                /* renamed from: a */
                public final void mo29708a() {
                    AbstractC8965c.this.mo29723a(true);
                }
            });
        }
    }

    @Override // sg.bigo.ads.controller.p487f.AbstractC9194b, sg.bigo.ads.api.core.BaseAdActivityImpl
    /* renamed from: A */
    public void mo29587A() {
        super.mo29587A();
        try {
            this.f25579v = (T) this.f26971D;
            m29798a();
            m30058d(C8922R.layout.bigo_ad_activity_interstitial);
            if (mo29726c()) {
                return;
            }
            m29800B();
        } catch (Exception unused) {
            m29806a("Illegal InterstitialAd.");
        }
    }

    /* renamed from: B */
    protected final void m29800B() {
        mo29729f();
        this.f25580w = (ViewGroup) m30059e(C8922R.id.inter_main);
        Activity activity = this.f26047C;
        int mo29801C = mo29801C();
        ViewGroup viewGroup = this.f25580w;
        C9116a.m30692a(activity, mo29801C, viewGroup, viewGroup != null);
        m29799b();
        mo29593g();
        this.f25579v.m29810a(this);
        this.f25579v.m29812s();
    }

    /* renamed from: C */
    protected abstract int mo29801C();

    /* renamed from: D */
    protected abstract boolean mo29802D();

    /* renamed from: E */
    public final void m29803E() {
        if (this.f25579v != null && this.f25578a.compareAndSet(false, true)) {
            this.f25579v.mo29808a(mo29743v(), 0);
        }
        mo30056M();
    }

    @Override // sg.bigo.ads.controller.p487f.AbstractC9194b, sg.bigo.ads.api.core.BaseAdActivityImpl
    /* renamed from: F */
    public void mo29588F() {
    }

    @Override // sg.bigo.ads.api.core.BaseAdActivityImpl
    /* renamed from: G */
    public final void mo29804G() {
        if (this.f25579v == null || !this.f25578a.compareAndSet(false, true)) {
            return;
        }
        this.f25579v.mo29808a(mo29743v(), 1);
    }

    @Override // sg.bigo.ads.p447ad.interstitial.AbstractC8967e.b
    /* renamed from: H */
    public void mo29805H() {
    }

    /* renamed from: a */
    protected final void m29806a(String str) {
        T t = this.f25579v;
        if (t != null) {
            t.m29809a(str);
        }
        mo30056M();
    }

    /* renamed from: a */
    protected void mo29723a(boolean z) {
        m29803E();
    }

    /* renamed from: c */
    protected abstract boolean mo29726c();

    @Override // sg.bigo.ads.controller.p487f.AbstractC9194b, sg.bigo.ads.api.core.BaseAdActivityImpl
    /* renamed from: d */
    public void mo29727d() {
        AdCountDownButton adCountDownButton = this.f25581x;
        if (adCountDownButton == null || adCountDownButton.f25429c) {
            return;
        }
        this.f25581x.m29703b();
    }

    @Override // sg.bigo.ads.api.core.BaseAdActivityImpl
    /* renamed from: d */
    public final void mo29807d(boolean z) {
        if (z) {
            m29798a();
        }
    }

    @Override // sg.bigo.ads.controller.p487f.AbstractC9194b, sg.bigo.ads.api.core.BaseAdActivityImpl
    /* renamed from: e */
    public void mo29728e() {
        AdCountDownButton adCountDownButton = this.f25581x;
        if (adCountDownButton == null || adCountDownButton.f25429c) {
            return;
        }
        this.f25581x.m29700a();
    }

    /* renamed from: f */
    protected abstract void mo29729f();

    /* renamed from: g */
    protected abstract void mo29593g();

    /* renamed from: v */
    protected int mo29743v() {
        return 1;
    }

    /* renamed from: w */
    public void mo29595w() {
    }

    @Override // sg.bigo.ads.controller.p487f.AbstractC9194b, sg.bigo.ads.api.core.BaseAdActivityImpl
    /* renamed from: x */
    public void mo29744x() {
        super.mo29744x();
        AdCountDownButton adCountDownButton = this.f25581x;
        if (adCountDownButton != null && adCountDownButton.f25428b != null) {
            adCountDownButton.f25428b.m30756b();
        }
        if (this.f25579v != null && this.f25578a.compareAndSet(false, true)) {
            this.f25579v.mo29808a(mo29743v(), 2);
        }
        T t = this.f25579v;
        if (t != null) {
            t.destroy();
        }
    }
}
