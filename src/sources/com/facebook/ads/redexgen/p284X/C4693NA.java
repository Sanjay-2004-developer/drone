package com.facebook.ads.redexgen.p284X;

import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;

/* renamed from: com.facebook.ads.redexgen.X.NA */
/* loaded from: assets/audience_network.dex */
public class C4693NA extends WebViewClient {
    public final /* synthetic */ AbstractC4694NB A00;

    public C4693NA(AbstractC4694NB abstractC4694NB) {
        this.A00 = abstractC4694NB;
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        AbstractC4694NB.A02(C37847x.A2e);
        return true;
    }
}
