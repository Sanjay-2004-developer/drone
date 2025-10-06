package com.bytedance.sdk.openadsdk.component.reward.a;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.bytedance.sdk.component.d.u;
import com.bytedance.sdk.component.widget.SSWebView;
import com.bytedance.sdk.openadsdk.core.aa;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.ad;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import org.json.JSONObject;

/* compiled from: VastEndCardManager.java */
/* loaded from: classes2.dex */
public class n implements com.bytedance.sdk.openadsdk.i.g {

    /* renamed from: a, reason: collision with root package name */
    private final Activity f5400a;

    /* renamed from: b, reason: collision with root package name */
    private final q f5401b;

    /* renamed from: c, reason: collision with root package name */
    private SSWebView f5402c;

    /* renamed from: d, reason: collision with root package name */
    private ImageView f5403d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f5404e;

    /* renamed from: f, reason: collision with root package name */
    private com.bytedance.sdk.openadsdk.core.b.g f5405f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f5406g;

    /* renamed from: h, reason: collision with root package name */
    private volatile boolean f5407h;

    /* renamed from: i, reason: collision with root package name */
    private final a f5408i;

    /* renamed from: j, reason: collision with root package name */
    private int f5409j;

    public n(a aVar) {
        this.f5408i = aVar;
        this.f5401b = aVar.f5216a;
        this.f5400a = aVar.V;
    }

    public void a() {
        DeviceUtils.AudioInfoReceiver.a(this);
        this.f5409j = DeviceUtils.f();
        if (this.f5401b.au() != null) {
            this.f5405f = new com.bytedance.sdk.openadsdk.core.b.g("VAST_END_CARD", this.f5401b.au()) { // from class: com.bytedance.sdk.openadsdk.component.reward.a.n.1
                @Override // com.bytedance.sdk.openadsdk.core.b.g
                public void a() {
                }
            };
            com.bytedance.sdk.openadsdk.core.g.c c2 = this.f5401b.au().c();
            if (c2 != null) {
                final String e2 = c2.e();
                if (!TextUtils.isEmpty(e2)) {
                    this.f5404e = true;
                    this.f5403d = (ImageView) this.f5400a.findViewById(com.bytedance.sdk.openadsdk.utils.i.f7724h);
                    a(c2.b(), c2.c());
                    com.bytedance.sdk.openadsdk.f.d.a(e2).a(c2.b()).b(c2.c()).d(ad.d(o.a())).c(ad.c(o.a())).a(u.BITMAP).a(new com.bytedance.sdk.openadsdk.f.b(this.f5401b, e2, new com.bytedance.sdk.component.d.o<Bitmap>() { // from class: com.bytedance.sdk.openadsdk.component.reward.a.n.2
                        @Override // com.bytedance.sdk.component.d.o
                        public void a(com.bytedance.sdk.component.d.k<Bitmap> kVar) {
                            if (n.this.f5403d == null || kVar == null) {
                                return;
                            }
                            Bitmap b2 = kVar.b();
                            if (b2 == null) {
                                n.this.a(-1, e2);
                                return;
                            }
                            n.this.f5403d.setImageBitmap(b2);
                            n.this.f5406g = true;
                            n.this.d();
                        }

                        @Override // com.bytedance.sdk.component.d.o
                        public void a(int i2, String str, Throwable th) {
                            if (n.this.f5403d != null) {
                                n.this.f5403d.setVisibility(8);
                            }
                            n.this.a(-2, e2);
                        }
                    }));
                    return;
                }
                SSWebView sSWebView = (SSWebView) this.f5400a.findViewById(com.bytedance.sdk.openadsdk.utils.i.f7725i);
                this.f5402c = sSWebView;
                if (sSWebView == null) {
                    return;
                }
                e();
                String d2 = c2.d();
                if (d2 != null) {
                    this.f5404e = true;
                    if (d2.startsWith("http")) {
                        this.f5402c.a_(d2);
                        return;
                    }
                    String a2 = com.bytedance.sdk.openadsdk.core.g.e.a(d2);
                    String str = TextUtils.isEmpty(a2) ? d2 : a2;
                    this.f5402c.setDefaultTextEncodingName("UTF -8");
                    this.f5402c.a(null, str, "text/html", C.UTF8_NAME, null);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        a(Integer.MAX_VALUE, (String) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final int i2, final String str) {
        if (this.f5407h) {
            return;
        }
        this.f5407h = true;
        final String k2 = this.f5401b.au() != null ? this.f5401b.au().k() : "";
        if (i2 == Integer.MAX_VALUE) {
            com.bytedance.sdk.openadsdk.b.c.b(this.f5401b, k2, "load_vast_endcard_success", (JSONObject) null);
        } else {
            com.bytedance.sdk.openadsdk.b.c.a(new com.bytedance.sdk.component.g.h("load_vast_endcard_fail") { // from class: com.bytedance.sdk.openadsdk.component.reward.a.n.3
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("reason_code", i2);
                        jSONObject.put("error_code", i2);
                        String str2 = str;
                        if (str2 != null) {
                            jSONObject.put("url", str2);
                        }
                        com.bytedance.sdk.openadsdk.b.c.b(n.this.f5401b, k2, "load_vast_endcard_fail", jSONObject);
                    } catch (Exception unused) {
                    }
                }
            });
        }
    }

    private void e() {
        this.f5402c.c_();
        a(this.f5402c);
        this.f5402c.setDisplayZoomControls(false);
        this.f5402c.setWebChromeClient(new WebChromeClient() { // from class: com.bytedance.sdk.openadsdk.component.reward.a.n.4
            @Override // android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView, int i2) {
                super.onProgressChanged(webView, i2);
                if (i2 == 100) {
                    n.this.d();
                }
            }
        });
        this.f5402c.setWebViewClient(new SSWebView.a() { // from class: com.bytedance.sdk.openadsdk.component.reward.a.n.5
            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView, String str) {
                if (n.this.a(str)) {
                    return true;
                }
                return super.shouldOverrideUrlLoading(webView, str);
            }

            @Override // android.webkit.WebViewClient
            public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
                if (webResourceRequest.isForMainFrame()) {
                    n.this.a(webResourceResponse.getStatusCode(), webResourceRequest.getUrl() != null ? webResourceRequest.getUrl().toString() : null);
                }
            }

            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str) {
                super.onPageFinished(webView, str);
                n.this.d();
            }
        });
    }

    private void a(SSWebView sSWebView) {
        sSWebView.setVerticalScrollBarEnabled(false);
        sSWebView.setHorizontalScrollBarEnabled(false);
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
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(String str) {
        q qVar;
        if (str == null || (qVar = this.f5401b) == null || qVar.au() == null || this.f5405f == null) {
            return false;
        }
        this.f5401b.au().g(str);
        this.f5405f.onClick(this.f5402c);
        return true;
    }

    private void a(int i2, int i3) {
        if (i2 == 0 || i3 == 0 || this.f5403d == null) {
            return;
        }
        int c2 = ad.c((Context) this.f5400a);
        int d2 = ad.d((Context) this.f5400a);
        if (i2 / i3 <= c2 / d2) {
            c2 = (int) Math.ceil(r5 * r4);
        } else {
            d2 = (int) Math.ceil(r5 / r4);
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f5403d.getLayoutParams();
        layoutParams.width = c2;
        layoutParams.height = d2;
        this.f5403d.setLayoutParams(layoutParams);
        this.f5403d.setOnClickListener(this.f5405f);
        this.f5403d.setOnTouchListener(this.f5405f);
    }

    public boolean a(l lVar) {
        com.bytedance.sdk.openadsdk.core.g.c c2;
        if (!this.f5404e) {
            return false;
        }
        ImageView imageView = this.f5403d;
        if (imageView != null && this.f5406g) {
            imageView.setVisibility(0);
        } else {
            SSWebView sSWebView = this.f5402c;
            if (sSWebView != null) {
                sSWebView.setVisibility(0);
                if (this.f5402c.getWebView() != null) {
                    this.f5402c.getWebView().setOnTouchListener(this.f5405f);
                }
            }
        }
        q qVar = this.f5401b;
        if (qVar == null || qVar.au() == null || (c2 = this.f5401b.au().c()) == null) {
            return true;
        }
        c2.b(lVar != null ? lVar.g() : -1L);
        return true;
    }

    public void a(com.bytedance.sdk.openadsdk.core.b.e eVar) {
        com.bytedance.sdk.openadsdk.core.b.g gVar = this.f5405f;
        if (gVar != null) {
            gVar.a(eVar);
        }
    }

    public void b() {
        DeviceUtils.AudioInfoReceiver.b(this);
        SSWebView sSWebView = this.f5402c;
        if (sSWebView != null) {
            aa.a(sSWebView.getWebView());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.i.g
    public void a(int i2) {
        int i3 = this.f5409j;
        if (i3 == 0 && i2 > 0) {
            this.f5401b.au().a().i(this.f5408i.G.g());
        } else if (i3 > 0 && i2 == 0) {
            this.f5401b.au().a().h(this.f5408i.G.g());
        }
        this.f5409j = i2;
    }

    public boolean c() {
        if (!this.f5404e) {
            return false;
        }
        ImageView imageView = this.f5403d;
        if (imageView != null) {
            imageView.performClick();
            return true;
        }
        SSWebView sSWebView = this.f5402c;
        if (sSWebView == null) {
            return false;
        }
        this.f5405f.onClick(sSWebView);
        return true;
    }
}
