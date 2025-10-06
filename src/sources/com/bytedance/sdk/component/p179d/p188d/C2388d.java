package com.bytedance.sdk.component.p179d.p188d;

import com.bytedance.sdk.component.p179d.InterfaceC2353b;
import com.bytedance.sdk.component.p179d.p182c.C2375c;

/* compiled from: CachePolicyVisitor.java */
/* renamed from: com.bytedance.sdk.component.d.d.d */
/* loaded from: classes2.dex */
public class C2388d extends AbstractC2385a {
    @Override // com.bytedance.sdk.component.p179d.p188d.InterfaceC2393i
    /* renamed from: a */
    public String mo12738a() {
        return "cache_policy";
    }

    @Override // com.bytedance.sdk.component.p179d.p188d.InterfaceC2393i
    /* renamed from: a */
    public void mo12739a(C2375c c2375c) {
        InterfaceC2353b m12637t = c2375c.m12637t();
        if (m12637t != null) {
            if (m12637t.mo12491c()) {
                c2375c.m12617a(new C2394j());
                return;
            } else if (m12637t.mo12492d()) {
                c2375c.m12617a(new C2390f());
                return;
            }
        }
        c2375c.m12617a(new C2395k());
    }
}
