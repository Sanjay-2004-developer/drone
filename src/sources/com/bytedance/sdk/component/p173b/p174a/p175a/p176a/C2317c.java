package com.bytedance.sdk.component.p173b.p174a.p175a.p176a;

import android.text.TextUtils;
import com.bytedance.sdk.component.p173b.p174a.AbstractC2333d;
import com.bytedance.sdk.component.p173b.p174a.AbstractC2340k;
import com.bytedance.sdk.component.p173b.p174a.AbstractC2342m;
import com.bytedance.sdk.component.p173b.p174a.InterfaceC2322b;

/* compiled from: NetClient.java */
/* renamed from: com.bytedance.sdk.component.b.a.a.a.c */
/* loaded from: classes2.dex */
public class C2317c extends AbstractC2340k {

    /* renamed from: h */
    public C2318d f7922h;

    public C2317c(AbstractC2340k.a aVar) {
        super(aVar);
        this.f7922h = new C2318d();
    }

    @Override // com.bytedance.sdk.component.p173b.p174a.AbstractC2340k
    /* renamed from: a */
    public AbstractC2333d mo12317a() {
        return this.f7922h;
    }

    @Override // com.bytedance.sdk.component.p173b.p174a.AbstractC2340k
    /* renamed from: a */
    public InterfaceC2322b mo12316a(AbstractC2342m abstractC2342m) {
        abstractC2342m.m12441a(this);
        if (abstractC2342m == null || abstractC2342m.mo12442b() == null || abstractC2342m.mo12442b().m12405a() == null || TextUtils.isEmpty(abstractC2342m.mo12442b().m12405a().toString())) {
            return null;
        }
        C2315a c2315a = new C2315a(abstractC2342m, this.f7922h);
        this.f7922h.mo12321c().add(c2315a);
        return c2315a;
    }
}
