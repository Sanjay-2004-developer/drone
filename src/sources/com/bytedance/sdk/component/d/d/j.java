package com.bytedance.sdk.component.d.d;

import android.graphics.Bitmap;
import com.bytedance.sdk.component.d.q;
import com.bytedance.sdk.component.d.u;
import java.util.Collection;
import java.util.Iterator;

/* compiled from: MemoryCacheVisitor.java */
/* loaded from: classes2.dex */
public class j extends a {
    @Override // com.bytedance.sdk.component.d.d.i
    public String a() {
        return "memory_cache";
    }

    @Override // com.bytedance.sdk.component.d.d.i
    public void a(com.bytedance.sdk.component.d.c.c cVar) {
        Bitmap b2;
        u l2 = cVar.l();
        if (l2 != u.BITMAP && l2 != u.AUTO) {
            b2 = null;
        } else if (cVar.u() || cVar.t().f()) {
            b2 = b(cVar);
        } else {
            b2 = c(cVar);
        }
        if (b2 == null) {
            cVar.a(new l());
        } else {
            cVar.a(new m(b2, null, false));
        }
    }

    private Bitmap b(com.bytedance.sdk.component.d.c.c cVar) {
        Collection<q> a2 = cVar.s().a();
        Bitmap bitmap = null;
        if (a2 == null) {
            return null;
        }
        Iterator<q> it = a2.iterator();
        while (it.hasNext() && (bitmap = it.next().a(cVar.e())) == null) {
        }
        return bitmap;
    }

    private Bitmap c(com.bytedance.sdk.component.d.c.c cVar) {
        return cVar.s().a(cVar.t()).a(cVar.e());
    }
}
