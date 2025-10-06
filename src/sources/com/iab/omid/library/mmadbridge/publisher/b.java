package com.iab.omid.library.mmadbridge.publisher;

import android.os.Handler;
import android.webkit.WebView;
import com.iab.omid.library.mmadbridge.adsession.AdSessionContext;
import com.iab.omid.library.mmadbridge.adsession.VerificationScriptResource;
import com.iab.omid.library.mmadbridge.internal.g;
import com.iab.omid.library.mmadbridge.utils.c;
import com.iab.omid.library.mmadbridge.utils.f;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class b extends AdSessionStatePublisher {

    /* renamed from: f, reason: collision with root package name */
    private WebView f8667f;

    /* renamed from: g, reason: collision with root package name */
    private Long f8668g = null;

    /* renamed from: h, reason: collision with root package name */
    private final Map<String, VerificationScriptResource> f8669h;

    /* renamed from: i, reason: collision with root package name */
    private final String f8670i;

    class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        private final WebView f8671a;

        a() {
            this.f8671a = b.this.f8667f;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f8671a.destroy();
        }
    }

    public b(Map<String, VerificationScriptResource> map, String str) {
        this.f8669h = map;
        this.f8670i = str;
    }

    @Override // com.iab.omid.library.mmadbridge.publisher.AdSessionStatePublisher
    public void a(com.iab.omid.library.mmadbridge.adsession.a aVar, AdSessionContext adSessionContext) {
        JSONObject jSONObject = new JSONObject();
        Map<String, VerificationScriptResource> injectedResourcesMap = adSessionContext.getInjectedResourcesMap();
        for (String str : injectedResourcesMap.keySet()) {
            c.a(jSONObject, str, injectedResourcesMap.get(str).toJsonObject());
        }
        a(aVar, adSessionContext, jSONObject);
    }

    @Override // com.iab.omid.library.mmadbridge.publisher.AdSessionStatePublisher
    public void b() {
        super.b();
        new Handler().postDelayed(new a(), Math.max(4000 - (this.f8668g == null ? 4000L : TimeUnit.MILLISECONDS.convert(f.b() - this.f8668g.longValue(), TimeUnit.NANOSECONDS)), 2000L));
        this.f8667f = null;
    }

    @Override // com.iab.omid.library.mmadbridge.publisher.AdSessionStatePublisher
    public void i() {
        super.i();
        j();
    }

    void j() {
        WebView webView = new WebView(com.iab.omid.library.mmadbridge.internal.f.b().a());
        this.f8667f = webView;
        webView.getSettings().setJavaScriptEnabled(true);
        this.f8667f.getSettings().setAllowContentAccess(false);
        a(this.f8667f);
        g.a().c(this.f8667f, this.f8670i);
        for (String str : this.f8669h.keySet()) {
            g.a().a(this.f8667f, this.f8669h.get(str).getResourceUrl().toExternalForm(), str);
        }
        this.f8668g = Long.valueOf(f.b());
    }
}
