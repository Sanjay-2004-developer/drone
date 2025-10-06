package com.bytedance.sdk.component.p179d.p188d;

import com.bytedance.sdk.component.p179d.p182c.C2375c;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* compiled from: DuplicateRequestCheckVisitor.java */
/* renamed from: com.bytedance.sdk.component.d.d.g */
/* loaded from: classes2.dex */
public class C2391g extends AbstractC2385a {
    @Override // com.bytedance.sdk.component.p179d.p188d.InterfaceC2393i
    /* renamed from: a */
    public String mo12738a() {
        return "check_duplicate";
    }

    @Override // com.bytedance.sdk.component.p179d.p188d.InterfaceC2393i
    /* renamed from: a */
    public void mo12739a(C2375c c2375c) {
        List<C2375c> list;
        String m12639v = c2375c.m12639v();
        Map<String, List<C2375c>> m12734g = c2375c.m12636s().m12734g();
        synchronized (m12734g) {
            list = m12734g.get(m12639v);
            if (list == null) {
                list = new LinkedList<>();
            }
        }
        synchronized (list) {
            list.add(c2375c);
            m12734g.put(m12639v, list);
            if (list.size() <= 1) {
                c2375c.m12617a(new C2388d());
            }
        }
    }
}
