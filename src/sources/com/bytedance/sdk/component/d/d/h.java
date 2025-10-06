package com.bytedance.sdk.component.d.d;

import com.bytedance.sdk.component.d.o;
import com.ironsource.sdk.constants.a;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: FailVisitor.java */
/* loaded from: classes2.dex */
public class h extends a {

    /* renamed from: a, reason: collision with root package name */
    private Throwable f3586a;

    /* renamed from: b, reason: collision with root package name */
    private int f3587b;

    /* renamed from: c, reason: collision with root package name */
    private String f3588c;

    @Override // com.bytedance.sdk.component.d.d.i
    public String a() {
        return a.h.t;
    }

    public h(int i2, String str, Throwable th) {
        this.f3587b = i2;
        this.f3588c = str;
        this.f3586a = th;
    }

    @Override // com.bytedance.sdk.component.d.d.i
    public void a(com.bytedance.sdk.component.d.c.c cVar) {
        cVar.a(new com.bytedance.sdk.component.d.c.a(this.f3587b, this.f3588c, this.f3586a));
        String v = cVar.v();
        Map<String, List<com.bytedance.sdk.component.d.c.c>> g2 = cVar.s().g();
        List<com.bytedance.sdk.component.d.c.c> list = g2.get(v);
        if (list == null) {
            b(cVar);
            return;
        }
        synchronized (list) {
            Iterator<com.bytedance.sdk.component.d.c.c> it = list.iterator();
            while (it.hasNext()) {
                b(it.next());
            }
            list.clear();
            g2.remove(v);
        }
    }

    private void b(com.bytedance.sdk.component.d.c.c cVar) {
        o i2 = cVar.i();
        if (i2 != null) {
            i2.a(this.f3587b, this.f3588c, this.f3586a);
        }
    }
}
