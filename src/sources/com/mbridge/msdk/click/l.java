package com.mbridge.msdk.click;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.SslErrorHandler;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.vectordrawable.graphics.drawable.PathInterpolatorCompat;
import com.google.common.net.HttpHeaders;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.same.report.p;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultLoadControl;
import java.util.HashMap;

/* compiled from: WebViewSpider.java */
/* loaded from: classes3.dex */
public class l {

    /* renamed from: a, reason: collision with root package name */
    public static long f12491a = 0;

    /* renamed from: d, reason: collision with root package name */
    private static final String f12492d = "l";

    /* renamed from: b, reason: collision with root package name */
    boolean f12493b;

    /* renamed from: c, reason: collision with root package name */
    boolean f12494c;

    /* renamed from: e, reason: collision with root package name */
    private int f12495e;

    /* renamed from: f, reason: collision with root package name */
    private int f12496f;

    /* renamed from: h, reason: collision with root package name */
    private com.mbridge.msdk.c.e f12498h;

    /* renamed from: i, reason: collision with root package name */
    private a f12499i;

    /* renamed from: j, reason: collision with root package name */
    private String f12500j;

    /* renamed from: k, reason: collision with root package name */
    private String f12501k;

    /* renamed from: l, reason: collision with root package name */
    private WebView f12502l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f12503m;

    /* renamed from: n, reason: collision with root package name */
    private String f12504n;

    /* renamed from: o, reason: collision with root package name */
    private int f12505o;

    /* renamed from: q, reason: collision with root package name */
    private boolean f12507q;

    /* renamed from: p, reason: collision with root package name */
    private boolean f12506p = false;

    /* renamed from: r, reason: collision with root package name */
    private final Runnable f12508r = new Runnable() { // from class: com.mbridge.msdk.click.l.4
        @Override // java.lang.Runnable
        public final void run() {
            l.this.f12506p = true;
            l.this.f12505o = 1;
            l.m(l.this);
        }
    };

    /* renamed from: s, reason: collision with root package name */
    private final Runnable f12509s = new Runnable() { // from class: com.mbridge.msdk.click.l.5
        @Override // java.lang.Runnable
        public final void run() {
            l.this.f12506p = true;
            l.this.f12505o = 2;
            l.m(l.this);
        }
    };

    /* renamed from: g, reason: collision with root package name */
    private Handler f12497g = new Handler(Looper.getMainLooper());

    /* compiled from: WebViewSpider.java */
    interface a {
        void a(int i2, String str, String str2, String str3);

        void a(String str, boolean z, String str2);

        boolean a(String str);

        boolean b(String str);

        boolean c(String str);
    }

    public l() {
        this.f12495e = DefaultLoadControl.DEFAULT_MIN_BUFFER_MS;
        this.f12496f = PathInterpolatorCompat.MAX_NUM_POINTS;
        com.mbridge.msdk.c.e b2 = com.mbridge.msdk.c.f.a().b(com.mbridge.msdk.foundation.controller.b.d().h());
        this.f12498h = b2;
        if (b2 == null) {
            this.f12498h = com.mbridge.msdk.c.f.a().b();
        }
        this.f12503m = this.f12498h.V();
        this.f12495e = (int) this.f12498h.aa();
        this.f12496f = (int) this.f12498h.aa();
    }

    public final void a(String str, String str2, Context context, String str3, String str4, a aVar) {
        if (aVar == null) {
            throw new NullPointerException("OverrideUrlLoadingListener can not be null");
        }
        this.f12501k = str4;
        this.f12500j = str3;
        this.f12499i = aVar;
        a(str, str2, context);
    }

    public final void a(String str, String str2, Context context, String str3, a aVar) {
        if (aVar == null) {
            throw new NullPointerException("OverrideUrlLoadingListener can not be null");
        }
        this.f12500j = str3;
        this.f12499i = aVar;
        a(str, str2, context);
    }

    private void a(final String str, final String str2, final Context context) {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            a(str, str2, context, this.f12500j);
        } else {
            this.f12497g.post(new Runnable() { // from class: com.mbridge.msdk.click.l.1
                @Override // java.lang.Runnable
                public final void run() {
                    l lVar = l.this;
                    lVar.a(str, str2, context, lVar.f12500j);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, String str2, Context context, String str3) {
        try {
            a(context, str, str2);
            if (!TextUtils.isEmpty(this.f12501k)) {
                this.f12502l.getSettings().setDefaultTextEncodingName(com.ironsource.sdk.constants.b.L);
                this.f12496f = 2000;
                this.f12495e = 2000;
                aa.b(f12492d, this.f12501k);
                this.f12502l.loadDataWithBaseURL(str3, this.f12501k, "*/*", com.ironsource.sdk.constants.b.L, str3);
                return;
            }
            if (this.f12503m) {
                HashMap hashMap = new HashMap();
                if (this.f12502l.getUrl() != null) {
                    hashMap.put(HttpHeaders.REFERER, this.f12502l.getUrl());
                }
                this.f12502l.loadUrl(str3, hashMap);
                return;
            }
            this.f12502l.loadUrl(str3);
        } catch (Throwable th) {
            try {
                a aVar = this.f12499i;
                if (aVar != null) {
                    aVar.a(0, this.f12500j, th.getMessage(), this.f12504n);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    private void a(final Context context, final String str, final String str2) {
        WebView webView = new WebView(context);
        this.f12502l = webView;
        webView.getSettings().setJavaScriptEnabled(true);
        this.f12502l.getSettings().setCacheMode(2);
        this.f12502l.getSettings().setLoadsImagesAutomatically(false);
        this.f12502l.setWebViewClient(new WebViewClient() { // from class: com.mbridge.msdk.click.l.2
            @Override // android.webkit.WebViewClient
            public final void onPageStarted(WebView webView2, String str3, Bitmap bitmap) {
                try {
                    webView2.loadUrl("javascript:window.navigator.vibrate([]);");
                    if (l.this.f12507q) {
                        l.this.f12505o = 0;
                        l.c(l.this);
                        return;
                    }
                    l.this.f12494c = false;
                    if (webView2.getTag() == null) {
                        webView2.setTag("has_first_started");
                    } else {
                        l.this.f12493b = true;
                    }
                    synchronized (l.f12492d) {
                        l.this.f12500j = str3;
                        if (l.this.f12499i != null && l.this.f12499i.a(str3)) {
                            l.this.f12507q = true;
                            l.c(l.this);
                        } else {
                            l.e(l.this);
                        }
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }

            @Override // android.webkit.WebViewClient
            public final boolean shouldOverrideUrlLoading(WebView webView2, String str3) {
                synchronized (l.f12492d) {
                    l.this.f12494c = true;
                    l.this.d();
                    if (l.this.f12507q) {
                        l.this.c();
                        l.c(l.this);
                        return true;
                    }
                    l.this.f12500j = str3;
                    if (l.this.f12499i == null || !l.this.f12499i.b(str3)) {
                        if (!l.this.f12503m) {
                            l.this.f12502l.loadUrl(str3);
                        } else {
                            HashMap hashMap = new HashMap();
                            if (l.this.f12502l.getUrl() != null) {
                                hashMap.put(HttpHeaders.REFERER, l.this.f12502l.getUrl());
                            }
                            l.this.f12502l.loadUrl(str3, hashMap);
                        }
                        return true;
                    }
                    l.this.f12507q = true;
                    l.this.c();
                    l.c(l.this);
                    return true;
                }
            }

            @Override // android.webkit.WebViewClient
            public final void onReceivedError(WebView webView2, int i2, String str3, String str4) {
                synchronized (l.f12492d) {
                    l.this.f12507q = true;
                    l.this.b();
                    l.c(l.this);
                }
                if (l.this.f12499i != null) {
                    l.this.f12499i.a(i2, webView2.getUrl(), str3, l.this.f12504n);
                }
            }

            @Override // android.webkit.WebViewClient
            public final void onReceivedSslError(WebView webView2, SslErrorHandler sslErrorHandler, SslError sslError) {
                try {
                    if (MBridgeConstans.IS_SP_CBT_CF && sslErrorHandler != null) {
                        sslErrorHandler.cancel();
                    }
                    if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str)) {
                        return;
                    }
                    new p(context).a(str, str2, webView2.getUrl());
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }

            @Override // android.webkit.WebViewClient
            public final void onPageFinished(WebView webView2, String str3) {
                super.onPageFinished(webView2, str3);
                try {
                    webView2.loadUrl("javascript:window.navigator.vibrate([]);");
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        });
        this.f12502l.setWebChromeClient(new WebChromeClient() { // from class: com.mbridge.msdk.click.l.3
            @Override // android.webkit.WebChromeClient
            public final boolean onJsAlert(WebView webView2, String str3, String str4, JsResult jsResult) {
                return true;
            }

            @Override // android.webkit.WebChromeClient
            public final boolean onJsConfirm(WebView webView2, String str3, String str4, JsResult jsResult) {
                return true;
            }

            @Override // android.webkit.WebChromeClient
            public final boolean onJsPrompt(WebView webView2, String str3, String str4, String str5, JsPromptResult jsPromptResult) {
                return true;
            }

            @Override // android.webkit.WebChromeClient
            public final void onProgressChanged(WebView webView2, int i2) {
                if (i2 == 100) {
                    try {
                        webView2.loadUrl("javascript:window.navigator.vibrate([]);");
                        if (!l.this.f12507q && !l.this.f12494c) {
                            l.l(l.this);
                        }
                        if (l.this.f12499i != null) {
                            l.this.f12499i.c(webView2.getUrl());
                        }
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        d();
        c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        this.f12497g.removeCallbacks(this.f12509s);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        this.f12497g.removeCallbacks(this.f12508r);
    }

    static /* synthetic */ void c(l lVar) {
        synchronized (f12492d) {
            try {
                lVar.b();
                a aVar = lVar.f12499i;
                if (aVar != null) {
                    aVar.a(lVar.f12500j, lVar.f12506p, lVar.f12504n);
                }
            } catch (Exception e2) {
                aa.d(f12492d, e2.getMessage());
            } catch (Throwable th) {
                aa.d(f12492d, th.getMessage());
            }
        }
    }

    static /* synthetic */ void e(l lVar) {
        lVar.c();
        lVar.f12497g.postDelayed(lVar.f12509s, lVar.f12495e);
    }

    static /* synthetic */ void l(l lVar) {
        lVar.d();
        lVar.f12497g.postDelayed(lVar.f12508r, lVar.f12496f);
    }

    static /* synthetic */ void m(l lVar) {
        synchronized (f12492d) {
            try {
                try {
                    lVar.b();
                    lVar.f12502l.destroy();
                    a aVar = lVar.f12499i;
                    if (aVar != null) {
                        aVar.a(lVar.f12500j, lVar.f12506p, lVar.f12504n);
                    }
                } finally {
                }
            } catch (Exception e2) {
                aa.d(f12492d, e2.getMessage());
            }
        }
    }
}
