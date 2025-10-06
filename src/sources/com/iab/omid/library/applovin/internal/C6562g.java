package com.iab.omid.library.applovin.internal;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.webkit.WebView;
import com.iab.omid.library.applovin.adsession.ErrorType;
import com.iab.omid.library.applovin.utils.C6574d;
import com.ironsource.sdk.constants.C7198a;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.applovin.internal.g */
/* loaded from: classes3.dex */
public class C6562g {

    /* renamed from: a */
    private static C6562g f13779a = new C6562g();

    /* renamed from: com.iab.omid.library.applovin.internal.g$a */
    class a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ WebView f13780a;

        /* renamed from: b */
        final /* synthetic */ String f13781b;

        a(WebView webView, String str) {
            this.f13780a = webView;
            this.f13781b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            C6562g.this.m19299c(this.f13780a, this.f13781b);
        }
    }

    private C6562g() {
    }

    /* renamed from: a */
    public static final C6562g m19283a() {
        return f13779a;
    }

    /* renamed from: a */
    public void m19284a(WebView webView, String str) {
        m19291a(webView, "finishSession", str);
    }

    /* renamed from: a */
    public void m19285a(WebView webView, String str, float f2) {
        m19291a(webView, "setDeviceVolume", Float.valueOf(f2), str);
    }

    /* renamed from: a */
    public void m19286a(WebView webView, String str, ErrorType errorType, String str2) {
        m19291a(webView, "error", errorType.toString(), str2, str);
    }

    /* renamed from: a */
    public void m19287a(WebView webView, String str, String str2) {
        m19291a(webView, "setNativeViewHierarchy", str2, str);
    }

    /* renamed from: a */
    public void m19288a(WebView webView, String str, String str2, JSONObject jSONObject) {
        m19291a(webView, "publishMediaEvent", str2, jSONObject, str);
    }

    /* renamed from: a */
    public void m19289a(WebView webView, String str, JSONObject jSONObject) {
        m19291a(webView, C7198a.a.f17408e, jSONObject, str);
    }

    /* renamed from: a */
    public void m19290a(WebView webView, String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        m19291a(webView, "startSession", str, jSONObject, jSONObject2, jSONObject3);
    }

    /* renamed from: a */
    void m19291a(WebView webView, String str, Object... objArr) {
        if (webView == null) {
            C6574d.m19367a("The WebView is null for " + str);
            return;
        }
        StringBuilder sb = new StringBuilder(128);
        sb.append("if(window.omidBridge!==undefined){omidBridge.");
        sb.append(str);
        sb.append("(");
        m19294a(sb, objArr);
        sb.append(")}");
        m19292a(webView, sb);
    }

    /* renamed from: a */
    void m19292a(WebView webView, StringBuilder sb) {
        String sb2 = sb.toString();
        Handler handler = webView.getHandler();
        if (handler == null || Looper.myLooper() == handler.getLooper()) {
            m19299c(webView, sb2);
        } else {
            handler.post(new a(webView, sb2));
        }
    }

    /* renamed from: a */
    public void m19293a(WebView webView, JSONObject jSONObject) {
        m19291a(webView, "setLastActivity", jSONObject);
    }

    /* renamed from: a */
    void m19294a(StringBuilder sb, Object[] objArr) {
        String obj;
        if (objArr == null || objArr.length <= 0) {
            return;
        }
        for (Object obj2 : objArr) {
            if (obj2 == null) {
                obj = "null";
            } else {
                if (obj2 instanceof String) {
                    obj = obj2.toString();
                    if (!obj.startsWith("{")) {
                        sb.append('\"');
                        sb.append(obj);
                        sb.append('\"');
                    }
                } else {
                    sb.append(obj2);
                }
                sb.append(",");
            }
            sb.append(obj);
            sb.append(",");
        }
        sb.setLength(sb.length() - 1);
    }

    /* renamed from: b */
    public void m19295b(WebView webView, String str) {
        m19291a(webView, "publishImpressionEvent", str);
    }

    /* renamed from: b */
    public void m19296b(WebView webView, String str, String str2) {
        m19291a(webView, "setState", str2, str);
    }

    /* renamed from: b */
    public void m19297b(WebView webView, String str, JSONObject jSONObject) {
        m19291a(webView, "publishLoadedEvent", jSONObject, str);
    }

    /* renamed from: c */
    public void m19298c(WebView webView, String str, String str2) {
        if (str == null || TextUtils.isEmpty(str2)) {
            return;
        }
        m19299c(webView, "(function() {this.omidVerificationProperties = this.omidVerificationProperties || {};Object.defineProperty(this.omidVerificationProperties, 'injectionId', {get: function() {var currentScript = document && document.currentScript;return currentScript && currentScript.getAttribute('data-injection-id');}, configurable: true});var script = document.createElement('script');script.setAttribute(\"type\",\"text/javascript\");script.setAttribute(\"src\",\"%SCRIPT_SRC%\");script.setAttribute(\"data-injection-id\",\"%INJECTION_ID%\");document.body.appendChild(script);})();".replace("%SCRIPT_SRC%", str).replace("%INJECTION_ID%", str2));
    }

    /* renamed from: c */
    public boolean m19299c(WebView webView, String str) {
        if (webView == null || TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            webView.evaluateJavascript(str, null);
            return true;
        } catch (IllegalStateException unused) {
            webView.loadUrl("javascript: " + str);
            return true;
        }
    }
}
