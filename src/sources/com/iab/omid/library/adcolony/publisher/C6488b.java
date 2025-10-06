package com.iab.omid.library.adcolony.publisher;

import android.os.Handler;
import android.webkit.WebView;
import com.iab.omid.library.adcolony.adsession.AdSessionContext;
import com.iab.omid.library.adcolony.adsession.C6465a;
import com.iab.omid.library.adcolony.adsession.VerificationScriptResource;
import com.iab.omid.library.adcolony.p288b.C6470d;
import com.iab.omid.library.adcolony.p288b.C6471e;
import com.iab.omid.library.adcolony.p290d.C6479b;
import com.iab.omid.library.adcolony.p290d.C6481d;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.adcolony.publisher.b */
/* loaded from: classes3.dex */
public class C6488b extends AdSessionStatePublisher {

    /* renamed from: a */
    private WebView f13558a;

    /* renamed from: b */
    private Long f13559b = null;

    /* renamed from: c */
    private final Map<String, VerificationScriptResource> f13560c;

    /* renamed from: d */
    private final String f13561d;

    public C6488b(Map<String, VerificationScriptResource> map, String str) {
        this.f13560c = map;
        this.f13561d = str;
    }

    @Override // com.iab.omid.library.adcolony.publisher.AdSessionStatePublisher
    /* renamed from: a */
    public void mo18898a() {
        super.mo18898a();
        m18922j();
    }

    @Override // com.iab.omid.library.adcolony.publisher.AdSessionStatePublisher
    /* renamed from: a */
    public void mo18904a(C6465a c6465a, AdSessionContext adSessionContext) {
        JSONObject jSONObject = new JSONObject();
        Map<String, VerificationScriptResource> injectedResourcesMap = adSessionContext.getInjectedResourcesMap();
        for (String str : injectedResourcesMap.keySet()) {
            C6479b.m18866a(jSONObject, str, injectedResourcesMap.get(str));
        }
        m18905a(c6465a, adSessionContext, jSONObject);
    }

    @Override // com.iab.omid.library.adcolony.publisher.AdSessionStatePublisher
    /* renamed from: b */
    public void mo18912b() {
        super.mo18912b();
        new Handler().postDelayed(new Runnable() { // from class: com.iab.omid.library.adcolony.publisher.b.1

            /* renamed from: b */
            private final WebView f13563b;

            {
                this.f13563b = C6488b.this.f13558a;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f13563b.destroy();
            }
        }, Math.max(4000 - (this.f13559b == null ? 4000L : TimeUnit.MILLISECONDS.convert(C6481d.m18879a() - this.f13559b.longValue(), TimeUnit.NANOSECONDS)), 2000L));
        this.f13558a = null;
    }

    /* renamed from: j */
    void m18922j() {
        WebView webView = new WebView(C6470d.m18815a().m18817b());
        this.f13558a = webView;
        webView.getSettings().setJavaScriptEnabled(true);
        m18900a(this.f13558a);
        C6471e.m18818a().m18829a(this.f13558a, this.f13561d);
        for (String str : this.f13560c.keySet()) {
            C6471e.m18818a().m18822a(this.f13558a, this.f13560c.get(str).getResourceUrl().toExternalForm(), str);
        }
        this.f13559b = Long.valueOf(C6481d.m18879a());
    }
}
