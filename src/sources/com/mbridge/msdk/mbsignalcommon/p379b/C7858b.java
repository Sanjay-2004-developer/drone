package com.mbridge.msdk.mbsignalcommon.p379b;

import android.graphics.Bitmap;
import android.net.http.SslError;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC7880d;

/* compiled from: DefaultWebViewListener.java */
/* renamed from: com.mbridge.msdk.mbsignalcommon.b.b */
/* loaded from: classes3.dex */
public class C7858b implements InterfaceC7880d {
    @Override // com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC7880d
    /* renamed from: a */
    public void mo26614a(WebView webView, String str, Bitmap bitmap) {
        C7712aa.m26192a("WindVaneWebView", "onPageStarted");
    }

    @Override // com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC7880d
    /* renamed from: b */
    public boolean mo26616b(WebView webView, String str) {
        C7712aa.m26192a("WindVaneWebView", "shouldOverrideUrlLoading");
        return true;
    }

    @Override // com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC7880d
    /* renamed from: a */
    public void mo24036a(WebView webView, int i2, String str, String str2) {
        C7712aa.m26192a("WindVaneWebView", "onReceivedError");
    }

    @Override // com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC7880d
    /* renamed from: a */
    public void mo24037a(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        C7712aa.m26192a("WindVaneWebView", "onReceivedSslError");
    }

    @Override // com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC7880d
    /* renamed from: a */
    public void mo24038a(WebView webView, String str) {
        C7712aa.m26192a("WindVaneWebView", "onPageFinished");
    }

    @Override // com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC7880d
    /* renamed from: b */
    public void mo26615b(WebView webView, int i2) {
        C7712aa.m26192a("WindVaneWebView", "onProgressChanged");
    }

    @Override // com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC7880d
    /* renamed from: a */
    public void mo24035a(WebView webView, int i2) {
        C7712aa.m26192a("WindVaneWebView", "readyState");
    }

    @Override // com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC7880d
    /* renamed from: c */
    public void mo26617c(WebView webView, int i2) {
        C7712aa.m26192a("WindVaneWebView", "loadingResourceStatus");
    }

    @Override // com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC7880d
    /* renamed from: a */
    public void mo26789a(WebView webView) {
        C7712aa.m26192a("WindVaneWebView", "onRenderProcessGone");
    }
}
