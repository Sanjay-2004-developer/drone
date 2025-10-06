package com.bykv.vk.openvk.preload.b;

import java.util.List;

/* compiled from: RealInterceptorChain.java */
/* loaded from: classes.dex */
final class i implements b {

    /* renamed from: a, reason: collision with root package name */
    protected e f2044a;

    /* renamed from: b, reason: collision with root package name */
    private int f2045b;

    /* renamed from: c, reason: collision with root package name */
    private List<h> f2046c;

    /* renamed from: d, reason: collision with root package name */
    private d f2047d;

    i(List<h> list, int i2, e eVar, d dVar) {
        this.f2046c = list;
        this.f2045b = i2;
        this.f2044a = eVar;
        this.f2047d = dVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bykv.vk.openvk.preload.b.b
    public final Object a(Object obj) throws Exception {
        d dVar = this.f2047d;
        if (dVar != null) {
            dVar.f2027c = obj;
            d dVar2 = this.f2047d;
            if (dVar2.f2028d != null) {
                dVar2.f2028d.b(dVar2.f2029e, dVar2);
            }
        }
        if (this.f2045b >= this.f2046c.size()) {
            return obj;
        }
        h hVar = this.f2046c.get(this.f2045b);
        Class<? extends d> cls = hVar.f2038a;
        d dVar3 = (d) this.f2044a.a(cls);
        if (dVar3 == null) {
            throw new IllegalArgumentException("interceptor == null , index = " + obj + " , class: " + cls);
        }
        com.bykv.vk.openvk.preload.b.b.a aVar = hVar.f2039b;
        i iVar = new i(this.f2046c, this.f2045b + 1, this.f2044a, dVar3);
        dVar3.a(iVar, this.f2047d, obj, aVar, hVar.f2040c);
        if (dVar3.f2028d != null) {
            dVar3.f2028d.a(dVar3.f2029e, dVar3);
        }
        try {
            Object a2 = dVar3.a(iVar, obj);
            if (dVar3.f2028d != null) {
                dVar3.f2028d.c(dVar3.f2029e, dVar3);
            }
            return a2;
        } catch (a e2) {
            Throwable cause = e2.getCause();
            if (dVar3.f2028d != null) {
                dVar3.f2028d.b(dVar3.f2029e, dVar3, cause);
            }
            throw e2;
        } catch (Throwable th) {
            if (dVar3.f2028d != null) {
                dVar3.f2028d.a(dVar3.f2029e, dVar3, th);
            }
            throw new a(th);
        }
    }

    @Override // com.bykv.vk.openvk.preload.b.b
    public final Object a(Class cls) {
        d c2 = c(cls);
        if (c2 == null) {
            throw new IllegalArgumentException("can not find pre Interceptor , class:".concat(String.valueOf(cls)));
        }
        return c2.f2026b;
    }

    @Override // com.bykv.vk.openvk.preload.b.b
    public final Object b(Class cls) {
        d c2 = c(cls);
        if (c2 == null) {
            throw new IllegalArgumentException("can not find pre Interceptor , class:".concat(String.valueOf(cls)));
        }
        return c2.f2027c;
    }

    private d c(Class cls) {
        d dVar = this.f2047d;
        while (dVar != null && dVar.getClass() != cls) {
            dVar = dVar.f2025a;
        }
        return dVar;
    }

    /* compiled from: RealInterceptorChain.java */
    static final class a extends Exception {
        a(Throwable th) {
            super(th);
        }
    }
}
