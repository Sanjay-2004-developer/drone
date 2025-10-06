package com.bytedance.sdk.openadsdk.core.widget.a;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Build;
import android.text.TextUtils;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.amazon.aps.ads.util.adview.ApsAdWebViewSupportClient;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.component.utils.o;
import com.bytedance.sdk.component.widget.SSWebView;
import com.bytedance.sdk.openadsdk.b.j;
import com.bytedance.sdk.openadsdk.core.model.i;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.x;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: TTWebViewClient.java */
/* loaded from: classes2.dex */
public class e extends SSWebView.a {

    /* renamed from: n, reason: collision with root package name */
    private static final HashSet<String> f7096n;

    /* renamed from: a, reason: collision with root package name */
    private final boolean f7097a;

    /* renamed from: b, reason: collision with root package name */
    private String f7098b;

    /* renamed from: c, reason: collision with root package name */
    protected final x f7099c;

    /* renamed from: d, reason: collision with root package name */
    protected final Context f7100d;

    /* renamed from: e, reason: collision with root package name */
    protected final String f7101e;

    /* renamed from: f, reason: collision with root package name */
    protected j f7102f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f7103g = true;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f7104h = true;

    /* renamed from: i, reason: collision with root package name */
    private i f7105i;

    /* renamed from: j, reason: collision with root package name */
    private Map<String, Object> f7106j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f7107k;

    /* renamed from: l, reason: collision with root package name */
    private JSONObject f7108l;

    /* renamed from: m, reason: collision with root package name */
    private q f7109m;

    public void a(i iVar) {
        this.f7105i = iVar;
    }

    public void a(Map<String, Object> map) {
        this.f7106j = map;
    }

    public void a(JSONObject jSONObject) {
        this.f7108l = jSONObject;
    }

    public void a(String str) {
        this.f7098b = str;
    }

    public void a(q qVar) {
        this.f7109m = qVar;
    }

    public e(Context context, x xVar, String str, j jVar, boolean z) {
        this.f7100d = context;
        this.f7099c = xVar;
        this.f7101e = str;
        this.f7102f = jVar;
        this.f7097a = z;
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        j jVar = this.f7102f;
        if (jVar != null) {
            jVar.a(webView, webResourceRequest);
        }
        return super.shouldInterceptRequest(webView, webResourceRequest);
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        return super.shouldInterceptRequest(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public void onLoadResource(WebView webView, String str) {
        super.onLoadResource(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        Uri parse;
        String lowerCase;
        l.b("WebChromeClient", "shouldOverrideUrlLoading " + str);
        try {
            parse = Uri.parse(str);
            lowerCase = parse.getScheme().toLowerCase();
        } catch (Throwable th) {
            l.b("WebChromeClient", "shouldOverrideUrlLoading", th);
            x xVar = this.f7099c;
            if (xVar != null && xVar.d()) {
                return true;
            }
        }
        if ("bytedance".equals(lowerCase)) {
            com.bytedance.sdk.openadsdk.utils.l.a(parse, this.f7099c);
            return true;
        }
        if (c(str)) {
            return true;
        }
        if (!o.a(str)) {
            if (com.bytedance.sdk.openadsdk.core.model.o.f(this.f7109m)) {
                a(lowerCase, str);
                return true;
            }
            try {
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setData(parse);
                intent.addFlags(268435456);
                this.f7100d.startActivity(intent);
            } catch (Throwable unused) {
            }
            return true;
        }
        return super.shouldOverrideUrlLoading(webView, str);
    }

    private void a(String str, String str2) {
        if ((e(str) || ApsAdWebViewSupportClient.MARKET_SCHEME.equals(str)) && ((this.f7105i != null || this.f7108l != null) && b(str2))) {
            a();
        }
        this.f7105i = null;
        this.f7108l = null;
    }

    public boolean b(String str) {
        String str2;
        String str3;
        if (this.f7100d == null) {
            return false;
        }
        q qVar = this.f7109m;
        if (qVar == null || qVar.aa() == null) {
            str2 = "";
            str3 = "";
        } else {
            str2 = this.f7109m.aa().c();
            str3 = this.f7109m.aa().a();
        }
        return com.com.bytedance.overseas.sdk.a.a.a(str, this.f7100d, this.f7098b, this.f7109m, (Map<String, Object>) null) || com.com.bytedance.overseas.sdk.a.a.a(this.f7109m, str2, this.f7100d, this.f7098b, (Map<String, Object>) null) || com.com.bytedance.overseas.sdk.a.b.a(this.f7100d, str3, str2, this.f7098b, this.f7109m);
    }

    private boolean e(String str) {
        if (com.bytedance.sdk.openadsdk.core.model.o.f(this.f7109m)) {
            return TextUtils.equals(this.f7109m.aO(), str);
        }
        return false;
    }

    public void a() {
        if (TextUtils.isEmpty(this.f7098b) || !com.bytedance.sdk.openadsdk.core.model.o.e(this.f7109m) || this.f7107k) {
            return;
        }
        i iVar = this.f7105i;
        if (iVar != null) {
            com.bytedance.sdk.openadsdk.b.c.a(CampaignEx.JSON_NATIVE_VIDEO_CLICK, this.f7109m, iVar, this.f7098b, true, this.f7106j, 1);
            this.f7107k = true;
            return;
        }
        JSONObject jSONObject = this.f7108l;
        if (jSONObject != null) {
            com.bytedance.sdk.openadsdk.b.c.a(this.f7109m, this.f7098b, CampaignEx.JSON_NATIVE_VIDEO_CLICK, jSONObject);
            this.f7107k = true;
        }
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        if (l.a()) {
            l.a("WebChromeClient", "onPageFinished " + str);
        }
        j jVar = this.f7102f;
        if (jVar != null) {
            jVar.a(webView, str, this.f7097a);
        }
        super.onPageFinished(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        super.onPageStarted(webView, str, bitmap);
        j jVar = this.f7102f;
        if (jVar != null) {
            jVar.a(webView, str, bitmap);
        }
        if (this.f7104h) {
            c.a(this.f7100d).a(true).b(webView.getSettings().getBuiltInZoomControls()).a(webView);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i2, String str, String str2) {
        super.onReceivedError(webView, i2, str, str2);
        if (Build.VERSION.SDK_INT < 23 && this.f7102f != null) {
            this.f7102f.a(webView, i2, str, str2, d(str2), (webView == null || str2 == null || !str2.equals(webView.getUrl())) ? false : true);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        super.onReceivedError(webView, webResourceRequest, webResourceError);
        if (Build.VERSION.SDK_INT < 23 || this.f7102f == null || webResourceError == null) {
            return;
        }
        Uri url = webResourceRequest.getUrl();
        String uri = url != null ? url.toString() : "";
        Map<String, String> requestHeaders = webResourceRequest.getRequestHeaders();
        this.f7102f.a(webView, webResourceError.getErrorCode(), String.valueOf(webResourceError.getDescription()), uri, requestHeaders.containsKey("accept") ? requestHeaders.get("accept") : "", webResourceRequest != null && webResourceRequest.isForMainFrame());
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        if (this.f7102f == null || webResourceResponse == null) {
            return;
        }
        Uri url = webResourceRequest.getUrl();
        String uri = url != null ? url.toString() : "";
        Map<String, String> requestHeaders = webResourceRequest.getRequestHeaders();
        this.f7102f.a(webView, webResourceResponse.getStatusCode(), String.valueOf(webResourceResponse.getReasonPhrase()), uri, requestHeaders.containsKey("accept") ? requestHeaders.get("accept") : "", webResourceRequest != null && webResourceRequest.isForMainFrame());
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        if (sslErrorHandler != null) {
            try {
                sslErrorHandler.cancel();
            } catch (Throwable unused) {
            }
        }
        if (this.f7102f != null) {
            int i2 = 0;
            String str = "SslError: unknown";
            String str2 = null;
            if (sslError != null) {
                try {
                    i2 = sslError.getPrimaryError();
                    str = "SslError: " + sslError;
                    str2 = sslError.getUrl();
                } catch (Throwable unused2) {
                }
            }
            String str3 = str2;
            this.f7102f.a(webView, i2, str, str3, d(str3), true);
        }
    }

    public boolean c(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            Uri parse = Uri.parse(str);
            if ("play.google.com".equals(parse.getHost())) {
                if (com.bytedance.sdk.openadsdk.core.model.o.f(this.f7109m) && this.f7108l == null && this.f7105i == null) {
                    return true;
                }
                Intent intent = new Intent("android.intent.action.VIEW");
                if (!(this.f7100d instanceof Activity)) {
                    intent.addFlags(268435456);
                }
                intent.setData(parse);
                intent.setPackage("com.android.vending");
                this.f7100d.startActivity(intent);
                a();
                this.f7108l = null;
                this.f7105i = null;
                return true;
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    static {
        HashSet<String> hashSet = new HashSet<>();
        f7096n = hashSet;
        hashSet.add("png");
        hashSet.add("ico");
        hashSet.add("jpg");
        hashSet.add("gif");
        hashSet.add("svg");
        hashSet.add("jpeg");
    }

    protected static String d(String str) {
        int lastIndexOf;
        String substring;
        if (str == null || (lastIndexOf = str.lastIndexOf(46)) < 0 || lastIndexOf == str.length() - 1 || (substring = str.substring(lastIndexOf)) == null || !f7096n.contains(substring.toLowerCase(Locale.getDefault()))) {
            return null;
        }
        return "image/" + substring;
    }

    @Override // com.bytedance.sdk.component.widget.SSWebView.a, android.webkit.WebViewClient
    public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        try {
            com.bytedance.sdk.component.adexpress.d.e.a().b();
        } catch (Exception unused) {
        }
        return super.onRenderProcessGone(webView, renderProcessGoneDetail);
    }
}
