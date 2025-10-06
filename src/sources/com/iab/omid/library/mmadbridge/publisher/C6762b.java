package com.iab.omid.library.mmadbridge.publisher;

import android.os.Handler;
import android.webkit.WebView;
import com.iab.omid.library.mmadbridge.adsession.AdSessionContext;
import com.iab.omid.library.mmadbridge.adsession.C6740a;
import com.iab.omid.library.mmadbridge.adsession.VerificationScriptResource;
import com.iab.omid.library.mmadbridge.internal.C6753f;
import com.iab.omid.library.mmadbridge.internal.C6754g;
import com.iab.omid.library.mmadbridge.utils.C6765c;
import com.iab.omid.library.mmadbridge.utils.C6768f;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.mmadbridge.publisher.b */
/* loaded from: classes3.dex */
public class C6762b extends AdSessionStatePublisher {

    /* renamed from: f */
    private WebView f14359f;

    /* renamed from: g */
    private Long f14360g = null;

    /* renamed from: h */
    private final Map<String, VerificationScriptResource> f14361h;

    /* renamed from: i */
    private final String f14362i;

    /* renamed from: com.iab.omid.library.mmadbridge.publisher.b$a */
    class a implements Runnable {

        /* renamed from: a */
        private final WebView f14363a;

        a() {
            this.f14363a = C6762b.this.f14359f;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f14363a.destroy();
        }
    }

    public C6762b(Map<String, VerificationScriptResource> map, String str) {
        this.f14361h = map;
        this.f14362i = str;
    }

    @Override // com.iab.omid.library.mmadbridge.publisher.AdSessionStatePublisher
    /* renamed from: a */
    public void mo20139a(C6740a c6740a, AdSessionContext adSessionContext) {
        JSONObject jSONObject = new JSONObject();
        Map<String, VerificationScriptResource> injectedResourcesMap = adSessionContext.getInjectedResourcesMap();
        for (String str : injectedResourcesMap.keySet()) {
            C6765c.m20173a(jSONObject, str, injectedResourcesMap.get(str).toJsonObject());
        }
        m20140a(c6740a, adSessionContext, jSONObject);
    }

    @Override // com.iab.omid.library.mmadbridge.publisher.AdSessionStatePublisher
    /* renamed from: b */
    public void mo20148b() {
        super.mo20148b();
        new Handler().postDelayed(new a(), Math.max(4000 - (this.f14360g == null ? 4000L : TimeUnit.MILLISECONDS.convert(C6768f.m20191b() - this.f14360g.longValue(), TimeUnit.NANOSECONDS)), 2000L));
        this.f14359f = null;
    }

    @Override // com.iab.omid.library.mmadbridge.publisher.AdSessionStatePublisher
    /* renamed from: i */
    public void mo20156i() {
        super.mo20156i();
        m20158j();
    }

    /* renamed from: j */
    void m20158j() {
        WebView webView = new WebView(C6753f.m20098b().m20099a());
        this.f14359f = webView;
        webView.getSettings().setJavaScriptEnabled(true);
        this.f14359f.getSettings().setAllowContentAccess(false);
        m20135a(this.f14359f);
        C6754g.m20101a().m20118c(this.f14359f, this.f14362i);
        for (String str : this.f14361h.keySet()) {
            C6754g.m20101a().m20106a(this.f14359f, this.f14361h.get(str).getResourceUrl().toExternalForm(), str);
        }
        this.f14360g = Long.valueOf(C6768f.m20191b());
    }
}
