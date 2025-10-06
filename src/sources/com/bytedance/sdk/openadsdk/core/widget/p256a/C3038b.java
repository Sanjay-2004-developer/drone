package com.bytedance.sdk.openadsdk.core.widget.p256a;

import android.content.MutableContextWrapper;
import android.net.Uri;
import android.text.TextUtils;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.bytedance.sdk.component.adexpress.p160a.p162b.C2139a;
import com.bytedance.sdk.component.adexpress.p166d.C2177e;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.component.widget.SSWebView;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.core.C3046x;
import com.bytedance.sdk.openadsdk.utils.C3177l;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: PreLoadWebView.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.widget.a.b */
/* loaded from: classes2.dex */
public class C3038b implements InterfaceC3037a {

    /* renamed from: c */
    private static volatile C3038b f12336c;

    /* renamed from: a */
    C3046x f12337a;

    /* renamed from: b */
    private SSWebView f12338b;

    /* renamed from: d */
    private AtomicInteger f12339d = new AtomicInteger(C2985o.m16727d().mo16858Z());

    /* renamed from: b */
    public static C3038b m17446b() {
        if (f12336c == null) {
            synchronized (C2177e.class) {
                if (f12336c == null) {
                    f12336c = new C3038b();
                }
            }
        }
        return f12336c;
    }

    /* renamed from: c */
    public void m17447c() {
        C2528l.m13473a("PreLoadWebView", "preload start", Integer.valueOf(this.f12339d.get()));
        String m11245e = C2139a.m11245e();
        if (TextUtils.isEmpty(m11245e)) {
            return;
        }
        try {
            SSWebView sSWebView = new SSWebView(new MutableContextWrapper(C2985o.m16723a()));
            this.f12338b = sSWebView;
            if (sSWebView.getWebView() == null) {
                return;
            }
            this.f12338b.setWebViewClient(new WebViewClient() { // from class: com.bytedance.sdk.openadsdk.core.widget.a.b.1
                @Override // android.webkit.WebViewClient
                public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
                    return true;
                }
            });
            m17445a(this.f12338b);
            Uri build = Uri.parse(m11245e).buildUpon().appendQueryParameter("isPreLoad", "1").build();
            C3046x c3046x = new C3046x(C2985o.m16723a());
            this.f12337a = c3046x;
            c3046x.m17580b(this.f12338b).m17561a(this).m17556a(this.f12338b);
            C2177e.m11596a().m11603a(this.f12338b, this.f12337a);
            this.f12338b.m13589a_(build.toString());
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    private void m17445a(SSWebView sSWebView) {
        if (sSWebView == null || sSWebView.getWebView() == null) {
            return;
        }
        try {
            C3039c.m17448a(C2985o.m16723a()).m17451a(false).m17452a(sSWebView.getWebView());
            sSWebView.setVerticalScrollBarEnabled(false);
            sSWebView.setHorizontalScrollBarEnabled(false);
            sSWebView.m13588a(true);
            sSWebView.m13600j();
            sSWebView.setUserAgentString(C3177l.m18433a(sSWebView.getWebView(), BuildConfig.VERSION_CODE));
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
            C2528l.m13490e("PreLoadWebView", e2.toString());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.p256a.InterfaceC3037a
    /* renamed from: a */
    public void mo17444a() {
        C2177e.m11596a().m11602a(this.f12338b);
        C2528l.m13473a("PreLoadWebView", "preload finish", Integer.valueOf(this.f12339d.get()));
        this.f12339d.decrementAndGet();
        if (this.f12339d.get() != 0) {
            m17447c();
        }
    }
}
