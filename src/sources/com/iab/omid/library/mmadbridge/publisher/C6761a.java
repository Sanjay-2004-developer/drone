package com.iab.omid.library.mmadbridge.publisher;

import android.webkit.WebView;

/* renamed from: com.iab.omid.library.mmadbridge.publisher.a */
/* loaded from: classes3.dex */
public class C6761a extends AdSessionStatePublisher {
    public C6761a(WebView webView) {
        if (webView != null && !webView.getSettings().getJavaScriptEnabled()) {
            webView.getSettings().setJavaScriptEnabled(true);
        }
        m20135a(webView);
    }
}
