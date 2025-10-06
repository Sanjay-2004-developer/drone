package com.adcolony.sdk;

import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.view.View;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.AbsoluteLayout;
import android.widget.ImageView;
import com.adcolony.sdk.C0661c1;
import com.iab.omid.library.adcolony.adsession.FriendlyObstructionPurpose;
import java.io.File;
import kotlin.Unit;
import kotlin.text.Regex;

/* renamed from: com.adcolony.sdk.l0 */
/* loaded from: classes.dex */
public final class C0683l0 extends C0661c1 {

    /* renamed from: F */
    private final int f627F;

    /* renamed from: G */
    private ImageView f628G;

    /* renamed from: H */
    private String f629H;

    /* renamed from: I */
    private String f630I;

    /* renamed from: J */
    private int f631J;

    /* renamed from: K */
    private int f632K;

    /* renamed from: L */
    private boolean f633L;

    /* renamed from: M */
    private boolean f634M;

    /* renamed from: com.adcolony.sdk.l0$a */
    private final class a extends C0661c1.c {
        public a() {
            super();
        }

        @Override // com.adcolony.sdk.C0661c1.c, com.adcolony.sdk.C0658b1.b, android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            C0683l0.this.new f().m688a();
            super.onPageFinished(webView, str);
        }
    }

    /* renamed from: com.adcolony.sdk.l0$b */
    private final class b extends C0661c1.d {
        public b() {
            super();
        }

        @Override // com.adcolony.sdk.C0661c1.d, com.adcolony.sdk.C0658b1.b, android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            C0683l0.this.new f().m688a();
            super.onPageFinished(webView, str);
        }
    }

    /* renamed from: com.adcolony.sdk.l0$c */
    private final class c extends C0661c1.e {
        public c() {
            super();
        }

        @Override // com.adcolony.sdk.C0661c1.e, com.adcolony.sdk.C0658b1.b, android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            C0683l0.this.new f().m688a();
            super.onPageFinished(webView, str);
        }
    }

    /* renamed from: com.adcolony.sdk.l0$d */
    private final class d extends C0661c1.f {
        public d() {
            super();
        }

        @Override // com.adcolony.sdk.C0661c1.f, com.adcolony.sdk.C0658b1.b, android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            C0683l0.this.new f().m688a();
            super.onPageFinished(webView, str);
        }
    }

    /* renamed from: com.adcolony.sdk.l0$e */
    private final class e extends C0661c1.g {
        public e() {
            super();
        }

        @Override // com.adcolony.sdk.C0661c1.g, com.adcolony.sdk.C0658b1.b, android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            C0683l0.this.new f().m688a();
            super.onPageFinished(webView, str);
        }
    }

    /* renamed from: com.adcolony.sdk.l0$f */
    private final class f {
        public f() {
        }

        /* renamed from: a */
        public final void m688a() {
            if (C0683l0.this.getModuleInitialized()) {
                return;
            }
            float m846s = C0653a.m159b().m663n().m846s();
            C0670f1 info = C0683l0.this.getInfo();
            C0683l0 c0683l0 = C0683l0.this;
            C0660c0.m327b(info, "app_orientation", C0711z0.m1078d(C0711z0.m1085f()));
            C0660c0.m327b(info, "x", C0711z0.m1042a(c0683l0));
            C0660c0.m327b(info, "y", C0711z0.m1061b(c0683l0));
            C0660c0.m327b(info, "width", (int) (c0683l0.getCurrentWidth() / m846s));
            C0660c0.m327b(info, "height", (int) (c0683l0.getCurrentHeight() / m846s));
            C0660c0.m320a(info, "ad_session_id", c0683l0.getAdSessionId());
        }
    }

    /* renamed from: com.adcolony.sdk.l0$g */
    static final class g implements View.OnClickListener {
        g() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            C0711z0.m1052a(new Intent("android.intent.action.VIEW", Uri.parse(C0683l0.this.f630I)));
            C0653a.m159b().m621A().m1007c(C0683l0.this.getAdSessionId());
        }
    }

    public C0683l0(Context context, int i2, C0675h0 c0675h0, int i3) {
        super(context, i2, c0675h0);
        this.f627F = i3;
        this.f629H = "";
        this.f630I = "";
    }

    /* renamed from: q */
    private final void m685q() {
        Context m152a = C0653a.m152a();
        if (m152a == null || getParentContainer() == null || this.f634M) {
            return;
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-1);
        gradientDrawable.setShape(1);
        ImageView imageView = new ImageView(m152a);
        imageView.setImageURI(Uri.fromFile(new File(this.f629H)));
        imageView.setBackground(gradientDrawable);
        imageView.setOnClickListener(new g());
        Unit unit = Unit.INSTANCE;
        this.f628G = imageView;
        m686r();
        addView(this.f628G);
    }

    /* renamed from: r */
    private final void m686r() {
        ImageView imageView = this.f628G;
        if (imageView == null) {
            return;
        }
        Rect m850w = C0653a.m159b().m663n().m850w();
        int currentX = this.f633L ? getCurrentX() + getCurrentWidth() : m850w.width();
        int currentY = this.f633L ? getCurrentY() + getCurrentHeight() : m850w.height();
        float m846s = C0653a.m159b().m663n().m846s();
        int i2 = (int) (this.f631J * m846s);
        int i3 = (int) (this.f632K * m846s);
        imageView.setLayoutParams(new AbsoluteLayout.LayoutParams(i2, i3, currentX - i2, currentY - i3));
    }

    @Override // com.adcolony.sdk.C0658b1
    /* renamed from: e */
    protected /* synthetic */ void mo253e() {
        super.mo253e();
        if (this.f629H.length() > 0) {
            if (this.f630I.length() > 0) {
                m685q();
            }
        }
    }

    @Override // com.adcolony.sdk.C0661c1
    protected /* synthetic */ int getAdc3ModuleId() {
        return this.f627F;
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

    @Override // com.adcolony.sdk.C0658b1
    /* renamed from: k */
    protected /* synthetic */ void mo258k() {
        if (getMraidFilepath().length() > 0) {
            setMUrl(m359a(new Regex("script\\s*src\\s*=\\s*\"mraid.js\"").replaceFirst(getMUrl(), "script src=\"file://" + getMraidFilepath() + '\"'), C0660c0.m337h(C0660c0.m335f(getInfo(), "device_info"), "iab_filepath")));
        }
    }

    /* renamed from: p */
    public final void m687p() {
        C0659c parentContainer;
        ImageView imageView = this.f628G;
        if (imageView == null || (parentContainer = getParentContainer()) == null) {
            return;
        }
        parentContainer.m275a(imageView, FriendlyObstructionPurpose.OTHER);
    }

    @Override // com.adcolony.sdk.C0658b1
    protected /* synthetic */ void setBounds(C0675h0 c0675h0) {
        super.setBounds(c0675h0);
        m686r();
    }

    @Override // com.adcolony.sdk.C0661c1, com.adcolony.sdk.C0658b1
    /* renamed from: a */
    protected /* synthetic */ void mo249a(C0675h0 c0675h0, int i2, C0659c c0659c) {
        C0670f1 m537a = c0675h0.m537a();
        this.f629H = C0660c0.m337h(m537a, "ad_choices_filepath");
        this.f630I = C0660c0.m337h(m537a, "ad_choices_url");
        this.f631J = C0660c0.m333d(m537a, "ad_choices_width");
        this.f632K = C0660c0.m333d(m537a, "ad_choices_height");
        this.f633L = C0660c0.m326b(m537a, "ad_choices_snap_to_webview");
        this.f634M = C0660c0.m326b(m537a, "disable_ad_choices");
        super.mo249a(c0675h0, i2, c0659c);
    }

    @Override // com.adcolony.sdk.C0658b1
    /* renamed from: a */
    protected /* synthetic */ boolean mo251a(C0670f1 c0670f1, String str) {
        if (super.mo251a(c0670f1, str)) {
            return true;
        }
        setEnableMessages(false);
        return true;
    }
}
