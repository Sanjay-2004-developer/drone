package com.ironsource.sdk.WPAD;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.view.ViewGroup;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import com.ironsource.environment.thread.C6911b;
import com.ironsource.sdk.C7191a;
import com.ironsource.sdk.Events.C7172a;
import com.ironsource.sdk.Events.C7177f;
import com.ironsource.sdk.Events.C7179h;
import com.ironsource.sdk.ISNAdView.C7180a;
import com.ironsource.sdk.ISNAdView.C7182c;
import com.ironsource.sdk.ISNAdView.C7183d;
import com.ironsource.sdk.ISNAdView.InterfaceC7181b;
import com.ironsource.sdk.WPAD.InterfaceC7190f;
import com.ironsource.sdk.constants.C7198a;
import com.ironsource.sdk.constants.C7199b;
import com.ironsource.sdk.utils.C7295e;
import com.ironsource.sdk.utils.Logger;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.ironsource.sdk.WPAD.d */
/* loaded from: classes3.dex */
public class C7188d implements InterfaceC7190f {

    /* renamed from: g */
    private static final String f17249g = "loadWithUrl | webView is not null";

    /* renamed from: h */
    private static final String f17250h = "d";

    /* renamed from: i */
    private static final String f17251i = "file://";

    /* renamed from: a */
    private final String f17252a;

    /* renamed from: b */
    private String f17253b;

    /* renamed from: c */
    private WebView f17254c;

    /* renamed from: d */
    private C7182c f17255d;

    /* renamed from: e */
    private C7191a f17256e;

    /* renamed from: f */
    private Context f17257f;

    /* renamed from: com.ironsource.sdk.WPAD.d$a */
    class a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f17258a;

        /* renamed from: b */
        final /* synthetic */ JSONObject f17259b;

        /* renamed from: c */
        final /* synthetic */ String f17260c;

        a(String str, JSONObject jSONObject, String str2) {
            this.f17258a = str;
            this.f17259b = jSONObject;
            this.f17260c = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C7188d.this.f17254c != null) {
                C7177f.m22891a(C7179h.f17181q, new C7172a().m22876a(C7199b.f17749z, C7188d.f17249g).m22877a());
            }
            try {
                C7188d.this.m22951b(this.f17258a);
                C7188d.this.f17254c.loadUrl(C7188d.this.m22947a(this.f17259b.getString("urlForWebView")));
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("adViewId", C7188d.this.f17252a);
                C7188d.this.f17255d.m22916a(this.f17260c, jSONObject);
            } catch (Exception e2) {
                C7188d.this.m22958b(this.f17258a, e2.getMessage());
                C7177f.m22891a(C7179h.f17181q, new C7172a().m22876a(C7199b.f17749z, e2.getMessage()).m22877a());
            }
        }
    }

    /* renamed from: com.ironsource.sdk.WPAD.d$b */
    class b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f17262a;

        /* renamed from: b */
        final /* synthetic */ String f17263b;

        b(String str, String str2) {
            this.f17262a = str;
            this.f17263b = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (C7188d.this.f17254c != null) {
                    C7188d.this.f17254c.destroy();
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("adViewId", C7188d.this.f17252a);
                if (C7188d.this.f17255d != null) {
                    C7188d.this.f17255d.m22916a(this.f17262a, jSONObject);
                    C7188d.this.f17255d.m22919b();
                }
                C7188d.this.f17255d = null;
                C7188d.this.f17257f = null;
            } catch (Exception e2) {
                Log.e(C7188d.f17250h, "performCleanup | could not destroy ISNAdView webView ID: " + C7188d.this.f17252a);
                C7177f.m22891a(C7179h.f17182r, new C7172a().m22876a(C7199b.f17749z, e2.getMessage()).m22877a());
                C7188d.this.m22958b(this.f17263b, e2.getMessage());
            }
        }
    }

    /* renamed from: com.ironsource.sdk.WPAD.d$c */
    class c implements InterfaceC7190f.a {

        /* renamed from: a */
        final /* synthetic */ String f17265a;

        c(String str) {
            this.f17265a = str;
        }

        @Override // com.ironsource.sdk.WPAD.InterfaceC7190f.a
        /* renamed from: a */
        public void mo22962a(String str) {
            Logger.m23808i(C7188d.f17250h, "ISNAdViewWebPresenter | WebViewClient | reportOnError: " + str);
            C7188d.this.m22958b(this.f17265a, str);
        }

        @Override // com.ironsource.sdk.WPAD.InterfaceC7190f.a
        /* renamed from: b */
        public void mo22963b(String str) {
            Logger.m23808i(C7188d.f17250h, "ISNAdViewWebPresenter | WebViewClient | onRenderProcessGone: " + str);
            try {
                ((ViewGroup) C7188d.this.f17254c.getParent()).removeView(C7188d.this.f17254c);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            C7188d.this.m22956e();
        }
    }

    public C7188d(InterfaceC7181b interfaceC7181b, Context context, String str, C7191a c7191a) {
        this.f17257f = context;
        C7182c c7182c = new C7182c();
        this.f17255d = c7182c;
        c7182c.m22925g(str);
        this.f17252a = str;
        this.f17255d.m22912a(interfaceC7181b);
        this.f17256e = c7191a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public String m22947a(String str) {
        if (!m22953c(str)) {
            return str;
        }
        return "file://" + this.f17253b + m22954d(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m22951b(String str) {
        Logger.m23808i(f17250h, "ISNAdViewWebPresenter | createWebView");
        WebView webView = new WebView(this.f17257f);
        this.f17254c = webView;
        webView.addJavascriptInterface(new C7187c(this), C7180a.f17197e);
        this.f17254c.setWebViewClient(new C7183d(new c(str)));
        C7295e.m23870a(this.f17254c);
        this.f17255d.m22911a(this.f17254c);
    }

    /* renamed from: c */
    private boolean m22953c(String str) {
        return str.startsWith(".");
    }

    /* renamed from: d */
    private String m22954d(String str) {
        String substring = str.substring(str.indexOf("/") + 1);
        return substring.substring(substring.indexOf("/"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public synchronized void m22956e() {
        mo22938a("", "");
    }

    @Override // com.ironsource.sdk.WPAD.InterfaceC7190f
    /* renamed from: a */
    public synchronized void mo22938a(String str, String str2) {
        if (this.f17257f == null) {
            return;
        }
        Logger.m23808i(f17250h, "performCleanup");
        C6911b.f14902a.m20641c(new b(str, str2));
    }

    @Override // com.ironsource.sdk.WPAD.InterfaceC7190f
    /* renamed from: a */
    public void mo22939a(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str)) {
            m22958b(str3, C7198a.c.f17430F);
            return;
        }
        Logger.m23808i(f17250h, "trying to perform WebView Action: " + str);
        try {
            if (str.equals(C7198a.h.f17622t0)) {
                this.f17254c.onPause();
            } else {
                if (!str.equals(C7198a.h.f17624u0)) {
                    m22958b(str3, C7198a.c.f17429E);
                    return;
                }
                this.f17254c.onResume();
            }
            this.f17255d.m22924f(str2);
        } catch (Exception unused) {
            m22958b(str3, C7198a.c.f17431G);
        }
    }

    @Override // com.ironsource.sdk.WPAD.InterfaceC7190f
    /* renamed from: a */
    public void mo22940a(JSONObject jSONObject, String str, String str2) {
        try {
            this.f17255d.m22923e(str);
        } catch (Exception e2) {
            Logger.m23808i(f17250h, "sendHandleGetViewVisibility fail with reason: " + e2.getMessage());
        }
    }

    /* renamed from: b */
    public String m22957b() {
        return this.f17252a;
    }

    /* renamed from: b */
    public void m22958b(String str, String str2) {
        C7182c c7182c = this.f17255d;
        if (c7182c != null) {
            c7182c.m22914a(str, str2);
        }
    }

    @Override // com.ironsource.sdk.WPAD.InterfaceC7190f
    /* renamed from: b */
    public void mo22941b(JSONObject jSONObject, String str, String str2) {
        C6911b.f14902a.m20641c(new a(str2, jSONObject, str));
    }

    /* renamed from: c */
    public C7182c m22959c() {
        return this.f17255d;
    }

    @Override // com.ironsource.sdk.WPAD.InterfaceC7190f
    /* renamed from: c */
    public void mo22942c(JSONObject jSONObject, String str, String str2) throws JSONException {
        try {
            this.f17255d.m22915a(jSONObject.getString("params"), str, str2);
        } catch (Exception e2) {
            Logger.m23808i(f17250h, "sendMessageToAd fail message: " + e2.getMessage());
            throw e2;
        }
    }

    /* renamed from: d */
    public C7191a m22960d() {
        return this.f17256e;
    }

    /* renamed from: e */
    public void m22961e(String str) {
        this.f17253b = str;
    }

    @Override // com.ironsource.sdk.WPAD.InterfaceC7190f
    public WebView getPresentingView() {
        return this.f17254c;
    }

    @JavascriptInterface
    public void handleMessageFromAd(String str) {
        this.f17255d.m22921c(str);
    }
}
