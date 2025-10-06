package com.adcolony.sdk;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.webkit.JsResult;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import com.adcolony.sdk.e0;
import com.ironsource.sdk.constants.a;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* loaded from: classes.dex */
public class b1 extends WebView {
    public static final g u = new g(null);

    /* renamed from: a, reason: collision with root package name */
    private final int f217a;

    /* renamed from: b, reason: collision with root package name */
    private final h0 f218b;

    /* renamed from: c, reason: collision with root package name */
    private int f219c;

    /* renamed from: d, reason: collision with root package name */
    private String f220d;

    /* renamed from: e, reason: collision with root package name */
    private String f221e;

    /* renamed from: f, reason: collision with root package name */
    private String f222f;

    /* renamed from: g, reason: collision with root package name */
    private String f223g;

    /* renamed from: h, reason: collision with root package name */
    private String f224h;

    /* renamed from: i, reason: collision with root package name */
    private String f225i;

    /* renamed from: j, reason: collision with root package name */
    private f1 f226j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f227k;

    /* renamed from: l, reason: collision with root package name */
    private com.adcolony.sdk.c f228l;

    /* renamed from: m, reason: collision with root package name */
    private int f229m;

    /* renamed from: n, reason: collision with root package name */
    private int f230n;

    /* renamed from: o, reason: collision with root package name */
    private int f231o;

    /* renamed from: p, reason: collision with root package name */
    private int f232p;

    /* renamed from: q, reason: collision with root package name */
    private int f233q;

    /* renamed from: r, reason: collision with root package name */
    private int f234r;

    /* renamed from: s, reason: collision with root package name */
    private int f235s;
    private int t;

    private final class a extends WebChromeClient {
        public a() {
        }

        /* JADX WARN: Code restructure failed: missing block: B:33:0x0062, code lost:
        
            if (r3 != false) goto L48;
         */
        /* JADX WARN: Removed duplicated region for block: B:20:0x003c  */
        /* JADX WARN: Removed duplicated region for block: B:23:0x0043  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x0056  */
        /* JADX WARN: Removed duplicated region for block: B:35:0x007f A[ADDED_TO_REGION] */
        /* JADX WARN: Removed duplicated region for block: B:43:0x00b5  */
        /* JADX WARN: Removed duplicated region for block: B:45:0x00b8  */
        /* JADX WARN: Removed duplicated region for block: B:51:0x006d  */
        /* JADX WARN: Removed duplicated region for block: B:53:0x0073  */
        /* JADX WARN: Removed duplicated region for block: B:56:0x0045  */
        /* JADX WARN: Removed duplicated region for block: B:57:0x003e  */
        @Override // android.webkit.WebChromeClient
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public boolean onConsoleMessage(android.webkit.ConsoleMessage r9) {
            /*
                r8 = this;
                r0 = 0
                if (r9 != 0) goto L5
                r1 = r0
                goto L9
            L5:
                android.webkit.ConsoleMessage$MessageLevel r1 = r9.messageLevel()
            L9:
                if (r9 != 0) goto Ld
                r9 = r0
                goto L11
            Ld:
                java.lang.String r9 = r9.message()
            L11:
                r2 = 2
                r3 = 0
                r4 = 1
                if (r9 != 0) goto L17
                goto L21
            L17:
                java.lang.String r5 = "Viewport target-densitydpi is not supported."
                boolean r5 = kotlin.text.StringsKt.contains$default(r9, r5, r3, r2, r0)
                if (r5 != r4) goto L21
                r5 = 1
                goto L22
            L21:
                r5 = 0
            L22:
                if (r5 != 0) goto L37
                if (r9 != 0) goto L27
                goto L31
            L27:
                java.lang.String r5 = "Viewport argument key \"shrink-to-fit\" not recognized and ignored"
                boolean r5 = kotlin.text.StringsKt.contains$default(r9, r5, r3, r2, r0)
                if (r5 != r4) goto L31
                r5 = 1
                goto L32
            L31:
                r5 = 0
            L32:
                if (r5 == 0) goto L35
                goto L37
            L35:
                r5 = 0
                goto L38
            L37:
                r5 = 1
            L38:
                android.webkit.ConsoleMessage$MessageLevel r6 = android.webkit.ConsoleMessage.MessageLevel.ERROR
                if (r1 != r6) goto L3e
                r6 = 1
                goto L3f
            L3e:
                r6 = 0
            L3f:
                android.webkit.ConsoleMessage$MessageLevel r7 = android.webkit.ConsoleMessage.MessageLevel.WARNING
                if (r1 != r7) goto L45
                r1 = 1
                goto L46
            L45:
                r1 = 0
            L46:
                if (r9 != 0) goto L49
                goto L53
            L49:
                java.lang.String r7 = "ADC3_update is not defined"
                boolean r7 = kotlin.text.StringsKt.contains$default(r9, r7, r3, r2, r0)
                if (r7 != r4) goto L53
                r7 = 1
                goto L54
            L53:
                r7 = 0
            L54:
                if (r7 != 0) goto L64
                if (r9 != 0) goto L59
                goto L62
            L59:
                java.lang.String r7 = "NativeLayer.dispatch_messages is not a function"
                boolean r2 = kotlin.text.StringsKt.contains$default(r9, r7, r3, r2, r0)
                if (r2 != r4) goto L62
                r3 = 1
            L62:
                if (r3 == 0) goto L7d
            L64:
                com.adcolony.sdk.b1 r2 = com.adcolony.sdk.b1.this
                com.adcolony.sdk.h0 r3 = r2.getMessage()
                if (r3 != 0) goto L6d
                goto L71
            L6d:
                com.adcolony.sdk.f1 r0 = r3.a()
            L71:
                if (r0 != 0) goto L78
                com.adcolony.sdk.f1 r0 = new com.adcolony.sdk.f1
                r0.<init>()
            L78:
                java.lang.String r3 = "Unable to communicate with AdColony. Please ensure that you have added an exception for our Javascript interface in your ProGuard configuration and that you do not have a faulty proxy enabled on your device."
                r2.a(r0, r3)
            L7d:
                if (r5 != 0) goto Lbd
                if (r1 != 0) goto L83
                if (r6 == 0) goto Lbd
            L83:
                com.adcolony.sdk.b1 r0 = com.adcolony.sdk.b1.this
                com.adcolony.sdk.AdColonyInterstitial r0 = r0.getInterstitial()
                if (r0 != 0) goto L8c
                goto L92
            L8c:
                java.lang.String r0 = r0.a()
                if (r0 != 0) goto L94
            L92:
                java.lang.String r0 = "unknown"
            L94:
                com.adcolony.sdk.e0$a r1 = new com.adcolony.sdk.e0$a
                r1.<init>()
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                java.lang.String r3 = "onConsoleMessage: "
                r2.<init>(r3)
                r2.append(r9)
                java.lang.String r9 = " with ad id: "
                r2.append(r9)
                r2.append(r0)
                java.lang.String r9 = r2.toString()
                com.adcolony.sdk.e0$a r9 = r1.a(r9)
                if (r6 == 0) goto Lb8
                com.adcolony.sdk.e0 r0 = com.adcolony.sdk.e0.f366i
                goto Lba
            Lb8:
                com.adcolony.sdk.e0 r0 = com.adcolony.sdk.e0.f364g
            Lba:
                r9.a(r0)
            Lbd:
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.adcolony.sdk.b1.a.onConsoleMessage(android.webkit.ConsoleMessage):boolean");
        }

        @Override // android.webkit.WebChromeClient
        public boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
            if (jsResult == null) {
                return true;
            }
            jsResult.confirm();
            return true;
        }
    }

    protected class b extends WebViewClient {
        public b() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            Unit unit;
            f1 b2 = c0.b();
            c0.b(b2, "id", b1.this.f219c);
            c0.a(b2, "url", str);
            com.adcolony.sdk.c parentContainer = b1.this.getParentContainer();
            if (parentContainer == null) {
                unit = null;
            } else {
                c0.a(b2, "ad_session_id", b1.this.getAdSessionId());
                c0.b(b2, "container_id", parentContainer.c());
                new h0("WebView.on_load", parentContainer.k(), b2).c();
                unit = Unit.INSTANCE;
            }
            if (unit == null) {
                new h0("WebView.on_load", b1.this.getWebViewModuleId(), b2).c();
            }
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i2, String str, String str2) {
            b1.this.a(i2, str, str2);
        }

        @Override // android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
            boolean z = false;
            if (str != null && StringsKt.endsWith$default(str, "mraid.js", false, 2, (Object) null)) {
                z = true;
            }
            if (!z) {
                return null;
            }
            String str2 = b1.this.f221e;
            Charset charset = com.adcolony.sdk.h.f410a;
            if (str2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
            return new WebResourceResponse("text/javascript", charset.name(), new ByteArrayInputStream(str2.getBytes(charset)));
        }
    }

    protected class c extends b {
        public c() {
            super();
        }

        @Override // android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
            Uri url;
            String uri;
            boolean z = false;
            if (webResourceRequest != null && (url = webResourceRequest.getUrl()) != null && (uri = url.toString()) != null && StringsKt.endsWith$default(uri, "mraid.js", false, 2, (Object) null)) {
                z = true;
            }
            if (!z) {
                return null;
            }
            String str = b1.this.f221e;
            Charset charset = com.adcolony.sdk.h.f410a;
            if (str != null) {
                return new WebResourceResponse("text/javascript", charset.name(), new ByteArrayInputStream(str.getBytes(charset)));
            }
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }

        @Override // com.adcolony.sdk.b1.b, android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
            return null;
        }
    }

    protected class d extends c {
        public d() {
            super();
        }

        @Override // com.adcolony.sdk.b1.b, android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i2, String str, String str2) {
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            Uri url;
            if (webResourceError == null) {
                return;
            }
            b1.this.a(webResourceError.getErrorCode(), webResourceError.getDescription().toString(), (webResourceRequest == null || (url = webResourceRequest.getUrl()) == null) ? null : url.toString());
        }
    }

    protected class e extends d {
        public e(b1 b1Var) {
            super();
        }
    }

    protected class f extends e {
        public f() {
            super(b1.this);
        }

        @Override // android.webkit.WebViewClient
        public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            if (renderProcessGoneDetail != null && renderProcessGoneDetail.didCrash()) {
                b1.this.a(c0.b(), "An error occurred while rendering the ad. Ad closing.");
            }
            return true;
        }
    }

    public static final class g {
        private g() {
        }

        public /* synthetic */ g(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final b1 a(Context context, h0 h0Var, int i2, com.adcolony.sdk.c cVar) {
            int e2 = com.adcolony.sdk.a.b().r().e();
            f1 a2 = h0Var.a();
            b1 l0Var = c0.b(a2, "use_mraid_module") ? new l0(context, e2, h0Var, com.adcolony.sdk.a.b().r().e()) : c0.b(a2, "enable_messages") ? new c1(context, e2, h0Var) : new b1(context, e2, h0Var);
            l0Var.a(h0Var, i2, cVar);
            l0Var.i();
            return l0Var;
        }
    }

    public static final class h implements j0 {

        static final class a extends Lambda implements Function0<Unit> {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ b1 f242a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ h0 f243b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(b1 b1Var, h0 h0Var) {
                super(0);
                this.f242a = b1Var;
                this.f243b = h0Var;
            }

            public final void a() {
                this.f242a.a(c0.h(this.f243b.a(), "custom_js"));
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                a();
                return Unit.INSTANCE;
            }
        }

        h() {
        }

        @Override // com.adcolony.sdk.j0
        public void a(h0 h0Var) {
            b1.this.a(h0Var, new a(b1.this, h0Var));
        }
    }

    public static final class i implements j0 {

        static final class a extends Lambda implements Function0<Unit> {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ b1 f245a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ h0 f246b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(b1 b1Var, h0 h0Var) {
                super(0);
                this.f245a = b1Var;
                this.f246b = h0Var;
            }

            public final void a() {
                this.f245a.setVisible(this.f246b);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                a();
                return Unit.INSTANCE;
            }
        }

        i() {
        }

        @Override // com.adcolony.sdk.j0
        public void a(h0 h0Var) {
            b1.this.a(h0Var, new a(b1.this, h0Var));
        }
    }

    public static final class j implements j0 {

        static final class a extends Lambda implements Function0<Unit> {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ b1 f248a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ h0 f249b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(b1 b1Var, h0 h0Var) {
                super(0);
                this.f248a = b1Var;
                this.f249b = h0Var;
            }

            public final void a() {
                this.f248a.setBounds(this.f249b);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                a();
                return Unit.INSTANCE;
            }
        }

        j() {
        }

        @Override // com.adcolony.sdk.j0
        public void a(h0 h0Var) {
            b1.this.a(h0Var, new a(b1.this, h0Var));
        }
    }

    public static final class k implements j0 {

        static final class a extends Lambda implements Function0<Unit> {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ b1 f251a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ h0 f252b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(b1 b1Var, h0 h0Var) {
                super(0);
                this.f251a = b1Var;
                this.f252b = h0Var;
            }

            public final void a() {
                this.f251a.setTransparent(c0.b(this.f252b.a(), a.h.T));
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                a();
                return Unit.INSTANCE;
            }
        }

        k() {
        }

        @Override // com.adcolony.sdk.j0
        public void a(h0 h0Var) {
            b1.this.a(h0Var, new a(b1.this, h0Var));
        }
    }

    static final class l implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        private final /* synthetic */ Function0 f253a;

        l(Function0 function0) {
            this.f253a = function0;
        }

        @Override // java.lang.Runnable
        public final /* synthetic */ void run() {
            this.f253a.invoke();
        }
    }

    static final class m implements Runnable {

        public static final class a extends WebViewClient {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ b1 f255a;

            a(b1 b1Var) {
                this.f255a = b1Var;
            }

            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str) {
                this.f255a.destroy();
            }
        }

        m() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            b1.this.setWebChromeClient(null);
            b1.this.setWebViewClient(new a(b1.this));
            b1.this.clearCache(true);
            b1.this.removeAllViews();
            b1.this.loadUrl("about:blank");
        }
    }

    protected b1(Context context, int i2, h0 h0Var) {
        super(context);
        this.f217a = i2;
        this.f218b = h0Var;
        this.f220d = "";
        this.f221e = "";
        this.f222f = "";
        this.f223g = "";
        this.f224h = "";
        this.f225i = "";
        this.f226j = c0.b();
    }

    @JvmStatic
    public static final b1 a(Context context, h0 h0Var, int i2, com.adcolony.sdk.c cVar) {
        return u.a(context, h0Var, i2, cVar);
    }

    private final void d() {
        ArrayList<String> j2;
        ArrayList<j0> i2;
        com.adcolony.sdk.c cVar = this.f228l;
        if (cVar != null && (i2 = cVar.i()) != null) {
            i2.add(com.adcolony.sdk.a.a("WebView.execute_js", (j0) new h(), true));
            i2.add(com.adcolony.sdk.a.a("WebView.set_visible", (j0) new i(), true));
            i2.add(com.adcolony.sdk.a.a("WebView.set_bounds", (j0) new j(), true));
            i2.add(com.adcolony.sdk.a.a("WebView.set_transparent", (j0) new k(), true));
        }
        com.adcolony.sdk.c cVar2 = this.f228l;
        if (cVar2 == null || (j2 = cVar2.j()) == null) {
            return;
        }
        j2.add("WebView.execute_js");
        j2.add("WebView.set_visible");
        j2.add("WebView.set_bounds");
        j2.add("WebView.set_transparent");
    }

    private final WebViewClient g() {
        int i2 = Build.VERSION.SDK_INT;
        return i2 >= 26 ? getWebViewClientApi26() : i2 >= 24 ? getWebViewClientApi24() : i2 >= 23 ? getWebViewClientApi23() : getWebViewClientApi21();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setTransparent(boolean z) {
        setBackgroundColor(z ? 0 : -1);
    }

    protected /* synthetic */ void e() {
        d();
        setVisibility(4);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.f231o, this.f232p);
        layoutParams.setMargins(getCurrentX(), getCurrentY(), 0, 0);
        layoutParams.gravity = 0;
        com.adcolony.sdk.c cVar = this.f228l;
        if (cVar == null) {
            return;
        }
        cVar.addView(this, layoutParams);
    }

    public final void f() {
        com.adcolony.sdk.a.b().c().a(this, this.f224h, this.f228l);
    }

    protected final /* synthetic */ String getAdSessionId() {
        return this.f224h;
    }

    protected final /* synthetic */ AdColonyAdView getAdView() {
        return com.adcolony.sdk.a.b().c().d().get(this.f224h);
    }

    protected final /* synthetic */ String getBaseUrl() {
        return this.f223g;
    }

    public final int getCurrentHeight() {
        return this.f232p;
    }

    public final int getCurrentWidth() {
        return this.f231o;
    }

    public final int getCurrentX() {
        return this.f229m;
    }

    public final int getCurrentY() {
        return this.f230n;
    }

    protected final /* synthetic */ boolean getDestroyed() {
        return this.f227k;
    }

    protected final /* synthetic */ f1 getInfo() {
        return this.f226j;
    }

    public final int getInitialHeight() {
        return this.t;
    }

    public final int getInitialWidth() {
        return this.f235s;
    }

    public final int getInitialX() {
        return this.f233q;
    }

    public final int getInitialY() {
        return this.f234r;
    }

    protected final /* synthetic */ AdColonyInterstitial getInterstitial() {
        return com.adcolony.sdk.a.b().c().f().get(this.f224h);
    }

    protected final /* synthetic */ String getMUrl() {
        return this.f222f;
    }

    protected final /* synthetic */ h0 getMessage() {
        return this.f218b;
    }

    protected final /* synthetic */ String getMraidFilepath() {
        return this.f225i;
    }

    protected final /* synthetic */ com.adcolony.sdk.c getParentContainer() {
        return this.f228l;
    }

    protected /* synthetic */ WebViewClient getWebViewClientApi21() {
        return new c();
    }

    protected /* synthetic */ WebViewClient getWebViewClientApi23() {
        return new d();
    }

    protected /* synthetic */ WebViewClient getWebViewClientApi24() {
        return new e(this);
    }

    protected /* synthetic */ WebViewClient getWebViewClientApi26() {
        return new f();
    }

    protected /* synthetic */ WebViewClient getWebViewClientDefault() {
        return new b();
    }

    public final int getWebViewModuleId() {
        return this.f217a;
    }

    protected final /* synthetic */ String h() {
        AdColonyInterstitial interstitial = getInterstitial();
        if (interstitial != null) {
            String str = ((Object) interstitial.a()) + " : " + interstitial.getZoneID();
            if (str != null) {
                return str;
            }
        }
        return "unknown";
    }

    protected /* synthetic */ void i() {
        setFocusable(true);
        setHorizontalScrollBarEnabled(false);
        setVerticalScrollBarEnabled(false);
        WebView.setWebContentsDebuggingEnabled(false);
        setWebChromeClient(new a());
        WebSettings settings = getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setBuiltInZoomControls(true);
        settings.setDisplayZoomControls(false);
        settings.setUseWideViewPort(true);
        settings.setGeolocationEnabled(true);
        settings.setMediaPlaybackRequiresUserGesture(false);
        settings.setAllowFileAccessFromFileURLs(true);
        settings.setAllowUniversalAccessFromFileURLs(true);
        settings.setAllowFileAccess(true);
        setWebViewClient(g());
        j();
        if (!(this instanceof com.adcolony.sdk.j)) {
            e();
        }
        if (this.f220d.length() > 0) {
            a(this.f220d);
        }
    }

    protected /* synthetic */ void j() {
        if (!StringsKt.startsWith$default(this.f222f, "http", false, 2, (Object) null) && !StringsKt.startsWith$default(this.f222f, a.h.f11154b, false, 2, (Object) null)) {
            loadDataWithBaseURL(this.f223g, this.f222f, "text/html", null, null);
            return;
        }
        if (StringsKt.contains$default((CharSequence) this.f222f, (CharSequence) ".html", false, 2, (Object) null) || !StringsKt.startsWith$default(this.f222f, a.h.f11154b, false, 2, (Object) null)) {
            loadUrl(this.f222f);
            return;
        }
        loadDataWithBaseURL(this.f222f, "<html><script src=\"" + this.f222f + "\"></script></html>", "text/html", null, null);
    }

    protected /* synthetic */ void k() {
        if (this.f225i.length() > 0) {
            try {
                this.f221e = com.adcolony.sdk.a.b().p().a(this.f225i, false).toString();
                this.f221e = new Regex("bridge.os_name\\s*=\\s*\"\"\\s*;").replaceFirst(this.f221e, "bridge.os_name = \"\";\nvar ADC_DEVICE_INFO = " + this.f226j + ";\n");
            } catch (IOException e2) {
                a(e2);
            } catch (IllegalArgumentException e3) {
                a(e3);
            } catch (IndexOutOfBoundsException e4) {
                a(e4);
            }
        }
    }

    public final void l() {
        if (this.f227k) {
            return;
        }
        this.f227k = true;
        z0.b(new m());
    }

    @Override // android.webkit.WebView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent != null && motionEvent.getAction() == 1) {
            AdColonyAdView adView = getAdView();
            if (adView != null && !adView.c()) {
                f1 b2 = c0.b();
                c0.a(b2, "ad_session_id", getAdSessionId());
                new h0("WebView.on_first_click", 1, b2).c();
                adView.setUserInteraction(true);
            }
            AdColonyInterstitial interstitial = getInterstitial();
            if (interstitial != null) {
                interstitial.b(true);
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    protected final /* synthetic */ void setAdSessionId(String str) {
        this.f224h = str;
    }

    protected final /* synthetic */ void setBaseUrl(String str) {
        this.f223g = str;
    }

    protected /* synthetic */ void setBounds(h0 h0Var) {
        f1 a2 = h0Var.a();
        this.f229m = c0.d(a2, "x");
        this.f230n = c0.d(a2, "y");
        this.f231o = c0.d(a2, "width");
        this.f232p = c0.d(a2, "height");
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        }
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        layoutParams2.setMargins(getCurrentX(), getCurrentY(), 0, 0);
        layoutParams2.width = getCurrentWidth();
        layoutParams2.height = getCurrentHeight();
        Unit unit = Unit.INSTANCE;
        setLayoutParams(layoutParams2);
    }

    protected final /* synthetic */ void setInfo(f1 f1Var) {
        this.f226j = f1Var;
    }

    protected final /* synthetic */ void setMUrl(String str) {
        this.f222f = str;
    }

    protected final /* synthetic */ void setMraidFilepath(String str) {
        this.f225i = str;
    }

    protected /* synthetic */ void setVisible(h0 h0Var) {
        setVisibility(c0.b(h0Var.a(), "visible") ? 0 : 4);
    }

    public final void b(h0 h0Var, int i2, com.adcolony.sdk.c cVar) {
        a(h0Var, i2, cVar);
        e();
    }

    protected /* synthetic */ void a(h0 h0Var, int i2, com.adcolony.sdk.c cVar) {
        this.f219c = i2;
        this.f228l = cVar;
        f1 a2 = h0Var.a();
        String i3 = c0.i(a2, "url");
        if (i3 == null) {
            i3 = c0.h(a2, "data");
        }
        this.f222f = i3;
        this.f223g = c0.h(a2, "base_url");
        this.f220d = c0.h(a2, "custom_js");
        this.f224h = c0.h(a2, "ad_session_id");
        this.f226j = c0.f(a2, "info");
        this.f225i = c0.h(a2, "mraid_filepath");
        this.f231o = c0.d(a2, "width");
        this.f232p = c0.d(a2, "height");
        this.f229m = c0.d(a2, "x");
        int d2 = c0.d(a2, "y");
        this.f230n = d2;
        this.f235s = this.f231o;
        this.t = this.f232p;
        this.f233q = this.f229m;
        this.f234r = d2;
        k();
        f();
    }

    protected final /* synthetic */ void a(String str) {
        if (this.f227k) {
            new e0.a().a("Ignoring call to execute_js as WebView has been destroyed.").a(e0.f360c);
            return;
        }
        try {
            evaluateJavascript(str, null);
        } catch (IllegalStateException unused) {
            new e0.a().a("Device reporting incorrect OS version, evaluateJavascript ").a("is not available. Disabling AdColony.").a(e0.f365h);
            AdColony.disable();
        }
    }

    protected /* synthetic */ boolean a(f1 f1Var, String str) {
        Context a2 = com.adcolony.sdk.a.a();
        com.adcolony.sdk.b bVar = a2 instanceof com.adcolony.sdk.b ? (com.adcolony.sdk.b) a2 : null;
        if (bVar == null) {
            return false;
        }
        com.adcolony.sdk.a.b().c().a(bVar, f1Var, str);
        return true;
    }

    private final void a(Exception exc) {
        new e0.a().a(exc.getClass().toString()).a(" during metadata injection w/ metadata = ").a(c0.h(this.f226j, "metadata")).a(e0.f366i);
        com.adcolony.sdk.c cVar = this.f228l;
        if (cVar == null) {
            return;
        }
        f1 b2 = c0.b();
        c0.a(b2, "id", getAdSessionId());
        new h0("AdSession.on_error", cVar.k(), b2).c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(int i2, String str, String str2) {
        com.adcolony.sdk.c cVar = this.f228l;
        if (cVar != null) {
            f1 b2 = c0.b();
            c0.b(b2, "id", this.f219c);
            c0.a(b2, "ad_session_id", getAdSessionId());
            c0.b(b2, "container_id", cVar.c());
            c0.b(b2, "code", i2);
            c0.a(b2, "error", str);
            c0.a(b2, "url", str2);
            new h0("WebView.on_error", cVar.k(), b2).c();
        }
        e0.a a2 = new e0.a().a("onReceivedError: ");
        if (str == null) {
            str = "WebViewErrorMessage: null description";
        }
        a2.a(str).a(e0.f366i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(h0 h0Var, Function0<Unit> function0) {
        f1 a2 = h0Var.a();
        if (c0.d(a2, "id") == this.f219c) {
            int d2 = c0.d(a2, "container_id");
            com.adcolony.sdk.c cVar = this.f228l;
            if (cVar != null && d2 == cVar.c()) {
                String h2 = c0.h(a2, "ad_session_id");
                com.adcolony.sdk.c cVar2 = this.f228l;
                if (Intrinsics.areEqual(h2, cVar2 == null ? null : cVar2.a())) {
                    z0.b(new l(function0));
                }
            }
        }
    }

    public final void a(h0 h0Var) {
        setBounds(h0Var);
    }
}
