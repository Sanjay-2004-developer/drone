package com.iab.omid.library.ironsrc.publisher;

import android.os.Handler;
import android.webkit.WebView;
import com.iab.omid.library.ironsrc.adsession.AdSessionContext;
import com.iab.omid.library.ironsrc.adsession.C6694a;
import com.iab.omid.library.ironsrc.adsession.VerificationScriptResource;
import com.iab.omid.library.ironsrc.internal.C6707f;
import com.iab.omid.library.ironsrc.internal.C6708g;
import com.iab.omid.library.ironsrc.utils.C6719c;
import com.iab.omid.library.ironsrc.utils.C6722f;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.ironsrc.publisher.b */
/* loaded from: classes3.dex */
public class C6716b extends AdSessionStatePublisher {

    /* renamed from: f */
    private WebView f14234f;

    /* renamed from: g */
    private Long f14235g = null;

    /* renamed from: h */
    private final Map<String, VerificationScriptResource> f14236h;

    /* renamed from: i */
    private final String f14237i;

    /* renamed from: com.iab.omid.library.ironsrc.publisher.b$a */
    class a implements Runnable {

        /* renamed from: a */
        private final WebView f14238a;

        a() {
            this.f14238a = C6716b.this.f14234f;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f14238a.destroy();
        }
    }

    public C6716b(Map<String, VerificationScriptResource> map, String str) {
        this.f14236h = map;
        this.f14237i = str;
    }

    @Override // com.iab.omid.library.ironsrc.publisher.AdSessionStatePublisher
    /* renamed from: a */
    public void mo19904a(C6694a c6694a, AdSessionContext adSessionContext) {
        JSONObject jSONObject = new JSONObject();
        Map<String, VerificationScriptResource> injectedResourcesMap = adSessionContext.getInjectedResourcesMap();
        for (String str : injectedResourcesMap.keySet()) {
            C6719c.m19938a(jSONObject, str, injectedResourcesMap.get(str).toJsonObject());
        }
        m19905a(c6694a, adSessionContext, jSONObject);
    }

    @Override // com.iab.omid.library.ironsrc.publisher.AdSessionStatePublisher
    /* renamed from: b */
    public void mo19913b() {
        super.mo19913b();
        new Handler().postDelayed(new a(), Math.max(4000 - (this.f14235g == null ? 4000L : TimeUnit.MILLISECONDS.convert(C6722f.m19956b() - this.f14235g.longValue(), TimeUnit.NANOSECONDS)), 2000L));
        this.f14234f = null;
    }

    @Override // com.iab.omid.library.ironsrc.publisher.AdSessionStatePublisher
    /* renamed from: i */
    public void mo19921i() {
        super.mo19921i();
        m19923j();
    }

    /* renamed from: j */
    void m19923j() {
        WebView webView = new WebView(C6707f.m19863b().m19864a());
        this.f14234f = webView;
        webView.getSettings().setJavaScriptEnabled(true);
        this.f14234f.getSettings().setAllowContentAccess(false);
        m19900a(this.f14234f);
        C6708g.m19866a().m19883c(this.f14234f, this.f14237i);
        for (String str : this.f14236h.keySet()) {
            C6708g.m19866a().m19871a(this.f14234f, this.f14236h.get(str).getResourceUrl().toExternalForm(), str);
        }
        this.f14235g = Long.valueOf(C6722f.m19956b());
    }
}
