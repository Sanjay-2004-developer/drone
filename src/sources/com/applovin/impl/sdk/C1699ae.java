package com.applovin.impl.sdk;

import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import com.applovin.impl.sdk.network.C1783i;
import com.applovin.impl.sdk.p103c.C1709b;
import com.applovin.impl.sdk.utils.AbstractC1812u;
import com.applovin.impl.sdk.utils.C1799h;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinPostbackListener;
import com.applovin.sdk.AppLovinSdkUtils;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import java.util.Collections;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/* renamed from: com.applovin.impl.sdk.ae */
/* loaded from: classes.dex */
public class C1699ae extends C1687ab {
    private WebView aFW;
    private final Set<WebView> aFX = Collections.synchronizedSet(new HashSet());
    private final C1820x logger;
    private final C1760n sdk;

    public C1699ae(C1760n c1760n) {
        this.sdk = c1760n;
        this.logger = c1760n.m9105BN();
    }

    /* renamed from: a */
    public void m8646a(final C1783i c1783i, final AppLovinPostbackListener appLovinPostbackListener) {
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.sdk.ae$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                C1699ae.this.m8641b(c1783i, appLovinPostbackListener);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m8641b(C1783i c1783i, AppLovinPostbackListener appLovinPostbackListener) {
        String appendQueryParameters = StringUtils.appendQueryParameters(c1783i.m9248zL(), c1783i.m9229HR(), ((Boolean) this.sdk.m9165a(C1709b.aOb)).booleanValue());
        if (this.aFW == null) {
            WebView m8642cN = m8642cN("<script>window.al_firePostback = function(url) {\n    setTimeout(function() {\n        var img = new Image();\n        img.src = url;\n    }, 100);\n}\n</script>");
            this.aFW = m8642cN;
            if (m8642cN == null) {
                if (C1820x.m10022Fn()) {
                    this.logger.m10036i("WebTrackerManager", "Failed to fire postback since web view could not be created");
                }
                appLovinPostbackListener.onPostbackFailure(appendQueryParameters, -1);
                return;
            }
        }
        String str = "al_firePostback('" + appendQueryParameters + "')";
        if (C1799h.m9650KW()) {
            this.aFW.evaluateJavascript(str, null);
        } else {
            this.aFW.loadUrl("javascript:" + str);
        }
        appLovinPostbackListener.onPostbackSuccess(appendQueryParameters);
    }

    /* renamed from: cM */
    public void m8647cM(final String str) {
        if (!AppLovinSdkUtils.isValidString(str)) {
            if (C1820x.m10022Fn()) {
                this.logger.m10036i("WebTrackerManager", "Failed to fire tracker due to empty script string");
            }
        } else {
            if (!str.startsWith("<script")) {
                if (C1820x.m10022Fn()) {
                    this.logger.m10036i("WebTrackerManager", "Failed to fire tracker due to improperly formatted script tag");
                    return;
                }
                return;
            }
            AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.sdk.ae$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    C1699ae.this.m8643cO(str);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: cO */
    public /* synthetic */ void m8643cO(String str) {
        final WebView m8642cN = m8642cN(str);
        if (m8642cN == null) {
            if (C1820x.m10022Fn()) {
                this.logger.m10036i("WebTrackerManager", "Failed to fire tracker since web view could not be created");
            }
        } else {
            this.aFX.add(m8642cN);
            AppLovinSdkUtils.runOnUiThreadDelayed(new Runnable() { // from class: com.applovin.impl.sdk.ae$$ExternalSyntheticLambda4
                @Override // java.lang.Runnable
                public final void run() {
                    C1699ae.this.m8645g(m8642cN);
                }
            }, ((Integer) this.sdk.m9165a(C1709b.aNG)).intValue());
        }
    }

    /* renamed from: cN */
    private WebView m8642cN(String str) {
        AbstractC1812u.m9879LF();
        WebView m9940b = AbstractC1812u.m9940b(C1760n.getApplicationContext(), "web tracker");
        if (m9940b == null) {
            return null;
        }
        m9940b.getSettings().setJavaScriptEnabled(true);
        m9940b.setWebViewClient(this);
        m9940b.loadData("<html><head><link rel=\"icon\" href=\"data:,\">" + str + "</head><body></body></html>", "text/html", C7963C.UTF8_NAME);
        return m9940b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public void m8645g(final WebView webView) {
        if (webView == null || !this.aFX.remove(webView)) {
            return;
        }
        Objects.requireNonNull(webView);
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.sdk.ae$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                webView.destroy();
            }
        });
    }

    @Override // com.applovin.impl.sdk.C1687ab, android.webkit.WebViewClient
    public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        if (webView == this.aFW) {
            AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.sdk.ae$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    C1699ae.this.m8640Fx();
                }
            });
        } else {
            m8645g(webView);
        }
        return super.onRenderProcessGone(webView, renderProcessGoneDetail);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Fx */
    public /* synthetic */ void m8640Fx() {
        this.aFW.destroy();
        this.aFW = null;
    }
}
