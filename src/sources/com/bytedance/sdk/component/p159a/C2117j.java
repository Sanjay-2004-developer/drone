package com.bytedance.sdk.component.p159a;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.WebView;
import com.bytedance.sdk.component.p159a.InterfaceC2118k;
import java.util.LinkedHashSet;
import java.util.Set;

/* compiled from: Environment.java */
/* renamed from: com.bytedance.sdk.component.a.j */
/* loaded from: classes2.dex */
public class C2117j {

    /* renamed from: a */
    WebView f6836a;

    /* renamed from: b */
    AbstractC2108a f6837b;

    /* renamed from: d */
    C2115h f6839d;

    /* renamed from: e */
    Context f6840e;

    /* renamed from: f */
    boolean f6841f;

    /* renamed from: g */
    boolean f6842g;

    /* renamed from: h */
    boolean f6843h;

    /* renamed from: i */
    InterfaceC2120m f6844i;

    /* renamed from: j */
    InterfaceC2121n f6845j;

    /* renamed from: n */
    boolean f6849n;

    /* renamed from: o */
    boolean f6850o;

    /* renamed from: p */
    InterfaceC2118k.b f6851p;

    /* renamed from: c */
    String f6838c = "IESJSBridge";

    /* renamed from: k */
    String f6846k = "host";

    /* renamed from: l */
    final Set<String> f6847l = new LinkedHashSet();

    /* renamed from: m */
    final Set<String> f6848m = new LinkedHashSet();

    C2117j(WebView webView) {
        this.f6836a = webView;
    }

    C2117j() {
    }

    /* renamed from: a */
    public C2117j m11131a(AbstractC2108a abstractC2108a) {
        this.f6837b = abstractC2108a;
        return this;
    }

    /* renamed from: a */
    public C2117j m11133a(String str) {
        this.f6838c = str;
        return this;
    }

    /* renamed from: a */
    public C2117j m11132a(InterfaceC2119l interfaceC2119l) {
        this.f6839d = C2115h.m11119a(interfaceC2119l);
        return this;
    }

    /* renamed from: a */
    public C2117j m11134a(boolean z) {
        this.f6841f = z;
        return this;
    }

    /* renamed from: b */
    public C2117j m11135b(boolean z) {
        this.f6842g = z;
        return this;
    }

    /* renamed from: a */
    public C2117j m11130a() {
        this.f6850o = true;
        return this;
    }

    /* renamed from: b */
    public C2125r m11136b() {
        m11129c();
        return new C2125r(this);
    }

    /* renamed from: c */
    private void m11129c() {
        if ((this.f6836a == null && !this.f6849n && this.f6837b == null) || ((TextUtils.isEmpty(this.f6838c) && this.f6836a != null) || this.f6839d == null)) {
            throw new IllegalArgumentException("Requested arguments aren't set properly when building JsBridge.");
        }
    }
}
