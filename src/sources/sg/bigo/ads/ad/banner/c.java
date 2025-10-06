package sg.bigo.ads.ad.banner;

import android.content.Context;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.mbridge.msdk.interstitial.view.MBInterstitialActivity;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import java.util.concurrent.atomic.AtomicBoolean;
import sg.bigo.ads.R;
import sg.bigo.ads.ad.b;
import sg.bigo.ads.ad.banner.b;
import sg.bigo.ads.api.Ad;
import sg.bigo.ads.api.AdOptionsView;
import sg.bigo.ads.api.core.i;
import sg.bigo.ads.api.core.l;
import sg.bigo.ads.common.utils.q;
import sg.bigo.ads.common.utils.u;
import sg.bigo.ads.core.h.b;
import sg.bigo.ads.core.mraid.n;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* loaded from: classes4.dex */
public final class c<T extends Ad> implements b.InterfaceC0328b {

    /* renamed from: a, reason: collision with root package name */
    WebView f17631a;

    /* renamed from: c, reason: collision with root package name */
    a f17633c;

    /* renamed from: g, reason: collision with root package name */
    Runnable f17637g;

    /* renamed from: h, reason: collision with root package name */
    sg.bigo.ads.core.c.b f17638h;

    /* renamed from: i, reason: collision with root package name */
    f f17639i;

    /* renamed from: j, reason: collision with root package name */
    final Context f17640j;

    /* renamed from: k, reason: collision with root package name */
    final T f17641k;

    /* renamed from: l, reason: collision with root package name */
    final i f17642l;

    /* renamed from: m, reason: collision with root package name */
    final boolean f17643m;

    /* renamed from: o, reason: collision with root package name */
    AdOptionsView f17645o;

    /* renamed from: p, reason: collision with root package name */
    View f17646p;

    /* renamed from: q, reason: collision with root package name */
    boolean f17647q;

    /* renamed from: r, reason: collision with root package name */
    private sg.bigo.ads.core.mraid.e f17648r;

    /* renamed from: s, reason: collision with root package name */
    private View f17649s;
    private final n t;

    /* renamed from: b, reason: collision with root package name */
    public int f17632b = 1;

    /* renamed from: d, reason: collision with root package name */
    boolean f17634d = false;

    /* renamed from: e, reason: collision with root package name */
    boolean f17635e = false;

    /* renamed from: f, reason: collision with root package name */
    boolean f17636f = false;
    private boolean u = false;
    private final View.OnAttachStateChangeListener v = new View.OnAttachStateChangeListener() { // from class: sg.bigo.ads.ad.banner.c.1
        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
            b.e(c.this);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
            b.f(c.this);
            view.removeOnAttachStateChangeListener(this);
        }
    };

    /* renamed from: n, reason: collision with root package name */
    final AtomicBoolean f17644n = new AtomicBoolean(false);

    static class a implements b.InterfaceC0327b {

        /* renamed from: c, reason: collision with root package name */
        private b.InterfaceC0327b f17664c;

        /* renamed from: b, reason: collision with root package name */
        private boolean f17663b = false;

        /* renamed from: a, reason: collision with root package name */
        Handler f17662a = new Handler();

        a(b.InterfaceC0327b interfaceC0327b) {
            this.f17664c = interfaceC0327b;
        }

        private boolean c() {
            if (this.f17663b) {
                return true;
            }
            this.f17662a.removeCallbacks(null);
            this.f17663b = true;
            return false;
        }

        @Override // sg.bigo.ads.ad.b.InterfaceC0327b
        public final void a() {
            b.InterfaceC0327b interfaceC0327b;
            if (c() || (interfaceC0327b = this.f17664c) == null) {
                return;
            }
            interfaceC0327b.a();
        }

        @Override // sg.bigo.ads.ad.b.InterfaceC0327b
        public final void a(sg.bigo.ads.api.core.d dVar) {
            b.InterfaceC0327b interfaceC0327b;
            if (c() || (interfaceC0327b = this.f17664c) == null) {
                return;
            }
            interfaceC0327b.a(dVar);
        }

        final void b() {
            a(new sg.bigo.ads.api.core.d(3001, IjkMediaPlayer.PROP_FLOAT_VIDEO_FORCE_FRAMERATE, "Adx media load error because of destroying before loaded"));
        }
    }

    public c(Context context, T t, i iVar, n nVar, f fVar, boolean z) {
        this.f17640j = context;
        this.f17641k = t;
        this.f17642l = iVar;
        this.t = nVar;
        this.f17639i = fVar;
        this.f17643m = z;
    }

    static TextView a(Context context, boolean z) {
        if (!z) {
            return null;
        }
        TextView textView = new TextView(context);
        textView.setText(sg.bigo.ads.common.utils.a.a(context, R.string.ad, new Object[0]));
        textView.setBackgroundResource(R.drawable.bigo_ad_bg_ad_tag_white_border);
        textView.setTextColor(q.b("#B2FFFFFF", -1));
        textView.setTextSize(9.0f);
        textView.setMaxLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setPadding(sg.bigo.ads.common.utils.e.a(context, 3), sg.bigo.ads.common.utils.e.a(context, 1), sg.bigo.ads.common.utils.e.a(context, 3), sg.bigo.ads.common.utils.e.a(context, 1));
        return textView;
    }

    static TextView a(Context context, boolean z, String str) {
        if (!z || q.a((CharSequence) str)) {
            return null;
        }
        TextView textView = new TextView(context);
        textView.setText(str);
        textView.setBackgroundResource(R.drawable.bigo_ad_advertiser_background);
        textView.setTextColor(-1);
        textView.setTextSize(9.0f);
        textView.setMaxLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setMaxWidth(sg.bigo.ads.common.utils.e.a(context, PsExtractor.VIDEO_STREAM_MASK));
        textView.setBackgroundColor(q.b("#FFD6D9DB", -7829368));
        textView.setPadding(sg.bigo.ads.common.utils.e.a(context, 4), sg.bigo.ads.common.utils.e.a(context, 1), sg.bigo.ads.common.utils.e.a(context, 4), sg.bigo.ads.common.utils.e.a(context, 1));
        return textView;
    }

    /* JADX WARN: Removed duplicated region for block: B:91:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0216  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean c(final sg.bigo.ads.ad.b.InterfaceC0327b r13) {
        /*
            Method dump skipped, instructions count: 607
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: sg.bigo.ads.ad.banner.c.c(sg.bigo.ads.ad.b$b):boolean");
    }

    public final void a() {
        b.h(this);
        sg.bigo.ads.core.c.b bVar = this.f17638h;
        if (bVar != null) {
            bVar.b();
        }
        a aVar = this.f17633c;
        if (aVar != null) {
            aVar.b();
        }
        if (this.f17637g != null) {
            this.f17637g = null;
        }
        sg.bigo.ads.core.mraid.e eVar = this.f17648r;
        if (eVar != null) {
            eVar.d();
            this.f17648r = null;
        }
        View view = this.f17649s;
        if (view != null) {
            view.removeOnAttachStateChangeListener(this.v);
            this.f17649s = null;
        }
        WebView webView = this.f17631a;
        if (webView != null) {
            u.a(webView);
            this.f17631a = null;
        }
        T t = this.f17641k;
        if (t instanceof l) {
            ((l) t).m();
        }
    }

    public final void a(final b.InterfaceC0327b interfaceC0327b) {
        sg.bigo.ads.common.f.c.a(2, new Runnable() { // from class: sg.bigo.ads.ad.banner.c.2
            @Override // java.lang.Runnable
            public final void run() {
                if (c.this.f17632b != 0) {
                    if (c.this.b(interfaceC0327b)) {
                        return;
                    }
                    interfaceC0327b.a(new sg.bigo.ads.api.core.d(3001, IjkMediaPlayer.PROP_FLOAT_VIDEO_FORCE_FRAMERATE, "Adx media load error when preload"));
                    return;
                }
                if (c.this.f17633c != null) {
                    c.this.f17633c.b();
                }
                c.this.f17633c = new a(interfaceC0327b);
                final a aVar = c.this.f17633c;
                aVar.f17662a.postDelayed(new Runnable() { // from class: sg.bigo.ads.ad.banner.c.a.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        a.this.a();
                    }
                }, MBInterstitialActivity.WEB_LOAD_TIME);
                c cVar = c.this;
                if (cVar.b(cVar.f17633c)) {
                    return;
                }
                c.this.f17633c.a(new sg.bigo.ads.api.core.d(3001, IjkMediaPlayer.PROP_FLOAT_VIDEO_FORCE_FRAMERATE, "Adx media load error when preload"));
            }
        });
    }

    public final View b() {
        if (this.f17649s == null) {
            sg.bigo.ads.common.k.a.a(2, "BannerAd", "The banner ad is not ready, an empty view will be retrieved.");
            this.f17649s = new FrameLayout(this.f17640j);
        }
        b.d(this);
        this.f17649s.addOnAttachStateChangeListener(this.v);
        return this.f17649s;
    }

    public final boolean b(b.InterfaceC0327b interfaceC0327b) {
        if (this.f17647q) {
            return true;
        }
        boolean c2 = c(interfaceC0327b);
        this.f17647q = c2;
        return c2;
    }

    public final String c() {
        i iVar = this.f17642l;
        return iVar != null ? iVar.w() : "";
    }

    public final void d() {
        sg.bigo.ads.common.k.a.a(0, 3, "BannerAd", "performImpression");
        b.g(this);
        T t = this.f17641k;
        if (t instanceof d) {
            ((d) t).a(b.i(this));
        }
        if (this.f17634d) {
            return;
        }
        this.f17634d = true;
        if (this.f17635e) {
            f();
            e();
            sg.bigo.ads.core.c.b bVar = this.f17638h;
            if (bVar != null) {
                bVar.a();
            }
        }
    }

    final void e() {
        if (this.f17631a != null) {
            sg.bigo.ads.common.k.a.a(0, 3, "BannerAd", "javascript:onViewImpression()");
            this.f17631a.loadUrl("javascript:onViewImpression()");
        }
    }

    final void f() {
        final WebView webView = this.f17631a;
        if (this.u || !(webView instanceof sg.bigo.ads.core.h.b)) {
            return;
        }
        this.u = true;
        sg.bigo.ads.common.f.c.a(1, new Runnable() { // from class: sg.bigo.ads.ad.banner.c.7
            @Override // java.lang.Runnable
            public final void run() {
                b.C0367b c0367b;
                long j2;
                long j3;
                long j4;
                long j5;
                long j6;
                byte b2 = 0;
                sg.bigo.ads.common.k.a.a(0, 3, "BannerAd", "Notify webView performance stat.");
                sg.bigo.ads.core.h.b bVar = (sg.bigo.ads.core.h.b) webView;
                if (sg.bigo.ads.api.a.f.f18255a.i().a(0) || sg.bigo.ads.api.a.f.f18255a.i().a(1)) {
                    b.C0367b c0367b2 = bVar.f19699c;
                    sg.bigo.ads.core.h.b.a(c0367b2);
                    if (sg.bigo.ads.api.a.f.f18255a.i().a(1)) {
                        if (bVar.f19700d == null) {
                            bVar.f19700d = new b.c(bVar, b2);
                        }
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        c0367b2.f19707d = bVar.f19700d.a();
                        c0367b2.f19710g = SystemClock.elapsedRealtime() - elapsedRealtime;
                        c0367b2.f19709f = SystemClock.elapsedRealtime();
                    }
                    c0367b = c0367b2;
                } else {
                    c0367b = null;
                }
                if (c0367b != null) {
                    if (c0367b.f19706c == null && c0367b.f19707d == null) {
                        return;
                    }
                    Boolean bool = c0367b.f19706c;
                    Boolean bool2 = c0367b.f19707d;
                    if (bool != null) {
                        long j7 = bool.booleanValue() ? 1L : 0L;
                        j3 = b.a(c.this, c0367b.f19708e);
                        j2 = j7;
                    } else {
                        j2 = -1;
                        j3 = -1;
                    }
                    if (bool2 != null) {
                        long j8 = bool2.booleanValue() ? 1L : 0L;
                        long j9 = c0367b.f19710g;
                        j5 = b.a(c.this, c0367b.f19709f);
                        j4 = j8;
                        j6 = j9;
                    } else {
                        j4 = -1;
                        j5 = -1;
                        j6 = -1;
                    }
                    sg.bigo.ads.common.k.a.a(0, 3, "BannerAd", "Stat check blank resutl.");
                    sg.bigo.ads.core.d.a.a(c.this.f17642l, j2, j3, j4, j5, j6);
                }
            }
        });
    }
}
