package com.bytedance.sdk.openadsdk.common;

import android.content.Context;
import android.view.View;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.bytedance.sdk.component.widget.SSWebView;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.utils.C3174i;

/* compiled from: LandingPageNewStyleManager.java */
/* renamed from: com.bytedance.sdk.openadsdk.common.f */
/* loaded from: classes2.dex */
public class C2758f {

    /* renamed from: a */
    private final AbstractC2944q f9864a;

    /* renamed from: b */
    private RelativeLayout f9865b;

    /* renamed from: c */
    private final Context f9866c;

    /* renamed from: d */
    private SSWebView f9867d;

    /* renamed from: e */
    private ImageView f9868e;

    /* renamed from: f */
    private final String f9869f;

    /* renamed from: g */
    private C2761i f9870g;

    /* renamed from: h */
    private C2759g f9871h;

    public C2758f(Context context, AbstractC2944q abstractC2944q, String str) {
        this.f9866c = context;
        this.f9864a = abstractC2944q;
        this.f9869f = str;
        m14527f();
    }

    /* renamed from: a */
    private static RelativeLayout m14526a(Context context) {
        RelativeLayout relativeLayout = new RelativeLayout(context);
        relativeLayout.setBackgroundColor(-1);
        relativeLayout.addView(new LandingPageBrowserNewTitleBar(context));
        SSWebView sSWebView = new SSWebView(context);
        sSWebView.setId(C3174i.f13099O);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(12);
        layoutParams.addRule(3, C3174i.f13140ac);
        relativeLayout.addView(sSWebView, layoutParams);
        LandingPageBrowserNewBottomBar landingPageBrowserNewBottomBar = new LandingPageBrowserNewBottomBar(context);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(landingPageBrowserNewBottomBar.getLayoutParams());
        layoutParams2.addRule(12);
        relativeLayout.addView(landingPageBrowserNewBottomBar, layoutParams2);
        return relativeLayout;
    }

    /* renamed from: f */
    private void m14527f() {
        RelativeLayout m14526a = m14526a(this.f9866c);
        this.f9865b = m14526a;
        this.f9867d = (SSWebView) m14526a.findViewById(C3174i.f13099O);
        C2761i c2761i = new C2761i(this.f9866c, (RelativeLayout) this.f9865b.findViewById(C3174i.f13140ac), this.f9864a);
        this.f9870g = c2761i;
        this.f9868e = c2761i.m14560c();
        this.f9871h = new C2759g(this.f9866c, (LinearLayout) this.f9865b.findViewById(C3174i.f13145ah), this.f9867d, this.f9864a, this.f9869f);
    }

    /* renamed from: a */
    public void m14528a() {
        C2761i c2761i = this.f9870g;
        if (c2761i != null) {
            c2761i.m14557a();
        }
        C2759g c2759g = this.f9871h;
        if (c2759g != null) {
            c2759g.m14541a();
        }
    }

    /* renamed from: b */
    public void m14530b() {
        C2761i c2761i = this.f9870g;
        if (c2761i != null) {
            c2761i.m14559b();
        }
        C2759g c2759g = this.f9871h;
        if (c2759g != null) {
            c2759g.m14543b();
        }
    }

    /* renamed from: c */
    public ImageView m14531c() {
        return this.f9868e;
    }

    /* renamed from: d */
    public SSWebView m14532d() {
        return this.f9867d;
    }

    /* renamed from: e */
    public View m14533e() {
        return this.f9865b;
    }

    /* renamed from: a */
    public void m14529a(WebView webView, int i2) {
        C2761i c2761i = this.f9870g;
        if (c2761i != null) {
            c2761i.m14558a(i2);
        }
        C2759g c2759g = this.f9871h;
        if (c2759g != null) {
            c2759g.m14542a(webView);
        }
    }
}
