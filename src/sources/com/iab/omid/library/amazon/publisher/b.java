package com.iab.omid.library.amazon.publisher;

import android.os.Handler;
import android.webkit.WebView;
import com.iab.omid.library.amazon.adsession.AdSessionContext;
import com.iab.omid.library.amazon.adsession.VerificationScriptResource;
import com.iab.omid.library.amazon.internal.g;
import com.iab.omid.library.amazon.utils.c;
import com.iab.omid.library.amazon.utils.f;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class b extends AdSessionStatePublisher {

    /* renamed from: f, reason: collision with root package name */
    private WebView f7984f;

    /* renamed from: g, reason: collision with root package name */
    private Long f7985g = null;

    /* renamed from: h, reason: collision with root package name */
    private final Map<String, VerificationScriptResource> f7986h;

    /* renamed from: i, reason: collision with root package name */
    private final String f7987i;

    class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        private final WebView f7988a;

        a() {
            this.f7988a = b.this.f7984f;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f7988a.destroy();
        }
    }

    public b(Map<String, VerificationScriptResource> map, String str) {
        this.f7986h = map;
        this.f7987i = str;
    }

    @Override // com.iab.omid.library.amazon.publisher.AdSessionStatePublisher
    public void a(com.iab.omid.library.amazon.adsession.a aVar, AdSessionContext adSessionContext) {
        JSONObject jSONObject = new JSONObject();
        Map<String, VerificationScriptResource> injectedResourcesMap = adSessionContext.getInjectedResourcesMap();
        for (String str : injectedResourcesMap.keySet()) {
            c.a(jSONObject, str, injectedResourcesMap.get(str).toJsonObject());
        }
        a(aVar, adSessionContext, jSONObject);
    }

    @Override // com.iab.omid.library.amazon.publisher.AdSessionStatePublisher
    public void b() {
        super.b();
        new Handler().postDelayed(new a(), Math.max(4000 - (this.f7985g == null ? 4000L : TimeUnit.MILLISECONDS.convert(f.b() - this.f7985g.longValue(), TimeUnit.NANOSECONDS)), 2000L));
        this.f7984f = null;
    }

    @Override // com.iab.omid.library.amazon.publisher.AdSessionStatePublisher
    public void i() {
        super.i();
        j();
    }

    void j() {
        WebView webView = new WebView(com.iab.omid.library.amazon.internal.f.b().a());
        this.f7984f = webView;
        webView.getSettings().setJavaScriptEnabled(true);
        this.f7984f.getSettings().setAllowContentAccess(false);
        a(this.f7984f);
        g.a().c(this.f7984f, this.f7987i);
        for (String str : this.f7986h.keySet()) {
            g.a().a(this.f7984f, this.f7986h.get(str).getResourceUrl().toExternalForm(), str);
        }
        this.f7985g = Long.valueOf(f.b());
    }
}
