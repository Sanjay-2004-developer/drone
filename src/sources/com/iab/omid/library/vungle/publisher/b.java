package com.iab.omid.library.vungle.publisher;

import android.os.Handler;
import android.util.Log;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.iab.omid.library.vungle.adsession.AdSessionContext;
import com.iab.omid.library.vungle.adsession.VerificationScriptResource;
import com.iab.omid.library.vungle.internal.g;
import com.iab.omid.library.vungle.utils.c;
import com.iab.omid.library.vungle.utils.f;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class b extends AdSessionStatePublisher {

    /* renamed from: f, reason: collision with root package name */
    private WebView f8793f;

    /* renamed from: g, reason: collision with root package name */
    private Long f8794g = null;

    /* renamed from: h, reason: collision with root package name */
    private final Map<String, VerificationScriptResource> f8795h;

    /* renamed from: i, reason: collision with root package name */
    private final String f8796i;

    class a extends WebViewClient {

        /* renamed from: a, reason: collision with root package name */
        String f8797a = "OMID NativeBridge WebViewClient";

        a() {
        }

        @Override // android.webkit.WebViewClient
        public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            Log.w(this.f8797a, "WebView renderer gone: " + renderProcessGoneDetail.toString());
            if (b.this.getWebView() != webView) {
                return super.onRenderProcessGone(webView, renderProcessGoneDetail);
            }
            Log.w(this.f8797a, "Deallocating the Native bridge as it is unusable. No further events will be generated for this session.");
            b.this.a((WebView) null);
            webView.destroy();
            return true;
        }
    }

    /* renamed from: com.iab.omid.library.vungle.publisher.b$b, reason: collision with other inner class name */
    class RunnableC0209b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        private final WebView f8799a;

        RunnableC0209b() {
            this.f8799a = b.this.f8793f;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f8799a.destroy();
        }
    }

    public b(Map<String, VerificationScriptResource> map, String str) {
        this.f8795h = map;
        this.f8796i = str;
    }

    @Override // com.iab.omid.library.vungle.publisher.AdSessionStatePublisher
    public void a(com.iab.omid.library.vungle.adsession.a aVar, AdSessionContext adSessionContext) {
        JSONObject jSONObject = new JSONObject();
        Map<String, VerificationScriptResource> injectedResourcesMap = adSessionContext.getInjectedResourcesMap();
        for (String str : injectedResourcesMap.keySet()) {
            c.a(jSONObject, str, injectedResourcesMap.get(str).toJsonObject());
        }
        a(aVar, adSessionContext, jSONObject);
    }

    @Override // com.iab.omid.library.vungle.publisher.AdSessionStatePublisher
    public void b() {
        super.b();
        new Handler().postDelayed(new RunnableC0209b(), Math.max(4000 - (this.f8794g == null ? 4000L : TimeUnit.MILLISECONDS.convert(f.b() - this.f8794g.longValue(), TimeUnit.NANOSECONDS)), 2000L));
        this.f8793f = null;
    }

    @Override // com.iab.omid.library.vungle.publisher.AdSessionStatePublisher
    public void i() {
        super.i();
        j();
    }

    void j() {
        WebView webView = new WebView(com.iab.omid.library.vungle.internal.f.b().a());
        this.f8793f = webView;
        webView.getSettings().setJavaScriptEnabled(true);
        this.f8793f.getSettings().setAllowContentAccess(false);
        this.f8793f.getSettings().setAllowFileAccess(false);
        this.f8793f.setWebViewClient(new a());
        a(this.f8793f);
        g.a().c(this.f8793f, this.f8796i);
        for (String str : this.f8795h.keySet()) {
            g.a().a(this.f8793f, this.f8795h.get(str).getResourceUrl().toExternalForm(), str);
        }
        this.f8794g = Long.valueOf(f.b());
    }
}
