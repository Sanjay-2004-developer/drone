package sg.bigo.ads.p447ad.interstitial.p451a.p452a;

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
import sg.bigo.ads.api.InterfaceC8983Ad;
import sg.bigo.ads.api.core.C9009e;
import sg.bigo.ads.api.core.InterfaceC9007c;
import sg.bigo.ads.api.core.InterfaceC9016l;
import sg.bigo.ads.common.p470k.C9080a;
import sg.bigo.ads.common.utils.C9120e;
import sg.bigo.ads.common.utils.C9135t;
import sg.bigo.ads.common.utils.C9136u;
import sg.bigo.ads.core.mraid.C9315c;
import sg.bigo.ads.core.mraid.C9317e;
import sg.bigo.ads.core.mraid.EnumC9326n;
import sg.bigo.ads.core.p497c.C9250b;
import sg.bigo.ads.core.p497c.C9251c;
import sg.bigo.ads.core.p504f.p505a.C9269a;
import sg.bigo.ads.core.p504f.p505a.C9299p;
import sg.bigo.ads.core.player.C9347c;
import sg.bigo.ads.p447ad.banner.C8945b;
import sg.bigo.ads.p447ad.banner.InterfaceC8949f;
import sg.bigo.ads.p447ad.interstitial.p451a.p453b.InterfaceC8962b;

/* renamed from: sg.bigo.ads.ad.interstitial.a.a.b */
/* loaded from: classes4.dex */
public final class C8958b implements C8945b.b, InterfaceC8962b {

    /* renamed from: a */
    final C9269a.a f25494a;

    /* renamed from: b */
    final C9347c f25495b;

    /* renamed from: c */
    final C9299p f25496c;

    /* renamed from: d */
    final InterfaceC8983Ad f25497d;

    /* renamed from: e */
    final InterfaceC9007c f25498e;

    /* renamed from: i */
    long f25502i;

    /* renamed from: j */
    C9250b f25503j;

    /* renamed from: k */
    public InterfaceC8949f f25504k;

    /* renamed from: l */
    public C9317e f25505l;

    /* renamed from: m */
    WebView f25506m;

    /* renamed from: n */
    public View f25507n;

    /* renamed from: o */
    boolean f25508o;

    /* renamed from: p */
    boolean f25509p;

    /* renamed from: s */
    final InterfaceC8962b.a f25512s;

    /* renamed from: t */
    private final boolean f25513t;

    /* renamed from: u */
    private final String f25514u;

    /* renamed from: f */
    boolean f25499f = false;

    /* renamed from: g */
    boolean f25500g = false;

    /* renamed from: h */
    boolean f25501h = false;

    /* renamed from: q */
    boolean f25510q = false;

    /* renamed from: r */
    final b f25511r = new b(0);

    /* renamed from: sg.bigo.ads.ad.interstitial.a.a.b$a */
    final class a {
        private a() {
        }

        /* synthetic */ a(C8958b c8958b, byte b2) {
            this();
        }

        @JavascriptInterface
        public final void gameEnd(String str) {
            if (C8958b.this.f25512s != null) {
                C8958b.this.f25512s.mo29761b();
            }
        }

        @JavascriptInterface
        public final void onBGNDomContentLoaded() {
            C8958b.this.f25509p = true;
            if (C8958b.this.f25512s != null) {
                C8958b.this.f25512s.mo29763c(C8958b.this.f25498e, SystemClock.elapsedRealtime() - C8958b.this.f25502i);
            }
        }

        @JavascriptInterface
        public final void onBGNLoaded() {
            C8958b.this.f25508o = true;
            if (C8958b.this.f25512s != null) {
                C8958b.this.f25512s.mo29762b(C8958b.this.f25498e, SystemClock.elapsedRealtime() - C8958b.this.f25502i);
            }
        }
    }

    /* renamed from: sg.bigo.ads.ad.interstitial.a.a.b$b */
    static final class b {

        /* renamed from: a */
        private boolean f25518a;

        /* renamed from: b */
        private int f25519b;

        /* renamed from: c */
        private WeakReference<Activity> f25520c;

        private b() {
            this.f25518a = false;
            this.f25519b = -1;
        }

        /* synthetic */ b(byte b2) {
            this();
        }

        /* renamed from: b */
        private void m29771b() {
            if (this.f25518a) {
                int i2 = this.f25519b;
                this.f25519b = -1;
                if (i2 == 0 || i2 == 1) {
                    WeakReference<Activity> weakReference = this.f25520c;
                    Activity activity = weakReference == null ? null : weakReference.get();
                    if (activity == null) {
                        return;
                    }
                    activity.setRequestedOrientation(i2);
                }
            }
        }

        /* renamed from: a */
        final void m29772a() {
            this.f25518a = true;
            m29771b();
        }

        /* renamed from: a */
        public final void m29773a(Activity activity, int i2) {
            this.f25519b = i2;
            this.f25520c = new WeakReference<>(activity);
            m29771b();
        }
    }

    public C8958b(InterfaceC8983Ad interfaceC8983Ad, InterfaceC9007c interfaceC9007c, C9347c c9347c, C9299p c9299p, C9269a.a aVar, InterfaceC8962b.a aVar2) {
        this.f25494a = aVar;
        this.f25514u = aVar == null ? null : aVar.f27471b;
        this.f25495b = c9347c;
        this.f25496c = c9299p;
        this.f25497d = interfaceC8983Ad;
        this.f25498e = interfaceC9007c;
        this.f25512s = aVar2;
        this.f25513t = !TextUtils.isEmpty(r7);
    }

    @Override // sg.bigo.ads.p447ad.interstitial.p451a.p453b.InterfaceC8961a
    /* renamed from: a */
    public final View mo29752a() {
        return this.f25507n;
    }

    @Override // sg.bigo.ads.p447ad.interstitial.p451a.p453b.InterfaceC8961a
    /* renamed from: a */
    public final void mo29753a(int i2) {
        if (i2 == 1) {
            this.f25511r.m29772a();
            C9347c c9347c = this.f25495b;
            if (c9347c != null) {
                c9347c.m31620b();
            }
        }
    }

    @Override // sg.bigo.ads.p447ad.interstitial.p451a.p453b.InterfaceC8961a
    /* renamed from: a */
    public final boolean mo29754a(Context context) {
        C9251c c9251c;
        int i2;
        int i3;
        byte b2 = 0;
        if (!this.f25513t) {
            return false;
        }
        if (this.f25505l == null) {
            try {
                this.f25505l = new C9317e(context, EnumC9326n.INTERSTITIAL);
            } catch (NoClassDefFoundError unused) {
                C9080a.m30532a(0, "HtmlVastCompanion", "Banner webview is not support");
            }
            C9317e c9317e = this.f25505l;
            if (c9317e == null) {
                return false;
            }
            c9317e.f27667g = new C9317e.b() { // from class: sg.bigo.ads.ad.interstitial.a.a.b.1
                @Override // sg.bigo.ads.core.mraid.C9317e.b
                /* renamed from: a */
                public final void mo29624a() {
                    C9251c c9251c2;
                    C8958b.this.f25500g = true;
                    C8958b.this.f25501h = false;
                    C8958b c8958b = C8958b.this;
                    c9251c2 = C9251c.a.f27330a;
                    c8958b.f25503j = c9251c2.m31107a(C8958b.this.f25506m, new View[0]);
                    if (C8958b.this.f25499f) {
                        C8958b c8958b2 = C8958b.this;
                        if (c8958b2.f25506m != null) {
                            C9080a.m30531a(0, 3, "HtmlVastCompanion", "javascript:onViewImpression()");
                            c8958b2.f25506m.loadUrl("javascript:onViewImpression()");
                        }
                        if (C8958b.this.f25503j != null) {
                            C8958b.this.f25503j.m31099a();
                        }
                    }
                    C8945b.m29604b(C8958b.this);
                    if (C8958b.this.f25512s != null) {
                        C8958b.this.f25512s.mo29758a();
                    }
                }

                @Override // sg.bigo.ads.core.mraid.C9317e.b
                /* renamed from: a */
                public final void mo29625a(String str, Point point) {
                    C8958b c8958b = C8958b.this;
                    C9080a.m30531a(0, 3, "HtmlVastCompanion", "handle ad click.");
                    if (c8958b.f25512s == null || !c8958b.f25512s.mo29764c()) {
                        str = null;
                    }
                    C9009e m29766a = C8957a.m29766a(c8958b.f25497d, c8958b.f25498e, str, c8958b.f25496c, c8958b.f25495b, c8958b.f25494a);
                    if (c8958b.f25504k != null) {
                        c8958b.f25504k.mo29671a(point, m29766a);
                    }
                }

                @Override // sg.bigo.ads.core.mraid.C9317e.b
                /* renamed from: a */
                public final boolean mo29627a(Activity activity, int i4) {
                    C8958b.this.f25511r.m29773a(activity, i4);
                    return true;
                }

                @Override // sg.bigo.ads.core.mraid.C9317e.b
                /* renamed from: b */
                public final void mo29628b() {
                    C8958b.this.f25501h = false;
                    C8958b.this.f25510q = true;
                    C8945b.m29605c(C8958b.this);
                    if (C8958b.this.f25512s != null) {
                        C8958b.this.f25512s.mo29760a(C8958b.this.f25498e, SystemClock.elapsedRealtime() - C8958b.this.f25502i);
                    }
                }

                @Override // sg.bigo.ads.core.mraid.C9317e.b
                /* renamed from: b */
                public final boolean mo29629b(Activity activity, int i4) {
                    C8958b.this.f25511r.m29773a(activity, i4);
                    return true;
                }

                @Override // sg.bigo.ads.core.mraid.C9317e.b
                /* renamed from: c */
                public final void mo29630c() {
                    C9080a.m30532a(0, "HtmlVastCompanion", "onRenderProcessGone");
                }

                @Override // sg.bigo.ads.core.mraid.C9317e.b
                /* renamed from: d */
                public final void mo29631d() {
                    C9080a.m30531a(0, 3, "HtmlVastCompanion", "onExpand");
                }

                @Override // sg.bigo.ads.core.mraid.C9317e.b
                /* renamed from: e */
                public final void mo29632e() {
                    C9080a.m30531a(0, 3, "HtmlVastCompanion", "onResize");
                }

                @Override // sg.bigo.ads.core.mraid.C9317e.b
                /* renamed from: f */
                public final void mo29633f() {
                    if (C8958b.this.f25504k != null) {
                        C8958b.this.f25504k.mo29670a();
                    }
                }

                @Override // sg.bigo.ads.core.mraid.C9317e.b
                /* renamed from: g */
                public final void mo29634g() {
                    if (C8958b.this.f25504k != null) {
                        C8958b.this.f25504k.mo29670a();
                    }
                }
            };
            String str = this.f25514u;
            c9251c = C9251c.a.f27330a;
            String str2 = (c9251c.m31110d(str) + "\n<script>document.addEventListener('DOMContentLoaded',function(){BGN_PLAYABLE.onBGNDomContentLoaded()});\nwindow.addEventListener('load',function(){BGN_PLAYABLE.onBGNLoaded()});</script>") + "\n<script type=\"text/javascript\">\n    document.body.style.margin = '0px';\n</script>";
            this.f25502i = SystemClock.elapsedRealtime();
            InterfaceC8962b.a aVar = this.f25512s;
            if (aVar != null) {
                aVar.mo29759a(this.f25498e);
            }
            this.f25505l.m31454a(str2, new C9317e.d() { // from class: sg.bigo.ads.ad.interstitial.a.a.b.2
                @Override // sg.bigo.ads.core.mraid.C9317e.d
                /* renamed from: a */
                public final void mo29635a() {
                    C9080a.m30531a(0, 3, "HtmlVastCompanion", "onReady");
                }
            });
            this.f25501h = true;
            C9135t.m30806a();
        }
        C9315c.c m31462b = this.f25505l.m31462b();
        this.f25506m = m31462b;
        if (m31462b != null) {
            m31462b.setOverScrollMode(2);
            this.f25506m.setHorizontalScrollBarEnabled(false);
            this.f25506m.setHorizontalScrollbarOverlay(false);
            this.f25506m.setVerticalScrollBarEnabled(false);
            this.f25506m.setVerticalScrollbarOverlay(false);
            this.f25506m.getSettings().setSupportZoom(false);
            this.f25506m.setBackgroundColor(-1);
            C9269a.a aVar2 = this.f25494a;
            if (aVar2 != null) {
                i2 = aVar2.f27472c;
                i3 = this.f25494a.f27473d;
            } else {
                i2 = 0;
                i3 = 0;
            }
            WebView webView = this.f25506m;
            if (webView != null) {
                Object parent = webView.getParent();
                if (parent instanceof FrameLayout) {
                    this.f25507n = (View) parent;
                    C8945b.m29602a(this);
                    Context context2 = webView.getContext();
                    int i4 = context2.getResources().getDisplayMetrics().widthPixels;
                    int m30725c = C9120e.m30725c(context2);
                    if (C9120e.m30723a(context2, i2) > i4 || C9120e.m30723a(context2, i3) > m30725c) {
                        i2 = 0;
                    }
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) webView.getLayoutParams();
                    if (i2 <= 0 || i3 <= 0) {
                        layoutParams.width = -1;
                        layoutParams.height = -1;
                    } else {
                        layoutParams.gravity = 17;
                        layoutParams.width = C9120e.m30723a(context2, i2);
                        layoutParams.height = C9120e.m30723a(context2, i3);
                    }
                }
            }
            this.f25506m.addJavascriptInterface(new a(this, b2), "BGN_PLAYABLE");
        }
        return true;
    }

    @Override // sg.bigo.ads.p447ad.interstitial.p451a.p453b.InterfaceC8961a
    /* renamed from: b */
    public final boolean mo29755b() {
        if (this.f25513t) {
            return this.f25500g;
        }
        return false;
    }

    @Override // sg.bigo.ads.p447ad.interstitial.p451a.p453b.InterfaceC8961a
    /* renamed from: c */
    public final void mo29756c() {
        C9080a.m30531a(0, 3, "HtmlVastCompanion", "release");
        C8945b.m29610h(this);
        C9250b c9250b = this.f25503j;
        if (c9250b != null) {
            c9250b.m31103b();
        }
        C9317e c9317e = this.f25505l;
        if (c9317e != null) {
            c9317e.m31465d();
            this.f25505l = null;
        }
        WebView webView = this.f25506m;
        if (webView != null) {
            C9136u.m30809a(webView);
            this.f25506m = null;
        }
        InterfaceC8983Ad interfaceC8983Ad = this.f25497d;
        if (interfaceC8983Ad instanceof InterfaceC9016l) {
            ((InterfaceC9016l) interfaceC8983Ad).mo29566m();
        }
    }

    @Override // sg.bigo.ads.p447ad.interstitial.p451a.p453b.InterfaceC8961a
    /* renamed from: d */
    public final void mo29757d() {
        InterfaceC8962b.a aVar;
        if (this.f25508o || this.f25509p || this.f25510q || (aVar = this.f25512s) == null || this.f25502i <= 0) {
            return;
        }
        aVar.mo29765d(this.f25498e, SystemClock.elapsedRealtime() - this.f25502i);
    }
}
