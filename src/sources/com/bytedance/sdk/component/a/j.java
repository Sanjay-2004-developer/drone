package com.bytedance.sdk.component.a;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.WebView;
import com.bytedance.sdk.component.a.k;
import java.util.LinkedHashSet;
import java.util.Set;

/* compiled from: Environment.java */
/* loaded from: classes2.dex */
public class j {

    /* renamed from: a, reason: collision with root package name */
    WebView f2302a;

    /* renamed from: b, reason: collision with root package name */
    a f2303b;

    /* renamed from: d, reason: collision with root package name */
    h f2305d;

    /* renamed from: e, reason: collision with root package name */
    Context f2306e;

    /* renamed from: f, reason: collision with root package name */
    boolean f2307f;

    /* renamed from: g, reason: collision with root package name */
    boolean f2308g;

    /* renamed from: h, reason: collision with root package name */
    boolean f2309h;

    /* renamed from: i, reason: collision with root package name */
    m f2310i;

    /* renamed from: j, reason: collision with root package name */
    n f2311j;

    /* renamed from: n, reason: collision with root package name */
    boolean f2315n;

    /* renamed from: o, reason: collision with root package name */
    boolean f2316o;

    /* renamed from: p, reason: collision with root package name */
    k.b f2317p;

    /* renamed from: c, reason: collision with root package name */
    String f2304c = "IESJSBridge";

    /* renamed from: k, reason: collision with root package name */
    String f2312k = "host";

    /* renamed from: l, reason: collision with root package name */
    final Set<String> f2313l = new LinkedHashSet();

    /* renamed from: m, reason: collision with root package name */
    final Set<String> f2314m = new LinkedHashSet();

    j(WebView webView) {
        this.f2302a = webView;
    }

    j() {
    }

    public j a(a aVar) {
        this.f2303b = aVar;
        return this;
    }

    public j a(String str) {
        this.f2304c = str;
        return this;
    }

    public j a(l lVar) {
        this.f2305d = h.a(lVar);
        return this;
    }

    public j a(boolean z) {
        this.f2307f = z;
        return this;
    }

    public j b(boolean z) {
        this.f2308g = z;
        return this;
    }

    public j a() {
        this.f2316o = true;
        return this;
    }

    public r b() {
        c();
        return new r(this);
    }

    private void c() {
        if ((this.f2302a == null && !this.f2315n && this.f2303b == null) || ((TextUtils.isEmpty(this.f2304c) && this.f2302a != null) || this.f2305d == null)) {
            throw new IllegalArgumentException("Requested arguments aren't set properly when building JsBridge.");
        }
    }
}
