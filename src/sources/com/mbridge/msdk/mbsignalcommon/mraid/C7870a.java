package com.mbridge.msdk.mbsignalcommon.mraid;

import android.webkit.WebView;
import java.util.Locale;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: CallMraidJS.java */
/* renamed from: com.mbridge.msdk.mbsignalcommon.mraid.a */
/* loaded from: classes3.dex */
public final class C7870a {
    /* renamed from: a */
    public static C7870a m27039a() {
        return a.f21885a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: CallMraidJS.java */
    /* renamed from: com.mbridge.msdk.mbsignalcommon.mraid.a$a */
    static class a {

        /* renamed from: a */
        private static final C7870a f21885a = new C7870a();
    }

    /* renamed from: a */
    public final void m27041a(WebView webView) {
        m27040c(webView, "javascript:window.mraidbridge.fireReadyEvent();");
    }

    /* renamed from: a */
    public final void m27047a(WebView webView, Map<String, Object> map) {
        if (map == null || map.size() == 0) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            try {
                jSONObject.put(entry.getKey(), entry.getValue());
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        m27040c(webView, String.format("javascript:window.mraidbridge.fireChangeEvent(%s);", jSONObject.toString()));
    }

    /* renamed from: a */
    public final void m27046a(WebView webView, String str, String str2) {
        m27040c(webView, String.format("javascript:window.mraidbridge.fireErrorEvent('%1s', '%2s');", str2, str));
    }

    /* renamed from: a */
    public final void m27043a(WebView webView, float f2, float f3) {
        m27040c(webView, String.format(Locale.CHINA, "javascript:window.mraidbridge.notifySizeChangeEvent(%.1f, %.1f);", Float.valueOf(f2), Float.valueOf(f3)));
    }

    /* renamed from: a */
    public final void m27042a(WebView webView, double d2) {
        m27040c(webView, String.format(Locale.CHINA, "javascript:window.mraidbridge.audioVolumeChange(%s);", Double.valueOf(d2)));
    }

    /* renamed from: b */
    public final void m27048b(WebView webView, float f2, float f3) {
        m27040c(webView, String.format(Locale.CHINA, "javascript:window.mraidbridge.setScreenSize(%.1f, %.1f);", Float.valueOf(f2), Float.valueOf(f3)));
    }

    /* renamed from: c */
    public final void m27051c(WebView webView, float f2, float f3) {
        m27040c(webView, String.format(Locale.CHINA, "javascript:window.mraidbridge.setMaxSize(%.1f, %.1f);", Float.valueOf(f2), Float.valueOf(f3)));
    }

    /* renamed from: a */
    public final void m27044a(WebView webView, float f2, float f3, float f4, float f5) {
        m27040c(webView, String.format(Locale.CHINA, "javascript:window.mraidbridge.setDefaultPosition(%.1f, %.1f, %.1f, %.1f);", Float.valueOf(f2), Float.valueOf(f3), Float.valueOf(f4), Float.valueOf(f5)));
    }

    /* renamed from: b */
    public final void m27049b(WebView webView, float f2, float f3, float f4, float f5) {
        m27040c(webView, String.format(Locale.CHINA, "javascript:window.mraidbridge.setCurrentPosition(%.1f, %.1f, %.1f, %.1f);", Float.valueOf(f2), Float.valueOf(f3), Float.valueOf(f4), Float.valueOf(f5)));
    }

    /* renamed from: a */
    public final void m27045a(WebView webView, String str) {
        m27040c(webView, String.format("javascript:window.mraidbridge.nativeCallComplete('%s');", str));
    }

    /* renamed from: b */
    public final void m27050b(WebView webView, String str) {
        m27040c(webView, String.format("javascript:window.mraidbridge.setIsViewable(%s);", str));
    }

    /* renamed from: c */
    private void m27040c(WebView webView, String str) {
        if (webView != null) {
            try {
                webView.loadUrl(str);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }
}
