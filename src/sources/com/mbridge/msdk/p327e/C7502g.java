package com.mbridge.msdk.p327e;

import java.util.concurrent.atomic.AtomicLong;

/* compiled from: EventProcessor.java */
/* renamed from: com.mbridge.msdk.e.g */
/* loaded from: classes3.dex */
final class C7502g implements InterfaceC7507l {

    /* renamed from: a */
    private final C7498c f19970a;

    /* renamed from: b */
    private final C7513r f19971b;

    /* renamed from: c */
    private final C7505j f19972c;

    /* renamed from: d */
    private final AtomicLong f19973d = new AtomicLong(0);

    /* renamed from: e */
    private final long[] f19974e = new long[2];

    public C7502g(C7498c c7498c, C7513r c7513r, C7505j c7505j) {
        this.f19970a = c7498c;
        this.f19971b = c7513r;
        this.f19972c = c7505j;
    }

    @Override // com.mbridge.msdk.p327e.InterfaceC7507l
    /* renamed from: a */
    public final void mo24929a(C7500e c7500e) {
        long incrementAndGet = this.f19973d.incrementAndGet();
        this.f19974e[0] = System.currentTimeMillis();
        this.f19974e[1] = incrementAndGet;
    }

    @Override // com.mbridge.msdk.p327e.InterfaceC7507l
    /* renamed from: b */
    public final void mo24931b(final C7500e c7500e) {
        this.f19972c.m24946b(new Runnable() { // from class: com.mbridge.msdk.e.g.1
            @Override // java.lang.Runnable
            public final void run() {
                C7504i c7504i = new C7504i(c7500e);
                c7504i.m24933a(1);
                c7504i.m24937b(0);
                c7504i.m24934a(System.currentTimeMillis() + c7500e.m24922h());
                C7502g.this.f19971b.m25007c();
                if (C7502g.this.f19970a.m24898a(c7504i) > 0) {
                    C7502g.this.f19971b.m25005a(c7500e);
                }
            }
        });
    }

    @Override // com.mbridge.msdk.p327e.InterfaceC7507l
    /* renamed from: a */
    public final long[] mo24930a() {
        long[] jArr = this.f19974e;
        return jArr.length == 0 ? new long[]{0, 0} : jArr;
    }
}
