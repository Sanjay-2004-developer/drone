package com.bytedance.sdk.openadsdk.component.reward.a;

import android.R;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.webkit.DownloadListener;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import androidx.core.app.NotificationCompat;
import com.bykv.vk.openvk.preload.falconx.loader.ILoader;
import com.bykv.vk.openvk.preload.geckox.model.WebResourceResponseModel;
import com.bytedance.sdk.component.adexpress.c.f;
import com.bytedance.sdk.component.widget.SSWebView;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.b.c;
import com.bytedance.sdk.openadsdk.core.aa;
import com.bytedance.sdk.openadsdk.core.b.b;
import com.bytedance.sdk.openadsdk.core.b.c;
import com.bytedance.sdk.openadsdk.core.model.o;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.model.t;
import com.bytedance.sdk.openadsdk.core.x;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.ac;
import com.bytedance.sdk.openadsdk.utils.ad;
import com.ironsource.sdk.constants.a;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: RewardFullWebViewManager.java */
/* loaded from: classes2.dex */
public class m implements com.bytedance.sdk.openadsdk.i.g {
    private long A;
    private com.bytedance.sdk.openadsdk.common.f F;
    private boolean G;
    private final com.bytedance.sdk.openadsdk.component.reward.a.a H;
    private com.bytedance.sdk.openadsdk.core.widget.a.e J;
    private boolean K;
    private boolean L;
    private boolean M;
    private boolean N;
    private long P;
    private int R;
    private int S;
    private String T;
    private ILoader U;
    private String Y;

    /* renamed from: a, reason: collision with root package name */
    x f5357a;

    /* renamed from: b, reason: collision with root package name */
    x f5358b;

    /* renamed from: d, reason: collision with root package name */
    protected String f5360d;

    /* renamed from: e, reason: collision with root package name */
    com.bytedance.sdk.openadsdk.b.j f5361e;

    /* renamed from: h, reason: collision with root package name */
    protected com.bytedance.sdk.openadsdk.b.c.e f5364h;

    /* renamed from: j, reason: collision with root package name */
    private final q f5366j;

    /* renamed from: k, reason: collision with root package name */
    private final String f5367k;

    /* renamed from: l, reason: collision with root package name */
    private int f5368l;

    /* renamed from: m, reason: collision with root package name */
    private final boolean f5369m;

    /* renamed from: n, reason: collision with root package name */
    private int f5370n;

    /* renamed from: o, reason: collision with root package name */
    private int f5371o;

    /* renamed from: p, reason: collision with root package name */
    private SSWebView f5372p;

    /* renamed from: q, reason: collision with root package name */
    private SSWebView f5373q;
    private boolean t;
    private boolean u;
    private boolean v;
    private View w;
    private View x;
    private float y;
    private float z;

    /* renamed from: c, reason: collision with root package name */
    protected boolean f5359c = true;

    /* renamed from: r, reason: collision with root package name */
    private boolean f5374r = false;

    /* renamed from: s, reason: collision with root package name */
    private final AtomicBoolean f5375s = new AtomicBoolean(true);

    /* renamed from: f, reason: collision with root package name */
    int f5362f = 0;

    /* renamed from: g, reason: collision with root package name */
    String f5363g = "";

    /* renamed from: i, reason: collision with root package name */
    boolean f5365i = false;
    private SparseArray<c.a> B = new SparseArray<>();
    private boolean C = true;
    private float D = -1.0f;
    private float E = -1.0f;
    private boolean I = false;
    private long O = -1;
    private volatile int Q = 0;
    private volatile int V = 0;
    private volatile int W = 0;
    private long X = 0;
    private int Z = -1;

    /* compiled from: RewardFullWebViewManager.java */
    public interface d {
        void a(WebView webView, int i2);

        void a(WebView webView, String str);

        void a(WebView webView, String str, Bitmap bitmap);
    }

    public void x() {
    }

    static /* synthetic */ int l(m mVar) {
        int i2 = mVar.V;
        mVar.V = i2 + 1;
        return i2;
    }

    static /* synthetic */ int n(m mVar) {
        int i2 = mVar.W;
        mVar.W = i2 + 1;
        return i2;
    }

    static /* synthetic */ int o(m mVar) {
        int i2 = mVar.Q;
        mVar.Q = i2 + 1;
        return i2;
    }

    public m(com.bytedance.sdk.openadsdk.component.reward.a.a aVar) {
        this.H = aVar;
        this.f5366j = aVar.f5216a;
        this.f5367k = aVar.f5222g;
        this.f5369m = aVar.f5221f;
    }

    public void a() {
        if (this.v) {
            return;
        }
        this.v = true;
        this.f5368l = this.H.f5225j;
        this.f5370n = this.H.f5227l;
        this.f5371o = this.H.f5228m;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        b();
        this.X = SystemClock.elapsedRealtime() - elapsedRealtime;
    }

    void b() {
        com.bytedance.sdk.openadsdk.common.f fVar;
        this.w = this.H.V.findViewById(R.id.content);
        boolean z = this.H.f5234s;
        this.G = z;
        if (z && (fVar = this.F) != null) {
            this.f5372p = fVar.d();
        } else {
            SSWebView sSWebView = (SSWebView) this.H.V.findViewById(com.bytedance.sdk.openadsdk.utils.i.f7730n);
            this.f5372p = sSWebView;
            if (sSWebView != null && !q.a(this.f5366j)) {
                this.f5372p.c_();
            } else {
                ad.a((View) this.f5372p, 8);
            }
        }
        SSWebView sSWebView2 = (SSWebView) this.H.V.findViewById(com.bytedance.sdk.openadsdk.utils.i.f7731o);
        this.f5373q = sSWebView2;
        if (sSWebView2 != null && t.b(this.f5366j)) {
            this.f5373q.c_();
            this.f5373q.setDisplayZoomControls(false);
        } else {
            ad.a((View) this.f5373q, 8);
        }
        SSWebView sSWebView3 = this.f5372p;
        if (sSWebView3 != null) {
            sSWebView3.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.a.m.1
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public void onGlobalLayout() {
                    if (m.this.f5372p == null || m.this.f5372p.getViewTreeObserver() == null) {
                        return;
                    }
                    m.this.f5372p.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    int measuredWidth = m.this.f5372p.getMeasuredWidth();
                    int measuredHeight = m.this.f5372p.getMeasuredHeight();
                    if (m.this.f5372p.getVisibility() == 0) {
                        m.this.a(measuredWidth, measuredHeight);
                    }
                }
            });
        }
        SSWebView sSWebView4 = this.f5373q;
        if (sSWebView4 != null) {
            sSWebView4.setLandingPage(true);
            this.f5373q.setTag(t.b(this.f5366j) ? this.f5367k : "landingpage_endcard");
            this.f5373q.setWebViewClient(new SSWebView.a());
            this.f5373q.setMaterialMeta(this.f5366j.aJ());
        }
    }

    public void a(String str, final com.bytedance.sdk.openadsdk.core.video.c.b bVar) {
        a(str, new d() { // from class: com.bytedance.sdk.openadsdk.component.reward.a.m.8
            @Override // com.bytedance.sdk.openadsdk.component.reward.a.m.d
            public void a(WebView webView, String str2) {
                if (m.this.H.V.isFinishing()) {
                    return;
                }
                m.this.H.I.f(m.this.p());
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.a.m.d
            public void a(WebView webView, String str2, Bitmap bitmap) {
                if (m.this.I || !t.k(m.this.H.f5216a)) {
                    return;
                }
                m.this.I = true;
                m.this.H.I.a(m.this.H.f5230o, m.this.H.f5216a, m.this.H.V.o());
                if (!t.c(m.this.f5366j)) {
                    m.this.H.X.sendEmptyMessageDelayed(600, m.this.H.I.j() * 1000);
                }
                m.this.H.I.g();
                m.this.H.V.b();
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.a.m.d
            public void a(WebView webView, int i2) {
                try {
                    if (!t.k(m.this.H.f5216a) || !m.this.H.f5216a.aQ() || m.this.H.V.isFinishing()) {
                        if (!m.this.H.f5234s || m.this.H.P == null) {
                            return;
                        }
                        m.this.H.P.a(webView, i2);
                        return;
                    }
                    m.this.H.I.c(i2);
                } catch (Exception unused) {
                }
            }
        });
        if (t.k(this.H.f5216a)) {
            a(this.f5373q);
            this.H.I.a(new DownloadListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.a.m.9
                @Override // android.webkit.DownloadListener
                public void onDownloadStart(String str2, String str3, String str4, String str5, long j2) {
                    m.this.H.H.b();
                    com.bytedance.sdk.openadsdk.core.video.c.b bVar2 = bVar;
                    if (bVar2 != null) {
                        bVar2.r();
                    }
                }
            });
        }
        this.H.I.a(this.H.f5232q);
        a(new DownloadListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.a.m.10
            @Override // android.webkit.DownloadListener
            public void onDownloadStart(String str2, String str3, String str4, String str5, long j2) {
                m.this.H.H.b();
                com.bytedance.sdk.openadsdk.core.video.c.b bVar2 = bVar;
                if (bVar2 != null) {
                    bVar2.r();
                }
            }
        });
    }

    public void a(Boolean bool, com.bytedance.sdk.openadsdk.i.e eVar, String str) {
        if (this.f5372p == null) {
            return;
        }
        HashMap hashMap = new HashMap();
        if (t.b(this.f5366j)) {
            hashMap.put("click_scence", 3);
        } else {
            hashMap.put("click_scence", 2);
        }
        this.f5364h = K();
        this.f5357a = new x(this.H.V);
        String bb = this.f5366j.bb();
        this.f5357a.b(this.f5372p).a(this.f5366j).d(this.f5366j.Y()).e(this.f5366j.ac()).b(bool.booleanValue() ? 7 : 5).a(new b(this.f5372p)).f(bb).a(this.f5372p).c(o() ? "landingpage_endcard" : str).a(hashMap).a(this.f5364h).a(new com.bytedance.sdk.openadsdk.core.widget.b() { // from class: com.bytedance.sdk.openadsdk.component.reward.a.m.11
            @Override // com.bytedance.sdk.openadsdk.core.widget.b
            public void a() {
                if (m.this.J != null) {
                    m.this.J.a();
                }
            }
        });
        HashMap hashMap2 = new HashMap();
        if (t.c(this.f5366j)) {
            hashMap2.put("click_scence", 2);
        }
        x xVar = new x(this.H.V);
        this.f5358b = xVar;
        x f2 = xVar.b(this.f5373q).a(this.f5366j).d(this.f5366j.Y()).e(this.f5366j.ac()).b(bool.booleanValue() ? 7 : 5).a(new b(this.f5373q)).a(this.f5373q).f(bb);
        if (o()) {
            str = "landingpage_endcard";
        }
        f2.c(str).a(hashMap2).a(this.f5364h).a(new com.bytedance.sdk.openadsdk.core.widget.b() { // from class: com.bytedance.sdk.openadsdk.component.reward.a.m.13
            @Override // com.bytedance.sdk.openadsdk.core.widget.b
            public void a() {
                if (m.this.J != null) {
                    m.this.J.a();
                }
            }
        }).a(new x.a() { // from class: com.bytedance.sdk.openadsdk.component.reward.a.m.12
            @Override // com.bytedance.sdk.openadsdk.core.x.a
            public void a() {
                m.this.K = true;
                m.this.H.X.removeMessages(600);
                m.this.H.R.d(false);
                m.this.H.D.set(true);
                m.this.H.Y.p();
                com.bytedance.sdk.component.utils.l.b("TTAD.RFWVM", "onOverlayRendFinish: hasClicked=" + m.this.f5366j.bj());
                if (m.this.f5366j.bj() || !ac.h(t.a(m.this.f5366j))) {
                    return;
                }
                View j2 = m.this.H.T.j();
                View.OnClickListener onClickListener = (View.OnClickListener) j2.getTag(j2.getId());
                if (onClickListener != null) {
                    a aVar = new a(m.this.H, j2, onClickListener);
                    j2.setOnClickListener(aVar);
                    j2.setOnTouchListener(aVar);
                }
            }
        });
        this.f5357a.a(new c(this.f5372p));
        this.f5358b.a(new c(this.f5373q));
        this.f5357a.a(this.H.T.j()).a(this.H.f5232q).a(eVar).a(this.H.I.o()).a(new com.bytedance.sdk.openadsdk.i.b() { // from class: com.bytedance.sdk.openadsdk.component.reward.a.m.14
            @Override // com.bytedance.sdk.openadsdk.i.b
            public void a(boolean z, int i2, String str2) {
                if (z) {
                    m.this.H.I.c();
                }
                if (!q.b(m.this.H.f5216a) || t.b(m.this.H.f5216a)) {
                    return;
                }
                com.bytedance.sdk.component.utils.l.b("TTAD.RFWVM", "TimeTrackLog report from js " + z);
                m.this.a(z, i2, str2);
            }

            @Override // com.bytedance.sdk.openadsdk.i.b
            public void a() {
                m.this.N = true;
                m.this.H.T.j().performClick();
            }
        });
        this.f5357a.f(this.L);
        this.f5358b.a(this.H.T.j()).a(new com.bytedance.sdk.openadsdk.i.b() { // from class: com.bytedance.sdk.openadsdk.component.reward.a.m.15
            @Override // com.bytedance.sdk.openadsdk.i.b
            public void a(boolean z, int i2, String str2) {
            }

            @Override // com.bytedance.sdk.openadsdk.i.b
            public void a() {
                m.this.N = true;
                m.this.H.T.j().performClick();
            }
        });
    }

    public boolean c() {
        return this.N;
    }

    public boolean d() {
        return this.M;
    }

    public void a(int i2, int i3) {
        if (this.f5357a == null || this.H.V.isFinishing()) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("width", i2);
            jSONObject.put("height", i3);
            this.f5357a.a("resize", jSONObject);
        } catch (Exception e2) {
            Log.e("TTAD.RFWVM", "", e2);
        }
    }

    public void a(boolean z) {
        this.f5359c = z;
    }

    public void e() {
        q qVar = this.f5366j;
        if (qVar != null && !qVar.bu() && this.U == null && o()) {
            this.T = this.f5366j.af();
            this.U = com.bytedance.sdk.openadsdk.d.b.a().b();
            int a2 = com.bytedance.sdk.openadsdk.d.b.a().a(this.U, this.T);
            this.R = a2;
            this.S = a2 > 0 ? 2 : 0;
            if (!TextUtils.isEmpty(this.T)) {
                c.a.a(this.X, this.f5366j, "landingpage_endcard", this.U, this.T);
            }
        }
        if ((!TextUtils.isEmpty(this.f5360d) && this.f5360d.contains("play.google.com/store")) || o.d(this.f5366j)) {
            this.f5365i = true;
            return;
        }
        if (this.f5372p == null || !this.f5359c || TextUtils.isEmpty(this.f5360d) || q.a(this.f5366j)) {
            return;
        }
        String str = this.f5360d + "&is_pre_render=1";
        com.bytedance.sdk.component.utils.l.b("TTAD.RFWVM", "preLoadEndCard: " + str);
        com.bytedance.sdk.openadsdk.b.j jVar = this.f5361e;
        if (jVar != null) {
            jVar.d();
        }
        com.bytedance.sdk.openadsdk.utils.o.a(this.f5372p, str);
    }

    public void f() {
        com.bykv.vk.openvk.component.video.api.c.b K = this.f5366j.K();
        if (K == null) {
            return;
        }
        String l2 = K.l();
        this.Y = l2;
        if (TextUtils.isEmpty(l2)) {
            return;
        }
        this.Y = a(this.Y, this.f5366j, this.f5368l, this.f5371o, this.f5370n);
        this.f5373q.setWebViewClient(new com.bytedance.sdk.openadsdk.core.widget.a.e(com.bytedance.sdk.openadsdk.core.o.a(), this.f5358b, this.f5366j.Y(), this.f5361e, this.f5366j.G() || t.b(this.f5366j)) { // from class: com.bytedance.sdk.openadsdk.component.reward.a.m.2
            @Override // com.bytedance.sdk.openadsdk.core.widget.a.e, android.webkit.WebViewClient
            public void onReceivedError(WebView webView, int i2, String str, String str2) {
                if (m.this.a(str2)) {
                    return;
                }
                m.this.u = false;
                m.this.f5362f = i2;
                m.this.f5363g = str;
                if (m.this.f5364h != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        if (Build.VERSION.SDK_INT >= 23) {
                            jSONObject.put("code", i2);
                            jSONObject.put(NotificationCompat.CATEGORY_MESSAGE, str);
                        }
                        m.this.f5364h.a(jSONObject);
                    } catch (JSONException unused) {
                    }
                }
                super.onReceivedError(webView, i2, str, str2);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.a.e, android.webkit.WebViewClient
            public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                if (webResourceRequest == null || webResourceRequest.getUrl() == null || !m.this.a(webResourceRequest.getUrl().toString())) {
                    m.this.u = false;
                    if (m.this.f5364h != null) {
                        try {
                            JSONObject jSONObject = new JSONObject();
                            if (Build.VERSION.SDK_INT >= 23 && webResourceError != null) {
                                jSONObject.put("code", webResourceError.getErrorCode());
                                jSONObject.put(NotificationCompat.CATEGORY_MESSAGE, webResourceError.getDescription());
                            }
                            m.this.f5364h.a(jSONObject);
                        } catch (JSONException unused) {
                        }
                    }
                    if (webResourceError != null) {
                        m.this.f5362f = webResourceError.getErrorCode();
                        m.this.f5363g = String.valueOf(webResourceError.getDescription());
                    }
                    if (webResourceRequest == null) {
                        return;
                    }
                    super.onReceivedError(webView, webResourceRequest, webResourceError);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.a.e, android.webkit.WebViewClient
            public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                if (webResourceRequest != null && !TextUtils.isEmpty(m.this.Y) && m.this.Y.equals(String.valueOf(webResourceRequest.getUrl()))) {
                    m.this.u = false;
                    if (webResourceResponse != null) {
                        m.this.f5362f = webResourceResponse.getStatusCode();
                        m.this.f5363g = "onReceivedHttpError";
                    }
                }
                if (m.this.f5364h != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        if (webResourceResponse != null) {
                            jSONObject.put("code", webResourceResponse.getStatusCode());
                            jSONObject.put(NotificationCompat.CATEGORY_MESSAGE, webResourceResponse.getReasonPhrase());
                        }
                        m.this.f5364h.a(jSONObject);
                    } catch (JSONException unused) {
                    }
                }
                if (webResourceRequest != null) {
                    super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.a.e, android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str) {
                super.onPageFinished(webView, str);
                if (m.this.f5364h != null) {
                    m.this.f5364h.f();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.a.e, android.webkit.WebViewClient
            public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                super.onPageStarted(webView, str, bitmap);
                if (m.this.f5364h != null) {
                    m.this.f5364h.e();
                }
            }
        });
        this.f5373q.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.a.d(this.f5358b, this.f5361e) { // from class: com.bytedance.sdk.openadsdk.component.reward.a.m.3
            @Override // com.bytedance.sdk.openadsdk.core.widget.a.d, android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView, int i2) {
                super.onProgressChanged(webView, i2);
                if (!m.this.H.f5234s || m.this.H.P == null) {
                    return;
                }
                m.this.H.P.a(webView, i2);
            }
        });
        com.bytedance.sdk.openadsdk.utils.o.a(this.f5373q, this.Y);
        this.u = true;
    }

    public void g() {
        this.f5375s.set(this.u);
        if (this.f5373q.getVisibility() == 0 && this.u) {
            J();
            return;
        }
        this.H.R.c(false);
        this.H.I.e();
        a(this.f5357a, true, false);
        b(this.f5357a, false);
        a(this.f5357a, false);
        this.f5372p.l();
        if (this.u) {
            this.f5373q.setVisibility(0);
            a(this.f5358b, this.H.f5219d, true);
            b(this.f5358b, true);
            a(this.f5358b, true);
            this.H.X.removeMessages(600);
            if (this.H.S.a(this.H.Y)) {
                return;
            }
            this.H.Y.x();
            return;
        }
        this.H.S.d();
    }

    private void J() {
        this.f5358b.a("showPlayableEndCardOverlay", (JSONObject) null);
        this.H.X.sendEmptyMessageDelayed(600, 1000L);
    }

    public SSWebView h() {
        return this.f5372p;
    }

    public SSWebView i() {
        return this.f5373q;
    }

    public x j() {
        return this.f5357a;
    }

    public x k() {
        return this.f5358b;
    }

    public com.bytedance.sdk.openadsdk.b.j l() {
        return this.f5361e;
    }

    public void m() {
        String f2 = t.f(this.f5366j);
        this.f5360d = f2;
        String a2 = a(f2, this.f5366j, this.f5368l, this.f5371o, this.f5370n);
        this.f5360d = a2;
        if (TextUtils.isEmpty(a2)) {
            return;
        }
        this.L = this.f5360d.contains("use_second_endcard=1");
    }

    private static String a(String str, q qVar, int i2, int i3, int i4) {
        String str2;
        String str3;
        float al = qVar.al();
        if (!TextUtils.isEmpty(str)) {
            if (i2 == 1) {
                if (str.contains("?")) {
                    str3 = str + a.i.f11174c;
                } else {
                    str3 = str + "?";
                }
                str = str3 + "orientation=portrait";
            }
            if (str.contains("?")) {
                str2 = str + a.i.f11174c;
            } else {
                str2 = str + "?";
            }
            str = str2 + "height=" + i3 + "&width=" + i4 + "&aspect_ratio=" + al;
        }
        return !t.b(qVar) ? com.bytedance.sdk.openadsdk.utils.d.a(str) : str;
    }

    public void n() {
        SSWebView sSWebView = this.f5372p;
        if (sSWebView != null) {
            aa.a(sSWebView.getWebView());
        }
        SSWebView sSWebView2 = this.f5373q;
        if (sSWebView2 != null) {
            aa.a(sSWebView2.getWebView());
        }
        long j2 = this.P;
        if (j2 > 0) {
            if (this.O > 0) {
                this.P = j2 + (SystemClock.elapsedRealtime() - this.O);
            }
            com.bytedance.sdk.openadsdk.b.c.a(this.H.f5216a, this.f5367k, "second_endcard_duration", (JSONObject) null, this.P);
        }
        this.f5372p = null;
        boolean z = true;
        if (this.f5364h != null && !o.c(this.f5366j)) {
            this.f5364h.a(true);
            this.f5364h.l();
        }
        x xVar = this.f5357a;
        if (xVar != null) {
            xVar.m();
        }
        x xVar2 = this.f5358b;
        if (xVar2 != null) {
            xVar2.m();
        }
        com.bytedance.sdk.openadsdk.b.j jVar = this.f5361e;
        if (jVar != null) {
            if (!this.f5366j.G() && !t.b(this.f5366j)) {
                z = false;
            }
            jVar.c(z);
        }
        DeviceUtils.AudioInfoReceiver.b(this);
    }

    public void b(int i2) {
        ad.a((View) this.f5372p, i2);
        SSWebView sSWebView = this.f5372p;
        if (sSWebView != null) {
            ad.a((View) sSWebView.getWebView(), i2);
        }
        if (this.f5372p != null && (this.f5366j.G() || t.b(this.f5366j))) {
            this.f5372p.setLandingPage(true);
            this.f5372p.setTag(t.b(this.f5366j) ? this.f5367k : "landingpage_endcard");
            this.f5372p.setMaterialMeta(this.f5366j.aJ());
        }
        if (i2 == 0 && t.c(this.f5366j)) {
            f();
        }
    }

    public void a(com.bytedance.sdk.openadsdk.common.f fVar) {
        this.F = fVar;
    }

    public void a(float f2) {
        ad.a(this.f5372p, f2);
    }

    public void b(boolean z) {
        a(this.f5357a, z);
    }

    public void a(x xVar, boolean z) {
        if (this.f5357a == null || this.H.V.isFinishing()) {
            return;
        }
        xVar.b(z);
    }

    private void a(String str, final d dVar) {
        SSWebView sSWebView;
        SSWebView sSWebView2 = this.f5372p;
        if (sSWebView2 != null && sSWebView2.getWebView() != null) {
            com.bytedance.sdk.openadsdk.b.j a2 = new com.bytedance.sdk.openadsdk.b.j(this.f5366j, this.f5372p.getWebView(), new com.bytedance.sdk.openadsdk.b.i() { // from class: com.bytedance.sdk.openadsdk.component.reward.a.m.4
                @Override // com.bytedance.sdk.openadsdk.b.i
                public void a(int i2) {
                    if (TextUtils.isEmpty(m.this.T)) {
                        return;
                    }
                    c.a.a(m.this.R, m.this.Q, m.this.W, m.this.V - m.this.W, m.this.f5366j, "landingpage_endcard", i2);
                }
            }, this.S).a(true);
            this.f5361e = a2;
            if (o()) {
                str = "landingpage_endcard";
            }
            a2.a(str);
            this.f5361e.b(this.f5367k);
            this.f5361e.b(true);
            com.bytedance.sdk.openadsdk.core.widget.a.e eVar = new com.bytedance.sdk.openadsdk.core.widget.a.e(com.bytedance.sdk.openadsdk.core.o.a(), this.f5357a, this.f5366j.Y(), this.f5361e, this.f5366j.G() || t.b(this.f5366j)) { // from class: com.bytedance.sdk.openadsdk.component.reward.a.m.5
                @Override // com.bytedance.sdk.openadsdk.core.widget.a.e, android.webkit.WebViewClient
                public WebResourceResponse shouldInterceptRequest(WebView webView, String str2) {
                    if (!t.b(m.this.f5366j)) {
                        try {
                            if (TextUtils.isEmpty(m.this.T)) {
                                return super.shouldInterceptRequest(webView, str2);
                            }
                            m.l(m.this);
                            WebResourceResponseModel a3 = com.bytedance.sdk.openadsdk.d.b.a().a(m.this.U, m.this.T, str2);
                            if (a3 != null && a3.getWebResourceResponse() != null) {
                                m.n(m.this);
                                com.bytedance.sdk.component.utils.l.b("TTAD.RFWVM", "GeckoLog: hit++");
                                return a3.getWebResourceResponse();
                            }
                            if (a3 != null && a3.getMsg() == 2) {
                                m.o(m.this);
                            }
                            return super.shouldInterceptRequest(webView, str2);
                        } catch (Throwable th) {
                            com.bytedance.sdk.component.utils.l.c("TTAD.RFWVM", "shouldInterceptRequest url error", th);
                            return super.shouldInterceptRequest(webView, str2);
                        }
                    }
                    long currentTimeMillis = System.currentTimeMillis();
                    WebResourceResponse a4 = com.bytedance.sdk.openadsdk.core.video.b.a.a().a(m.this.f5366j.K().m(), m.this.f5366j.K().l(), str2);
                    long currentTimeMillis2 = System.currentTimeMillis();
                    if (m.this.f5364h != null) {
                        f.a a5 = com.bytedance.sdk.component.adexpress.c.f.a(str2);
                        int i2 = a4 != null ? 1 : 2;
                        if (a5 == f.a.HTML) {
                            m.this.f5364h.a(str2, currentTimeMillis, currentTimeMillis2, i2);
                        } else if (a5 == f.a.JS) {
                            m.this.f5364h.b(str2, currentTimeMillis, currentTimeMillis2, i2);
                        }
                    }
                    return a4;
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.a.e, android.webkit.WebViewClient
                public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
                    try {
                        return shouldInterceptRequest(webView, webResourceRequest.getUrl().toString());
                    } catch (Throwable th) {
                        com.bytedance.sdk.component.utils.l.c("TTAD.RFWVM", "shouldInterceptRequest error1", th);
                        return super.shouldInterceptRequest(webView, webResourceRequest);
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.a.e, android.webkit.WebViewClient
                public void onReceivedError(WebView webView, int i2, String str2, String str3) {
                    Log.i("TTAD.RFWVM", "onReceivedError: description=" + str2 + "  url =" + str3);
                    if (m.this.a(str3)) {
                        return;
                    }
                    m.this.f5375s.set(false);
                    m.this.f5362f = i2;
                    m.this.f5363g = str2;
                    m.this.H.I.a(i2, str2, str3);
                    if (m.this.f5364h != null) {
                        try {
                            JSONObject jSONObject = new JSONObject();
                            if (Build.VERSION.SDK_INT >= 23) {
                                jSONObject.put("code", i2);
                                jSONObject.put(NotificationCompat.CATEGORY_MESSAGE, str2);
                            }
                            m.this.f5364h.a(jSONObject);
                        } catch (JSONException unused) {
                        }
                    }
                    super.onReceivedError(webView, i2, str2, str3);
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.a.e, android.webkit.WebViewClient
                public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                    if (webResourceError != null && webResourceRequest != null && webResourceRequest.getUrl() != null) {
                        Log.i("TTAD.RFWVM", "onReceivedError WebResourceError : description=" + ((Object) webResourceError.getDescription()) + "  url =" + webResourceRequest.getUrl().toString());
                    }
                    if (webResourceRequest == null || webResourceRequest.getUrl() == null || !m.this.a(webResourceRequest.getUrl().toString())) {
                        m.this.f5375s.set(false);
                        if (m.this.f5364h != null) {
                            try {
                                JSONObject jSONObject = new JSONObject();
                                if (Build.VERSION.SDK_INT >= 23 && webResourceError != null) {
                                    jSONObject.put("code", webResourceError.getErrorCode());
                                    jSONObject.put(NotificationCompat.CATEGORY_MESSAGE, webResourceError.getDescription());
                                }
                                m.this.f5364h.a(jSONObject);
                            } catch (JSONException unused) {
                            }
                        }
                        if (webResourceError != null) {
                            m.this.f5362f = webResourceError.getErrorCode();
                            m.this.f5363g = String.valueOf(webResourceError.getDescription());
                        }
                        if (webResourceRequest == null) {
                            return;
                        }
                        super.onReceivedError(webView, webResourceRequest, webResourceError);
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.a.e, android.webkit.WebViewClient
                public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                    m.this.H.I.a(webResourceRequest.isForMainFrame(), webResourceRequest.getUrl().toString(), webResourceResponse.getStatusCode());
                    if (webResourceRequest != null && webResourceRequest.getUrl() != null) {
                        Log.i("TTAD.RFWVM", "onReceivedHttpError:url =" + webResourceRequest.getUrl().toString());
                    }
                    if (webResourceRequest != null && !TextUtils.isEmpty(m.this.f5360d) && m.this.f5360d.equals(String.valueOf(webResourceRequest.getUrl()))) {
                        m.this.f5375s.set(false);
                        if (webResourceResponse != null) {
                            m.this.f5362f = webResourceResponse.getStatusCode();
                            m.this.f5363g = "onReceivedHttpError";
                        }
                    }
                    if (m.this.f5364h != null) {
                        try {
                            JSONObject jSONObject = new JSONObject();
                            if (webResourceResponse != null) {
                                jSONObject.put("code", webResourceResponse.getStatusCode());
                                jSONObject.put(NotificationCompat.CATEGORY_MESSAGE, webResourceResponse.getReasonPhrase());
                            }
                            m.this.f5364h.a(jSONObject);
                        } catch (JSONException unused) {
                        }
                    }
                    if (webResourceRequest != null) {
                        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.a.e, android.webkit.WebViewClient
                public void onPageFinished(WebView webView, String str2) {
                    super.onPageFinished(webView, str2);
                    m.this.t = true;
                    DeviceUtils.AudioInfoReceiver.a(m.this);
                    m.this.Z = DeviceUtils.f();
                    if (m.this.f5364h != null) {
                        m.this.f5364h.f();
                    }
                    m.this.H.I.b(str2);
                    d dVar2 = dVar;
                    if (dVar2 != null) {
                        dVar2.a(webView, str2);
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.a.e, android.webkit.WebViewClient
                public void onPageStarted(WebView webView, String str2, Bitmap bitmap) {
                    super.onPageStarted(webView, str2, bitmap);
                    if (m.this.f5364h != null) {
                        m.this.f5364h.e();
                    }
                    m.this.H.I.c(str2);
                    d dVar2 = dVar;
                    if (dVar2 != null) {
                        dVar2.a(webView, str2, bitmap);
                    }
                }
            };
            this.J = eVar;
            this.f5372p.setWebViewClient(eVar);
            this.J.a(this.f5366j);
            this.J.a(this.f5369m ? "rewarded_video" : "fullscreen_interstitial_ad");
            if (this.f5366j.G() && (sSWebView = this.f5372p) != null && sSWebView.getWebView() != null) {
                this.f5372p.getWebView().setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.a.m.6

                    /* renamed from: b, reason: collision with root package name */
                    private final int f5390b = com.bytedance.sdk.openadsdk.core.o.b();

                    @Override // android.view.View.OnTouchListener
                    public boolean onTouch(View view, MotionEvent motionEvent) {
                        int i2;
                        if (m.this.f5361e != null) {
                            m.this.f5361e.a(motionEvent.getActionMasked());
                        }
                        try {
                            int actionMasked = motionEvent.getActionMasked();
                            if (actionMasked == 0) {
                                m.this.C = true;
                                m.this.B = new SparseArray();
                                m.this.y = motionEvent.getRawX();
                                m.this.z = motionEvent.getRawY();
                                m.this.A = System.currentTimeMillis();
                                try {
                                    long landingPageClickBegin = m.this.f5372p.getLandingPageClickBegin();
                                    if (landingPageClickBegin > 0 && landingPageClickBegin < m.this.A) {
                                        m.this.A = landingPageClickBegin;
                                        m.this.f5372p.setLandingPageClickBegin(-1L);
                                    }
                                } catch (Exception unused) {
                                }
                                m.this.D = -1.0f;
                                m.this.E = -1.0f;
                                i2 = 0;
                            } else if (actionMasked == 1) {
                                i2 = 3;
                            } else if (actionMasked != 2) {
                                i2 = actionMasked != 3 ? -1 : 4;
                            } else {
                                float rawX = motionEvent.getRawX();
                                float rawY = motionEvent.getRawY();
                                if (Math.abs(rawX - m.this.y) >= this.f5390b || Math.abs(rawY - m.this.z) >= this.f5390b) {
                                    m.this.C = false;
                                }
                                m.this.D += Math.abs(motionEvent.getX() - m.this.y);
                                m.this.E += Math.abs(motionEvent.getY() - m.this.z);
                                int i3 = (System.currentTimeMillis() - m.this.A <= 200 || (m.this.D <= 8.0f && m.this.E <= 8.0f)) ? 2 : 1;
                                if (m.this.G) {
                                    if (rawY - m.this.z > 8.0f) {
                                        m.this.F.a();
                                    }
                                    if (rawY - m.this.z < -8.0f) {
                                        m.this.F.b();
                                    }
                                }
                                i2 = i3;
                            }
                            m.this.B.put(motionEvent.getActionMasked(), new c.a(i2, motionEvent.getSize(), motionEvent.getPressure(), System.currentTimeMillis()));
                            if (motionEvent.getAction() != 1 || view.getVisibility() != 0 || Float.valueOf(view.getAlpha()).intValue() != 1) {
                                return false;
                            }
                            if ((m.this.f5374r && !o.f(m.this.f5366j)) || !m.this.C) {
                                return false;
                            }
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("down_x", m.this.y);
                            jSONObject.put("down_y", m.this.z);
                            jSONObject.put("down_time", m.this.A);
                            jSONObject.put("up_x", motionEvent.getRawX());
                            jSONObject.put("up_y", motionEvent.getRawY());
                            long currentTimeMillis = System.currentTimeMillis();
                            try {
                                long landingPageClickEnd = m.this.f5372p.getLandingPageClickEnd();
                                if (landingPageClickEnd > 0 && landingPageClickEnd < currentTimeMillis) {
                                    try {
                                        m.this.f5372p.setLandingPageClickEnd(-1L);
                                    } catch (Exception unused2) {
                                    }
                                    currentTimeMillis = landingPageClickEnd;
                                }
                            } catch (Exception unused3) {
                            }
                            jSONObject.put("up_time", currentTimeMillis);
                            int[] iArr = new int[2];
                            if (m.this.G) {
                                m mVar = m.this;
                                mVar.x = mVar.H.V.findViewById(com.bytedance.sdk.openadsdk.utils.i.af);
                            } else {
                                m mVar2 = m.this;
                                mVar2.x = mVar2.H.V.findViewById(520093713);
                            }
                            if (m.this.x != null) {
                                m.this.x.getLocationOnScreen(iArr);
                                jSONObject.put("button_x", iArr[0]);
                                jSONObject.put("button_y", iArr[1]);
                                jSONObject.put("button_width", m.this.x.getWidth());
                                jSONObject.put("button_height", m.this.x.getHeight());
                            }
                            if (m.this.w != null) {
                                int[] iArr2 = new int[2];
                                m.this.w.getLocationOnScreen(iArr2);
                                jSONObject.put("ad_x", iArr2[0]);
                                jSONObject.put("ad_y", iArr2[1]);
                                jSONObject.put("width", m.this.w.getWidth());
                                jSONObject.put("height", m.this.w.getHeight());
                            }
                            jSONObject.put("toolType", motionEvent.getToolType(0));
                            jSONObject.put("deviceId", motionEvent.getDeviceId());
                            jSONObject.put("source", motionEvent.getSource());
                            jSONObject.put("ft", com.bytedance.sdk.openadsdk.core.model.i.a(m.this.B, com.bytedance.sdk.openadsdk.core.h.b().a() ? 1 : 2));
                            jSONObject.put("user_behavior_type", m.this.C ? 1 : 2);
                            jSONObject.put("click_scence", 2);
                            if (m.this.J != null) {
                                m.this.J.a(jSONObject);
                            }
                            if (!m.this.f5374r && !o.e(m.this.f5366j)) {
                                if (m.this.f5369m) {
                                    com.bytedance.sdk.openadsdk.b.c.a(m.this.f5366j, "rewarded_video", CampaignEx.JSON_NATIVE_VIDEO_CLICK, jSONObject);
                                } else {
                                    com.bytedance.sdk.openadsdk.b.c.a(m.this.f5366j, "fullscreen_interstitial_ad", CampaignEx.JSON_NATIVE_VIDEO_CLICK, jSONObject);
                                }
                                m.this.f5374r = true;
                                return false;
                            }
                            return false;
                        } catch (Throwable th) {
                            Log.e("TTAD.RFWVM", "TouchRecordTool onTouch error", th);
                            return false;
                        }
                    }
                });
            }
            SSWebView sSWebView3 = this.f5372p;
            if (sSWebView3 != null) {
                sSWebView3.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.a.d(this.f5357a, this.f5361e) { // from class: com.bytedance.sdk.openadsdk.component.reward.a.m.7
                    @Override // com.bytedance.sdk.openadsdk.core.widget.a.d, android.webkit.WebChromeClient
                    public void onProgressChanged(WebView webView, int i2) {
                        super.onProgressChanged(webView, i2);
                        d dVar2 = dVar;
                        if (dVar2 != null) {
                            dVar2.a(webView, i2);
                        }
                    }
                });
            }
            a(this.f5372p);
            if (Build.VERSION.SDK_INT >= 24) {
                this.f5372p.setLayerType(1, null);
            }
            this.f5372p.setBackgroundColor(-1);
            this.f5372p.setDisplayZoomControls(false);
        }
        e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(String str) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        return this.f5366j.G() && str.endsWith(".mp4");
    }

    public boolean o() {
        String str = this.f5360d;
        if (str == null) {
            return false;
        }
        try {
            return Uri.parse(str).getQueryParameterNames().contains("show_landingpage");
        } catch (Exception unused) {
            return false;
        }
    }

    public void a(DownloadListener downloadListener) {
        SSWebView sSWebView = this.f5372p;
        if (sSWebView == null || downloadListener == null) {
            return;
        }
        sSWebView.setDownloadListener(downloadListener);
    }

    public boolean p() {
        return this.f5375s.get();
    }

    public void a(SSWebView sSWebView) {
        if (sSWebView == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.widget.a.c.a(this.H.V).a(false).b(false).a(sSWebView.getWebView());
        sSWebView.setUserAgentString(com.bytedance.sdk.openadsdk.utils.l.a(sSWebView.getWebView(), BuildConfig.VERSION_CODE));
        sSWebView.setMixedContentMode(0);
    }

    public void q() {
        com.bytedance.sdk.openadsdk.b.c.e eVar = this.f5364h;
        if (eVar != null) {
            eVar.i();
        }
        com.bytedance.sdk.openadsdk.b.j jVar = this.f5361e;
        if (jVar != null) {
            jVar.h();
        }
    }

    public void r() {
        SSWebView sSWebView = this.f5372p;
        if (sSWebView != null) {
            sSWebView.k();
        }
        SSWebView sSWebView2 = this.f5373q;
        if (sSWebView2 != null) {
            sSWebView2.k();
        }
        if (this.O > 0) {
            this.P += SystemClock.elapsedRealtime() - this.O;
            this.O = 0L;
        }
        x xVar = this.f5357a;
        if (xVar != null) {
            xVar.l();
            this.f5357a.b(false);
            b(this.f5357a, false);
            a(this.f5357a, true, false);
        }
        if (this.f5358b == null || !t.c(this.f5366j)) {
            return;
        }
        this.f5358b.l();
        this.f5358b.b(false);
        b(this.f5358b, false);
        a(this.f5358b, true, false);
    }

    public void c(boolean z) {
        b(this.f5357a, z);
    }

    public void b(x xVar, boolean z) {
        try {
            this.H.I.d(z);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("viewStatus", z ? 1 : 0);
            xVar.a(a.g.a0, jSONObject);
        } catch (Exception unused) {
        }
    }

    public void a(boolean z, boolean z2) {
        a(this.f5357a, z, z2);
    }

    public void a(x xVar, boolean z, boolean z2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("endcard_mute", z);
            jSONObject.put(CampaignEx.JSON_NATIVE_VIDEO_ENDCARD_SHOW, z2);
            xVar.a("endcard_control_event", jSONObject);
        } catch (Exception unused) {
        }
    }

    public void d(boolean z) {
        if (this.f5357a == null || this.H.V.isFinishing()) {
            return;
        }
        this.H.I.e(z);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("endcard_mute", z);
            this.f5357a.a("volumeChange", jSONObject);
        } catch (Exception unused) {
        }
    }

    public void s() {
        SSWebView sSWebView = this.f5372p;
        if (sSWebView != null) {
            sSWebView.i();
        }
        SSWebView sSWebView2 = this.f5373q;
        if (sSWebView2 != null) {
            sSWebView2.i();
        }
        if (this.O == 0) {
            this.O = SystemClock.elapsedRealtime();
        }
        x xVar = this.f5357a;
        if (xVar != null) {
            xVar.k();
            SSWebView sSWebView3 = this.f5372p;
            if (sSWebView3 != null) {
                if (sSWebView3.getVisibility() == 0) {
                    this.f5357a.b(true);
                    b(this.f5357a, true);
                    a(this.f5357a, false, true);
                } else {
                    this.f5357a.b(false);
                    b(this.f5357a, false);
                    a(this.f5357a, true, false);
                }
            }
        }
        if (this.f5358b != null && t.c(this.f5366j)) {
            this.f5358b.k();
            SSWebView sSWebView4 = this.f5373q;
            if (sSWebView4 != null) {
                if (sSWebView4.getVisibility() == 0) {
                    this.f5358b.b(true);
                    b(this.f5358b, true);
                    a(this.f5358b, false, true);
                    if (!this.K && this.H.f5216a.bj()) {
                        J();
                    }
                } else {
                    this.f5358b.b(false);
                    b(this.f5358b, false);
                    a(this.f5358b, true, false);
                }
            }
        }
        com.bytedance.sdk.openadsdk.b.j jVar = this.f5361e;
        if (jVar != null) {
            jVar.g();
        }
    }

    public int t() {
        return this.f5362f;
    }

    public String u() {
        return this.f5363g;
    }

    public String v() {
        return this.f5360d;
    }

    public boolean w() {
        return this.L && !this.M && this.f5375s.get() && this.t;
    }

    public void y() {
        com.bytedance.sdk.openadsdk.b.c.e eVar = this.f5364h;
        if (eVar != null) {
            eVar.h();
        }
    }

    public void a(boolean z, int i2, String str) {
        com.bytedance.sdk.openadsdk.b.c.e eVar = this.f5364h;
        if (eVar == null) {
            return;
        }
        if (z) {
            eVar.b();
        } else {
            eVar.a(i2, str);
        }
    }

    public void z() {
        com.bytedance.sdk.openadsdk.b.c.e eVar = this.f5364h;
        if (eVar != null) {
            eVar.g();
        }
    }

    public void A() {
        com.bytedance.sdk.openadsdk.b.j jVar = this.f5361e;
        if (jVar != null) {
            jVar.a(System.currentTimeMillis());
        }
    }

    public boolean B() {
        return this.f5365i;
    }

    public void C() {
        com.bytedance.sdk.openadsdk.b.c.e eVar = this.f5364h;
        if (eVar != null) {
            eVar.c();
            this.f5364h.d();
        }
    }

    public void D() {
        com.bytedance.sdk.openadsdk.b.c.e eVar = this.f5364h;
        if (eVar != null) {
            eVar.j();
        }
    }

    private com.bytedance.sdk.openadsdk.b.c.e K() {
        return new com.bytedance.sdk.openadsdk.b.o(t.b(this.f5366j) ? 3 : 2, this.f5369m ? "rewarded_video" : "fullscreen_interstitial_ad", this.f5366j);
    }

    public boolean E() {
        x xVar = this.f5357a;
        if (xVar == null) {
            return false;
        }
        return xVar.i();
    }

    @Override // com.bytedance.sdk.openadsdk.i.g
    public void a(int i2) {
        int i3 = this.Z;
        if (i3 <= 0 && i2 > 0) {
            com.bytedance.sdk.component.utils.l.b("TTAD.RFWVM", "onVolumeChanged >>>> become unmuted, notify h5");
            d(false);
        } else if (i3 > 0 && i2 == 0) {
            com.bytedance.sdk.component.utils.l.b("TTAD.RFWVM", "onVolumeChanged >>>> become mute notification h5");
            d(true);
        }
        this.Z = i2;
    }

    public void F() {
        ad.a((View) this.f5372p, 0);
        ad.a((View) this.f5373q, 8);
    }

    public void G() {
        com.bytedance.sdk.openadsdk.b.c.b(this.f5366j, this.f5367k, "use_second_endcard", (JSONObject) null);
        this.M = true;
        this.O = SystemClock.elapsedRealtime();
        try {
            this.f5357a.a("click_endcard_close", (JSONObject) null);
        } catch (Exception unused) {
        }
    }

    public boolean H() {
        SSWebView sSWebView = this.f5372p;
        return sSWebView == null || sSWebView.getWebView() == null;
    }

    /* compiled from: RewardFullWebViewManager.java */
    private static class b implements com.bytedance.sdk.openadsdk.i.a {

        /* renamed from: a, reason: collision with root package name */
        private final View f5398a;

        public b(View view) {
            this.f5398a = view;
        }

        @Override // com.bytedance.sdk.openadsdk.i.a
        public int a() {
            View view = this.f5398a;
            int measuredHeight = view != null ? view.getMeasuredHeight() : -1;
            com.bytedance.sdk.component.utils.l.c("TTAndroidObject", "mWebView height is " + measuredHeight);
            return measuredHeight <= 0 ? ad.d(com.bytedance.sdk.openadsdk.core.o.a()) : measuredHeight;
        }

        @Override // com.bytedance.sdk.openadsdk.i.a
        public int b() {
            View view = this.f5398a;
            int measuredWidth = view != null ? view.getMeasuredWidth() : -1;
            com.bytedance.sdk.component.utils.l.c("TTAndroidObject", "mWebView width is " + measuredWidth);
            return measuredWidth <= 0 ? ad.c(com.bytedance.sdk.openadsdk.core.o.a()) : measuredWidth;
        }
    }

    /* compiled from: RewardFullWebViewManager.java */
    private static class c implements com.bytedance.sdk.openadsdk.i.i {

        /* renamed from: a, reason: collision with root package name */
        private final SSWebView f5399a;

        private c(SSWebView sSWebView) {
            this.f5399a = sSWebView;
        }

        @Override // com.bytedance.sdk.openadsdk.i.i
        public void a() {
            SSWebView sSWebView = this.f5399a;
            if (sSWebView == null) {
                com.bytedance.sdk.component.utils.l.b("TTAD.RFWVM", "webView has destroy when onPauseWebView");
            } else {
                sSWebView.k();
                com.bytedance.sdk.component.utils.l.b("TTAD.RFWVM", "js make webView onPause OK");
            }
        }

        @Override // com.bytedance.sdk.openadsdk.i.i
        public void b() {
            SSWebView sSWebView = this.f5399a;
            if (sSWebView == null) {
                com.bytedance.sdk.component.utils.l.b("TTAD.RFWVM", "webView has destroy when onPauseWebViewTimers");
            } else {
                sSWebView.n();
                com.bytedance.sdk.component.utils.l.b("TTAD.RFWVM", "js make webView pauseTimers OK");
            }
        }
    }

    public void I() {
        com.bytedance.sdk.openadsdk.b.j jVar = this.f5361e;
        if (jVar != null) {
            jVar.e();
        }
    }

    /* compiled from: RewardFullWebViewManager.java */
    private static class a extends com.bytedance.sdk.openadsdk.core.b.a implements b.a {
        private final View.OnClickListener G;

        /* renamed from: a, reason: collision with root package name */
        private final com.bytedance.sdk.openadsdk.component.reward.a.a f5396a;

        /* renamed from: b, reason: collision with root package name */
        private final View f5397b;

        public a(com.bytedance.sdk.openadsdk.component.reward.a.a aVar, View view, View.OnClickListener onClickListener) {
            super(aVar.V, aVar.f5216a, aVar.f5222g, aVar.f5221f ? 7 : 5);
            this.f5396a = aVar;
            this.f5397b = view;
            this.G = onClickListener;
            HashMap hashMap = new HashMap();
            hashMap.put("close_auto_click", true);
            hashMap.put("click_scence", 2);
            a(hashMap);
            a(aVar.H.c());
            a(this);
        }

        @Override // com.bytedance.sdk.openadsdk.core.b.a, com.bytedance.sdk.openadsdk.core.b.b, com.bytedance.sdk.openadsdk.core.b.c
        public void a(View view, float f2, float f3, float f4, float f5, SparseArray<c.a> sparseArray, boolean z) {
            if (this.f5841e.bj()) {
                this.G.onClick(view);
                this.f5397b.setOnTouchListener(null);
                this.f5397b.setOnClickListener(this.G);
            } else {
                super.a(view, f2, f3, f4, f5, sparseArray, z);
                this.f5396a.V.onRewardBarClick(view);
            }
        }

        @Override // com.bytedance.sdk.openadsdk.core.b.b.a
        public void a(View view, int i2) {
            this.f5397b.setOnTouchListener(null);
            this.f5397b.setOnClickListener(this.G);
        }
    }
}
