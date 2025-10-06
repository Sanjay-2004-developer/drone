package com.adcolony.sdk;

import android.content.Context;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.adcolony.sdk.C0661c1;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.adcolony.sdk.j */
/* loaded from: classes.dex */
public class C0678j extends C0661c1 {

    /* renamed from: F */
    public static final f f529F = new f(null);

    /* renamed from: com.adcolony.sdk.j$a */
    protected class a extends C0661c1.c {
        public a() {
            super();
        }

        @Override // com.adcolony.sdk.C0661c1.c, com.adcolony.sdk.C0658b1.b, android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            C0678j.this.new g().m570a();
        }
    }

    /* renamed from: com.adcolony.sdk.j$b */
    protected class b extends C0661c1.d {
        public b() {
            super();
        }

        @Override // com.adcolony.sdk.C0661c1.d, com.adcolony.sdk.C0658b1.b, android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            C0678j.this.new g().m570a();
        }
    }

    /* renamed from: com.adcolony.sdk.j$c */
    protected class c extends C0661c1.e {
        public c() {
            super();
        }

        @Override // com.adcolony.sdk.C0661c1.e, com.adcolony.sdk.C0658b1.b, android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            C0678j.this.new g().m570a();
        }
    }

    /* renamed from: com.adcolony.sdk.j$d */
    protected class d extends C0661c1.f {
        public d() {
            super();
        }

        @Override // com.adcolony.sdk.C0661c1.f, com.adcolony.sdk.C0658b1.b, android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            C0678j.this.new g().m570a();
        }
    }

    /* renamed from: com.adcolony.sdk.j$e */
    protected class e extends C0661c1.g {
        public e() {
            super();
        }

        @Override // com.adcolony.sdk.C0661c1.g, com.adcolony.sdk.C0658b1.b, android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            C0678j.this.new g().m570a();
        }
    }

    /* renamed from: com.adcolony.sdk.j$f */
    public static final class f {
        private f() {
        }

        public /* synthetic */ f(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        /* renamed from: a */
        public final C0678j m569a(Context context, C0675h0 c0675h0) {
            int m563e = C0653a.m159b().m667r().m563e();
            C0678j c0665e = Intrinsics.areEqual(C0660c0.m337h(c0675h0.m537a(), "type"), "aurora") ? new C0665e(context, m563e, c0675h0) : new C0678j(context, m563e, c0675h0);
            c0665e.mo256i();
            return c0665e;
        }
    }

    /* renamed from: com.adcolony.sdk.j$g */
    private final class g {
        public g() {
        }

        /* renamed from: a */
        public final void m570a() {
            C0675h0 m538a;
            if (C0678j.this instanceof C0682l) {
                return;
            }
            C0670f1 m323b = C0660c0.m323b();
            C0678j c0678j = C0678j.this;
            C0660c0.m329b(m323b, "success", true);
            C0660c0.m327b(m323b, "id", c0678j.getAdc3ModuleId());
            C0675h0 message = C0678j.this.getMessage();
            if (message == null || (m538a = message.m538a(m323b)) == null) {
                return;
            }
            m538a.m541c();
        }
    }

    protected C0678j(Context context, int i2, C0675h0 c0675h0) {
        super(context, i2, c0675h0);
    }

    @JvmStatic
    /* renamed from: a */
    public static final C0678j m568a(Context context, C0675h0 c0675h0) {
        return f529F.m569a(context, c0675h0);
    }

    @Override // com.adcolony.sdk.C0661c1, com.adcolony.sdk.C0658b1
    protected /* synthetic */ WebViewClient getWebViewClientApi21() {
        return new b();
    }

    @Override // com.adcolony.sdk.C0661c1, com.adcolony.sdk.C0658b1
    protected /* synthetic */ WebViewClient getWebViewClientApi23() {
        return new c();
    }

    @Override // com.adcolony.sdk.C0661c1, com.adcolony.sdk.C0658b1
    protected /* synthetic */ WebViewClient getWebViewClientApi24() {
        return new d();
    }

    @Override // com.adcolony.sdk.C0661c1, com.adcolony.sdk.C0658b1
    protected /* synthetic */ WebViewClient getWebViewClientApi26() {
        return new e();
    }

    @Override // com.adcolony.sdk.C0661c1, com.adcolony.sdk.C0658b1
    protected /* synthetic */ WebViewClient getWebViewClientDefault() {
        return new a();
    }

    @Override // com.adcolony.sdk.C0661c1, com.adcolony.sdk.C0658b1
    /* renamed from: i */
    protected /* synthetic */ void mo256i() {
        C0675h0 message = getMessage();
        C0670f1 m537a = message == null ? null : message.m537a();
        if (m537a == null) {
            m537a = C0660c0.m323b();
        }
        setMraidFilepath(C0660c0.m337h(m537a, "mraid_filepath"));
        setBaseUrl(C0660c0.m337h(m537a, "base_url"));
        setIab(C0660c0.m335f(m537a, "iab"));
        setInfo(C0660c0.m335f(m537a, "info"));
        setAdSessionId(C0660c0.m337h(m537a, "ad_session_id"));
        setMUrl(mo366d(m537a));
        super.mo256i();
    }

    @Override // com.adcolony.sdk.C0658b1
    protected /* synthetic */ void setBounds(C0675h0 c0675h0) {
        super.setBounds(c0675h0);
        C0670f1 m323b = C0660c0.m323b();
        C0660c0.m329b(m323b, "success", true);
        C0660c0.m327b(m323b, "id", getAdc3ModuleId());
        c0675h0.m538a(m323b).m541c();
    }

    @Override // com.adcolony.sdk.C0658b1
    protected /* synthetic */ void setVisible(C0675h0 c0675h0) {
        super.setVisible(c0675h0);
        C0670f1 m323b = C0660c0.m323b();
        C0660c0.m329b(m323b, "success", true);
        C0660c0.m327b(m323b, "id", getAdc3ModuleId());
        c0675h0.m538a(m323b).m541c();
    }
}
