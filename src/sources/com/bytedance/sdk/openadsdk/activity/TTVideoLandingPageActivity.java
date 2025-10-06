package com.bytedance.sdk.openadsdk.activity;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.DownloadListener;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1928a;
import com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1929b;
import com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c;
import com.bykv.p106vk.openvk.preload.falconx.loader.ILoader;
import com.bykv.p106vk.openvk.preload.geckox.model.WebResourceResponseModel;
import com.bytedance.sdk.component.adexpress.p165c.C2166a;
import com.bytedance.sdk.component.p179d.EnumC2413t;
import com.bytedance.sdk.component.p179d.EnumC2414u;
import com.bytedance.sdk.component.p179d.InterfaceC2404k;
import com.bytedance.sdk.component.p179d.InterfaceC2408o;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.component.utils.C2531o;
import com.bytedance.sdk.component.utils.C2535s;
import com.bytedance.sdk.component.utils.C2538v;
import com.bytedance.sdk.component.widget.SSWebView;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.common.PangleViewStub;
import com.bytedance.sdk.openadsdk.core.C2854aa;
import com.bytedance.sdk.openadsdk.core.C2855b;
import com.bytedance.sdk.openadsdk.core.C2926l;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.core.C2989s;
import com.bytedance.sdk.openadsdk.core.C3046x;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.p240b.C2856a;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.C3029c;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView;
import com.bytedance.sdk.openadsdk.core.widget.CornerIV;
import com.bytedance.sdk.openadsdk.core.widget.p256a.C3039c;
import com.bytedance.sdk.openadsdk.core.widget.p256a.C3040d;
import com.bytedance.sdk.openadsdk.core.widget.p256a.C3041e;
import com.bytedance.sdk.openadsdk.multipro.C3136b;
import com.bytedance.sdk.openadsdk.multipro.p275b.C3137a;
import com.bytedance.sdk.openadsdk.multipro.p277d.C3141a;
import com.bytedance.sdk.openadsdk.p221b.C2703c;
import com.bytedance.sdk.openadsdk.p221b.C2729g;
import com.bytedance.sdk.openadsdk.p221b.C2732j;
import com.bytedance.sdk.openadsdk.p221b.InterfaceC2731i;
import com.bytedance.sdk.openadsdk.p257d.C3050b;
import com.bytedance.sdk.openadsdk.p259f.C3065b;
import com.bytedance.sdk.openadsdk.p259f.C3067d;
import com.bytedance.sdk.openadsdk.p260g.InterfaceC3072d;
import com.bytedance.sdk.openadsdk.p268k.C3105c;
import com.bytedance.sdk.openadsdk.utils.C3162aa;
import com.bytedance.sdk.openadsdk.utils.C3164ac;
import com.bytedance.sdk.openadsdk.utils.C3165ad;
import com.bytedance.sdk.openadsdk.utils.C3168c;
import com.bytedance.sdk.openadsdk.utils.C3174i;
import com.bytedance.sdk.openadsdk.utils.C3177l;
import com.bytedance.sdk.openadsdk.utils.C3180o;
import com.com.bytedance.overseas.sdk.p280a.C3195d;
import com.com.bytedance.overseas.sdk.p280a.InterfaceC3194c;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public abstract class TTVideoLandingPageActivity extends TTBaseActivity implements InterfaceC3072d {

    /* renamed from: A */
    protected Button f9105A;

    /* renamed from: B */
    protected InterfaceC3194c f9106B;

    /* renamed from: D */
    protected String f9108D;

    /* renamed from: I */
    protected int f9113I;

    /* renamed from: J */
    protected C3137a f9114J;

    /* renamed from: K */
    protected C2732j f9115K;

    /* renamed from: N */
    protected String f9118N;

    /* renamed from: P */
    private ILoader f9120P;

    /* renamed from: T */
    private int f9124T;

    /* renamed from: U */
    private int f9125U;

    /* renamed from: a */
    protected SSWebView f9128a;

    /* renamed from: b */
    protected ImageView f9129b;

    /* renamed from: c */
    protected ImageView f9130c;

    /* renamed from: d */
    protected TextView f9131d;

    /* renamed from: e */
    protected Context f9132e;

    /* renamed from: f */
    protected int f9133f;

    /* renamed from: g */
    protected String f9134g;

    /* renamed from: h */
    protected String f9135h;

    /* renamed from: i */
    protected C3046x f9136i;

    /* renamed from: j */
    protected int f9137j;

    /* renamed from: k */
    protected FrameLayout f9138k;

    /* renamed from: m */
    protected NativeVideoTsView f9140m;

    /* renamed from: n */
    protected long f9141n;

    /* renamed from: o */
    protected AbstractC2944q f9142o;

    /* renamed from: u */
    protected RelativeLayout f9148u;

    /* renamed from: v */
    protected TextView f9149v;

    /* renamed from: w */
    protected CornerIV f9150w;

    /* renamed from: x */
    protected TextView f9151x;

    /* renamed from: y */
    protected TextView f9152y;

    /* renamed from: z */
    protected PangleViewStub f9153z;

    /* renamed from: l */
    protected int f9139l = -1;

    /* renamed from: p */
    protected int f9143p = 0;

    /* renamed from: q */
    protected int f9144q = 0;

    /* renamed from: r */
    protected int f9145r = 0;

    /* renamed from: s */
    protected int f9146s = 0;

    /* renamed from: t */
    protected String f9147t = "ダウンロード";

    /* renamed from: C */
    protected boolean f9107C = false;

    /* renamed from: E */
    protected boolean f9109E = false;

    /* renamed from: F */
    protected boolean f9110F = true;

    /* renamed from: G */
    protected boolean f9111G = false;

    /* renamed from: H */
    protected String f9112H = null;

    /* renamed from: L */
    protected AtomicBoolean f9116L = new AtomicBoolean(true);

    /* renamed from: M */
    protected JSONArray f9117M = null;

    /* renamed from: Q */
    private final AtomicInteger f9121Q = new AtomicInteger(0);

    /* renamed from: R */
    private final AtomicInteger f9122R = new AtomicInteger(0);

    /* renamed from: S */
    private final AtomicInteger f9123S = new AtomicInteger(0);

    /* renamed from: O */
    protected C2856a f9119O = null;

    /* renamed from: V */
    private final InterfaceC1930c.b f9126V = new InterfaceC1930c.b() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.11
        @Override // com.bykv.p106vk.openvk.component.video.api.p124d.InterfaceC1930c.b
        /* renamed from: a */
        public void mo10671a(boolean z) {
            TTVideoLandingPageActivity.this.f9107C = z;
            if (TTVideoLandingPageActivity.this.isFinishing()) {
                return;
            }
            if (z) {
                C3165ad.m18358a((View) TTVideoLandingPageActivity.this.f9128a, 8);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) TTVideoLandingPageActivity.this.f9138k.getLayoutParams();
                TTVideoLandingPageActivity.this.f9144q = marginLayoutParams.leftMargin;
                TTVideoLandingPageActivity.this.f9143p = marginLayoutParams.topMargin;
                TTVideoLandingPageActivity.this.f9145r = marginLayoutParams.width;
                TTVideoLandingPageActivity.this.f9146s = marginLayoutParams.height;
                marginLayoutParams.width = -1;
                marginLayoutParams.height = -1;
                marginLayoutParams.topMargin = 0;
                marginLayoutParams.leftMargin = 0;
                TTVideoLandingPageActivity.this.f9138k.setLayoutParams(marginLayoutParams);
                return;
            }
            C3165ad.m18358a((View) TTVideoLandingPageActivity.this.f9128a, 0);
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) TTVideoLandingPageActivity.this.f9138k.getLayoutParams();
            marginLayoutParams2.width = TTVideoLandingPageActivity.this.f9145r;
            marginLayoutParams2.height = TTVideoLandingPageActivity.this.f9146s;
            marginLayoutParams2.leftMargin = TTVideoLandingPageActivity.this.f9144q;
            marginLayoutParams2.topMargin = TTVideoLandingPageActivity.this.f9143p;
            TTVideoLandingPageActivity.this.f9138k.setLayoutParams(marginLayoutParams2);
        }
    };

    /* renamed from: W */
    private final C2538v.a f9127W = new C2538v.a() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.2
        @Override // com.bytedance.sdk.component.utils.C2538v.a
        /* renamed from: a */
        public void mo13560a(Context context, Intent intent, boolean z, final int i2) {
            C3162aa.m18253a(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.2.1
                @Override // java.lang.Runnable
                public void run() {
                    m13931a(i2);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m13931a(int i2) {
            if (TTVideoLandingPageActivity.this.f9113I == 0 && i2 != 0 && TTVideoLandingPageActivity.this.f9128a != null && TTVideoLandingPageActivity.this.f9112H != null) {
                TTVideoLandingPageActivity.this.f9128a.m13589a_(TTVideoLandingPageActivity.this.f9112H);
            }
            if (TTVideoLandingPageActivity.this.f9140m != null && TTVideoLandingPageActivity.this.f9140m.getNativeVideoController() != null && !TTVideoLandingPageActivity.this.f9109E && TTVideoLandingPageActivity.this.f9113I != i2) {
                ((C3029c) TTVideoLandingPageActivity.this.f9140m.getNativeVideoController()).m17349d(i2);
            }
            TTVideoLandingPageActivity.this.f9113I = i2;
        }
    };

    /* renamed from: a */
    protected abstract View mo13920a();

    /* renamed from: e */
    protected abstract boolean mo13924e();

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (!C2926l.m15963e()) {
            finish();
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        try {
            getWindow().addFlags(16777216);
        } catch (Throwable unused) {
        }
        try {
            C2985o.m16724a(this);
        } catch (Throwable unused2) {
        }
        this.f9113I = C2531o.m13509c(getApplicationContext());
        try {
            setContentView(mo13920a());
            this.f9132e = this;
            Intent intent = getIntent();
            this.f9133f = intent.getIntExtra("sdk_version", 1);
            this.f9134g = intent.getStringExtra("adid");
            this.f9135h = intent.getStringExtra("log_extra");
            this.f9137j = intent.getIntExtra("source", -1);
            this.f9112H = intent.getStringExtra("url");
            String stringExtra = intent.getStringExtra("web_title");
            this.f9108D = intent.getStringExtra("event_tag");
            this.f9118N = intent.getStringExtra("gecko_id");
            this.f9111G = intent.getBooleanExtra("video_is_auto_play", true);
            if (bundle != null && bundle.getLong("video_play_position") > 0) {
                this.f9141n = bundle.getLong("video_play_position", 0L);
            }
            String stringExtra2 = intent.getStringExtra(TTAdConstant.MULTI_PROCESS_DATA);
            if (C3136b.m18071c()) {
                String stringExtra3 = intent.getStringExtra(TTAdConstant.MULTI_PROCESS_MATERIALMETA);
                if (stringExtra3 != null) {
                    try {
                        this.f9142o = C2855b.m15447a(new JSONObject(stringExtra3));
                    } catch (Exception unused3) {
                    }
                }
                AbstractC2944q abstractC2944q = this.f9142o;
                if (abstractC2944q != null) {
                    this.f9139l = abstractC2944q.mo16304ad();
                }
            } else {
                AbstractC2944q m16798b = C2989s.m16792a().m16798b();
                this.f9142o = m16798b;
                if (m16798b != null) {
                    this.f9139l = m16798b.mo16304ad();
                }
                C2989s.m16792a().m16802f();
            }
            if (this.f9142o == null) {
                finish();
                return;
            }
            if (!TextUtils.isEmpty(this.f9118N)) {
                this.f9120P = C3050b.m17628a().m17637b();
                int m17633a = C3050b.m17628a().m17633a(this.f9120P, this.f9118N);
                this.f9124T = m17633a;
                this.f9125U = m17633a > 0 ? 2 : 0;
            }
            if (stringExtra2 != null) {
                try {
                    this.f9114J = C3137a.m18072a(new JSONObject(stringExtra2));
                } catch (Exception unused4) {
                }
                C3137a c3137a = this.f9114J;
                if (c3137a != null) {
                    this.f9141n = c3137a.f12967g;
                }
            }
            if (bundle != null) {
                String string = bundle.getString("material_meta");
                if (this.f9142o == null) {
                    try {
                        this.f9142o = C2855b.m15447a(new JSONObject(string));
                    } catch (Throwable unused5) {
                    }
                }
                long j2 = bundle.getLong("video_play_position");
                if (j2 > 0) {
                    this.f9141n = j2;
                }
            }
            mo13922c();
            mo13928i();
            m13914m();
            m13905a(4);
            if (this.f9128a != null) {
                C3039c.m17448a(this.f9132e).m17451a(true).m17453b(false).m17452a(this.f9128a.getWebView());
                C2732j m14396a = new C2732j(this.f9142o, this.f9128a.getWebView(), new InterfaceC2731i() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.1
                    @Override // com.bytedance.sdk.openadsdk.p221b.InterfaceC2731i
                    /* renamed from: a */
                    public void mo13828a(int i2) {
                        C2703c.a.m14250a(TTVideoLandingPageActivity.this.f9124T, TTVideoLandingPageActivity.this.f9123S.get(), TTVideoLandingPageActivity.this.f9122R.get(), TTVideoLandingPageActivity.this.f9121Q.get() - TTVideoLandingPageActivity.this.f9122R.get(), TTVideoLandingPageActivity.this.f9142o, "landingpage_split_screen", i2);
                    }
                }, this.f9125U).m14396a(true);
                this.f9115K = m14396a;
                m14396a.m14407a("landingpage_split_screen");
            }
            SSWebView sSWebView = this.f9128a;
            if (sSWebView != null) {
                sSWebView.setLandingPage(true);
                this.f9128a.setTag("landingpage_split_screen");
                this.f9128a.setMaterialMeta(this.f9142o.mo16284aJ());
                this.f9128a.setWebViewClient(new C3041e(this.f9132e, this.f9136i, this.f9134g, this.f9115K, true) { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.4
                    @Override // com.bytedance.sdk.openadsdk.core.widget.p256a.C3041e, android.webkit.WebViewClient
                    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
                        try {
                            if (!TextUtils.isEmpty(TTVideoLandingPageActivity.this.f9118N)) {
                                TTVideoLandingPageActivity.this.f9121Q.incrementAndGet();
                                WebResourceResponseModel m17634a = C3050b.m17628a().m17634a(TTVideoLandingPageActivity.this.f9120P, TTVideoLandingPageActivity.this.f9118N, str);
                                if (m17634a != null && m17634a.getWebResourceResponse() != null) {
                                    TTVideoLandingPageActivity.this.f9122R.incrementAndGet();
                                    C2528l.m13477b("TTVideoLandingPage", "GeckoLog: hit++");
                                    return m17634a.getWebResourceResponse();
                                }
                                if (m17634a != null && m17634a.getMsg() == 2) {
                                    TTVideoLandingPageActivity.this.f9123S.incrementAndGet();
                                }
                                return super.shouldInterceptRequest(webView, str);
                            }
                            return super.shouldInterceptRequest(webView, str);
                        } catch (Throwable th) {
                            C2528l.m13483c("TTVideoLandingPage", "shouldInterceptRequest url error", th);
                            return super.shouldInterceptRequest(webView, str);
                        }
                    }
                });
                SSWebView sSWebView2 = this.f9128a;
                sSWebView2.setUserAgentString(C3177l.m18433a(sSWebView2.getWebView(), this.f9133f));
            }
            SSWebView sSWebView3 = this.f9128a;
            if (sSWebView3 != null) {
                sSWebView3.setMixedContentMode(0);
            }
            C2703c.m14208a(this.f9142o, "landingpage_split_screen", this.f9125U);
            C3180o.m18445a(this.f9128a, this.f9112H);
            this.f9128a.setWebChromeClient(new C3040d(this.f9136i, this.f9115K) { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.5
                @Override // com.bytedance.sdk.openadsdk.core.widget.p256a.C3040d, android.webkit.WebChromeClient
                public void onProgressChanged(WebView webView, int i2) {
                    super.onProgressChanged(webView, i2);
                }
            });
            this.f9128a.setDownloadListener(new DownloadListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.6
                @Override // android.webkit.DownloadListener
                public void onDownloadStart(String str, String str2, String str3, String str4, long j3) {
                    if (TTVideoLandingPageActivity.this.f9106B != null) {
                        TTVideoLandingPageActivity.this.f9106B.mo18514d();
                    }
                }
            });
            TextView textView = this.f9131d;
            if (textView != null) {
                if (TextUtils.isEmpty(stringExtra)) {
                    stringExtra = C2535s.m13523a(this, "tt_web_title_default");
                }
                textView.setText(stringExtra);
            }
            m13929j();
            mo13923d();
            m13913l();
            C2703c.a.m14252a(SystemClock.elapsedRealtime() - elapsedRealtime, this.f9142o, "landingpage_split_screen", this.f9120P, this.f9118N);
        } catch (Throwable unused6) {
            finish();
        }
    }

    /* renamed from: l */
    private void m13913l() {
        AbstractC2944q abstractC2944q = this.f9142o;
        if (abstractC2944q == null || abstractC2944q.mo16238M() != 4) {
            return;
        }
        this.f9153z.setVisibility(0);
        Button button = (Button) findViewById(C3174i.f13150am);
        this.f9105A = button;
        if (button != null) {
            m13907a(m13921b());
            this.f9105A.setOnClickListener(this.f9119O);
            this.f9105A.setOnTouchListener(this.f9119O);
        }
    }

    /* renamed from: b */
    protected String m13921b() {
        AbstractC2944q abstractC2944q = this.f9142o;
        if (abstractC2944q != null && !TextUtils.isEmpty(abstractC2944q.mo16249X())) {
            this.f9147t = this.f9142o.mo16249X();
        }
        return this.f9147t;
    }

    /* renamed from: a */
    private void m13907a(final String str) {
        Button button;
        if (TextUtils.isEmpty(str) || (button = this.f9105A) == null) {
            return;
        }
        button.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.7
            @Override // java.lang.Runnable
            public void run() {
                if (TTVideoLandingPageActivity.this.f9105A == null || TTVideoLandingPageActivity.this.isFinishing()) {
                    return;
                }
                TTVideoLandingPageActivity.this.f9105A.setText(str);
            }
        });
    }

    /* renamed from: c */
    protected void mo13922c() {
        this.f9153z = (PangleViewStub) findViewById(C3174i.f13107W);
        this.f9128a = (SSWebView) findViewById(C3174i.f13099O);
        ImageView imageView = (ImageView) findViewById(520093720);
        this.f9129b = imageView;
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.8
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (TTVideoLandingPageActivity.this.f9128a != null) {
                        if (!TTVideoLandingPageActivity.this.f9128a.m13595e()) {
                            if (TTVideoLandingPageActivity.this.m13918q()) {
                                TTVideoLandingPageActivity.this.onBackPressed();
                                return;
                            } else {
                                C2703c.m14220a(TTVideoLandingPageActivity.this.f9142o, "embeded_ad", "detail_back", TTVideoLandingPageActivity.this.m13925f(), TTVideoLandingPageActivity.this.m13926g(), (TTVideoLandingPageActivity.this.f9140m == null || TTVideoLandingPageActivity.this.f9140m.getNativeVideoController() == null) ? null : C3164ac.m18278a(TTVideoLandingPageActivity.this.f9142o, TTVideoLandingPageActivity.this.f9140m.getNativeVideoController().mo10655f(), TTVideoLandingPageActivity.this.f9140m.getNativeVideoController().mo10661l()), (C2729g) null);
                                TTVideoLandingPageActivity.this.finish();
                                return;
                            }
                        }
                        TTVideoLandingPageActivity.this.f9128a.m13596f();
                    }
                }
            });
        }
        NativeVideoTsView nativeVideoTsView = this.f9140m;
        if (nativeVideoTsView != null) {
            nativeVideoTsView.setIsAutoPlay(this.f9111G);
        }
        ImageView imageView2 = (ImageView) findViewById(C3174i.f13093I);
        this.f9130c = imageView2;
        if (imageView2 != null) {
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.9
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (TTVideoLandingPageActivity.this.f9140m != null) {
                        C2703c.m14220a(TTVideoLandingPageActivity.this.f9142o, "embeded_ad", "detail_skip", TTVideoLandingPageActivity.this.m13925f(), TTVideoLandingPageActivity.this.m13926g(), TTVideoLandingPageActivity.this.f9140m.getNativeVideoController() != null ? C3164ac.m18278a(TTVideoLandingPageActivity.this.f9142o, TTVideoLandingPageActivity.this.f9140m.getNativeVideoController().mo10655f(), TTVideoLandingPageActivity.this.f9140m.getNativeVideoController().mo10661l()) : null, (C2729g) null);
                    }
                    TTVideoLandingPageActivity.this.finish();
                }
            });
        }
        this.f9131d = (TextView) findViewById(C3174i.f13152ao);
        this.f9138k = (FrameLayout) findViewById(C3174i.f13092H);
        this.f9148u = (RelativeLayout) findViewById(C3174i.f13094J);
        this.f9149v = (TextView) findViewById(C3174i.f13096L);
        this.f9151x = (TextView) findViewById(C3174i.f13097M);
        this.f9152y = (TextView) findViewById(C3174i.f13098N);
        this.f9150w = (CornerIV) findViewById(C3174i.f13095K);
        m13927h();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        m13913l();
    }

    /* renamed from: d */
    protected void mo13923d() {
        if (mo13924e()) {
            try {
                NativeVideoTsView nativeVideoTsView = new NativeVideoTsView(this.f9132e, this.f9142o, true, null);
                this.f9140m = nativeVideoTsView;
                if (nativeVideoTsView.getNativeVideoController() != null) {
                    this.f9140m.getNativeVideoController().mo10641a(false);
                }
                if (this.f9109E) {
                    this.f9138k.setVisibility(0);
                    this.f9138k.removeAllViews();
                    this.f9138k.addView(this.f9140m);
                    this.f9140m.m17220b(true);
                } else {
                    if (!this.f9111G) {
                        this.f9141n = 0L;
                    }
                    if (this.f9114J != null && this.f9140m.getNativeVideoController() != null) {
                        this.f9140m.getNativeVideoController().mo10645b(this.f9114J.f12967g);
                        this.f9140m.getNativeVideoController().mo10649c(this.f9114J.f12965e);
                        this.f9140m.setIsQuiet(C2985o.m16727d().mo16881c(String.valueOf(this.f9142o.mo16300aZ())));
                    }
                    if (this.f9140m.m17219a(this.f9141n, this.f9110F, this.f9109E)) {
                        this.f9138k.setVisibility(0);
                        this.f9138k.removeAllViews();
                        this.f9138k.addView(this.f9140m);
                    }
                    if (this.f9140m.getNativeVideoController() != null) {
                        this.f9140m.getNativeVideoController().mo10641a(false);
                        this.f9140m.getNativeVideoController().mo10638a(this.f9126V);
                    }
                }
                String m16133a = this.f9142o.mo16242Q().get(0).m16133a();
                C3067d.m17705a().mo12590a(m16133a).mo12670a(this.f9142o.mo16242Q().get(0).m16137b()).mo12678b(this.f9142o.mo16242Q().get(0).m16140c()).mo12682d(C3165ad.m18387d(C2985o.m16723a())).mo12680c(C3165ad.m18382c(C2985o.m16723a())).mo12675a(EnumC2414u.BITMAP).mo12669a(new C3065b(this.f9142o, m16133a, new InterfaceC2408o<Bitmap>() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.10
                    @Override // com.bytedance.sdk.component.p179d.InterfaceC2408o
                    /* renamed from: a */
                    public void mo12075a(int i2, String str, Throwable th) {
                    }

                    @Override // com.bytedance.sdk.component.p179d.InterfaceC2408o
                    /* renamed from: a */
                    public void mo12076a(InterfaceC2404k<Bitmap> interfaceC2404k) {
                        try {
                            new AsyncTaskC2631a(interfaceC2404k.mo12690b(), TTVideoLandingPageActivity.this.f9140m.getNativeVideoController().mo10662m()).execute(new Void[0]);
                        } catch (Exception unused) {
                        }
                    }
                }), EnumC2413t.IO);
                this.f9140m.findViewById(520093726).setOnTouchListener(null);
                this.f9140m.findViewById(520093726).setOnClickListener(null);
            } catch (Exception e2) {
                C2528l.m13490e("TTVideoLandingPage", e2.getMessage());
                if (this.f9140m == null) {
                    ApmHelper.reportCustomError("mNativeVideoTsView is null", "FUNCTION EXCEPTION", e2);
                }
            }
            if (this.f9113I == 0) {
                try {
                    Toast.makeText(this, C2535s.m13526b(this, "tt_no_network"), 0).show();
                } catch (Throwable unused) {
                }
            }
        }
    }

    /* renamed from: f */
    protected long m13925f() {
        NativeVideoTsView nativeVideoTsView = this.f9140m;
        if (nativeVideoTsView == null || nativeVideoTsView.getNativeVideoController() == null) {
            return 0L;
        }
        return this.f9140m.getNativeVideoController().mo10657h();
    }

    /* renamed from: g */
    protected int m13926g() {
        NativeVideoTsView nativeVideoTsView = this.f9140m;
        if (nativeVideoTsView == null || nativeVideoTsView.getNativeVideoController() == null) {
            return 0;
        }
        return this.f9140m.getNativeVideoController().mo10659j();
    }

    /* renamed from: h */
    protected void m13927h() {
        String mo16237L;
        AbstractC2944q abstractC2944q = this.f9142o;
        if (abstractC2944q == null || abstractC2944q.mo16238M() != 4) {
            return;
        }
        C3165ad.m18358a((View) this.f9148u, 0);
        if (!TextUtils.isEmpty(this.f9142o.mo16247V())) {
            mo16237L = this.f9142o.mo16247V();
        } else if (!TextUtils.isEmpty(this.f9142o.mo16248W())) {
            mo16237L = this.f9142o.mo16248W();
        } else {
            mo16237L = !TextUtils.isEmpty(this.f9142o.mo16237L()) ? this.f9142o.mo16237L() : "";
        }
        if (this.f9142o.mo16239N() != null && this.f9142o.mo16239N().m16133a() != null) {
            C3165ad.m18358a((View) this.f9150w, 0);
            C3165ad.m18358a((View) this.f9149v, 4);
            C3105c.m17819a().m17822a(this.f9142o.mo16239N(), this.f9150w, this.f9142o);
        } else if (!TextUtils.isEmpty(mo16237L)) {
            C3165ad.m18358a((View) this.f9150w, 4);
            C3165ad.m18358a((View) this.f9149v, 0);
            this.f9149v.setText(mo16237L.substring(0, 1));
        }
        if (!TextUtils.isEmpty(this.f9142o.mo16249X())) {
            this.f9152y.setText(this.f9142o.mo16249X());
        }
        if (!TextUtils.isEmpty(mo16237L)) {
            this.f9151x.setText(mo16237L);
        }
        C3165ad.m18358a((View) this.f9151x, 0);
        C3165ad.m18358a((View) this.f9152y, 0);
    }

    /* renamed from: i */
    public void mo13928i() {
        AbstractC2944q abstractC2944q = this.f9142o;
        if (abstractC2944q == null) {
            return;
        }
        this.f9106B = C3195d.m18516a(this, abstractC2944q, this.f9108D);
        C2856a c2856a = new C2856a(this, this.f9142o, this.f9108D, this.f9137j);
        this.f9119O = c2856a;
        c2856a.m15468a(false);
        this.f9119O.m15472c(true);
        this.f9152y.setOnClickListener(this.f9119O);
        this.f9152y.setOnTouchListener(this.f9119O);
        this.f9119O.m15485a(this.f9106B);
    }

    /* renamed from: m */
    private void m13914m() {
        C3046x c3046x = new C3046x(this);
        this.f9136i = c3046x;
        c3046x.m17580b(this.f9128a).m17590d(this.f9134g).m17594e(this.f9135h).m17579b(this.f9137j).m17559a(this.f9142o).m17553a(this.f9142o.mo16230H()).m17556a(this.f9128a).m17586c("landingpage_split_screen").m17597f(this.f9142o.mo16335bb());
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        NativeVideoTsView nativeVideoTsView;
        if (this.f9107C && (nativeVideoTsView = this.f9140m) != null && nativeVideoTsView.getNativeVideoController() != null) {
            ((InterfaceC1928a) this.f9140m.getNativeVideoController()).mo10627e(null, null);
            this.f9107C = false;
        } else if (m13918q() && !this.f9116L.getAndSet(true)) {
            m13919r();
            m13905a(0);
        } else {
            super.onBackPressed();
        }
    }

    @Override // android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        AbstractC2944q abstractC2944q = this.f9142o;
        bundle.putString("material_meta", abstractC2944q != null ? abstractC2944q.mo16315ao().toString() : null);
        bundle.putLong("video_play_position", this.f9141n);
        bundle.putBoolean("is_complete", this.f9109E);
        long j2 = this.f9141n;
        NativeVideoTsView nativeVideoTsView = this.f9140m;
        if (nativeVideoTsView != null && nativeVideoTsView.getNativeVideoController() != null) {
            j2 = this.f9140m.getNativeVideoController().mo10653e();
        }
        bundle.putLong("video_play_position", j2);
        super.onSaveInstanceState(bundle);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        if (!this.f9110F) {
            m13915n();
        }
        this.f9110F = false;
        C3046x c3046x = this.f9136i;
        if (c3046x != null) {
            c3046x.m17605k();
        }
        C2732j c2732j = this.f9115K;
        if (c2732j != null) {
            c2732j.m14416g();
        }
    }

    /* renamed from: n */
    private void m13915n() {
        NativeVideoTsView nativeVideoTsView = this.f9140m;
        if (nativeVideoTsView == null || nativeVideoTsView.getNativeVideoController() == null || m13917p()) {
            return;
        }
        this.f9140m.m17228m();
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        C3046x c3046x = this.f9136i;
        if (c3046x != null) {
            c3046x.m17606l();
        }
        m13916o();
        NativeVideoTsView nativeVideoTsView = this.f9140m;
        if (nativeVideoTsView == null || nativeVideoTsView.getNativeVideoController() == null) {
            return;
        }
        m13906a(this.f9140m.getNativeVideoController());
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        C2732j c2732j = this.f9115K;
        if (c2732j != null) {
            c2732j.m14417h();
        }
    }

    /* renamed from: a */
    private void m13906a(InterfaceC1930c interfaceC1930c) {
        boolean z = true;
        if (!this.f9109E && !interfaceC1930c.mo10664o()) {
            z = false;
        }
        this.f9109E = z;
        C3141a.m18102a("sp_multi_native_video_data", "key_video_is_update_flag", (Boolean) true);
        C3141a.m18102a("sp_multi_native_video_data", "key_video_isfromvideodetailpage", (Boolean) true);
        C3141a.m18102a("sp_multi_native_video_data", "key_native_video_complete", Boolean.valueOf(this.f9109E));
        C3141a.m18105a("sp_multi_native_video_data", "key_video_current_play_position", Long.valueOf(interfaceC1930c.mo10653e()));
        C3141a.m18105a("sp_multi_native_video_data", "key_video_total_play_duration", Long.valueOf(interfaceC1930c.mo10657h() + interfaceC1930c.mo10655f()));
        C3141a.m18105a("sp_multi_native_video_data", "key_video_duration", Long.valueOf(interfaceC1930c.mo10657h()));
    }

    /* renamed from: o */
    private void m13916o() {
        if (this.f9140m == null || m13917p()) {
            return;
        }
        this.f9140m.m17228m();
    }

    /* renamed from: p */
    private boolean m13917p() {
        NativeVideoTsView nativeVideoTsView = this.f9140m;
        if (nativeVideoTsView == null || nativeVideoTsView.getNativeVideoController() == null) {
            return true;
        }
        return this.f9140m.getNativeVideoController().mo10664o();
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        m13930k();
        try {
            if (getWindow() != null) {
                ((ViewGroup) getWindow().getDecorView()).removeAllViews();
            }
            this.f9142o.mo16368e(false);
        } catch (Throwable unused) {
        }
        SSWebView sSWebView = this.f9128a;
        if (sSWebView != null) {
            C2854aa.m15438a(sSWebView.getWebView());
        }
        this.f9128a = null;
        C3046x c3046x = this.f9136i;
        if (c3046x != null) {
            c3046x.m17607m();
        }
        NativeVideoTsView nativeVideoTsView = this.f9140m;
        if (nativeVideoTsView != null && nativeVideoTsView.getNativeVideoController() != null) {
            this.f9140m.getNativeVideoController().mo10651d();
        }
        this.f9140m = null;
        this.f9142o = null;
        C2732j c2732j = this.f9115K;
        if (c2732j != null) {
            c2732j.m14411c(true);
        }
        if (!TextUtils.isEmpty(this.f9118N)) {
            C2703c.a.m14251a(this.f9122R.get(), this.f9121Q.get(), this.f9142o);
        }
        C3050b.m17628a().m17635a(this.f9120P);
    }

    /* renamed from: j */
    protected void m13929j() {
        C2538v.m13553a(this.f9127W, this.f9132e);
    }

    /* renamed from: k */
    protected void m13930k() {
        try {
            C2538v.m13552a(this.f9127W);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q */
    public boolean m13918q() {
        return !TextUtils.isEmpty(this.f9112H) && this.f9112H.contains("__luban_sdk");
    }

    /* renamed from: a */
    private void m13905a(final int i2) {
        if (this.f9130c == null || !m13918q()) {
            return;
        }
        C3162aa.m18253a(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.3
            @Override // java.lang.Runnable
            public void run() {
                C3165ad.m18358a((View) TTVideoLandingPageActivity.this.f9130c, i2);
            }
        });
    }

    /* renamed from: r */
    private void m13919r() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("isBackIntercept", true);
            this.f9136i.mo17576a("temai_back_event", jSONObject);
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.openadsdk.p260g.InterfaceC3072d
    /* renamed from: a */
    public void mo13827a(boolean z, JSONArray jSONArray) {
        if (!z || jSONArray == null || jSONArray.length() <= 0) {
            return;
        }
        this.f9117M = jSONArray;
    }

    /* renamed from: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity$a */
    private static class AsyncTaskC2631a extends AsyncTask<Void, Void, Drawable> {

        /* renamed from: a */
        private final Bitmap f9169a;

        /* renamed from: b */
        private final WeakReference<InterfaceC1929b> f9170b;

        private AsyncTaskC2631a(Bitmap bitmap, InterfaceC1929b interfaceC1929b) {
            this.f9169a = bitmap;
            this.f9170b = new WeakReference<>(interfaceC1929b);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Drawable doInBackground(Void... voidArr) {
            try {
                Bitmap m11553a = C2166a.m11553a(C2985o.m16723a(), this.f9169a, 25);
                if (m11553a == null) {
                    return null;
                }
                return new BitmapDrawable(C2985o.m16723a().getResources(), m11553a);
            } catch (Throwable th) {
                C2528l.m13490e("TTVideoLandingPage", th.getMessage());
                return null;
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Drawable drawable) {
            WeakReference<InterfaceC1929b> weakReference;
            if (drawable == null || (weakReference = this.f9170b) == null || weakReference.get() == null) {
                return;
            }
            this.f9170b.get().mo10630a(drawable);
        }
    }

    @Override // android.app.Activity
    protected void onStart() {
        super.onStart();
        C3168c.m18410a(this, this.f9142o);
    }
}
