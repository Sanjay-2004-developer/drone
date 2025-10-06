package com.bytedance.sdk.openadsdk.core.model;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.net.http.SslError;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.webkit.DownloadListener;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bykv.vk.openvk.component.video.api.d.c;
import com.bykv.vk.openvk.preload.falconx.loader.ILoader;
import com.bykv.vk.openvk.preload.geckox.model.WebResourceResponseModel;
import com.bytedance.sdk.component.widget.SSWebView;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.b.c;
import com.bytedance.sdk.openadsdk.common.LandingPageLoadingLayout;
import com.bytedance.sdk.openadsdk.core.aa;
import com.bytedance.sdk.openadsdk.core.widget.TTRoundRectImageView;
import com.bytedance.sdk.openadsdk.core.x;
import com.bytedance.sdk.openadsdk.utils.ac;
import com.bytedance.sdk.openadsdk.utils.ad;
import com.cooingdv.rcufo.tools.IConstants;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: LandingPageModel.java */
/* loaded from: classes2.dex */
public class o {
    private View A;
    private long B;
    private final Activity D;
    private String E;
    private com.com.bytedance.overseas.sdk.a.c F;
    private com.bytedance.sdk.openadsdk.b.j G;
    private boolean H;
    private boolean J;
    private com.bytedance.sdk.openadsdk.core.widget.a.e K;
    private String L;
    private ILoader M;
    private int Q;
    private int R;

    /* renamed from: a, reason: collision with root package name */
    ImageView f6374a;

    /* renamed from: b, reason: collision with root package name */
    FrameLayout f6375b;

    /* renamed from: c, reason: collision with root package name */
    TextView f6376c;

    /* renamed from: d, reason: collision with root package name */
    FrameLayout f6377d;

    /* renamed from: e, reason: collision with root package name */
    View f6378e;

    /* renamed from: f, reason: collision with root package name */
    RelativeLayout f6379f;

    /* renamed from: g, reason: collision with root package name */
    final q f6380g;

    /* renamed from: h, reason: collision with root package name */
    FrameLayout f6381h;

    /* renamed from: i, reason: collision with root package name */
    ObjectAnimator f6382i;

    /* renamed from: j, reason: collision with root package name */
    ValueAnimator f6383j;

    /* renamed from: k, reason: collision with root package name */
    ObjectAnimator f6384k;

    /* renamed from: l, reason: collision with root package name */
    ObjectAnimator f6385l;

    /* renamed from: m, reason: collision with root package name */
    c.a f6386m;

    /* renamed from: n, reason: collision with root package name */
    com.bytedance.sdk.openadsdk.core.b.a f6387n;

    /* renamed from: o, reason: collision with root package name */
    com.bytedance.sdk.openadsdk.core.b.b f6388o;

    /* renamed from: p, reason: collision with root package name */
    private View f6389p;

    /* renamed from: q, reason: collision with root package name */
    private TextView f6390q;

    /* renamed from: r, reason: collision with root package name */
    private TextView f6391r;

    /* renamed from: s, reason: collision with root package name */
    private TTRoundRectImageView f6392s;
    private TextView t;
    private x u;
    private SSWebView v;
    private FrameLayout w;
    private LandingPageLoadingLayout x;
    private View y;
    private ImageView z;
    private final AtomicBoolean C = new AtomicBoolean(false);
    private final AtomicBoolean I = new AtomicBoolean(false);
    private volatile int N = 0;
    private volatile int O = 0;
    private volatile int P = 0;

    static /* synthetic */ int n(o oVar) {
        int i2 = oVar.N;
        oVar.N = i2 + 1;
        return i2;
    }

    static /* synthetic */ int p(o oVar) {
        int i2 = oVar.O;
        oVar.O = i2 + 1;
        return i2;
    }

    static /* synthetic */ int q(o oVar) {
        int i2 = oVar.P;
        oVar.P = i2 + 1;
        return i2;
    }

    public o(Activity activity, final q qVar, String str, FrameLayout frameLayout) {
        this.D = activity;
        this.f6380g = qVar;
        this.E = str;
        if (qVar != null) {
            this.L = qVar.af();
        }
        if (!TextUtils.isEmpty(this.L)) {
            this.M = com.bytedance.sdk.openadsdk.d.b.a().b();
            int a2 = com.bytedance.sdk.openadsdk.d.b.a().a(this.M, this.L);
            this.Q = a2;
            this.R = a2 > 0 ? 2 : 0;
        }
        boolean c2 = c(qVar);
        if (b(qVar)) {
            this.E = "landingpage_split_screen";
        } else if (c2) {
            this.E = "landingpage_direct";
        }
        this.f6387n = new com.bytedance.sdk.openadsdk.core.b.a(com.bytedance.sdk.openadsdk.core.o.a(), qVar, this.E, ac.a(str));
        View findViewById = activity.findViewById(R.id.content);
        this.f6387n.a(findViewById);
        com.bytedance.sdk.openadsdk.core.b.b bVar = new com.bytedance.sdk.openadsdk.core.b.b(com.bytedance.sdk.openadsdk.core.o.a(), qVar, this.E, ac.a(str), true) { // from class: com.bytedance.sdk.openadsdk.core.model.o.1
            @Override // com.bytedance.sdk.openadsdk.core.b.b
            public boolean a(i iVar, Map<String, Object> map) {
                if (o.f(qVar) && o.this.K != null) {
                    o.this.K.a(iVar);
                    o.this.K.a(map);
                    if (o.e(o.this.f6380g) || o.this.J) {
                        return true;
                    }
                }
                return super.a(iVar, map);
            }
        };
        this.f6388o = bVar;
        bVar.a(findViewById);
        this.f6381h = frameLayout;
        if (c2) {
            try {
                ValueAnimator ofInt = ValueAnimator.ofInt(0, (int) (qVar.i().b() * 1000));
                this.f6383j = ofInt;
                ofInt.setDuration((long) ((qVar.i().b() / com.bytedance.sdk.openadsdk.core.l.f6239d) * 1000.0f));
                this.f6383j.setInterpolator(new LinearInterpolator());
                this.f6383j.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.core.model.o.8
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public void onAnimationUpdate(ValueAnimator valueAnimator) {
                        if (o.this.f6386m != null) {
                            o.this.f6386m.a(((Integer) valueAnimator.getAnimatedValue()).longValue(), o.this.f6380g.i().b() * 1000);
                        }
                    }
                });
                this.f6383j.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.sdk.openadsdk.core.model.o.9
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        if (o.this.f6386m != null) {
                            o.this.f6386m.a(o.this.f6380g.i().b() * 1000, 100);
                        }
                    }
                });
                this.f6383j.start();
            } catch (Exception e2) {
                Log.e("LandingPageModel", "LandingPageModel: ", e2);
            }
        }
    }

    public void a(c.a aVar) {
        this.f6386m = aVar;
    }

    public void a() {
        View view;
        Long valueOf = Long.valueOf(SystemClock.elapsedRealtime());
        SSWebView sSWebView = (SSWebView) this.D.findViewById(com.bytedance.sdk.openadsdk.utils.i.t);
        this.v = sSWebView;
        if (sSWebView != null && !q.a(this.f6380g)) {
            this.v.c_();
        } else {
            ad.a((View) this.v, 8);
        }
        this.w = (FrameLayout) this.D.findViewById(com.bytedance.sdk.openadsdk.utils.i.f7735s);
        this.x = (LandingPageLoadingLayout) this.D.findViewById(com.bytedance.sdk.openadsdk.utils.i.x);
        this.y = this.D.findViewById(com.bytedance.sdk.openadsdk.utils.i.u);
        this.z = (ImageView) this.D.findViewById(com.bytedance.sdk.openadsdk.utils.i.v);
        this.A = this.D.findViewById(com.bytedance.sdk.openadsdk.utils.i.E);
        this.f6375b = (FrameLayout) this.D.findViewById(com.bytedance.sdk.openadsdk.utils.i.f7733q);
        this.f6374a = (ImageView) this.D.findViewById(com.bytedance.sdk.openadsdk.utils.i.f7734r);
        this.f6379f = (RelativeLayout) this.D.findViewById(com.bytedance.sdk.openadsdk.utils.i.w);
        this.f6376c = (TextView) this.D.findViewById(com.bytedance.sdk.openadsdk.utils.i.bt);
        this.f6377d = (FrameLayout) this.D.findViewById(com.bytedance.sdk.openadsdk.utils.i.f7726j);
        View findViewById = this.D.findViewById(com.bytedance.sdk.openadsdk.utils.i.y);
        this.f6389p = findViewById;
        if (findViewById == null) {
            this.f6389p = this.D.findViewById(com.bytedance.sdk.openadsdk.utils.i.G);
        }
        this.f6390q = (TextView) this.D.findViewById(com.bytedance.sdk.openadsdk.utils.i.A);
        this.f6391r = (TextView) this.D.findViewById(com.bytedance.sdk.openadsdk.utils.i.B);
        this.f6392s = (TTRoundRectImageView) this.D.findViewById(com.bytedance.sdk.openadsdk.utils.i.z);
        this.t = (TextView) this.D.findViewById(com.bytedance.sdk.openadsdk.utils.i.C);
        if (this.f6376c != null && this.f6380g.i() != null) {
            this.f6376c.setText(this.f6380g.i().c());
        }
        this.f6378e = this.D.findViewById(com.bytedance.sdk.openadsdk.utils.i.D);
        if ((c(this.f6380g) || b(this.f6380g)) && this.f6380g.i() != null) {
            View view2 = this.f6378e;
            if (view2 != null) {
                view2.setVisibility(8);
            }
            com.bytedance.sdk.openadsdk.core.l.c().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.model.o.10
                @Override // java.lang.Runnable
                public void run() {
                    if (o.this.C.get()) {
                        return;
                    }
                    com.bytedance.sdk.openadsdk.b.c.a(o.this.f6380g, o.this.E, System.currentTimeMillis() - o.this.B, false);
                    o.this.m();
                }
            }, this.f6380g.i().a() * 1000);
        }
        i();
        if (b(this.f6380g)) {
            o();
            if (!c()) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.w.getLayoutParams();
                layoutParams.weight = 2.33f;
                this.w.setLayoutParams(layoutParams);
            }
        }
        if (c(this.f6380g) && (view = this.A) != null) {
            view.setVisibility(8);
        }
        LandingPageLoadingLayout landingPageLoadingLayout = this.x;
        if (landingPageLoadingLayout != null) {
            landingPageLoadingLayout.a(this.f6380g, this.E);
        }
        c.a.a(SystemClock.elapsedRealtime() - valueOf.longValue(), this.f6380g, this.E, this.M, this.L);
    }

    private void i() {
        LandingPageLoadingLayout landingPageLoadingLayout;
        SSWebView sSWebView = this.v;
        if (sSWebView != null && sSWebView.getWebView() != null) {
            com.bytedance.sdk.openadsdk.core.widget.a.c.a(com.bytedance.sdk.openadsdk.core.o.a()).a(false).b(false).a(this.v.getWebView());
            SSWebView sSWebView2 = this.v;
            if (sSWebView2 != null && sSWebView2.getWebView() != null) {
                com.bytedance.sdk.openadsdk.b.j a2 = new com.bytedance.sdk.openadsdk.b.j(this.f6380g, this.v.getWebView(), new com.bytedance.sdk.openadsdk.b.i() { // from class: com.bytedance.sdk.openadsdk.core.model.o.11
                    @Override // com.bytedance.sdk.openadsdk.b.i
                    public void a(int i2) {
                        c.a.a(o.this.Q, o.this.P, o.this.O, o.this.N - o.this.O, o.this.f6380g, o.this.E, i2);
                    }
                }, this.R).a(true);
                this.G = a2;
                a2.a(this.E);
            }
            j();
            this.v.setLandingPage(true);
            this.v.setTag(this.E);
            this.v.setMaterialMeta(this.f6380g.aJ());
            com.bytedance.sdk.openadsdk.core.widget.a.e eVar = new com.bytedance.sdk.openadsdk.core.widget.a.e(com.bytedance.sdk.openadsdk.core.o.a(), this.u, this.f6380g.Y(), this.G, true) { // from class: com.bytedance.sdk.openadsdk.core.model.o.12
                @Override // com.bytedance.sdk.openadsdk.core.widget.a.e, android.webkit.WebViewClient
                public void onPageFinished(WebView webView, String str) {
                    super.onPageFinished(webView, str);
                    o.this.k();
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.a.e, android.webkit.WebViewClient
                public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                    super.onPageStarted(webView, str, bitmap);
                    if (o.this.D instanceof com.bytedance.sdk.openadsdk.core.video.c.c) {
                        ((com.bytedance.sdk.openadsdk.core.video.c.c) o.this.D).b();
                    }
                    o.this.B = System.currentTimeMillis();
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.a.e, android.webkit.WebViewClient
                public void onReceivedError(WebView webView, int i2, String str, String str2) {
                    super.onReceivedError(webView, i2, str, str2);
                    String d2 = d(str2);
                    if (this.f7102f != null) {
                        this.f7102f.a(webView, i2, str, str2, d(str2), (webView == null || str2 == null || !str2.equals(webView.getUrl())) ? false : true);
                    }
                    boolean z = d2 != null && d2.startsWith(IConstants.IMAGE);
                    boolean z2 = d2 != null && d2.startsWith("mp4");
                    if (z || z2 || o.this.C.get()) {
                        return;
                    }
                    o.this.m();
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.a.e, android.webkit.WebViewClient
                public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
                    if (sslErrorHandler != null) {
                        o.this.m();
                    }
                    super.onReceivedSslError(webView, sslErrorHandler, sslError);
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.a.e, android.webkit.WebViewClient
                public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
                    try {
                        if (TextUtils.isEmpty(o.this.L)) {
                            return super.shouldInterceptRequest(webView, str);
                        }
                        o.n(o.this);
                        WebResourceResponseModel a3 = com.bytedance.sdk.openadsdk.d.b.a().a(o.this.M, o.this.L, str);
                        if (a3 != null && a3.getWebResourceResponse() != null) {
                            o.p(o.this);
                            com.bytedance.sdk.component.utils.l.b("LandingPageModel", "GeckoLog: hit++");
                            return a3.getWebResourceResponse();
                        }
                        if (a3 != null && a3.getMsg() == 2) {
                            o.q(o.this);
                        }
                        return super.shouldInterceptRequest(webView, str);
                    } catch (Throwable th) {
                        com.bytedance.sdk.component.utils.l.c("LandingPageModel", "shouldInterceptRequest url error", th);
                        return super.shouldInterceptRequest(webView, str);
                    }
                }
            };
            this.K = eVar;
            this.v.setWebViewClient(eVar);
            this.K.a(this.f6380g);
            this.K.a(this.E);
            this.v.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.a.d(this.u, this.G) { // from class: com.bytedance.sdk.openadsdk.core.model.o.13
                @Override // com.bytedance.sdk.openadsdk.core.widget.a.d, android.webkit.WebChromeClient
                public void onProgressChanged(WebView webView, int i2) {
                    super.onProgressChanged(webView, i2);
                    if (o.this.D != null && !o.this.D.isFinishing() && i2 == 100) {
                        o.this.k();
                    }
                    if (o.this.x != null) {
                        o.this.x.a(i2);
                    }
                }
            });
            if (this.F == null) {
                this.F = com.com.bytedance.overseas.sdk.a.d.a(com.bytedance.sdk.openadsdk.core.o.a(), this.f6380g, this.E);
            }
            this.v.setDownloadListener(new DownloadListener() { // from class: com.bytedance.sdk.openadsdk.core.model.o.14
                @Override // android.webkit.DownloadListener
                public void onDownloadStart(String str, String str2, String str3, String str4, long j2) {
                    if (o.this.F != null) {
                        o.this.F.d();
                    }
                }
            });
            SSWebView sSWebView3 = this.v;
            sSWebView3.setUserAgentString(com.bytedance.sdk.openadsdk.utils.l.a(sSWebView3.getWebView(), BuildConfig.VERSION_CODE));
            this.v.setMixedContentMode(0);
            this.v.getWebView().setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.core.model.o.15
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view, MotionEvent motionEvent) {
                    if (!o.this.J || o.f(o.this.f6380g)) {
                        o.this.f6388o.onTouch(view, motionEvent);
                    }
                    if ((!o.this.J || o.f(o.this.f6380g)) && motionEvent.getAction() == 1 && o.this.f6388o.g()) {
                        o.this.v.getWebView().performClick();
                        o.this.J = true;
                    }
                    if (o.this.G == null) {
                        return false;
                    }
                    o.this.G.a(motionEvent.getActionMasked());
                    return false;
                }
            });
            this.v.getWebView().setOnClickListener(this.f6388o);
            com.bytedance.sdk.openadsdk.b.c.a(this.f6380g, this.E, this.R);
            com.bytedance.sdk.openadsdk.utils.o.a(this.v, this.f6380g.P());
            this.H = true;
        }
        if (this.v == null || (landingPageLoadingLayout = this.x) == null) {
            return;
        }
        landingPageLoadingLayout.a();
    }

    private void j() {
        x xVar = new x(this.D);
        this.u = xVar;
        xVar.b(this.v).d(this.f6380g.Y()).e(this.f6380g.ac()).a(this.f6380g).b(-1).a(this.f6380g.H()).c(this.E).f(this.f6380g.bb()).a(this.v).a(new com.bytedance.sdk.openadsdk.core.widget.b() { // from class: com.bytedance.sdk.openadsdk.core.model.o.2
            @Override // com.bytedance.sdk.openadsdk.core.widget.b
            public void a() {
                if (o.this.K != null) {
                    o.this.K.a();
                }
            }
        });
    }

    public static boolean a(q qVar) {
        if (qVar == null || g(qVar)) {
            return false;
        }
        return c(qVar) || b(qVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k() {
        if (this.C.get() || this.I.get()) {
            return;
        }
        this.C.set(true);
        com.bytedance.sdk.openadsdk.b.c.a(this.f6380g, this.E, System.currentTimeMillis() - this.B, true);
        l();
    }

    private void l() {
        this.f6379f.setVisibility(8);
        if (c(this.f6380g) || !c()) {
            return;
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, "timeVisible", 0.0f, 1.0f);
        this.f6385l = ofFloat;
        ofFloat.setDuration(100L);
        this.f6385l.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.core.model.o.3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) o.this.w.getLayoutParams();
                layoutParams.weight = (float) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 0.25d);
                o.this.a((float) (1.0d - (((Float) valueAnimator.getAnimatedValue()).floatValue() * 0.2d)));
                o.this.w.setLayoutParams(layoutParams);
            }
        });
        this.f6385l.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m() {
        if (this.C.get()) {
            return;
        }
        n();
        this.I.set(true);
        ComponentCallbacks2 componentCallbacks2 = this.D;
        if (componentCallbacks2 instanceof com.bytedance.sdk.openadsdk.core.video.c.c) {
            ((com.bytedance.sdk.openadsdk.core.video.c.c) componentCallbacks2).c();
        }
        LandingPageLoadingLayout landingPageLoadingLayout = this.x;
        if (landingPageLoadingLayout != null) {
            landingPageLoadingLayout.b();
        }
        this.f6389p.setVisibility(0);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f6389p.getLayoutParams();
        layoutParams.addRule(13);
        layoutParams.addRule(10, 0);
        this.f6389p.setLayoutParams(layoutParams);
        if (this.f6380g.N() != null && !TextUtils.isEmpty(this.f6380g.N().a())) {
            com.bytedance.sdk.openadsdk.k.c.a().a(this.f6380g.N().a(), this.f6380g.N().b(), this.f6380g.N().c(), this.f6392s, this.f6380g);
        }
        this.f6390q.setText(this.f6380g.L());
        this.f6391r.setText(this.f6380g.W());
        if (this.t != null) {
            b();
            this.t.setClickable(true);
            this.t.setOnClickListener(this.f6387n);
            this.t.setOnTouchListener(this.f6387n);
        }
    }

    private void n() {
        if (c(this.f6380g)) {
            ComponentCallbacks2 componentCallbacks2 = this.D;
            if (componentCallbacks2 instanceof com.bytedance.sdk.openadsdk.core.video.c.c) {
                ((com.bytedance.sdk.openadsdk.core.video.c.c) componentCallbacks2).b();
                ((com.bytedance.sdk.openadsdk.core.video.c.c) this.D).i();
            }
        }
    }

    protected void b() {
        q qVar = this.f6380g;
        if (qVar == null || TextUtils.isEmpty(qVar.X())) {
            return;
        }
        this.t.setText(this.f6380g.X());
    }

    private void o() {
        if (c()) {
            this.y.setVisibility(0);
            ObjectAnimator duration = ObjectAnimator.ofFloat(this.z, "translationY", 16.0f, 0.0f).setDuration(500L);
            this.f6382i = duration;
            duration.setRepeatMode(2);
            this.f6382i.setRepeatCount(-1);
            this.f6382i.start();
            this.y.setClickable(true);
            this.y.setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.core.model.o.4
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view, MotionEvent motionEvent) {
                    if (!o.this.J) {
                        o.this.f6388o.onTouch(view, motionEvent);
                    }
                    if (motionEvent.getAction() != 3 && motionEvent.getAction() != 1) {
                        return false;
                    }
                    o.this.f6384k = ObjectAnimator.ofFloat(this, "timeSlide", 0.0f, 1.0f);
                    o.this.f6384k.setDuration(200L);
                    o.this.f6384k.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.core.model.o.4.1
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public void onAnimationUpdate(ValueAnimator valueAnimator) {
                            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) o.this.w.getLayoutParams();
                            layoutParams.weight = (float) ((((Float) valueAnimator.getAnimatedValue()).floatValue() * 2.07f) + 0.25d);
                            o.this.a((float) (0.800000011920929d - (((Float) valueAnimator.getAnimatedValue()).floatValue() * 0.5d)));
                            o.this.w.setLayoutParams(layoutParams);
                        }
                    });
                    if (o.this.f6388o.g()) {
                        o.this.y.performClick();
                        o.this.J = true;
                    }
                    o.this.f6384k.start();
                    o.this.y.setVisibility(8);
                    return true;
                }
            });
            this.y.setOnClickListener(this.f6388o);
        }
        if (!p()) {
            this.f6381h.setVisibility(8);
            this.f6375b.setVisibility(0);
            this.f6374a.setScaleType(ImageView.ScaleType.FIT_CENTER);
            this.f6374a.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.model.o.5
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    com.bytedance.sdk.openadsdk.b.c.b(o.this.f6380g, o.this.E);
                }
            });
            q qVar = this.f6380g;
            if (qVar != null && qVar.Q() != null && this.f6380g.Q().size() > 0 && this.f6380g.Q().get(0) != null && !TextUtils.isEmpty(this.f6380g.Q().get(0).a())) {
                com.bytedance.sdk.openadsdk.k.c.a().a(this.f6380g.Q().get(0), this.f6374a, this.f6380g);
            }
        }
        try {
            String a2 = this.f6380g.Q().get(0).a();
            com.bytedance.sdk.openadsdk.f.d.a().a(a2).a(this.f6380g.Q().get(0).b()).b(this.f6380g.Q().get(0).c()).d(ad.d(com.bytedance.sdk.openadsdk.core.o.a())).c(ad.c(com.bytedance.sdk.openadsdk.core.o.a())).a(com.bytedance.sdk.component.d.u.BITMAP).a(new com.bytedance.sdk.component.d.h() { // from class: com.bytedance.sdk.openadsdk.core.model.o.7
                @Override // com.bytedance.sdk.component.d.h
                public Bitmap a(Bitmap bitmap) {
                    return com.bytedance.sdk.component.adexpress.c.a.a(com.bytedance.sdk.openadsdk.core.o.a(), bitmap, 25);
                }
            }).a(new com.bytedance.sdk.openadsdk.f.b(this.f6380g, a2, new com.bytedance.sdk.component.d.o<Bitmap>() { // from class: com.bytedance.sdk.openadsdk.core.model.o.6
                @Override // com.bytedance.sdk.component.d.o
                public void a(int i2, String str, Throwable th) {
                }

                @Override // com.bytedance.sdk.component.d.o
                public void a(com.bytedance.sdk.component.d.k<Bitmap> kVar) {
                    try {
                        Bitmap b2 = kVar.b();
                        if (b2 != null && kVar.c() != null) {
                            BitmapDrawable bitmapDrawable = new BitmapDrawable(com.bytedance.sdk.openadsdk.core.o.a().getResources(), b2);
                            if (!o.this.p()) {
                                o.this.f6375b.setBackground(bitmapDrawable);
                                return;
                            }
                            o.this.f6377d.setBackground(bitmapDrawable);
                            View e2 = o.this.D instanceof com.bytedance.sdk.openadsdk.core.video.c.c ? ((com.bytedance.sdk.openadsdk.core.video.c.c) o.this.D).e() : null;
                            if (e2 == null || !(e2.getParent() instanceof View)) {
                                return;
                            }
                            View view = (View) e2.getParent();
                            View view2 = view;
                            view.setBackground(bitmapDrawable);
                        }
                    } catch (Exception unused) {
                    }
                }
            }));
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean p() {
        return q.c(this.f6380g);
    }

    public boolean c() {
        return this.f6380g.ad() == 15 || this.f6380g.ad() == 16;
    }

    public void a(float f2) {
        try {
            ((com.bytedance.sdk.openadsdk.core.video.c.c) this.D).d();
        } catch (Throwable unused) {
        }
    }

    public static boolean b(q qVar) {
        if (qVar != null && qVar.M() == 3 && qVar.o() == 6 && !t.b(qVar) && qVar.ak() == 1) {
            return qVar.al() == 0.0f || qVar.al() == 100.0f;
        }
        return false;
    }

    public static boolean c(q qVar) {
        if (qVar == null) {
            return false;
        }
        if (g(qVar)) {
            return true;
        }
        if (qVar.M() == 3 && qVar.o() == 5 && !t.b(qVar)) {
            return qVar.al() == 0.0f || qVar.al() == 100.0f;
        }
        return false;
    }

    public static boolean d(q qVar) {
        return c(qVar) && !g(qVar);
    }

    public static boolean e(q qVar) {
        return (qVar == null || qVar.aP() == 1 || !f(qVar)) ? false : true;
    }

    public static boolean f(q qVar) {
        return qVar != null && (qVar.o() == 19 || qVar.o() == 20);
    }

    public static boolean g(q qVar) {
        return qVar != null && qVar.o() == 19;
    }

    public static boolean h(q qVar) {
        return (qVar == null || !com.bytedance.sdk.openadsdk.core.o.d().v() || !qVar.G() || b(qVar) || c(qVar)) ? false : true;
    }

    public void d() {
        FrameLayout frameLayout = this.w;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
            View view = this.A;
            if (view != null) {
                view.setVisibility(0);
            }
        }
    }

    public void e() {
        SSWebView sSWebView;
        com.bytedance.sdk.openadsdk.b.j jVar = this.G;
        if (jVar != null && (sSWebView = this.v) != null) {
            jVar.a(sSWebView);
        }
        ValueAnimator valueAnimator = this.f6383j;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
            this.f6383j.removeAllListeners();
            this.f6383j.cancel();
        }
        ObjectAnimator objectAnimator = this.f6384k;
        if (objectAnimator != null) {
            objectAnimator.removeAllUpdateListeners();
            this.f6384k.cancel();
        }
        ObjectAnimator objectAnimator2 = this.f6385l;
        if (objectAnimator2 != null) {
            objectAnimator2.removeAllUpdateListeners();
            this.f6385l.cancel();
        }
        LandingPageLoadingLayout landingPageLoadingLayout = this.x;
        if (landingPageLoadingLayout != null) {
            landingPageLoadingLayout.b();
        }
        ObjectAnimator objectAnimator3 = this.f6382i;
        if (objectAnimator3 != null) {
            objectAnimator3.cancel();
        }
        SSWebView sSWebView2 = this.v;
        if (sSWebView2 != null) {
            aa.a(sSWebView2.getWebView());
        }
        this.v = null;
        x xVar = this.u;
        if (xVar != null) {
            xVar.m();
        }
        com.bytedance.sdk.openadsdk.b.j jVar2 = this.G;
        if (jVar2 != null) {
            jVar2.c(true);
        }
        if (!TextUtils.isEmpty(this.L) && this.H) {
            c.a.a(this.O, this.N, this.f6380g);
        }
        com.bytedance.sdk.openadsdk.d.b.a().a(this.M);
    }

    public void f() {
        x xVar = this.u;
        if (xVar != null) {
            xVar.k();
        }
        com.bytedance.sdk.openadsdk.b.j jVar = this.G;
        if (jVar != null) {
            jVar.g();
        }
    }

    public void g() {
        com.bytedance.sdk.openadsdk.b.j jVar = this.G;
        if (jVar != null) {
            jVar.h();
        }
    }

    public void h() {
        x xVar = this.u;
        if (xVar != null) {
            xVar.l();
        }
    }
}
