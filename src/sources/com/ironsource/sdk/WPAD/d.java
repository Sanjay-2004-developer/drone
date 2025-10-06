package com.ironsource.sdk.WPAD;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.view.ViewGroup;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import com.ironsource.sdk.Events.h;
import com.ironsource.sdk.WPAD.f;
import com.ironsource.sdk.constants.a;
import com.ironsource.sdk.utils.Logger;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class d implements f {

    /* renamed from: g, reason: collision with root package name */
    private static final String f10920g = "loadWithUrl | webView is not null";

    /* renamed from: h, reason: collision with root package name */
    private static final String f10921h = "d";

    /* renamed from: i, reason: collision with root package name */
    private static final String f10922i = "file://";

    /* renamed from: a, reason: collision with root package name */
    private final String f10923a;

    /* renamed from: b, reason: collision with root package name */
    private String f10924b;

    /* renamed from: c, reason: collision with root package name */
    private WebView f10925c;

    /* renamed from: d, reason: collision with root package name */
    private com.ironsource.sdk.ISNAdView.c f10926d;

    /* renamed from: e, reason: collision with root package name */
    private com.ironsource.sdk.a f10927e;

    /* renamed from: f, reason: collision with root package name */
    private Context f10928f;

    class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f10929a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ JSONObject f10930b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f10931c;

        a(String str, JSONObject jSONObject, String str2) {
            this.f10929a = str;
            this.f10930b = jSONObject;
            this.f10931c = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (d.this.f10925c != null) {
                com.ironsource.sdk.Events.f.a(h.f10865q, new com.ironsource.sdk.Events.a().a(com.ironsource.sdk.constants.b.z, d.f10920g).a());
            }
            try {
                d.this.b(this.f10929a);
                d.this.f10925c.loadUrl(d.this.a(this.f10930b.getString("urlForWebView")));
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("adViewId", d.this.f10923a);
                d.this.f10926d.a(this.f10931c, jSONObject);
            } catch (Exception e2) {
                d.this.b(this.f10929a, e2.getMessage());
                com.ironsource.sdk.Events.f.a(h.f10865q, new com.ironsource.sdk.Events.a().a(com.ironsource.sdk.constants.b.z, e2.getMessage()).a());
            }
        }
    }

    class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f10933a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f10934b;

        b(String str, String str2) {
            this.f10933a = str;
            this.f10934b = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (d.this.f10925c != null) {
                    d.this.f10925c.destroy();
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("adViewId", d.this.f10923a);
                if (d.this.f10926d != null) {
                    d.this.f10926d.a(this.f10933a, jSONObject);
                    d.this.f10926d.b();
                }
                d.this.f10926d = null;
                d.this.f10928f = null;
            } catch (Exception e2) {
                Log.e(d.f10921h, "performCleanup | could not destroy ISNAdView webView ID: " + d.this.f10923a);
                com.ironsource.sdk.Events.f.a(h.f10866r, new com.ironsource.sdk.Events.a().a(com.ironsource.sdk.constants.b.z, e2.getMessage()).a());
                d.this.b(this.f10934b, e2.getMessage());
            }
        }
    }

    class c implements f.a {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f10936a;

        c(String str) {
            this.f10936a = str;
        }

        @Override // com.ironsource.sdk.WPAD.f.a
        public void a(String str) {
            Logger.i(d.f10921h, "ISNAdViewWebPresenter | WebViewClient | reportOnError: " + str);
            d.this.b(this.f10936a, str);
        }

        @Override // com.ironsource.sdk.WPAD.f.a
        public void b(String str) {
            Logger.i(d.f10921h, "ISNAdViewWebPresenter | WebViewClient | onRenderProcessGone: " + str);
            try {
                ((ViewGroup) d.this.f10925c.getParent()).removeView(d.this.f10925c);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            d.this.e();
        }
    }

    public d(com.ironsource.sdk.ISNAdView.b bVar, Context context, String str, com.ironsource.sdk.a aVar) {
        this.f10928f = context;
        com.ironsource.sdk.ISNAdView.c cVar = new com.ironsource.sdk.ISNAdView.c();
        this.f10926d = cVar;
        cVar.g(str);
        this.f10923a = str;
        this.f10926d.a(bVar);
        this.f10927e = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String a(String str) {
        if (!c(str)) {
            return str;
        }
        return "file://" + this.f10924b + d(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(String str) {
        Logger.i(f10921h, "ISNAdViewWebPresenter | createWebView");
        WebView webView = new WebView(this.f10928f);
        this.f10925c = webView;
        webView.addJavascriptInterface(new com.ironsource.sdk.WPAD.c(this), com.ironsource.sdk.ISNAdView.a.f10874e);
        this.f10925c.setWebViewClient(new com.ironsource.sdk.ISNAdView.d(new c(str)));
        com.ironsource.sdk.utils.e.a(this.f10925c);
        this.f10926d.a(this.f10925c);
    }

    private boolean c(String str) {
        return str.startsWith(".");
    }

    private String d(String str) {
        String substring = str.substring(str.indexOf("/") + 1);
        return substring.substring(substring.indexOf("/"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void e() {
        a("", "");
    }

    @Override // com.ironsource.sdk.WPAD.f
    public synchronized void a(String str, String str2) {
        if (this.f10928f == null) {
            return;
        }
        Logger.i(f10921h, "performCleanup");
        com.ironsource.environment.thread.b.f9009a.c(new b(str, str2));
    }

    @Override // com.ironsource.sdk.WPAD.f
    public void a(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str)) {
            b(str3, a.c.F);
            return;
        }
        Logger.i(f10921h, "trying to perform WebView Action: " + str);
        try {
            if (str.equals(a.h.t0)) {
                this.f10925c.onPause();
            } else {
                if (!str.equals(a.h.u0)) {
                    b(str3, a.c.E);
                    return;
                }
                this.f10925c.onResume();
            }
            this.f10926d.f(str2);
        } catch (Exception unused) {
            b(str3, a.c.G);
        }
    }

    @Override // com.ironsource.sdk.WPAD.f
    public void a(JSONObject jSONObject, String str, String str2) {
        try {
            this.f10926d.e(str);
        } catch (Exception e2) {
            Logger.i(f10921h, "sendHandleGetViewVisibility fail with reason: " + e2.getMessage());
        }
    }

    public String b() {
        return this.f10923a;
    }

    public void b(String str, String str2) {
        com.ironsource.sdk.ISNAdView.c cVar = this.f10926d;
        if (cVar != null) {
            cVar.a(str, str2);
        }
    }

    @Override // com.ironsource.sdk.WPAD.f
    public void b(JSONObject jSONObject, String str, String str2) {
        com.ironsource.environment.thread.b.f9009a.c(new a(str2, jSONObject, str));
    }

    public com.ironsource.sdk.ISNAdView.c c() {
        return this.f10926d;
    }

    @Override // com.ironsource.sdk.WPAD.f
    public void c(JSONObject jSONObject, String str, String str2) throws JSONException {
        try {
            this.f10926d.a(jSONObject.getString("params"), str, str2);
        } catch (Exception e2) {
            Logger.i(f10921h, "sendMessageToAd fail message: " + e2.getMessage());
            throw e2;
        }
    }

    public com.ironsource.sdk.a d() {
        return this.f10927e;
    }

    public void e(String str) {
        this.f10924b = str;
    }

    @Override // com.ironsource.sdk.WPAD.f
    public WebView getPresentingView() {
        return this.f10925c;
    }

    @JavascriptInterface
    public void handleMessageFromAd(String str) {
        this.f10926d.c(str);
    }
}
