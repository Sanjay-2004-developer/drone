package com.iab.omid.library.bigosg.g;

import android.os.Handler;
import android.text.TextUtils;
import android.webkit.WebView;
import com.iab.omid.library.bigosg.b.k;
import com.iab.omid.library.bigosg.b.l;
import com.iab.omid.library.bigosg.c.d;
import com.iab.omid.library.bigosg.c.e;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class c extends a {

    /* renamed from: f, reason: collision with root package name */
    WebView f8302f;

    /* renamed from: g, reason: collision with root package name */
    private Long f8303g = null;

    /* renamed from: h, reason: collision with root package name */
    private Map<String, k> f8304h;

    /* renamed from: i, reason: collision with root package name */
    private final String f8305i;

    public c(Map<String, k> map, String str) {
        this.f8304h = map;
        this.f8305i = str;
    }

    @Override // com.iab.omid.library.bigosg.g.a
    public final void a() {
        super.a();
        WebView webView = new WebView(d.a().f8273a);
        this.f8302f = webView;
        webView.getSettings().setJavaScriptEnabled(true);
        a(this.f8302f);
        e.a();
        e.a(this.f8302f, this.f8305i);
        for (String str : this.f8304h.keySet()) {
            String externalForm = this.f8304h.get(str).f8238b.toExternalForm();
            e.a();
            WebView webView2 = this.f8302f;
            if (externalForm != null && !TextUtils.isEmpty(str)) {
                e.a(webView2, "(function() {this.omidVerificationProperties = this.omidVerificationProperties || {};this.omidVerificationProperties.injectionId = '%INJECTION_ID%';var script=document.createElement('script');script.setAttribute(\"type\",\"text/javascript\");script.setAttribute(\"src\",\"%SCRIPT_SRC%\");document.body.appendChild(script);})();".replace("%SCRIPT_SRC%", externalForm).replace("%INJECTION_ID%", str));
            }
        }
        this.f8303g = Long.valueOf(System.nanoTime());
    }

    @Override // com.iab.omid.library.bigosg.g.a
    public final void a(l lVar, com.iab.omid.library.bigosg.b.d dVar) {
        JSONObject jSONObject = new JSONObject();
        Map unmodifiableMap = Collections.unmodifiableMap(dVar.f8198d);
        for (String str : unmodifiableMap.keySet()) {
            com.iab.omid.library.bigosg.e.b.a(jSONObject, str, (k) unmodifiableMap.get(str));
        }
        a(lVar, dVar, jSONObject);
    }

    @Override // com.iab.omid.library.bigosg.g.a
    public final void b() {
        super.b();
        new Handler().postDelayed(new Runnable() { // from class: com.iab.omid.library.bigosg.g.c.1

            /* renamed from: b, reason: collision with root package name */
            private WebView f8307b;

            {
                this.f8307b = c.this.f8302f;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f8307b.destroy();
            }
        }, Math.max(4000 - (this.f8303g == null ? 4000L : TimeUnit.MILLISECONDS.convert(System.nanoTime() - this.f8303g.longValue(), TimeUnit.NANOSECONDS)), 2000L));
        this.f8302f = null;
    }
}
