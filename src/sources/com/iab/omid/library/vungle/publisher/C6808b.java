package com.iab.omid.library.vungle.publisher;

import android.os.Handler;
import android.util.Log;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.iab.omid.library.vungle.adsession.AdSessionContext;
import com.iab.omid.library.vungle.adsession.C6786a;
import com.iab.omid.library.vungle.adsession.VerificationScriptResource;
import com.iab.omid.library.vungle.internal.C6799f;
import com.iab.omid.library.vungle.internal.C6800g;
import com.iab.omid.library.vungle.utils.C6811c;
import com.iab.omid.library.vungle.utils.C6814f;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.vungle.publisher.b */
/* loaded from: classes3.dex */
public class C6808b extends AdSessionStatePublisher {

    /* renamed from: f */
    private WebView f14485f;

    /* renamed from: g */
    private Long f14486g = null;

    /* renamed from: h */
    private final Map<String, VerificationScriptResource> f14487h;

    /* renamed from: i */
    private final String f14488i;

    /* renamed from: com.iab.omid.library.vungle.publisher.b$a */
    class a extends WebViewClient {

        /* renamed from: a */
        String f14489a = "OMID NativeBridge WebViewClient";

        a() {
        }

        @Override // android.webkit.WebViewClient
        public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            Log.w(this.f14489a, "WebView renderer gone: " + renderProcessGoneDetail.toString());
            if (C6808b.this.getWebView() != webView) {
                return super.onRenderProcessGone(webView, renderProcessGoneDetail);
            }
            Log.w(this.f14489a, "Deallocating the Native bridge as it is unusable. No further events will be generated for this session.");
            C6808b.this.m20370a((WebView) null);
            webView.destroy();
            return true;
        }
    }

    /* renamed from: com.iab.omid.library.vungle.publisher.b$b */
    class b implements Runnable {

        /* renamed from: a */
        private final WebView f14491a;

        b() {
            this.f14491a = C6808b.this.f14485f;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f14491a.destroy();
        }
    }

    public C6808b(Map<String, VerificationScriptResource> map, String str) {
        this.f14487h = map;
        this.f14488i = str;
    }

    @Override // com.iab.omid.library.vungle.publisher.AdSessionStatePublisher
    /* renamed from: a */
    public void mo20374a(C6786a c6786a, AdSessionContext adSessionContext) {
        JSONObject jSONObject = new JSONObject();
        Map<String, VerificationScriptResource> injectedResourcesMap = adSessionContext.getInjectedResourcesMap();
        for (String str : injectedResourcesMap.keySet()) {
            C6811c.m20408a(jSONObject, str, injectedResourcesMap.get(str).toJsonObject());
        }
        m20375a(c6786a, adSessionContext, jSONObject);
    }

    @Override // com.iab.omid.library.vungle.publisher.AdSessionStatePublisher
    /* renamed from: b */
    public void mo20383b() {
        super.mo20383b();
        new Handler().postDelayed(new b(), Math.max(4000 - (this.f14486g == null ? 4000L : TimeUnit.MILLISECONDS.convert(C6814f.m20426b() - this.f14486g.longValue(), TimeUnit.NANOSECONDS)), 2000L));
        this.f14485f = null;
    }

    @Override // com.iab.omid.library.vungle.publisher.AdSessionStatePublisher
    /* renamed from: i */
    public void mo20391i() {
        super.mo20391i();
        m20393j();
    }

    /* renamed from: j */
    void m20393j() {
        WebView webView = new WebView(C6799f.m20333b().m20334a());
        this.f14485f = webView;
        webView.getSettings().setJavaScriptEnabled(true);
        this.f14485f.getSettings().setAllowContentAccess(false);
        this.f14485f.getSettings().setAllowFileAccess(false);
        this.f14485f.setWebViewClient(new a());
        m20370a(this.f14485f);
        C6800g.m20336a().m20353c(this.f14485f, this.f14488i);
        for (String str : this.f14487h.keySet()) {
            C6800g.m20336a().m20341a(this.f14485f, this.f14487h.get(str).getResourceUrl().toExternalForm(), str);
        }
        this.f14486g = Long.valueOf(C6814f.m20426b());
    }
}
