package sg.bigo.ads.controller.g;

import android.content.Context;
import android.os.SystemClock;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import sg.bigo.ads.a.a;
import sg.bigo.ads.api.core.c;
import sg.bigo.ads.core.h.e;

/* loaded from: classes4.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    final sg.bigo.ads.api.core.c f19174a;

    /* renamed from: b, reason: collision with root package name */
    public final c.b f19175b;

    /* renamed from: c, reason: collision with root package name */
    public final int f19176c;

    /* renamed from: d, reason: collision with root package name */
    boolean f19177d = false;

    /* renamed from: e, reason: collision with root package name */
    String f19178e = "";

    /* renamed from: f, reason: collision with root package name */
    e f19179f;

    /* renamed from: g, reason: collision with root package name */
    long f19180g;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: sg.bigo.ads.controller.g.a$a, reason: collision with other inner class name */
    public interface InterfaceC0357a {
        void a(String str);

        void a(String str, long j2, boolean z, int i2);
    }

    public a(sg.bigo.ads.api.core.c cVar) {
        this.f19174a = cVar;
        c.b K = cVar.K();
        this.f19175b = K;
        this.f19176c = K.e();
    }

    static /* synthetic */ void a(a aVar, final String str, int i2, final InterfaceC0357a interfaceC0357a) {
        if (i2 == 0) {
            aVar.a(str, interfaceC0357a);
            return;
        }
        if (i2 != 2) {
            sg.bigo.ads.common.k.a.a(0, "Preload", "PreloadLand: error open type.");
            return;
        }
        aVar.f19180g = SystemClock.elapsedRealtime();
        Context context = sg.bigo.ads.common.b.a.f18332a;
        a.C0320a c0320a = new a.C0320a();
        c0320a.f17461a = str;
        sg.bigo.ads.a.a a2 = c0320a.a();
        sg.bigo.ads.a.c.a(context, a2.f17454a, new a.b() { // from class: sg.bigo.ads.controller.g.a.1
            @Override // sg.bigo.ads.a.a.b
            public final void a(Context context2, String str2, final int i3, String str3) {
                sg.bigo.ads.common.k.a.a(0, 3, "Preload", "Preload by chrome tabs failed, using webView.");
                a.this.a(str2, new InterfaceC0357a() { // from class: sg.bigo.ads.controller.g.a.1.1
                    @Override // sg.bigo.ads.controller.g.a.InterfaceC0357a
                    public final void a(String str4) {
                        if (interfaceC0357a != null) {
                            interfaceC0357a.a(str4);
                        }
                    }

                    @Override // sg.bigo.ads.controller.g.a.InterfaceC0357a
                    public final void a(String str4, long j2, boolean z, int i4) {
                        if (interfaceC0357a != null) {
                            interfaceC0357a.a(str4, j2, z, d.a(i3));
                        }
                    }
                });
            }

            @Override // sg.bigo.ads.a.a.b
            public final void a(String str2, String str3, String str4) {
                InterfaceC0357a interfaceC0357a2 = interfaceC0357a;
                if (interfaceC0357a2 != null) {
                    interfaceC0357a2.a(str, SystemClock.elapsedRealtime() - a.this.f19180g, true, 2);
                }
            }
        });
    }

    public final void a() {
        sg.bigo.ads.common.k.a.a(0, 3, "Preload", "recycleLandWebView isPreloadWebViewReady=" + this.f19177d);
        e eVar = this.f19179f;
        if (eVar != null) {
            eVar.destroy();
            this.f19179f = null;
        }
    }

    final void a(final String str, final InterfaceC0357a interfaceC0357a) {
        this.f19180g = SystemClock.elapsedRealtime();
        interfaceC0357a.a(str);
        e a2 = e.a(sg.bigo.ads.common.b.a.f18332a);
        this.f19179f = a2;
        if (a2 == null) {
            return;
        }
        a2.setWebChromeClient(new sg.bigo.ads.core.h.c());
        this.f19179f.setWebViewClient(new sg.bigo.ads.core.h.d() { // from class: sg.bigo.ads.controller.g.a.2
            @Override // sg.bigo.ads.core.h.d
            public final void a(RenderProcessGoneDetail renderProcessGoneDetail) {
                a.this.f19179f = null;
                interfaceC0357a.a(str, SystemClock.elapsedRealtime() - a.this.f19180g, false, 0);
            }

            @Override // sg.bigo.ads.core.h.d, android.webkit.WebViewClient
            public final void onPageFinished(WebView webView, String str2) {
                super.onPageFinished(webView, str2);
                sg.bigo.ads.common.k.a.a(0, 3, "Preload", "onPageFinished: url=" + webView.getUrl());
                interfaceC0357a.a(str2, SystemClock.elapsedRealtime() - a.this.f19180g, true, 0);
            }

            @Override // android.webkit.WebViewClient
            public final void onReceivedError(WebView webView, int i2, String str2, String str3) {
                super.onReceivedError(webView, i2, str2, str3);
                sg.bigo.ads.common.k.a.b("Preload", "onReceivedError: " + i2 + " " + str2);
                interfaceC0357a.a(str, SystemClock.elapsedRealtime() - a.this.f19180g, false, 0);
            }

            @Override // sg.bigo.ads.core.h.d, android.webkit.WebViewClient
            public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                super.onReceivedError(webView, webResourceRequest, webResourceError);
                if (webResourceRequest.isForMainFrame()) {
                    onReceivedError(webView, webResourceError.getErrorCode(), webResourceError.getDescription().toString(), webResourceRequest.getUrl().toString());
                }
            }

            @Override // sg.bigo.ads.core.h.d, android.webkit.WebViewClient
            public final void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
                if (webResourceRequest.isForMainFrame()) {
                    onReceivedError(webView, webResourceResponse.getStatusCode(), webResourceResponse.getReasonPhrase(), webResourceRequest.getUrl().toString());
                }
            }
        });
        this.f19179f.setLeft(0);
        this.f19179f.setTop(0);
        this.f19179f.setRight(sg.bigo.ads.common.utils.e.b(sg.bigo.ads.common.b.a.f18332a));
        this.f19179f.setBottom(sg.bigo.ads.common.utils.e.c(sg.bigo.ads.common.b.a.f18332a) - sg.bigo.ads.common.utils.e.a(sg.bigo.ads.common.b.a.f18332a, 55));
        this.f19179f.loadUrl(str);
    }

    final boolean b() {
        int i2 = this.f19176c;
        return i2 == 3 || i2 == 4;
    }
}
