package com.bytedance.sdk.openadsdk.activity;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.DownloadListener;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bykv.p106vk.openvk.preload.falconx.loader.ILoader;
import com.bykv.p106vk.openvk.preload.geckox.model.WebResourceResponseModel;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.component.utils.C2535s;
import com.bytedance.sdk.component.widget.SSWebView;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.common.C2759g;
import com.bytedance.sdk.openadsdk.common.C2761i;
import com.bytedance.sdk.openadsdk.common.LandingPageBrowserDownloadButton;
import com.bytedance.sdk.openadsdk.common.LandingPageBrowserNewBottomBar;
import com.bytedance.sdk.openadsdk.common.LandingPageBrowserNewTitleBar;
import com.bytedance.sdk.openadsdk.common.LandingPageBrowserTitleBar;
import com.bytedance.sdk.openadsdk.common.LandingPageBrowserTitleBarForDark;
import com.bytedance.sdk.openadsdk.common.LandingPageLoadingLayout;
import com.bytedance.sdk.openadsdk.common.PangleViewStub;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeDialog;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.core.C2854aa;
import com.bytedance.sdk.openadsdk.core.C2855b;
import com.bytedance.sdk.openadsdk.core.C2922h;
import com.bytedance.sdk.openadsdk.core.C2926l;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.core.C2989s;
import com.bytedance.sdk.openadsdk.core.C3046x;
import com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGLinearLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGProgressBar;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.p240b.C2856a;
import com.bytedance.sdk.openadsdk.core.widget.p256a.C3039c;
import com.bytedance.sdk.openadsdk.core.widget.p256a.C3040d;
import com.bytedance.sdk.openadsdk.core.widget.p256a.C3041e;
import com.bytedance.sdk.openadsdk.multipro.C3136b;
import com.bytedance.sdk.openadsdk.p221b.C2703c;
import com.bytedance.sdk.openadsdk.p221b.C2732j;
import com.bytedance.sdk.openadsdk.p221b.InterfaceC2731i;
import com.bytedance.sdk.openadsdk.p257d.C3050b;
import com.bytedance.sdk.openadsdk.p260g.InterfaceC3072d;
import com.bytedance.sdk.openadsdk.utils.C3162aa;
import com.bytedance.sdk.openadsdk.utils.C3164ac;
import com.bytedance.sdk.openadsdk.utils.C3165ad;
import com.bytedance.sdk.openadsdk.utils.C3168c;
import com.bytedance.sdk.openadsdk.utils.C3174i;
import com.bytedance.sdk.openadsdk.utils.C3177l;
import com.bytedance.sdk.openadsdk.utils.C3180o;
import com.com.bytedance.overseas.sdk.p280a.C3195d;
import com.com.bytedance.overseas.sdk.p280a.InterfaceC3194c;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class TTLandingPageActivity extends TTBaseActivity implements InterfaceC3072d {

    /* renamed from: A */
    private int f8955A;

    /* renamed from: C */
    private boolean f8957C;

    /* renamed from: D */
    private C2761i f8958D;

    /* renamed from: E */
    private C2759g f8959E;

    /* renamed from: F */
    private LandingPageLoadingLayout f8960F;

    /* renamed from: G */
    private boolean f8961G;

    /* renamed from: a */
    C2732j f8963a;

    /* renamed from: b */
    TTAdDislikeDialog f8964b;

    /* renamed from: c */
    TTAdDislikeToast f8965c;

    /* renamed from: f */
    private SSWebView f8968f;

    /* renamed from: g */
    private ImageView f8969g;

    /* renamed from: h */
    private TextView f8970h;

    /* renamed from: i */
    private Context f8971i;

    /* renamed from: j */
    private PangleViewStub f8972j;

    /* renamed from: k */
    private Button f8973k;

    /* renamed from: l */
    private PAGProgressBar f8974l;

    /* renamed from: m */
    private String f8975m;

    /* renamed from: n */
    private String f8976n;

    /* renamed from: o */
    private C3046x f8977o;

    /* renamed from: p */
    private int f8978p;

    /* renamed from: q */
    private String f8979q;

    /* renamed from: r */
    private AbstractC2944q f8980r;

    /* renamed from: s */
    private InterfaceC3194c f8981s;

    /* renamed from: t */
    private String f8982t;

    /* renamed from: v */
    private String f8984v;

    /* renamed from: w */
    private ILoader f8985w;

    /* renamed from: z */
    private int f8988z;

    /* renamed from: u */
    private final AtomicBoolean f8983u = new AtomicBoolean(true);

    /* renamed from: x */
    private final AtomicInteger f8986x = new AtomicInteger(0);

    /* renamed from: y */
    private final AtomicInteger f8987y = new AtomicInteger(0);

    /* renamed from: B */
    private final AtomicInteger f8956B = new AtomicInteger(0);

    /* renamed from: d */
    final AtomicBoolean f8966d = new AtomicBoolean(false);

    /* renamed from: e */
    final AtomicBoolean f8967e = new AtomicBoolean(false);

    /* renamed from: H */
    private String f8962H = "ダウンロード";

    @Override // com.bytedance.sdk.openadsdk.p260g.InterfaceC3072d
    /* renamed from: a */
    public void mo13827a(boolean z, JSONArray jSONArray) {
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        m13796a(3);
        super.onCreate(bundle);
        if (!C2926l.m15963e()) {
            finish();
            return;
        }
        try {
            C2985o.m16724a(this);
        } catch (Throwable unused) {
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        try {
            setContentView(m13798b());
            Intent intent = getIntent();
            int intExtra = intent.getIntExtra("sdk_version", 1);
            this.f8975m = intent.getStringExtra("adid");
            this.f8976n = intent.getStringExtra("log_extra");
            this.f8978p = intent.getIntExtra("source", -1);
            String stringExtra = intent.getStringExtra("url");
            this.f8982t = stringExtra;
            m13800b(4);
            String stringExtra2 = intent.getStringExtra("web_title");
            this.f8979q = intent.getStringExtra("event_tag");
            this.f8984v = intent.getStringExtra("gecko_id");
            if (C3136b.m18071c()) {
                String stringExtra3 = intent.getStringExtra(TTAdConstant.MULTI_PROCESS_MATERIALMETA);
                if (stringExtra3 != null) {
                    try {
                        this.f8980r = C2855b.m15447a(new JSONObject(stringExtra3));
                    } catch (Exception e2) {
                        C2528l.m13483c("TTAD.LandingPageAct", "TTLandingPageActivity - onCreate MultiGlobalInfo : ", e2);
                    }
                }
            } else {
                this.f8980r = C2989s.m16792a().m16798b();
                C2989s.m16792a().m16802f();
            }
            if (this.f8980r == null) {
                finish();
                return;
            }
            this.f8957C = C2985o.m16727d().mo16919v();
            m13806e();
            if (!TextUtils.isEmpty(this.f8984v)) {
                this.f8985w = C3050b.m17628a().m17637b();
                int m17633a = C3050b.m17628a().m17633a(this.f8985w, this.f8984v);
                this.f8988z = m17633a;
                this.f8955A = m17633a > 0 ? 2 : 0;
            }
            this.f8971i = this;
            if (this.f8968f != null) {
                C3039c.m17448a(this).m17451a(false).m17453b(false).m17452a(this.f8968f.getWebView());
            }
            SSWebView sSWebView = this.f8968f;
            if (sSWebView != null && sSWebView.getWebView() != null) {
                this.f8963a = new C2732j(this.f8980r, this.f8968f.getWebView(), new InterfaceC2731i() { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.1
                    @Override // com.bytedance.sdk.openadsdk.p221b.InterfaceC2731i
                    /* renamed from: a */
                    public void mo13828a(int i2) {
                        C2703c.a.m14250a(TTLandingPageActivity.this.f8988z, TTLandingPageActivity.this.f8987y.get(), TTLandingPageActivity.this.f8956B.get(), TTLandingPageActivity.this.f8986x.get() - TTLandingPageActivity.this.f8956B.get(), TTLandingPageActivity.this.f8980r, "landingpage", i2);
                    }
                }, this.f8955A).m14396a(true);
            }
            m13808f();
            this.f8968f.setLandingPage(true);
            this.f8968f.setTag("landingpage");
            this.f8968f.setMaterialMeta(this.f8980r.mo16284aJ());
            this.f8968f.setWebViewClient(new C3041e(this.f8971i, this.f8977o, this.f8975m, this.f8963a, true) { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.11
                @Override // com.bytedance.sdk.openadsdk.core.widget.p256a.C3041e, android.webkit.WebViewClient
                public void onPageFinished(WebView webView, String str) {
                    super.onPageFinished(webView, str);
                    try {
                        if (TTLandingPageActivity.this.f8974l != null && !TTLandingPageActivity.this.isFinishing()) {
                            TTLandingPageActivity.this.f8974l.setVisibility(8);
                        }
                    } catch (Throwable unused2) {
                    }
                    if (TTLandingPageActivity.this.f8960F != null) {
                        TTLandingPageActivity.this.f8960F.m14470b();
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.p256a.C3041e, android.webkit.WebViewClient
                public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
                    try {
                        if (!TextUtils.isEmpty(TTLandingPageActivity.this.f8984v)) {
                            TTLandingPageActivity.this.f8986x.incrementAndGet();
                            WebResourceResponseModel m17634a = C3050b.m17628a().m17634a(TTLandingPageActivity.this.f8985w, TTLandingPageActivity.this.f8984v, str);
                            if (m17634a != null && m17634a.getWebResourceResponse() != null) {
                                TTLandingPageActivity.this.f8956B.incrementAndGet();
                                C2528l.m13477b("TTAD.LandingPageAct", "GeckoLog: hit++");
                                return m17634a.getWebResourceResponse();
                            }
                            if (m17634a != null && m17634a.getMsg() == 2) {
                                TTLandingPageActivity.this.f8987y.incrementAndGet();
                            }
                            return super.shouldInterceptRequest(webView, str);
                        }
                        return super.shouldInterceptRequest(webView, str);
                    } catch (Throwable th) {
                        C2528l.m13483c("TTAD.LandingPageAct", "shouldInterceptRequest url error", th);
                        return super.shouldInterceptRequest(webView, str);
                    }
                }
            });
            SSWebView sSWebView2 = this.f8968f;
            if (sSWebView2 != null) {
                sSWebView2.setUserAgentString(C3177l.m18433a(sSWebView2.getWebView(), intExtra));
            }
            SSWebView sSWebView3 = this.f8968f;
            if (sSWebView3 != null) {
                sSWebView3.setMixedContentMode(0);
            }
            C2703c.m14208a(this.f8980r, "landingpage", this.f8955A);
            C3180o.m18445a(this.f8968f, stringExtra);
            this.f8968f.setWebChromeClient(new C3040d(this.f8977o, this.f8963a) { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.12
                @Override // com.bytedance.sdk.openadsdk.core.widget.p256a.C3040d, android.webkit.WebChromeClient
                public void onProgressChanged(WebView webView, int i2) {
                    super.onProgressChanged(webView, i2);
                    if (TTLandingPageActivity.this.f8960F != null) {
                        TTLandingPageActivity.this.f8960F.m14467a(i2);
                    }
                    if (TTLandingPageActivity.this.f8957C) {
                        if (TTLandingPageActivity.this.f8958D != null) {
                            TTLandingPageActivity.this.f8958D.m14558a(i2);
                        }
                        if (TTLandingPageActivity.this.f8959E == null || i2 != 100) {
                            return;
                        }
                        TTLandingPageActivity.this.f8959E.m14542a(webView);
                        return;
                    }
                    if (TTLandingPageActivity.this.f8974l == null || TTLandingPageActivity.this.isFinishing()) {
                        return;
                    }
                    if (i2 != 100 || !TTLandingPageActivity.this.f8974l.isShown()) {
                        TTLandingPageActivity.this.f8974l.setProgress(i2);
                    } else {
                        TTLandingPageActivity.this.f8974l.setVisibility(8);
                    }
                }
            });
            if (this.f8968f.getWebView() != null) {
                if (this.f8957C) {
                    this.f8968f.getWebView().setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.13

                        /* renamed from: a */
                        float f8993a = 0.0f;

                        @Override // android.view.View.OnTouchListener
                        public boolean onTouch(View view, MotionEvent motionEvent) {
                            if (TTLandingPageActivity.this.f8963a != null) {
                                TTLandingPageActivity.this.f8963a.m14398a(motionEvent.getActionMasked());
                            }
                            if (motionEvent.getAction() == 0) {
                                this.f8993a = motionEvent.getY();
                            }
                            if (motionEvent.getAction() == 2) {
                                float y = motionEvent.getY();
                                float f2 = this.f8993a;
                                if (y - f2 > 8.0f) {
                                    if (TTLandingPageActivity.this.f8958D != null) {
                                        TTLandingPageActivity.this.f8958D.m14557a();
                                    }
                                    if (TTLandingPageActivity.this.f8959E != null) {
                                        TTLandingPageActivity.this.f8959E.m14541a();
                                    }
                                    return false;
                                }
                                if (y - f2 < -8.0f) {
                                    if (TTLandingPageActivity.this.f8958D != null) {
                                        TTLandingPageActivity.this.f8958D.m14559b();
                                    }
                                    if (TTLandingPageActivity.this.f8959E != null) {
                                        TTLandingPageActivity.this.f8959E.m14543b();
                                    }
                                }
                            }
                            return false;
                        }
                    });
                } else {
                    this.f8968f.getWebView().setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.14
                        @Override // android.view.View.OnTouchListener
                        public boolean onTouch(View view, MotionEvent motionEvent) {
                            if (TTLandingPageActivity.this.f8963a == null) {
                                return false;
                            }
                            TTLandingPageActivity.this.f8963a.m14398a(motionEvent.getActionMasked());
                            return false;
                        }
                    });
                }
            }
            this.f8968f.setDownloadListener(new DownloadListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.15
                @Override // android.webkit.DownloadListener
                public void onDownloadStart(String str, String str2, String str3, String str4, long j2) {
                    if (TTLandingPageActivity.this.f8981s != null) {
                        TTLandingPageActivity.this.f8981s.mo18514d();
                    }
                }
            });
            TextView textView = this.f8970h;
            if (textView != null) {
                if (TextUtils.isEmpty(stringExtra2)) {
                    stringExtra2 = C2535s.m13523a(this, "tt_web_title_default");
                }
                textView.setText(stringExtra2);
            }
            m13802c();
            C2703c.a.m14252a(SystemClock.elapsedRealtime() - elapsedRealtime, this.f8980r, "landingpage", this.f8985w, this.f8984v);
        } catch (Throwable unused2) {
            finish();
        }
    }

    /* renamed from: b */
    private View m13798b() {
        PAGFrameLayout pAGFrameLayout = new PAGFrameLayout(this);
        PAGLinearLayout pAGLinearLayout = new PAGLinearLayout(this);
        pAGLinearLayout.setOrientation(1);
        pAGFrameLayout.addView(pAGLinearLayout, new FrameLayout.LayoutParams(-1, -1));
        PangleViewStub pangleViewStub = new PangleViewStub(this, new PangleViewStub.InterfaceC2743a() { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.16
            @Override // com.bytedance.sdk.openadsdk.common.PangleViewStub.InterfaceC2743a
            /* renamed from: a */
            public View mo13829a(Context context) {
                return new LandingPageBrowserTitleBar(context);
            }
        });
        pangleViewStub.setId(C3174i.f13109Y);
        pAGLinearLayout.addView(pangleViewStub, new LinearLayout.LayoutParams(-1, C3165ad.m18372b(this, 44.0f)));
        PangleViewStub pangleViewStub2 = new PangleViewStub(this, new PangleViewStub.InterfaceC2743a() { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.17
            @Override // com.bytedance.sdk.openadsdk.common.PangleViewStub.InterfaceC2743a
            /* renamed from: a */
            public View mo13829a(Context context) {
                return new LandingPageBrowserTitleBarForDark(context);
            }
        });
        pangleViewStub2.setId(C3174i.f13110Z);
        pAGLinearLayout.addView(pangleViewStub2, new LinearLayout.LayoutParams(-1, C3165ad.m18372b(this, 44.0f)));
        PangleViewStub pangleViewStub3 = new PangleViewStub(this, new PangleViewStub.InterfaceC2743a() { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.18
            @Override // com.bytedance.sdk.openadsdk.common.PangleViewStub.InterfaceC2743a
            /* renamed from: a */
            public View mo13829a(Context context) {
                return new LandingPageBrowserNewTitleBar(context);
            }
        });
        pangleViewStub3.setId(C3174i.f13138aa);
        pAGLinearLayout.addView(pangleViewStub3, new LinearLayout.LayoutParams(-1, C3165ad.m18372b(this, 44.0f)));
        PAGFrameLayout pAGFrameLayout2 = new PAGFrameLayout(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0);
        layoutParams.weight = 1.0f;
        pAGLinearLayout.addView(pAGFrameLayout2, layoutParams);
        SSWebView sSWebView = new SSWebView(this);
        sSWebView.setId(C3174i.f13099O);
        pAGFrameLayout2.addView(sSWebView, new FrameLayout.LayoutParams(-1, -1));
        PangleViewStub pangleViewStub4 = new PangleViewStub(this, new PangleViewStub.InterfaceC2743a() { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.2
            @Override // com.bytedance.sdk.openadsdk.common.PangleViewStub.InterfaceC2743a
            /* renamed from: a */
            public View mo13829a(Context context) {
                return new LandingPageBrowserDownloadButton(context);
            }
        });
        pangleViewStub4.setId(C3174i.f13107W);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2);
        layoutParams2.gravity = 81;
        pAGFrameLayout2.addView(pangleViewStub4, layoutParams2);
        PAGProgressBar pAGProgressBar = new PAGProgressBar(this, null, R.style.Widget.ProgressBar.Horizontal);
        pAGProgressBar.setId(C3174i.f13139ab);
        pAGProgressBar.setProgress(1);
        pAGProgressBar.setVisibility(8);
        pAGProgressBar.setProgressDrawable(C2535s.m13528c(this, "tt_browser_progress_style"));
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, C3165ad.m18372b(this, 3.0f));
        layoutParams3.gravity = 49;
        pAGFrameLayout2.addView(pAGProgressBar, layoutParams3);
        PangleViewStub pangleViewStub5 = new PangleViewStub(this, new PangleViewStub.InterfaceC2743a() { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.3
            @Override // com.bytedance.sdk.openadsdk.common.PangleViewStub.InterfaceC2743a
            /* renamed from: a */
            public View mo13829a(Context context) {
                return new LandingPageBrowserNewBottomBar(context);
            }
        });
        pangleViewStub5.setId(C3174i.f13108X);
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-1, C3165ad.m18372b(this, 44.0f));
        layoutParams4.gravity = 80;
        pAGFrameLayout2.addView(pangleViewStub5, layoutParams4);
        LandingPageLoadingLayout landingPageLoadingLayout = new LandingPageLoadingLayout(this);
        landingPageLoadingLayout.setId(520093721);
        pAGFrameLayout.addView(landingPageLoadingLayout, new FrameLayout.LayoutParams(-1, -1));
        return pAGFrameLayout;
    }

    /* renamed from: a */
    private void m13796a(int i2) {
        if (i2 == 1 || Build.VERSION.SDK_INT == 26) {
            return;
        }
        if (Build.VERSION.SDK_INT == 27) {
            try {
                setRequestedOrientation(i2);
            } catch (Throwable unused) {
            }
        } else {
            setRequestedOrientation(i2);
        }
    }

    /* renamed from: c */
    private void m13802c() {
        AbstractC2944q abstractC2944q = this.f8980r;
        if (abstractC2944q == null || abstractC2944q.mo16238M() != 4) {
            return;
        }
        PangleViewStub pangleViewStub = this.f8972j;
        if (pangleViewStub != null) {
            pangleViewStub.setVisibility(0);
        }
        Button button = (Button) findViewById(C3174i.f13150am);
        this.f8973k = button;
        if (button != null) {
            m13797a(m13803d());
            if (this.f8981s == null) {
                this.f8981s = C3195d.m18516a(this, this.f8980r, TextUtils.isEmpty(this.f8979q) ? C3164ac.m18290b(this.f8978p) : this.f8979q);
            }
            C2856a c2856a = new C2856a(this, this.f8980r, this.f8979q, this.f8978p);
            c2856a.m15468a(false);
            this.f8973k.setOnClickListener(c2856a);
            this.f8973k.setOnTouchListener(c2856a);
            c2856a.m15472c(true);
            c2856a.m15485a(this.f8981s);
        }
    }

    /* renamed from: d */
    private String m13803d() {
        AbstractC2944q abstractC2944q = this.f8980r;
        if (abstractC2944q != null && !TextUtils.isEmpty(abstractC2944q.mo16249X())) {
            this.f8962H = this.f8980r.mo16249X();
        }
        return this.f8962H;
    }

    /* renamed from: a */
    private void m13797a(final String str) {
        Button button;
        if (TextUtils.isEmpty(str) || (button = this.f8973k) == null) {
            return;
        }
        button.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.4
            @Override // java.lang.Runnable
            public void run() {
                if (TTLandingPageActivity.this.f8973k == null || TTLandingPageActivity.this.isFinishing()) {
                    return;
                }
                TTLandingPageActivity.this.f8973k.setText(str);
            }
        });
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        m13802c();
    }

    /* renamed from: e */
    private void m13806e() {
        this.f8968f = (SSWebView) findViewById(C3174i.f13099O);
        this.f8972j = (PangleViewStub) findViewById(C3174i.f13107W);
        PangleViewStub pangleViewStub = (PangleViewStub) findViewById(C3174i.f13109Y);
        PangleViewStub pangleViewStub2 = (PangleViewStub) findViewById(C3174i.f13110Z);
        LandingPageLoadingLayout landingPageLoadingLayout = (LandingPageLoadingLayout) findViewById(520093721);
        this.f8960F = landingPageLoadingLayout;
        if (landingPageLoadingLayout != null) {
            landingPageLoadingLayout.m14469a(this.f8980r, this.f8979q, true);
            this.f8960F.m14466a();
        }
        if (this.f8957C) {
            PangleViewStub pangleViewStub3 = (PangleViewStub) findViewById(C3174i.f13138aa);
            PangleViewStub pangleViewStub4 = (PangleViewStub) findViewById(C3174i.f13108X);
            pangleViewStub3.setVisibility(0);
            pangleViewStub4.setVisibility(0);
            RelativeLayout relativeLayout = (RelativeLayout) findViewById(C3174i.f13140ac);
            LinearLayout linearLayout = (LinearLayout) findViewById(C3174i.f13145ah);
            C2761i c2761i = new C2761i(this, relativeLayout, this.f8980r);
            this.f8958D = c2761i;
            ImageView m14560c = c2761i.m14560c();
            this.f8969g = m14560c;
            m14560c.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.5
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    TTLandingPageActivity.this.finish();
                }
            });
            this.f8959E = new C2759g(this, linearLayout, this.f8968f, this.f8980r, "landingpage");
            return;
        }
        int m15937m = C2922h.m15900b().m15937m();
        if (m15937m != 0) {
            if (m15937m == 1 && pangleViewStub2 != null) {
                pangleViewStub2.setVisibility(0);
            }
        } else if (pangleViewStub != null) {
            pangleViewStub.setVisibility(0);
        }
        ImageView imageView = (ImageView) findViewById(520093720);
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.6
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (TTLandingPageActivity.this.f8968f != null) {
                        if (TTLandingPageActivity.this.f8968f.m13595e()) {
                            TTLandingPageActivity.this.f8968f.m13596f();
                        } else if (TTLandingPageActivity.this.m13810g()) {
                            TTLandingPageActivity.this.onBackPressed();
                        } else {
                            TTLandingPageActivity.this.finish();
                        }
                    }
                }
            });
        }
        ImageView imageView2 = (ImageView) findViewById(520093716);
        this.f8969g = imageView2;
        if (imageView2 != null) {
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.7
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    TTLandingPageActivity.this.finish();
                }
            });
        }
        this.f8970h = (TextView) findViewById(C3174i.f13152ao);
        PAGProgressBar pAGProgressBar = (PAGProgressBar) findViewById(C3174i.f13139ab);
        this.f8974l = pAGProgressBar;
        pAGProgressBar.setVisibility(0);
        TextView textView = (TextView) findViewById(C3174i.f13151an);
        textView.setText(C2535s.m13523a(C2985o.m16723a(), "tt_reward_feedback"));
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.8
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                TTLandingPageActivity.this.m13826a();
            }
        });
    }

    /* renamed from: f */
    private void m13808f() {
        C3046x c3046x = new C3046x(this);
        this.f8977o = c3046x;
        c3046x.m17580b(this.f8968f).m17590d(this.f8975m).m17594e(this.f8976n).m17559a(this.f8980r).m17579b(this.f8978p).m17553a(this.f8980r.mo16230H()).m17597f(this.f8980r.mo16335bb()).m17556a(this.f8968f).m17586c("landingpage").m17563a(this);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        C3046x c3046x = this.f8977o;
        if (c3046x != null) {
            c3046x.m17605k();
        }
        C2732j c2732j = this.f8963a;
        if (c2732j != null) {
            c2732j.m14416g();
        }
        if (this.f8961G) {
            return;
        }
        this.f8961G = true;
        m13796a(4);
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        C2732j c2732j = this.f8963a;
        if (c2732j != null) {
            c2732j.m14417h();
        }
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        C3046x c3046x = this.f8977o;
        if (c3046x != null) {
            c3046x.m17606l();
        }
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        if (m13810g() && !this.f8983u.getAndSet(true)) {
            m13812h();
            m13800b(0);
        } else {
            try {
                super.onBackPressed();
            } catch (Throwable th) {
                C2528l.m13487d("TTAD.LandingPageAct", "onBackPressed: ", th.getMessage());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public boolean m13810g() {
        return !TextUtils.isEmpty(this.f8982t) && this.f8982t.contains("__luban_sdk");
    }

    /* renamed from: b */
    private void m13800b(final int i2) {
        if (this.f8969g == null || !m13810g()) {
            return;
        }
        C3162aa.m18253a(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.9
            @Override // java.lang.Runnable
            public void run() {
                C3165ad.m18358a((View) TTLandingPageActivity.this.f8969g, i2);
            }
        });
    }

    /* renamed from: h */
    private void m13812h() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("isBackIntercept", true);
            this.f8977o.mo17576a("temai_back_event", jSONObject);
        } catch (Exception unused) {
        }
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        SSWebView sSWebView;
        super.onDestroy();
        C2732j c2732j = this.f8963a;
        if (c2732j != null && (sSWebView = this.f8968f) != null) {
            c2732j.m14405a(sSWebView);
        }
        try {
            if (getWindow() != null) {
                ((ViewGroup) getWindow().getDecorView()).removeAllViews();
            }
        } catch (Throwable unused) {
        }
        SSWebView sSWebView2 = this.f8968f;
        if (sSWebView2 != null) {
            C2854aa.m15438a(sSWebView2.getWebView());
        }
        this.f8968f = null;
        C3046x c3046x = this.f8977o;
        if (c3046x != null) {
            c3046x.m17607m();
        }
        C2732j c2732j2 = this.f8963a;
        if (c2732j2 != null) {
            c2732j2.m14411c(true);
        }
        if (!TextUtils.isEmpty(this.f8984v)) {
            C2703c.a.m14251a(this.f8956B.get(), this.f8986x.get(), this.f8980r);
        }
        C3050b.m17628a().m17635a(this.f8985w);
    }

    /* renamed from: a */
    protected void m13826a() {
        if (isFinishing()) {
            return;
        }
        if (this.f8967e.get()) {
            m13815j();
            return;
        }
        if (this.f8964b == null) {
            m13814i();
        }
        this.f8964b.m14484a();
    }

    /* renamed from: i */
    private void m13814i() {
        try {
            if (this.f8964b == null) {
                TTAdDislikeDialog tTAdDislikeDialog = new TTAdDislikeDialog(this.f8971i, this.f8980r);
                this.f8964b = tTAdDislikeDialog;
                tTAdDislikeDialog.setCallback(new TTAdDislikeDialog.InterfaceC2750a() { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.10
                    @Override // com.bytedance.sdk.openadsdk.common.TTAdDislikeDialog.InterfaceC2750a
                    /* renamed from: c */
                    public void mo13744c(View view) {
                    }

                    @Override // com.bytedance.sdk.openadsdk.common.TTAdDislikeDialog.InterfaceC2750a
                    /* renamed from: a */
                    public void mo13742a(View view) {
                        TTLandingPageActivity.this.f8966d.set(true);
                    }

                    @Override // com.bytedance.sdk.openadsdk.common.TTAdDislikeDialog.InterfaceC2750a
                    /* renamed from: b */
                    public void mo13743b(View view) {
                        TTLandingPageActivity.this.f8966d.set(false);
                    }

                    @Override // com.bytedance.sdk.openadsdk.common.TTAdDislikeDialog.InterfaceC2750a
                    /* renamed from: a */
                    public void mo13741a(int i2, FilterWord filterWord) {
                        if (TTLandingPageActivity.this.f8967e.get() || filterWord == null || filterWord.hasSecondOptions()) {
                            return;
                        }
                        TTLandingPageActivity.this.f8967e.set(true);
                        TTLandingPageActivity.this.m13818k();
                    }
                });
            }
            FrameLayout frameLayout = (FrameLayout) findViewById(R.id.content);
            frameLayout.addView(this.f8964b);
            if (this.f8965c == null) {
                TTAdDislikeToast tTAdDislikeToast = new TTAdDislikeToast(this.f8971i);
                this.f8965c = tTAdDislikeToast;
                frameLayout.addView(tTAdDislikeToast);
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: j */
    private void m13815j() {
        TTAdDislikeToast tTAdDislikeToast = this.f8965c;
        if (tTAdDislikeToast == null) {
            return;
        }
        tTAdDislikeToast.m14495a(TTAdDislikeToast.getDislikeTip());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k */
    public void m13818k() {
        TTAdDislikeToast tTAdDislikeToast;
        if (isFinishing() || (tTAdDislikeToast = this.f8965c) == null) {
            return;
        }
        tTAdDislikeToast.m14495a(TTAdDislikeToast.getDislikeSendTip());
    }

    @Override // android.app.Activity
    protected void onStart() {
        super.onStart();
        C3168c.m18410a(this, this.f8980r);
    }
}
