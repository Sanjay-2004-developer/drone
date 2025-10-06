package sg.bigo.ads.p447ad.p448a;

import android.graphics.Bitmap;
import android.text.TextUtils;
import android.webkit.URLUtil;
import java.util.ArrayList;
import java.util.List;
import sg.bigo.ads.api.AdInteractionListener;
import sg.bigo.ads.api.NativeAd;
import sg.bigo.ads.api.core.C9011g;
import sg.bigo.ads.api.core.InterfaceC9007c;
import sg.bigo.ads.api.core.InterfaceC9018n;
import sg.bigo.ads.api.p454a.InterfaceC9000j;
import sg.bigo.ads.common.p465f.C9060c;
import sg.bigo.ads.common.p467h.C9071c;
import sg.bigo.ads.common.p467h.C9072d;
import sg.bigo.ads.common.p467h.InterfaceC9073e;
import sg.bigo.ads.p447ad.AbstractC8940b;

/* renamed from: sg.bigo.ads.ad.a.b */
/* loaded from: classes4.dex */
public final class C8935b extends C8937d {

    /* renamed from: n */
    public C8937d f25240n;

    /* renamed from: o */
    public C8937d f25241o;

    /* renamed from: p */
    public a f25242p;

    /* renamed from: sg.bigo.ads.ad.a.b$a */
    public abstract class a {

        /* renamed from: a */
        protected final AbstractC8940b.a<NativeAd> f25245a;

        /* renamed from: b */
        protected final AbstractC8940b.a<NativeAd> f25246b;

        /* renamed from: c */
        protected final AbstractC8940b.a<NativeAd> f25247c;

        /* renamed from: d */
        final List<C8937d> f25248d = new ArrayList();

        /* renamed from: e */
        public final String[] f25249e = {"", ""};

        /* renamed from: k */
        private final List<InterfaceC9073e> f25255k = new ArrayList();

        /* renamed from: f */
        protected int f25250f = 0;

        /* renamed from: g */
        protected int f25251g = 0;

        /* renamed from: h */
        protected boolean f25252h = false;

        /* renamed from: i */
        protected boolean f25253i = false;

        public a(final AbstractC8940b.a<NativeAd> aVar) {
            this.f25247c = aVar;
            this.f25245a = new AbstractC8940b.a<NativeAd>() { // from class: sg.bigo.ads.ad.a.b.a.1
                @Override // sg.bigo.ads.p447ad.AbstractC8940b.a
                /* renamed from: a */
                public final /* synthetic */ void mo29497a(NativeAd nativeAd) {
                    final NativeAd nativeAd2 = nativeAd;
                    C9060c.m30439a(1, new Runnable() { // from class: sg.bigo.ads.ad.a.b.a.1.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            a.this.m29494a(nativeAd2);
                        }
                    });
                }

                @Override // sg.bigo.ads.p447ad.AbstractC8940b.a
                /* renamed from: a */
                public final /* bridge */ /* synthetic */ void mo29498a(NativeAd nativeAd, int i2, int i3, String str) {
                    a.this.m29493a(i2, i3, str);
                }

                @Override // sg.bigo.ads.p447ad.AbstractC8940b.a
                /* renamed from: a */
                public final /* bridge */ /* synthetic */ void mo29499a(NativeAd nativeAd, int i2, int i3, String str, boolean z) {
                    aVar.mo29499a(nativeAd, i2, i3, str, z);
                }
            };
            this.f25246b = new AbstractC8940b.a<NativeAd>() { // from class: sg.bigo.ads.ad.a.b.a.2
                @Override // sg.bigo.ads.p447ad.AbstractC8940b.a
                /* renamed from: a */
                public final /* synthetic */ void mo29497a(NativeAd nativeAd) {
                    final NativeAd nativeAd2 = nativeAd;
                    C9060c.m30439a(1, new Runnable() { // from class: sg.bigo.ads.ad.a.b.a.2.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            a.this.m29494a(nativeAd2);
                        }
                    });
                }

                @Override // sg.bigo.ads.p447ad.AbstractC8940b.a
                /* renamed from: a */
                public final /* bridge */ /* synthetic */ void mo29498a(NativeAd nativeAd, int i2, int i3, String str) {
                    a.this.m29493a(i2, i3, str);
                }

                @Override // sg.bigo.ads.p447ad.AbstractC8940b.a
                /* renamed from: a */
                public final /* bridge */ /* synthetic */ void mo29499a(NativeAd nativeAd, int i2, int i3, String str, boolean z) {
                    aVar.mo29499a(nativeAd, i2, i3, str, z);
                }
            };
        }

        /* renamed from: a */
        private void m29491a(final C8937d c8937d) {
            final String str;
            InterfaceC9018n t = c8937d.m29514t();
            if (t != null) {
                str = t.mo30176aB();
                if (TextUtils.isEmpty(str) || !URLUtil.isNetworkUrl(str)) {
                    str = t.mo30194ae();
                }
            } else {
                str = null;
            }
            if (TextUtils.isEmpty(str) || !URLUtil.isNetworkUrl(str)) {
                return;
            }
            InterfaceC9073e interfaceC9073e = new InterfaceC9073e() { // from class: sg.bigo.ads.ad.a.b.a.3
                @Override // sg.bigo.ads.common.p467h.InterfaceC9073e
                /* renamed from: a */
                public final void mo29500a(int i2, String str2, String str3) {
                }

                @Override // sg.bigo.ads.common.p467h.InterfaceC9073e
                /* renamed from: a */
                public final void mo29501a(Bitmap bitmap, C9072d c9072d) {
                    if (c8937d == C8935b.this.f25240n) {
                        a.this.f25249e[0] = str;
                    } else if (c8937d == C8935b.this.f25241o) {
                        a.this.f25249e[1] = str;
                    }
                }
            };
            this.f25255k.add(interfaceC9073e);
            C9071c.m30485a(str, t.mo30100aa(), interfaceC9073e);
        }

        /* renamed from: a */
        public final AbstractC8940b.a<NativeAd> m29492a() {
            return this.f25245a;
        }

        /* renamed from: a */
        public final void m29493a(final int i2, final int i3, final String str) {
            C9060c.m30439a(1, new Runnable() { // from class: sg.bigo.ads.ad.a.b.a.4
                @Override // java.lang.Runnable
                public final void run() {
                    InterfaceC9018n t = C8935b.this.m29514t();
                    if (t != null) {
                        String str2 = str;
                        if (str2 == null) {
                            str2 = "";
                        }
                        t.mo30171a(str2);
                    }
                    a.this.f25251g++;
                    if (a.this.f25252h || a.this.f25253i || a.this.f25250f + a.this.f25251g != 2) {
                        return;
                    }
                    if (a.this.f25250f > 0) {
                        a.this.f25247c.mo29497a(C8935b.this);
                        a.this.f25252h = true;
                    } else {
                        a.this.f25247c.mo29498a(C8935b.this, i2, i3, str);
                        a.this.f25253i = true;
                    }
                }
            });
        }

        /* renamed from: a */
        public final void m29494a(NativeAd nativeAd) {
            if ((nativeAd instanceof C8937d) && !this.f25248d.contains(nativeAd)) {
                C8937d c8937d = (C8937d) nativeAd;
                if (nativeAd == C8935b.this.f25240n) {
                    this.f25248d.add(0, c8937d);
                } else {
                    this.f25248d.add(c8937d);
                }
                m29491a(c8937d);
            }
            mo29496c();
        }

        /* renamed from: b */
        public final AbstractC8940b.a<NativeAd> m29495b() {
            return this.f25246b;
        }

        /* renamed from: c */
        public abstract void mo29496c();
    }

    /* renamed from: sg.bigo.ads.ad.a.b$b */
    class b extends a {
        public b(AbstractC8940b.a<NativeAd> aVar) {
            super(aVar);
        }

        @Override // sg.bigo.ads.p447ad.p448a.C8935b.a
        /* renamed from: c */
        public final void mo29496c() {
            this.f25250f++;
            if (this.f25252h || this.f25253i || this.f25250f + this.f25251g != 2) {
                return;
            }
            this.f25247c.mo29497a(C8935b.this);
            this.f25252h = true;
        }
    }

    /* renamed from: sg.bigo.ads.ad.a.b$c */
    class c extends a {
        public c(AbstractC8940b.a<NativeAd> aVar) {
            super(aVar);
        }

        @Override // sg.bigo.ads.p447ad.p448a.C8935b.a
        /* renamed from: c */
        public final void mo29496c() {
            this.f25250f++;
            if (this.f25252h || this.f25253i) {
                return;
            }
            this.f25247c.mo29497a(C8935b.this);
            this.f25252h = true;
        }
    }

    public C8935b(C9011g c9011g) {
        super(c9011g);
        InterfaceC9018n t = m29514t();
        List<InterfaceC9007c> mo30101ab = t.mo30101ab();
        this.f25240n = new C8937d(c9011g.m30156a(t));
        if (mo30101ab == null || mo30101ab.size() <= 0) {
            return;
        }
        this.f25241o = new C8937d(c9011g.m30156a(mo30101ab.get(0)));
    }

    @Override // sg.bigo.ads.p447ad.p448a.C8937d, sg.bigo.ads.p447ad.p448a.C8936c
    /* renamed from: a */
    public final void mo29487a(AbstractC8940b.a<NativeAd> aVar, int i2) {
        InterfaceC9000j c2;
        if (aVar == null) {
            return;
        }
        C8937d c8937d = this.f25240n;
        C8937d c8937d2 = this.f25241o;
        int i3 = 0;
        int i4 = c8937d == null ? 0 : 1;
        if (c8937d2 != null) {
            i4++;
        }
        if (i4 == 0) {
            aVar.mo29498a(this, 1005, 10205, "Double video empty ads.");
            return;
        }
        if (i4 == 1) {
            if (c8937d == null) {
                c8937d = c8937d2;
            }
            c8937d.mo29487a(aVar, i2);
            return;
        }
        InterfaceC9018n interfaceC9018n = this.f25276q;
        if (interfaceC9018n != null && (c2 = interfaceC9018n.mo30104c()) != null) {
            i3 = c2.mo30028a("multi_ads.ad_fill_tactic");
        }
        a bVar = i3 == 2 ? new b(aVar) : new c(aVar);
        c8937d.mo29487a(bVar.m29492a(), i2);
        c8937d2.mo29487a(bVar.m29495b(), i2);
        this.f25242p = bVar;
    }

    @Override // sg.bigo.ads.p447ad.AbstractC8940b
    /* renamed from: a */
    public final void mo29488a(AbstractC8940b abstractC8940b) {
        super.mo29488a(abstractC8940b);
        C8937d c8937d = this.f25240n;
        if (c8937d != null) {
            c8937d.mo29488a(abstractC8940b);
        }
        C8937d c8937d2 = this.f25241o;
        if (c8937d2 != null) {
            c8937d2.mo29488a(abstractC8940b);
        }
    }

    @Override // sg.bigo.ads.p447ad.p448a.C8937d, sg.bigo.ads.p447ad.p448a.C8936c, sg.bigo.ads.p447ad.AbstractC8950c, sg.bigo.ads.p447ad.AbstractC8940b, sg.bigo.ads.api.InterfaceC8983Ad
    public final void destroy() {
        super.destroy();
        C8937d c8937d = this.f25240n;
        if (c8937d != null) {
            c8937d.destroy();
        }
        C8937d c8937d2 = this.f25241o;
        if (c8937d2 != null) {
            c8937d2.destroy();
        }
    }

    @Override // sg.bigo.ads.p447ad.p448a.AbstractC8938e
    /* renamed from: r */
    public final void mo29489r() {
        super.mo29489r();
        C8937d c8937d = this.f25240n;
        if (c8937d != null) {
            c8937d.mo29489r();
        }
        C8937d c8937d2 = this.f25241o;
        if (c8937d2 != null) {
            c8937d2.mo29489r();
        }
    }

    /* renamed from: s */
    public final List<C8937d> m29490s() {
        a aVar = this.f25242p;
        if (aVar != null) {
            return aVar.f25248d;
        }
        return null;
    }

    @Override // sg.bigo.ads.p447ad.AbstractC8940b, sg.bigo.ads.api.InterfaceC8983Ad
    public final void setAdInteractionListener(AdInteractionListener adInteractionListener) {
        super.setAdInteractionListener(adInteractionListener);
        C8937d c8937d = this.f25240n;
        if (c8937d != null) {
            c8937d.setAdInteractionListener(adInteractionListener);
        }
        C8937d c8937d2 = this.f25241o;
        if (c8937d2 != null) {
            c8937d2.setAdInteractionListener(adInteractionListener);
        }
    }
}
