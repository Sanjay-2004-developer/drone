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
import com.ironsource.sdk.constants.C7199b;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.same.report.C7700p;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.p312c.C7353e;
import com.mbridge.msdk.p312c.C7354f;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultLoadControl;
import java.util.HashMap;

/* compiled from: WebViewSpider.java */
/* renamed from: com.mbridge.msdk.click.l */
/* loaded from: classes3.dex */
public class C7374l {

    /* renamed from: a */
    public static long f19248a = 0;

    /* renamed from: d */
    private static final String f19249d = "l";

    /* renamed from: b */
    boolean f19250b;

    /* renamed from: c */
    boolean f19251c;

    /* renamed from: e */
    private int f19252e;

    /* renamed from: f */
    private int f19253f;

    /* renamed from: h */
    private C7353e f19255h;

    /* renamed from: i */
    private a f19256i;

    /* renamed from: j */
    private String f19257j;

    /* renamed from: k */
    private String f19258k;

    /* renamed from: l */
    private WebView f19259l;

    /* renamed from: m */
    private boolean f19260m;

    /* renamed from: n */
    private String f19261n;

    /* renamed from: o */
    private int f19262o;

    /* renamed from: q */
    private boolean f19264q;

    /* renamed from: p */
    private boolean f19263p = false;

    /* renamed from: r */
    private final Runnable f19265r = new Runnable() { // from class: com.mbridge.msdk.click.l.4
        @Override // java.lang.Runnable
        public final void run() {
            C7374l.this.f19263p = true;
            C7374l.this.f19262o = 1;
            C7374l.m24608m(C7374l.this);
        }
    };

    /* renamed from: s */
    private final Runnable f19266s = new Runnable() { // from class: com.mbridge.msdk.click.l.5
        @Override // java.lang.Runnable
        public final void run() {
            C7374l.this.f19263p = true;
            C7374l.this.f19262o = 2;
            C7374l.m24608m(C7374l.this);
        }
    };

    /* renamed from: g */
    private Handler f19254g = new Handler(Looper.getMainLooper());

    /* compiled from: WebViewSpider.java */
    /* renamed from: com.mbridge.msdk.click.l$a */
    interface a {
        /* renamed from: a */
        void mo24575a(int i2, String str, String str2, String str3);

        /* renamed from: a */
        void mo24576a(String str, boolean z, String str2);

        /* renamed from: a */
        boolean mo24577a(String str);

        /* renamed from: b */
        boolean mo24578b(String str);

        /* renamed from: c */
        boolean mo24579c(String str);
    }

    public C7374l() {
        this.f19252e = DefaultLoadControl.DEFAULT_MIN_BUFFER_MS;
        this.f19253f = PathInterpolatorCompat.MAX_NUM_POINTS;
        C7353e m24393b = C7354f.m24384a().m24393b(C7535b.m25216d().m25239h());
        this.f19255h = m24393b;
        if (m24393b == null) {
            this.f19255h = C7354f.m24384a().m24392b();
        }
        this.f19260m = this.f19255h.m24262V();
        this.f19252e = (int) this.f19255h.m24285aa();
        this.f19253f = (int) this.f19255h.m24285aa();
    }

    /* renamed from: a */
    public final void m24610a(String str, String str2, Context context, String str3, String str4, a aVar) {
        if (aVar == null) {
            throw new NullPointerException("OverrideUrlLoadingListener can not be null");
        }
        this.f19258k = str4;
        this.f19257j = str3;
        this.f19256i = aVar;
        m24590a(str, str2, context);
    }

    /* renamed from: a */
    public final void m24609a(String str, String str2, Context context, String str3, a aVar) {
        if (aVar == null) {
            throw new NullPointerException("OverrideUrlLoadingListener can not be null");
        }
        this.f19257j = str3;
        this.f19256i = aVar;
        m24590a(str, str2, context);
    }

    /* renamed from: a */
    private void m24590a(final String str, final String str2, final Context context) {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            m24591a(str, str2, context, this.f19257j);
        } else {
            this.f19254g.post(new Runnable() { // from class: com.mbridge.msdk.click.l.1
                @Override // java.lang.Runnable
                public final void run() {
                    C7374l c7374l = C7374l.this;
                    c7374l.m24591a(str, str2, context, c7374l.f19257j);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m24591a(String str, String str2, Context context, String str3) {
        try {
            m24588a(context, str, str2);
            if (!TextUtils.isEmpty(this.f19258k)) {
                this.f19259l.getSettings().setDefaultTextEncodingName(C7199b.f17716L);
                this.f19253f = 2000;
                this.f19252e = 2000;
                C7712aa.m26195b(f19249d, this.f19258k);
                this.f19259l.loadDataWithBaseURL(str3, this.f19258k, "*/*", C7199b.f17716L, str3);
                return;
            }
            if (this.f19260m) {
                HashMap hashMap = new HashMap();
                if (this.f19259l.getUrl() != null) {
                    hashMap.put(HttpHeaders.REFERER, this.f19259l.getUrl());
                }
                this.f19259l.loadUrl(str3, hashMap);
                return;
            }
            this.f19259l.loadUrl(str3);
        } catch (Throwable th) {
            try {
                a aVar = this.f19256i;
                if (aVar != null) {
                    aVar.mo24575a(0, this.f19257j, th.getMessage(), this.f19261n);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    private void m24588a(final Context context, final String str, final String str2) {
        WebView webView = new WebView(context);
        this.f19259l = webView;
        webView.getSettings().setJavaScriptEnabled(true);
        this.f19259l.getSettings().setCacheMode(2);
        this.f19259l.getSettings().setLoadsImagesAutomatically(false);
        this.f19259l.setWebViewClient(new WebViewClient() { // from class: com.mbridge.msdk.click.l.2
            @Override // android.webkit.WebViewClient
            public final void onPageStarted(WebView webView2, String str3, Bitmap bitmap) {
                try {
                    webView2.loadUrl("javascript:window.navigator.vibrate([]);");
                    if (C7374l.this.f19264q) {
                        C7374l.this.f19262o = 0;
                        C7374l.m24597c(C7374l.this);
                        return;
                    }
                    C7374l.this.f19251c = false;
                    if (webView2.getTag() == null) {
                        webView2.setTag("has_first_started");
                    } else {
                        C7374l.this.f19250b = true;
                    }
                    synchronized (C7374l.f19249d) {
                        C7374l.this.f19257j = str3;
                        if (C7374l.this.f19256i != null && C7374l.this.f19256i.mo24577a(str3)) {
                            C7374l.this.f19264q = true;
                            C7374l.m24597c(C7374l.this);
                        } else {
                            C7374l.m24600e(C7374l.this);
                        }
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }

            @Override // android.webkit.WebViewClient
            public final boolean shouldOverrideUrlLoading(WebView webView2, String str3) {
                synchronized (C7374l.f19249d) {
                    C7374l.this.f19251c = true;
                    C7374l.this.m24599d();
                    if (C7374l.this.f19264q) {
                        C7374l.this.m24596c();
                        C7374l.m24597c(C7374l.this);
                        return true;
                    }
                    C7374l.this.f19257j = str3;
                    if (C7374l.this.f19256i == null || !C7374l.this.f19256i.mo24578b(str3)) {
                        if (!C7374l.this.f19260m) {
                            C7374l.this.f19259l.loadUrl(str3);
                        } else {
                            HashMap hashMap = new HashMap();
                            if (C7374l.this.f19259l.getUrl() != null) {
                                hashMap.put(HttpHeaders.REFERER, C7374l.this.f19259l.getUrl());
                            }
                            C7374l.this.f19259l.loadUrl(str3, hashMap);
                        }
                        return true;
                    }
                    C7374l.this.f19264q = true;
                    C7374l.this.m24596c();
                    C7374l.m24597c(C7374l.this);
                    return true;
                }
            }

            @Override // android.webkit.WebViewClient
            public final void onReceivedError(WebView webView2, int i2, String str3, String str4) {
                synchronized (C7374l.f19249d) {
                    C7374l.this.f19264q = true;
                    C7374l.this.m24593b();
                    C7374l.m24597c(C7374l.this);
                }
                if (C7374l.this.f19256i != null) {
                    C7374l.this.f19256i.mo24575a(i2, webView2.getUrl(), str3, C7374l.this.f19261n);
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
                    new C7700p(context).m26118a(str, str2, webView2.getUrl());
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
        this.f19259l.setWebChromeClient(new WebChromeClient() { // from class: com.mbridge.msdk.click.l.3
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
                        if (!C7374l.this.f19264q && !C7374l.this.f19251c) {
                            C7374l.m24607l(C7374l.this);
                        }
                        if (C7374l.this.f19256i != null) {
                            C7374l.this.f19256i.mo24579c(webView2.getUrl());
                        }
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m24593b() {
        m24599d();
        m24596c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m24596c() {
        this.f19254g.removeCallbacks(this.f19266s);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m24599d() {
        this.f19254g.removeCallbacks(this.f19265r);
    }

    /* renamed from: c */
    static /* synthetic */ void m24597c(C7374l c7374l) {
        synchronized (f19249d) {
            try {
                c7374l.m24593b();
                a aVar = c7374l.f19256i;
                if (aVar != null) {
                    aVar.mo24576a(c7374l.f19257j, c7374l.f19263p, c7374l.f19261n);
                }
            } catch (Exception e2) {
                C7712aa.m26198d(f19249d, e2.getMessage());
            } catch (Throwable th) {
                C7712aa.m26198d(f19249d, th.getMessage());
            }
        }
    }

    /* renamed from: e */
    static /* synthetic */ void m24600e(C7374l c7374l) {
        c7374l.m24596c();
        c7374l.f19254g.postDelayed(c7374l.f19266s, c7374l.f19252e);
    }

    /* renamed from: l */
    static /* synthetic */ void m24607l(C7374l c7374l) {
        c7374l.m24599d();
        c7374l.f19254g.postDelayed(c7374l.f19265r, c7374l.f19253f);
    }

    /* renamed from: m */
    static /* synthetic */ void m24608m(C7374l c7374l) {
        synchronized (f19249d) {
            try {
                try {
                    c7374l.m24593b();
                    c7374l.f19259l.destroy();
                    a aVar = c7374l.f19256i;
                    if (aVar != null) {
                        aVar.mo24576a(c7374l.f19257j, c7374l.f19263p, c7374l.f19261n);
                    }
                } finally {
                }
            } catch (Exception e2) {
                C7712aa.m26198d(f19249d, e2.getMessage());
            }
        }
    }
}
