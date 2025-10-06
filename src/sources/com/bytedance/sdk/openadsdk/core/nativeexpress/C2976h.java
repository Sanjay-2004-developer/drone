package com.bytedance.sdk.openadsdk.core.nativeexpress;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.bytedance.sdk.component.adexpress.p160a.p162b.C2139a;
import com.bytedance.sdk.component.adexpress.p165c.C2171f;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.openadsdk.core.C3046x;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.model.C2941n;
import com.bytedance.sdk.openadsdk.core.nativeexpress.p251a.C2969b;
import com.bytedance.sdk.openadsdk.core.widget.p256a.C3041e;
import com.bytedance.sdk.openadsdk.p221b.C2732j;
import com.bytedance.sdk.openadsdk.p259f.C3067d;
import com.ironsource.sdk.constants.C7199b;
import java.io.InputStream;
import java.util.Iterator;

/* compiled from: ExpressClient.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.nativeexpress.h */
/* loaded from: classes2.dex */
public class C2976h extends C3041e {

    /* renamed from: a */
    private final AbstractC2944q f11733a;

    public C2976h(Context context, C3046x c3046x, AbstractC2944q abstractC2944q, C2732j c2732j) {
        super(context, c3046x, abstractC2944q.mo16250Y(), c2732j, false);
        this.f11733a = abstractC2944q;
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.p256a.C3041e, android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        try {
            return shouldInterceptRequest(webView, webResourceRequest.getUrl().toString());
        } catch (Throwable th) {
            C2528l.m13483c("ExpressClient", "shouldInterceptRequest error1", th);
            return super.shouldInterceptRequest(webView, webResourceRequest);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.p256a.C3041e, android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        try {
            long currentTimeMillis = System.currentTimeMillis();
            WebResourceResponse m16682a = m16682a(webView, str);
            m16684a(currentTimeMillis, System.currentTimeMillis(), str, m16682a != null ? 1 : 2);
            if (m16682a != null) {
                return m16682a;
            }
        } catch (Throwable th) {
            C2528l.m13483c("ExpressClient", "shouldInterceptRequest error2", th);
        }
        return super.shouldInterceptRequest(webView, str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.p256a.C3041e, android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        this.f12358g = false;
        super.onPageFinished(webView, str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.p256a.C3041e, android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        this.f12359h = false;
        super.onPageStarted(webView, str, bitmap);
    }

    /* renamed from: a */
    private WebResourceResponse m16682a(WebView webView, String str) {
        C2941n c2941n = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        C2171f.a m11566a = C2171f.m11566a(str);
        if (m11566a != C2171f.a.IMAGE) {
            Iterator<C2941n> it = this.f11733a.mo16242Q().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                C2941n next = it.next();
                if (!TextUtils.isEmpty(next.m16133a()) && !TextUtils.isEmpty(str)) {
                    String m16133a = next.m16133a();
                    if (m16133a.startsWith("https")) {
                        m16133a = m16133a.replaceFirst("https", "http");
                    }
                    if ((str.startsWith("https") ? str.replaceFirst("https", "http") : str).equals(m16133a)) {
                        c2941n = next;
                        break;
                    }
                }
            }
        }
        if (m11566a == C2171f.a.IMAGE || c2941n != null) {
            return m16683a(str, C2969b.m16612a(this.f11733a, str));
        }
        return C2139a.m11232a(str, m11566a, "");
    }

    /* renamed from: a */
    private WebResourceResponse m16683a(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            InputStream m17706a = C3067d.m17706a(str, str2);
            if (m17706a != null) {
                return new WebResourceResponse(C2171f.a.IMAGE.m11567a(), C7199b.f17716L, m17706a);
            }
            return null;
        } catch (Throwable th) {
            C2528l.m13483c("ExpressClient", "get image WebResourceResponse error", th);
            return null;
        }
    }

    /* renamed from: a */
    private void m16684a(long j2, long j3, String str, int i2) {
        if (this.f12357f == null || this.f12357f.m14408b() == null) {
            return;
        }
        C2171f.a m11566a = C2171f.m11566a(str);
        if (m11566a == C2171f.a.HTML) {
            this.f12357f.m14408b().mo14273a(str, j2, j3, i2);
        } else if (m11566a == C2171f.a.JS) {
            this.f12357f.m14408b().mo14276b(str, j2, j3, i2);
        }
    }
}
