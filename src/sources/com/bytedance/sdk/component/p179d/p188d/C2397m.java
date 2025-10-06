package com.bytedance.sdk.component.p179d.p188d;

import com.bytedance.sdk.component.p179d.InterfaceC2399f;
import com.bytedance.sdk.component.p179d.InterfaceC2408o;
import com.bytedance.sdk.component.p179d.p182c.C2375c;
import com.bytedance.sdk.component.p179d.p182c.C2379d;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: SuccessVisitor.java */
/* renamed from: com.bytedance.sdk.component.d.d.m */
/* loaded from: classes2.dex */
public class C2397m<T> extends AbstractC2385a {

    /* renamed from: a */
    private T f8251a;

    /* renamed from: b */
    private InterfaceC2399f f8252b;

    /* renamed from: c */
    private boolean f8253c;

    @Override // com.bytedance.sdk.component.p179d.p188d.InterfaceC2393i
    /* renamed from: a */
    public String mo12738a() {
        return "success";
    }

    public C2397m(T t, InterfaceC2399f interfaceC2399f, boolean z) {
        this.f8251a = t;
        this.f8252b = interfaceC2399f;
        this.f8253c = z;
    }

    @Override // com.bytedance.sdk.component.p179d.p188d.InterfaceC2393i
    /* renamed from: a */
    public void mo12739a(C2375c c2375c) {
        String m12639v = c2375c.m12639v();
        Map<String, List<C2375c>> m12734g = c2375c.m12636s().m12734g();
        List<C2375c> list = m12734g.get(m12639v);
        if (list == null) {
            m12748b(c2375c);
            return;
        }
        synchronized (list) {
            Iterator<C2375c> it = list.iterator();
            while (it.hasNext()) {
                m12748b(it.next());
            }
            list.clear();
            m12734g.remove(m12639v);
        }
    }

    /* renamed from: b */
    private Map<String, String> m12747b() {
        InterfaceC2399f interfaceC2399f = this.f8252b;
        if (interfaceC2399f != null) {
            return interfaceC2399f.mo12507e();
        }
        return null;
    }

    /* renamed from: b */
    private void m12748b(C2375c c2375c) {
        InterfaceC2408o m12626i = c2375c.m12626i();
        if (m12626i != null) {
            m12626i.mo12076a(new C2379d().m12687a(c2375c, this.f8251a, m12747b(), this.f8253c));
        }
    }
}
