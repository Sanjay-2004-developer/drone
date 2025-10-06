package com.applovin.impl.sdk;

import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.applovin.impl.sdk.C1787r;
import com.applovin.impl.sdk.p103c.C1709b;
import com.applovin.impl.sdk.utils.C1799h;
import java.util.HashMap;

/* renamed from: com.applovin.impl.sdk.ab */
/* loaded from: classes.dex */
public class C1687ab extends WebViewClient {
    @Override // android.webkit.WebViewClient
    public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        HashMap hashMap = new HashMap();
        hashMap.put("top_main_method", "onRenderProcessGone");
        if (C1799h.m9654La()) {
            hashMap.put("source", renderProcessGoneDetail.didCrash() ? "crash" : "non_crash");
            hashMap.put("details", "renderer_priority_at_exit=" + renderProcessGoneDetail.rendererPriorityAtExit());
        }
        C1760n.aAC.m9156Cs().m9560a(C1787r.a.WEB_VIEW_ERROR, hashMap, ((Long) C1760n.aAC.m9165a(C1709b.aOj)).longValue());
        C1820x.m10019D("RenderProcessGoneHandlingWebViewClient", "onRenderProcessGone() handled");
        return true;
    }
}
