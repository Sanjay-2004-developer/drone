package com.bytedance.sdk.component.a;

import android.webkit.WebView;
import com.bytedance.sdk.component.a.d;
import java.util.ArrayList;
import java.util.List;

/* compiled from: JsBridge2.java */
/* loaded from: classes2.dex */
public class r {

    /* renamed from: a, reason: collision with root package name */
    static w f2334a;

    /* renamed from: b, reason: collision with root package name */
    private final a f2335b;

    /* renamed from: c, reason: collision with root package name */
    private final WebView f2336c;

    /* renamed from: d, reason: collision with root package name */
    private final j f2337d;

    /* renamed from: e, reason: collision with root package name */
    private final List<n> f2338e;

    /* renamed from: f, reason: collision with root package name */
    private o f2339f;

    /* renamed from: g, reason: collision with root package name */
    private volatile boolean f2340g;

    public static j a(WebView webView) {
        return new j(webView);
    }

    public r a(String str, e<?, ?> eVar) {
        return a(str, (String) null, eVar);
    }

    public r a(String str, String str2, e<?, ?> eVar) {
        b();
        this.f2335b.f2270g.a(str, eVar);
        o oVar = this.f2339f;
        if (oVar != null) {
            oVar.a(str);
        }
        return this;
    }

    public r a(String str, d.b bVar) {
        return a(str, (String) null, bVar);
    }

    public r a(String str, String str2, d.b bVar) {
        b();
        this.f2335b.f2270g.a(str, bVar);
        o oVar = this.f2339f;
        if (oVar != null) {
            oVar.a(str);
        }
        return this;
    }

    public void a() {
        if (this.f2340g) {
            return;
        }
        this.f2335b.b();
        this.f2340g = true;
        for (n nVar : this.f2338e) {
            if (nVar != null) {
                nVar.a();
            }
        }
    }

    r(j jVar) {
        w wVar;
        ArrayList arrayList = new ArrayList();
        this.f2338e = arrayList;
        this.f2340g = false;
        this.f2337d = jVar;
        v a2 = (!jVar.f2309h || (wVar = f2334a) == null) ? null : wVar.a(jVar.f2312k);
        if (jVar.f2302a != null) {
            if (jVar.f2303b == null) {
                this.f2335b = new z();
            } else {
                this.f2335b = jVar.f2303b;
            }
        } else {
            this.f2335b = jVar.f2303b;
        }
        this.f2335b.a(jVar, a2);
        this.f2336c = jVar.f2302a;
        arrayList.add(jVar.f2311j);
        i.a(jVar.f2307f);
        y.a(jVar.f2308g);
    }

    private void b() {
        if (this.f2340g) {
            i.a(new IllegalStateException("JsBridge2 is already released!!!"));
        }
    }
}
