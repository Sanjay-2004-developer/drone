package sg.bigo.ads.controller.p488g;

import android.content.Context;
import android.os.SystemClock;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import sg.bigo.ads.api.core.InterfaceC9007c;
import sg.bigo.ads.common.p456b.C9025a;
import sg.bigo.ads.common.p470k.C9080a;
import sg.bigo.ads.common.utils.C9120e;
import sg.bigo.ads.core.p509h.AbstractC9305d;
import sg.bigo.ads.core.p509h.C9304c;
import sg.bigo.ads.core.p509h.C9306e;
import sg.bigo.ads.p445a.C8924a;
import sg.bigo.ads.p445a.C8930c;

/* renamed from: sg.bigo.ads.controller.g.a */
/* loaded from: classes4.dex */
public final class C9201a {

    /* renamed from: a */
    final InterfaceC9007c f27038a;

    /* renamed from: b */
    public final InterfaceC9007c.b f27039b;

    /* renamed from: c */
    public final int f27040c;

    /* renamed from: d */
    boolean f27041d = false;

    /* renamed from: e */
    String f27042e = "";

    /* renamed from: f */
    C9306e f27043f;

    /* renamed from: g */
    long f27044g;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: sg.bigo.ads.controller.g.a$a */
    public interface a {
        /* renamed from: a */
        void mo30938a(String str);

        /* renamed from: a */
        void mo30939a(String str, long j2, boolean z, int i2);
    }

    public C9201a(InterfaceC9007c interfaceC9007c) {
        this.f27038a = interfaceC9007c;
        InterfaceC9007c.b mo30080K = interfaceC9007c.mo30080K();
        this.f27039b = mo30080K;
        this.f27040c = mo30080K.mo30136e();
    }

    /* renamed from: a */
    static /* synthetic */ void m30934a(C9201a c9201a, final String str, int i2, final a aVar) {
        if (i2 == 0) {
            c9201a.m30936a(str, aVar);
            return;
        }
        if (i2 != 2) {
            C9080a.m30532a(0, "Preload", "PreloadLand: error open type.");
            return;
        }
        c9201a.f27044g = SystemClock.elapsedRealtime();
        Context context = C9025a.f26104a;
        C8924a.a aVar2 = new C8924a.a();
        aVar2.f25161a = str;
        C8924a m29443a = aVar2.m29443a();
        C8930c.m29471a(context, m29443a.f25154a, new C8924a.b() { // from class: sg.bigo.ads.controller.g.a.1
            @Override // sg.bigo.ads.p445a.C8924a.b
            /* renamed from: a */
            public final void mo29451a(Context context2, String str2, final int i3, String str3) {
                C9080a.m30531a(0, 3, "Preload", "Preload by chrome tabs failed, using webView.");
                C9201a.this.m30936a(str2, new a() { // from class: sg.bigo.ads.controller.g.a.1.1
                    @Override // sg.bigo.ads.controller.p488g.C9201a.a
                    /* renamed from: a */
                    public final void mo30938a(String str4) {
                        if (aVar != null) {
                            aVar.mo30938a(str4);
                        }
                    }

                    @Override // sg.bigo.ads.controller.p488g.C9201a.a
                    /* renamed from: a */
                    public final void mo30939a(String str4, long j2, boolean z, int i4) {
                        if (aVar != null) {
                            aVar.mo30939a(str4, j2, z, C9204d.m30957a(i3));
                        }
                    }
                });
            }

            @Override // sg.bigo.ads.p445a.C8924a.b
            /* renamed from: a */
            public final void mo29452a(String str2, String str3, String str4) {
                a aVar3 = aVar;
                if (aVar3 != null) {
                    aVar3.mo30939a(str, SystemClock.elapsedRealtime() - C9201a.this.f27044g, true, 2);
                }
            }
        });
    }

    /* renamed from: a */
    public final void m30935a() {
        C9080a.m30531a(0, 3, "Preload", "recycleLandWebView isPreloadWebViewReady=" + this.f27041d);
        C9306e c9306e = this.f27043f;
        if (c9306e != null) {
            c9306e.destroy();
            this.f27043f = null;
        }
    }

    /* renamed from: a */
    final void m30936a(final String str, final a aVar) {
        this.f27044g = SystemClock.elapsedRealtime();
        aVar.mo30938a(str);
        C9306e m31353a = C9306e.m31353a(C9025a.f26104a);
        this.f27043f = m31353a;
        if (m31353a == null) {
            return;
        }
        m31353a.setWebChromeClient(new C9304c());
        this.f27043f.setWebViewClient(new AbstractC9305d() { // from class: sg.bigo.ads.controller.g.a.2
            @Override // sg.bigo.ads.core.p509h.AbstractC9305d
            /* renamed from: a */
            public final void mo29866a(RenderProcessGoneDetail renderProcessGoneDetail) {
                C9201a.this.f27043f = null;
                aVar.mo30939a(str, SystemClock.elapsedRealtime() - C9201a.this.f27044g, false, 0);
            }

            @Override // sg.bigo.ads.core.p509h.AbstractC9305d, android.webkit.WebViewClient
            public final void onPageFinished(WebView webView, String str2) {
                super.onPageFinished(webView, str2);
                C9080a.m30531a(0, 3, "Preload", "onPageFinished: url=" + webView.getUrl());
                aVar.mo30939a(str2, SystemClock.elapsedRealtime() - C9201a.this.f27044g, true, 0);
            }

            @Override // android.webkit.WebViewClient
            public final void onReceivedError(WebView webView, int i2, String str2, String str3) {
                super.onReceivedError(webView, i2, str2, str3);
                C9080a.m30535b("Preload", "onReceivedError: " + i2 + " " + str2);
                aVar.mo30939a(str, SystemClock.elapsedRealtime() - C9201a.this.f27044g, false, 0);
            }

            @Override // sg.bigo.ads.core.p509h.AbstractC9305d, android.webkit.WebViewClient
            public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                super.onReceivedError(webView, webResourceRequest, webResourceError);
                if (webResourceRequest.isForMainFrame()) {
                    onReceivedError(webView, webResourceError.getErrorCode(), webResourceError.getDescription().toString(), webResourceRequest.getUrl().toString());
                }
            }

            @Override // sg.bigo.ads.core.p509h.AbstractC9305d, android.webkit.WebViewClient
            public final void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
                if (webResourceRequest.isForMainFrame()) {
                    onReceivedError(webView, webResourceResponse.getStatusCode(), webResourceResponse.getReasonPhrase(), webResourceRequest.getUrl().toString());
                }
            }
        });
        this.f27043f.setLeft(0);
        this.f27043f.setTop(0);
        this.f27043f.setRight(C9120e.m30724b(C9025a.f26104a));
        this.f27043f.setBottom(C9120e.m30725c(C9025a.f26104a) - C9120e.m30723a(C9025a.f26104a, 55));
        this.f27043f.loadUrl(str);
    }

    /* renamed from: b */
    final boolean m30937b() {
        int i2 = this.f27040c;
        return i2 == 3 || i2 == 4;
    }
}
