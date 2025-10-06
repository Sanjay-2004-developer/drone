package com.ironsource.sdk.ISNAdView;

import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.ironsource.sdk.WPAD.InterfaceC7190f;
import com.ironsource.sdk.utils.Logger;

/* renamed from: com.ironsource.sdk.ISNAdView.d */
/* loaded from: classes3.dex */
public class C7183d extends WebViewClient {

    /* renamed from: b */
    private static final String f17233b = "d";

    /* renamed from: a */
    private final InterfaceC7190f.a f17234a;

    public C7183d(InterfaceC7190f.a aVar) {
        this.f17234a = aVar;
    }

    /* renamed from: a */
    private String m22926a(String str, String str2) {
        return "ISNAdViewWebClient | External Adunit failed to load." + str + " Status code: " + str2;
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i2, String str, String str2) {
        try {
            this.f17234a.mo22962a(m22926a("onReceivedError", String.valueOf(i2)));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        super.onReceivedError(webView, i2, str, str2);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        try {
            this.f17234a.mo22962a(m22926a("onReceivedErrorM", String.valueOf(webResourceError.getErrorCode())));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        super.onReceivedError(webView, webResourceRequest, webResourceError);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        try {
            this.f17234a.mo22962a(m22926a("onReceivedHttpError", String.valueOf(webResourceResponse.getStatusCode())));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
    }

    @Override // android.webkit.WebViewClient
    public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        try {
            Logger.m23806e(f17233b, "Chromium process crashed - detail.didCrash():" + renderProcessGoneDetail.didCrash());
            this.f17234a.mo22963b(renderProcessGoneDetail.didCrash() ? "Render process was observed to crash" : "Render process was killed by the system");
            return true;
        } catch (Exception e2) {
            e2.printStackTrace();
            return true;
        }
    }
}
