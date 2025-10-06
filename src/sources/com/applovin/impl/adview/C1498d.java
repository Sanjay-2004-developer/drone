package com.applovin.impl.adview;

import android.content.Context;
import android.net.Uri;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.applovin.impl.p075b.C1521a;
import com.applovin.impl.p075b.C1524d;
import com.applovin.impl.p075b.C1529i;
import com.applovin.impl.sdk.C1687ab;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.network.C1783i;
import com.applovin.impl.sdk.p101ad.AbstractC1694e;
import com.applovin.impl.sdk.p101ad.C1690a;
import com.applovin.impl.sdk.p103c.C1709b;
import com.applovin.impl.sdk.p104d.C1717d;
import com.applovin.impl.sdk.utils.AbstractC1812u;
import com.applovin.impl.sdk.utils.C1799h;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinPostbackListener;
import com.applovin.sdk.AppLovinSdkUtils;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.applovin.impl.adview.d */
/* loaded from: classes.dex */
public class C1498d extends C1503i {
    private static WebView agI;
    private boolean agJ;
    private boolean agK;
    private final List<String> agL;
    private final Object agM;
    private C1717d agj;
    private AbstractC1694e agq;
    private final C1820x logger;
    private final C1760n sdk;

    @Override // android.webkit.WebView, android.view.View
    public void computeScroll() {
    }

    @Override // android.webkit.WebView, android.view.View
    protected void onScrollChanged(int i2, int i3, int i4, int i5) {
    }

    @Override // android.view.View
    public void scrollTo(int i2, int i3) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: rp */
    public static /* synthetic */ void m6997rp() {
        m6995rn();
    }

    public C1498d(C1499e c1499e, C1760n c1760n, Context context) {
        super(context);
        this.agL = new ArrayList();
        this.agM = new Object();
        if (c1760n == null) {
            throw new IllegalArgumentException("No sdk specified.");
        }
        this.sdk = c1760n;
        this.logger = c1760n.m9105BN();
        setBackgroundColor(0);
        WebSettings settings = getSettings();
        settings.setSupportMultipleWindows(false);
        settings.setJavaScriptEnabled(true);
        setWebViewClient(c1499e != null ? c1499e : new C1687ab());
        setWebChromeClient(new C1497c(c1499e != null ? c1499e.m7010rr() : null, c1760n));
        setVerticalScrollBarEnabled(false);
        setHorizontalScrollBarEnabled(false);
        setScrollBarStyle(33554432);
        if (C1799h.m9656Lc() && ((Boolean) c1760n.m9165a(C1709b.aQt)).booleanValue()) {
            setWebViewRenderProcessClient(new C1500f(c1760n).m7012rt());
        }
        setOnTouchListener(new View.OnTouchListener() { // from class: com.applovin.impl.adview.d$$ExternalSyntheticLambda0
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                boolean m6988a;
                m6988a = C1498d.m6988a(view, motionEvent);
                return m6988a;
            }
        });
        setOnLongClickListener(new View.OnLongClickListener() { // from class: com.applovin.impl.adview.d$$ExternalSyntheticLambda1
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                boolean m6992h;
                m6992h = C1498d.this.m6992h(view);
                return m6992h;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ boolean m6988a(View view, MotionEvent motionEvent) {
        if (view.hasFocus()) {
            return false;
        }
        view.requestFocus();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public /* synthetic */ boolean m6992h(View view) {
        if (!C1820x.m10022Fn()) {
            return true;
        }
        this.logger.m10033f("AdWebView", "Received a LongClick event.");
        return true;
    }

    /* renamed from: a */
    public void m6998a(AbstractC1694e abstractC1694e) {
        if (!this.agJ) {
            this.agq = abstractC1694e;
            try {
                m6989b(abstractC1694e);
                if (AbstractC1812u.m9953c(abstractC1694e.getSize())) {
                    setVisibility(0);
                }
                if (abstractC1694e instanceof C1690a) {
                    C1690a c1690a = (C1690a) abstractC1694e;
                    String m8508FB = c1690a.m8508FB();
                    if (!c1690a.shouldInjectOpenMeasurementScriptDuringCaching() && c1690a.isOpenMeasurementEnabled()) {
                        m8508FB = this.sdk.m9153Cp().m8448dl(m8508FB);
                    }
                    if (AbstractC1812u.m9937al(C1760n.getApplicationContext())) {
                        m8508FB = AbstractC1812u.m9962dH(m8508FB);
                    }
                    loadDataWithBaseURL(abstractC1694e.m8608Hn(), m8508FB, "text/html", null, "");
                    if (C1820x.m10022Fn()) {
                        this.logger.m10033f("AdWebView", "AppLovinAd rendered");
                        return;
                    }
                    return;
                }
                if (abstractC1694e instanceof C1521a) {
                    C1521a c1521a = (C1521a) abstractC1694e;
                    C1524d m7136LX = c1521a.m7136LX();
                    if (m7136LX != null) {
                        C1529i m7183Mo = m7136LX.m7183Mo();
                        Uri m7204MB = m7183Mo.m7204MB();
                        String uri = m7204MB != null ? m7204MB.toString() : "";
                        String m7205MC = m7183Mo.m7205MC();
                        String m7140Mb = c1521a.m7140Mb();
                        if (!StringUtils.isValidString(uri) && !StringUtils.isValidString(m7205MC)) {
                            if (C1820x.m10022Fn()) {
                                this.logger.m10036i("AdWebView", "Unable to load companion ad. No resources provided.");
                                return;
                            }
                            return;
                        }
                        if (m7183Mo.m7203MA() == C1529i.a.STATIC) {
                            if (C1820x.m10022Fn()) {
                                this.logger.m10033f("AdWebView", "Rendering WebView for static VAST ad");
                            }
                            String m6993n = m6993n((String) this.sdk.m9165a(C1709b.aPp), uri);
                            if (c1521a.m7127LM() && c1521a.isOpenMeasurementEnabled() && c1521a.m7128LN()) {
                                m6993n = this.sdk.m9153Cp().m8448dl(m6993n);
                            }
                            loadDataWithBaseURL(abstractC1694e.m8608Hn(), m6993n, "text/html", null, "");
                            return;
                        }
                        if (m7183Mo.m7203MA() == C1529i.a.HTML) {
                            if (StringUtils.isValidString(m7205MC)) {
                                String m6993n2 = m6993n(m7140Mb, m7205MC);
                                if (StringUtils.isValidString(m6993n2)) {
                                    m7205MC = m6993n2;
                                }
                                if (c1521a.m7127LM() && c1521a.isOpenMeasurementEnabled() && !c1521a.shouldInjectOpenMeasurementScriptDuringCaching()) {
                                    m7205MC = this.sdk.m9153Cp().m8448dl(m7205MC);
                                }
                                if (C1820x.m10022Fn()) {
                                    this.logger.m10033f("AdWebView", "Rendering WebView for HTML VAST ad with resourceContents: " + m7205MC);
                                }
                                loadDataWithBaseURL(abstractC1694e.m8608Hn(), m7205MC, "text/html", null, "");
                                return;
                            }
                            if (StringUtils.isValidString(uri)) {
                                if (C1820x.m10022Fn()) {
                                    this.logger.m10033f("AdWebView", "Preparing to load HTML VAST ad resourceUri");
                                }
                                m6987a(uri, abstractC1694e.m8608Hn(), m7140Mb, this.sdk, c1521a);
                                return;
                            }
                            return;
                        }
                        if (m7183Mo.m7203MA() == C1529i.a.IFRAME) {
                            if (StringUtils.isValidString(uri)) {
                                if (C1820x.m10022Fn()) {
                                    this.logger.m10033f("AdWebView", "Preparing to load iFrame VAST ad resourceUri");
                                }
                                m6987a(uri, abstractC1694e.m8608Hn(), m7140Mb, this.sdk, c1521a);
                                return;
                            }
                            if (StringUtils.isValidString(m7205MC)) {
                                String m6993n3 = m6993n(m7140Mb, m7205MC);
                                if (StringUtils.isValidString(m6993n3)) {
                                    m7205MC = m6993n3;
                                }
                                if (c1521a.m7127LM() && c1521a.isOpenMeasurementEnabled() && !c1521a.shouldInjectOpenMeasurementScriptDuringCaching()) {
                                    m7205MC = this.sdk.m9153Cp().m8448dl(m7205MC);
                                }
                                if (C1820x.m10022Fn()) {
                                    this.logger.m10033f("AdWebView", "Rendering WebView for iFrame VAST ad with resourceContents: " + m7205MC);
                                }
                                loadDataWithBaseURL(abstractC1694e.m8608Hn(), m7205MC, "text/html", null, "");
                                return;
                            }
                            return;
                        }
                        if (C1820x.m10022Fn()) {
                            this.logger.m10036i("AdWebView", "Failed to render VAST companion ad of invalid type");
                            return;
                        }
                        return;
                    }
                    if (C1820x.m10022Fn()) {
                        this.logger.m10033f("AdWebView", "No companion ad provided.");
                        return;
                    }
                    return;
                }
                return;
            } catch (Throwable th) {
                throw new RuntimeException("Unable to render AppLovin ad (" + (abstractC1694e != null ? String.valueOf(abstractC1694e.getAdIdNumber()) : "null") + ") - " + th);
            }
        }
        C1820x.m10024H("AdWebView", "Ad can not be loaded in a destroyed webview");
    }

    /* renamed from: b */
    private void m6989b(AbstractC1694e abstractC1694e) {
        Boolean m7110sw;
        loadUrl("about:blank");
        int m8611Hq = this.agq.m8611Hq();
        if (m8611Hq >= 0) {
            setLayerType(m8611Hq, null);
        }
        if (C1799h.m9649KV()) {
            getSettings().setMediaPlaybackRequiresUserGesture(abstractC1694e.m8607Hm());
        }
        if (C1799h.m9650KW() && abstractC1694e.m8609Ho()) {
            setWebContentsDebuggingEnabled(true);
        }
        C1519y m8610Hp = abstractC1694e.m8610Hp();
        if (m8610Hp != null) {
            WebSettings settings = getSettings();
            WebSettings.PluginState m7097sj = m8610Hp.m7097sj();
            if (m7097sj != null) {
                settings.setPluginState(m7097sj);
            }
            Boolean m7098sk = m8610Hp.m7098sk();
            if (m7098sk != null) {
                settings.setAllowFileAccess(m7098sk.booleanValue());
            }
            Boolean m7099sl = m8610Hp.m7099sl();
            if (m7099sl != null) {
                settings.setLoadWithOverviewMode(m7099sl.booleanValue());
            }
            Boolean m7100sm = m8610Hp.m7100sm();
            if (m7100sm != null) {
                settings.setUseWideViewPort(m7100sm.booleanValue());
            }
            Boolean m7101sn = m8610Hp.m7101sn();
            if (m7101sn != null) {
                settings.setAllowContentAccess(m7101sn.booleanValue());
            }
            Boolean m7102so = m8610Hp.m7102so();
            if (m7102so != null) {
                settings.setBuiltInZoomControls(m7102so.booleanValue());
            }
            Boolean m7103sp = m8610Hp.m7103sp();
            if (m7103sp != null) {
                settings.setDisplayZoomControls(m7103sp.booleanValue());
            }
            Boolean m7104sq = m8610Hp.m7104sq();
            if (m7104sq != null) {
                settings.setSaveFormData(m7104sq.booleanValue());
            }
            Boolean m7105sr = m8610Hp.m7105sr();
            if (m7105sr != null) {
                settings.setGeolocationEnabled(m7105sr.booleanValue());
            }
            Boolean m7106ss = m8610Hp.m7106ss();
            if (m7106ss != null) {
                settings.setNeedInitialFocus(m7106ss.booleanValue());
            }
            Boolean m7107st = m8610Hp.m7107st();
            if (m7107st != null) {
                settings.setAllowFileAccessFromFileURLs(m7107st.booleanValue());
            }
            Boolean m7108su = m8610Hp.m7108su();
            if (m7108su != null) {
                settings.setAllowUniversalAccessFromFileURLs(m7108su.booleanValue());
            }
            Boolean m7111sx = m8610Hp.m7111sx();
            if (m7111sx != null) {
                settings.setLoadsImagesAutomatically(m7111sx.booleanValue());
            }
            Boolean m7112sy = m8610Hp.m7112sy();
            if (m7112sy != null) {
                settings.setBlockNetworkImage(m7112sy.booleanValue());
            }
            if (C1799h.m9651KX()) {
                Integer m7096si = m8610Hp.m7096si();
                if (m7096si != null) {
                    settings.setMixedContentMode(m7096si.intValue());
                }
                if (C1799h.m9652KY()) {
                    Boolean m7109sv = m8610Hp.m7109sv();
                    if (m7109sv != null) {
                        settings.setOffscreenPreRaster(m7109sv.booleanValue());
                    }
                    if (!C1799h.m9659Lf() || (m7110sw = m8610Hp.m7110sw()) == null) {
                        return;
                    }
                    settings.setAlgorithmicDarkeningAllowed(m7110sw.booleanValue());
                }
            }
        }
    }

    /* renamed from: bq */
    public void m6999bq(String str) {
        if (((Boolean) this.sdk.m9165a(C1709b.aQS)).booleanValue()) {
            if (this.agK) {
                m6990br(str);
                return;
            }
            synchronized (this.agL) {
                this.agL.add(str);
            }
            return;
        }
        m6990br(str);
    }

    /* renamed from: br */
    private void m6990br(String str) {
        try {
            if (C1820x.m10022Fn()) {
                this.logger.m10033f("AdWebView", "Forwarding \"" + str + "\" to ad template");
            }
            loadUrl(str);
        } catch (Throwable th) {
            if (C1820x.m10022Fn()) {
                this.logger.m10032c("AdWebView", "Unable to forward to template", th);
            }
            this.sdk.m9156Cs().m9562d("AdWebView", str, th);
        }
    }

    /* renamed from: rm */
    private void m6994rm() {
        synchronized (this.agM) {
            Iterator<String> it = this.agL.iterator();
            while (it.hasNext()) {
                m6990br(it.next());
            }
            this.agL.clear();
        }
    }

    @Override // android.webkit.WebView
    public void destroy() {
        this.agJ = true;
        this.agK = false;
        super.destroy();
    }

    AbstractC1694e getCurrentAd() {
        return this.agq;
    }

    /* renamed from: a */
    private void m6987a(String str, String str2, String str3, C1760n c1760n, C1521a c1521a) {
        String m6993n = m6993n(str3, str);
        if (StringUtils.isValidString(m6993n)) {
            if (c1521a.m7127LM() && c1521a.isOpenMeasurementEnabled() && !c1521a.shouldInjectOpenMeasurementScriptDuringCaching()) {
                m6993n = c1760n.m9153Cp().m8448dl(m6993n);
            }
            String str4 = m6993n;
            if (C1820x.m10022Fn()) {
                this.logger.m10033f("AdWebView", "Rendering webview for VAST ad with resourceContents : " + str4);
            }
            loadDataWithBaseURL(str2, str4, "text/html", null, "");
            return;
        }
        String m6993n2 = m6993n((String) c1760n.m9165a(C1709b.aPq), str);
        if (StringUtils.isValidString(m6993n2)) {
            if (c1521a.m7127LM() && c1521a.isOpenMeasurementEnabled()) {
                m6993n2 = c1760n.m9153Cp().m8448dl(m6993n2);
            }
            String str5 = m6993n2;
            if (C1820x.m10022Fn()) {
                this.logger.m10033f("AdWebView", "Rendering webview for VAST ad with resourceContents : " + str5);
            }
            loadDataWithBaseURL(str2, str5, "text/html", null, "");
            return;
        }
        if (C1820x.m10022Fn()) {
            this.logger.m10033f("AdWebView", "Rendering webview for VAST ad with resourceURL : " + str);
        }
        loadUrl(str);
    }

    /* renamed from: n */
    private String m6993n(String str, String str2) {
        if (StringUtils.isValidString(str)) {
            return str.replace("{SOURCE}", str2);
        }
        return null;
    }

    /* renamed from: a */
    public static void m6985a(final C1783i c1783i, final C1760n c1760n, final AppLovinPostbackListener appLovinPostbackListener) {
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.adview.d$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                C1498d.m6986a(C1783i.this, appLovinPostbackListener, c1760n);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ void m6986a(C1783i c1783i, AppLovinPostbackListener appLovinPostbackListener, C1760n c1760n) {
        String zL = c1783i.m9248zL();
        m6995rn();
        if (agI == null) {
            appLovinPostbackListener.onPostbackFailure(zL, -1);
            return;
        }
        if (c1783i.m9229HR() != null) {
            zL = StringUtils.appendQueryParameters(zL, c1783i.m9229HR(), ((Boolean) c1760n.m9165a(C1709b.aOb)).booleanValue());
        }
        String str = "al_firePostback('" + zL + "');";
        if (C1799h.m9650KW()) {
            agI.evaluateJavascript(str, null);
        } else {
            agI.loadUrl("javascript:" + str);
        }
        appLovinPostbackListener.onPostbackSuccess(zL);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: rn */
    public static void m6995rn() {
        if (agI != null) {
            return;
        }
        WebView m9940b = AbstractC1812u.m9940b(C1760n.getApplicationContext(), "postbacks");
        agI = m9940b;
        if (m9940b == null) {
            return;
        }
        m9940b.getSettings().setJavaScriptEnabled(true);
        agI.loadData("<html><head>\n<script type=\"text/javascript\">\n    window.al_firePostback = function(postback) {\n    setTimeout(function() {\n        var img = new Image();\n        img.src = postback;\n    }, 100);\n};\n</script></head>\n<body></body></html>", "text/html", C7963C.UTF8_NAME);
        agI.setWebViewClient(new AnonymousClass1());
    }

    /* renamed from: com.applovin.impl.adview.d$1, reason: invalid class name */
    class AnonymousClass1 extends C1687ab {
        AnonymousClass1() {
        }

        @Override // com.applovin.impl.sdk.C1687ab, android.webkit.WebViewClient
        public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            if (webView == C1498d.agI) {
                C1498d.agI.destroy();
                WebView unused = C1498d.agI = null;
                AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.adview.d$1$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        C1498d.m6997rp();
                    }
                });
            }
            return super.onRenderProcessGone(webView, renderProcessGoneDetail);
        }
    }

    public C1717d getStatsManagerHelper() {
        return this.agj;
    }

    public void setStatsManagerHelper(C1717d c1717d) {
        this.agj = c1717d;
    }

    public void setAdHtmlLoaded(boolean z) {
        this.agK = z;
        if (z && ((Boolean) this.sdk.m9165a(C1709b.aQS)).booleanValue()) {
            m6994rm();
        }
    }
}
