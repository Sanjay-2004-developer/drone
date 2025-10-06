package com.bytedance.sdk.component.d.d;

/* compiled from: CachePolicyVisitor.java */
/* loaded from: classes2.dex */
public class d extends a {
    @Override // com.bytedance.sdk.component.d.d.i
    public String a() {
        return "cache_policy";
    }

    @Override // com.bytedance.sdk.component.d.d.i
    public void a(com.bytedance.sdk.component.d.c.c cVar) {
        com.bytedance.sdk.component.d.b t = cVar.t();
        if (t != null) {
            if (t.c()) {
                cVar.a(new j());
                return;
            } else if (t.d()) {
                cVar.a(new f());
                return;
            }
        }
        cVar.a(new k());
    }
}
