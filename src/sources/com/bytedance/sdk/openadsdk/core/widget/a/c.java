package com.bytedance.sdk.openadsdk.core.widget.a;

import android.content.Context;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.bytedance.sdk.component.utils.l;
import java.lang.ref.WeakReference;

/* compiled from: SSWebSettings.java */
/* loaded from: classes2.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private final WeakReference<Context> f7086a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f7087b = true;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f7088c = true;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f7089d = true;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f7090e = false;

    /* renamed from: f, reason: collision with root package name */
    private final boolean f7091f = true;

    /* renamed from: g, reason: collision with root package name */
    private boolean f7092g = true;

    public static c a(Context context) {
        return new c(context);
    }

    private c(Context context) {
        this.f7086a = new WeakReference<>(context);
    }

    public c a(boolean z) {
        this.f7092g = z;
        return this;
    }

    public c b(boolean z) {
        this.f7087b = z;
        return this;
    }

    public void a(WebView webView) {
        if (webView == null || this.f7086a.get() == null) {
            return;
        }
        b(webView);
        WebSettings settings = webView.getSettings();
        a(settings);
        if (settings == null) {
            return;
        }
        try {
            settings.setJavaScriptEnabled(true);
        } catch (Exception e2) {
            l.e("SSWebSettings", e2.getMessage());
        }
        try {
            if (this.f7087b) {
                settings.setSupportZoom(true);
                settings.setBuiltInZoomControls(true);
            } else {
                settings.setSupportZoom(false);
            }
        } catch (Throwable th) {
            l.e("SSWebSettings", th.getMessage());
        }
        settings.setLoadWithOverviewMode(true);
        settings.setUseWideViewPort(true);
        settings.setDomStorageEnabled(true);
        settings.setAllowFileAccess(false);
        settings.setBlockNetworkImage(false);
        settings.setSavePassword(false);
        try {
            if (this.f7092g) {
                webView.setLayerType(2, null);
            } else {
                webView.setLayerType(0, null);
            }
        } catch (Throwable th2) {
            l.e("SSWebSettings", th2.getMessage());
        }
    }

    public static void b(WebView webView) {
        try {
            webView.removeJavascriptInterface("searchBoxJavaBridge_");
            webView.removeJavascriptInterface("accessibility");
            webView.removeJavascriptInterface("accessibilityTraversal");
        } catch (Throwable th) {
            l.d(th.toString());
        }
    }

    private void a(WebSettings webSettings) {
        try {
            webSettings.setMediaPlaybackRequiresUserGesture(false);
        } catch (Throwable th) {
            l.d(th.toString());
        }
    }
}
