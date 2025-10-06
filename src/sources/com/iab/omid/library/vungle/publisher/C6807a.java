package com.iab.omid.library.vungle.publisher;

import android.webkit.WebView;

/* renamed from: com.iab.omid.library.vungle.publisher.a */
/* loaded from: classes3.dex */
public class C6807a extends AdSessionStatePublisher {
    public C6807a(WebView webView) {
        if (webView != null && !webView.getSettings().getJavaScriptEnabled()) {
            webView.getSettings().setJavaScriptEnabled(true);
        }
        m20370a(webView);
    }
}
