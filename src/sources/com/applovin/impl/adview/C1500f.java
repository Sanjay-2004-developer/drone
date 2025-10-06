package com.applovin.impl.adview;

import android.webkit.WebView;
import android.webkit.WebViewRenderProcess;
import android.webkit.WebViewRenderProcessClient;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.p101ad.AbstractC1694e;
import com.applovin.impl.sdk.p104d.C1715b;

/* renamed from: com.applovin.impl.adview.f */
/* loaded from: classes.dex */
class C1500f {
    private final WebViewRenderProcessClient agN = new WebViewRenderProcessClient() { // from class: com.applovin.impl.adview.f.1
        @Override // android.webkit.WebViewRenderProcessClient
        public void onRenderProcessResponsive(WebView webView, WebViewRenderProcess webViewRenderProcess) {
        }

        @Override // android.webkit.WebViewRenderProcessClient
        public void onRenderProcessUnresponsive(WebView webView, WebViewRenderProcess webViewRenderProcess) {
            if (webView instanceof C1498d) {
                AbstractC1694e currentAd = ((C1498d) webView).getCurrentAd();
                C1500f.this.sdk.m9141Cd().m8749a(currentAd).m8751a(C1715b.aSE).m8750JL();
                C1500f.this.sdk.m9105BN();
                if (C1820x.m10022Fn()) {
                    C1500f.this.sdk.m9105BN().m10036i("AdWebViewRenderProcessClient", "WebView render process unresponsive for ad: " + currentAd);
                }
            }
        }
    };
    private final C1760n sdk;

    C1500f(C1760n c1760n) {
        this.sdk = c1760n;
    }

    /* renamed from: rt */
    WebViewRenderProcessClient m7012rt() {
        return this.agN;
    }
}
