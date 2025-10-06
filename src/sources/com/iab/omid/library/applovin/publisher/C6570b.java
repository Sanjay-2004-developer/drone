package com.iab.omid.library.applovin.publisher;

import android.os.Handler;
import android.util.Log;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.iab.omid.library.applovin.adsession.AdSessionContext;
import com.iab.omid.library.applovin.adsession.C6548a;
import com.iab.omid.library.applovin.adsession.VerificationScriptResource;
import com.iab.omid.library.applovin.internal.C6561f;
import com.iab.omid.library.applovin.internal.C6562g;
import com.iab.omid.library.applovin.utils.C6573c;
import com.iab.omid.library.applovin.utils.C6576f;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.applovin.publisher.b */
/* loaded from: classes3.dex */
public class C6570b extends AdSessionStatePublisher {

    /* renamed from: g */
    private WebView f13803g;

    /* renamed from: h */
    private Long f13804h;

    /* renamed from: i */
    private final Map<String, VerificationScriptResource> f13805i;

    /* renamed from: j */
    private final String f13806j;

    /* renamed from: com.iab.omid.library.applovin.publisher.b$a */
    class a extends WebViewClient {
        a() {
        }

        @Override // android.webkit.WebViewClient
        public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            Log.w("NativeBridge", "WebView renderer gone: " + renderProcessGoneDetail.toString() + "for WebView: " + webView);
            if (C6570b.this.getWebView() == webView) {
                Log.w("NativeBridge", "Deallocating the Native bridge as it is unusable. No further events will be generated for this session.");
                C6570b.this.m19316a((WebView) null);
            }
            webView.destroy();
            return true;
        }
    }

    /* renamed from: com.iab.omid.library.applovin.publisher.b$b */
    class b implements Runnable {

        /* renamed from: a */
        private final WebView f13808a;

        b() {
            this.f13808a = C6570b.this.f13803g;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f13808a.destroy();
        }
    }

    public C6570b(String str, Map<String, VerificationScriptResource> map, String str2) {
        super(str);
        this.f13804h = null;
        this.f13805i = map;
        this.f13806j = str2;
    }

    @Override // com.iab.omid.library.applovin.publisher.AdSessionStatePublisher
    /* renamed from: a */
    public void mo19320a(C6548a c6548a, AdSessionContext adSessionContext) {
        JSONObject jSONObject = new JSONObject();
        Map<String, VerificationScriptResource> injectedResourcesMap = adSessionContext.getInjectedResourcesMap();
        for (String str : injectedResourcesMap.keySet()) {
            C6573c.m19354a(jSONObject, str, injectedResourcesMap.get(str).toJsonObject());
        }
        m19321a(c6548a, adSessionContext, jSONObject);
    }

    @Override // com.iab.omid.library.applovin.publisher.AdSessionStatePublisher
    /* renamed from: b */
    public void mo19329b() {
        super.mo19329b();
        new Handler().postDelayed(new b(), Math.max(4000 - (this.f13804h == null ? 4000L : TimeUnit.MILLISECONDS.convert(C6576f.m19372b() - this.f13804h.longValue(), TimeUnit.NANOSECONDS)), 2000L));
        this.f13803g = null;
    }

    @Override // com.iab.omid.library.applovin.publisher.AdSessionStatePublisher
    /* renamed from: i */
    public void mo19337i() {
        super.mo19337i();
        m19339j();
    }

    /* renamed from: j */
    void m19339j() {
        WebView webView = new WebView(C6561f.m19280b().m19281a());
        this.f13803g = webView;
        webView.getSettings().setJavaScriptEnabled(true);
        this.f13803g.getSettings().setAllowContentAccess(false);
        this.f13803g.getSettings().setAllowFileAccess(false);
        this.f13803g.setWebViewClient(new a());
        m19316a(this.f13803g);
        C6562g.m19283a().m19299c(this.f13803g, this.f13806j);
        for (String str : this.f13805i.keySet()) {
            C6562g.m19283a().m19298c(this.f13803g, this.f13805i.get(str).getResourceUrl().toExternalForm(), str);
        }
        this.f13804h = Long.valueOf(C6576f.m19372b());
    }
}
