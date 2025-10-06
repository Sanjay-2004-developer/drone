package com.iab.omid.library.bigosg.p300g;

import android.webkit.WebView;

/* renamed from: com.iab.omid.library.bigosg.g.b */
/* loaded from: classes3.dex */
public final class C6635b extends AbstractC6634a {
    public C6635b(WebView webView) {
        if (webView != null && !webView.getSettings().getJavaScriptEnabled()) {
            webView.getSettings().setJavaScriptEnabled(true);
        }
        m19531a(webView);
    }
}
