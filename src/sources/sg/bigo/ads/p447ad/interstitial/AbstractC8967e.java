package sg.bigo.ads.p447ad.interstitial;

import android.os.SystemClock;
import sg.bigo.ads.api.InterstitialAd;
import sg.bigo.ads.api.core.C9011g;
import sg.bigo.ads.common.p456b.C9025a;
import sg.bigo.ads.controller.p487f.AbstractC9194b;
import sg.bigo.ads.controller.p488g.C9204d;
import sg.bigo.ads.core.p498d.C9252a;
import sg.bigo.ads.p447ad.AbstractC8940b;
import sg.bigo.ads.p447ad.AbstractC8950c;

/* renamed from: sg.bigo.ads.ad.interstitial.e */
/* loaded from: classes4.dex */
public abstract class AbstractC8967e extends AbstractC8950c<InterstitialAd> implements InterstitialAd {

    /* renamed from: n */
    protected b f25585n;

    /* renamed from: o */
    private long f25586o;

    /* renamed from: sg.bigo.ads.ad.interstitial.e$a */
    public interface a<T extends AbstractC8967e> {
        T getAdInstance(C9011g c9011g);
    }

    /* renamed from: sg.bigo.ads.ad.interstitial.e$b */
    interface b {
        /* renamed from: H */
        void mo29805H();

        /* renamed from: w */
        void mo29595w();
    }

    public AbstractC8967e(C9011g c9011g) {
        super(c9011g);
    }

    /* renamed from: a */
    public void mo29808a(int i2, int i3) {
        mo29559f();
        C9252a.m31136a(this.f25308b.f26070a, i2, this.f25586o > 0 ? SystemClock.elapsedRealtime() - this.f25586o : 0L, i3);
    }

    /* renamed from: a */
    public final void m29809a(String str) {
        m29550a(2003, str);
    }

    @Override // sg.bigo.ads.p447ad.AbstractC8940b
    /* renamed from: a */
    public final void mo29510a(AbstractC8940b.a<InterstitialAd> aVar) {
        super.mo29510a(aVar);
        mo29597b(aVar);
    }

    /* renamed from: a */
    public final void m29810a(b bVar) {
        this.f25585n = bVar;
    }

    /* renamed from: b */
    protected abstract void mo29597b(AbstractC8940b.a<InterstitialAd> aVar);

    @Override // sg.bigo.ads.p447ad.AbstractC8950c, sg.bigo.ads.p447ad.AbstractC8940b, sg.bigo.ads.api.InterfaceC8983Ad
    public void destroy() {
        super.destroy();
        this.f25585n = null;
    }

    /* renamed from: r */
    protected abstract boolean mo29811r();

    /* renamed from: s */
    public final void m29812s() {
        m29568p();
        if (this.f25307a != null) {
            this.f25307a.onAdOpened();
        }
        this.f25586o = SystemClock.elapsedRealtime();
        C9252a.m31129a(this.f25308b.f26070a);
    }

    @Override // sg.bigo.ads.api.InterstitialAd
    public void show() {
        C9252a.m31168d(mo29513o());
        if (isExpired()) {
            m29550a(2000, "The ad is expired.");
            return;
        }
        if (this.f25315i) {
            m29550a(2000, "The ad is destroyed.");
        } else if (mo29562i()) {
            m29550a(2003, "This ad cannot be shown repeatedly");
        } else {
            if (C9204d.m30961a(C9025a.f26104a, mo29598t(), this)) {
                return;
            }
            m29550a(2004, "This ad cannot be open");
        }
    }

    /* renamed from: t */
    protected abstract Class<? extends AbstractC9194b<?>> mo29598t();
}
