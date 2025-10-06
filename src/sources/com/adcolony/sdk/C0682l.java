package com.adcolony.sdk;

import android.content.Context;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.adcolony.sdk.C0666e0;
import com.adcolony.sdk.C0678j;
import com.google.ads.mediation.adcolony.AdColonyAdapterUtils;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* renamed from: com.adcolony.sdk.l */
/* loaded from: classes.dex */
public final class C0682l extends C0678j {

    /* renamed from: G */
    public static final f f619G = new f(null);

    /* renamed from: H */
    public static boolean f620H;

    /* renamed from: com.adcolony.sdk.l$a */
    private final class a extends C0678j.a {
        public a() {
            super();
        }

        @Override // com.adcolony.sdk.C0678j.a, com.adcolony.sdk.C0661c1.c, com.adcolony.sdk.C0658b1.b, android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            C0682l.this.new g().m683a();
            super.onPageFinished(webView, str);
        }
    }

    /* renamed from: com.adcolony.sdk.l$b */
    private final class b extends C0678j.b {
        public b() {
            super();
        }

        @Override // com.adcolony.sdk.C0678j.b, com.adcolony.sdk.C0661c1.d, com.adcolony.sdk.C0658b1.b, android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            C0682l.this.new g().m683a();
            super.onPageFinished(webView, str);
        }
    }

    /* renamed from: com.adcolony.sdk.l$c */
    private final class c extends C0678j.c {
        public c() {
            super();
        }

        @Override // com.adcolony.sdk.C0678j.c, com.adcolony.sdk.C0661c1.e, com.adcolony.sdk.C0658b1.b, android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            C0682l.this.new g().m683a();
            super.onPageFinished(webView, str);
        }
    }

    /* renamed from: com.adcolony.sdk.l$d */
    private final class d extends C0678j.d {
        public d() {
            super();
        }

        @Override // com.adcolony.sdk.C0678j.d, com.adcolony.sdk.C0661c1.f, com.adcolony.sdk.C0658b1.b, android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            C0682l.this.new g().m683a();
            super.onPageFinished(webView, str);
        }
    }

    /* renamed from: com.adcolony.sdk.l$e */
    private final class e extends C0678j.e {
        public e() {
            super();
        }

        @Override // com.adcolony.sdk.C0678j.e, com.adcolony.sdk.C0661c1.g, com.adcolony.sdk.C0658b1.b, android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            C0682l.this.new g().m683a();
            super.onPageFinished(webView, str);
        }
    }

    /* renamed from: com.adcolony.sdk.l$f */
    public static final class f {
        private f() {
        }

        public /* synthetic */ f(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        /* renamed from: a */
        public final C0682l m682a(Context context, C0675h0 c0675h0) {
            C0682l c0682l = new C0682l(context, c0675h0, null);
            c0682l.mo256i();
            return c0682l;
        }
    }

    /* renamed from: com.adcolony.sdk.l$g */
    private final class g {
        public g() {
        }

        /* renamed from: a */
        public final void m683a() {
            if (C0682l.this.getModuleInitialized()) {
                return;
            }
            C0667e1 c0667e1 = new C0667e1();
            for (AdColonyInterstitial adColonyInterstitial : C0653a.m159b().m647c().m413g()) {
                C0670f1 c0670f1 = new C0670f1();
                C0660c0.m320a(c0670f1, "ad_session_id", adColonyInterstitial.m116b());
                C0660c0.m320a(c0670f1, "ad_id", adColonyInterstitial.m107a());
                C0660c0.m320a(c0670f1, AdColonyAdapterUtils.KEY_ZONE_ID, adColonyInterstitial.getZoneID());
                C0660c0.m320a(c0670f1, "ad_request_id", adColonyInterstitial.m126g());
                c0667e1.m429a(c0670f1);
            }
            C0660c0.m318a(C0682l.this.getInfo(), "ads_to_restore", c0667e1);
        }
    }

    private C0682l(Context context, C0675h0 c0675h0) {
        super(context, 1, c0675h0);
    }

    public /* synthetic */ C0682l(Context context, C0675h0 c0675h0, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, c0675h0);
    }

    @JvmStatic
    /* renamed from: b */
    public static final C0682l m681b(Context context, C0675h0 c0675h0) {
        return f619G.m682a(context, c0675h0);
    }

    @Override // com.adcolony.sdk.C0658b1
    /* renamed from: a */
    protected /* synthetic */ boolean mo251a(C0670f1 c0670f1, String str) {
        if (super.mo251a(c0670f1, str)) {
            return true;
        }
        new C0666e0.a().m427a("Unable to communicate with controller, disabling AdColony.").m428a(C0666e0.f463h);
        AdColony.disable();
        return true;
    }

    @Override // com.adcolony.sdk.C0661c1
    /* renamed from: c */
    protected /* synthetic */ String mo364c(C0670f1 c0670f1) {
        return f620H ? "android_asset/ADCController.js" : super.mo364c(c0670f1);
    }

    @Override // com.adcolony.sdk.C0678j, com.adcolony.sdk.C0661c1, com.adcolony.sdk.C0658b1
    protected /* synthetic */ WebViewClient getWebViewClientApi21() {
        return new b();
    }

    @Override // com.adcolony.sdk.C0678j, com.adcolony.sdk.C0661c1, com.adcolony.sdk.C0658b1
    protected /* synthetic */ WebViewClient getWebViewClientApi23() {
        return new c();
    }

    @Override // com.adcolony.sdk.C0678j, com.adcolony.sdk.C0661c1, com.adcolony.sdk.C0658b1
    protected /* synthetic */ WebViewClient getWebViewClientApi24() {
        return new d();
    }

    @Override // com.adcolony.sdk.C0678j, com.adcolony.sdk.C0661c1, com.adcolony.sdk.C0658b1
    protected /* synthetic */ WebViewClient getWebViewClientApi26() {
        return new e();
    }

    @Override // com.adcolony.sdk.C0678j, com.adcolony.sdk.C0661c1, com.adcolony.sdk.C0658b1
    protected /* synthetic */ WebViewClient getWebViewClientDefault() {
        return new a();
    }
}
