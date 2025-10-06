package com.bytedance.sdk.openadsdk.core.nativeexpress;

import android.R;
import android.content.Context;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.bytedance.sdk.component.adexpress.p160a.p162b.C2139a;
import com.bytedance.sdk.component.adexpress.p164b.C2161m;
import com.bytedance.sdk.component.adexpress.p164b.C2162n;
import com.bytedance.sdk.component.adexpress.p164b.InterfaceC2155g;
import com.bytedance.sdk.component.adexpress.p166d.AbstractC2173a;
import com.bytedance.sdk.component.adexpress.p166d.C2177e;
import com.bytedance.sdk.component.adexpress.theme.ThemeStatusBroadcastReceiver;
import com.bytedance.sdk.component.p211g.AbstractRunnableC2513h;
import com.bytedance.sdk.component.utils.C2524h;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.component.widget.SSWebView;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.C2926l;
import com.bytedance.sdk.openadsdk.core.C2927m;
import com.bytedance.sdk.openadsdk.core.C3046x;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.widget.p256a.C3039c;
import com.bytedance.sdk.openadsdk.core.widget.p256a.C3040d;
import com.bytedance.sdk.openadsdk.p221b.C2732j;
import com.bytedance.sdk.openadsdk.p221b.p224c.InterfaceC2708e;
import com.bytedance.sdk.openadsdk.utils.C3161a;
import com.bytedance.sdk.openadsdk.utils.C3162aa;
import com.bytedance.sdk.openadsdk.utils.C3164ac;
import com.bytedance.sdk.openadsdk.utils.C3177l;
import com.bytedance.sdk.openadsdk.utils.C3191z;
import com.com.bytedance.overseas.sdk.p280a.InterfaceC3194c;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: WebViewRender.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.nativeexpress.p */
/* loaded from: classes2.dex */
public class C2984p extends AbstractC2173a {

    /* renamed from: f */
    C3161a f11759f;

    /* renamed from: g */
    private Context f11760g;

    /* renamed from: h */
    private String f11761h;

    /* renamed from: i */
    private AbstractC2944q f11762i;

    /* renamed from: j */
    private JSONObject f11763j;

    /* renamed from: k */
    private InterfaceC2708e f11764k;

    /* renamed from: l */
    private String f11765l;

    /* renamed from: m */
    private C2732j f11766m;

    /* renamed from: n */
    private final Map<String, InterfaceC3194c> f11767n;

    /* renamed from: o */
    private C3046x f11768o;

    /* renamed from: p */
    private InterfaceC2155g f11769p;

    /* renamed from: q */
    private AbstractC2944q.a f11770q;

    /* renamed from: r */
    private volatile int f11771r;

    /* renamed from: s */
    private final AbstractRunnableC2513h f11772s;

    /* renamed from: t */
    private final Runnable f11773t;

    public C2984p(Context context, C2161m c2161m, ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver, InterfaceC2708e interfaceC2708e, AbstractC2944q abstractC2944q) {
        super(context, c2161m, themeStatusBroadcastReceiver);
        this.f11767n = Collections.synchronizedMap(new HashMap());
        this.f11771r = 0;
        this.f11772s = new AbstractRunnableC2513h("webviewrender_template") { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.p.1
            @Override // java.lang.Runnable
            public void run() {
                if (C2984p.this.f7077e.get()) {
                    return;
                }
                C2984p c2984p = C2984p.this;
                c2984p.f11763j = c2984p.m11591m().m11455c();
                C2984p c2984p2 = C2984p.this;
                c2984p2.m11580a(c2984p2.f11763j);
                if (C2984p.this.f11762i != null && C2984p.this.f11762i.mo16232I() != null) {
                    C2984p c2984p3 = C2984p.this;
                    c2984p3.f7076d = C2139a.m11240c(c2984p3.f11762i.mo16232I().m16442e());
                }
                if (C2984p.this.f11771r == 0) {
                    C2984p.this.m16717r();
                }
                C2926l.m15961c().post(C2984p.this.f11773t);
            }
        };
        this.f11773t = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.p.2
            @Override // java.lang.Runnable
            public void run() {
                if (C2984p.this.f7077e.get() || C2984p.this.f11769p == null) {
                    return;
                }
                C2984p.this.m16719n();
                C2984p c2984p = C2984p.this;
                C2984p.super.mo11421a(c2984p.f11769p);
            }
        };
        if (this.f7074b == null) {
            return;
        }
        this.f11760g = context;
        this.f11761h = c2161m.m11456d();
        this.f11762i = abstractC2944q;
        this.f11764k = interfaceC2708e;
        themeStatusBroadcastReceiver.m12147a(this);
        m16717r();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: r */
    public void m16717r() {
        if (this.f7074b.getWebView() != null && C3162aa.m18262e()) {
            m16718s();
        } else {
            this.f11771r = 1;
            C3162aa.m18253a(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.p.3
                @Override // java.lang.Runnable
                public void run() {
                    C2984p.this.m16718s();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: s */
    public void m16718s() {
        if (this.f7074b == null || this.f7074b.getWebView() == null || this.f11771r == 2) {
            return;
        }
        this.f11765l = C2139a.m11245e();
        this.f7074b.setDisplayZoomControls(false);
        m11579a(C3191z.m18498a(this.f11765l));
        m16720o();
        C3046x c3046x = new C3046x(this.f11760g);
        this.f11768o = c3046x;
        c3046x.m17595e(true);
        m16721p();
        this.f11771r = 2;
    }

    /* renamed from: n */
    public void m16719n() {
        C3046x c3046x;
        if (this.f7074b == null || this.f7074b.getWebView() == null || (c3046x = this.f11768o) == null) {
            return;
        }
        c3046x.m17580b(this.f7074b).m17559a(this.f11762i).m17590d(this.f11762i.mo16250Y()).m17594e(this.f11762i.mo16303ac()).m17579b(C3164ac.m18271a(this.f11761h)).m17597f(this.f11762i.mo16335bb()).m17555a(this).m17572a(this.f11763j).m17556a(this.f7074b).m17557a(this.f11764k);
    }

    /* renamed from: o */
    public void m16720o() {
        AbstractC2944q abstractC2944q = this.f11762i;
        if (abstractC2944q == null || abstractC2944q.mo16232I() == null) {
            return;
        }
        this.f11770q = this.f11762i.mo16232I();
    }

    /* renamed from: p */
    public void m16721p() {
        if (this.f7074b == null || this.f7074b.getWebView() == null) {
            return;
        }
        this.f7074b.setBackgroundColor(0);
        this.f7074b.setBackgroundResource(R.color.transparent);
        m16704a(this.f7074b);
        if (mo11576a() != null) {
            this.f11766m = new C2732j(this.f11762i, mo11576a().getWebView()).m14396a(false);
        }
        this.f11766m.m14406a(this.f11764k);
        this.f7074b.setWebViewClient(new C2976h(this.f11760g, this.f11768o, this.f11762i, this.f11766m));
        this.f7074b.setWebChromeClient(new C3040d(this.f11768o, this.f11766m));
        C2177e.m11596a().m11603a(this.f7074b, this.f11768o);
    }

    @Override // com.bytedance.sdk.component.adexpress.p166d.AbstractC2173a
    /* renamed from: k */
    protected void mo11589k() {
        super.mo11589k();
        C3161a m15970e = C2927m.m15965a().m15970e();
        this.f11759f = m15970e;
        m15970e.m18246a(this);
    }

    @Override // com.bytedance.sdk.component.adexpress.p166d.AbstractC2173a
    /* renamed from: l */
    protected void mo11590l() {
        super.mo11590l();
        C3161a c3161a = this.f11759f;
        if (c3161a != null) {
            c3161a.m18249b(this);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.p166d.AbstractC2173a, com.bytedance.sdk.component.adexpress.p164b.InterfaceC2152d
    /* renamed from: a */
    public void mo11421a(InterfaceC2155g interfaceC2155g) {
        this.f11769p = interfaceC2155g;
        C3162aa.m18255b(this.f11772s);
    }

    /* renamed from: a */
    private void m16704a(SSWebView sSWebView) {
        if (sSWebView == null) {
            return;
        }
        try {
            C3039c.m17448a(this.f11760g).m17451a(false).m17452a(sSWebView.getWebView());
            sSWebView.setVerticalScrollBarEnabled(false);
            sSWebView.setHorizontalScrollBarEnabled(false);
            sSWebView.m13588a(true);
            sSWebView.m13600j();
            sSWebView.setUserAgentString(C3177l.m18433a(sSWebView.getWebView(), BuildConfig.VERSION_CODE));
            sSWebView.setMixedContentMode(0);
            sSWebView.setJavaScriptEnabled(true);
            sSWebView.setJavaScriptCanOpenWindowsAutomatically(true);
            sSWebView.setDomStorageEnabled(true);
            sSWebView.setDatabaseEnabled(true);
            sSWebView.setAppCacheEnabled(true);
            sSWebView.setAllowFileAccess(false);
            sSWebView.setSupportZoom(true);
            sSWebView.setBuiltInZoomControls(true);
            sSWebView.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NARROW_COLUMNS);
            sSWebView.setUseWideViewPort(true);
        } catch (Exception e2) {
            C2528l.m13490e("TTAD.WebViewRender", e2.toString());
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.p166d.AbstractC2173a
    /* renamed from: a */
    public SSWebView mo11576a() {
        return this.f7074b;
    }

    @Override // com.bytedance.sdk.component.adexpress.p166d.AbstractC2173a
    /* renamed from: d */
    public void mo11583d() {
        if (this.f7077e.get()) {
            return;
        }
        C3046x c3046x = this.f11768o;
        if (c3046x != null) {
            c3046x.m17582b();
            this.f11768o.m17607m();
            this.f11768o = null;
        }
        C2732j c2732j = this.f11766m;
        if (c2732j != null) {
            c2732j.m14411c(false);
        }
        super.mo11583d();
        C2926l.m15961c().removeCallbacks(this.f11773t);
        this.f11767n.clear();
    }

    @Override // com.bytedance.sdk.component.adexpress.p166d.AbstractC2173a
    /* renamed from: f */
    public void mo11584f() {
        if (mo11576a() == null) {
            return;
        }
        try {
            mo11576a().getWebView().resumeTimers();
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.p166d.AbstractC2173a
    /* renamed from: j */
    public void mo11588j() {
        super.mo11588j();
        if (this.f11768o == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("expressShow", true);
            this.f11768o.mo17576a("expressShow", jSONObject);
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.p166d.AbstractC2173a
    /* renamed from: g */
    public void mo11585g() {
        C3046x c3046x = this.f11768o;
        if (c3046x == null) {
            return;
        }
        c3046x.mo17576a("expressWebviewRecycle", (JSONObject) null);
    }

    @Override // com.bytedance.sdk.component.adexpress.p166d.AbstractC2173a
    /* renamed from: a */
    public void mo11577a(int i2) {
        if (i2 == this.f7075c) {
            return;
        }
        this.f7075c = i2;
        m16707b(i2 == 0);
    }

    /* renamed from: b */
    private void m16707b(boolean z) {
        if (this.f11768o == null || this.f7074b == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("adVisible", z);
            this.f11768o.mo17576a("expressAdShow", jSONObject);
        } catch (Exception unused) {
        }
    }

    /* renamed from: q */
    public C3046x m16722q() {
        return this.f11768o;
    }

    @Override // com.bytedance.sdk.component.adexpress.theme.InterfaceC2278a
    /* renamed from: b */
    public void mo12086b(int i2) {
        if (this.f11768o == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("status", i2);
        } catch (JSONException unused) {
        }
        this.f11768o.mo17576a("themeChange", jSONObject);
    }

    /* renamed from: b */
    public static boolean m16708b(String str) {
        return "banner_call".equals(str) || "banner_ad".equals(str) || "slide_banner_ad".equals(str) || "banner_ad_landingpage".equals(str);
    }

    @Override // com.bytedance.sdk.component.adexpress.p166d.AbstractC2173a, com.bytedance.sdk.component.adexpress.p164b.InterfaceC2159k
    /* renamed from: a */
    public void mo11452a(C2162n c2162n) {
        super.mo11452a(c2162n);
        if (this.f7073a) {
            C2524h.m13460b().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.p.4
                @Override // java.lang.Runnable
                public void run() {
                    C2528l.m13477b("TTAD.WebViewRender", "resumeTimers..........");
                    WebView webView = C2984p.this.f7074b.getWebView();
                    if (webView != null) {
                        webView.resumeTimers();
                    }
                }
            }, 2000L);
        }
    }
}
