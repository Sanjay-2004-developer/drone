package com.facebook.ads.redexgen.p284X;

import android.view.View;
import android.webkit.WebView;

/* renamed from: com.facebook.ads.redexgen.X.Ms */
/* loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC4675Ms implements View.OnClickListener {
    public final /* synthetic */ C4679Mw A00;

    public ViewOnClickListenerC4675Ms(C4679Mw c4679Mw) {
        this.A00 = c4679Mw;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        WebView webView;
        WebView webView2;
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            webView = this.A00.A08;
            if (!webView.canGoBack()) {
                return;
            }
            webView2 = this.A00.A08;
            webView2.goBack();
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }
}
