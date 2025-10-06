package com.bytedance.sdk.component.d.d;

/* compiled from: RawCacheVisitor.java */
/* loaded from: classes2.dex */
public class l extends a {
    @Override // com.bytedance.sdk.component.d.d.i
    public String a() {
        return "raw_cache";
    }

    @Override // com.bytedance.sdk.component.d.d.i
    public void a(com.bytedance.sdk.component.d.c.c cVar) {
        byte[] a2 = cVar.s().b(cVar.t()).a(cVar.j());
        if (a2 == null) {
            cVar.a(new f());
        } else {
            cVar.a(new b(a2, null));
        }
    }
}
