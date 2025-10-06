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
import com.adcolony.sdk.C0666e0;
import com.ironsource.sdk.constants.C7198a;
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

/* renamed from: com.adcolony.sdk.b1 */
/* loaded from: classes.dex */
public class C0658b1 extends WebView {

    /* renamed from: u */
    public static final g f294u = new g(null);

    /* renamed from: a */
    private final int f295a;

    /* renamed from: b */
    private final C0675h0 f296b;

    /* renamed from: c */
    private int f297c;

    /* renamed from: d */
    private String f298d;

    /* renamed from: e */
    private String f299e;

    /* renamed from: f */
    private String f300f;

    /* renamed from: g */
    private String f301g;

    /* renamed from: h */
    private String f302h;

    /* renamed from: i */
    private String f303i;

    /* renamed from: j */
    private C0670f1 f304j;

    /* renamed from: k */
    private boolean f305k;

    /* renamed from: l */
    private C0659c f306l;

    /* renamed from: m */
    private int f307m;

    /* renamed from: n */
    private int f308n;

    /* renamed from: o */
    private int f309o;

    /* renamed from: p */
    private int f310p;

    /* renamed from: q */
    private int f311q;

    /* renamed from: r */
    private int f312r;

    /* renamed from: s */
    private int f313s;

    /* renamed from: t */
    private int f314t;

    /* renamed from: com.adcolony.sdk.b1$a */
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
                com.adcolony.sdk.b1 r2 = com.adcolony.sdk.C0658b1.this
                com.adcolony.sdk.h0 r3 = r2.getMessage()
                if (r3 != 0) goto L6d
                goto L71
            L6d:
                com.adcolony.sdk.f1 r0 = r3.m537a()
            L71:
                if (r0 != 0) goto L78
                com.adcolony.sdk.f1 r0 = new com.adcolony.sdk.f1
                r0.<init>()
            L78:
                java.lang.String r3 = "Unable to communicate with AdColony. Please ensure that you have added an exception for our Javascript interface in your ProGuard configuration and that you do not have a faulty proxy enabled on your device."
                r2.mo251a(r0, r3)
            L7d:
                if (r5 != 0) goto Lbd
                if (r1 != 0) goto L83
                if (r6 == 0) goto Lbd
            L83:
                com.adcolony.sdk.b1 r0 = com.adcolony.sdk.C0658b1.this
                com.adcolony.sdk.AdColonyInterstitial r0 = r0.getInterstitial()
                if (r0 != 0) goto L8c
                goto L92
            L8c:
                java.lang.String r0 = r0.m107a()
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
                com.adcolony.sdk.e0$a r9 = r1.m427a(r9)
                if (r6 == 0) goto Lb8
                com.adcolony.sdk.e0 r0 = com.adcolony.sdk.C0666e0.f464i
                goto Lba
            Lb8:
                com.adcolony.sdk.e0 r0 = com.adcolony.sdk.C0666e0.f462g
            Lba:
                r9.m428a(r0)
            Lbd:
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.adcolony.sdk.C0658b1.a.onConsoleMessage(android.webkit.ConsoleMessage):boolean");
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

    /* renamed from: com.adcolony.sdk.b1$b */
    protected class b extends WebViewClient {
        public b() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            Unit unit;
            C0670f1 m323b = C0660c0.m323b();
            C0660c0.m327b(m323b, "id", C0658b1.this.f297c);
            C0660c0.m320a(m323b, "url", str);
            C0659c parentContainer = C0658b1.this.getParentContainer();
            if (parentContainer == null) {
                unit = null;
            } else {
                C0660c0.m320a(m323b, "ad_session_id", C0658b1.this.getAdSessionId());
                C0660c0.m327b(m323b, "container_id", parentContainer.m281c());
                new C0675h0("WebView.on_load", parentContainer.m300k(), m323b).m541c();
                unit = Unit.INSTANCE;
            }
            if (unit == null) {
                new C0675h0("WebView.on_load", C0658b1.this.getWebViewModuleId(), m323b).m541c();
            }
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i2, String str, String str2) {
            C0658b1.this.m239a(i2, str, str2);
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
            String str2 = C0658b1.this.f299e;
            Charset charset = C0674h.f508a;
            if (str2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
            return new WebResourceResponse("text/javascript", charset.name(), new ByteArrayInputStream(str2.getBytes(charset)));
        }
    }

    /* renamed from: com.adcolony.sdk.b1$c */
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
            String str = C0658b1.this.f299e;
            Charset charset = C0674h.f508a;
            if (str != null) {
                return new WebResourceResponse("text/javascript", charset.name(), new ByteArrayInputStream(str.getBytes(charset)));
            }
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }

        @Override // com.adcolony.sdk.C0658b1.b, android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
            return null;
        }
    }

    /* renamed from: com.adcolony.sdk.b1$d */
    protected class d extends c {
        public d() {
            super();
        }

        @Override // com.adcolony.sdk.C0658b1.b, android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i2, String str, String str2) {
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            Uri url;
            if (webResourceError == null) {
                return;
            }
            C0658b1.this.m239a(webResourceError.getErrorCode(), webResourceError.getDescription().toString(), (webResourceRequest == null || (url = webResourceRequest.getUrl()) == null) ? null : url.toString());
        }
    }

    /* renamed from: com.adcolony.sdk.b1$e */
    protected class e extends d {
        public e(C0658b1 c0658b1) {
            super();
        }
    }

    /* renamed from: com.adcolony.sdk.b1$f */
    protected class f extends e {
        public f() {
            super(C0658b1.this);
        }

        @Override // android.webkit.WebViewClient
        public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            if (renderProcessGoneDetail != null && renderProcessGoneDetail.didCrash()) {
                C0658b1.this.mo251a(C0660c0.m323b(), "An error occurred while rendering the ad. Ad closing.");
            }
            return true;
        }
    }

    /* renamed from: com.adcolony.sdk.b1$g */
    public static final class g {
        private g() {
        }

        public /* synthetic */ g(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        /* renamed from: a */
        public final C0658b1 m260a(Context context, C0675h0 c0675h0, int i2, C0659c c0659c) {
            int m563e = C0653a.m159b().m667r().m563e();
            C0670f1 m537a = c0675h0.m537a();
            C0658b1 c0683l0 = C0660c0.m326b(m537a, "use_mraid_module") ? new C0683l0(context, m563e, c0675h0, C0653a.m159b().m667r().m563e()) : C0660c0.m326b(m537a, "enable_messages") ? new C0661c1(context, m563e, c0675h0) : new C0658b1(context, m563e, c0675h0);
            c0683l0.mo249a(c0675h0, i2, c0659c);
            c0683l0.mo256i();
            return c0683l0;
        }
    }

    /* renamed from: com.adcolony.sdk.b1$h */
    public static final class h implements InterfaceC0679j0 {

        /* renamed from: com.adcolony.sdk.b1$h$a */
        static final class a extends Lambda implements Function0<Unit> {

            /* renamed from: a */
            final /* synthetic */ C0658b1 f321a;

            /* renamed from: b */
            final /* synthetic */ C0675h0 f322b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(C0658b1 c0658b1, C0675h0 c0675h0) {
                super(0);
                this.f321a = c0658b1;
                this.f322b = c0675h0;
            }

            /* renamed from: a */
            public final void m261a() {
                this.f321a.m250a(C0660c0.m337h(this.f322b.m537a(), "custom_js"));
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                m261a();
                return Unit.INSTANCE;
            }
        }

        h() {
        }

        @Override // com.adcolony.sdk.InterfaceC0679j0
        /* renamed from: a */
        public void mo174a(C0675h0 c0675h0) {
            C0658b1.this.m243a(c0675h0, new a(C0658b1.this, c0675h0));
        }
    }

    /* renamed from: com.adcolony.sdk.b1$i */
    public static final class i implements InterfaceC0679j0 {

        /* renamed from: com.adcolony.sdk.b1$i$a */
        static final class a extends Lambda implements Function0<Unit> {

            /* renamed from: a */
            final /* synthetic */ C0658b1 f324a;

            /* renamed from: b */
            final /* synthetic */ C0675h0 f325b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(C0658b1 c0658b1, C0675h0 c0675h0) {
                super(0);
                this.f324a = c0658b1;
                this.f325b = c0675h0;
            }

            /* renamed from: a */
            public final void m262a() {
                this.f324a.setVisible(this.f325b);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                m262a();
                return Unit.INSTANCE;
            }
        }

        i() {
        }

        @Override // com.adcolony.sdk.InterfaceC0679j0
        /* renamed from: a */
        public void mo174a(C0675h0 c0675h0) {
            C0658b1.this.m243a(c0675h0, new a(C0658b1.this, c0675h0));
        }
    }

    /* renamed from: com.adcolony.sdk.b1$j */
    public static final class j implements InterfaceC0679j0 {

        /* renamed from: com.adcolony.sdk.b1$j$a */
        static final class a extends Lambda implements Function0<Unit> {

            /* renamed from: a */
            final /* synthetic */ C0658b1 f327a;

            /* renamed from: b */
            final /* synthetic */ C0675h0 f328b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(C0658b1 c0658b1, C0675h0 c0675h0) {
                super(0);
                this.f327a = c0658b1;
                this.f328b = c0675h0;
            }

            /* renamed from: a */
            public final void m263a() {
                this.f327a.setBounds(this.f328b);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                m263a();
                return Unit.INSTANCE;
            }
        }

        j() {
        }

        @Override // com.adcolony.sdk.InterfaceC0679j0
        /* renamed from: a */
        public void mo174a(C0675h0 c0675h0) {
            C0658b1.this.m243a(c0675h0, new a(C0658b1.this, c0675h0));
        }
    }

    /* renamed from: com.adcolony.sdk.b1$k */
    public static final class k implements InterfaceC0679j0 {

        /* renamed from: com.adcolony.sdk.b1$k$a */
        static final class a extends Lambda implements Function0<Unit> {

            /* renamed from: a */
            final /* synthetic */ C0658b1 f330a;

            /* renamed from: b */
            final /* synthetic */ C0675h0 f331b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(C0658b1 c0658b1, C0675h0 c0675h0) {
                super(0);
                this.f330a = c0658b1;
                this.f331b = c0675h0;
            }

            /* renamed from: a */
            public final void m264a() {
                this.f330a.setTransparent(C0660c0.m326b(this.f331b.m537a(), C7198a.h.f17577T));
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                m264a();
                return Unit.INSTANCE;
            }
        }

        k() {
        }

        @Override // com.adcolony.sdk.InterfaceC0679j0
        /* renamed from: a */
        public void mo174a(C0675h0 c0675h0) {
            C0658b1.this.m243a(c0675h0, new a(C0658b1.this, c0675h0));
        }
    }

    /* renamed from: com.adcolony.sdk.b1$l */
    static final class l implements Runnable {

        /* renamed from: a */
        private final /* synthetic */ Function0 f332a;

        l(Function0 function0) {
            this.f332a = function0;
        }

        @Override // java.lang.Runnable
        public final /* synthetic */ void run() {
            this.f332a.invoke();
        }
    }

    /* renamed from: com.adcolony.sdk.b1$m */
    static final class m implements Runnable {

        /* renamed from: com.adcolony.sdk.b1$m$a */
        public static final class a extends WebViewClient {

            /* renamed from: a */
            final /* synthetic */ C0658b1 f334a;

            a(C0658b1 c0658b1) {
                this.f334a = c0658b1;
            }

            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str) {
                this.f334a.destroy();
            }
        }

        m() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            C0658b1.this.setWebChromeClient(null);
            C0658b1.this.setWebViewClient(new a(C0658b1.this));
            C0658b1.this.clearCache(true);
            C0658b1.this.removeAllViews();
            C0658b1.this.loadUrl("about:blank");
        }
    }

    protected C0658b1(Context context, int i2, C0675h0 c0675h0) {
        super(context);
        this.f295a = i2;
        this.f296b = c0675h0;
        this.f298d = "";
        this.f299e = "";
        this.f300f = "";
        this.f301g = "";
        this.f302h = "";
        this.f303i = "";
        this.f304j = C0660c0.m323b();
    }

    @JvmStatic
    /* renamed from: a */
    public static final C0658b1 m237a(Context context, C0675h0 c0675h0, int i2, C0659c c0659c) {
        return f294u.m260a(context, c0675h0, i2, c0659c);
    }

    /* renamed from: d */
    private final void m246d() {
        ArrayList<String> m298j;
        ArrayList<InterfaceC0679j0> m296i;
        C0659c c0659c = this.f306l;
        if (c0659c != null && (m296i = c0659c.m296i()) != null) {
            m296i.add(C0653a.m153a("WebView.execute_js", (InterfaceC0679j0) new h(), true));
            m296i.add(C0653a.m153a("WebView.set_visible", (InterfaceC0679j0) new i(), true));
            m296i.add(C0653a.m153a("WebView.set_bounds", (InterfaceC0679j0) new j(), true));
            m296i.add(C0653a.m153a("WebView.set_transparent", (InterfaceC0679j0) new k(), true));
        }
        C0659c c0659c2 = this.f306l;
        if (c0659c2 == null || (m298j = c0659c2.m298j()) == null) {
            return;
        }
        m298j.add("WebView.execute_js");
        m298j.add("WebView.set_visible");
        m298j.add("WebView.set_bounds");
        m298j.add("WebView.set_transparent");
    }

    /* renamed from: g */
    private final WebViewClient m247g() {
        int i2 = Build.VERSION.SDK_INT;
        return i2 >= 26 ? getWebViewClientApi26() : i2 >= 24 ? getWebViewClientApi24() : i2 >= 23 ? getWebViewClientApi23() : getWebViewClientApi21();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setTransparent(boolean z) {
        setBackgroundColor(z ? 0 : -1);
    }

    /* renamed from: e */
    protected /* synthetic */ void mo253e() {
        m246d();
        setVisibility(4);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.f309o, this.f310p);
        layoutParams.setMargins(getCurrentX(), getCurrentY(), 0, 0);
        layoutParams.gravity = 0;
        C0659c c0659c = this.f306l;
        if (c0659c == null) {
            return;
        }
        c0659c.addView(this, layoutParams);
    }

    /* renamed from: f */
    public final void m254f() {
        C0653a.m159b().m647c().m399a(this, this.f302h, this.f306l);
    }

    protected final /* synthetic */ String getAdSessionId() {
        return this.f302h;
    }

    protected final /* synthetic */ AdColonyAdView getAdView() {
        return C0653a.m159b().m647c().m409d().get(this.f302h);
    }

    protected final /* synthetic */ String getBaseUrl() {
        return this.f301g;
    }

    public final int getCurrentHeight() {
        return this.f310p;
    }

    public final int getCurrentWidth() {
        return this.f309o;
    }

    public final int getCurrentX() {
        return this.f307m;
    }

    public final int getCurrentY() {
        return this.f308n;
    }

    protected final /* synthetic */ boolean getDestroyed() {
        return this.f305k;
    }

    protected final /* synthetic */ C0670f1 getInfo() {
        return this.f304j;
    }

    public final int getInitialHeight() {
        return this.f314t;
    }

    public final int getInitialWidth() {
        return this.f313s;
    }

    public final int getInitialX() {
        return this.f311q;
    }

    public final int getInitialY() {
        return this.f312r;
    }

    protected final /* synthetic */ AdColonyInterstitial getInterstitial() {
        return C0653a.m159b().m647c().m412f().get(this.f302h);
    }

    protected final /* synthetic */ String getMUrl() {
        return this.f300f;
    }

    protected final /* synthetic */ C0675h0 getMessage() {
        return this.f296b;
    }

    protected final /* synthetic */ String getMraidFilepath() {
        return this.f303i;
    }

    protected final /* synthetic */ C0659c getParentContainer() {
        return this.f306l;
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
        return this.f295a;
    }

    /* renamed from: h */
    protected final /* synthetic */ String m255h() {
        AdColonyInterstitial interstitial = getInterstitial();
        if (interstitial != null) {
            String str = ((Object) interstitial.m107a()) + " : " + interstitial.getZoneID();
            if (str != null) {
                return str;
            }
        }
        return "unknown";
    }

    /* renamed from: i */
    protected /* synthetic */ void mo256i() {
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
        setWebViewClient(m247g());
        mo257j();
        if (!(this instanceof C0678j)) {
            mo253e();
        }
        if (this.f298d.length() > 0) {
            m250a(this.f298d);
        }
    }

    /* renamed from: j */
    protected /* synthetic */ void mo257j() {
        if (!StringsKt.startsWith$default(this.f300f, "http", false, 2, (Object) null) && !StringsKt.startsWith$default(this.f300f, C7198a.h.f17585b, false, 2, (Object) null)) {
            loadDataWithBaseURL(this.f301g, this.f300f, "text/html", null, null);
            return;
        }
        if (StringsKt.contains$default((CharSequence) this.f300f, (CharSequence) ".html", false, 2, (Object) null) || !StringsKt.startsWith$default(this.f300f, C7198a.h.f17585b, false, 2, (Object) null)) {
            loadUrl(this.f300f);
            return;
        }
        loadDataWithBaseURL(this.f300f, "<html><script src=\"" + this.f300f + "\"></script></html>", "text/html", null, null);
    }

    /* renamed from: k */
    protected /* synthetic */ void mo258k() {
        if (this.f303i.length() > 0) {
            try {
                this.f299e = C0653a.m159b().m665p().m988a(this.f303i, false).toString();
                this.f299e = new Regex("bridge.os_name\\s*=\\s*\"\"\\s*;").replaceFirst(this.f299e, "bridge.os_name = \"\";\nvar ADC_DEVICE_INFO = " + this.f304j + ";\n");
            } catch (IOException e2) {
                m244a(e2);
            } catch (IllegalArgumentException e3) {
                m244a(e3);
            } catch (IndexOutOfBoundsException e4) {
                m244a(e4);
            }
        }
    }

    /* renamed from: l */
    public final void m259l() {
        if (this.f305k) {
            return;
        }
        this.f305k = true;
        C0711z0.m1071b(new m());
    }

    @Override // android.webkit.WebView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent != null && motionEvent.getAction() == 1) {
            AdColonyAdView adView = getAdView();
            if (adView != null && !adView.m76c()) {
                C0670f1 m323b = C0660c0.m323b();
                C0660c0.m320a(m323b, "ad_session_id", getAdSessionId());
                new C0675h0("WebView.on_first_click", 1, m323b).m541c();
                adView.setUserInteraction(true);
            }
            AdColonyInterstitial interstitial = getInterstitial();
            if (interstitial != null) {
                interstitial.m118b(true);
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    protected final /* synthetic */ void setAdSessionId(String str) {
        this.f302h = str;
    }

    protected final /* synthetic */ void setBaseUrl(String str) {
        this.f301g = str;
    }

    protected /* synthetic */ void setBounds(C0675h0 c0675h0) {
        C0670f1 m537a = c0675h0.m537a();
        this.f307m = C0660c0.m333d(m537a, "x");
        this.f308n = C0660c0.m333d(m537a, "y");
        this.f309o = C0660c0.m333d(m537a, "width");
        this.f310p = C0660c0.m333d(m537a, "height");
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

    protected final /* synthetic */ void setInfo(C0670f1 c0670f1) {
        this.f304j = c0670f1;
    }

    protected final /* synthetic */ void setMUrl(String str) {
        this.f300f = str;
    }

    protected final /* synthetic */ void setMraidFilepath(String str) {
        this.f303i = str;
    }

    protected /* synthetic */ void setVisible(C0675h0 c0675h0) {
        setVisibility(C0660c0.m326b(c0675h0.m537a(), "visible") ? 0 : 4);
    }

    /* renamed from: b */
    public final void m252b(C0675h0 c0675h0, int i2, C0659c c0659c) {
        mo249a(c0675h0, i2, c0659c);
        mo253e();
    }

    /* renamed from: a */
    protected /* synthetic */ void mo249a(C0675h0 c0675h0, int i2, C0659c c0659c) {
        this.f297c = i2;
        this.f306l = c0659c;
        C0670f1 m537a = c0675h0.m537a();
        String m338i = C0660c0.m338i(m537a, "url");
        if (m338i == null) {
            m338i = C0660c0.m337h(m537a, "data");
        }
        this.f300f = m338i;
        this.f301g = C0660c0.m337h(m537a, "base_url");
        this.f298d = C0660c0.m337h(m537a, "custom_js");
        this.f302h = C0660c0.m337h(m537a, "ad_session_id");
        this.f304j = C0660c0.m335f(m537a, "info");
        this.f303i = C0660c0.m337h(m537a, "mraid_filepath");
        this.f309o = C0660c0.m333d(m537a, "width");
        this.f310p = C0660c0.m333d(m537a, "height");
        this.f307m = C0660c0.m333d(m537a, "x");
        int m333d = C0660c0.m333d(m537a, "y");
        this.f308n = m333d;
        this.f313s = this.f309o;
        this.f314t = this.f310p;
        this.f311q = this.f307m;
        this.f312r = m333d;
        mo258k();
        m254f();
    }

    /* renamed from: a */
    protected final /* synthetic */ void m250a(String str) {
        if (this.f305k) {
            new C0666e0.a().m427a("Ignoring call to execute_js as WebView has been destroyed.").m428a(C0666e0.f458c);
            return;
        }
        try {
            evaluateJavascript(str, null);
        } catch (IllegalStateException unused) {
            new C0666e0.a().m427a("Device reporting incorrect OS version, evaluateJavascript ").m427a("is not available. Disabling AdColony.").m428a(C0666e0.f463h);
            AdColony.disable();
        }
    }

    /* renamed from: a */
    protected /* synthetic */ boolean mo251a(C0670f1 c0670f1, String str) {
        Context m152a = C0653a.m152a();
        ActivityC0656b activityC0656b = m152a instanceof ActivityC0656b ? (ActivityC0656b) m152a : null;
        if (activityC0656b == null) {
            return false;
        }
        C0653a.m159b().m647c().m398a(activityC0656b, c0670f1, str);
        return true;
    }

    /* renamed from: a */
    private final void m244a(Exception exc) {
        new C0666e0.a().m427a(exc.getClass().toString()).m427a(" during metadata injection w/ metadata = ").m427a(C0660c0.m337h(this.f304j, "metadata")).m428a(C0666e0.f464i);
        C0659c c0659c = this.f306l;
        if (c0659c == null) {
            return;
        }
        C0670f1 m323b = C0660c0.m323b();
        C0660c0.m320a(m323b, "id", getAdSessionId());
        new C0675h0("AdSession.on_error", c0659c.m300k(), m323b).m541c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m239a(int i2, String str, String str2) {
        C0659c c0659c = this.f306l;
        if (c0659c != null) {
            C0670f1 m323b = C0660c0.m323b();
            C0660c0.m327b(m323b, "id", this.f297c);
            C0660c0.m320a(m323b, "ad_session_id", getAdSessionId());
            C0660c0.m327b(m323b, "container_id", c0659c.m281c());
            C0660c0.m327b(m323b, "code", i2);
            C0660c0.m320a(m323b, "error", str);
            C0660c0.m320a(m323b, "url", str2);
            new C0675h0("WebView.on_error", c0659c.m300k(), m323b).m541c();
        }
        C0666e0.a m427a = new C0666e0.a().m427a("onReceivedError: ");
        if (str == null) {
            str = "WebViewErrorMessage: null description";
        }
        m427a.m427a(str).m428a(C0666e0.f464i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m243a(C0675h0 c0675h0, Function0<Unit> function0) {
        C0670f1 m537a = c0675h0.m537a();
        if (C0660c0.m333d(m537a, "id") == this.f297c) {
            int m333d = C0660c0.m333d(m537a, "container_id");
            C0659c c0659c = this.f306l;
            if (c0659c != null && m333d == c0659c.m281c()) {
                String m337h = C0660c0.m337h(m537a, "ad_session_id");
                C0659c c0659c2 = this.f306l;
                if (Intrinsics.areEqual(m337h, c0659c2 == null ? null : c0659c2.m272a())) {
                    C0711z0.m1071b(new l(function0));
                }
            }
        }
    }

    /* renamed from: a */
    public final void m248a(C0675h0 c0675h0) {
        setBounds(c0675h0);
    }
}
