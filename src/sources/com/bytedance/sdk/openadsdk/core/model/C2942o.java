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
import com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c;
import com.bykv.p106vk.openvk.preload.falconx.loader.ILoader;
import com.bykv.p106vk.openvk.preload.geckox.model.WebResourceResponseModel;
import com.bytedance.sdk.component.adexpress.p165c.C2166a;
import com.bytedance.sdk.component.p179d.EnumC2414u;
import com.bytedance.sdk.component.p179d.InterfaceC2401h;
import com.bytedance.sdk.component.p179d.InterfaceC2404k;
import com.bytedance.sdk.component.p179d.InterfaceC2408o;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.component.widget.SSWebView;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.common.LandingPageLoadingLayout;
import com.bytedance.sdk.openadsdk.core.C2854aa;
import com.bytedance.sdk.openadsdk.core.C2926l;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.core.C3046x;
import com.bytedance.sdk.openadsdk.core.p240b.C2856a;
import com.bytedance.sdk.openadsdk.core.p240b.C2857b;
import com.bytedance.sdk.openadsdk.core.video.p254c.InterfaceC3016c;
import com.bytedance.sdk.openadsdk.core.widget.InterfaceC3042b;
import com.bytedance.sdk.openadsdk.core.widget.TTRoundRectImageView;
import com.bytedance.sdk.openadsdk.core.widget.p256a.C3039c;
import com.bytedance.sdk.openadsdk.core.widget.p256a.C3040d;
import com.bytedance.sdk.openadsdk.core.widget.p256a.C3041e;
import com.bytedance.sdk.openadsdk.p221b.C2703c;
import com.bytedance.sdk.openadsdk.p221b.C2732j;
import com.bytedance.sdk.openadsdk.p221b.InterfaceC2731i;
import com.bytedance.sdk.openadsdk.p257d.C3050b;
import com.bytedance.sdk.openadsdk.p259f.C3065b;
import com.bytedance.sdk.openadsdk.p259f.C3067d;
import com.bytedance.sdk.openadsdk.p268k.C3105c;
import com.bytedance.sdk.openadsdk.utils.C3164ac;
import com.bytedance.sdk.openadsdk.utils.C3165ad;
import com.bytedance.sdk.openadsdk.utils.C3174i;
import com.bytedance.sdk.openadsdk.utils.C3177l;
import com.bytedance.sdk.openadsdk.utils.C3180o;
import com.com.bytedance.overseas.sdk.p280a.C3195d;
import com.com.bytedance.overseas.sdk.p280a.InterfaceC3194c;
import com.cooingdv.rcufo.tools.IConstants;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: LandingPageModel.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.model.o */
/* loaded from: classes2.dex */
public class C2942o {

    /* renamed from: A */
    private View f11335A;

    /* renamed from: B */
    private long f11336B;

    /* renamed from: D */
    private final Activity f11338D;

    /* renamed from: E */
    private String f11339E;

    /* renamed from: F */
    private InterfaceC3194c f11340F;

    /* renamed from: G */
    private C2732j f11341G;

    /* renamed from: H */
    private boolean f11342H;

    /* renamed from: J */
    private boolean f11344J;

    /* renamed from: K */
    private C3041e f11345K;

    /* renamed from: L */
    private String f11346L;

    /* renamed from: M */
    private ILoader f11347M;

    /* renamed from: Q */
    private int f11351Q;

    /* renamed from: R */
    private int f11352R;

    /* renamed from: a */
    ImageView f11353a;

    /* renamed from: b */
    FrameLayout f11354b;

    /* renamed from: c */
    TextView f11355c;

    /* renamed from: d */
    FrameLayout f11356d;

    /* renamed from: e */
    View f11357e;

    /* renamed from: f */
    RelativeLayout f11358f;

    /* renamed from: g */
    final AbstractC2944q f11359g;

    /* renamed from: h */
    FrameLayout f11360h;

    /* renamed from: i */
    ObjectAnimator f11361i;

    /* renamed from: j */
    ValueAnimator f11362j;

    /* renamed from: k */
    ObjectAnimator f11363k;

    /* renamed from: l */
    ObjectAnimator f11364l;

    /* renamed from: m */
    InterfaceC1930c.a f11365m;

    /* renamed from: n */
    C2856a f11366n;

    /* renamed from: o */
    C2857b f11367o;

    /* renamed from: p */
    private View f11368p;

    /* renamed from: q */
    private TextView f11369q;

    /* renamed from: r */
    private TextView f11370r;

    /* renamed from: s */
    private TTRoundRectImageView f11371s;

    /* renamed from: t */
    private TextView f11372t;

    /* renamed from: u */
    private C3046x f11373u;

    /* renamed from: v */
    private SSWebView f11374v;

    /* renamed from: w */
    private FrameLayout f11375w;

    /* renamed from: x */
    private LandingPageLoadingLayout f11376x;

    /* renamed from: y */
    private View f11377y;

    /* renamed from: z */
    private ImageView f11378z;

    /* renamed from: C */
    private final AtomicBoolean f11337C = new AtomicBoolean(false);

    /* renamed from: I */
    private final AtomicBoolean f11343I = new AtomicBoolean(false);

    /* renamed from: N */
    private volatile int f11348N = 0;

    /* renamed from: O */
    private volatile int f11349O = 0;

    /* renamed from: P */
    private volatile int f11350P = 0;

    /* renamed from: n */
    static /* synthetic */ int m16173n(C2942o c2942o) {
        int i2 = c2942o.f11348N;
        c2942o.f11348N = i2 + 1;
        return i2;
    }

    /* renamed from: p */
    static /* synthetic */ int m16177p(C2942o c2942o) {
        int i2 = c2942o.f11349O;
        c2942o.f11349O = i2 + 1;
        return i2;
    }

    /* renamed from: q */
    static /* synthetic */ int m16179q(C2942o c2942o) {
        int i2 = c2942o.f11350P;
        c2942o.f11350P = i2 + 1;
        return i2;
    }

    public C2942o(Activity activity, final AbstractC2944q abstractC2944q, String str, FrameLayout frameLayout) {
        this.f11338D = activity;
        this.f11359g = abstractC2944q;
        this.f11339E = str;
        if (abstractC2944q != null) {
            this.f11346L = abstractC2944q.mo16306af();
        }
        if (!TextUtils.isEmpty(this.f11346L)) {
            this.f11347M = C3050b.m17628a().m17637b();
            int m17633a = C3050b.m17628a().m17633a(this.f11347M, this.f11346L);
            this.f11351Q = m17633a;
            this.f11352R = m17633a > 0 ? 2 : 0;
        }
        boolean m16152c = m16152c(abstractC2944q);
        if (m16150b(abstractC2944q)) {
            this.f11339E = "landingpage_split_screen";
        } else if (m16152c) {
            this.f11339E = "landingpage_direct";
        }
        this.f11366n = new C2856a(C2985o.m16723a(), abstractC2944q, this.f11339E, C3164ac.m18271a(str));
        View findViewById = activity.findViewById(R.id.content);
        this.f11366n.m15479a(findViewById);
        C2857b c2857b = new C2857b(C2985o.m16723a(), abstractC2944q, this.f11339E, C3164ac.m18271a(str), true) { // from class: com.bytedance.sdk.openadsdk.core.model.o.1
            @Override // com.bytedance.sdk.openadsdk.core.p240b.C2857b
            /* renamed from: a */
            public boolean mo15490a(C2936i c2936i, Map<String, Object> map) {
                if (C2942o.m16158f(abstractC2944q) && C2942o.this.f11345K != null) {
                    C2942o.this.f11345K.m17459a(c2936i);
                    C2942o.this.f11345K.m17462a(map);
                    if (C2942o.m16156e(C2942o.this.f11359g) || C2942o.this.f11344J) {
                        return true;
                    }
                }
                return super.mo15490a(c2936i, map);
            }
        };
        this.f11367o = c2857b;
        c2857b.m15479a(findViewById);
        this.f11360h = frameLayout;
        if (m16152c) {
            try {
                ValueAnimator ofInt = ValueAnimator.ofInt(0, (int) (abstractC2944q.mo16380i().m16200b() * 1000));
                this.f11362j = ofInt;
                ofInt.setDuration((long) ((abstractC2944q.mo16380i().m16200b() / C2926l.f11198d) * 1000.0f));
                this.f11362j.setInterpolator(new LinearInterpolator());
                this.f11362j.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.core.model.o.8
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public void onAnimationUpdate(ValueAnimator valueAnimator) {
                        if (C2942o.this.f11365m != null) {
                            C2942o.this.f11365m.mo10669a(((Integer) valueAnimator.getAnimatedValue()).longValue(), C2942o.this.f11359g.mo16380i().m16200b() * 1000);
                        }
                    }
                });
                this.f11362j.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.sdk.openadsdk.core.model.o.9
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        if (C2942o.this.f11365m != null) {
                            C2942o.this.f11365m.mo10668a(C2942o.this.f11359g.mo16380i().m16200b() * 1000, 100);
                        }
                    }
                });
                this.f11362j.start();
            } catch (Exception e2) {
                Log.e("LandingPageModel", "LandingPageModel: ", e2);
            }
        }
    }

    /* renamed from: a */
    public void m16189a(InterfaceC1930c.a aVar) {
        this.f11365m = aVar;
    }

    /* renamed from: a */
    public void m16187a() {
        View view;
        Long valueOf = Long.valueOf(SystemClock.elapsedRealtime());
        SSWebView sSWebView = (SSWebView) this.f11338D.findViewById(C3174i.f13208t);
        this.f11374v = sSWebView;
        if (sSWebView != null && !AbstractC2944q.m16206a(this.f11359g)) {
            this.f11374v.m13593c_();
        } else {
            C3165ad.m18358a((View) this.f11374v, 8);
        }
        this.f11375w = (FrameLayout) this.f11338D.findViewById(C3174i.f13207s);
        this.f11376x = (LandingPageLoadingLayout) this.f11338D.findViewById(C3174i.f13212x);
        this.f11377y = this.f11338D.findViewById(C3174i.f13209u);
        this.f11378z = (ImageView) this.f11338D.findViewById(C3174i.f13210v);
        this.f11335A = this.f11338D.findViewById(C3174i.f13089E);
        this.f11354b = (FrameLayout) this.f11338D.findViewById(C3174i.f13205q);
        this.f11353a = (ImageView) this.f11338D.findViewById(C3174i.f13206r);
        this.f11358f = (RelativeLayout) this.f11338D.findViewById(C3174i.f13211w);
        this.f11355c = (TextView) this.f11338D.findViewById(C3174i.f13184bt);
        this.f11356d = (FrameLayout) this.f11338D.findViewById(C3174i.f13198j);
        View findViewById = this.f11338D.findViewById(C3174i.f13213y);
        this.f11368p = findViewById;
        if (findViewById == null) {
            this.f11368p = this.f11338D.findViewById(C3174i.f13091G);
        }
        this.f11369q = (TextView) this.f11338D.findViewById(C3174i.f13085A);
        this.f11370r = (TextView) this.f11338D.findViewById(C3174i.f13086B);
        this.f11371s = (TTRoundRectImageView) this.f11338D.findViewById(C3174i.f13214z);
        this.f11372t = (TextView) this.f11338D.findViewById(C3174i.f13087C);
        if (this.f11355c != null && this.f11359g.mo16380i() != null) {
            this.f11355c.setText(this.f11359g.mo16380i().m16202c());
        }
        this.f11357e = this.f11338D.findViewById(C3174i.f13088D);
        if ((m16152c(this.f11359g) || m16150b(this.f11359g)) && this.f11359g.mo16380i() != null) {
            View view2 = this.f11357e;
            if (view2 != null) {
                view2.setVisibility(8);
            }
            C2926l.m15961c().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.model.o.10
                @Override // java.lang.Runnable
                public void run() {
                    if (C2942o.this.f11337C.get()) {
                        return;
                    }
                    C2703c.m14217a(C2942o.this.f11359g, C2942o.this.f11339E, System.currentTimeMillis() - C2942o.this.f11336B, false);
                    C2942o.this.m16172m();
                }
            }, this.f11359g.mo16380i().m16197a() * 1000);
        }
        m16164i();
        if (m16150b(this.f11359g)) {
            m16176o();
            if (!m16191c()) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f11375w.getLayoutParams();
                layoutParams.weight = 2.33f;
                this.f11375w.setLayoutParams(layoutParams);
            }
        }
        if (m16152c(this.f11359g) && (view = this.f11335A) != null) {
            view.setVisibility(8);
        }
        LandingPageLoadingLayout landingPageLoadingLayout = this.f11376x;
        if (landingPageLoadingLayout != null) {
            landingPageLoadingLayout.m14468a(this.f11359g, this.f11339E);
        }
        C2703c.a.m14252a(SystemClock.elapsedRealtime() - valueOf.longValue(), this.f11359g, this.f11339E, this.f11347M, this.f11346L);
    }

    /* renamed from: i */
    private void m16164i() {
        LandingPageLoadingLayout landingPageLoadingLayout;
        SSWebView sSWebView = this.f11374v;
        if (sSWebView != null && sSWebView.getWebView() != null) {
            C3039c.m17448a(C2985o.m16723a()).m17451a(false).m17453b(false).m17452a(this.f11374v.getWebView());
            SSWebView sSWebView2 = this.f11374v;
            if (sSWebView2 != null && sSWebView2.getWebView() != null) {
                C2732j m14396a = new C2732j(this.f11359g, this.f11374v.getWebView(), new InterfaceC2731i() { // from class: com.bytedance.sdk.openadsdk.core.model.o.11
                    @Override // com.bytedance.sdk.openadsdk.p221b.InterfaceC2731i
                    /* renamed from: a */
                    public void mo13828a(int i2) {
                        C2703c.a.m14250a(C2942o.this.f11351Q, C2942o.this.f11350P, C2942o.this.f11349O, C2942o.this.f11348N - C2942o.this.f11349O, C2942o.this.f11359g, C2942o.this.f11339E, i2);
                    }
                }, this.f11352R).m14396a(true);
                this.f11341G = m14396a;
                m14396a.m14407a(this.f11339E);
            }
            m16166j();
            this.f11374v.setLandingPage(true);
            this.f11374v.setTag(this.f11339E);
            this.f11374v.setMaterialMeta(this.f11359g.mo16284aJ());
            C3041e c3041e = new C3041e(C2985o.m16723a(), this.f11373u, this.f11359g.mo16250Y(), this.f11341G, true) { // from class: com.bytedance.sdk.openadsdk.core.model.o.12
                @Override // com.bytedance.sdk.openadsdk.core.widget.p256a.C3041e, android.webkit.WebViewClient
                public void onPageFinished(WebView webView, String str) {
                    super.onPageFinished(webView, str);
                    C2942o.this.m16167k();
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.p256a.C3041e, android.webkit.WebViewClient
                public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                    super.onPageStarted(webView, str, bitmap);
                    if (C2942o.this.f11338D instanceof InterfaceC3016c) {
                        ((InterfaceC3016c) C2942o.this.f11338D).mo13755b();
                    }
                    C2942o.this.f11336B = System.currentTimeMillis();
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.p256a.C3041e, android.webkit.WebViewClient
                public void onReceivedError(WebView webView, int i2, String str, String str2) {
                    super.onReceivedError(webView, i2, str, str2);
                    String d2 = m17456d(str2);
                    if (this.f12357f != null) {
                        this.f12357f.m14401a(webView, i2, str, str2, m17456d(str2), (webView == null || str2 == null || !str2.equals(webView.getUrl())) ? false : true);
                    }
                    boolean z = d2 != null && d2.startsWith(IConstants.IMAGE);
                    boolean z2 = d2 != null && d2.startsWith("mp4");
                    if (z || z2 || C2942o.this.f11337C.get()) {
                        return;
                    }
                    C2942o.this.m16172m();
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.p256a.C3041e, android.webkit.WebViewClient
                public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
                    if (sslErrorHandler != null) {
                        C2942o.this.m16172m();
                    }
                    super.onReceivedSslError(webView, sslErrorHandler, sslError);
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.p256a.C3041e, android.webkit.WebViewClient
                public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
                    try {
                        if (TextUtils.isEmpty(C2942o.this.f11346L)) {
                            return super.shouldInterceptRequest(webView, str);
                        }
                        C2942o.m16173n(C2942o.this);
                        WebResourceResponseModel m17634a = C3050b.m17628a().m17634a(C2942o.this.f11347M, C2942o.this.f11346L, str);
                        if (m17634a != null && m17634a.getWebResourceResponse() != null) {
                            C2942o.m16177p(C2942o.this);
                            C2528l.m13477b("LandingPageModel", "GeckoLog: hit++");
                            return m17634a.getWebResourceResponse();
                        }
                        if (m17634a != null && m17634a.getMsg() == 2) {
                            C2942o.m16179q(C2942o.this);
                        }
                        return super.shouldInterceptRequest(webView, str);
                    } catch (Throwable th) {
                        C2528l.m13483c("LandingPageModel", "shouldInterceptRequest url error", th);
                        return super.shouldInterceptRequest(webView, str);
                    }
                }
            };
            this.f11345K = c3041e;
            this.f11374v.setWebViewClient(c3041e);
            this.f11345K.m17460a(this.f11359g);
            this.f11345K.m17461a(this.f11339E);
            this.f11374v.setWebChromeClient(new C3040d(this.f11373u, this.f11341G) { // from class: com.bytedance.sdk.openadsdk.core.model.o.13
                @Override // com.bytedance.sdk.openadsdk.core.widget.p256a.C3040d, android.webkit.WebChromeClient
                public void onProgressChanged(WebView webView, int i2) {
                    super.onProgressChanged(webView, i2);
                    if (C2942o.this.f11338D != null && !C2942o.this.f11338D.isFinishing() && i2 == 100) {
                        C2942o.this.m16167k();
                    }
                    if (C2942o.this.f11376x != null) {
                        C2942o.this.f11376x.m14467a(i2);
                    }
                }
            });
            if (this.f11340F == null) {
                this.f11340F = C3195d.m18516a(C2985o.m16723a(), this.f11359g, this.f11339E);
            }
            this.f11374v.setDownloadListener(new DownloadListener() { // from class: com.bytedance.sdk.openadsdk.core.model.o.14
                @Override // android.webkit.DownloadListener
                public void onDownloadStart(String str, String str2, String str3, String str4, long j2) {
                    if (C2942o.this.f11340F != null) {
                        C2942o.this.f11340F.mo18514d();
                    }
                }
            });
            SSWebView sSWebView3 = this.f11374v;
            sSWebView3.setUserAgentString(C3177l.m18433a(sSWebView3.getWebView(), BuildConfig.VERSION_CODE));
            this.f11374v.setMixedContentMode(0);
            this.f11374v.getWebView().setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.core.model.o.15
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view, MotionEvent motionEvent) {
                    if (!C2942o.this.f11344J || C2942o.m16158f(C2942o.this.f11359g)) {
                        C2942o.this.f11367o.onTouch(view, motionEvent);
                    }
                    if ((!C2942o.this.f11344J || C2942o.m16158f(C2942o.this.f11359g)) && motionEvent.getAction() == 1 && C2942o.this.f11367o.m15500g()) {
                        C2942o.this.f11374v.getWebView().performClick();
                        C2942o.this.f11344J = true;
                    }
                    if (C2942o.this.f11341G == null) {
                        return false;
                    }
                    C2942o.this.f11341G.m14398a(motionEvent.getActionMasked());
                    return false;
                }
            });
            this.f11374v.getWebView().setOnClickListener(this.f11367o);
            C2703c.m14208a(this.f11359g, this.f11339E, this.f11352R);
            C3180o.m18445a(this.f11374v, this.f11359g.mo16241P());
            this.f11342H = true;
        }
        if (this.f11374v == null || (landingPageLoadingLayout = this.f11376x) == null) {
            return;
        }
        landingPageLoadingLayout.m14466a();
    }

    /* renamed from: j */
    private void m16166j() {
        C3046x c3046x = new C3046x(this.f11338D);
        this.f11373u = c3046x;
        c3046x.m17580b(this.f11374v).m17590d(this.f11359g.mo16250Y()).m17594e(this.f11359g.mo16303ac()).m17559a(this.f11359g).m17579b(-1).m17553a(this.f11359g.mo16230H()).m17586c(this.f11339E).m17597f(this.f11359g.mo16335bb()).m17556a(this.f11374v).m17562a(new InterfaceC3042b() { // from class: com.bytedance.sdk.openadsdk.core.model.o.2
            @Override // com.bytedance.sdk.openadsdk.core.widget.InterfaceC3042b
            /* renamed from: a */
            public void mo15023a() {
                if (C2942o.this.f11345K != null) {
                    C2942o.this.f11345K.m17458a();
                }
            }
        });
    }

    /* renamed from: a */
    public static boolean m16148a(AbstractC2944q abstractC2944q) {
        if (abstractC2944q == null || m16160g(abstractC2944q)) {
            return false;
        }
        return m16152c(abstractC2944q) || m16150b(abstractC2944q);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k */
    public void m16167k() {
        if (this.f11337C.get() || this.f11343I.get()) {
            return;
        }
        this.f11337C.set(true);
        C2703c.m14217a(this.f11359g, this.f11339E, System.currentTimeMillis() - this.f11336B, true);
        m16170l();
    }

    /* renamed from: l */
    private void m16170l() {
        this.f11358f.setVisibility(8);
        if (m16152c(this.f11359g) || !m16191c()) {
            return;
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, "timeVisible", 0.0f, 1.0f);
        this.f11364l = ofFloat;
        ofFloat.setDuration(100L);
        this.f11364l.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.core.model.o.3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) C2942o.this.f11375w.getLayoutParams();
                layoutParams.weight = (float) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 0.25d);
                C2942o.this.m16188a((float) (1.0d - (((Float) valueAnimator.getAnimatedValue()).floatValue() * 0.2d)));
                C2942o.this.f11375w.setLayoutParams(layoutParams);
            }
        });
        this.f11364l.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: m */
    public void m16172m() {
        if (this.f11337C.get()) {
            return;
        }
        m16174n();
        this.f11343I.set(true);
        ComponentCallbacks2 componentCallbacks2 = this.f11338D;
        if (componentCallbacks2 instanceof InterfaceC3016c) {
            ((InterfaceC3016c) componentCallbacks2).mo13756c();
        }
        LandingPageLoadingLayout landingPageLoadingLayout = this.f11376x;
        if (landingPageLoadingLayout != null) {
            landingPageLoadingLayout.m14470b();
        }
        this.f11368p.setVisibility(0);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f11368p.getLayoutParams();
        layoutParams.addRule(13);
        layoutParams.addRule(10, 0);
        this.f11368p.setLayoutParams(layoutParams);
        if (this.f11359g.mo16239N() != null && !TextUtils.isEmpty(this.f11359g.mo16239N().m16133a())) {
            C3105c.m17819a().m17823a(this.f11359g.mo16239N().m16133a(), this.f11359g.mo16239N().m16137b(), this.f11359g.mo16239N().m16140c(), this.f11371s, this.f11359g);
        }
        this.f11369q.setText(this.f11359g.mo16237L());
        this.f11370r.setText(this.f11359g.mo16248W());
        if (this.f11372t != null) {
            m16190b();
            this.f11372t.setClickable(true);
            this.f11372t.setOnClickListener(this.f11366n);
            this.f11372t.setOnTouchListener(this.f11366n);
        }
    }

    /* renamed from: n */
    private void m16174n() {
        if (m16152c(this.f11359g)) {
            ComponentCallbacks2 componentCallbacks2 = this.f11338D;
            if (componentCallbacks2 instanceof InterfaceC3016c) {
                ((InterfaceC3016c) componentCallbacks2).mo13755b();
                ((InterfaceC3016c) this.f11338D).mo13762i();
            }
        }
    }

    /* renamed from: b */
    protected void m16190b() {
        AbstractC2944q abstractC2944q = this.f11359g;
        if (abstractC2944q == null || TextUtils.isEmpty(abstractC2944q.mo16249X())) {
            return;
        }
        this.f11372t.setText(this.f11359g.mo16249X());
    }

    /* renamed from: o */
    private void m16176o() {
        if (m16191c()) {
            this.f11377y.setVisibility(0);
            ObjectAnimator duration = ObjectAnimator.ofFloat(this.f11378z, "translationY", 16.0f, 0.0f).setDuration(500L);
            this.f11361i = duration;
            duration.setRepeatMode(2);
            this.f11361i.setRepeatCount(-1);
            this.f11361i.start();
            this.f11377y.setClickable(true);
            this.f11377y.setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.core.model.o.4
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view, MotionEvent motionEvent) {
                    if (!C2942o.this.f11344J) {
                        C2942o.this.f11367o.onTouch(view, motionEvent);
                    }
                    if (motionEvent.getAction() != 3 && motionEvent.getAction() != 1) {
                        return false;
                    }
                    C2942o.this.f11363k = ObjectAnimator.ofFloat(this, "timeSlide", 0.0f, 1.0f);
                    C2942o.this.f11363k.setDuration(200L);
                    C2942o.this.f11363k.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.core.model.o.4.1
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public void onAnimationUpdate(ValueAnimator valueAnimator) {
                            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) C2942o.this.f11375w.getLayoutParams();
                            layoutParams.weight = (float) ((((Float) valueAnimator.getAnimatedValue()).floatValue() * 2.07f) + 0.25d);
                            C2942o.this.m16188a((float) (0.800000011920929d - (((Float) valueAnimator.getAnimatedValue()).floatValue() * 0.5d)));
                            C2942o.this.f11375w.setLayoutParams(layoutParams);
                        }
                    });
                    if (C2942o.this.f11367o.m15500g()) {
                        C2942o.this.f11377y.performClick();
                        C2942o.this.f11344J = true;
                    }
                    C2942o.this.f11363k.start();
                    C2942o.this.f11377y.setVisibility(8);
                    return true;
                }
            });
            this.f11377y.setOnClickListener(this.f11367o);
        }
        if (!m16178p()) {
            this.f11360h.setVisibility(8);
            this.f11354b.setVisibility(0);
            this.f11353a.setScaleType(ImageView.ScaleType.FIT_CENTER);
            this.f11353a.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.model.o.5
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    C2703c.m14235b(C2942o.this.f11359g, C2942o.this.f11339E);
                }
            });
            AbstractC2944q abstractC2944q = this.f11359g;
            if (abstractC2944q != null && abstractC2944q.mo16242Q() != null && this.f11359g.mo16242Q().size() > 0 && this.f11359g.mo16242Q().get(0) != null && !TextUtils.isEmpty(this.f11359g.mo16242Q().get(0).m16133a())) {
                C3105c.m17819a().m17822a(this.f11359g.mo16242Q().get(0), this.f11353a, this.f11359g);
            }
        }
        try {
            String m16133a = this.f11359g.mo16242Q().get(0).m16133a();
            C3067d.m17705a().mo12590a(m16133a).mo12670a(this.f11359g.mo16242Q().get(0).m16137b()).mo12678b(this.f11359g.mo16242Q().get(0).m16140c()).mo12682d(C3165ad.m18387d(C2985o.m16723a())).mo12680c(C3165ad.m18382c(C2985o.m16723a())).mo12675a(EnumC2414u.BITMAP).mo12673a(new InterfaceC2401h() { // from class: com.bytedance.sdk.openadsdk.core.model.o.7
                @Override // com.bytedance.sdk.component.p179d.InterfaceC2401h
                /* renamed from: a */
                public Bitmap mo12077a(Bitmap bitmap) {
                    return C2166a.m11553a(C2985o.m16723a(), bitmap, 25);
                }
            }).mo12668a(new C3065b(this.f11359g, m16133a, new InterfaceC2408o<Bitmap>() { // from class: com.bytedance.sdk.openadsdk.core.model.o.6
                @Override // com.bytedance.sdk.component.p179d.InterfaceC2408o
                /* renamed from: a */
                public void mo12075a(int i2, String str, Throwable th) {
                }

                @Override // com.bytedance.sdk.component.p179d.InterfaceC2408o
                /* renamed from: a */
                public void mo12076a(InterfaceC2404k<Bitmap> interfaceC2404k) {
                    try {
                        Bitmap mo12690b = interfaceC2404k.mo12690b();
                        if (mo12690b != null && interfaceC2404k.mo12691c() != null) {
                            BitmapDrawable bitmapDrawable = new BitmapDrawable(C2985o.m16723a().getResources(), mo12690b);
                            if (!C2942o.this.m16178p()) {
                                C2942o.this.f11354b.setBackground(bitmapDrawable);
                                return;
                            }
                            C2942o.this.f11356d.setBackground(bitmapDrawable);
                            View mo13758e = C2942o.this.f11338D instanceof InterfaceC3016c ? ((InterfaceC3016c) C2942o.this.f11338D).mo13758e() : null;
                            if (mo13758e == null || !(mo13758e.getParent() instanceof View)) {
                                return;
                            }
                            View view = (View) mo13758e.getParent();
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
    /* renamed from: p */
    public boolean m16178p() {
        return AbstractC2944q.m16212c(this.f11359g);
    }

    /* renamed from: c */
    public boolean m16191c() {
        return this.f11359g.mo16304ad() == 15 || this.f11359g.mo16304ad() == 16;
    }

    /* renamed from: a */
    public void m16188a(float f2) {
        try {
            ((InterfaceC3016c) this.f11338D).mo13757d();
        } catch (Throwable unused) {
        }
    }

    /* renamed from: b */
    public static boolean m16150b(AbstractC2944q abstractC2944q) {
        if (abstractC2944q != null && abstractC2944q.mo16238M() == 3 && abstractC2944q.mo16398o() == 6 && !C2947t.m16460b(abstractC2944q) && abstractC2944q.mo16311ak() == 1) {
            return abstractC2944q.mo16312al() == 0.0f || abstractC2944q.mo16312al() == 100.0f;
        }
        return false;
    }

    /* renamed from: c */
    public static boolean m16152c(AbstractC2944q abstractC2944q) {
        if (abstractC2944q == null) {
            return false;
        }
        if (m16160g(abstractC2944q)) {
            return true;
        }
        if (abstractC2944q.mo16238M() == 3 && abstractC2944q.mo16398o() == 5 && !C2947t.m16460b(abstractC2944q)) {
            return abstractC2944q.mo16312al() == 0.0f || abstractC2944q.mo16312al() == 100.0f;
        }
        return false;
    }

    /* renamed from: d */
    public static boolean m16154d(AbstractC2944q abstractC2944q) {
        return m16152c(abstractC2944q) && !m16160g(abstractC2944q);
    }

    /* renamed from: e */
    public static boolean m16156e(AbstractC2944q abstractC2944q) {
        return (abstractC2944q == null || abstractC2944q.mo16290aP() == 1 || !m16158f(abstractC2944q)) ? false : true;
    }

    /* renamed from: f */
    public static boolean m16158f(AbstractC2944q abstractC2944q) {
        return abstractC2944q != null && (abstractC2944q.mo16398o() == 19 || abstractC2944q.mo16398o() == 20);
    }

    /* renamed from: g */
    public static boolean m16160g(AbstractC2944q abstractC2944q) {
        return abstractC2944q != null && abstractC2944q.mo16398o() == 19;
    }

    /* renamed from: h */
    public static boolean m16162h(AbstractC2944q abstractC2944q) {
        return (abstractC2944q == null || !C2985o.m16727d().mo16919v() || !abstractC2944q.mo16229G() || m16150b(abstractC2944q) || m16152c(abstractC2944q)) ? false : true;
    }

    /* renamed from: d */
    public void m16192d() {
        FrameLayout frameLayout = this.f11375w;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
            View view = this.f11335A;
            if (view != null) {
                view.setVisibility(0);
            }
        }
    }

    /* renamed from: e */
    public void m16193e() {
        SSWebView sSWebView;
        C2732j c2732j = this.f11341G;
        if (c2732j != null && (sSWebView = this.f11374v) != null) {
            c2732j.m14405a(sSWebView);
        }
        ValueAnimator valueAnimator = this.f11362j;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
            this.f11362j.removeAllListeners();
            this.f11362j.cancel();
        }
        ObjectAnimator objectAnimator = this.f11363k;
        if (objectAnimator != null) {
            objectAnimator.removeAllUpdateListeners();
            this.f11363k.cancel();
        }
        ObjectAnimator objectAnimator2 = this.f11364l;
        if (objectAnimator2 != null) {
            objectAnimator2.removeAllUpdateListeners();
            this.f11364l.cancel();
        }
        LandingPageLoadingLayout landingPageLoadingLayout = this.f11376x;
        if (landingPageLoadingLayout != null) {
            landingPageLoadingLayout.m14470b();
        }
        ObjectAnimator objectAnimator3 = this.f11361i;
        if (objectAnimator3 != null) {
            objectAnimator3.cancel();
        }
        SSWebView sSWebView2 = this.f11374v;
        if (sSWebView2 != null) {
            C2854aa.m15438a(sSWebView2.getWebView());
        }
        this.f11374v = null;
        C3046x c3046x = this.f11373u;
        if (c3046x != null) {
            c3046x.m17607m();
        }
        C2732j c2732j2 = this.f11341G;
        if (c2732j2 != null) {
            c2732j2.m14411c(true);
        }
        if (!TextUtils.isEmpty(this.f11346L) && this.f11342H) {
            C2703c.a.m14251a(this.f11349O, this.f11348N, this.f11359g);
        }
        C3050b.m17628a().m17635a(this.f11347M);
    }

    /* renamed from: f */
    public void m16194f() {
        C3046x c3046x = this.f11373u;
        if (c3046x != null) {
            c3046x.m17605k();
        }
        C2732j c2732j = this.f11341G;
        if (c2732j != null) {
            c2732j.m14416g();
        }
    }

    /* renamed from: g */
    public void m16195g() {
        C2732j c2732j = this.f11341G;
        if (c2732j != null) {
            c2732j.m14417h();
        }
    }

    /* renamed from: h */
    public void m16196h() {
        C3046x c3046x = this.f11373u;
        if (c3046x != null) {
            c3046x.m17606l();
        }
    }
}
