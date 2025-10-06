package com.iab.omid.library.bytedance2.publisher;

import android.os.Handler;
import android.webkit.WebView;
import com.iab.omid.library.bytedance2.adsession.AdSessionContext;
import com.iab.omid.library.bytedance2.adsession.C6648a;
import com.iab.omid.library.bytedance2.adsession.VerificationScriptResource;
import com.iab.omid.library.bytedance2.internal.C6661f;
import com.iab.omid.library.bytedance2.internal.C6662g;
import com.iab.omid.library.bytedance2.utils.C6673c;
import com.iab.omid.library.bytedance2.utils.C6676f;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.bytedance2.publisher.b */
/* loaded from: classes3.dex */
public class C6670b extends AdSessionStatePublisher {

    /* renamed from: f */
    private WebView f14109f;

    /* renamed from: g */
    private Long f14110g = null;

    /* renamed from: h */
    private final Map<String, VerificationScriptResource> f14111h;

    /* renamed from: i */
    private final String f14112i;

    /* renamed from: com.iab.omid.library.bytedance2.publisher.b$a */
    class a implements Runnable {

        /* renamed from: a */
        private final WebView f14113a;

        a() {
            this.f14113a = C6670b.this.f14109f;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f14113a.destroy();
        }
    }

    public C6670b(Map<String, VerificationScriptResource> map, String str) {
        this.f14111h = map;
        this.f14112i = str;
    }

    @Override // com.iab.omid.library.bytedance2.publisher.AdSessionStatePublisher
    /* renamed from: a */
    public void mo19669a(C6648a c6648a, AdSessionContext adSessionContext) {
        JSONObject jSONObject = new JSONObject();
        Map<String, VerificationScriptResource> injectedResourcesMap = adSessionContext.getInjectedResourcesMap();
        for (String str : injectedResourcesMap.keySet()) {
            C6673c.m19703a(jSONObject, str, injectedResourcesMap.get(str).toJsonObject());
        }
        m19670a(c6648a, adSessionContext, jSONObject);
    }

    @Override // com.iab.omid.library.bytedance2.publisher.AdSessionStatePublisher
    /* renamed from: b */
    public void mo19678b() {
        super.mo19678b();
        new Handler().postDelayed(new a(), Math.max(4000 - (this.f14110g == null ? 4000L : TimeUnit.MILLISECONDS.convert(C6676f.m19721b() - this.f14110g.longValue(), TimeUnit.NANOSECONDS)), 2000L));
        this.f14109f = null;
    }

    @Override // com.iab.omid.library.bytedance2.publisher.AdSessionStatePublisher
    /* renamed from: i */
    public void mo19686i() {
        super.mo19686i();
        m19688j();
    }

    /* renamed from: j */
    void m19688j() {
        WebView webView = new WebView(C6661f.m19628b().m19629a());
        this.f14109f = webView;
        webView.getSettings().setJavaScriptEnabled(true);
        this.f14109f.getSettings().setAllowContentAccess(false);
        this.f14109f.getSettings().setAllowFileAccess(false);
        m19665a(this.f14109f);
        C6662g.m19631a().m19648c(this.f14109f, this.f14112i);
        for (String str : this.f14111h.keySet()) {
            C6662g.m19631a().m19636a(this.f14109f, this.f14111h.get(str).getResourceUrl().toExternalForm(), str);
        }
        this.f14110g = Long.valueOf(C6676f.m19721b());
    }
}
