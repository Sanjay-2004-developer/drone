package com.bykv.vk.openvk.preload.a.b.a;

import com.bykv.vk.openvk.preload.a.q;
import com.bykv.vk.openvk.preload.a.t;
import com.bykv.vk.openvk.preload.a.u;
import java.io.IOException;

/* compiled from: TreeTypeAdapter.java */
/* loaded from: classes.dex */
public final class l<T> extends t<T> {

    /* renamed from: a, reason: collision with root package name */
    final com.bykv.vk.openvk.preload.a.f f1792a;

    /* renamed from: b, reason: collision with root package name */
    private final q<T> f1793b;

    /* renamed from: c, reason: collision with root package name */
    private final com.bykv.vk.openvk.preload.a.j<T> f1794c;

    /* renamed from: d, reason: collision with root package name */
    private final com.bykv.vk.openvk.preload.a.c.a<T> f1795d;

    /* renamed from: g, reason: collision with root package name */
    private t<T> f1798g;

    /* renamed from: f, reason: collision with root package name */
    private final l<T>.a f1797f = new a(this, 0);

    /* renamed from: e, reason: collision with root package name */
    private final u f1796e = null;

    public l(q<T> qVar, com.bykv.vk.openvk.preload.a.j<T> jVar, com.bykv.vk.openvk.preload.a.f fVar, com.bykv.vk.openvk.preload.a.c.a<T> aVar) {
        this.f1793b = qVar;
        this.f1794c = jVar;
        this.f1792a = fVar;
        this.f1795d = aVar;
    }

    @Override // com.bykv.vk.openvk.preload.a.t
    public final T a(com.bykv.vk.openvk.preload.a.d.a aVar) throws IOException {
        if (this.f1794c == null) {
            return b().a(aVar);
        }
        if (com.bykv.vk.openvk.preload.a.b.k.a(aVar) instanceof com.bykv.vk.openvk.preload.a.m) {
            return null;
        }
        return this.f1794c.a();
    }

    @Override // com.bykv.vk.openvk.preload.a.t
    public final void a(com.bykv.vk.openvk.preload.a.d.c cVar, T t) throws IOException {
        q<T> qVar = this.f1793b;
        if (qVar == null) {
            b().a(cVar, t);
        } else if (t == null) {
            cVar.e();
        } else {
            com.bykv.vk.openvk.preload.a.b.k.a(qVar.a(), cVar);
        }
    }

    private t<T> b() {
        t<T> tVar = this.f1798g;
        if (tVar != null) {
            return tVar;
        }
        t<T> a2 = this.f1792a.a(this.f1796e, this.f1795d);
        this.f1798g = a2;
        return a2;
    }

    /* compiled from: TreeTypeAdapter.java */
    final class a {
        private a() {
        }

        /* synthetic */ a(l lVar, byte b2) {
            this();
        }
    }
}
