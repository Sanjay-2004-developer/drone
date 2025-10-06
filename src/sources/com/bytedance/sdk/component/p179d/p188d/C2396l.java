package com.bytedance.sdk.component.p179d.p188d;

import com.bytedance.sdk.component.p179d.p182c.C2375c;

/* compiled from: RawCacheVisitor.java */
/* renamed from: com.bytedance.sdk.component.d.d.l */
/* loaded from: classes2.dex */
public class C2396l extends AbstractC2385a {
    @Override // com.bytedance.sdk.component.p179d.p188d.InterfaceC2393i
    /* renamed from: a */
    public String mo12738a() {
        return "raw_cache";
    }

    @Override // com.bytedance.sdk.component.p179d.p188d.InterfaceC2393i
    /* renamed from: a */
    public void mo12739a(C2375c c2375c) {
        byte[] a2 = c2375c.m12636s().m12727b(c2375c.m12637t()).mo12481a(c2375c.m12627j());
        if (a2 == null) {
            c2375c.m12617a(new C2390f());
        } else {
            c2375c.m12617a(new C2386b(a2, null));
        }
    }
}
