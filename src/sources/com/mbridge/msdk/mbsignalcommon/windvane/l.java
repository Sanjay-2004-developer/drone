package com.mbridge.msdk.mbsignalcommon.windvane;

import android.graphics.Bitmap;
import android.text.TextUtils;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;

/* compiled from: WindVaneWebViewClient.java */
/* loaded from: classes3.dex */
public final class l extends com.mbridge.msdk.mbsignalcommon.base.b {

    /* renamed from: b, reason: collision with root package name */
    public static boolean f14973b = true;

    /* renamed from: a, reason: collision with root package name */
    protected String f14974a = null;

    /* renamed from: c, reason: collision with root package name */
    private int f14975c = 0;

    /* renamed from: d, reason: collision with root package name */
    private d f14976d;

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        super.onPageStarted(webView, str, bitmap);
        this.f14974a = str;
        d dVar = this.f14976d;
        if (dVar != null) {
            dVar.a(webView, str, bitmap);
        }
    }

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        WebResourceResponse a2 = a(str);
        return a2 != null ? a2 : super.shouldInterceptRequest(webView, str);
    }

    private WebResourceResponse a(String str) {
        Bitmap a2;
        try {
            if (TextUtils.isEmpty(str) || !j.d(str) || (a2 = com.mbridge.msdk.foundation.same.c.b.a(com.mbridge.msdk.foundation.controller.b.d().g()).a(str)) == null || a2.isRecycled()) {
                return null;
            }
            return new WebResourceResponse(j.e(str), com.ironsource.sdk.constants.b.L, com.mbridge.msdk.foundation.same.c.a.a(a2));
        } catch (Throwable unused) {
            return null;
        }
    }
}
