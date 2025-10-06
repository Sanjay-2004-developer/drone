package com.bykv.vk.openvk.preload.b;

import java.util.concurrent.atomic.AtomicLong;

/* compiled from: Interceptor.java */
/* loaded from: classes.dex */
public abstract class d<IN, OUT> {

    /* renamed from: g, reason: collision with root package name */
    private static AtomicLong f2024g = new AtomicLong();

    /* renamed from: a, reason: collision with root package name */
    d f2025a;

    /* renamed from: b, reason: collision with root package name */
    IN f2026b;

    /* renamed from: c, reason: collision with root package name */
    public OUT f2027c;

    /* renamed from: d, reason: collision with root package name */
    com.bykv.vk.openvk.preload.b.b.a f2028d;

    /* renamed from: e, reason: collision with root package name */
    b f2029e;

    /* renamed from: f, reason: collision with root package name */
    public long f2030f;

    public abstract Object a(b<OUT> bVar, IN in) throws Throwable;

    protected void a(Object... objArr) {
    }

    final void a(b bVar, d dVar, IN in, com.bykv.vk.openvk.preload.b.b.a aVar, Object[] objArr) {
        this.f2029e = new m(bVar);
        this.f2025a = dVar;
        this.f2026b = in;
        this.f2028d = aVar;
        if (dVar != null) {
            this.f2030f = dVar.f2030f;
        } else {
            long andIncrement = f2024g.getAndIncrement();
            this.f2030f = andIncrement;
            if (andIncrement < 0) {
                throw new RuntimeException("Pipeline ID use up!");
            }
        }
        a(objArr);
    }

    protected final void b(Throwable th) {
        com.bykv.vk.openvk.preload.b.b.a aVar = this.f2028d;
        if (aVar == null) {
            return;
        }
        aVar.c(this.f2029e, this, th);
    }
}
