package sg.bigo.ads.ad.interstitial;

import android.os.SystemClock;
import sg.bigo.ads.ad.b;
import sg.bigo.ads.api.InterstitialAd;

/* loaded from: classes4.dex */
public abstract class e extends sg.bigo.ads.ad.c<InterstitialAd> implements InterstitialAd {

    /* renamed from: n, reason: collision with root package name */
    protected b f17855n;

    /* renamed from: o, reason: collision with root package name */
    private long f17856o;

    public interface a<T extends e> {
        T getAdInstance(sg.bigo.ads.api.core.g gVar);
    }

    interface b {
        void H();

        void w();
    }

    public e(sg.bigo.ads.api.core.g gVar) {
        super(gVar);
    }

    public void a(int i2, int i3) {
        f();
        sg.bigo.ads.core.d.a.a(this.f17602b.f18298a, i2, this.f17856o > 0 ? SystemClock.elapsedRealtime() - this.f17856o : 0L, i3);
    }

    public final void a(String str) {
        a(2003, str);
    }

    @Override // sg.bigo.ads.ad.b
    public final void a(b.a<InterstitialAd> aVar) {
        super.a(aVar);
        b(aVar);
    }

    public final void a(b bVar) {
        this.f17855n = bVar;
    }

    protected abstract void b(b.a<InterstitialAd> aVar);

    @Override // sg.bigo.ads.ad.c, sg.bigo.ads.ad.b, sg.bigo.ads.api.Ad
    public void destroy() {
        super.destroy();
        this.f17855n = null;
    }

    protected abstract boolean r();

    public final void s() {
        p();
        if (this.f17601a != null) {
            this.f17601a.onAdOpened();
        }
        this.f17856o = SystemClock.elapsedRealtime();
        sg.bigo.ads.core.d.a.a(this.f17602b.f18298a);
    }

    @Override // sg.bigo.ads.api.InterstitialAd
    public void show() {
        sg.bigo.ads.core.d.a.d(o());
        if (isExpired()) {
            a(2000, "The ad is expired.");
            return;
        }
        if (this.f17609i) {
            a(2000, "The ad is destroyed.");
        } else if (i()) {
            a(2003, "This ad cannot be shown repeatedly");
        } else {
            if (sg.bigo.ads.controller.g.d.a(sg.bigo.ads.common.b.a.f18332a, t(), this)) {
                return;
            }
            a(2004, "This ad cannot be open");
        }
    }

    protected abstract Class<? extends sg.bigo.ads.controller.f.b<?>> t();
}
