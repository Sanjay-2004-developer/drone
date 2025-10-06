package com.iab.omid.library.ironsrc.internal;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.webkit.WebView;
import com.iab.omid.library.ironsrc.adsession.ErrorType;
import com.iab.omid.library.ironsrc.utils.C6720d;
import com.ironsource.sdk.constants.C7198a;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.ironsrc.internal.g */
/* loaded from: classes3.dex */
public class C6708g {

    /* renamed from: a */
    private static C6708g f14212a = new C6708g();

    /* renamed from: com.iab.omid.library.ironsrc.internal.g$a */
    class a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ WebView f14213a;

        /* renamed from: b */
        final /* synthetic */ String f14214b;

        a(C6708g c6708g, WebView webView, String str) {
            this.f14213a = webView;
            this.f14214b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f14213a.loadUrl(this.f14214b);
        }
    }

    private C6708g() {
    }

    /* renamed from: a */
    public static final C6708g m19866a() {
        return f14212a;
    }

    /* renamed from: a */
    public void m19867a(WebView webView) {
        m19874a(webView, "finishSession", new Object[0]);
    }

    /* renamed from: a */
    public void m19868a(WebView webView, float f2) {
        m19874a(webView, "setDeviceVolume", Float.valueOf(f2));
    }

    /* renamed from: a */
    public void m19869a(WebView webView, ErrorType errorType, String str) {
        m19874a(webView, "error", errorType.toString(), str);
    }

    /* renamed from: a */
    public void m19870a(WebView webView, String str) {
        m19874a(webView, "setNativeViewHierarchy", str);
    }

    /* renamed from: a */
    public void m19871a(WebView webView, String str, String str2) {
        if (str == null || TextUtils.isEmpty(str2)) {
            return;
        }
        m19883c(webView, "(function() {this.omidVerificationProperties = this.omidVerificationProperties || {};Object.defineProperty(this.omidVerificationProperties, 'injectionId', {get: function() {var currentScript = document && document.currentScript;return currentScript && currentScript.getAttribute('data-injection-id');}, configurable: true});var script = document.createElement('script');script.setAttribute(\"type\",\"text/javascript\");script.setAttribute(\"src\",\"%SCRIPT_SRC%\");script.setAttribute(\"data-injection-id\",\"%INJECTION_ID%\");document.body.appendChild(script);})();".replace("%SCRIPT_SRC%", str).replace("%INJECTION_ID%", str2));
    }

    /* renamed from: a */
    public void m19872a(WebView webView, String str, JSONObject jSONObject) {
        if (jSONObject != null) {
            m19874a(webView, "publishMediaEvent", str, jSONObject);
        } else {
            m19874a(webView, "publishMediaEvent", str);
        }
    }

    /* renamed from: a */
    public void m19873a(WebView webView, String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        m19874a(webView, "startSession", str, jSONObject, jSONObject2, jSONObject3);
    }

    /* renamed from: a */
    void m19874a(WebView webView, String str, Object... objArr) {
        if (webView == null) {
            C6720d.m19951a("The WebView is null for " + str);
            return;
        }
        StringBuilder sb = new StringBuilder(128);
        sb.append("javascript: if(window.omidBridge!==undefined){omidBridge.");
        sb.append(str);
        sb.append("(");
        m19877a(sb, objArr);
        sb.append(")}");
        m19875a(webView, sb);
    }

    /* renamed from: a */
    void m19875a(WebView webView, StringBuilder sb) {
        String sb2 = sb.toString();
        Handler handler = webView.getHandler();
        if (handler == null || Looper.myLooper() == handler.getLooper()) {
            webView.loadUrl(sb2);
        } else {
            handler.post(new a(this, webView, sb2));
        }
    }

    /* renamed from: a */
    public void m19876a(WebView webView, JSONObject jSONObject) {
        m19874a(webView, C7198a.a.f17408e, jSONObject);
    }

    /* renamed from: a */
    void m19877a(StringBuilder sb, Object[] objArr) {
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
    public void m19878b(WebView webView) {
        m19874a(webView, "publishImpressionEvent", new Object[0]);
    }

    /* renamed from: b */
    public void m19879b(WebView webView, String str) {
        m19874a(webView, "setState", str);
    }

    /* renamed from: b */
    public void m19880b(WebView webView, JSONObject jSONObject) {
        m19874a(webView, "publishLoadedEvent", jSONObject);
    }

    /* renamed from: c */
    public void m19881c(WebView webView) {
        m19874a(webView, "publishLoadedEvent", new Object[0]);
    }

    /* renamed from: c */
    public void m19882c(WebView webView, JSONObject jSONObject) {
        m19874a(webView, "setLastActivity", jSONObject);
    }

    /* renamed from: c */
    public boolean m19883c(WebView webView, String str) {
        if (webView == null || TextUtils.isEmpty(str)) {
            return false;
        }
        webView.loadUrl("javascript: " + str);
        return true;
    }
}
