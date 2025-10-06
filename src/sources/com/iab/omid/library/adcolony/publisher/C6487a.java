package com.iab.omid.library.adcolony.publisher;

import android.webkit.WebView;

/* renamed from: com.iab.omid.library.adcolony.publisher.a */
/* loaded from: classes3.dex */
public class C6487a extends AdSessionStatePublisher {
    public C6487a(WebView webView) {
        if (webView != null && !webView.getSettings().getJavaScriptEnabled()) {
            webView.getSettings().setJavaScriptEnabled(true);
        }
        m18900a(webView);
    }
}
