package com.applovin.impl.adview;

import android.content.Intent;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Bundle;
import android.view.MotionEvent;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.applovin.adview.AppLovinAdView;
import com.applovin.impl.p075b.C1521a;
import com.applovin.impl.p075b.C1524d;
import com.applovin.impl.p075b.C1533m;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.C1687ab;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1787r;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.p101ad.AbstractC1694e;
import com.applovin.impl.sdk.p103c.C1709b;
import com.applovin.impl.sdk.p104d.C1715b;
import com.applovin.impl.sdk.p104d.C1717d;
import com.applovin.impl.sdk.utils.AbstractC1812u;
import com.applovin.impl.sdk.utils.AppLovinSdkExtraParameterKey;
import com.applovin.impl.sdk.utils.C1799h;
import com.applovin.impl.sdk.utils.C1810s;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinAdSize;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.HashMap;
import java.util.List;

/* renamed from: com.applovin.impl.adview.e */
/* loaded from: classes.dex */
public class C1499e extends C1687ab {
    private final C1496b agH;
    private final C1820x logger;
    private final C1760n sdk;

    public C1499e(C1496b c1496b, C1760n c1760n) {
        this.sdk = c1760n;
        this.logger = c1760n.m9105BN();
        this.agH = c1496b;
    }

    /* renamed from: rr */
    protected C1496b m7010rr() {
        return this.agH;
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        Uri url = webResourceRequest.getUrl();
        if (url != null) {
            return mo7009e(webView, url.toString());
        }
        if (!C1820x.m10022Fn()) {
            return false;
        }
        this.logger.m10036i("AdWebView", "No url found for request");
        return false;
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        return mo7009e(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public void onLoadResource(WebView webView, String str) {
        super.onLoadResource(webView, str);
        if (C1820x.m10022Fn()) {
            this.logger.m10034g("AdWebView", "Loaded resource: " + str);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        super.onPageFinished(webView, str);
        if (C1820x.m10022Fn()) {
            this.logger.m10034g("AdWebView", "Loaded URL: " + str);
        }
        C1496b c1496b = this.agH;
        if (c1496b != null) {
            c1496b.m6971d(webView, str);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        super.onReceivedError(webView, webResourceRequest, webResourceError);
        onReceivedError(webView, webResourceError.getErrorCode(), webResourceError.getDescription().toString(), webResourceRequest.getUrl().toString());
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i2, String str, String str2) {
        super.onReceivedError(webView, i2, str, str2);
        C1496b c1496b = this.agH;
        if (c1496b != null) {
            AbstractC1694e currentAd = c1496b.getCurrentAd();
            String str3 = "Received error with error code: " + i2 + " with description \\'" + str + "\\' for URL: " + str2;
            if (currentAd != null) {
                this.sdk.m9141Cd().m8749a(currentAd).m8752a(C1715b.aSA, str3).m8750JL();
            }
            if (C1820x.m10022Fn()) {
                this.logger.m10036i("AdWebView", str3 + " for ad: " + currentAd);
            }
        }
        if (AbstractC1812u.m9963dI(str2)) {
            this.sdk.m9156Cs().m9561b(str2, "adWebViewReceivedError", i2);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        C1496b c1496b = this.agH;
        if (c1496b != null) {
            AbstractC1694e currentAd = c1496b.getCurrentAd();
            this.sdk.m9141Cd().m8749a(currentAd).m8751a(C1715b.aSB).m8750JL();
            if (C1820x.m10022Fn()) {
                this.logger.m10036i("AdWebView", "Received HTTP error: " + webResourceResponse + "for url: " + webResourceRequest.getUrl() + " and ad: " + currentAd);
            }
        }
        if (AbstractC1812u.m9963dI(webResourceRequest.getUrl().toString())) {
            this.sdk.m9156Cs().m9561b(webResourceRequest.getUrl().toString(), "adWebViewReceivedHttpError", webResourceResponse.getStatusCode());
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        super.onReceivedSslError(webView, sslErrorHandler, sslError);
        C1496b c1496b = this.agH;
        if (c1496b != null) {
            AbstractC1694e currentAd = c1496b.getCurrentAd();
            String str = "Received SSL error: " + sslError;
            this.sdk.m9141Cd().m8749a(currentAd).m8752a(C1715b.aSD, str).m8750JL();
            if (C1820x.m10022Fn()) {
                this.logger.m10036i("AdWebView", str + " for ad: " + currentAd);
            }
        }
    }

    @Override // com.applovin.impl.sdk.C1687ab, android.webkit.WebViewClient
    public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        AppLovinBroadcastManager.sendBroadcast(new Intent("com.applovin.render_process_gone"), null);
        if (this.agH == null) {
            return true;
        }
        C1820x.m10024H("AdWebView", "Render process gone for ad: " + this.agH.getCurrentAd() + ". Process did crash: " + renderProcessGoneDetail.didCrash());
        AbstractC1694e currentAd = this.agH.getCurrentAd();
        if (currentAd != null) {
            this.sdk.m9141Cd().m8749a(currentAd).m8751a(C1715b.aSC).m8750JL();
            HashMap hashMap = new HashMap();
            hashMap.put("top_main_method", "onRenderProcessGone");
            hashMap.put("details", "size=" + currentAd.getSize() + ",ad_id=" + currentAd.getAdIdNumber() + ",dsp=" + currentAd.getDspName());
            if (C1799h.m9654La()) {
                hashMap.put("source", renderProcessGoneDetail.didCrash() ? "crash" : "non_crash");
            }
            this.sdk.m9156Cs().m9559a(C1787r.a.WEB_VIEW_ERROR, hashMap);
        }
        if (((Boolean) this.sdk.m9165a(C1709b.aQp)).booleanValue()) {
            if (renderProcessGoneDetail.didCrash() && ((Boolean) this.sdk.m9165a(C1709b.aQs)).booleanValue()) {
                throw new RuntimeException("Render process crashed. This is likely caused by a crash in an AppLovin ad with ID: " + (currentAd != null ? String.valueOf(currentAd.getAdIdNumber()) : "null"));
            }
            if (webView != null && webView.equals(this.agH.m6981qZ())) {
                this.agH.destroy();
                AppLovinAdSize size = this.agH.getSize();
                if (AbstractC1812u.m9953c(size)) {
                    this.agH.m6968a(size);
                    this.agH.resume();
                }
            }
        }
        return super.onRenderProcessGone(webView, renderProcessGoneDetail);
    }

    /* renamed from: e */
    protected boolean mo7009e(WebView webView, String str) {
        if (this.agH == null) {
            return true;
        }
        if (C1820x.m10022Fn()) {
            this.logger.m10034g("AdWebView", "Processing click on ad URL \"" + str + "\"");
        }
        if (str != null && (webView instanceof C1498d)) {
            Uri parse = Uri.parse(str);
            C1498d c1498d = (C1498d) webView;
            String scheme = parse.getScheme();
            String host = parse.getHost();
            String path = parse.getPath();
            AbstractC1694e currentAd = this.agH.getCurrentAd();
            if (currentAd == null) {
                if (C1820x.m10022Fn()) {
                    this.logger.m10036i("AdWebView", "Unable to process click, ad not found!");
                }
                return true;
            }
            boolean rz = c1498d.m7020rz();
            boolean z = !currentAd.m8595Gz() || rz;
            if ("applovin".equals(scheme) && "com.applovin.sdk".equals(host)) {
                if ("/adservice/close_ad".equals(path)) {
                    String str2 = this.sdk.getSettings().getExtraParameters().get(AppLovinSdkExtraParameterKey.CLOSE_URL_AD_VALUE);
                    if (StringUtils.isValidString(str2) && Boolean.parseBoolean(str2)) {
                        currentAd.setMaxAdValue("close_url", str);
                    }
                    m7008rs();
                } else if ("/adservice/expand_ad".equals(path)) {
                    if (currentAd.m8594Gy() && !rz) {
                        if (C1820x.m10022Fn()) {
                            this.logger.m10036i("AdWebView", "Skipping expand command without user interaction");
                        }
                        return true;
                    }
                    m7005b(c1498d.getLastClickEvent());
                } else if ("/adservice/contract_ad".equals(path)) {
                    m7007qT();
                } else {
                    if ("/adservice/no_op".equals(path)) {
                        return true;
                    }
                    if ("/adservice/load_url".equals(path)) {
                        if (currentAd.m8594Gy() && !rz) {
                            if (C1820x.m10022Fn()) {
                                this.logger.m10036i("AdWebView", "Skipping URL load command without user interaction");
                            }
                            return true;
                        }
                        C1810s.m9856a(parse, this.agH, this.sdk);
                    } else if ("/adservice/track_click_now".equals(path)) {
                        if (currentAd.m8594Gy() && !rz) {
                            if (C1820x.m10022Fn()) {
                                this.logger.m10036i("AdWebView", "Skipping click tracking command without user interaction");
                            }
                            return true;
                        }
                        if (currentAd instanceof C1521a) {
                            m7003a((C1521a) currentAd, c1498d);
                        } else {
                            m7001a(c1498d, Uri.parse("/adservice/track_click_now"));
                        }
                    } else if ("/adservice/deeplink".equals(path)) {
                        if (currentAd.m8594Gy() && !rz) {
                            if (C1820x.m10022Fn()) {
                                this.logger.m10036i("AdWebView", "Skipping deep link plus command without user interaction");
                            }
                            return true;
                        }
                        if (currentAd instanceof C1521a) {
                            C1521a c1521a = (C1521a) currentAd;
                            if (c1521a.m7139Ma()) {
                                m7003a(c1521a, c1498d);
                            }
                        }
                        m7001a(c1498d, parse);
                    } else if ("/adservice/postback".equals(path)) {
                        C1810s.m9857a(parse, currentAd, this.sdk);
                    } else if ("/playable_event".equals(path)) {
                        m7006i(parse);
                    } else if ("/adservice/direct_download".equals(path)) {
                        Bundle m9861t = C1810s.m9861t(parse);
                        if (currentAd instanceof C1521a) {
                            C1521a c1521a2 = (C1521a) currentAd;
                            if (c1521a2.m7139Ma()) {
                                m7004a(c1521a2, c1498d, m9861t);
                            }
                        }
                        m7002a(c1498d, currentAd.mo7123FK(), m9861t);
                    } else if ("/template_error".equals(path)) {
                        C1810s.m9859b(parse, currentAd, this.sdk);
                    } else if (this.agH.m6974qR() != null) {
                        if ("/video_began".equals(path)) {
                            this.agH.m6974qR().mo6922a(AbstractC1812u.m9898a(parse.getQueryParameter(IronSourceConstants.EVENTS_DURATION), 0.0d));
                        } else if ("/video_completed".equals(path)) {
                            this.agH.m6974qR().mo6924ru();
                        } else if ("/video_progress".equals(path)) {
                            this.agH.m6974qR().mo6923b(AbstractC1812u.m9898a(parse.getQueryParameter("percent_viewed"), 0.0d));
                        } else if ("/video_waiting".equals(path)) {
                            this.agH.m6974qR().mo6925rv();
                        } else if ("/video_resumed".equals(path)) {
                            this.agH.m6974qR().mo6926rw();
                        }
                    } else {
                        if (C1820x.m10022Fn()) {
                            this.logger.m10035h("AdWebView", "Unknown URL: " + str);
                        }
                        if (C1820x.m10022Fn()) {
                            this.logger.m10035h("AdWebView", "Path: " + path);
                        }
                    }
                }
            } else if (z) {
                List<String> m8612Hr = currentAd.m8612Hr();
                List<String> m8613Hs = currentAd.m8613Hs();
                if ((m8612Hr.isEmpty() || m8612Hr.contains(scheme)) && (m8613Hs.isEmpty() || m8613Hs.contains(host))) {
                    if (currentAd instanceof C1521a) {
                        C1521a c1521a3 = (C1521a) currentAd;
                        if (c1521a3.m7139Ma()) {
                            m7003a(c1521a3, c1498d);
                        }
                    }
                    m7001a(c1498d, parse);
                } else if (C1820x.m10022Fn()) {
                    this.logger.m10036i("AdWebView", "URL is not whitelisted - bypassing click");
                }
            }
        }
        return true;
    }

    /* renamed from: rs */
    private void m7008rs() {
        this.agH.m6976qU();
    }

    /* renamed from: b */
    private void m7005b(MotionEvent motionEvent) {
        this.agH.m6969b(motionEvent);
    }

    /* renamed from: qT */
    private void m7007qT() {
        this.agH.m6975qT();
    }

    /* renamed from: a */
    private void m7003a(C1521a c1521a, C1498d c1498d) {
        m7004a(c1521a, c1498d, (Bundle) null);
    }

    /* renamed from: a */
    private void m7004a(C1521a c1521a, C1498d c1498d, Bundle bundle) {
        C1524d m7136LX = c1521a.m7136LX();
        if (m7136LX != null) {
            C1533m.m7227a(m7136LX.m7184Mp(), this.agH.getSdk());
            m7002a(c1498d, m7136LX.m7182Mn(), bundle);
        }
    }

    /* renamed from: a */
    private void m7001a(C1498d c1498d, Uri uri) {
        m7002a(c1498d, uri, (Bundle) null);
    }

    /* renamed from: a */
    private void m7002a(C1498d c1498d, Uri uri, Bundle bundle) {
        AbstractC1694e currentAd = c1498d.getCurrentAd();
        AppLovinAdView m6980qY = this.agH.m6980qY();
        if (m6980qY != null && currentAd != null) {
            C1717d statsManagerHelper = c1498d.getStatsManagerHelper();
            if (statsManagerHelper != null) {
                statsManagerHelper.m8757JN();
            }
            if (currentAd instanceof C1521a) {
                ((C1521a) currentAd).getAdEventTracker().m8472Jg();
            }
            this.agH.m6965a(currentAd, m6980qY, uri, c1498d.getAndClearLastClickEvent(), bundle);
            return;
        }
        if (C1820x.m10022Fn()) {
            this.logger.m10036i("AdWebView", "Attempting to track click that is null or not an ApplovinAdView instance for clickedUri = " + uri);
        }
    }

    /* renamed from: i */
    private void m7006i(Uri uri) {
        String str;
        boolean booleanQueryParameter = uri.getBooleanQueryParameter("success", false);
        String queryParameter = uri.getQueryParameter("type");
        if (booleanQueryParameter) {
            str = "Tracked event: " + queryParameter;
        } else {
            str = "Failed to track event: " + queryParameter;
        }
        AbstractC1812u.m9964e(str, C1760n.getApplicationContext());
    }
}
