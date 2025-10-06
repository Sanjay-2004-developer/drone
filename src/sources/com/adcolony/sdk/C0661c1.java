package com.adcolony.sdk;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.webkit.JavascriptInterface;
import android.webkit.WebMessage;
import android.webkit.WebMessagePort;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.adcolony.sdk.C0658b1;
import com.adcolony.sdk.C0666e0;
import com.iab.omid.library.adcolony.ScriptInjector;
import java.io.IOException;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import okhttp3.HttpUrl;

/* renamed from: com.adcolony.sdk.c1 */
/* loaded from: classes.dex */
public class C0661c1 extends C0658b1 implements InterfaceC0681k0 {

    /* renamed from: A */
    private i f375A;

    /* renamed from: B */
    private boolean f376B;

    /* renamed from: C */
    private C0670f1 f377C;

    /* renamed from: D */
    private boolean f378D;

    /* renamed from: E */
    private boolean f379E;

    /* renamed from: v */
    private boolean f380v;

    /* renamed from: w */
    private boolean f381w;

    /* renamed from: x */
    private final Object f382x;

    /* renamed from: y */
    private C0667e1 f383y;

    /* renamed from: z */
    private String f384z;

    /* renamed from: com.adcolony.sdk.c1$a */
    private class a {
        public a() {
        }

        @JavascriptInterface
        public final void dispatch_messages(String str, String str2) {
            if (Intrinsics.areEqual(str2, C0661c1.this.f384z)) {
                C0661c1.this.m352c(str);
            }
        }

        @JavascriptInterface
        public final void enable_reverse_messaging(String str) {
            if (Intrinsics.areEqual(str, C0661c1.this.f384z)) {
                C0661c1.this.f380v = true;
            }
        }

        @JavascriptInterface
        public final String pull_messages(String str) {
            if (!Intrinsics.areEqual(str, C0661c1.this.f384z)) {
                return HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
            }
            String str2 = HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
            Object obj = C0661c1.this.f382x;
            C0661c1 c0661c1 = C0661c1.this;
            synchronized (obj) {
                if (c0661c1.f383y.m433b() > 0) {
                    if (c0661c1.getEnableMessages()) {
                        str2 = c0661c1.f383y.toString();
                    }
                    c0661c1.f383y = C0660c0.m309a();
                }
                Unit unit = Unit.INSTANCE;
            }
            return str2;
        }

        @JavascriptInterface
        public final void push_messages(String str, String str2) {
            if (Intrinsics.areEqual(str2, C0661c1.this.f384z)) {
                C0661c1.this.m352c(str);
            }
        }
    }

    /* renamed from: com.adcolony.sdk.c1$b */
    private final class b extends a {
        public b() {
            super();
        }

        @JavascriptInterface
        public final void enable_event_messaging(String str) {
            if (Intrinsics.areEqual(str, C0661c1.this.f384z)) {
                C0661c1.this.f381w = true;
            }
        }
    }

    /* renamed from: com.adcolony.sdk.c1$c */
    protected class c extends C0658b1.b {
        public c() {
            super();
        }

        @Override // com.adcolony.sdk.C0658b1.b, android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            C0661c1.this.new l().m372a();
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            C0661c1.this.new l().m374b();
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            return C0661c1.this.new l().m373a(str);
        }
    }

    /* renamed from: com.adcolony.sdk.c1$d */
    protected class d extends C0658b1.c {
        public d() {
            super();
        }

        @Override // com.adcolony.sdk.C0658b1.b, android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            C0661c1.this.new l().m372a();
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            C0661c1.this.new l().m374b();
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            return C0661c1.this.new l().m373a(str);
        }
    }

    /* renamed from: com.adcolony.sdk.c1$e */
    protected class e extends C0658b1.d {
        public e() {
            super();
        }

        @Override // com.adcolony.sdk.C0658b1.b, android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            C0661c1.this.new j().m370a(str);
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            C0661c1.this.new l().m374b();
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            return C0661c1.this.new l().m373a(str);
        }
    }

    /* renamed from: com.adcolony.sdk.c1$f */
    protected class f extends C0658b1.e {
        public f() {
            super(C0661c1.this);
        }

        @Override // com.adcolony.sdk.C0658b1.b, android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            C0661c1.this.new j().m370a(str);
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            C0661c1.this.new l().m374b();
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
            return C0661c1.this.new k().m371a(webResourceRequest);
        }
    }

    /* renamed from: com.adcolony.sdk.c1$g */
    protected class g extends C0658b1.f {
        public g() {
            super();
        }

        @Override // com.adcolony.sdk.C0658b1.b, android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            C0661c1.this.new j().m370a(str);
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            C0661c1.this.new l().m374b();
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
            return C0661c1.this.new k().m371a(webResourceRequest);
        }
    }

    /* renamed from: com.adcolony.sdk.c1$h */
    public static final class h {
        private h() {
        }

        public /* synthetic */ h(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* renamed from: com.adcolony.sdk.c1$i */
    private static final class i {

        /* renamed from: a */
        private final WebMessagePort[] f392a;

        public i(WebMessagePort[] webMessagePortArr) {
            this.f392a = webMessagePortArr;
        }

        /* renamed from: a */
        public final WebMessagePort m368a() {
            return (WebMessagePort) ArraysKt.getOrNull(this.f392a, 1);
        }

        /* renamed from: b */
        public final WebMessagePort m369b() {
            return (WebMessagePort) ArraysKt.getOrNull(this.f392a, 0);
        }
    }

    /* renamed from: com.adcolony.sdk.c1$j */
    private final class j {
        public j() {
        }

        /* renamed from: a */
        public final void m370a(String str) {
            C0661c1.this.new l().m372a();
            if (str != null) {
                C0661c1.this.m355d(str);
            } else {
                new C0666e0.a().m427a("ADCWebViewModule: initializeEventMessaging failed due to url = null").m428a(C0666e0.f462g);
            }
        }
    }

    /* renamed from: com.adcolony.sdk.c1$k */
    private final class k {
        public k() {
        }

        /* renamed from: a */
        public final boolean m371a(WebResourceRequest webResourceRequest) {
            if (C0661c1.this.getModuleInitialized()) {
                if (webResourceRequest != null && webResourceRequest.isForMainFrame()) {
                    String clickOverride = C0661c1.this.getClickOverride();
                    Uri parse = clickOverride == null ? null : Uri.parse(clickOverride);
                    if (parse == null) {
                        parse = webResourceRequest.getUrl();
                    }
                    if (parse != null) {
                        C0711z0.m1052a(new Intent("android.intent.action.VIEW", parse));
                        C0670f1 m323b = C0660c0.m323b();
                        C0661c1 c0661c1 = C0661c1.this;
                        C0660c0.m320a(m323b, "url", parse.toString());
                        C0660c0.m320a(m323b, "ad_session_id", c0661c1.getAdSessionId());
                        C0659c parentContainer = C0661c1.this.getParentContainer();
                        new C0675h0("WebView.redirect_detected", parentContainer != null ? parentContainer.m300k() : 0, m323b).m541c();
                        C0707x0 m621A = C0653a.m159b().m621A();
                        C0661c1 c0661c12 = C0661c1.this;
                        m621A.m1005a(c0661c12.getAdSessionId());
                        m621A.m1007c(c0661c12.getAdSessionId());
                    } else {
                        new C0666e0.a().m427a(Intrinsics.stringPlus("shouldOverrideUrlLoading called with null request url, with ad id: ", C0661c1.this.m255h())).m428a(C0666e0.f464i);
                    }
                    return true;
                }
            }
            return false;
        }
    }

    /* renamed from: com.adcolony.sdk.c1$m */
    public static final class m extends WebMessagePort.WebMessageCallback {
        m() {
        }

        @Override // android.webkit.WebMessagePort.WebMessageCallback
        public void onMessage(WebMessagePort webMessagePort, WebMessage webMessage) {
            String data;
            if (webMessage == null || (data = webMessage.getData()) == null) {
                return;
            }
            C0661c1 c0661c1 = C0661c1.this;
            List<String> split = new Regex(":").split(data, 2);
            if (split.size() == 2 && Intrinsics.areEqual(split.get(0), c0661c1.f384z)) {
                c0661c1.m348b(split.get(1));
            }
        }
    }

    /* renamed from: com.adcolony.sdk.c1$n */
    static final class n implements Runnable {
        n() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            C0661c1.this.removeJavascriptInterface("NativeLayer");
        }
    }

    /* renamed from: com.adcolony.sdk.c1$o */
    static final class o implements Runnable {

        /* renamed from: b */
        final /* synthetic */ String f399b;

        o(String str) {
            this.f399b = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (C0661c1.this.getEnableMessages()) {
                C0661c1.this.m250a("NativeLayer.dispatch_messages(ADC3_update(" + this.f399b + "), '" + C0661c1.this.f384z + "');");
            }
        }
    }

    static {
        new h(null);
    }

    public C0661c1(Context context, int i2, C0675h0 c0675h0) {
        super(context, i2, c0675h0);
        this.f382x = new Object();
        this.f383y = C0660c0.m309a();
        this.f384z = "";
        this.f376B = true;
        this.f377C = C0660c0.m323b();
    }

    /* renamed from: e */
    private final void m356e(C0670f1 c0670f1) {
        WebMessagePort webMessagePort;
        if (this.f376B) {
            i iVar = this.f375A;
            if (iVar == null || (webMessagePort = iVar.m369b()) == null) {
                webMessagePort = null;
            } else {
                C0667e1 m309a = C0660c0.m309a();
                m309a.m429a(c0670f1);
                webMessagePort.postMessage(new WebMessage(m309a.toString()));
            }
            if (webMessagePort == null) {
                new C0666e0.a().m427a("Sending message before event messaging is initialized").m428a(C0666e0.f462g);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getClickOverride() {
        AdColonyInterstitial interstitial = getInterstitial();
        String m119c = interstitial == null ? null : interstitial.m119c();
        if (m119c != null) {
            return m119c;
        }
        AdColonyAdView adView = getAdView();
        if (adView == null) {
            return null;
        }
        return adView.getClickOverride();
    }

    /* renamed from: m */
    private final a m357m() {
        return Build.VERSION.SDK_INT >= 23 ? new b() : new a();
    }

    @Override // com.adcolony.sdk.InterfaceC0681k0
    public int getAdcModuleId() {
        return getAdc3ModuleId();
    }

    protected final /* synthetic */ boolean getEnableMessages() {
        return this.f376B;
    }

    protected final /* synthetic */ C0670f1 getIab() {
        return this.f377C;
    }

    @Override // 
    /* renamed from: getModuleId, reason: merged with bridge method [inline-methods] */
    public int getAdc3ModuleId() {
        return getWebViewModuleId();
    }

    protected final /* synthetic */ boolean getModuleInitialized() {
        return this.f378D;
    }

    @Override // com.adcolony.sdk.C0658b1
    protected /* synthetic */ WebViewClient getWebViewClientApi21() {
        return new d();
    }

    @Override // com.adcolony.sdk.C0658b1
    protected /* synthetic */ WebViewClient getWebViewClientApi23() {
        return new e();
    }

    @Override // com.adcolony.sdk.C0658b1
    protected /* synthetic */ WebViewClient getWebViewClientApi24() {
        return new f();
    }

    @Override // com.adcolony.sdk.C0658b1
    protected /* synthetic */ WebViewClient getWebViewClientApi26() {
        return new g();
    }

    @Override // com.adcolony.sdk.C0658b1
    protected /* synthetic */ WebViewClient getWebViewClientDefault() {
        return new c();
    }

    @Override // com.adcolony.sdk.C0658b1
    /* renamed from: i */
    protected /* synthetic */ void mo256i() {
        addJavascriptInterface(m357m(), "NativeLayer");
        C0653a.m159b().m667r().m554a(this);
        super.mo256i();
    }

    /* renamed from: n */
    protected final /* synthetic */ boolean m367n() {
        return this.f379E;
    }

    protected final /* synthetic */ void setEnableMessages(boolean z) {
        this.f376B = z;
    }

    protected final /* synthetic */ void setIab(C0670f1 c0670f1) {
        this.f377C = c0670f1;
    }

    /* renamed from: o */
    private final void m358o() {
        String str;
        str = "";
        synchronized (this.f382x) {
            if (this.f383y.m433b() > 0) {
                str = getEnableMessages() ? this.f383y.toString() : "";
                this.f383y = C0660c0.m309a();
            }
            Unit unit = Unit.INSTANCE;
        }
        C0711z0.m1071b(new o(str));
    }

    /* renamed from: d */
    protected /* synthetic */ String mo366d(C0670f1 c0670f1) {
        return Intrinsics.stringPlus("file:///", mo364c(c0670f1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public final void m355d(String str) {
        if (this.f375A == null) {
            i iVar = new i(createWebMessageChannel());
            WebMessagePort m369b = iVar.m369b();
            if (m369b != null) {
                m369b.setWebMessageCallback(new m());
            }
            postWebMessage(new WebMessage("", new WebMessagePort[]{iVar.m368a()}), Uri.parse(str));
            Unit unit = Unit.INSTANCE;
            this.f375A = iVar;
        }
    }

    @Override // com.adcolony.sdk.InterfaceC0681k0
    /* renamed from: b */
    public void mo362b() {
        if (!C0653a.m161c() || !this.f378D || this.f380v || this.f381w) {
            return;
        }
        m358o();
    }

    /* renamed from: c */
    protected /* synthetic */ String mo364c(C0670f1 c0670f1) {
        return C0660c0.m337h(c0670f1, "filepath");
    }

    @Override // com.adcolony.sdk.C0658b1
    /* renamed from: a */
    protected /* synthetic */ void mo249a(C0675h0 c0675h0, int i2, C0659c c0659c) {
        C0670f1 m537a = c0675h0.m537a();
        this.f376B = C0660c0.m326b(m537a, "enable_messages");
        if (this.f377C.m475b()) {
            this.f377C = C0660c0.m335f(m537a, "iab");
        }
        super.mo249a(c0675h0, i2, c0659c);
    }

    @Override // com.adcolony.sdk.InterfaceC0681k0
    /* renamed from: c */
    public void mo365c() {
        if (getDestroyed()) {
            return;
        }
        m259l();
        C0711z0.m1071b(new n());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public final void m348b(String str) {
        m347b(C0660c0.m324b(str));
    }

    /* renamed from: com.adcolony.sdk.c1$l */
    private final class l {
        public l() {
        }

        /* renamed from: a */
        public final void m372a() {
            if (!C0661c1.this.getEnableMessages() || C0661c1.this.getModuleInitialized()) {
                return;
            }
            C0661c1.this.f384z = C0711z0.m1047a();
            C0670f1 m314a = C0660c0.m314a(C0660c0.m323b(), C0661c1.this.getInfo());
            C0660c0.m320a(m314a, "message_key", C0661c1.this.f384z);
            C0661c1.this.m250a("ADC3_init(" + C0661c1.this.getAdcModuleId() + AbstractJsonLexerKt.COMMA + m314a + ");");
            C0661c1.this.f378D = true;
        }

        /* renamed from: b */
        public final void m374b() {
            C0661c1.this.f378D = false;
        }

        /* renamed from: a */
        public final boolean m373a(String str) {
            if (!C0661c1.this.getModuleInitialized()) {
                return false;
            }
            String clickOverride = C0661c1.this.getClickOverride();
            if (clickOverride != null) {
                str = clickOverride;
            }
            if (str != null) {
                C0711z0.m1052a(new Intent("android.intent.action.VIEW", Uri.parse(str)));
                C0670f1 m323b = C0660c0.m323b();
                C0661c1 c0661c1 = C0661c1.this;
                C0660c0.m320a(m323b, "url", str);
                C0660c0.m320a(m323b, "ad_session_id", c0661c1.getAdSessionId());
                C0659c parentContainer = C0661c1.this.getParentContainer();
                new C0675h0("WebView.redirect_detected", parentContainer != null ? parentContainer.m300k() : 0, m323b).m541c();
                C0707x0 m621A = C0653a.m159b().m621A();
                C0661c1 c0661c12 = C0661c1.this;
                m621A.m1005a(c0661c12.getAdSessionId());
                m621A.m1007c(c0661c12.getAdSessionId());
                return true;
            }
            new C0666e0.a().m427a(Intrinsics.stringPlus("shouldOverrideUrlLoading called with null request url, with ad id: ", C0661c1.this.m255h())).m428a(C0666e0.f464i);
            return true;
        }
    }

    /* renamed from: b */
    private final void m347b(C0670f1 c0670f1) {
        C0653a.m159b().m667r().m561c(c0670f1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public final void m352c(String str) {
        for (C0670f1 c0670f1 : C0660c0.m311a(str).m437c()) {
            m347b(c0670f1);
        }
    }

    /* renamed from: b */
    protected /* synthetic */ void mo363b(Exception exc) {
        new C0666e0.a().m427a(exc.getClass().toString()).m427a(" during metadata injection w/ metadata = ").m427a(C0660c0.m337h(getInfo(), "metadata")).m428a(C0666e0.f464i);
    }

    @Override // com.adcolony.sdk.InterfaceC0681k0
    /* renamed from: a */
    public void mo360a(C0670f1 c0670f1) {
        synchronized (this.f382x) {
            if (this.f381w) {
                m356e(c0670f1);
                Unit unit = Unit.INSTANCE;
            } else {
                this.f383y.m429a(c0670f1);
            }
        }
    }

    @Override // com.adcolony.sdk.InterfaceC0681k0
    /* renamed from: a */
    public boolean mo361a() {
        return (this.f380v || this.f381w) ? false : true;
    }

    /* renamed from: a */
    protected final /* synthetic */ String m359a(String str, String str2) {
        C0691p0 c0691p0;
        if (!this.f377C.m475b()) {
            AdColonyInterstitial interstitial = getInterstitial();
            C0691p0 c0691p02 = null;
            if (interstitial == null || Intrinsics.areEqual(C0660c0.m337h(getIab(), "ad_type"), "video")) {
                c0691p0 = null;
            } else {
                interstitial.m112a(getIab());
                c0691p0 = interstitial.m123e();
            }
            if (c0691p0 == null) {
                AdColonyAdViewListener adColonyAdViewListener = C0653a.m159b().m647c().m410e().get(getAdSessionId());
                if (adColonyAdViewListener != null) {
                    adColonyAdViewListener.m84a(new C0691p0(getIab(), getAdSessionId()));
                    c0691p02 = adColonyAdViewListener.f146c;
                }
            } else {
                c0691p02 = c0691p0;
            }
            if (c0691p02 != null && c0691p02.m794d() == 2) {
                this.f379E = true;
                if (str2.length() > 0) {
                    try {
                        return ScriptInjector.injectScriptContentIntoHtml(C0653a.m159b().m665p().m988a(str2, false).toString(), str);
                    } catch (IOException e2) {
                        mo363b(e2);
                    }
                }
            }
        }
        return str;
    }
}
