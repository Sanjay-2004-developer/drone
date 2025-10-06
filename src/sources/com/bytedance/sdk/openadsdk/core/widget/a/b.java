package com.bytedance.sdk.openadsdk.core.widget.a;

import android.content.MutableContextWrapper;
import android.net.Uri;
import android.text.TextUtils;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.component.widget.SSWebView;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.core.x;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: PreLoadWebView.java */
/* loaded from: classes2.dex */
public class b implements a {

    /* renamed from: c, reason: collision with root package name */
    private static volatile b f7081c;

    /* renamed from: a, reason: collision with root package name */
    x f7082a;

    /* renamed from: b, reason: collision with root package name */
    private SSWebView f7083b;

    /* renamed from: d, reason: collision with root package name */
    private AtomicInteger f7084d = new AtomicInteger(o.d().Z());

    public static b b() {
        if (f7081c == null) {
            synchronized (com.bytedance.sdk.component.adexpress.d.e.class) {
                if (f7081c == null) {
                    f7081c = new b();
                }
            }
        }
        return f7081c;
    }

    public void c() {
        l.a("PreLoadWebView", "preload start", Integer.valueOf(this.f7084d.get()));
        String e2 = com.bytedance.sdk.component.adexpress.a.b.a.e();
        if (TextUtils.isEmpty(e2)) {
            return;
        }
        try {
            SSWebView sSWebView = new SSWebView(new MutableContextWrapper(o.a()));
            this.f7083b = sSWebView;
            if (sSWebView.getWebView() == null) {
                return;
            }
            this.f7083b.setWebViewClient(new WebViewClient() { // from class: com.bytedance.sdk.openadsdk.core.widget.a.b.1
                @Override // android.webkit.WebViewClient
                public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
                    return true;
                }
            });
            a(this.f7083b);
            Uri build = Uri.parse(e2).buildUpon().appendQueryParameter("isPreLoad", "1").build();
            x xVar = new x(o.a());
            this.f7082a = xVar;
            xVar.b(this.f7083b).a(this).a(this.f7083b);
            com.bytedance.sdk.component.adexpress.d.e.a().a(this.f7083b, this.f7082a);
            this.f7083b.a_(build.toString());
        } catch (Exception unused) {
        }
    }

    private void a(SSWebView sSWebView) {
        if (sSWebView == null || sSWebView.getWebView() == null) {
            return;
        }
        try {
            c.a(o.a()).a(false).a(sSWebView.getWebView());
            sSWebView.setVerticalScrollBarEnabled(false);
            sSWebView.setHorizontalScrollBarEnabled(false);
            sSWebView.a(true);
            sSWebView.j();
            sSWebView.setUserAgentString(com.bytedance.sdk.openadsdk.utils.l.a(sSWebView.getWebView(), BuildConfig.VERSION_CODE));
            sSWebView.setMixedContentMode(0);
            sSWebView.setJavaScriptEnabled(true);
            sSWebView.setJavaScriptCanOpenWindowsAutomatically(true);
            sSWebView.setDomStorageEnabled(true);
            sSWebView.setDatabaseEnabled(true);
            sSWebView.setAppCacheEnabled(true);
            sSWebView.setAllowFileAccess(false);
            sSWebView.setSupportZoom(true);
            sSWebView.setBuiltInZoomControls(true);
            sSWebView.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NARROW_COLUMNS);
            sSWebView.setUseWideViewPort(true);
        } catch (Exception e2) {
            l.e("PreLoadWebView", e2.toString());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.a.a
    public void a() {
        com.bytedance.sdk.component.adexpress.d.e.a().a(this.f7083b);
        l.a("PreLoadWebView", "preload finish", Integer.valueOf(this.f7084d.get()));
        this.f7084d.decrementAndGet();
        if (this.f7084d.get() != 0) {
            c();
        }
    }
}
