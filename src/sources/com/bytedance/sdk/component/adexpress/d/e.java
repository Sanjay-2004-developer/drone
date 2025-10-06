package com.bytedance.sdk.component.adexpress.d;

import android.content.Context;
import android.content.MutableContextWrapper;
import android.text.TextUtils;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.bytedance.sdk.component.a.z;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.component.widget.SSWebView;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: WebViewPool.java */
/* loaded from: classes2.dex */
public class e {

    /* renamed from: d, reason: collision with root package name */
    private static final byte[] f2548d = new byte[0];

    /* renamed from: e, reason: collision with root package name */
    private static int f2549e = 10;

    /* renamed from: g, reason: collision with root package name */
    private static volatile e f2550g;

    /* renamed from: f, reason: collision with root package name */
    private final AtomicBoolean f2554f = new AtomicBoolean(false);

    /* renamed from: a, reason: collision with root package name */
    private List<SSWebView> f2551a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    private Map<Integer, c> f2552b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    private Map<Integer, d> f2553c = new HashMap();

    private e() {
        com.bytedance.sdk.component.adexpress.a.a.c c2 = com.bytedance.sdk.component.adexpress.a.a.a.a().c();
        if (c2 != null) {
            f2549e = c2.j();
        }
    }

    public static e a() {
        if (f2550g == null) {
            synchronized (e.class) {
                if (f2550g == null) {
                    f2550g = new e();
                }
            }
        }
        return f2550g;
    }

    public SSWebView a(Context context, String str) {
        if (c() <= 0) {
            return null;
        }
        if (com.bytedance.sdk.component.adexpress.c.c.a(str) && c() <= 1) {
            l.a("WebViewPool", "get WebView from pool; but ad type is does not meet the requirement ", Integer.valueOf(c()));
            return null;
        }
        SSWebView remove = this.f2551a.remove(0);
        if (remove == null) {
            return null;
        }
        try {
            ((MutableContextWrapper) remove.getContext()).setBaseContext(context);
            remove.setRecycler(false);
            l.a("WebViewPool", "get WebView from pool; current available count: ", Integer.valueOf(c()));
            return remove;
        } catch (Exception unused) {
            l.a("WebViewPool", "get WebView from pool exception; current available count: ", Integer.valueOf(c()));
            return null;
        }
    }

    public void a(SSWebView sSWebView) {
        if (sSWebView == null) {
            return;
        }
        e(sSWebView);
        sSWebView.b_("SDK_INJECT_GLOBAL");
        d(sSWebView);
        b(sSWebView);
    }

    public void b(SSWebView sSWebView) {
        if (sSWebView == null) {
            return;
        }
        if (this.f2551a.size() >= f2549e) {
            l.b("WebViewPool", "WebView pool is full，destroy webview");
            try {
                Context context = sSWebView.getContext();
                if (context instanceof MutableContextWrapper) {
                    ((MutableContextWrapper) context).setBaseContext(context.getApplicationContext());
                }
                sSWebView.l();
                return;
            } catch (Exception e2) {
                l.a("WebViewPool", "WebView pool is full，destroy webview ", e2.getMessage());
                return;
            }
        }
        if (this.f2551a.contains(sSWebView)) {
            return;
        }
        try {
            ((MutableContextWrapper) sSWebView.getContext()).setBaseContext(com.bytedance.sdk.component.adexpress.d.a());
            sSWebView.setRecycler(true);
            this.f2551a.add(sSWebView);
            l.a("WebViewPool", "recycle WebView，current available count: ", Integer.valueOf(c()));
        } catch (Exception e3) {
            l.a("WebViewPool", "recycle WebView fail，current available count: ", Integer.valueOf(c()), "exception is ", e3.getMessage());
        }
    }

    public boolean c(SSWebView sSWebView) {
        if (sSWebView == null) {
            return false;
        }
        l.b("WebViewPool", "WebView render fail and abandon");
        try {
            Context context = sSWebView.getContext();
            if (context instanceof MutableContextWrapper) {
                ((MutableContextWrapper) context).setBaseContext(context.getApplicationContext());
            }
            sSWebView.l();
        } catch (Exception e2) {
            l.a("WebViewPool", "WebView abandon failed ", e2.getMessage());
        }
        return true;
    }

    public void b() {
        for (SSWebView sSWebView : this.f2551a) {
            if (sSWebView != null) {
                try {
                    Context context = sSWebView.getContext();
                    if (context instanceof MutableContextWrapper) {
                        ((MutableContextWrapper) context).setBaseContext(context.getApplicationContext());
                    }
                    sSWebView.l();
                } catch (Exception e2) {
                    l.a("WebViewPool", "WebView clear failed ", e2.getMessage());
                }
            }
        }
        this.f2551a.clear();
    }

    public int c() {
        return this.f2551a.size();
    }

    public int d() {
        return this.f2551a.size();
    }

    private void e(SSWebView sSWebView) {
        sSWebView.removeAllViews();
        sSWebView.c();
        sSWebView.setWebChromeClient(null);
        sSWebView.setWebViewClient(null);
        sSWebView.setDownloadListener(null);
        sSWebView.setJavaScriptEnabled(true);
        sSWebView.setAppCacheEnabled(false);
        sSWebView.setSupportZoom(false);
        sSWebView.setUseWideViewPort(true);
        sSWebView.setJavaScriptCanOpenWindowsAutomatically(true);
        sSWebView.setDomStorageEnabled(true);
        sSWebView.setBuiltInZoomControls(false);
        sSWebView.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NORMAL);
        sSWebView.setLoadWithOverviewMode(false);
        sSWebView.setDefaultTextEncodingName(C.UTF8_NAME);
        sSWebView.setDefaultFontSize(16);
    }

    public void a(SSWebView sSWebView, b bVar) {
        if (sSWebView == null || bVar == null) {
            return;
        }
        c cVar = this.f2552b.get(Integer.valueOf(sSWebView.hashCode()));
        if (cVar != null) {
            cVar.a(bVar);
        } else {
            cVar = new c(bVar);
            this.f2552b.put(Integer.valueOf(sSWebView.hashCode()), cVar);
        }
        sSWebView.a(cVar, "SDK_INJECT_GLOBAL");
    }

    public void d(SSWebView sSWebView) {
        if (sSWebView == null) {
            return;
        }
        c cVar = this.f2552b.get(Integer.valueOf(sSWebView.hashCode()));
        if (cVar != null) {
            cVar.a(null);
        }
        sSWebView.b_("SDK_INJECT_GLOBAL");
    }

    public void a(WebView webView, z zVar, String str) {
        if (webView == null || zVar == null || TextUtils.isEmpty(str)) {
            return;
        }
        d dVar = this.f2553c.get(Integer.valueOf(webView.hashCode()));
        if (dVar != null) {
            dVar.a(zVar);
        } else {
            dVar = new d(zVar);
            this.f2553c.put(Integer.valueOf(webView.hashCode()), dVar);
        }
        webView.addJavascriptInterface(dVar, str);
    }

    public void a(WebView webView, String str) {
        if (webView == null || TextUtils.isEmpty(str)) {
            return;
        }
        d dVar = this.f2553c.get(Integer.valueOf(webView.hashCode()));
        if (dVar != null) {
            dVar.a(null);
        }
        webView.removeJavascriptInterface(str);
    }

    public void a(int i2) {
        synchronized (f2548d) {
            f2549e = i2;
        }
    }
}
