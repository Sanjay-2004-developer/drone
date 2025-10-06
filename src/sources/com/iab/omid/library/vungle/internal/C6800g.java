package com.iab.omid.library.vungle.internal;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.webkit.WebView;
import com.iab.omid.library.vungle.adsession.ErrorType;
import com.iab.omid.library.vungle.utils.C6812d;
import com.ironsource.sdk.constants.C7198a;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.vungle.internal.g */
/* loaded from: classes3.dex */
public class C6800g {

    /* renamed from: a */
    private static C6800g f14462a = new C6800g();

    /* renamed from: com.iab.omid.library.vungle.internal.g$a */
    class a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ WebView f14463a;

        /* renamed from: b */
        final /* synthetic */ String f14464b;

        a(WebView webView, String str) {
            this.f14463a = webView;
            this.f14464b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            C6800g.this.m20353c(this.f14463a, this.f14464b);
        }
    }

    private C6800g() {
    }

    /* renamed from: a */
    public static final C6800g m20336a() {
        return f14462a;
    }

    /* renamed from: a */
    public void m20337a(WebView webView) {
        m20344a(webView, "finishSession", new Object[0]);
    }

    /* renamed from: a */
    public void m20338a(WebView webView, float f2) {
        m20344a(webView, "setDeviceVolume", Float.valueOf(f2));
    }

    /* renamed from: a */
    public void m20339a(WebView webView, ErrorType errorType, String str) {
        m20344a(webView, "error", errorType.toString(), str);
    }

    /* renamed from: a */
    public void m20340a(WebView webView, String str) {
        m20344a(webView, "setNativeViewHierarchy", str);
    }

    /* renamed from: a */
    public void m20341a(WebView webView, String str, String str2) {
        if (str == null || TextUtils.isEmpty(str2)) {
            return;
        }
        m20353c(webView, "(function() {this.omidVerificationProperties = this.omidVerificationProperties || {};Object.defineProperty(this.omidVerificationProperties, 'injectionId', {get: function() {var currentScript = document && document.currentScript;return currentScript && currentScript.getAttribute('data-injection-id');}, configurable: true});var script = document.createElement('script');script.setAttribute(\"type\",\"text/javascript\");script.setAttribute(\"src\",\"%SCRIPT_SRC%\");script.setAttribute(\"data-injection-id\",\"%INJECTION_ID%\");document.body.appendChild(script);})();".replace("%SCRIPT_SRC%", str).replace("%INJECTION_ID%", str2));
    }

    /* renamed from: a */
    public void m20342a(WebView webView, String str, JSONObject jSONObject) {
        if (jSONObject != null) {
            m20344a(webView, "publishMediaEvent", str, jSONObject);
        } else {
            m20344a(webView, "publishMediaEvent", str);
        }
    }

    /* renamed from: a */
    public void m20343a(WebView webView, String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        m20344a(webView, "startSession", str, jSONObject, jSONObject2, jSONObject3);
    }

    /* renamed from: a */
    void m20344a(WebView webView, String str, Object... objArr) {
        if (webView == null) {
            C6812d.m20421a("The WebView is null for " + str);
            return;
        }
        StringBuilder sb = new StringBuilder(128);
        sb.append("if(window.omidBridge!==undefined){omidBridge.");
        sb.append(str);
        sb.append("(");
        m20347a(sb, objArr);
        sb.append(")}");
        m20345a(webView, sb);
    }

    /* renamed from: a */
    void m20345a(WebView webView, StringBuilder sb) {
        String sb2 = sb.toString();
        Handler handler = webView.getHandler();
        if (handler == null || Looper.myLooper() == handler.getLooper()) {
            m20353c(webView, sb2);
        } else {
            handler.post(new a(webView, sb2));
        }
    }

    /* renamed from: a */
    public void m20346a(WebView webView, JSONObject jSONObject) {
        m20344a(webView, C7198a.a.f17408e, jSONObject);
    }

    /* renamed from: a */
    void m20347a(StringBuilder sb, Object[] objArr) {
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
    public void m20348b(WebView webView) {
        m20344a(webView, "publishImpressionEvent", new Object[0]);
    }

    /* renamed from: b */
    public void m20349b(WebView webView, String str) {
        m20344a(webView, "setState", str);
    }

    /* renamed from: b */
    public void m20350b(WebView webView, JSONObject jSONObject) {
        m20344a(webView, "publishLoadedEvent", jSONObject);
    }

    /* renamed from: c */
    public void m20351c(WebView webView) {
        m20344a(webView, "publishLoadedEvent", new Object[0]);
    }

    /* renamed from: c */
    public void m20352c(WebView webView, JSONObject jSONObject) {
        m20344a(webView, "setLastActivity", jSONObject);
    }

    /* renamed from: c */
    public boolean m20353c(WebView webView, String str) {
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
