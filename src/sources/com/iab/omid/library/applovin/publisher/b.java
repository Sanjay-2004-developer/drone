package com.iab.omid.library.applovin.publisher;

import android.os.Handler;
import android.util.Log;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.iab.omid.library.applovin.adsession.AdSessionContext;
import com.iab.omid.library.applovin.adsession.VerificationScriptResource;
import com.iab.omid.library.applovin.internal.g;
import com.iab.omid.library.applovin.utils.c;
import com.iab.omid.library.applovin.utils.f;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class b extends AdSessionStatePublisher {

    /* renamed from: g, reason: collision with root package name */
    private WebView f8111g;

    /* renamed from: h, reason: collision with root package name */
    private Long f8112h;

    /* renamed from: i, reason: collision with root package name */
    private final Map<String, VerificationScriptResource> f8113i;

    /* renamed from: j, reason: collision with root package name */
    private final String f8114j;

    class a extends WebViewClient {
        a() {
        }

        @Override // android.webkit.WebViewClient
        public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            Log.w("NativeBridge", "WebView renderer gone: " + renderProcessGoneDetail.toString() + "for WebView: " + webView);
            if (b.this.getWebView() == webView) {
                Log.w("NativeBridge", "Deallocating the Native bridge as it is unusable. No further events will be generated for this session.");
                b.this.a((WebView) null);
            }
            webView.destroy();
            return true;
        }
    }

    /* renamed from: com.iab.omid.library.applovin.publisher.b$b, reason: collision with other inner class name */
    class RunnableC0193b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        private final WebView f8116a;

        RunnableC0193b() {
            this.f8116a = b.this.f8111g;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f8116a.destroy();
        }
    }

    public b(String str, Map<String, VerificationScriptResource> map, String str2) {
        super(str);
        this.f8112h = null;
        this.f8113i = map;
        this.f8114j = str2;
    }

    @Override // com.iab.omid.library.applovin.publisher.AdSessionStatePublisher
    public void a(com.iab.omid.library.applovin.adsession.a aVar, AdSessionContext adSessionContext) {
        JSONObject jSONObject = new JSONObject();
        Map<String, VerificationScriptResource> injectedResourcesMap = adSessionContext.getInjectedResourcesMap();
        for (String str : injectedResourcesMap.keySet()) {
            c.a(jSONObject, str, injectedResourcesMap.get(str).toJsonObject());
        }
        a(aVar, adSessionContext, jSONObject);
    }

    @Override // com.iab.omid.library.applovin.publisher.AdSessionStatePublisher
    public void b() {
        super.b();
        new Handler().postDelayed(new RunnableC0193b(), Math.max(4000 - (this.f8112h == null ? 4000L : TimeUnit.MILLISECONDS.convert(f.b() - this.f8112h.longValue(), TimeUnit.NANOSECONDS)), 2000L));
        this.f8111g = null;
    }

    @Override // com.iab.omid.library.applovin.publisher.AdSessionStatePublisher
    public void i() {
        super.i();
        j();
    }

    void j() {
        WebView webView = new WebView(com.iab.omid.library.applovin.internal.f.b().a());
        this.f8111g = webView;
        webView.getSettings().setJavaScriptEnabled(true);
        this.f8111g.getSettings().setAllowContentAccess(false);
        this.f8111g.getSettings().setAllowFileAccess(false);
        this.f8111g.setWebViewClient(new a());
        a(this.f8111g);
        g.a().c(this.f8111g, this.f8114j);
        for (String str : this.f8113i.keySet()) {
            g.a().c(this.f8111g, this.f8113i.get(str).getResourceUrl().toExternalForm(), str);
        }
        this.f8112h = Long.valueOf(f.b());
    }
}
