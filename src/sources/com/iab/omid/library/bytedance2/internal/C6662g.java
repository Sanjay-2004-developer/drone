package com.iab.omid.library.bytedance2.internal;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.webkit.WebView;
import com.iab.omid.library.bytedance2.adsession.ErrorType;
import com.iab.omid.library.bytedance2.utils.C6674d;
import com.ironsource.sdk.constants.C7198a;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.bytedance2.internal.g */
/* loaded from: classes3.dex */
public class C6662g {

    /* renamed from: a */
    private static C6662g f14086a = new C6662g();

    /* renamed from: com.iab.omid.library.bytedance2.internal.g$a */
    class a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ WebView f14087a;

        /* renamed from: b */
        final /* synthetic */ String f14088b;

        a(WebView webView, String str) {
            this.f14087a = webView;
            this.f14088b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            C6662g.this.m19648c(this.f14087a, this.f14088b);
        }
    }

    private C6662g() {
    }

    /* renamed from: a */
    public static final C6662g m19631a() {
        return f14086a;
    }

    /* renamed from: a */
    public void m19632a(WebView webView) {
        m19639a(webView, "finishSession", new Object[0]);
    }

    /* renamed from: a */
    public void m19633a(WebView webView, float f2) {
        m19639a(webView, "setDeviceVolume", Float.valueOf(f2));
    }

    /* renamed from: a */
    public void m19634a(WebView webView, ErrorType errorType, String str) {
        m19639a(webView, "error", errorType.toString(), str);
    }

    /* renamed from: a */
    public void m19635a(WebView webView, String str) {
        m19639a(webView, "setNativeViewHierarchy", str);
    }

    /* renamed from: a */
    public void m19636a(WebView webView, String str, String str2) {
        if (str == null || TextUtils.isEmpty(str2)) {
            return;
        }
        m19648c(webView, "(function() {this.omidVerificationProperties = this.omidVerificationProperties || {};Object.defineProperty(this.omidVerificationProperties, 'injectionId', {get: function() {var currentScript = document && document.currentScript;return currentScript && currentScript.getAttribute('data-injection-id');}, configurable: true});var script = document.createElement('script');script.setAttribute(\"type\",\"text/javascript\");script.setAttribute(\"src\",\"%SCRIPT_SRC%\");script.setAttribute(\"data-injection-id\",\"%INJECTION_ID%\");document.body.appendChild(script);})();".replace("%SCRIPT_SRC%", str).replace("%INJECTION_ID%", str2));
    }

    /* renamed from: a */
    public void m19637a(WebView webView, String str, JSONObject jSONObject) {
        if (jSONObject != null) {
            m19639a(webView, "publishMediaEvent", str, jSONObject);
        } else {
            m19639a(webView, "publishMediaEvent", str);
        }
    }

    /* renamed from: a */
    public void m19638a(WebView webView, String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        m19639a(webView, "startSession", str, jSONObject, jSONObject2, jSONObject3);
    }

    /* renamed from: a */
    void m19639a(WebView webView, String str, Object... objArr) {
        if (webView == null) {
            C6674d.m19716a("The WebView is null for " + str);
            return;
        }
        StringBuilder sb = new StringBuilder(128);
        sb.append("if(window.omidBridge!==undefined){omidBridge.");
        sb.append(str);
        sb.append("(");
        m19642a(sb, objArr);
        sb.append(")}");
        m19640a(webView, sb);
    }

    /* renamed from: a */
    void m19640a(WebView webView, StringBuilder sb) {
        String sb2 = sb.toString();
        Handler handler = webView.getHandler();
        if (handler == null || Looper.myLooper() == handler.getLooper()) {
            m19648c(webView, sb2);
        } else {
            handler.post(new a(webView, sb2));
        }
    }

    /* renamed from: a */
    public void m19641a(WebView webView, JSONObject jSONObject) {
        m19639a(webView, C7198a.a.f17408e, jSONObject);
    }

    /* renamed from: a */
    void m19642a(StringBuilder sb, Object[] objArr) {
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
    public void m19643b(WebView webView) {
        m19639a(webView, "publishImpressionEvent", new Object[0]);
    }

    /* renamed from: b */
    public void m19644b(WebView webView, String str) {
        m19639a(webView, "setState", str);
    }

    /* renamed from: b */
    public void m19645b(WebView webView, JSONObject jSONObject) {
        m19639a(webView, "publishLoadedEvent", jSONObject);
    }

    /* renamed from: c */
    public void m19646c(WebView webView) {
        m19639a(webView, "publishLoadedEvent", new Object[0]);
    }

    /* renamed from: c */
    public void m19647c(WebView webView, JSONObject jSONObject) {
        m19639a(webView, "setLastActivity", jSONObject);
    }

    /* renamed from: c */
    public boolean m19648c(WebView webView, String str) {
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
