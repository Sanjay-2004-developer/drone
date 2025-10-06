package com.bytedance.sdk.openadsdk.core.nativeexpress;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.bytedance.sdk.component.adexpress.c.f;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.x;
import java.io.InputStream;
import java.util.Iterator;

/* compiled from: ExpressClient.java */
/* loaded from: classes2.dex */
public class h extends com.bytedance.sdk.openadsdk.core.widget.a.e {

    /* renamed from: a, reason: collision with root package name */
    private final q f6627a;

    public h(Context context, x xVar, q qVar, com.bytedance.sdk.openadsdk.b.j jVar) {
        super(context, xVar, qVar.Y(), jVar, false);
        this.f6627a = qVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.a.e, android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        try {
            return shouldInterceptRequest(webView, webResourceRequest.getUrl().toString());
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.l.c("ExpressClient", "shouldInterceptRequest error1", th);
            return super.shouldInterceptRequest(webView, webResourceRequest);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.a.e, android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        try {
            long currentTimeMillis = System.currentTimeMillis();
            WebResourceResponse a2 = a(webView, str);
            a(currentTimeMillis, System.currentTimeMillis(), str, a2 != null ? 1 : 2);
            if (a2 != null) {
                return a2;
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.l.c("ExpressClient", "shouldInterceptRequest error2", th);
        }
        return super.shouldInterceptRequest(webView, str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.a.e, android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        this.f7103g = false;
        super.onPageFinished(webView, str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.a.e, android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        this.f7104h = false;
        super.onPageStarted(webView, str, bitmap);
    }

    private WebResourceResponse a(WebView webView, String str) {
        com.bytedance.sdk.openadsdk.core.model.n nVar = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        f.a a2 = com.bytedance.sdk.component.adexpress.c.f.a(str);
        if (a2 != f.a.IMAGE) {
            Iterator<com.bytedance.sdk.openadsdk.core.model.n> it = this.f6627a.Q().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                com.bytedance.sdk.openadsdk.core.model.n next = it.next();
                if (!TextUtils.isEmpty(next.a()) && !TextUtils.isEmpty(str)) {
                    String a3 = next.a();
                    if (a3.startsWith("https")) {
                        a3 = a3.replaceFirst("https", "http");
                    }
                    if ((str.startsWith("https") ? str.replaceFirst("https", "http") : str).equals(a3)) {
                        nVar = next;
                        break;
                    }
                }
            }
        }
        if (a2 == f.a.IMAGE || nVar != null) {
            return a(str, com.bytedance.sdk.openadsdk.core.nativeexpress.a.b.a(this.f6627a, str));
        }
        return com.bytedance.sdk.component.adexpress.a.b.a.a(str, a2, "");
    }

    private WebResourceResponse a(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            InputStream a2 = com.bytedance.sdk.openadsdk.f.d.a(str, str2);
            if (a2 != null) {
                return new WebResourceResponse(f.a.IMAGE.a(), com.ironsource.sdk.constants.b.L, a2);
            }
            return null;
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.l.c("ExpressClient", "get image WebResourceResponse error", th);
            return null;
        }
    }

    private void a(long j2, long j3, String str, int i2) {
        if (this.f7102f == null || this.f7102f.b() == null) {
            return;
        }
        f.a a2 = com.bytedance.sdk.component.adexpress.c.f.a(str);
        if (a2 == f.a.HTML) {
            this.f7102f.b().a(str, j2, j3, i2);
        } else if (a2 == f.a.JS) {
            this.f7102f.b().b(str, j2, j3, i2);
        }
    }
}
