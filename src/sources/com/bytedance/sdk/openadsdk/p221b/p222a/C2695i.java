package com.bytedance.sdk.openadsdk.p221b.p222a;

import com.bytedance.sdk.component.p189e.p190a.p203e.InterfaceC2468d;
import com.bytedance.sdk.component.p206f.C2483b;

/* compiled from: NetResponseWrapper.java */
/* renamed from: com.bytedance.sdk.openadsdk.b.a.i */
/* loaded from: classes2.dex */
class C2695i implements InterfaceC2468d {

    /* renamed from: a */
    private final C2483b f9478a;

    public C2695i(C2483b c2483b) {
        this.f9478a = c2483b;
    }

    @Override // com.bytedance.sdk.component.p189e.p190a.p203e.InterfaceC2468d
    /* renamed from: a */
    public boolean mo13110a() {
        C2483b c2483b = this.f9478a;
        if (c2483b != null) {
            return c2483b.m13229f();
        }
        return false;
    }

    @Override // com.bytedance.sdk.component.p189e.p190a.p203e.InterfaceC2468d
    /* renamed from: b */
    public int mo13111b() {
        C2483b c2483b = this.f9478a;
        if (c2483b != null) {
            return c2483b.m13221a();
        }
        return -1;
    }

    @Override // com.bytedance.sdk.component.p189e.p190a.p203e.InterfaceC2468d
    /* renamed from: c */
    public String mo13112c() {
        C2483b c2483b = this.f9478a;
        return c2483b != null ? c2483b.m13225b() : "";
    }
}
