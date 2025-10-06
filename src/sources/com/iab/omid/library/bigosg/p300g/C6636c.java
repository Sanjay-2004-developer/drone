package com.iab.omid.library.bigosg.p300g;

import android.os.Handler;
import android.text.TextUtils;
import android.webkit.WebView;
import com.iab.omid.library.bigosg.p294b.C6607d;
import com.iab.omid.library.bigosg.p294b.C6614k;
import com.iab.omid.library.bigosg.p294b.C6615l;
import com.iab.omid.library.bigosg.p296c.C6620d;
import com.iab.omid.library.bigosg.p296c.C6621e;
import com.iab.omid.library.bigosg.p298e.C6628b;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.bigosg.g.c */
/* loaded from: classes3.dex */
public final class C6636c extends AbstractC6634a {

    /* renamed from: f */
    WebView f13994f;

    /* renamed from: g */
    private Long f13995g = null;

    /* renamed from: h */
    private Map<String, C6614k> f13996h;

    /* renamed from: i */
    private final String f13997i;

    public C6636c(Map<String, C6614k> map, String str) {
        this.f13996h = map;
        this.f13997i = str;
    }

    @Override // com.iab.omid.library.bigosg.p300g.AbstractC6634a
    /* renamed from: a */
    public final void mo19529a() {
        super.mo19529a();
        WebView webView = new WebView(C6620d.m19492a().f13965a);
        this.f13994f = webView;
        webView.getSettings().setJavaScriptEnabled(true);
        m19531a(this.f13994f);
        C6621e.m19493a();
        C6621e.m19496a(this.f13994f, this.f13997i);
        for (String str : this.f13996h.keySet()) {
            String externalForm = this.f13996h.get(str).f13930b.toExternalForm();
            C6621e.m19493a();
            WebView webView2 = this.f13994f;
            if (externalForm != null && !TextUtils.isEmpty(str)) {
                C6621e.m19496a(webView2, "(function() {this.omidVerificationProperties = this.omidVerificationProperties || {};this.omidVerificationProperties.injectionId = '%INJECTION_ID%';var script=document.createElement('script');script.setAttribute(\"type\",\"text/javascript\");script.setAttribute(\"src\",\"%SCRIPT_SRC%\");document.body.appendChild(script);})();".replace("%SCRIPT_SRC%", externalForm).replace("%INJECTION_ID%", str));
            }
        }
        this.f13995g = Long.valueOf(System.nanoTime());
    }

    @Override // com.iab.omid.library.bigosg.p300g.AbstractC6634a
    /* renamed from: a */
    public final void mo19532a(C6615l c6615l, C6607d c6607d) {
        JSONObject jSONObject = new JSONObject();
        Map unmodifiableMap = Collections.unmodifiableMap(c6607d.f13890d);
        for (String str : unmodifiableMap.keySet()) {
            C6628b.m19513a(jSONObject, str, (C6614k) unmodifiableMap.get(str));
        }
        m19533a(c6615l, c6607d, jSONObject);
    }

    @Override // com.iab.omid.library.bigosg.p300g.AbstractC6634a
    /* renamed from: b */
    public final void mo19536b() {
        super.mo19536b();
        new Handler().postDelayed(new Runnable() { // from class: com.iab.omid.library.bigosg.g.c.1

            /* renamed from: b */
            private WebView f13999b;

            {
                this.f13999b = C6636c.this.f13994f;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f13999b.destroy();
            }
        }, Math.max(4000 - (this.f13995g == null ? 4000L : TimeUnit.MILLISECONDS.convert(System.nanoTime() - this.f13995g.longValue(), TimeUnit.NANOSECONDS)), 2000L));
        this.f13994f = null;
    }
}
