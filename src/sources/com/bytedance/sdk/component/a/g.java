package com.bytedance.sdk.component.a;

import com.bytedance.sdk.component.a.d;
import com.bytedance.sdk.component.a.t;
import com.bytedance.sdk.component.a.v;
import com.bytedance.sdk.component.a.w;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;

/* compiled from: CallHandler.java */
/* loaded from: classes2.dex */
class g implements w.a {

    /* renamed from: a, reason: collision with root package name */
    private final h f2283a;

    /* renamed from: b, reason: collision with root package name */
    private final u f2284b;

    /* renamed from: c, reason: collision with root package name */
    private final Map<String, b> f2285c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    private final Map<String, d.b> f2286d = new HashMap();

    /* renamed from: e, reason: collision with root package name */
    private final List<q> f2287e = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    private final Set<d> f2288f = new HashSet();

    /* renamed from: g, reason: collision with root package name */
    private final m f2289g;

    /* renamed from: h, reason: collision with root package name */
    private final boolean f2290h;

    /* renamed from: i, reason: collision with root package name */
    private final boolean f2291i;

    /* renamed from: j, reason: collision with root package name */
    private final com.bytedance.sdk.component.a.a f2292j;

    g(j jVar, com.bytedance.sdk.component.a.a aVar, v vVar) {
        this.f2292j = aVar;
        this.f2283a = jVar.f2305d;
        u uVar = new u(vVar, jVar.f2313l, jVar.f2314m);
        this.f2284b = uVar;
        uVar.a(this);
        uVar.a(jVar.f2317p);
        this.f2289g = jVar.f2310i;
        this.f2290h = jVar.f2309h;
        this.f2291i = jVar.f2316o;
    }

    a a(q qVar, f fVar) throws Exception {
        b bVar = this.f2285c.get(qVar.f2322d);
        if (bVar != null) {
            try {
                x b2 = b(fVar.f2280b, bVar);
                fVar.f2282d = b2;
                if (b2 == null) {
                    m mVar = this.f2289g;
                    if (mVar != null) {
                        mVar.a(fVar.f2280b, qVar.f2322d, 1);
                    }
                    i.a("Permission denied, call: " + qVar);
                    throw new s(-1);
                }
                if (bVar instanceof e) {
                    i.a("Processing stateless call: " + qVar);
                    return a(qVar, (e) bVar, fVar);
                }
                if (bVar instanceof c) {
                    i.a("Processing raw call: " + qVar);
                    return a(qVar, (c) bVar, b2);
                }
            } catch (v.a e2) {
                i.a("No remote permission config fetched, call pending: " + qVar, e2);
                this.f2287e.add(qVar);
                return new a(false, y.a());
            }
        }
        d.b bVar2 = this.f2286d.get(qVar.f2322d);
        if (bVar2 != null) {
            d a2 = bVar2.a();
            a2.a(qVar.f2322d);
            x b3 = b(fVar.f2280b, a2);
            fVar.f2282d = b3;
            if (b3 == null) {
                i.a("Permission denied, call: " + qVar);
                a2.e();
                throw new s(-1);
            }
            i.a("Processing stateful call: " + qVar);
            return a(qVar, a2, fVar);
        }
        m mVar2 = this.f2289g;
        if (mVar2 != null) {
            mVar2.a(fVar.f2280b, qVar.f2322d, 2);
        }
        i.b("Received call: " + qVar + ", but not registered.");
        return null;
    }

    void a(String str, e<?, ?> eVar) {
        eVar.a(str);
        this.f2285c.put(str, eVar);
        i.a("JsBridge stateless method registered: " + str);
    }

    void a(String str, d.b bVar) {
        this.f2286d.put(str, bVar);
        i.a("JsBridge stateful method registered: " + str);
    }

    void a() {
        Iterator<d> it = this.f2288f.iterator();
        while (it.hasNext()) {
            it.next().f();
        }
        this.f2288f.clear();
        this.f2285c.clear();
        this.f2286d.clear();
        this.f2284b.b(this);
    }

    private a a(q qVar, e eVar, f fVar) throws Exception {
        return new a(true, y.a(this.f2283a.a((h) eVar.a(a(qVar.f2323e, (b) eVar), fVar))));
    }

    private a a(final q qVar, final d dVar, f fVar) throws Exception {
        this.f2288f.add(dVar);
        dVar.a(a(qVar.f2323e, dVar), fVar, new d.a() { // from class: com.bytedance.sdk.component.a.g.1
            @Override // com.bytedance.sdk.component.a.d.a
            public void a(Throwable th) {
                if (g.this.f2292j == null) {
                    return;
                }
                g.this.f2292j.b(y.a(th), qVar);
                g.this.f2288f.remove(dVar);
            }
        });
        return new a(false, y.a());
    }

    private a a(final q qVar, c cVar, x xVar) throws Exception {
        cVar.a(qVar, new t(qVar.f2322d, xVar, new t.a() { // from class: com.bytedance.sdk.component.a.g.2
        }));
        return new a(false, y.a());
    }

    private Object a(String str, b bVar) throws JSONException {
        return this.f2283a.a(str, a(bVar)[0]);
    }

    private x b(String str, b bVar) {
        if (this.f2291i) {
            return x.PRIVATE;
        }
        return this.f2284b.a(this.f2290h, str, bVar);
    }

    private static Type[] a(Object obj) {
        Type genericSuperclass = obj.getClass().getGenericSuperclass();
        if (genericSuperclass == null) {
            throw new IllegalStateException("Method is not parameterized?!");
        }
        return ((ParameterizedType) genericSuperclass).getActualTypeArguments();
    }

    /* compiled from: CallHandler.java */
    static final class a {

        /* renamed from: a, reason: collision with root package name */
        boolean f2298a;

        /* renamed from: b, reason: collision with root package name */
        String f2299b;

        private a(boolean z, String str) {
            this.f2298a = z;
            this.f2299b = str;
        }
    }
}
