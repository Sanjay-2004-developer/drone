package sg.bigo.ads.ad.interstitial;

import android.os.SystemClock;
import android.util.Pair;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import sg.bigo.ads.ad.b;
import sg.bigo.ads.ad.interstitial.e;
import sg.bigo.ads.api.AdError;
import sg.bigo.ads.api.AdInteractionListener;
import sg.bigo.ads.api.InterstitialAd;
import sg.bigo.ads.api.NativeAd;

/* loaded from: classes4.dex */
public class m extends e {

    /* renamed from: o, reason: collision with root package name */
    sg.bigo.ads.ad.a.c f18111o;

    /* renamed from: p, reason: collision with root package name */
    sg.bigo.ads.ad.interstitial.a.b f18112p;

    /* renamed from: q, reason: collision with root package name */
    sg.bigo.ads.ad.interstitial.a.a f18113q;

    /* renamed from: r, reason: collision with root package name */
    b f18114r;

    /* renamed from: s, reason: collision with root package name */
    f f18115s;

    class a implements AdInteractionListener {

        /* renamed from: b, reason: collision with root package name */
        private final AdInteractionListener f18119b;

        a(AdInteractionListener adInteractionListener) {
            this.f18119b = adInteractionListener;
        }

        @Override // sg.bigo.ads.api.AdInteractionListener
        public final void onAdClicked() {
            this.f18119b.onAdClicked();
            if (m.this.f17855n != null) {
                m.this.f17855n.w();
            }
            if (m.this.f18115s != null) {
                m.this.f18115s.f17867k = SystemClock.elapsedRealtime();
            }
        }

        @Override // sg.bigo.ads.api.AdInteractionListener
        public final void onAdClosed() {
            this.f18119b.onAdClosed();
        }

        @Override // sg.bigo.ads.api.AdInteractionListener
        public final void onAdError(AdError adError) {
            this.f18119b.onAdError(adError);
            if (adError.getCode() != 2002 || m.this.f17855n == null) {
                return;
            }
            e.b bVar = m.this.f17855n;
            adError.getMessage();
            bVar.H();
        }

        @Override // sg.bigo.ads.api.AdInteractionListener
        public final void onAdImpression() {
            this.f18119b.onAdImpression();
            if (m.this.f18115s != null) {
                m.this.f18115s.f17868l = SystemClock.elapsedRealtime();
            }
        }

        @Override // sg.bigo.ads.api.AdInteractionListener
        public final void onAdOpened() {
            this.f18119b.onAdOpened();
        }
    }

    class b {

        /* renamed from: a, reason: collision with root package name */
        Map<NativeAd, Pair<sg.bigo.ads.ad.interstitial.a.b, sg.bigo.ads.ad.interstitial.a.a>> f18120a;

        b() {
        }
    }

    public m(sg.bigo.ads.api.core.g gVar) {
        super(gVar);
        sg.bigo.ads.ad.a.c a2 = sg.bigo.ads.ad.a.a.a(gVar);
        if (a2 == null) {
            throw new IllegalArgumentException("Illegal adx type.");
        }
        this.f18111o = a2;
        if (a2 instanceof sg.bigo.ads.ad.a.b) {
            this.f18114r = new b();
        }
        a((sg.bigo.ads.ad.b) a2);
    }

    static /* synthetic */ Pair a(m mVar, NativeAd nativeAd, sg.bigo.ads.api.a.i iVar, sg.bigo.ads.api.core.c cVar) {
        boolean z = nativeAd instanceof sg.bigo.ads.ad.a.d;
        sg.bigo.ads.ad.interstitial.a.b bVar = new sg.bigo.ads.ad.interstitial.a.b(mVar, iVar, cVar, z ? ((sg.bigo.ads.ad.a.d) nativeAd).v : null, z ? ((sg.bigo.ads.ad.a.d) nativeAd).w : null);
        sg.bigo.ads.ad.interstitial.a.a aVar = new sg.bigo.ads.ad.interstitial.a.a(bVar.f17827a, mVar, iVar, cVar, z ? ((sg.bigo.ads.ad.a.d) nativeAd).v : null, z ? ((sg.bigo.ads.ad.a.d) nativeAd).w : null);
        int i2 = bVar.f17827a ? 1 : aVar.f17764a ? 2 : 0;
        if (cVar.c() != null) {
            i2 = cVar.e() ? i2 : 0;
        }
        cVar.b(i2);
        cVar.c((bVar.f17827a || (aVar.f17765b instanceof sg.bigo.ads.ad.interstitial.a.a.b)) ? 1 : 2);
        return new Pair(bVar, aVar);
    }

    @Override // sg.bigo.ads.ad.interstitial.e
    public final void a(int i2, int i3) {
        super.a(i2, i3);
        f fVar = this.f18115s;
        if (fVar != null) {
            fVar.f17875s = true;
            fVar.f17869m = SystemClock.elapsedRealtime();
        }
    }

    @Override // sg.bigo.ads.ad.b
    public final <ValueType> ValueType b(String str, ValueType valuetype) {
        return (ValueType) this.f18111o.b(str, valuetype);
    }

    @Override // sg.bigo.ads.ad.interstitial.e
    protected void b(final b.a<InterstitialAd> aVar) {
        sg.bigo.ads.api.a.j c2 = this.f18111o.t().c();
        if (c2 != null && (c2.a("video_play_page.cta_color") == 3 || c2.a("endpage.cta_color") == 3 || c2.a("layer.cta_color") == 3 || c2.a("mid_page.cta_color") == 3)) {
            this.f18111o.r();
        }
        this.f18111o.a(new b.a<NativeAd>() { // from class: sg.bigo.ads.ad.interstitial.m.1
            private void a(int i2, int i3, String str) {
                if (m.this.f17606f || m.this.f17607g) {
                    return;
                }
                aVar.a(m.this, i2, i3, str);
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // sg.bigo.ads.ad.b.a
            public void a(NativeAd nativeAd) {
                Set<Map.Entry<NativeAd, Pair<sg.bigo.ads.ad.interstitial.a.b, sg.bigo.ads.ad.interstitial.a.a>>> entrySet;
                Map.Entry<NativeAd, Pair<sg.bigo.ads.ad.interstitial.a.b, sg.bigo.ads.ad.interstitial.a.a>> next;
                sg.bigo.ads.api.core.g gVar = m.this.f17602b;
                if (m.this.f18114r != null) {
                    b bVar = m.this.f18114r;
                    sg.bigo.ads.ad.a.c cVar = m.this.f18111o;
                    sg.bigo.ads.api.a.i iVar = gVar.f18299b;
                    bVar.f18120a = new HashMap();
                    boolean z = false;
                    if (cVar instanceof sg.bigo.ads.ad.a.b) {
                        sg.bigo.ads.ad.a.b bVar2 = (sg.bigo.ads.ad.a.b) cVar;
                        sg.bigo.ads.ad.a.d dVar = bVar2.f17540n;
                        sg.bigo.ads.ad.a.d dVar2 = bVar2.f17541o;
                        if (dVar != null) {
                            bVar.f18120a.put(cVar, m.a(m.this, dVar, iVar, dVar.t()));
                            z = true;
                        }
                        if (dVar2 != null) {
                            bVar.f18120a.put(cVar, m.a(m.this, dVar2, iVar, dVar2.t()));
                            z = true;
                        }
                    }
                    if (z) {
                        b bVar3 = m.this.f18114r;
                        Pair<sg.bigo.ads.ad.interstitial.a.b, sg.bigo.ads.ad.interstitial.a.a> pair = null;
                        if (bVar3.f18120a != null && !bVar3.f18120a.isEmpty() && (entrySet = bVar3.f18120a.entrySet()) != null && !entrySet.isEmpty() && (next = entrySet.iterator().next()) != null) {
                            pair = next.getValue();
                        }
                        if (pair != null) {
                            m.this.f18112p = (sg.bigo.ads.ad.interstitial.a.b) pair.first;
                            m.this.f18113q = (sg.bigo.ads.ad.interstitial.a.a) pair.second;
                        }
                    }
                }
                if (m.this.f18112p == null || m.this.f18113q == null) {
                    Pair a2 = m.a(m.this, nativeAd, gVar.f18299b, gVar.f18298a);
                    m.this.f18112p = (sg.bigo.ads.ad.interstitial.a.b) a2.first;
                    m.this.f18113q = (sg.bigo.ads.ad.interstitial.a.a) a2.second;
                }
                if (m.this.f17606f || m.this.f17607g) {
                    return;
                }
                aVar.a(m.this);
            }

            @Override // sg.bigo.ads.ad.b.a
            public final /* bridge */ /* synthetic */ void a(NativeAd nativeAd, int i2, int i3, String str) {
                a(i2, i3, str);
            }

            @Override // sg.bigo.ads.ad.b.a
            public final /* synthetic */ void a(NativeAd nativeAd, int i2, int i3, String str, boolean z) {
                final NativeAd nativeAd2 = nativeAd;
                if (m.this.f17606f || m.this.f17607g || !(nativeAd2 instanceof sg.bigo.ads.ad.a.d)) {
                    return;
                }
                sg.bigo.ads.ad.a.d dVar = (sg.bigo.ads.ad.a.d) nativeAd2;
                Pair<Boolean, Boolean> y = dVar.y();
                boolean z2 = ((Boolean) y.first).booleanValue() || ((Boolean) y.second).booleanValue() || dVar.x();
                if (!(m.this.f18111o instanceof sg.bigo.ads.ad.a.b)) {
                    if (z2) {
                        a(nativeAd2);
                        return;
                    } else {
                        if (z) {
                            a(i2, i3, str);
                            return;
                        }
                        return;
                    }
                }
                final sg.bigo.ads.ad.a.b bVar = (sg.bigo.ads.ad.a.b) m.this.f18111o;
                if (z2) {
                    sg.bigo.ads.common.f.c.a(1, new Runnable() { // from class: sg.bigo.ads.ad.a.b.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            if (b.this.f17542p != null) {
                                b.this.f17542p.a(nativeAd2);
                            }
                        }
                    });
                } else {
                    if (!z || bVar.f17542p == null) {
                        return;
                    }
                    bVar.f17542p.a(i2, i3, str);
                }
            }
        }, 0);
    }

    @Override // sg.bigo.ads.ad.interstitial.e, sg.bigo.ads.ad.c, sg.bigo.ads.ad.b, sg.bigo.ads.api.Ad
    public void destroy() {
        if (this.f17609i) {
            return;
        }
        super.destroy();
        this.f18111o.destroy();
    }

    @Override // sg.bigo.ads.api.Ad
    public String getCreativeId() {
        sg.bigo.ads.ad.a.c cVar = this.f18111o;
        return cVar != null ? cVar.getCreativeId() : "";
    }

    @Override // sg.bigo.ads.ad.b
    public final boolean i() {
        sg.bigo.ads.ad.a.c cVar = this.f18111o;
        return (cVar != null && cVar.i()) || super.i();
    }

    @Override // sg.bigo.ads.ad.b
    public final void n() {
        this.f18111o.n();
    }

    @Override // sg.bigo.ads.ad.b
    public final sg.bigo.ads.api.core.c o() {
        return this.f18111o.t();
    }

    @Override // sg.bigo.ads.ad.interstitial.e
    protected final boolean r() {
        return this.f18111o.t().aA();
    }

    @Override // sg.bigo.ads.ad.b, sg.bigo.ads.api.Ad
    public void setAdInteractionListener(AdInteractionListener adInteractionListener) {
        super.setAdInteractionListener(adInteractionListener);
        if (adInteractionListener != null) {
            this.f18111o.setAdInteractionListener(new a(adInteractionListener));
        }
    }

    @Override // sg.bigo.ads.ad.interstitial.e
    protected Class<? extends sg.bigo.ads.controller.f.b<?>> t() {
        return r() ? q.class : p.class;
    }

    protected final boolean u() {
        return this.f18111o.t().aK();
    }
}
