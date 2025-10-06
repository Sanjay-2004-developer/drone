package com.iab.omid.library.ironsrc.publisher;

import android.os.Handler;
import android.webkit.WebView;
import com.iab.omid.library.ironsrc.adsession.AdSessionContext;
import com.iab.omid.library.ironsrc.adsession.VerificationScriptResource;
import com.iab.omid.library.ironsrc.internal.g;
import com.iab.omid.library.ironsrc.utils.c;
import com.iab.omid.library.ironsrc.utils.f;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class b extends AdSessionStatePublisher {

    /* renamed from: f, reason: collision with root package name */
    private WebView f8542f;

    /* renamed from: g, reason: collision with root package name */
    private Long f8543g = null;

    /* renamed from: h, reason: collision with root package name */
    private final Map<String, VerificationScriptResource> f8544h;

    /* renamed from: i, reason: collision with root package name */
    private final String f8545i;

    class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        private final WebView f8546a;

        a() {
            this.f8546a = b.this.f8542f;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f8546a.destroy();
        }
    }

    public b(Map<String, VerificationScriptResource> map, String str) {
        this.f8544h = map;
        this.f8545i = str;
    }

    @Override // com.iab.omid.library.ironsrc.publisher.AdSessionStatePublisher
    public void a(com.iab.omid.library.ironsrc.adsession.a aVar, AdSessionContext adSessionContext) {
        JSONObject jSONObject = new JSONObject();
        Map<String, VerificationScriptResource> injectedResourcesMap = adSessionContext.getInjectedResourcesMap();
        for (String str : injectedResourcesMap.keySet()) {
            c.a(jSONObject, str, injectedResourcesMap.get(str).toJsonObject());
        }
        a(aVar, adSessionContext, jSONObject);
    }

    @Override // com.iab.omid.library.ironsrc.publisher.AdSessionStatePublisher
    public void b() {
        super.b();
        new Handler().postDelayed(new a(), Math.max(4000 - (this.f8543g == null ? 4000L : TimeUnit.MILLISECONDS.convert(f.b() - this.f8543g.longValue(), TimeUnit.NANOSECONDS)), 2000L));
        this.f8542f = null;
    }

    @Override // com.iab.omid.library.ironsrc.publisher.AdSessionStatePublisher
    public void i() {
        super.i();
        j();
    }

    void j() {
        WebView webView = new WebView(com.iab.omid.library.ironsrc.internal.f.b().a());
        this.f8542f = webView;
        webView.getSettings().setJavaScriptEnabled(true);
        this.f8542f.getSettings().setAllowContentAccess(false);
        a(this.f8542f);
        g.a().c(this.f8542f, this.f8545i);
        for (String str : this.f8544h.keySet()) {
            g.a().a(this.f8542f, this.f8544h.get(str).getResourceUrl().toExternalForm(), str);
        }
        this.f8543g = Long.valueOf(f.b());
    }
}
