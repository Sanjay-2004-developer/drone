package com.bytedance.sdk.component.d.c;

import android.content.Context;
import android.graphics.Bitmap;
import android.widget.ImageView;
import com.bytedance.sdk.component.d.l;
import com.bytedance.sdk.component.d.m;
import com.bytedance.sdk.component.d.p;
import com.bytedance.sdk.component.d.q;
import com.bytedance.sdk.component.d.r;
import java.io.File;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;

/* compiled from: LoadFactory.java */
/* loaded from: classes2.dex */
public class f {

    /* renamed from: b, reason: collision with root package name */
    private final m f3572b;

    /* renamed from: f, reason: collision with root package name */
    private com.bytedance.sdk.component.d.d f3576f;

    /* renamed from: g, reason: collision with root package name */
    private l f3577g;

    /* renamed from: h, reason: collision with root package name */
    private ExecutorService f3578h;

    /* renamed from: i, reason: collision with root package name */
    private p f3579i;

    /* renamed from: a, reason: collision with root package name */
    private Map<String, List<c>> f3571a = new ConcurrentHashMap();

    /* renamed from: c, reason: collision with root package name */
    private Map<String, q> f3573c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    private Map<String, r> f3574d = new HashMap();

    /* renamed from: e, reason: collision with root package name */
    private Map<String, com.bytedance.sdk.component.d.c> f3575e = new HashMap();

    public f(Context context, m mVar) {
        this.f3572b = (m) h.a(mVar);
        com.bytedance.sdk.component.d.c.a.a.a(context, mVar.h());
    }

    public Collection<q> a() {
        return this.f3573c.values();
    }

    public Collection<r> b() {
        return this.f3574d.values();
    }

    public Collection<com.bytedance.sdk.component.d.c> c() {
        return this.f3575e.values();
    }

    public q a(com.bytedance.sdk.component.d.b bVar) {
        if (bVar == null) {
            bVar = com.bytedance.sdk.component.d.c.a.a.g();
        }
        String file = bVar.e().toString();
        q qVar = this.f3573c.get(file);
        if (qVar != null) {
            return qVar;
        }
        q d2 = d(bVar);
        this.f3573c.put(file, d2);
        return d2;
    }

    private q d(com.bytedance.sdk.component.d.b bVar) {
        q d2 = this.f3572b.d();
        if (d2 != null) {
            return com.bytedance.sdk.component.d.c.a.b.a.a(d2);
        }
        return com.bytedance.sdk.component.d.c.a.b.a.a(bVar.b());
    }

    public r b(com.bytedance.sdk.component.d.b bVar) {
        if (bVar == null) {
            bVar = com.bytedance.sdk.component.d.c.a.a.g();
        }
        String file = bVar.e().toString();
        r rVar = this.f3574d.get(file);
        if (rVar != null) {
            return rVar;
        }
        r e2 = e(bVar);
        this.f3574d.put(file, e2);
        return e2;
    }

    private r e(com.bytedance.sdk.component.d.b bVar) {
        r e2 = this.f3572b.e();
        return e2 != null ? e2 : com.bytedance.sdk.component.d.c.a.b.e.a(bVar.b());
    }

    public com.bytedance.sdk.component.d.c c(com.bytedance.sdk.component.d.b bVar) {
        if (bVar == null) {
            bVar = com.bytedance.sdk.component.d.c.a.a.g();
        }
        String file = bVar.e().toString();
        com.bytedance.sdk.component.d.c cVar = this.f3575e.get(file);
        if (cVar != null) {
            return cVar;
        }
        com.bytedance.sdk.component.d.c f2 = f(bVar);
        this.f3575e.put(file, f2);
        return f2;
    }

    public com.bytedance.sdk.component.d.c a(String str) {
        return c(com.bytedance.sdk.component.d.c.a.a.a(new File(str)));
    }

    private com.bytedance.sdk.component.d.c f(com.bytedance.sdk.component.d.b bVar) {
        com.bytedance.sdk.component.d.c f2 = this.f3572b.f();
        return f2 != null ? f2 : new com.bytedance.sdk.component.d.c.a.a.b(bVar.e(), bVar.a(), f());
    }

    public com.bytedance.sdk.component.d.d d() {
        if (this.f3576f == null) {
            this.f3576f = i();
        }
        return this.f3576f;
    }

    private com.bytedance.sdk.component.d.d i() {
        com.bytedance.sdk.component.d.d c2 = this.f3572b.c();
        return c2 == null ? com.bytedance.sdk.component.d.b.b.a() : c2;
    }

    public l e() {
        if (this.f3577g == null) {
            this.f3577g = j();
        }
        return this.f3577g;
    }

    private l j() {
        l a2 = this.f3572b.a();
        return a2 != null ? a2 : com.bytedance.sdk.component.d.a.b.a();
    }

    public ExecutorService f() {
        if (this.f3578h == null) {
            this.f3578h = k();
        }
        return this.f3578h;
    }

    private ExecutorService k() {
        ExecutorService b2 = this.f3572b.b();
        return b2 != null ? b2 : com.bytedance.sdk.component.d.a.c.a();
    }

    public Map<String, List<c>> g() {
        return this.f3571a;
    }

    public com.bytedance.sdk.component.d.c.b.a a(c cVar) {
        ImageView.ScaleType d2 = cVar.d();
        if (d2 == null) {
            d2 = com.bytedance.sdk.component.d.c.b.a.f3483a;
        }
        ImageView.ScaleType scaleType = d2;
        Bitmap.Config k2 = cVar.k();
        if (k2 == null) {
            k2 = com.bytedance.sdk.component.d.c.b.a.f3484b;
        }
        return new com.bytedance.sdk.component.d.c.b.a(cVar.b(), cVar.c(), scaleType, k2, cVar.g(), cVar.h());
    }

    public p h() {
        if (this.f3579i == null) {
            this.f3579i = l();
        }
        return this.f3579i;
    }

    private p l() {
        p g2 = this.f3572b.g();
        return g2 == null ? new g() : g2;
    }
}
