package com.iab.omid.library.bigosg.p296c;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.webkit.WebView;
import com.iab.omid.library.bigosg.p298e.C6629c;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.bigosg.c.e */
/* loaded from: classes3.dex */
public final class C6621e {

    /* renamed from: a */
    private static C6621e f13966a = new C6621e();

    private C6621e() {
    }

    /* renamed from: a */
    public static C6621e m19493a() {
        return f13966a;
    }

    /* renamed from: a */
    private void m19494a(final WebView webView, StringBuilder sb) {
        final String sb2 = sb.toString();
        Handler handler = webView.getHandler();
        if (handler == null || Looper.myLooper() == handler.getLooper()) {
            webView.loadUrl(sb2);
        } else {
            handler.post(new Runnable() { // from class: com.iab.omid.library.bigosg.c.e.1
                @Override // java.lang.Runnable
                public final void run() {
                    webView.loadUrl(sb2);
                }
            });
        }
    }

    /* renamed from: a */
    private static void m19495a(StringBuilder sb, Object[] objArr) {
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
    public static boolean m19496a(WebView webView, String str) {
        if (webView == null || TextUtils.isEmpty(str)) {
            return false;
        }
        webView.loadUrl("javascript: ".concat(String.valueOf(str)));
        return true;
    }

    /* renamed from: a */
    public final void m19497a(WebView webView, float f2) {
        m19500a(webView, "setDeviceVolume", Float.valueOf(f2));
    }

    /* renamed from: a */
    public final void m19498a(WebView webView, String str, JSONObject jSONObject) {
        if (jSONObject != null) {
            m19500a(webView, "publishMediaEvent", str, jSONObject);
        } else {
            m19500a(webView, "publishMediaEvent", str);
        }
    }

    /* renamed from: a */
    public final void m19499a(WebView webView, String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        m19500a(webView, "startSession", str, jSONObject, jSONObject2, jSONObject3);
    }

    /* renamed from: a */
    public final void m19500a(WebView webView, String str, Object... objArr) {
        if (webView == null) {
            C6629c.m19518a("The WebView is null for ".concat(String.valueOf(str)));
            return;
        }
        StringBuilder sb = new StringBuilder(128);
        sb.append("javascript: if(window.omidBridge!==undefined){omidBridge.");
        sb.append(str);
        sb.append("(");
        m19495a(sb, objArr);
        sb.append(")}");
        m19494a(webView, sb);
    }

    /* renamed from: b */
    public final void m19501b(WebView webView, String str) {
        m19500a(webView, "setNativeViewHierarchy", str);
    }
}
