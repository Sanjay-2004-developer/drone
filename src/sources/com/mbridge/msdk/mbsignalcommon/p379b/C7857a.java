package com.mbridge.msdk.mbsignalcommon.p379b;

import android.graphics.Bitmap;
import android.net.http.SslError;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC7878b;

/* compiled from: DefaultRVWebViewListener.java */
/* renamed from: com.mbridge.msdk.mbsignalcommon.b.a */
/* loaded from: classes3.dex */
public class C7857a implements InterfaceC7878b {
    /* renamed from: a */
    public void mo27011a(Object obj) {
        C7712aa.m26192a("RVWindVaneWebView", "getEndScreenInfo");
    }

    /* renamed from: a */
    public void mo27010a(WebView webView, String str, String str2, int i2, int i3) {
        C7712aa.m26192a("RVWindVaneWebView", "loadAds");
    }

    /* renamed from: a */
    public void mo27012a(Object obj, String str) {
        C7712aa.m26192a("RVWindVaneWebView", "operateComponent");
    }

    @Override // com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC7880d
    /* renamed from: a */
    public final void mo26614a(WebView webView, String str, Bitmap bitmap) {
        C7712aa.m26192a("RVWindVaneWebView", "onPageStarted");
    }

    @Override // com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC7880d
    /* renamed from: b */
    public final boolean mo26616b(WebView webView, String str) {
        C7712aa.m26192a("RVWindVaneWebView", "shouldOverrideUrlLoading");
        return true;
    }

    @Override // com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC7880d
    /* renamed from: a */
    public void mo24036a(WebView webView, int i2, String str, String str2) {
        C7712aa.m26192a("RVWindVaneWebView", "onReceivedError");
    }

    @Override // com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC7880d
    /* renamed from: a */
    public void mo24037a(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        C7712aa.m26192a("RVWindVaneWebView", "onReceivedSslError");
    }

    @Override // com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC7880d
    /* renamed from: a */
    public void mo24038a(WebView webView, String str) {
        C7712aa.m26192a("RVWindVaneWebView", "onPageFinished");
    }

    @Override // com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC7880d
    /* renamed from: b */
    public final void mo26615b(WebView webView, int i2) {
        C7712aa.m26192a("RVWindVaneWebView", "onProgressChanged");
    }

    @Override // com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC7880d
    /* renamed from: a */
    public void mo24035a(WebView webView, int i2) {
        C7712aa.m26192a("RVWindVaneWebView", "readyState");
    }

    @Override // com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC7880d
    /* renamed from: c */
    public final void mo26617c(WebView webView, int i2) {
        C7712aa.m26192a("RVWindVaneWebView", "loadingResourceStatus");
    }

    @Override // com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC7880d
    /* renamed from: a */
    public void mo26789a(WebView webView) {
        C7712aa.m26192a("RVWindVaneWebView", "onRenderProcessGone");
    }
}
