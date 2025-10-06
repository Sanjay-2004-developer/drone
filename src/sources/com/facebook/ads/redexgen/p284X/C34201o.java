package com.facebook.ads.redexgen.p284X;

import android.graphics.Bitmap;
import android.os.Handler;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.facebook.ads.AdError;

/* renamed from: com.facebook.ads.redexgen.X.1o */
/* loaded from: assets/audience_network.dex */
public class C34201o extends WebViewClient {
    public boolean A00 = false;
    public final C34051Z A01;
    public final InterfaceC34191n A02;
    public final boolean A03;

    public C34201o(C34051Z c34051z, InterfaceC34191n interfaceC34191n, boolean z) {
        this.A01 = c34051z;
        this.A02 = interfaceC34191n;
        this.A03 = z;
    }

    private void A00() {
        if (this.A03) {
            this.A02.ACM(AdError.CACHE_ERROR);
        } else {
            A01();
        }
    }

    private void A01() {
        InterfaceC34191n interfaceC34191n = this.A02;
        if (interfaceC34191n != null) {
            interfaceC34191n.ACN();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A02() {
        A00();
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        this.A00 = true;
        A01();
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        super.onPageStarted(webView, str, bitmap);
        new Handler().postDelayed(new C5496aE(this), this.A01.A08());
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        this.A00 = true;
        A02();
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        AbstractC4694NB.A02(C37847x.A2d);
        A00();
        return true;
    }
}
