package com.bytedance.sdk.component.d.d;

import java.util.Collection;
import java.util.Iterator;

/* compiled from: DiskCacheVisitor.java */
/* loaded from: classes2.dex */
public class f extends a {
    @Override // com.bytedance.sdk.component.d.d.i
    public String a() {
        return "disk_cache";
    }

    @Override // com.bytedance.sdk.component.d.d.i
    public void a(com.bytedance.sdk.component.d.c.c cVar) {
        byte[] a2;
        String j2 = cVar.j();
        if (cVar.u() || cVar.t().f()) {
            a2 = a(cVar, j2);
        } else {
            a2 = b(cVar, j2);
        }
        if (a2 == null) {
            cVar.a(new k());
        } else {
            cVar.a(new b(a2, null));
            cVar.s().b(cVar.t()).a(j2, a2);
        }
    }

    private byte[] a(com.bytedance.sdk.component.d.c.c cVar, String str) {
        Collection<com.bytedance.sdk.component.d.c> c2 = cVar.s().c();
        if (c2 == null) {
            return null;
        }
        Iterator<com.bytedance.sdk.component.d.c> it = c2.iterator();
        while (it.hasNext()) {
            byte[] a2 = it.next().a((com.bytedance.sdk.component.d.c) str);
            if (a2 != null) {
                return a2;
            }
        }
        return null;
    }

    private byte[] b(com.bytedance.sdk.component.d.c.c cVar, String str) {
        com.bytedance.sdk.component.d.c c2 = cVar.s().c(cVar.t());
        if (c2 == null) {
            return null;
        }
        return c2.a((com.bytedance.sdk.component.d.c) str);
    }
}
