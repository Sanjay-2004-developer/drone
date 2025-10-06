package com.iab.omid.library.adcolony.p288b;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.webkit.WebView;
import com.iab.omid.library.adcolony.adsession.ErrorType;
import com.iab.omid.library.adcolony.p290d.C6480c;
import com.ironsource.sdk.constants.C7198a;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.adcolony.b.e */
/* loaded from: classes3.dex */
public class C6471e {

    /* renamed from: a */
    private static C6471e f13523a = new C6471e();

    private C6471e() {
    }

    /* renamed from: a */
    public static final C6471e m18818a() {
        return f13523a;
    }

    /* renamed from: a */
    public void m18819a(WebView webView) {
        m18825a(webView, "finishSession", new Object[0]);
    }

    /* renamed from: a */
    public void m18820a(WebView webView, float f2) {
        m18825a(webView, "setDeviceVolume", Float.valueOf(f2));
    }

    /* renamed from: a */
    public void m18821a(WebView webView, ErrorType errorType, String str) {
        m18825a(webView, "error", errorType.toString(), str);
    }

    /* renamed from: a */
    public void m18822a(WebView webView, String str, String str2) {
        if (str == null || TextUtils.isEmpty(str2)) {
            return;
        }
        m18829a(webView, "(function() {this.omidVerificationProperties = this.omidVerificationProperties || {};this.omidVerificationProperties.injectionId = '%INJECTION_ID%';var script=document.createElement('script');script.setAttribute(\"type\",\"text/javascript\");script.setAttribute(\"src\",\"%SCRIPT_SRC%\");document.body.appendChild(script);})();".replace("%SCRIPT_SRC%", str).replace("%INJECTION_ID%", str2));
    }

    /* renamed from: a */
    public void m18823a(WebView webView, String str, JSONObject jSONObject) {
        if (jSONObject != null) {
            m18825a(webView, "publishMediaEvent", str, jSONObject);
        } else {
            m18825a(webView, "publishMediaEvent", str);
        }
    }

    /* renamed from: a */
    public void m18824a(WebView webView, String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        m18825a(webView, "startSession", str, jSONObject, jSONObject2, jSONObject3);
    }

    /* renamed from: a */
    void m18825a(WebView webView, String str, Object... objArr) {
        if (webView == null) {
            C6480c.m18877a("The WebView is null for " + str);
            return;
        }
        StringBuilder sb = new StringBuilder(128);
        sb.append("javascript: if(window.omidBridge!==undefined){omidBridge.");
        sb.append(str);
        sb.append("(");
        m18828a(sb, objArr);
        sb.append(")}");
        m18826a(webView, sb);
    }

    /* renamed from: a */
    void m18826a(final WebView webView, StringBuilder sb) {
        final String sb2 = sb.toString();
        Handler handler = webView.getHandler();
        if (handler == null || Looper.myLooper() == handler.getLooper()) {
            webView.loadUrl(sb2);
        } else {
            handler.post(new Runnable() { // from class: com.iab.omid.library.adcolony.b.e.1
                @Override // java.lang.Runnable
                public void run() {
                    webView.loadUrl(sb2);
                }
            });
        }
    }

    /* renamed from: a */
    public void m18827a(WebView webView, JSONObject jSONObject) {
        m18825a(webView, C7198a.a.f17408e, jSONObject);
    }

    /* renamed from: a */
    void m18828a(StringBuilder sb, Object[] objArr) {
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

    /* renamed from: a */
    public boolean m18829a(WebView webView, String str) {
        if (webView == null || TextUtils.isEmpty(str)) {
            return false;
        }
        webView.loadUrl("javascript: " + str);
        return true;
    }

    /* renamed from: b */
    public void m18830b(WebView webView) {
        m18825a(webView, "publishImpressionEvent", new Object[0]);
    }

    /* renamed from: b */
    public void m18831b(WebView webView, String str) {
        m18825a(webView, "setNativeViewHierarchy", str);
    }

    /* renamed from: b */
    public void m18832b(WebView webView, JSONObject jSONObject) {
        m18825a(webView, "publishLoadedEvent", jSONObject);
    }

    /* renamed from: c */
    public void m18833c(WebView webView) {
        m18825a(webView, "publishLoadedEvent", new Object[0]);
    }

    /* renamed from: c */
    public void m18834c(WebView webView, String str) {
        m18825a(webView, "setState", str);
    }
}
