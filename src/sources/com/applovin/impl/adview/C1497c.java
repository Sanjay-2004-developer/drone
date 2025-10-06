package com.applovin.impl.adview;

import android.content.Intent;
import android.webkit.ConsoleMessage;
import android.webkit.JsResult;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1787r;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.p101ad.AbstractC1694e;
import java.util.HashMap;

/* renamed from: com.applovin.impl.adview.c */
/* loaded from: classes.dex */
public class C1497c extends WebChromeClient {
    private final C1496b agH;
    private final C1820x logger;
    private final C1760n sdk;

    public C1497c(C1496b c1496b, C1760n c1760n) {
        this.sdk = c1760n;
        this.logger = c1760n.m9105BN();
        this.agH = c1496b;
    }

    @Override // android.webkit.WebChromeClient
    public void onProgressChanged(WebView webView, int i2) {
        C1496b c1496b;
        if (i2 != 100 || (c1496b = this.agH) == null) {
            return;
        }
        c1496b.m6970b(webView);
    }

    @Override // android.webkit.WebChromeClient
    public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
        String str = consoleMessage.messageLevel() + ": " + consoleMessage.sourceId() + ": " + consoleMessage.lineNumber() + ": " + consoleMessage.message();
        if (C1820x.m10022Fn()) {
            this.logger.m10033f("AdWebView", str);
        }
        if (consoleMessage.messageLevel() != ConsoleMessage.MessageLevel.ERROR) {
            return true;
        }
        if (!consoleMessage.message().contains("al_onPoststitialShow is not defined") && !consoleMessage.message().contains("al_showPostitial is not defined")) {
            return true;
        }
        m6984rl();
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
        if (!C1820x.m10022Fn()) {
            return true;
        }
        this.logger.m10035h("AdWebView", "Alert attempted: " + str2);
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsConfirm(WebView webView, String str, String str2, JsResult jsResult) {
        if (!C1820x.m10022Fn()) {
            return true;
        }
        this.logger.m10035h("AdWebView", "JS confirm attempted: " + str2);
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsBeforeUnload(WebView webView, String str, String str2, JsResult jsResult) {
        if (!C1820x.m10022Fn()) {
            return true;
        }
        this.logger.m10035h("AdWebView", "JS onBeforeUnload attempted: " + str2);
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public void onConsoleMessage(String str, int i2, String str2) {
        if (C1820x.m10022Fn()) {
            this.logger.m10035h("AdWebView", "console.log[" + i2 + "] :" + str);
        }
    }

    /* renamed from: rl */
    private void m6984rl() {
        AppLovinBroadcastManager.sendBroadcast(new Intent("com.applovin.al_onPoststitialShow_undefined"), null);
        AbstractC1694e currentAd = this.agH.getCurrentAd();
        if (currentAd != null) {
            HashMap hashMap = new HashMap();
            hashMap.put("top_main_method", "onPoststitialShowUndefined");
            hashMap.put("details", "size=" + currentAd.getSize() + ",ad_id=" + currentAd.getAdIdNumber() + ",dsp=" + currentAd.getDspName());
            this.sdk.m9156Cs().m9559a(C1787r.a.TEMPLATE_ERROR, hashMap);
        }
    }
}
