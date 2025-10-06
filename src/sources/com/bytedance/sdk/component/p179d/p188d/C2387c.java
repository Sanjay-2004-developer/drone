package com.bytedance.sdk.component.p179d.p188d;

import android.text.TextUtils;
import com.bytedance.sdk.component.p179d.InterfaceC2405l;
import com.bytedance.sdk.component.p179d.p182c.C2375c;

/* compiled from: CacheKeyVisitor.java */
/* renamed from: com.bytedance.sdk.component.d.d.c */
/* loaded from: classes2.dex */
public class C2387c extends AbstractC2385a {
    @Override // com.bytedance.sdk.component.p179d.p188d.InterfaceC2393i
    /* renamed from: a */
    public String mo12738a() {
        return "generate_key";
    }

    @Override // com.bytedance.sdk.component.p179d.p188d.InterfaceC2393i
    /* renamed from: a */
    public void mo12739a(C2375c c2375c) {
        if (TextUtils.isEmpty(c2375c.mo12622e())) {
            InterfaceC2405l m12732e = c2375c.m12636s().m12732e();
            c2375c.m12619b(m12732e.mo12486a(c2375c));
            c2375c.m12615a(m12732e.mo12487b(c2375c));
        }
        c2375c.m12617a(new C2391g());
    }
}
