package com.mbridge.msdk.advanced.view;

import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import android.webkit.ValueCallback;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.google.common.net.HttpHeaders;
import com.ironsource.sdk.constants.C7198a;
import com.ironsource.sdk.constants.C7199b;
import com.mbridge.msdk.advanced.p306b.C7322c;
import com.mbridge.msdk.advanced.p306b.InterfaceC7320a;
import com.mbridge.msdk.advanced.p309js.C7337b;
import com.mbridge.msdk.click.p316b.C7362a;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7746u;
import com.mbridge.msdk.mbsignalcommon.base.C7862b;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import com.mbridge.msdk.p312c.p314b.C7349a;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.vungle.ads.internal.model.AdPayload;
import java.io.FileInputStream;
import java.net.URLDecoder;
import java.util.HashMap;

/* compiled from: NativeAdvancedWebViewClient.java */
/* renamed from: com.mbridge.msdk.advanced.view.a */
/* loaded from: classes3.dex */
public final class C7340a extends C7862b {

    /* renamed from: a */
    String f18894a;

    /* renamed from: b */
    InterfaceC7320a f18895b;

    /* renamed from: c */
    private final String f18896c = "NativeAdvancedWebViewClient";

    /* renamed from: d */
    private final String f18897d = C7746u.m26415b("YkRXhr5AWBPfNgzuH7JQ+2Ha");

    /* renamed from: e */
    private final String f18898e = C7746u.m26415b("Y+xgWkl2");

    /* renamed from: f */
    private C7322c f18899f;

    public C7340a(String str, InterfaceC7320a interfaceC7320a, C7322c c7322c) {
        this.f18894a = str;
        this.f18895b = interfaceC7320a;
        this.f18899f = c7322c;
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        super.onPageStarted(webView, str, bitmap);
        try {
            webView.evaluateJavascript("javascript:" + C7349a.m24210a().m24215b(), new ValueCallback<String>() { // from class: com.mbridge.msdk.advanced.view.a.1
                @Override // android.webkit.ValueCallback
                public final /* bridge */ /* synthetic */ void onReceiveValue(String str2) {
                }
            });
        } catch (Throwable th) {
            C7712aa.m26196b("NativeAdvancedWebViewClient", "onPageStarted", th);
        }
    }

    @Override // com.mbridge.msdk.mbsignalcommon.base.C7862b, android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        try {
            try {
                WindVaneWebView windVaneWebView = (WindVaneWebView) webView;
                if (System.currentTimeMillis() - windVaneWebView.lastTouchTime > C7362a.f19188c) {
                    if (C7362a.m24538a(((C7337b) windVaneWebView.getObject()).m24171a().get(0), windVaneWebView.getUrl(), C7362a.f19187b)) {
                        return false;
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            C7712aa.m26198d("NativeAdvancedWebViewClient", "Use html to open url.");
            InterfaceC7320a interfaceC7320a = this.f18895b;
            if (interfaceC7320a == null) {
                return true;
            }
            interfaceC7320a.mo24070a(false, str);
            return true;
        } catch (Throwable th) {
            C7712aa.m26196b("NativeAdvancedWebViewClient", "shouldOverrideUrlLoading", th);
            return false;
        }
    }

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        return m24191a(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        return m24191a(webView, webResourceRequest.getUrl().toString());
    }

    /* renamed from: a */
    private WebResourceResponse m24191a(WebView webView, String str) {
        Uri parse;
        String scheme;
        if (!TextUtils.isEmpty(str) && this.f18899f != null) {
            try {
                String str2 = "";
                if (str.startsWith(C7198a.h.f17585b) && str.contains(this.f18897d)) {
                    str2 = str.replace(AdPayload.FILE_SCHEME, "");
                }
                boolean z = false;
                if (!TextUtils.isEmpty(str) && (parse = Uri.parse(str)) != null && (scheme = parse.getScheme()) != null && !TextUtils.isEmpty(scheme) && (scheme.equals(this.f18898e) || scheme.equals("mb-h5"))) {
                    z = true;
                }
                if (z) {
                    str2 = this.f18899f.m24117d(URLDecoder.decode(Uri.parse(str).getQueryParameter("uri")));
                }
                if (!TextUtils.isEmpty(str2)) {
                    C7712aa.m26192a("NativeAdvancedWebViewClient", "replace url : " + str2);
                    if (!str2.contains("127.0.0.1") && !str2.startsWith("http")) {
                        HashMap hashMap = new HashMap();
                        hashMap.put(HttpHeaders.ACCESS_CONTROL_ALLOW_ORIGIN, "*");
                        WebResourceResponse webResourceResponse = new WebResourceResponse(MimeTypes.VIDEO_MP4, C7199b.f17716L, new FileInputStream(str2));
                        webResourceResponse.setResponseHeaders(hashMap);
                        return webResourceResponse;
                    }
                    return null;
                }
            } catch (Throwable th) {
                C7712aa.m26198d("NativeAdvancedWebViewClient", th.getMessage());
            }
        }
        return null;
    }

    /* renamed from: a */
    public final void m24192a() {
        if (this.f18899f != null) {
            this.f18899f = null;
        }
    }
}
