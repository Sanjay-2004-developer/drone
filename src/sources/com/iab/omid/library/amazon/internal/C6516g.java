package com.iab.omid.library.amazon.internal;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.webkit.WebView;
import com.iab.omid.library.amazon.adsession.ErrorType;
import com.iab.omid.library.amazon.utils.C6528d;
import com.ironsource.sdk.constants.C7198a;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.amazon.internal.g */
/* loaded from: classes3.dex */
public class C6516g {

    /* renamed from: a */
    private static C6516g f13653a = new C6516g();

    /* renamed from: com.iab.omid.library.amazon.internal.g$a */
    class a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ WebView f13654a;

        /* renamed from: b */
        final /* synthetic */ String f13655b;

        a(WebView webView, String str) {
            this.f13654a = webView;
            this.f13655b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            C6516g.this.m19065c(this.f13654a, this.f13655b);
        }
    }

    private C6516g() {
    }

    /* renamed from: a */
    public static final C6516g m19048a() {
        return f13653a;
    }

    /* renamed from: a */
    public void m19049a(WebView webView) {
        m19056a(webView, "finishSession", new Object[0]);
    }

    /* renamed from: a */
    public void m19050a(WebView webView, float f2) {
        m19056a(webView, "setDeviceVolume", Float.valueOf(f2));
    }

    /* renamed from: a */
    public void m19051a(WebView webView, ErrorType errorType, String str) {
        m19056a(webView, "error", errorType.toString(), str);
    }

    /* renamed from: a */
    public void m19052a(WebView webView, String str) {
        m19056a(webView, "setNativeViewHierarchy", str);
    }

    /* renamed from: a */
    public void m19053a(WebView webView, String str, String str2) {
        if (str == null || TextUtils.isEmpty(str2)) {
            return;
        }
        m19065c(webView, "(function() {this.omidVerificationProperties = this.omidVerificationProperties || {};Object.defineProperty(this.omidVerificationProperties, 'injectionId', {get: function() {var currentScript = document && document.currentScript;return currentScript && currentScript.getAttribute('data-injection-id');}, configurable: true});var script = document.createElement('script');script.setAttribute(\"type\",\"text/javascript\");script.setAttribute(\"src\",\"%SCRIPT_SRC%\");script.setAttribute(\"data-injection-id\",\"%INJECTION_ID%\");document.body.appendChild(script);})();".replace("%SCRIPT_SRC%", str).replace("%INJECTION_ID%", str2));
    }

    /* renamed from: a */
    public void m19054a(WebView webView, String str, JSONObject jSONObject) {
        if (jSONObject != null) {
            m19056a(webView, "publishMediaEvent", str, jSONObject);
        } else {
            m19056a(webView, "publishMediaEvent", str);
        }
    }

    /* renamed from: a */
    public void m19055a(WebView webView, String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        m19056a(webView, "startSession", str, jSONObject, jSONObject2, jSONObject3);
    }

    /* renamed from: a */
    void m19056a(WebView webView, String str, Object... objArr) {
        if (webView == null) {
            C6528d.m19133a("The WebView is null for " + str);
            return;
        }
        StringBuilder sb = new StringBuilder(128);
        sb.append("if(window.omidBridge!==undefined){omidBridge.");
        sb.append(str);
        sb.append("(");
        m19059a(sb, objArr);
        sb.append(")}");
        m19057a(webView, sb);
    }

    /* renamed from: a */
    void m19057a(WebView webView, StringBuilder sb) {
        String sb2 = sb.toString();
        Handler handler = webView.getHandler();
        if (handler == null || Looper.myLooper() == handler.getLooper()) {
            m19065c(webView, sb2);
        } else {
            handler.post(new a(webView, sb2));
        }
    }

    /* renamed from: a */
    public void m19058a(WebView webView, JSONObject jSONObject) {
        m19056a(webView, C7198a.a.f17408e, jSONObject);
    }

    /* renamed from: a */
    void m19059a(StringBuilder sb, Object[] objArr) {
        if (objArr == null || objArr.length <= 0) {
            return;
        }
        for (Object obj : objArr) {
            if (obj == null) {
                sb.append('\"');
            } else {
                if (obj instanceof String) {
                    String obj2 = obj.toString();
                    if (obj2.startsWith("{")) {
                        sb.append(obj2);
                    } else {
                        sb.append('\"');
                        sb.append(obj2);
                    }
                } else {
                    sb.append(obj);
                }
                sb.append(",");
            }
            sb.append('\"');
            sb.append(",");
        }
        sb.setLength(sb.length() - 1);
    }

    /* renamed from: b */
    public void m19060b(WebView webView) {
        m19056a(webView, "publishImpressionEvent", new Object[0]);
    }

    /* renamed from: b */
    public void m19061b(WebView webView, String str) {
        m19056a(webView, "setState", str);
    }

    /* renamed from: b */
    public void m19062b(WebView webView, JSONObject jSONObject) {
        m19056a(webView, "publishLoadedEvent", jSONObject);
    }

    /* renamed from: c */
    public void m19063c(WebView webView) {
        m19056a(webView, "publishLoadedEvent", new Object[0]);
    }

    /* renamed from: c */
    public void m19064c(WebView webView, JSONObject jSONObject) {
        m19056a(webView, "setLastActivity", jSONObject);
    }

    /* renamed from: c */
    public boolean m19065c(WebView webView, String str) {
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
