package com.bytedance.sdk.openadsdk.core.nativeexpress;

import android.R;
import android.content.Context;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.bytedance.sdk.component.adexpress.theme.ThemeStatusBroadcastReceiver;
import com.bytedance.sdk.component.widget.SSWebView;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.x;
import com.bytedance.sdk.openadsdk.utils.aa;
import com.bytedance.sdk.openadsdk.utils.ac;
import com.bytedance.sdk.openadsdk.utils.z;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: WebViewRender.java */
/* loaded from: classes2.dex */
public class p extends com.bytedance.sdk.component.adexpress.d.a {

    /* renamed from: f, reason: collision with root package name */
    com.bytedance.sdk.openadsdk.utils.a f6653f;

    /* renamed from: g, reason: collision with root package name */
    private Context f6654g;

    /* renamed from: h, reason: collision with root package name */
    private String f6655h;

    /* renamed from: i, reason: collision with root package name */
    private q f6656i;

    /* renamed from: j, reason: collision with root package name */
    private JSONObject f6657j;

    /* renamed from: k, reason: collision with root package name */
    private com.bytedance.sdk.openadsdk.b.c.e f6658k;

    /* renamed from: l, reason: collision with root package name */
    private String f6659l;

    /* renamed from: m, reason: collision with root package name */
    private com.bytedance.sdk.openadsdk.b.j f6660m;

    /* renamed from: n, reason: collision with root package name */
    private final Map<String, com.com.bytedance.overseas.sdk.a.c> f6661n;

    /* renamed from: o, reason: collision with root package name */
    private x f6662o;

    /* renamed from: p, reason: collision with root package name */
    private com.bytedance.sdk.component.adexpress.b.g f6663p;

    /* renamed from: q, reason: collision with root package name */
    private q.a f6664q;

    /* renamed from: r, reason: collision with root package name */
    private volatile int f6665r;

    /* renamed from: s, reason: collision with root package name */
    private final com.bytedance.sdk.component.g.h f6666s;
    private final Runnable t;

    public p(Context context, com.bytedance.sdk.component.adexpress.b.m mVar, ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver, com.bytedance.sdk.openadsdk.b.c.e eVar, q qVar) {
        super(context, mVar, themeStatusBroadcastReceiver);
        this.f6661n = Collections.synchronizedMap(new HashMap());
        this.f6665r = 0;
        this.f6666s = new com.bytedance.sdk.component.g.h("webviewrender_template") { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.p.1
            @Override // java.lang.Runnable
            public void run() {
                if (p.this.f2531e.get()) {
                    return;
                }
                p pVar = p.this;
                pVar.f6657j = pVar.m().c();
                p pVar2 = p.this;
                pVar2.a(pVar2.f6657j);
                if (p.this.f6656i != null && p.this.f6656i.I() != null) {
                    p pVar3 = p.this;
                    pVar3.f2530d = com.bytedance.sdk.component.adexpress.a.b.a.c(pVar3.f6656i.I().e());
                }
                if (p.this.f6665r == 0) {
                    p.this.r();
                }
                com.bytedance.sdk.openadsdk.core.l.c().post(p.this.t);
            }
        };
        this.t = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.p.2
            @Override // java.lang.Runnable
            public void run() {
                if (p.this.f2531e.get() || p.this.f6663p == null) {
                    return;
                }
                p.this.n();
                p pVar = p.this;
                p.super.a(pVar.f6663p);
            }
        };
        if (this.f2528b == null) {
            return;
        }
        this.f6654g = context;
        this.f6655h = mVar.d();
        this.f6656i = qVar;
        this.f6658k = eVar;
        themeStatusBroadcastReceiver.a(this);
        r();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r() {
        if (this.f2528b.getWebView() != null && aa.e()) {
            s();
        } else {
            this.f6665r = 1;
            aa.a(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.p.3
                @Override // java.lang.Runnable
                public void run() {
                    p.this.s();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s() {
        if (this.f2528b == null || this.f2528b.getWebView() == null || this.f6665r == 2) {
            return;
        }
        this.f6659l = com.bytedance.sdk.component.adexpress.a.b.a.e();
        this.f2528b.setDisplayZoomControls(false);
        a(z.a(this.f6659l));
        o();
        x xVar = new x(this.f6654g);
        this.f6662o = xVar;
        xVar.e(true);
        p();
        this.f6665r = 2;
    }

    public void n() {
        x xVar;
        if (this.f2528b == null || this.f2528b.getWebView() == null || (xVar = this.f6662o) == null) {
            return;
        }
        xVar.b(this.f2528b).a(this.f6656i).d(this.f6656i.Y()).e(this.f6656i.ac()).b(ac.a(this.f6655h)).f(this.f6656i.bb()).a(this).a(this.f6657j).a(this.f2528b).a(this.f6658k);
    }

    public void o() {
        q qVar = this.f6656i;
        if (qVar == null || qVar.I() == null) {
            return;
        }
        this.f6664q = this.f6656i.I();
    }

    public void p() {
        if (this.f2528b == null || this.f2528b.getWebView() == null) {
            return;
        }
        this.f2528b.setBackgroundColor(0);
        this.f2528b.setBackgroundResource(R.color.transparent);
        a(this.f2528b);
        if (a() != null) {
            this.f6660m = new com.bytedance.sdk.openadsdk.b.j(this.f6656i, a().getWebView()).a(false);
        }
        this.f6660m.a(this.f6658k);
        this.f2528b.setWebViewClient(new h(this.f6654g, this.f6662o, this.f6656i, this.f6660m));
        this.f2528b.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.a.d(this.f6662o, this.f6660m));
        com.bytedance.sdk.component.adexpress.d.e.a().a(this.f2528b, this.f6662o);
    }

    @Override // com.bytedance.sdk.component.adexpress.d.a
    protected void k() {
        super.k();
        com.bytedance.sdk.openadsdk.utils.a e2 = com.bytedance.sdk.openadsdk.core.m.a().e();
        this.f6653f = e2;
        e2.a(this);
    }

    @Override // com.bytedance.sdk.component.adexpress.d.a
    protected void l() {
        super.l();
        com.bytedance.sdk.openadsdk.utils.a aVar = this.f6653f;
        if (aVar != null) {
            aVar.b(this);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.d.a, com.bytedance.sdk.component.adexpress.b.d
    public void a(com.bytedance.sdk.component.adexpress.b.g gVar) {
        this.f6663p = gVar;
        aa.b(this.f6666s);
    }

    private void a(SSWebView sSWebView) {
        if (sSWebView == null) {
            return;
        }
        try {
            com.bytedance.sdk.openadsdk.core.widget.a.c.a(this.f6654g).a(false).a(sSWebView.getWebView());
            sSWebView.setVerticalScrollBarEnabled(false);
            sSWebView.setHorizontalScrollBarEnabled(false);
            sSWebView.a(true);
            sSWebView.j();
            sSWebView.setUserAgentString(com.bytedance.sdk.openadsdk.utils.l.a(sSWebView.getWebView(), BuildConfig.VERSION_CODE));
            sSWebView.setMixedContentMode(0);
            sSWebView.setJavaScriptEnabled(true);
            sSWebView.setJavaScriptCanOpenWindowsAutomatically(true);
            sSWebView.setDomStorageEnabled(true);
            sSWebView.setDatabaseEnabled(true);
            sSWebView.setAppCacheEnabled(true);
            sSWebView.setAllowFileAccess(false);
            sSWebView.setSupportZoom(true);
            sSWebView.setBuiltInZoomControls(true);
            sSWebView.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NARROW_COLUMNS);
            sSWebView.setUseWideViewPort(true);
        } catch (Exception e2) {
            com.bytedance.sdk.component.utils.l.e("TTAD.WebViewRender", e2.toString());
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.d.a
    public SSWebView a() {
        return this.f2528b;
    }

    @Override // com.bytedance.sdk.component.adexpress.d.a
    public void d() {
        if (this.f2531e.get()) {
            return;
        }
        x xVar = this.f6662o;
        if (xVar != null) {
            xVar.b();
            this.f6662o.m();
            this.f6662o = null;
        }
        com.bytedance.sdk.openadsdk.b.j jVar = this.f6660m;
        if (jVar != null) {
            jVar.c(false);
        }
        super.d();
        com.bytedance.sdk.openadsdk.core.l.c().removeCallbacks(this.t);
        this.f6661n.clear();
    }

    @Override // com.bytedance.sdk.component.adexpress.d.a
    public void f() {
        if (a() == null) {
            return;
        }
        try {
            a().getWebView().resumeTimers();
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.d.a
    public void j() {
        super.j();
        if (this.f6662o == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("expressShow", true);
            this.f6662o.a("expressShow", jSONObject);
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.d.a
    public void g() {
        x xVar = this.f6662o;
        if (xVar == null) {
            return;
        }
        xVar.a("expressWebviewRecycle", (JSONObject) null);
    }

    @Override // com.bytedance.sdk.component.adexpress.d.a
    public void a(int i2) {
        if (i2 == this.f2529c) {
            return;
        }
        this.f2529c = i2;
        b(i2 == 0);
    }

    private void b(boolean z) {
        if (this.f6662o == null || this.f2528b == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("adVisible", z);
            this.f6662o.a("expressAdShow", jSONObject);
        } catch (Exception unused) {
        }
    }

    public x q() {
        return this.f6662o;
    }

    @Override // com.bytedance.sdk.component.adexpress.theme.a
    public void b(int i2) {
        if (this.f6662o == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("status", i2);
        } catch (JSONException unused) {
        }
        this.f6662o.a("themeChange", jSONObject);
    }

    public static boolean b(String str) {
        return "banner_call".equals(str) || "banner_ad".equals(str) || "slide_banner_ad".equals(str) || "banner_ad_landingpage".equals(str);
    }

    @Override // com.bytedance.sdk.component.adexpress.d.a, com.bytedance.sdk.component.adexpress.b.k
    public void a(com.bytedance.sdk.component.adexpress.b.n nVar) {
        super.a(nVar);
        if (this.f2527a) {
            com.bytedance.sdk.component.utils.h.b().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.p.4
                @Override // java.lang.Runnable
                public void run() {
                    com.bytedance.sdk.component.utils.l.b("TTAD.WebViewRender", "resumeTimers..........");
                    WebView webView = p.this.f2528b.getWebView();
                    if (webView != null) {
                        webView.resumeTimers();
                    }
                }
            }, 2000L);
        }
    }
}
