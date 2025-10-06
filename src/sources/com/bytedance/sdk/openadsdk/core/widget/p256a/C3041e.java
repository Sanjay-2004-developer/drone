package com.bytedance.sdk.openadsdk.core.widget.p256a;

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
import com.bytedance.sdk.component.adexpress.p166d.C2177e;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.component.utils.C2531o;
import com.bytedance.sdk.component.widget.SSWebView;
import com.bytedance.sdk.openadsdk.core.C3046x;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.model.C2936i;
import com.bytedance.sdk.openadsdk.core.model.C2942o;
import com.bytedance.sdk.openadsdk.p221b.C2703c;
import com.bytedance.sdk.openadsdk.p221b.C2732j;
import com.bytedance.sdk.openadsdk.utils.C3177l;
import com.com.bytedance.overseas.sdk.p280a.C3192a;
import com.com.bytedance.overseas.sdk.p280a.C3193b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: TTWebViewClient.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.widget.a.e */
/* loaded from: classes2.dex */
public class C3041e extends SSWebView.C2543a {

    /* renamed from: n */
    private static final HashSet<String> f12351n;

    /* renamed from: a */
    private final boolean f12352a;

    /* renamed from: b */
    private String f12353b;

    /* renamed from: c */
    protected final C3046x f12354c;

    /* renamed from: d */
    protected final Context f12355d;

    /* renamed from: e */
    protected final String f12356e;

    /* renamed from: f */
    protected C2732j f12357f;

    /* renamed from: g */
    protected boolean f12358g = true;

    /* renamed from: h */
    protected boolean f12359h = true;

    /* renamed from: i */
    private C2936i f12360i;

    /* renamed from: j */
    private Map<String, Object> f12361j;

    /* renamed from: k */
    private boolean f12362k;

    /* renamed from: l */
    private JSONObject f12363l;

    /* renamed from: m */
    private AbstractC2944q f12364m;

    /* renamed from: a */
    public void m17459a(C2936i c2936i) {
        this.f12360i = c2936i;
    }

    /* renamed from: a */
    public void m17462a(Map<String, Object> map) {
        this.f12361j = map;
    }

    /* renamed from: a */
    public void m17463a(JSONObject jSONObject) {
        this.f12363l = jSONObject;
    }

    /* renamed from: a */
    public void m17461a(String str) {
        this.f12353b = str;
    }

    /* renamed from: a */
    public void m17460a(AbstractC2944q abstractC2944q) {
        this.f12364m = abstractC2944q;
    }

    public C3041e(Context context, C3046x c3046x, String str, C2732j c2732j, boolean z) {
        this.f12355d = context;
        this.f12354c = c3046x;
        this.f12356e = str;
        this.f12357f = c2732j;
        this.f12352a = z;
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        C2732j c2732j = this.f12357f;
        if (c2732j != null) {
            c2732j.m14402a(webView, webResourceRequest);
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
        C2528l.m13477b("WebChromeClient", "shouldOverrideUrlLoading " + str);
        try {
            parse = Uri.parse(str);
            lowerCase = parse.getScheme().toLowerCase();
        } catch (Throwable th) {
            C2528l.m13478b("WebChromeClient", "shouldOverrideUrlLoading", th);
            C3046x c3046x = this.f12354c;
            if (c3046x != null && c3046x.m17593d()) {
                return true;
            }
        }
        if ("bytedance".equals(lowerCase)) {
            C3177l.m18434a(parse, this.f12354c);
            return true;
        }
        if (m17465c(str)) {
            return true;
        }
        if (!C2531o.m13507a(str)) {
            if (C2942o.m16158f(this.f12364m)) {
                m17455a(lowerCase, str);
                return true;
            }
            try {
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setData(parse);
                intent.addFlags(268435456);
                this.f12355d.startActivity(intent);
            } catch (Throwable unused) {
            }
            return true;
        }
        return super.shouldOverrideUrlLoading(webView, str);
    }

    /* renamed from: a */
    private void m17455a(String str, String str2) {
        if ((m17457e(str) || ApsAdWebViewSupportClient.MARKET_SCHEME.equals(str)) && ((this.f12360i != null || this.f12363l != null) && m17464b(str2))) {
            m17458a();
        }
        this.f12360i = null;
        this.f12363l = null;
    }

    /* renamed from: b */
    public boolean m17464b(String str) {
        String str2;
        String str3;
        if (this.f12355d == null) {
            return false;
        }
        AbstractC2944q abstractC2944q = this.f12364m;
        if (abstractC2944q == null || abstractC2944q.mo16301aa() == null) {
            str2 = "";
            str3 = "";
        } else {
            str2 = this.f12364m.mo16301aa().m16019c();
            str3 = this.f12364m.mo16301aa().m16012a();
        }
        return C3192a.m18504a(str, this.f12355d, this.f12353b, this.f12364m, (Map<String, Object>) null) || C3192a.m18503a(this.f12364m, str2, this.f12355d, this.f12353b, (Map<String, Object>) null) || C3193b.m18509a(this.f12355d, str3, str2, this.f12353b, this.f12364m);
    }

    /* renamed from: e */
    private boolean m17457e(String str) {
        if (C2942o.m16158f(this.f12364m)) {
            return TextUtils.equals(this.f12364m.mo16289aO(), str);
        }
        return false;
    }

    /* renamed from: a */
    public void m17458a() {
        if (TextUtils.isEmpty(this.f12353b) || !C2942o.m16156e(this.f12364m) || this.f12362k) {
            return;
        }
        C2936i c2936i = this.f12360i;
        if (c2936i != null) {
            C2703c.m14230a(CampaignEx.JSON_NATIVE_VIDEO_CLICK, this.f12364m, c2936i, this.f12353b, true, this.f12361j, 1);
            this.f12362k = true;
            return;
        }
        JSONObject jSONObject = this.f12363l;
        if (jSONObject != null) {
            C2703c.m14224a(this.f12364m, this.f12353b, CampaignEx.JSON_NATIVE_VIDEO_CLICK, jSONObject);
            this.f12362k = true;
        }
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        if (C2528l.m13474a()) {
            C2528l.m13470a("WebChromeClient", "onPageFinished " + str);
        }
        C2732j c2732j = this.f12357f;
        if (c2732j != null) {
            c2732j.m14404a(webView, str, this.f12352a);
        }
        super.onPageFinished(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        super.onPageStarted(webView, str, bitmap);
        C2732j c2732j = this.f12357f;
        if (c2732j != null) {
            c2732j.m14403a(webView, str, bitmap);
        }
        if (this.f12359h) {
            C3039c.m17448a(this.f12355d).m17451a(true).m17453b(webView.getSettings().getBuiltInZoomControls()).m17452a(webView);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i2, String str, String str2) {
        super.onReceivedError(webView, i2, str, str2);
        if (Build.VERSION.SDK_INT < 23 && this.f12357f != null) {
            this.f12357f.m14401a(webView, i2, str, str2, m17456d(str2), (webView == null || str2 == null || !str2.equals(webView.getUrl())) ? false : true);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        super.onReceivedError(webView, webResourceRequest, webResourceError);
        if (Build.VERSION.SDK_INT < 23 || this.f12357f == null || webResourceError == null) {
            return;
        }
        Uri url = webResourceRequest.getUrl();
        String uri = url != null ? url.toString() : "";
        Map<String, String> requestHeaders = webResourceRequest.getRequestHeaders();
        this.f12357f.m14401a(webView, webResourceError.getErrorCode(), String.valueOf(webResourceError.getDescription()), uri, requestHeaders.containsKey("accept") ? requestHeaders.get("accept") : "", webResourceRequest != null && webResourceRequest.isForMainFrame());
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        if (this.f12357f == null || webResourceResponse == null) {
            return;
        }
        Uri url = webResourceRequest.getUrl();
        String uri = url != null ? url.toString() : "";
        Map<String, String> requestHeaders = webResourceRequest.getRequestHeaders();
        this.f12357f.m14401a(webView, webResourceResponse.getStatusCode(), String.valueOf(webResourceResponse.getReasonPhrase()), uri, requestHeaders.containsKey("accept") ? requestHeaders.get("accept") : "", webResourceRequest != null && webResourceRequest.isForMainFrame());
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        if (sslErrorHandler != null) {
            try {
                sslErrorHandler.cancel();
            } catch (Throwable unused) {
            }
        }
        if (this.f12357f != null) {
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
            this.f12357f.m14401a(webView, i2, str, str3, m17456d(str3), true);
        }
    }

    /* renamed from: c */
    public boolean m17465c(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            Uri parse = Uri.parse(str);
            if ("play.google.com".equals(parse.getHost())) {
                if (C2942o.m16158f(this.f12364m) && this.f12363l == null && this.f12360i == null) {
                    return true;
                }
                Intent intent = new Intent("android.intent.action.VIEW");
                if (!(this.f12355d instanceof Activity)) {
                    intent.addFlags(268435456);
                }
                intent.setData(parse);
                intent.setPackage("com.android.vending");
                this.f12355d.startActivity(intent);
                m17458a();
                this.f12363l = null;
                this.f12360i = null;
                return true;
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    static {
        HashSet<String> hashSet = new HashSet<>();
        f12351n = hashSet;
        hashSet.add("png");
        hashSet.add("ico");
        hashSet.add("jpg");
        hashSet.add("gif");
        hashSet.add("svg");
        hashSet.add("jpeg");
    }

    /* renamed from: d */
    protected static String m17456d(String str) {
        int lastIndexOf;
        String substring;
        if (str == null || (lastIndexOf = str.lastIndexOf(46)) < 0 || lastIndexOf == str.length() - 1 || (substring = str.substring(lastIndexOf)) == null || !f12351n.contains(substring.toLowerCase(Locale.getDefault()))) {
            return null;
        }
        return "image/" + substring;
    }

    @Override // com.bytedance.sdk.component.widget.SSWebView.C2543a, android.webkit.WebViewClient
    public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        try {
            C2177e.m11596a().m11604b();
        } catch (Exception unused) {
        }
        return super.onRenderProcessGone(webView, renderProcessGoneDetail);
    }
}
