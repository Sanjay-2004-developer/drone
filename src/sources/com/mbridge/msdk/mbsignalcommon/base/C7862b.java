package com.mbridge.msdk.mbsignalcommon.base;

import android.net.http.SslError;
import android.view.ViewGroup;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC7880d;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;

/* compiled from: BaseWebViewClient.java */
/* renamed from: com.mbridge.msdk.mbsignalcommon.base.b */
/* loaded from: classes3.dex */
public class C7862b extends WebViewClient {

    /* renamed from: a */
    private InterfaceC7861a f21858a;

    /* renamed from: b */
    private InterfaceC7880d f21859b;

    /* renamed from: a */
    public final void m27018a(InterfaceC7861a interfaceC7861a) {
        this.f21858a = interfaceC7861a;
    }

    /* renamed from: b */
    public final InterfaceC7861a m27020b() {
        return this.f21858a;
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        InterfaceC7861a interfaceC7861a = this.f21858a;
        if (interfaceC7861a != null && interfaceC7861a.mo27017a(str)) {
            return true;
        }
        InterfaceC7880d interfaceC7880d = this.f21859b;
        if (interfaceC7880d != null) {
            interfaceC7880d.mo26616b(webView, str);
        }
        return super.shouldOverrideUrlLoading(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i2, String str, String str2) {
        super.onReceivedError(webView, i2, str, str2);
        InterfaceC7880d interfaceC7880d = this.f21859b;
        if (interfaceC7880d != null) {
            interfaceC7880d.mo24036a(webView, i2, str, str2);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        super.onReceivedSslError(webView, sslErrorHandler, sslError);
        InterfaceC7880d interfaceC7880d = this.f21859b;
        if (interfaceC7880d != null) {
            interfaceC7880d.mo24037a(webView, sslErrorHandler, sslError);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        super.onPageFinished(webView, str);
        InterfaceC7880d interfaceC7880d = this.f21859b;
        if (interfaceC7880d != null) {
            interfaceC7880d.mo24038a(webView, str);
        }
    }

    @Override // android.webkit.WebViewClient
    public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        C7712aa.m26198d("BaseWebViewClient", "WebView called onRenderProcessGone");
        if (webView != null) {
            try {
                ViewGroup viewGroup = (ViewGroup) webView.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(webView);
                }
                if (webView instanceof WindVaneWebView) {
                    ((WindVaneWebView) webView).release();
                } else {
                    webView.destroy();
                }
            } catch (Throwable th) {
                C7712aa.m26198d("BaseWebViewClient", th.getMessage());
                return super.onRenderProcessGone(webView, renderProcessGoneDetail);
            }
        }
        InterfaceC7880d interfaceC7880d = this.f21859b;
        if (interfaceC7880d == null) {
            return true;
        }
        interfaceC7880d.mo26789a(webView);
        return true;
    }

    /* renamed from: a */
    public final void m27019a(InterfaceC7880d interfaceC7880d) {
        this.f21859b = interfaceC7880d;
    }
}
