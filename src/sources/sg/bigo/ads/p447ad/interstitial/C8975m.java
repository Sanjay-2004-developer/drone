package sg.bigo.ads.p447ad.interstitial;

import android.os.SystemClock;
import android.util.Pair;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import sg.bigo.ads.api.AdError;
import sg.bigo.ads.api.AdInteractionListener;
import sg.bigo.ads.api.InterstitialAd;
import sg.bigo.ads.api.NativeAd;
import sg.bigo.ads.api.core.C9011g;
import sg.bigo.ads.api.core.InterfaceC9007c;
import sg.bigo.ads.api.p454a.InterfaceC8999i;
import sg.bigo.ads.api.p454a.InterfaceC9000j;
import sg.bigo.ads.common.p465f.C9060c;
import sg.bigo.ads.controller.p487f.AbstractC9194b;
import sg.bigo.ads.p447ad.AbstractC8940b;
import sg.bigo.ads.p447ad.interstitial.AbstractC8967e;
import sg.bigo.ads.p447ad.interstitial.p451a.C8956a;
import sg.bigo.ads.p447ad.interstitial.p451a.C8960b;
import sg.bigo.ads.p447ad.interstitial.p451a.p452a.C8958b;
import sg.bigo.ads.p447ad.p448a.C8932a;
import sg.bigo.ads.p447ad.p448a.C8935b;
import sg.bigo.ads.p447ad.p448a.C8936c;
import sg.bigo.ads.p447ad.p448a.C8937d;

/* renamed from: sg.bigo.ads.ad.interstitial.m */
/* loaded from: classes4.dex */
public class C8975m extends AbstractC8967e {

    /* renamed from: o */
    C8936c f25863o;

    /* renamed from: p */
    C8960b f25864p;

    /* renamed from: q */
    C8956a f25865q;

    /* renamed from: r */
    b f25866r;

    /* renamed from: s */
    C8968f f25867s;

    /* renamed from: sg.bigo.ads.ad.interstitial.m$a */
    class a implements AdInteractionListener {

        /* renamed from: b */
        private final AdInteractionListener f25871b;

        a(AdInteractionListener adInteractionListener) {
            this.f25871b = adInteractionListener;
        }

        @Override // sg.bigo.ads.api.AdInteractionListener
        public final void onAdClicked() {
            this.f25871b.onAdClicked();
            if (C8975m.this.f25585n != null) {
                C8975m.this.f25585n.mo29595w();
            }
            if (C8975m.this.f25867s != null) {
                C8975m.this.f25867s.f25597k = SystemClock.elapsedRealtime();
            }
        }

        @Override // sg.bigo.ads.api.AdInteractionListener
        public final void onAdClosed() {
            this.f25871b.onAdClosed();
        }

        @Override // sg.bigo.ads.api.AdInteractionListener
        public final void onAdError(AdError adError) {
            this.f25871b.onAdError(adError);
            if (adError.getCode() != 2002 || C8975m.this.f25585n == null) {
                return;
            }
            AbstractC8967e.b bVar = C8975m.this.f25585n;
            adError.getMessage();
            bVar.mo29805H();
        }

        @Override // sg.bigo.ads.api.AdInteractionListener
        public final void onAdImpression() {
            this.f25871b.onAdImpression();
            if (C8975m.this.f25867s != null) {
                C8975m.this.f25867s.f25598l = SystemClock.elapsedRealtime();
            }
        }

        @Override // sg.bigo.ads.api.AdInteractionListener
        public final void onAdOpened() {
            this.f25871b.onAdOpened();
        }
    }

    /* renamed from: sg.bigo.ads.ad.interstitial.m$b */
    class b {

        /* renamed from: a */
        Map<NativeAd, Pair<C8960b, C8956a>> f25872a;

        b() {
        }
    }

    public C8975m(C9011g c9011g) {
        super(c9011g);
        C8936c m29476a = C8932a.m29476a(c9011g);
        if (m29476a == null) {
            throw new IllegalArgumentException("Illegal adx type.");
        }
        this.f25863o = m29476a;
        if (m29476a instanceof C8935b) {
            this.f25866r = new b();
        }
        mo29488a((AbstractC8940b) m29476a);
    }

    /* renamed from: a */
    static /* synthetic */ Pair m29887a(C8975m c8975m, NativeAd nativeAd, InterfaceC8999i interfaceC8999i, InterfaceC9007c interfaceC9007c) {
        boolean z = nativeAd instanceof C8937d;
        C8960b c8960b = new C8960b(c8975m, interfaceC8999i, interfaceC9007c, z ? ((C8937d) nativeAd).f25292v : null, z ? ((C8937d) nativeAd).f25293w : null);
        C8956a c8956a = new C8956a(c8960b.f25554a, c8975m, interfaceC8999i, interfaceC9007c, z ? ((C8937d) nativeAd).f25292v : null, z ? ((C8937d) nativeAd).f25293w : null);
        int i2 = c8960b.f25554a ? 1 : c8956a.f25489a ? 2 : 0;
        if (interfaceC9007c.mo30104c() != null) {
            i2 = interfaceC9007c.mo30107e() ? i2 : 0;
        }
        interfaceC9007c.mo30103b(i2);
        interfaceC9007c.mo30105c((c8960b.f25554a || (c8956a.f25490b instanceof C8958b)) ? 1 : 2);
        return new Pair(c8960b, c8956a);
    }

    @Override // sg.bigo.ads.p447ad.interstitial.AbstractC8967e
    /* renamed from: a */
    public final void mo29808a(int i2, int i3) {
        super.mo29808a(i2, i3);
        C8968f c8968f = this.f25867s;
        if (c8968f != null) {
            c8968f.f25605s = true;
            c8968f.f25599m = SystemClock.elapsedRealtime();
        }
    }

    @Override // sg.bigo.ads.p447ad.AbstractC8940b
    /* renamed from: b */
    public final <ValueType> ValueType mo29555b(String str, ValueType valuetype) {
        return (ValueType) this.f25863o.mo29555b(str, valuetype);
    }

    @Override // sg.bigo.ads.p447ad.interstitial.AbstractC8967e
    /* renamed from: b */
    protected void mo29597b(final AbstractC8940b.a<InterstitialAd> aVar) {
        InterfaceC9000j mo30104c = this.f25863o.m29514t().mo30104c();
        if (mo30104c != null && (mo30104c.mo30028a("video_play_page.cta_color") == 3 || mo30104c.mo30028a("endpage.cta_color") == 3 || mo30104c.mo30028a("layer.cta_color") == 3 || mo30104c.mo30028a("mid_page.cta_color") == 3)) {
            this.f25863o.mo29489r();
        }
        this.f25863o.mo29487a(new AbstractC8940b.a<NativeAd>() { // from class: sg.bigo.ads.ad.interstitial.m.1
            /* renamed from: a */
            private void m29897a(int i2, int i3, String str) {
                if (C8975m.this.f25312f || C8975m.this.f25313g) {
                    return;
                }
                aVar.mo29498a(C8975m.this, i2, i3, str);
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // sg.bigo.ads.p447ad.AbstractC8940b.a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public void mo29497a(NativeAd nativeAd) {
                Set<Map.Entry<NativeAd, Pair<C8960b, C8956a>>> entrySet;
                Map.Entry<NativeAd, Pair<C8960b, C8956a>> next;
                C9011g c9011g = C8975m.this.f25308b;
                if (C8975m.this.f25866r != null) {
                    b bVar = C8975m.this.f25866r;
                    C8936c c8936c = C8975m.this.f25863o;
                    InterfaceC8999i interfaceC8999i = c9011g.f26071b;
                    bVar.f25872a = new HashMap();
                    boolean z = false;
                    if (c8936c instanceof C8935b) {
                        C8935b c8935b = (C8935b) c8936c;
                        C8937d c8937d = c8935b.f25240n;
                        C8937d c8937d2 = c8935b.f25241o;
                        if (c8937d != null) {
                            bVar.f25872a.put(c8936c, C8975m.m29887a(C8975m.this, c8937d, interfaceC8999i, c8937d.m29514t()));
                            z = true;
                        }
                        if (c8937d2 != null) {
                            bVar.f25872a.put(c8936c, C8975m.m29887a(C8975m.this, c8937d2, interfaceC8999i, c8937d2.m29514t()));
                            z = true;
                        }
                    }
                    if (z) {
                        b bVar2 = C8975m.this.f25866r;
                        Pair<C8960b, C8956a> pair = null;
                        if (bVar2.f25872a != null && !bVar2.f25872a.isEmpty() && (entrySet = bVar2.f25872a.entrySet()) != null && !entrySet.isEmpty() && (next = entrySet.iterator().next()) != null) {
                            pair = next.getValue();
                        }
                        if (pair != null) {
                            C8975m.this.f25864p = (C8960b) pair.first;
                            C8975m.this.f25865q = (C8956a) pair.second;
                        }
                    }
                }
                if (C8975m.this.f25864p == null || C8975m.this.f25865q == null) {
                    Pair m29887a = C8975m.m29887a(C8975m.this, nativeAd, c9011g.f26071b, c9011g.f26070a);
                    C8975m.this.f25864p = (C8960b) m29887a.first;
                    C8975m.this.f25865q = (C8956a) m29887a.second;
                }
                if (C8975m.this.f25312f || C8975m.this.f25313g) {
                    return;
                }
                aVar.mo29497a(C8975m.this);
            }

            @Override // sg.bigo.ads.p447ad.AbstractC8940b.a
            /* renamed from: a */
            public final /* bridge */ /* synthetic */ void mo29498a(NativeAd nativeAd, int i2, int i3, String str) {
                m29897a(i2, i3, str);
            }

            @Override // sg.bigo.ads.p447ad.AbstractC8940b.a
            /* renamed from: a */
            public final /* synthetic */ void mo29499a(NativeAd nativeAd, int i2, int i3, String str, boolean z) {
                final NativeAd nativeAd2 = nativeAd;
                if (C8975m.this.f25312f || C8975m.this.f25313g || !(nativeAd2 instanceof C8937d)) {
                    return;
                }
                C8937d c8937d = (C8937d) nativeAd2;
                Pair<Boolean, Boolean> m29529y = c8937d.m29529y();
                boolean z2 = ((Boolean) m29529y.first).booleanValue() || ((Boolean) m29529y.second).booleanValue() || c8937d.m29528x();
                if (!(C8975m.this.f25863o instanceof C8935b)) {
                    if (z2) {
                        mo29497a(nativeAd2);
                        return;
                    } else {
                        if (z) {
                            m29897a(i2, i3, str);
                            return;
                        }
                        return;
                    }
                }
                final C8935b c8935b = (C8935b) C8975m.this.f25863o;
                if (z2) {
                    C9060c.m30439a(1, new Runnable() { // from class: sg.bigo.ads.ad.a.b.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            if (C8935b.this.f25242p != null) {
                                C8935b.this.f25242p.m29494a(nativeAd2);
                            }
                        }
                    });
                } else {
                    if (!z || c8935b.f25242p == null) {
                        return;
                    }
                    c8935b.f25242p.m29493a(i2, i3, str);
                }
            }
        }, 0);
    }

    @Override // sg.bigo.ads.p447ad.interstitial.AbstractC8967e, sg.bigo.ads.p447ad.AbstractC8950c, sg.bigo.ads.p447ad.AbstractC8940b, sg.bigo.ads.api.InterfaceC8983Ad
    public void destroy() {
        if (this.f25315i) {
            return;
        }
        super.destroy();
        this.f25863o.destroy();
    }

    @Override // sg.bigo.ads.api.InterfaceC8983Ad
    public String getCreativeId() {
        C8936c c8936c = this.f25863o;
        return c8936c != null ? c8936c.getCreativeId() : "";
    }

    @Override // sg.bigo.ads.p447ad.AbstractC8940b
    /* renamed from: i */
    public final boolean mo29562i() {
        C8936c c8936c = this.f25863o;
        return (c8936c != null && c8936c.mo29562i()) || super.mo29562i();
    }

    @Override // sg.bigo.ads.p447ad.AbstractC8940b
    /* renamed from: n */
    public final void mo29567n() {
        this.f25863o.mo29567n();
    }

    @Override // sg.bigo.ads.p447ad.AbstractC8940b
    /* renamed from: o */
    public final InterfaceC9007c mo29513o() {
        return this.f25863o.m29514t();
    }

    @Override // sg.bigo.ads.p447ad.interstitial.AbstractC8967e
    /* renamed from: r */
    protected final boolean mo29811r() {
        return this.f25863o.m29514t().mo30175aA();
    }

    @Override // sg.bigo.ads.p447ad.AbstractC8940b, sg.bigo.ads.api.InterfaceC8983Ad
    public void setAdInteractionListener(AdInteractionListener adInteractionListener) {
        super.setAdInteractionListener(adInteractionListener);
        if (adInteractionListener != null) {
            this.f25863o.setAdInteractionListener(new a(adInteractionListener));
        }
    }

    @Override // sg.bigo.ads.p447ad.interstitial.AbstractC8967e
    /* renamed from: t */
    protected Class<? extends AbstractC9194b<?>> mo29598t() {
        return mo29811r() ? C8979q.class : C8978p.class;
    }

    /* renamed from: u */
    protected final boolean m29896u() {
        return this.f25863o.m29514t().mo30185aK();
    }
}
