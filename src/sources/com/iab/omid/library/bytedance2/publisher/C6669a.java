package com.iab.omid.library.bytedance2.publisher;

import android.webkit.WebView;

/* renamed from: com.iab.omid.library.bytedance2.publisher.a */
/* loaded from: classes3.dex */
public class C6669a extends AdSessionStatePublisher {
    public C6669a(WebView webView) {
        if (webView != null && !webView.getSettings().getJavaScriptEnabled()) {
            webView.getSettings().setJavaScriptEnabled(true);
        }
        m19665a(webView);
    }
}
