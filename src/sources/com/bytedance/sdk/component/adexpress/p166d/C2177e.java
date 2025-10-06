package com.bytedance.sdk.component.adexpress.p166d;

import android.content.Context;
import android.content.MutableContextWrapper;
import android.text.TextUtils;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.bytedance.sdk.component.adexpress.C2172d;
import com.bytedance.sdk.component.adexpress.p160a.p161a.C2135a;
import com.bytedance.sdk.component.adexpress.p160a.p161a.InterfaceC2137c;
import com.bytedance.sdk.component.adexpress.p165c.C2168c;
import com.bytedance.sdk.component.p159a.C2133z;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.component.widget.SSWebView;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: WebViewPool.java */
/* renamed from: com.bytedance.sdk.component.adexpress.d.e */
/* loaded from: classes2.dex */
public class C2177e {

    /* renamed from: d */
    private static final byte[] f7094d = new byte[0];

    /* renamed from: e */
    private static int f7095e = 10;

    /* renamed from: g */
    private static volatile C2177e f7096g;

    /* renamed from: f */
    private final AtomicBoolean f7100f = new AtomicBoolean(false);

    /* renamed from: a */
    private List<SSWebView> f7097a = new ArrayList();

    /* renamed from: b */
    private Map<Integer, C2175c> f7098b = new HashMap();

    /* renamed from: c */
    private Map<Integer, C2176d> f7099c = new HashMap();

    private C2177e() {
        InterfaceC2137c m11212c = C2135a.m11206a().m11212c();
        if (m11212c != null) {
            f7095e = m11212c.mo11228j();
        }
    }

    /* renamed from: a */
    public static C2177e m11596a() {
        if (f7096g == null) {
            synchronized (C2177e.class) {
                if (f7096g == null) {
                    f7096g = new C2177e();
                }
            }
        }
        return f7096g;
    }

    /* renamed from: a */
    public SSWebView m11598a(Context context, String str) {
        if (m11606c() <= 0) {
            return null;
        }
        if (C2168c.m11555a(str) && m11606c() <= 1) {
            C2528l.m13473a("WebViewPool", "get WebView from pool; but ad type is does not meet the requirement ", Integer.valueOf(m11606c()));
            return null;
        }
        SSWebView remove = this.f7097a.remove(0);
        if (remove == null) {
            return null;
        }
        try {
            ((MutableContextWrapper) remove.getContext()).setBaseContext(context);
            remove.setRecycler(false);
            C2528l.m13473a("WebViewPool", "get WebView from pool; current available count: ", Integer.valueOf(m11606c()));
            return remove;
        } catch (Exception unused) {
            C2528l.m13473a("WebViewPool", "get WebView from pool exception; current available count: ", Integer.valueOf(m11606c()));
            return null;
        }
    }

    /* renamed from: a */
    public void m11602a(SSWebView sSWebView) {
        if (sSWebView == null) {
            return;
        }
        m11597e(sSWebView);
        sSWebView.m13591b_("SDK_INJECT_GLOBAL");
        m11609d(sSWebView);
        m11605b(sSWebView);
    }

    /* renamed from: b */
    public void m11605b(SSWebView sSWebView) {
        if (sSWebView == null) {
            return;
        }
        if (this.f7097a.size() >= f7095e) {
            C2528l.m13477b("WebViewPool", "WebView pool is full，destroy webview");
            try {
                Context context = sSWebView.getContext();
                if (context instanceof MutableContextWrapper) {
                    ((MutableContextWrapper) context).setBaseContext(context.getApplicationContext());
                }
                sSWebView.mo13602l();
                return;
            } catch (Exception e2) {
                C2528l.m13473a("WebViewPool", "WebView pool is full，destroy webview ", e2.getMessage());
                return;
            }
        }
        if (this.f7097a.contains(sSWebView)) {
            return;
        }
        try {
            ((MutableContextWrapper) sSWebView.getContext()).setBaseContext(C2172d.m11568a());
            sSWebView.setRecycler(true);
            this.f7097a.add(sSWebView);
            C2528l.m13473a("WebViewPool", "recycle WebView，current available count: ", Integer.valueOf(m11606c()));
        } catch (Exception e3) {
            C2528l.m13473a("WebViewPool", "recycle WebView fail，current available count: ", Integer.valueOf(m11606c()), "exception is ", e3.getMessage());
        }
    }

    /* renamed from: c */
    public boolean m11607c(SSWebView sSWebView) {
        if (sSWebView == null) {
            return false;
        }
        C2528l.m13477b("WebViewPool", "WebView render fail and abandon");
        try {
            Context context = sSWebView.getContext();
            if (context instanceof MutableContextWrapper) {
                ((MutableContextWrapper) context).setBaseContext(context.getApplicationContext());
            }
            sSWebView.mo13602l();
        } catch (Exception e2) {
            C2528l.m13473a("WebViewPool", "WebView abandon failed ", e2.getMessage());
        }
        return true;
    }

    /* renamed from: b */
    public void m11604b() {
        for (SSWebView sSWebView : this.f7097a) {
            if (sSWebView != null) {
                try {
                    Context context = sSWebView.getContext();
                    if (context instanceof MutableContextWrapper) {
                        ((MutableContextWrapper) context).setBaseContext(context.getApplicationContext());
                    }
                    sSWebView.mo13602l();
                } catch (Exception e2) {
                    C2528l.m13473a("WebViewPool", "WebView clear failed ", e2.getMessage());
                }
            }
        }
        this.f7097a.clear();
    }

    /* renamed from: c */
    public int m11606c() {
        return this.f7097a.size();
    }

    /* renamed from: d */
    public int m11608d() {
        return this.f7097a.size();
    }

    /* renamed from: e */
    private void m11597e(SSWebView sSWebView) {
        sSWebView.removeAllViews();
        sSWebView.m13592c();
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
        sSWebView.setDefaultTextEncodingName(C7963C.UTF8_NAME);
        sSWebView.setDefaultFontSize(16);
    }

    /* renamed from: a */
    public void m11603a(SSWebView sSWebView, InterfaceC2174b interfaceC2174b) {
        if (sSWebView == null || interfaceC2174b == null) {
            return;
        }
        C2175c c2175c = this.f7098b.get(Integer.valueOf(sSWebView.hashCode()));
        if (c2175c != null) {
            c2175c.m11594a(interfaceC2174b);
        } else {
            c2175c = new C2175c(interfaceC2174b);
            this.f7098b.put(Integer.valueOf(sSWebView.hashCode()), c2175c);
        }
        sSWebView.m13585a(c2175c, "SDK_INJECT_GLOBAL");
    }

    /* renamed from: d */
    public void m11609d(SSWebView sSWebView) {
        if (sSWebView == null) {
            return;
        }
        C2175c c2175c = this.f7098b.get(Integer.valueOf(sSWebView.hashCode()));
        if (c2175c != null) {
            c2175c.m11594a(null);
        }
        sSWebView.m13591b_("SDK_INJECT_GLOBAL");
    }

    /* renamed from: a */
    public void m11600a(WebView webView, C2133z c2133z, String str) {
        if (webView == null || c2133z == null || TextUtils.isEmpty(str)) {
            return;
        }
        C2176d c2176d = this.f7099c.get(Integer.valueOf(webView.hashCode()));
        if (c2176d != null) {
            c2176d.m11595a(c2133z);
        } else {
            c2176d = new C2176d(c2133z);
            this.f7099c.put(Integer.valueOf(webView.hashCode()), c2176d);
        }
        webView.addJavascriptInterface(c2176d, str);
    }

    /* renamed from: a */
    public void m11601a(WebView webView, String str) {
        if (webView == null || TextUtils.isEmpty(str)) {
            return;
        }
        C2176d c2176d = this.f7099c.get(Integer.valueOf(webView.hashCode()));
        if (c2176d != null) {
            c2176d.m11595a(null);
        }
        webView.removeJavascriptInterface(str);
    }

    /* renamed from: a */
    public void m11599a(int i2) {
        synchronized (f7094d) {
            f7095e = i2;
        }
    }
}
