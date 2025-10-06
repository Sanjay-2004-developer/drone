package com.iab.omid.library.amazon.publisher;

import android.os.Handler;
import android.webkit.WebView;
import com.iab.omid.library.amazon.adsession.AdSessionContext;
import com.iab.omid.library.amazon.adsession.C6502a;
import com.iab.omid.library.amazon.adsession.VerificationScriptResource;
import com.iab.omid.library.amazon.internal.C6515f;
import com.iab.omid.library.amazon.internal.C6516g;
import com.iab.omid.library.amazon.utils.C6527c;
import com.iab.omid.library.amazon.utils.C6530f;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.amazon.publisher.b */
/* loaded from: classes3.dex */
public class C6524b extends AdSessionStatePublisher {

    /* renamed from: f */
    private WebView f13676f;

    /* renamed from: g */
    private Long f13677g = null;

    /* renamed from: h */
    private final Map<String, VerificationScriptResource> f13678h;

    /* renamed from: i */
    private final String f13679i;

    /* renamed from: com.iab.omid.library.amazon.publisher.b$a */
    class a implements Runnable {

        /* renamed from: a */
        private final WebView f13680a;

        a() {
            this.f13680a = C6524b.this.f13676f;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f13680a.destroy();
        }
    }

    public C6524b(Map<String, VerificationScriptResource> map, String str) {
        this.f13678h = map;
        this.f13679i = str;
    }

    @Override // com.iab.omid.library.amazon.publisher.AdSessionStatePublisher
    /* renamed from: a */
    public void mo19086a(C6502a c6502a, AdSessionContext adSessionContext) {
        JSONObject jSONObject = new JSONObject();
        Map<String, VerificationScriptResource> injectedResourcesMap = adSessionContext.getInjectedResourcesMap();
        for (String str : injectedResourcesMap.keySet()) {
            C6527c.m19120a(jSONObject, str, injectedResourcesMap.get(str).toJsonObject());
        }
        m19087a(c6502a, adSessionContext, jSONObject);
    }

    @Override // com.iab.omid.library.amazon.publisher.AdSessionStatePublisher
    /* renamed from: b */
    public void mo19095b() {
        super.mo19095b();
        new Handler().postDelayed(new a(), Math.max(4000 - (this.f13677g == null ? 4000L : TimeUnit.MILLISECONDS.convert(C6530f.m19138b() - this.f13677g.longValue(), TimeUnit.NANOSECONDS)), 2000L));
        this.f13676f = null;
    }

    @Override // com.iab.omid.library.amazon.publisher.AdSessionStatePublisher
    /* renamed from: i */
    public void mo19103i() {
        super.mo19103i();
        m19105j();
    }

    /* renamed from: j */
    void m19105j() {
        WebView webView = new WebView(C6515f.m19045b().m19046a());
        this.f13676f = webView;
        webView.getSettings().setJavaScriptEnabled(true);
        this.f13676f.getSettings().setAllowContentAccess(false);
        m19082a(this.f13676f);
        C6516g.m19048a().m19065c(this.f13676f, this.f13679i);
        for (String str : this.f13678h.keySet()) {
            C6516g.m19048a().m19053a(this.f13676f, this.f13678h.get(str).getResourceUrl().toExternalForm(), str);
        }
        this.f13677g = Long.valueOf(C6530f.m19138b());
    }
}
