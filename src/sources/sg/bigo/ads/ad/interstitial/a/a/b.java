package sg.bigo.ads.ad.interstitial.a.a;

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import android.widget.FrameLayout;
import java.lang.ref.WeakReference;
import sg.bigo.ads.ad.banner.b;
import sg.bigo.ads.ad.banner.f;
import sg.bigo.ads.ad.interstitial.a.b.b;
import sg.bigo.ads.api.Ad;
import sg.bigo.ads.api.core.l;
import sg.bigo.ads.common.utils.t;
import sg.bigo.ads.common.utils.u;
import sg.bigo.ads.core.c.c;
import sg.bigo.ads.core.f.a.a;
import sg.bigo.ads.core.f.a.p;
import sg.bigo.ads.core.mraid.c;
import sg.bigo.ads.core.mraid.e;
import sg.bigo.ads.core.mraid.n;

/* loaded from: classes4.dex */
public final class b implements b.InterfaceC0328b, sg.bigo.ads.ad.interstitial.a.b.b {

    /* renamed from: a, reason: collision with root package name */
    final a.C0366a f17769a;

    /* renamed from: b, reason: collision with root package name */
    final sg.bigo.ads.core.player.c f17770b;

    /* renamed from: c, reason: collision with root package name */
    final p f17771c;

    /* renamed from: d, reason: collision with root package name */
    final Ad f17772d;

    /* renamed from: e, reason: collision with root package name */
    final sg.bigo.ads.api.core.c f17773e;

    /* renamed from: i, reason: collision with root package name */
    long f17777i;

    /* renamed from: j, reason: collision with root package name */
    sg.bigo.ads.core.c.b f17778j;

    /* renamed from: k, reason: collision with root package name */
    public f f17779k;

    /* renamed from: l, reason: collision with root package name */
    public e f17780l;

    /* renamed from: m, reason: collision with root package name */
    WebView f17781m;

    /* renamed from: n, reason: collision with root package name */
    public View f17782n;

    /* renamed from: o, reason: collision with root package name */
    boolean f17783o;

    /* renamed from: p, reason: collision with root package name */
    boolean f17784p;

    /* renamed from: s, reason: collision with root package name */
    final b.a f17787s;
    private final boolean t;
    private final String u;

    /* renamed from: f, reason: collision with root package name */
    boolean f17774f = false;

    /* renamed from: g, reason: collision with root package name */
    boolean f17775g = false;

    /* renamed from: h, reason: collision with root package name */
    boolean f17776h = false;

    /* renamed from: q, reason: collision with root package name */
    boolean f17785q = false;

    /* renamed from: r, reason: collision with root package name */
    final C0331b f17786r = new C0331b(0);

    final class a {
        private a() {
        }

        /* synthetic */ a(b bVar, byte b2) {
            this();
        }

        @JavascriptInterface
        public final void gameEnd(String str) {
            if (b.this.f17787s != null) {
                b.this.f17787s.b();
            }
        }

        @JavascriptInterface
        public final void onBGNDomContentLoaded() {
            b.this.f17784p = true;
            if (b.this.f17787s != null) {
                b.this.f17787s.c(b.this.f17773e, SystemClock.elapsedRealtime() - b.this.f17777i);
            }
        }

        @JavascriptInterface
        public final void onBGNLoaded() {
            b.this.f17783o = true;
            if (b.this.f17787s != null) {
                b.this.f17787s.b(b.this.f17773e, SystemClock.elapsedRealtime() - b.this.f17777i);
            }
        }
    }

    /* renamed from: sg.bigo.ads.ad.interstitial.a.a.b$b, reason: collision with other inner class name */
    static final class C0331b {

        /* renamed from: a, reason: collision with root package name */
        private boolean f17791a;

        /* renamed from: b, reason: collision with root package name */
        private int f17792b;

        /* renamed from: c, reason: collision with root package name */
        private WeakReference<Activity> f17793c;

        private C0331b() {
            this.f17791a = false;
            this.f17792b = -1;
        }

        /* synthetic */ C0331b(byte b2) {
            this();
        }

        private void b() {
            if (this.f17791a) {
                int i2 = this.f17792b;
                this.f17792b = -1;
                if (i2 == 0 || i2 == 1) {
                    WeakReference<Activity> weakReference = this.f17793c;
                    Activity activity = weakReference == null ? null : weakReference.get();
                    if (activity == null) {
                        return;
                    }
                    activity.setRequestedOrientation(i2);
                }
            }
        }

        final void a() {
            this.f17791a = true;
            b();
        }

        public final void a(Activity activity, int i2) {
            this.f17792b = i2;
            this.f17793c = new WeakReference<>(activity);
            b();
        }
    }

    public b(Ad ad, sg.bigo.ads.api.core.c cVar, sg.bigo.ads.core.player.c cVar2, p pVar, a.C0366a c0366a, b.a aVar) {
        this.f17769a = c0366a;
        this.u = c0366a == null ? null : c0366a.f19605b;
        this.f17770b = cVar2;
        this.f17771c = pVar;
        this.f17772d = ad;
        this.f17773e = cVar;
        this.f17787s = aVar;
        this.t = !TextUtils.isEmpty(r7);
    }

    @Override // sg.bigo.ads.ad.interstitial.a.b.a
    public final View a() {
        return this.f17782n;
    }

    @Override // sg.bigo.ads.ad.interstitial.a.b.a
    public final void a(int i2) {
        if (i2 == 1) {
            this.f17786r.a();
            sg.bigo.ads.core.player.c cVar = this.f17770b;
            if (cVar != null) {
                cVar.b();
            }
        }
    }

    @Override // sg.bigo.ads.ad.interstitial.a.b.a
    public final boolean a(Context context) {
        sg.bigo.ads.core.c.c cVar;
        int i2;
        int i3;
        byte b2 = 0;
        if (!this.t) {
            return false;
        }
        if (this.f17780l == null) {
            try {
                this.f17780l = new e(context, n.INTERSTITIAL);
            } catch (NoClassDefFoundError unused) {
                sg.bigo.ads.common.k.a.a(0, "HtmlVastCompanion", "Banner webview is not support");
            }
            e eVar = this.f17780l;
            if (eVar == null) {
                return false;
            }
            eVar.f19788g = new e.b() { // from class: sg.bigo.ads.ad.interstitial.a.a.b.1
                @Override // sg.bigo.ads.core.mraid.e.b
                public final void a() {
                    sg.bigo.ads.core.c.c cVar2;
                    b.this.f17775g = true;
                    b.this.f17776h = false;
                    b bVar = b.this;
                    cVar2 = c.a.f19466a;
                    bVar.f17778j = cVar2.a(b.this.f17781m, new View[0]);
                    if (b.this.f17774f) {
                        b bVar2 = b.this;
                        if (bVar2.f17781m != null) {
                            sg.bigo.ads.common.k.a.a(0, 3, "HtmlVastCompanion", "javascript:onViewImpression()");
                            bVar2.f17781m.loadUrl("javascript:onViewImpression()");
                        }
                        if (b.this.f17778j != null) {
                            b.this.f17778j.a();
                        }
                    }
                    sg.bigo.ads.ad.banner.b.b(b.this);
                    if (b.this.f17787s != null) {
                        b.this.f17787s.a();
                    }
                }

                @Override // sg.bigo.ads.core.mraid.e.b
                public final void a(String str, Point point) {
                    b bVar = b.this;
                    sg.bigo.ads.common.k.a.a(0, 3, "HtmlVastCompanion", "handle ad click.");
                    if (bVar.f17787s == null || !bVar.f17787s.c()) {
                        str = null;
                    }
                    sg.bigo.ads.api.core.e a2 = sg.bigo.ads.ad.interstitial.a.a.a.a(bVar.f17772d, bVar.f17773e, str, bVar.f17771c, bVar.f17770b, bVar.f17769a);
                    if (bVar.f17779k != null) {
                        bVar.f17779k.a(point, a2);
                    }
                }

                @Override // sg.bigo.ads.core.mraid.e.b
                public final boolean a(Activity activity, int i4) {
                    b.this.f17786r.a(activity, i4);
                    return true;
                }

                @Override // sg.bigo.ads.core.mraid.e.b
                public final void b() {
                    b.this.f17776h = false;
                    b.this.f17785q = true;
                    sg.bigo.ads.ad.banner.b.c(b.this);
                    if (b.this.f17787s != null) {
                        b.this.f17787s.a(b.this.f17773e, SystemClock.elapsedRealtime() - b.this.f17777i);
                    }
                }

                @Override // sg.bigo.ads.core.mraid.e.b
                public final boolean b(Activity activity, int i4) {
                    b.this.f17786r.a(activity, i4);
                    return true;
                }

                @Override // sg.bigo.ads.core.mraid.e.b
                public final void c() {
                    sg.bigo.ads.common.k.a.a(0, "HtmlVastCompanion", "onRenderProcessGone");
                }

                @Override // sg.bigo.ads.core.mraid.e.b
                public final void d() {
                    sg.bigo.ads.common.k.a.a(0, 3, "HtmlVastCompanion", "onExpand");
                }

                @Override // sg.bigo.ads.core.mraid.e.b
                public final void e() {
                    sg.bigo.ads.common.k.a.a(0, 3, "HtmlVastCompanion", "onResize");
                }

                @Override // sg.bigo.ads.core.mraid.e.b
                public final void f() {
                    if (b.this.f17779k != null) {
                        b.this.f17779k.a();
                    }
                }

                @Override // sg.bigo.ads.core.mraid.e.b
                public final void g() {
                    if (b.this.f17779k != null) {
                        b.this.f17779k.a();
                    }
                }
            };
            String str = this.u;
            cVar = c.a.f19466a;
            String str2 = (cVar.d(str) + "\n<script>document.addEventListener('DOMContentLoaded',function(){BGN_PLAYABLE.onBGNDomContentLoaded()});\nwindow.addEventListener('load',function(){BGN_PLAYABLE.onBGNLoaded()});</script>") + "\n<script type=\"text/javascript\">\n    document.body.style.margin = '0px';\n</script>";
            this.f17777i = SystemClock.elapsedRealtime();
            b.a aVar = this.f17787s;
            if (aVar != null) {
                aVar.a(this.f17773e);
            }
            this.f17780l.a(str2, new e.d() { // from class: sg.bigo.ads.ad.interstitial.a.a.b.2
                @Override // sg.bigo.ads.core.mraid.e.d
                public final void a() {
                    sg.bigo.ads.common.k.a.a(0, 3, "HtmlVastCompanion", "onReady");
                }
            });
            this.f17776h = true;
            t.a();
        }
        c.C0370c b3 = this.f17780l.b();
        this.f17781m = b3;
        if (b3 != null) {
            b3.setOverScrollMode(2);
            this.f17781m.setHorizontalScrollBarEnabled(false);
            this.f17781m.setHorizontalScrollbarOverlay(false);
            this.f17781m.setVerticalScrollBarEnabled(false);
            this.f17781m.setVerticalScrollbarOverlay(false);
            this.f17781m.getSettings().setSupportZoom(false);
            this.f17781m.setBackgroundColor(-1);
            a.C0366a c0366a = this.f17769a;
            if (c0366a != null) {
                i2 = c0366a.f19606c;
                i3 = this.f17769a.f19607d;
            } else {
                i2 = 0;
                i3 = 0;
            }
            WebView webView = this.f17781m;
            if (webView != null) {
                Object parent = webView.getParent();
                if (parent instanceof FrameLayout) {
                    this.f17782n = (View) parent;
                    sg.bigo.ads.ad.banner.b.a(this);
                    Context context2 = webView.getContext();
                    int i4 = context2.getResources().getDisplayMetrics().widthPixels;
                    int c2 = sg.bigo.ads.common.utils.e.c(context2);
                    if (sg.bigo.ads.common.utils.e.a(context2, i2) > i4 || sg.bigo.ads.common.utils.e.a(context2, i3) > c2) {
                        i2 = 0;
                    }
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) webView.getLayoutParams();
                    if (i2 <= 0 || i3 <= 0) {
                        layoutParams.width = -1;
                        layoutParams.height = -1;
                    } else {
                        layoutParams.gravity = 17;
                        layoutParams.width = sg.bigo.ads.common.utils.e.a(context2, i2);
                        layoutParams.height = sg.bigo.ads.common.utils.e.a(context2, i3);
                    }
                }
            }
            this.f17781m.addJavascriptInterface(new a(this, b2), "BGN_PLAYABLE");
        }
        return true;
    }

    @Override // sg.bigo.ads.ad.interstitial.a.b.a
    public final boolean b() {
        if (this.t) {
            return this.f17775g;
        }
        return false;
    }

    @Override // sg.bigo.ads.ad.interstitial.a.b.a
    public final void c() {
        sg.bigo.ads.common.k.a.a(0, 3, "HtmlVastCompanion", "release");
        sg.bigo.ads.ad.banner.b.h(this);
        sg.bigo.ads.core.c.b bVar = this.f17778j;
        if (bVar != null) {
            bVar.b();
        }
        e eVar = this.f17780l;
        if (eVar != null) {
            eVar.d();
            this.f17780l = null;
        }
        WebView webView = this.f17781m;
        if (webView != null) {
            u.a(webView);
            this.f17781m = null;
        }
        Ad ad = this.f17772d;
        if (ad instanceof l) {
            ((l) ad).m();
        }
    }

    @Override // sg.bigo.ads.ad.interstitial.a.b.a
    public final void d() {
        b.a aVar;
        if (this.f17783o || this.f17784p || this.f17785q || (aVar = this.f17787s) == null || this.f17777i <= 0) {
            return;
        }
        aVar.d(this.f17773e, SystemClock.elapsedRealtime() - this.f17777i);
    }
}
