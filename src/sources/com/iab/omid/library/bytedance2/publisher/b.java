package com.iab.omid.library.bytedance2.publisher;

import android.os.Handler;
import android.webkit.WebView;
import com.iab.omid.library.bytedance2.adsession.AdSessionContext;
import com.iab.omid.library.bytedance2.adsession.VerificationScriptResource;
import com.iab.omid.library.bytedance2.internal.g;
import com.iab.omid.library.bytedance2.utils.c;
import com.iab.omid.library.bytedance2.utils.f;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class b extends AdSessionStatePublisher {

    /* renamed from: f, reason: collision with root package name */
    private WebView f8417f;

    /* renamed from: g, reason: collision with root package name */
    private Long f8418g = null;

    /* renamed from: h, reason: collision with root package name */
    private final Map<String, VerificationScriptResource> f8419h;

    /* renamed from: i, reason: collision with root package name */
    private final String f8420i;

    class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        private final WebView f8421a;

        a() {
            this.f8421a = b.this.f8417f;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f8421a.destroy();
        }
    }

    public b(Map<String, VerificationScriptResource> map, String str) {
        this.f8419h = map;
        this.f8420i = str;
    }

    @Override // com.iab.omid.library.bytedance2.publisher.AdSessionStatePublisher
    public void a(com.iab.omid.library.bytedance2.adsession.a aVar, AdSessionContext adSessionContext) {
        JSONObject jSONObject = new JSONObject();
        Map<String, VerificationScriptResource> injectedResourcesMap = adSessionContext.getInjectedResourcesMap();
        for (String str : injectedResourcesMap.keySet()) {
            c.a(jSONObject, str, injectedResourcesMap.get(str).toJsonObject());
        }
        a(aVar, adSessionContext, jSONObject);
    }

    @Override // com.iab.omid.library.bytedance2.publisher.AdSessionStatePublisher
    public void b() {
        super.b();
        new Handler().postDelayed(new a(), Math.max(4000 - (this.f8418g == null ? 4000L : TimeUnit.MILLISECONDS.convert(f.b() - this.f8418g.longValue(), TimeUnit.NANOSECONDS)), 2000L));
        this.f8417f = null;
    }

    @Override // com.iab.omid.library.bytedance2.publisher.AdSessionStatePublisher
    public void i() {
        super.i();
        j();
    }

    void j() {
        WebView webView = new WebView(com.iab.omid.library.bytedance2.internal.f.b().a());
        this.f8417f = webView;
        webView.getSettings().setJavaScriptEnabled(true);
        this.f8417f.getSettings().setAllowContentAccess(false);
        this.f8417f.getSettings().setAllowFileAccess(false);
        a(this.f8417f);
        g.a().c(this.f8417f, this.f8420i);
        for (String str : this.f8419h.keySet()) {
            g.a().a(this.f8417f, this.f8419h.get(str).getResourceUrl().toExternalForm(), str);
        }
        this.f8418g = Long.valueOf(f.b());
    }
}
