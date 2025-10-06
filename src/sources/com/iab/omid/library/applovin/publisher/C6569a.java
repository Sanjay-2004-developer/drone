package com.iab.omid.library.applovin.publisher;

import android.webkit.WebView;

/* renamed from: com.iab.omid.library.applovin.publisher.a */
/* loaded from: classes3.dex */
public class C6569a extends AdSessionStatePublisher {
    public C6569a(String str, WebView webView) {
        super(str);
        if (webView != null && !webView.getSettings().getJavaScriptEnabled()) {
            webView.getSettings().setJavaScriptEnabled(true);
        }
        m19316a(webView);
    }
}
