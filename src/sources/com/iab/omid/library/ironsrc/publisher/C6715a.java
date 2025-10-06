package com.iab.omid.library.ironsrc.publisher;

import android.webkit.WebView;

/* renamed from: com.iab.omid.library.ironsrc.publisher.a */
/* loaded from: classes3.dex */
public class C6715a extends AdSessionStatePublisher {
    public C6715a(WebView webView) {
        if (webView != null && !webView.getSettings().getJavaScriptEnabled()) {
            webView.getSettings().setJavaScriptEnabled(true);
        }
        m19900a(webView);
    }
}
