package com.bytedance.sdk.openadsdk.core.widget.p256a;

import android.content.Context;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.bytedance.sdk.component.utils.C2528l;
import java.lang.ref.WeakReference;

/* compiled from: SSWebSettings.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.widget.a.c */
/* loaded from: classes2.dex */
public class C3039c {

    /* renamed from: a */
    private final WeakReference<Context> f12341a;

    /* renamed from: b */
    private boolean f12342b = true;

    /* renamed from: c */
    private final boolean f12343c = true;

    /* renamed from: d */
    private final boolean f12344d = true;

    /* renamed from: e */
    private final boolean f12345e = false;

    /* renamed from: f */
    private final boolean f12346f = true;

    /* renamed from: g */
    private boolean f12347g = true;

    /* renamed from: a */
    public static C3039c m17448a(Context context) {
        return new C3039c(context);
    }

    private C3039c(Context context) {
        this.f12341a = new WeakReference<>(context);
    }

    /* renamed from: a */
    public C3039c m17451a(boolean z) {
        this.f12347g = z;
        return this;
    }

    /* renamed from: b */
    public C3039c m17453b(boolean z) {
        this.f12342b = z;
        return this;
    }

    /* renamed from: a */
    public void m17452a(WebView webView) {
        if (webView == null || this.f12341a.get() == null) {
            return;
        }
        m17450b(webView);
        WebSettings settings = webView.getSettings();
        m17449a(settings);
        if (settings == null) {
            return;
        }
        try {
            settings.setJavaScriptEnabled(true);
        } catch (Exception e2) {
            C2528l.m13490e("SSWebSettings", e2.getMessage());
        }
        try {
            if (this.f12342b) {
                settings.setSupportZoom(true);
                settings.setBuiltInZoomControls(true);
            } else {
                settings.setSupportZoom(false);
            }
        } catch (Throwable th) {
            C2528l.m13490e("SSWebSettings", th.getMessage());
        }
        settings.setLoadWithOverviewMode(true);
        settings.setUseWideViewPort(true);
        settings.setDomStorageEnabled(true);
        settings.setAllowFileAccess(false);
        settings.setBlockNetworkImage(false);
        settings.setSavePassword(false);
        try {
            if (this.f12347g) {
                webView.setLayerType(2, null);
            } else {
                webView.setLayerType(0, null);
            }
        } catch (Throwable th2) {
            C2528l.m13490e("SSWebSettings", th2.getMessage());
        }
    }

    /* renamed from: b */
    public static void m17450b(WebView webView) {
        try {
            webView.removeJavascriptInterface("searchBoxJavaBridge_");
            webView.removeJavascriptInterface("accessibility");
            webView.removeJavascriptInterface("accessibilityTraversal");
        } catch (Throwable th) {
            C2528l.m13485d(th.toString());
        }
    }

    /* renamed from: a */
    private void m17449a(WebSettings webSettings) {
        try {
            webSettings.setMediaPlaybackRequiresUserGesture(false);
        } catch (Throwable th) {
            C2528l.m13485d(th.toString());
        }
    }
}
