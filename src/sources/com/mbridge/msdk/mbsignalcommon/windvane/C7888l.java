package com.mbridge.msdk.mbsignalcommon.windvane;

import android.graphics.Bitmap;
import android.text.TextUtils;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.ironsource.sdk.constants.C7199b;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.same.p341c.C7616a;
import com.mbridge.msdk.foundation.same.p341c.C7617b;
import com.mbridge.msdk.mbsignalcommon.base.C7862b;

/* compiled from: WindVaneWebViewClient.java */
/* renamed from: com.mbridge.msdk.mbsignalcommon.windvane.l */
/* loaded from: classes3.dex */
public final class C7888l extends C7862b {

    /* renamed from: b */
    public static boolean f21959b = true;

    /* renamed from: a */
    protected String f21960a = null;

    /* renamed from: c */
    private int f21961c = 0;

    /* renamed from: d */
    private InterfaceC7880d f21962d;

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        super.onPageStarted(webView, str, bitmap);
        this.f21960a = str;
        InterfaceC7880d interfaceC7880d = this.f21962d;
        if (interfaceC7880d != null) {
            interfaceC7880d.mo26614a(webView, str, bitmap);
        }
    }

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        WebResourceResponse m27091a = m27091a(str);
        return m27091a != null ? m27091a : super.shouldInterceptRequest(webView, str);
    }

    /* renamed from: a */
    private WebResourceResponse m27091a(String str) {
        Bitmap m25702a;
        try {
            if (TextUtils.isEmpty(str) || !C7886j.m27087d(str) || (m25702a = C7617b.m25692a(C7535b.m25216d().m25238g()).m25702a(str)) == null || m25702a.isRecycled()) {
                return null;
            }
            return new WebResourceResponse(C7886j.m27088e(str), C7199b.f17716L, C7616a.m25691a(m25702a));
        } catch (Throwable unused) {
            return null;
        }
    }
}
