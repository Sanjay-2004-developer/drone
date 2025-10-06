package com.iab.omid.library.mmadbridge.internal;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.webkit.WebView;
import com.iab.omid.library.mmadbridge.adsession.ErrorType;
import com.iab.omid.library.mmadbridge.utils.C6766d;
import com.ironsource.sdk.constants.C7198a;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.mmadbridge.internal.g */
/* loaded from: classes3.dex */
public class C6754g {

    /* renamed from: a */
    private static C6754g f14337a = new C6754g();

    /* renamed from: com.iab.omid.library.mmadbridge.internal.g$a */
    class a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ WebView f14338a;

        /* renamed from: b */
        final /* synthetic */ String f14339b;

        a(C6754g c6754g, WebView webView, String str) {
            this.f14338a = webView;
            this.f14339b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f14338a.loadUrl(this.f14339b);
        }
    }

    private C6754g() {
    }

    /* renamed from: a */
    public static final C6754g m20101a() {
        return f14337a;
    }

    /* renamed from: a */
    public void m20102a(WebView webView) {
        m20109a(webView, "finishSession", new Object[0]);
    }

    /* renamed from: a */
    public void m20103a(WebView webView, float f2) {
        m20109a(webView, "setDeviceVolume", Float.valueOf(f2));
    }

    /* renamed from: a */
    public void m20104a(WebView webView, ErrorType errorType, String str) {
        m20109a(webView, "error", errorType.toString(), str);
    }

    /* renamed from: a */
    public void m20105a(WebView webView, String str) {
        m20109a(webView, "setNativeViewHierarchy", str);
    }

    /* renamed from: a */
    public void m20106a(WebView webView, String str, String str2) {
        if (str == null || TextUtils.isEmpty(str2)) {
            return;
        }
        m20118c(webView, "(function() {this.omidVerificationProperties = this.omidVerificationProperties || {};Object.defineProperty(this.omidVerificationProperties, 'injectionId', {get: function() {var currentScript = document && document.currentScript;return currentScript && currentScript.getAttribute('data-injection-id');}, configurable: true});var script = document.createElement('script');script.setAttribute(\"type\",\"text/javascript\");script.setAttribute(\"src\",\"%SCRIPT_SRC%\");script.setAttribute(\"data-injection-id\",\"%INJECTION_ID%\");document.body.appendChild(script);})();".replace("%SCRIPT_SRC%", str).replace("%INJECTION_ID%", str2));
    }

    /* renamed from: a */
    public void m20107a(WebView webView, String str, JSONObject jSONObject) {
        if (jSONObject != null) {
            m20109a(webView, "publishMediaEvent", str, jSONObject);
        } else {
            m20109a(webView, "publishMediaEvent", str);
        }
    }

    /* renamed from: a */
    public void m20108a(WebView webView, String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        m20109a(webView, "startSession", str, jSONObject, jSONObject2, jSONObject3);
    }

    /* renamed from: a */
    void m20109a(WebView webView, String str, Object... objArr) {
        if (webView == null) {
            C6766d.m20186a("The WebView is null for " + str);
            return;
        }
        StringBuilder sb = new StringBuilder(128);
        sb.append("javascript: if(window.omidBridge!==undefined){omidBridge.");
        sb.append(str);
        sb.append("(");
        m20112a(sb, objArr);
        sb.append(")}");
        m20110a(webView, sb);
    }

    /* renamed from: a */
    void m20110a(WebView webView, StringBuilder sb) {
        String sb2 = sb.toString();
        Handler handler = webView.getHandler();
        if (handler == null || Looper.myLooper() == handler.getLooper()) {
            webView.loadUrl(sb2);
        } else {
            handler.post(new a(this, webView, sb2));
        }
    }

    /* renamed from: a */
    public void m20111a(WebView webView, JSONObject jSONObject) {
        m20109a(webView, C7198a.a.f17408e, jSONObject);
    }

    /* renamed from: a */
    void m20112a(StringBuilder sb, Object[] objArr) {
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
    public void m20113b(WebView webView) {
        m20109a(webView, "publishImpressionEvent", new Object[0]);
    }

    /* renamed from: b */
    public void m20114b(WebView webView, String str) {
        m20109a(webView, "setState", str);
    }

    /* renamed from: b */
    public void m20115b(WebView webView, JSONObject jSONObject) {
        m20109a(webView, "publishLoadedEvent", jSONObject);
    }

    /* renamed from: c */
    public void m20116c(WebView webView) {
        m20109a(webView, "publishLoadedEvent", new Object[0]);
    }

    /* renamed from: c */
    public void m20117c(WebView webView, JSONObject jSONObject) {
        m20109a(webView, "setLastActivity", jSONObject);
    }

    /* renamed from: c */
    public boolean m20118c(WebView webView, String str) {
        if (webView == null || TextUtils.isEmpty(str)) {
            return false;
        }
        webView.loadUrl("javascript: " + str);
        return true;
    }
}
