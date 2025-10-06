package com.bytedance.sdk.component.p179d.p188d;

import com.bytedance.sdk.component.p179d.InterfaceC2408o;
import com.bytedance.sdk.component.p179d.p182c.C2360a;
import com.bytedance.sdk.component.p179d.p182c.C2375c;
import com.ironsource.sdk.constants.C7198a;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: FailVisitor.java */
/* renamed from: com.bytedance.sdk.component.d.d.h */
/* loaded from: classes2.dex */
public class C2392h extends AbstractC2385a {

    /* renamed from: a */
    private Throwable f8242a;

    /* renamed from: b */
    private int f8243b;

    /* renamed from: c */
    private String f8244c;

    @Override // com.bytedance.sdk.component.p179d.p188d.InterfaceC2393i
    /* renamed from: a */
    public String mo12738a() {
        return C7198a.h.f17621t;
    }

    public C2392h(int i2, String str, Throwable th) {
        this.f8243b = i2;
        this.f8244c = str;
        this.f8242a = th;
    }

    @Override // com.bytedance.sdk.component.p179d.p188d.InterfaceC2393i
    /* renamed from: a */
    public void mo12739a(C2375c c2375c) {
        c2375c.m12613a(new C2360a(this.f8243b, this.f8244c, this.f8242a));
        String m12639v = c2375c.m12639v();
        Map<String, List<C2375c>> m12734g = c2375c.m12636s().m12734g();
        List<C2375c> list = m12734g.get(m12639v);
        if (list == null) {
            m12743b(c2375c);
            return;
        }
        synchronized (list) {
            Iterator<C2375c> it = list.iterator();
            while (it.hasNext()) {
                m12743b(it.next());
            }
            list.clear();
            m12734g.remove(m12639v);
        }
    }

    /* renamed from: b */
    private void m12743b(C2375c c2375c) {
        InterfaceC2408o m12626i = c2375c.m12626i();
        if (m12626i != null) {
            m12626i.mo12075a(this.f8243b, this.f8244c, this.f8242a);
        }
    }
}
