package com.bytedance.sdk.component.p173b.p174a.p175a.p176a;

import com.bytedance.sdk.component.p173b.p174a.AbstractC2342m;
import com.bytedance.sdk.component.p173b.p174a.AbstractC2344o;
import com.bytedance.sdk.component.p173b.p174a.InterfaceC2337h;
import java.io.IOException;
import java.util.List;

/* compiled from: NetChain.java */
/* renamed from: com.bytedance.sdk.component.b.a.a.a.b */
/* loaded from: classes2.dex */
public class C2316b implements InterfaceC2337h.a {

    /* renamed from: a */
    List<InterfaceC2337h> f7919a;

    /* renamed from: b */
    AbstractC2342m f7920b;

    /* renamed from: c */
    int f7921c = 0;

    C2316b(List<InterfaceC2337h> list, AbstractC2342m abstractC2342m) {
        this.f7919a = list;
        this.f7920b = abstractC2342m;
    }

    @Override // com.bytedance.sdk.component.p173b.p174a.InterfaceC2337h.a
    /* renamed from: a */
    public AbstractC2342m mo12314a() {
        return this.f7920b;
    }

    @Override // com.bytedance.sdk.component.p173b.p174a.InterfaceC2337h.a
    /* renamed from: a */
    public AbstractC2344o mo12315a(AbstractC2342m abstractC2342m) throws IOException {
        this.f7920b = abstractC2342m;
        int i2 = this.f7921c + 1;
        this.f7921c = i2;
        if (i2 >= this.f7919a.size()) {
            return null;
        }
        return this.f7919a.get(this.f7921c).mo12313a(this);
    }
}
