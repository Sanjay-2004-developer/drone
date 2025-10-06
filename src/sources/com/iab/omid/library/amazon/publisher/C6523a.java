package com.iab.omid.library.amazon.publisher;

import android.webkit.WebView;

/* renamed from: com.iab.omid.library.amazon.publisher.a */
/* loaded from: classes3.dex */
public class C6523a extends AdSessionStatePublisher {
    public C6523a(WebView webView) {
        if (webView != null && !webView.getSettings().getJavaScriptEnabled()) {
            webView.getSettings().setJavaScriptEnabled(true);
        }
        m19082a(webView);
    }
}
