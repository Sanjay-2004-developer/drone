package sg.bigo.ads.ad.a;

import android.graphics.Bitmap;
import android.text.TextUtils;
import android.webkit.URLUtil;
import java.util.ArrayList;
import java.util.List;
import sg.bigo.ads.ad.b;
import sg.bigo.ads.api.AdInteractionListener;
import sg.bigo.ads.api.NativeAd;
import sg.bigo.ads.api.a.j;
import sg.bigo.ads.api.core.g;
import sg.bigo.ads.api.core.n;

/* loaded from: classes4.dex */
public final class b extends d {

    /* renamed from: n, reason: collision with root package name */
    public d f17540n;

    /* renamed from: o, reason: collision with root package name */
    public d f17541o;

    /* renamed from: p, reason: collision with root package name */
    public a f17542p;

    public abstract class a {

        /* renamed from: a, reason: collision with root package name */
        protected final b.a<NativeAd> f17545a;

        /* renamed from: b, reason: collision with root package name */
        protected final b.a<NativeAd> f17546b;

        /* renamed from: c, reason: collision with root package name */
        protected final b.a<NativeAd> f17547c;

        /* renamed from: d, reason: collision with root package name */
        final List<d> f17548d = new ArrayList();

        /* renamed from: e, reason: collision with root package name */
        public final String[] f17549e = {"", ""};

        /* renamed from: k, reason: collision with root package name */
        private final List<sg.bigo.ads.common.h.e> f17555k = new ArrayList();

        /* renamed from: f, reason: collision with root package name */
        protected int f17550f = 0;

        /* renamed from: g, reason: collision with root package name */
        protected int f17551g = 0;

        /* renamed from: h, reason: collision with root package name */
        protected boolean f17552h = false;

        /* renamed from: i, reason: collision with root package name */
        protected boolean f17553i = false;

        public a(final b.a<NativeAd> aVar) {
            this.f17547c = aVar;
            this.f17545a = new b.a<NativeAd>() { // from class: sg.bigo.ads.ad.a.b.a.1
                @Override // sg.bigo.ads.ad.b.a
                public final /* synthetic */ void a(NativeAd nativeAd) {
                    final NativeAd nativeAd2 = nativeAd;
                    sg.bigo.ads.common.f.c.a(1, new Runnable() { // from class: sg.bigo.ads.ad.a.b.a.1.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            a.this.a(nativeAd2);
                        }
                    });
                }

                @Override // sg.bigo.ads.ad.b.a
                public final /* bridge */ /* synthetic */ void a(NativeAd nativeAd, int i2, int i3, String str) {
                    a.this.a(i2, i3, str);
                }

                @Override // sg.bigo.ads.ad.b.a
                public final /* bridge */ /* synthetic */ void a(NativeAd nativeAd, int i2, int i3, String str, boolean z) {
                    aVar.a(nativeAd, i2, i3, str, z);
                }
            };
            this.f17546b = new b.a<NativeAd>() { // from class: sg.bigo.ads.ad.a.b.a.2
                @Override // sg.bigo.ads.ad.b.a
                public final /* synthetic */ void a(NativeAd nativeAd) {
                    final NativeAd nativeAd2 = nativeAd;
                    sg.bigo.ads.common.f.c.a(1, new Runnable() { // from class: sg.bigo.ads.ad.a.b.a.2.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            a.this.a(nativeAd2);
                        }
                    });
                }

                @Override // sg.bigo.ads.ad.b.a
                public final /* bridge */ /* synthetic */ void a(NativeAd nativeAd, int i2, int i3, String str) {
                    a.this.a(i2, i3, str);
                }

                @Override // sg.bigo.ads.ad.b.a
                public final /* bridge */ /* synthetic */ void a(NativeAd nativeAd, int i2, int i3, String str, boolean z) {
                    aVar.a(nativeAd, i2, i3, str, z);
                }
            };
        }

        private void a(final d dVar) {
            final String str;
            n t = dVar.t();
            if (t != null) {
                str = t.aB();
                if (TextUtils.isEmpty(str) || !URLUtil.isNetworkUrl(str)) {
                    str = t.ae();
                }
            } else {
                str = null;
            }
            if (TextUtils.isEmpty(str) || !URLUtil.isNetworkUrl(str)) {
                return;
            }
            sg.bigo.ads.common.h.e eVar = new sg.bigo.ads.common.h.e() { // from class: sg.bigo.ads.ad.a.b.a.3
                @Override // sg.bigo.ads.common.h.e
                public final void a(int i2, String str2, String str3) {
                }

                @Override // sg.bigo.ads.common.h.e
                public final void a(Bitmap bitmap, sg.bigo.ads.common.h.d dVar2) {
                    if (dVar == b.this.f17540n) {
                        a.this.f17549e[0] = str;
                    } else if (dVar == b.this.f17541o) {
                        a.this.f17549e[1] = str;
                    }
                }
            };
            this.f17555k.add(eVar);
            sg.bigo.ads.common.h.c.a(str, t.aa(), eVar);
        }

        public final b.a<NativeAd> a() {
            return this.f17545a;
        }

        public final void a(final int i2, final int i3, final String str) {
            sg.bigo.ads.common.f.c.a(1, new Runnable() { // from class: sg.bigo.ads.ad.a.b.a.4
                @Override // java.lang.Runnable
                public final void run() {
                    n t = b.this.t();
                    if (t != null) {
                        String str2 = str;
                        if (str2 == null) {
                            str2 = "";
                        }
                        t.a(str2);
                    }
                    a.this.f17551g++;
                    if (a.this.f17552h || a.this.f17553i || a.this.f17550f + a.this.f17551g != 2) {
                        return;
                    }
                    if (a.this.f17550f > 0) {
                        a.this.f17547c.a(b.this);
                        a.this.f17552h = true;
                    } else {
                        a.this.f17547c.a(b.this, i2, i3, str);
                        a.this.f17553i = true;
                    }
                }
            });
        }

        public final void a(NativeAd nativeAd) {
            if ((nativeAd instanceof d) && !this.f17548d.contains(nativeAd)) {
                d dVar = (d) nativeAd;
                if (nativeAd == b.this.f17540n) {
                    this.f17548d.add(0, dVar);
                } else {
                    this.f17548d.add(dVar);
                }
                a(dVar);
            }
            c();
        }

        public final b.a<NativeAd> b() {
            return this.f17546b;
        }

        public abstract void c();
    }

    /* renamed from: sg.bigo.ads.ad.a.b$b, reason: collision with other inner class name */
    class C0324b extends a {
        public C0324b(b.a<NativeAd> aVar) {
            super(aVar);
        }

        @Override // sg.bigo.ads.ad.a.b.a
        public final void c() {
            this.f17550f++;
            if (this.f17552h || this.f17553i || this.f17550f + this.f17551g != 2) {
                return;
            }
            this.f17547c.a(b.this);
            this.f17552h = true;
        }
    }

    class c extends a {
        public c(b.a<NativeAd> aVar) {
            super(aVar);
        }

        @Override // sg.bigo.ads.ad.a.b.a
        public final void c() {
            this.f17550f++;
            if (this.f17552h || this.f17553i) {
                return;
            }
            this.f17547c.a(b.this);
            this.f17552h = true;
        }
    }

    public b(g gVar) {
        super(gVar);
        n t = t();
        List<sg.bigo.ads.api.core.c> ab = t.ab();
        this.f17540n = new d(gVar.a(t));
        if (ab == null || ab.size() <= 0) {
            return;
        }
        this.f17541o = new d(gVar.a(ab.get(0)));
    }

    @Override // sg.bigo.ads.ad.a.d, sg.bigo.ads.ad.a.c
    public final void a(b.a<NativeAd> aVar, int i2) {
        j c2;
        if (aVar == null) {
            return;
        }
        d dVar = this.f17540n;
        d dVar2 = this.f17541o;
        int i3 = 0;
        int i4 = dVar == null ? 0 : 1;
        if (dVar2 != null) {
            i4++;
        }
        if (i4 == 0) {
            aVar.a(this, 1005, 10205, "Double video empty ads.");
            return;
        }
        if (i4 == 1) {
            if (dVar == null) {
                dVar = dVar2;
            }
            dVar.a(aVar, i2);
            return;
        }
        n nVar = this.f17576q;
        if (nVar != null && (c2 = nVar.c()) != null) {
            i3 = c2.a("multi_ads.ad_fill_tactic");
        }
        a c0324b = i3 == 2 ? new C0324b(aVar) : new c(aVar);
        dVar.a(c0324b.a(), i2);
        dVar2.a(c0324b.b(), i2);
        this.f17542p = c0324b;
    }

    @Override // sg.bigo.ads.ad.b
    public final void a(sg.bigo.ads.ad.b bVar) {
        super.a(bVar);
        d dVar = this.f17540n;
        if (dVar != null) {
            dVar.a(bVar);
        }
        d dVar2 = this.f17541o;
        if (dVar2 != null) {
            dVar2.a(bVar);
        }
    }

    @Override // sg.bigo.ads.ad.a.d, sg.bigo.ads.ad.a.c, sg.bigo.ads.ad.c, sg.bigo.ads.ad.b, sg.bigo.ads.api.Ad
    public final void destroy() {
        super.destroy();
        d dVar = this.f17540n;
        if (dVar != null) {
            dVar.destroy();
        }
        d dVar2 = this.f17541o;
        if (dVar2 != null) {
            dVar2.destroy();
        }
    }

    @Override // sg.bigo.ads.ad.a.e
    public final void r() {
        super.r();
        d dVar = this.f17540n;
        if (dVar != null) {
            dVar.r();
        }
        d dVar2 = this.f17541o;
        if (dVar2 != null) {
            dVar2.r();
        }
    }

    public final List<d> s() {
        a aVar = this.f17542p;
        if (aVar != null) {
            return aVar.f17548d;
        }
        return null;
    }

    @Override // sg.bigo.ads.ad.b, sg.bigo.ads.api.Ad
    public final void setAdInteractionListener(AdInteractionListener adInteractionListener) {
        super.setAdInteractionListener(adInteractionListener);
        d dVar = this.f17540n;
        if (dVar != null) {
            dVar.setAdInteractionListener(adInteractionListener);
        }
        d dVar2 = this.f17541o;
        if (dVar2 != null) {
            dVar2.setAdInteractionListener(adInteractionListener);
        }
    }
}
