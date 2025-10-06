package com.mbridge.msdk.splash.view;

import android.graphics.Bitmap;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import com.mbridge.msdk.click.p316b.C7362a;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.mbsignalcommon.base.C7862b;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import com.mbridge.msdk.p312c.p314b.C7349a;
import com.mbridge.msdk.splash.p391d.InterfaceC8125a;
import com.mbridge.msdk.splash.signal.C8139b;

/* compiled from: SplashWebViewClient.java */
/* renamed from: com.mbridge.msdk.splash.view.a */
/* loaded from: classes3.dex */
public final class C8159a extends C7862b {

    /* renamed from: a */
    String f23047a;

    /* renamed from: b */
    InterfaceC8125a f23048b;

    /* renamed from: c */
    private final String f23049c = "SplashWebViewClient";

    public C8159a(String str, InterfaceC8125a interfaceC8125a) {
        this.f23047a = str;
        this.f23048b = interfaceC8125a;
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        super.onPageStarted(webView, str, bitmap);
        try {
            webView.evaluateJavascript("javascript:" + C7349a.m24210a().m24215b(), new ValueCallback<String>() { // from class: com.mbridge.msdk.splash.view.a.1
                @Override // android.webkit.ValueCallback
                public final /* bridge */ /* synthetic */ void onReceiveValue(String str2) {
                }
            });
        } catch (Throwable th) {
            C7712aa.m26196b("SplashWebViewClient", "onPageStarted", th);
        }
    }

    @Override // com.mbridge.msdk.mbsignalcommon.base.C7862b, android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        try {
            WindVaneWebView windVaneWebView = (WindVaneWebView) webView;
            if (System.currentTimeMillis() - windVaneWebView.lastTouchTime > C7362a.f19188c && C7362a.m24538a(((C8139b) windVaneWebView.getObject()).m27822b().get(0), windVaneWebView.getUrl(), C7362a.f19187b)) {
                return false;
            }
            InterfaceC8125a interfaceC8125a = this.f23048b;
            if (interfaceC8125a == null) {
                return true;
            }
            interfaceC8125a.mo27718a(false, str);
            return true;
        } catch (Throwable th) {
            C7712aa.m26196b("SplashWebViewClient", "shouldOverrideUrlLoading", th);
            return false;
        }
    }
}
