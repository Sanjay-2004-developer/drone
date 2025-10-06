package com.bytedance.sdk.component.d.d;

/* compiled from: NetVisitor.java */
/* loaded from: classes2.dex */
public class k extends a {
    @Override // com.bytedance.sdk.component.d.d.i
    public String a() {
        return "net_request";
    }

    @Override // com.bytedance.sdk.component.d.d.i
    public void a(final com.bytedance.sdk.component.d.c.c cVar) {
        final com.bytedance.sdk.component.d.c.f s2 = cVar.s();
        com.bytedance.sdk.component.d.d d2 = s2.d();
        cVar.a(false);
        try {
            com.bytedance.sdk.component.d.f a2 = d2.a(new com.bytedance.sdk.component.d.b.c(cVar.a(), cVar.m(), cVar.n()));
            int b2 = a2.b();
            cVar.a(a2.a());
            if (a2.b() == 200) {
                final byte[] bArr = (byte[]) a2.c();
                cVar.a(new b(bArr, a2));
                final String j2 = cVar.j();
                final com.bytedance.sdk.component.d.b t = cVar.t();
                if (t.c()) {
                    s2.b(cVar.t()).a(j2, bArr);
                }
                s2.f().submit(new Runnable() { // from class: com.bytedance.sdk.component.d.d.k.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (t.d()) {
                            s2.c(cVar.t()).a(j2, bArr);
                        }
                    }
                });
                return;
            }
            s2.h().a(String.valueOf(a2));
            Object c2 = a2.c();
            a(b2, a2.d(), c2 instanceof Throwable ? (Throwable) c2 : null, cVar);
        } catch (Throwable th) {
            a(1004, "net request failed!", th, cVar);
        }
    }

    private void a(int i2, String str, Throwable th, com.bytedance.sdk.component.d.c.c cVar) {
        cVar.a(new h(i2, str, th));
    }
}
