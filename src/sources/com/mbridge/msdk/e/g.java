package com.mbridge.msdk.e;

import java.util.concurrent.atomic.AtomicLong;

/* compiled from: EventProcessor.java */
/* loaded from: classes3.dex */
final class g implements l {

    /* renamed from: a, reason: collision with root package name */
    private final c f13161a;

    /* renamed from: b, reason: collision with root package name */
    private final r f13162b;

    /* renamed from: c, reason: collision with root package name */
    private final j f13163c;

    /* renamed from: d, reason: collision with root package name */
    private final AtomicLong f13164d = new AtomicLong(0);

    /* renamed from: e, reason: collision with root package name */
    private final long[] f13165e = new long[2];

    public g(c cVar, r rVar, j jVar) {
        this.f13161a = cVar;
        this.f13162b = rVar;
        this.f13163c = jVar;
    }

    @Override // com.mbridge.msdk.e.l
    public final void a(e eVar) {
        long incrementAndGet = this.f13164d.incrementAndGet();
        this.f13165e[0] = System.currentTimeMillis();
        this.f13165e[1] = incrementAndGet;
    }

    @Override // com.mbridge.msdk.e.l
    public final void b(final e eVar) {
        this.f13163c.b(new Runnable() { // from class: com.mbridge.msdk.e.g.1
            @Override // java.lang.Runnable
            public final void run() {
                i iVar = new i(eVar);
                iVar.a(1);
                iVar.b(0);
                iVar.a(System.currentTimeMillis() + eVar.h());
                g.this.f13162b.c();
                if (g.this.f13161a.a(iVar) > 0) {
                    g.this.f13162b.a(eVar);
                }
            }
        });
    }

    @Override // com.mbridge.msdk.e.l
    public final long[] a() {
        long[] jArr = this.f13165e;
        return jArr.length == 0 ? new long[]{0, 0} : jArr;
    }
}
