package sg.bigo.ads.p447ad.interstitial;

import android.graphics.Point;
import android.text.TextUtils;
import java.util.concurrent.atomic.AtomicBoolean;
import sg.bigo.ads.api.InterstitialAd;
import sg.bigo.ads.api.core.C9008d;
import sg.bigo.ads.api.core.C9009e;
import sg.bigo.ads.api.core.C9011g;
import sg.bigo.ads.api.core.InterfaceC9007c;
import sg.bigo.ads.api.core.InterfaceC9013i;
import sg.bigo.ads.common.p456b.C9025a;
import sg.bigo.ads.common.p470k.C9080a;
import sg.bigo.ads.controller.p487f.AbstractC9194b;
import sg.bigo.ads.core.mraid.EnumC9326n;
import sg.bigo.ads.core.p498d.C9252a;
import sg.bigo.ads.p447ad.AbstractC8940b;
import sg.bigo.ads.p447ad.banner.C8946c;
import sg.bigo.ads.p447ad.banner.InterfaceC8949f;

/* renamed from: sg.bigo.ads.ad.interstitial.h */
/* loaded from: classes4.dex */
public final class C8970h extends AbstractC8967e {

    /* renamed from: o */
    final C8946c<C8970h> f25608o;

    /* renamed from: p */
    InterfaceC8949f f25609p;

    /* renamed from: q */
    private final boolean f25610q;

    /* renamed from: r */
    private boolean f25611r;

    /* renamed from: s */
    private final AtomicBoolean f25612s;

    public C8970h(C9011g c9011g) {
        super(c9011g);
        if (!(c9011g.f26070a instanceof InterfaceC9013i)) {
            throw new IllegalArgumentException("Error data type for ad!");
        }
        this.f25612s = new AtomicBoolean(false);
        InterfaceC9013i interfaceC9013i = (InterfaceC9013i) c9011g.f26070a;
        boolean mo30158ac = interfaceC9013i.mo30158ac();
        this.f25610q = mo30158ac;
        C8946c<C8970h> c8946c = new C8946c<>(C9025a.f26104a, this, interfaceC9013i, EnumC9326n.INTERSTITIAL, new InterfaceC8949f() { // from class: sg.bigo.ads.ad.interstitial.h.1
            @Override // sg.bigo.ads.p447ad.banner.InterfaceC8949f
            /* renamed from: a */
            public final void mo29670a() {
                if (C8970h.this.f25609p != null) {
                    C8970h.this.f25609p.mo29670a();
                }
            }

            @Override // sg.bigo.ads.p447ad.banner.InterfaceC8949f
            /* renamed from: a */
            public final void mo29671a(Point point, C9009e c9009e) {
                C8970h.this.m29553a(point, c9009e);
            }

            @Override // sg.bigo.ads.p447ad.banner.InterfaceC8949f
            /* renamed from: a */
            public final void mo29672a(String str) {
                C9080a.m30531a(0, 3, "InterstitialBannerAd", "InterstitialBannerAd onCustomJsOmImpression, adSessionId=".concat(String.valueOf(str)));
                C8970h.this.m29824u();
                C9252a.m31165b(C8970h.this.f25308b.f26070a, (String) C8970h.this.mo29555b("show_proportion", ""), C8970h.this.m29558e(), ((Integer) C8970h.this.mo29555b("render_style", 0)).intValue());
            }

            @Override // sg.bigo.ads.p447ad.banner.InterfaceC8949f
            /* renamed from: b */
            public final void mo29673b() {
                C8970h.m29823e(C8970h.this);
                if (C8970h.this.mo29562i()) {
                    C8970h.this.m29824u();
                }
            }
        }, mo30158ac);
        this.f25608o = c8946c;
        c8946c.f25343b = 0;
    }

    /* renamed from: e */
    static /* synthetic */ boolean m29823e(C8970h c8970h) {
        c8970h.f25611r = true;
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u */
    public void m29824u() {
        if (this.f25612s.compareAndSet(false, true)) {
            C9080a.m30531a(0, 3, "InterstitialBannerAd", "InterstitialBannerAd report impression AdEvent");
            super.mo29560g();
        }
    }

    @Override // sg.bigo.ads.p447ad.interstitial.AbstractC8967e
    /* renamed from: b */
    protected final void mo29597b(AbstractC8940b.a<InterstitialAd> aVar) {
        InterfaceC9007c interfaceC9007c = this.f25308b.f26070a;
        if (!(interfaceC9007c instanceof InterfaceC9013i)) {
            aVar.mo29498a(this, 1005, 1250, "InterstitialBannerAd with invalid AdData class type.");
            return;
        }
        InterfaceC9013i interfaceC9013i = (InterfaceC9013i) interfaceC9007c;
        if (interfaceC9013i.mo30123u() != 3) {
            aVar.mo29498a(this, 1005, 1251, "Unmatched ad type.");
        } else if (interfaceC9013i.mo30159ad() == null || TextUtils.isEmpty(interfaceC9013i.mo30159ad().mo30169c())) {
            aVar.mo29498a(this, 1005, 1252, "Empty content.");
        } else {
            this.f25608o.m29617a(new AbstractC8940b.b() { // from class: sg.bigo.ads.ad.interstitial.h.2
                @Override // sg.bigo.ads.p447ad.AbstractC8940b.b
                /* renamed from: a */
                public final void mo29574a() {
                }

                @Override // sg.bigo.ads.p447ad.AbstractC8940b.b
                /* renamed from: a */
                public final void mo29575a(C9008d c9008d) {
                }
            });
            aVar.mo29497a(this);
        }
    }

    @Override // sg.bigo.ads.p447ad.AbstractC8940b
    /* renamed from: d */
    public final void mo29512d() {
        super.mo29512d();
        C8946c<C8970h> c8946c = this.f25608o;
        if (c8946c != null) {
            c8946c.m29621d();
        }
    }

    @Override // sg.bigo.ads.p447ad.interstitial.AbstractC8967e, sg.bigo.ads.p447ad.AbstractC8950c, sg.bigo.ads.p447ad.AbstractC8940b, sg.bigo.ads.api.InterfaceC8983Ad
    public final void destroy() {
        if (this.f25315i) {
            return;
        }
        this.f25609p = null;
        super.destroy();
        this.f25608o.m29616a();
    }

    @Override // sg.bigo.ads.p447ad.AbstractC8940b
    /* renamed from: g */
    public final void mo29560g() {
        if (!this.f25610q || this.f25611r) {
            m29824u();
        } else {
            C9080a.m30531a(0, 3, "InterstitialBannerAd", "BannerAd report impression AdEvent depend on om callback.");
        }
    }

    @Override // sg.bigo.ads.api.InterfaceC8983Ad
    public final String getCreativeId() {
        C8946c<C8970h> c8946c = this.f25608o;
        return c8946c != null ? c8946c.m29620c() : "";
    }

    @Override // sg.bigo.ads.p447ad.AbstractC8940b
    /* renamed from: h */
    public final void mo29561h() {
        super.mo29561h();
        m29824u();
    }

    @Override // sg.bigo.ads.p447ad.interstitial.AbstractC8967e
    /* renamed from: r */
    protected final boolean mo29811r() {
        return false;
    }

    @Override // sg.bigo.ads.p447ad.interstitial.AbstractC8967e
    /* renamed from: t */
    protected final Class<? extends AbstractC9194b<?>> mo29598t() {
        return C8969g.class;
    }
}
