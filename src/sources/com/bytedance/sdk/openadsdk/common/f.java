package com.bytedance.sdk.openadsdk.common;

import android.content.Context;
import android.view.View;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.bytedance.sdk.component.widget.SSWebView;
import com.bytedance.sdk.openadsdk.core.model.q;

/* compiled from: LandingPageNewStyleManager.java */
/* loaded from: classes2.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    private final q f5018a;

    /* renamed from: b, reason: collision with root package name */
    private RelativeLayout f5019b;

    /* renamed from: c, reason: collision with root package name */
    private final Context f5020c;

    /* renamed from: d, reason: collision with root package name */
    private SSWebView f5021d;

    /* renamed from: e, reason: collision with root package name */
    private ImageView f5022e;

    /* renamed from: f, reason: collision with root package name */
    private final String f5023f;

    /* renamed from: g, reason: collision with root package name */
    private i f5024g;

    /* renamed from: h, reason: collision with root package name */
    private g f5025h;

    public f(Context context, q qVar, String str) {
        this.f5020c = context;
        this.f5018a = qVar;
        this.f5023f = str;
        f();
    }

    private static RelativeLayout a(Context context) {
        RelativeLayout relativeLayout = new RelativeLayout(context);
        relativeLayout.setBackgroundColor(-1);
        relativeLayout.addView(new LandingPageBrowserNewTitleBar(context));
        SSWebView sSWebView = new SSWebView(context);
        sSWebView.setId(com.bytedance.sdk.openadsdk.utils.i.O);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(12);
        layoutParams.addRule(3, com.bytedance.sdk.openadsdk.utils.i.ac);
        relativeLayout.addView(sSWebView, layoutParams);
        LandingPageBrowserNewBottomBar landingPageBrowserNewBottomBar = new LandingPageBrowserNewBottomBar(context);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(landingPageBrowserNewBottomBar.getLayoutParams());
        layoutParams2.addRule(12);
        relativeLayout.addView(landingPageBrowserNewBottomBar, layoutParams2);
        return relativeLayout;
    }

    private void f() {
        RelativeLayout a2 = a(this.f5020c);
        this.f5019b = a2;
        this.f5021d = (SSWebView) a2.findViewById(com.bytedance.sdk.openadsdk.utils.i.O);
        i iVar = new i(this.f5020c, (RelativeLayout) this.f5019b.findViewById(com.bytedance.sdk.openadsdk.utils.i.ac), this.f5018a);
        this.f5024g = iVar;
        this.f5022e = iVar.c();
        this.f5025h = new g(this.f5020c, (LinearLayout) this.f5019b.findViewById(com.bytedance.sdk.openadsdk.utils.i.ah), this.f5021d, this.f5018a, this.f5023f);
    }

    public void a() {
        i iVar = this.f5024g;
        if (iVar != null) {
            iVar.a();
        }
        g gVar = this.f5025h;
        if (gVar != null) {
            gVar.a();
        }
    }

    public void b() {
        i iVar = this.f5024g;
        if (iVar != null) {
            iVar.b();
        }
        g gVar = this.f5025h;
        if (gVar != null) {
            gVar.b();
        }
    }

    public ImageView c() {
        return this.f5022e;
    }

    public SSWebView d() {
        return this.f5021d;
    }

    public View e() {
        return this.f5019b;
    }

    public void a(WebView webView, int i2) {
        i iVar = this.f5024g;
        if (iVar != null) {
            iVar.a(i2);
        }
        g gVar = this.f5025h;
        if (gVar != null) {
            gVar.a(webView);
        }
    }
}
