package com.bytedance.sdk.component.b.a.a.a;

import com.bytedance.sdk.component.b.a.h;
import com.bytedance.sdk.component.b.a.m;
import com.bytedance.sdk.component.b.a.o;
import java.io.IOException;
import java.util.List;

/* compiled from: NetChain.java */
/* loaded from: classes2.dex */
public class b implements h.a {

    /* renamed from: a, reason: collision with root package name */
    List<h> f3277a;

    /* renamed from: b, reason: collision with root package name */
    m f3278b;

    /* renamed from: c, reason: collision with root package name */
    int f3279c = 0;

    b(List<h> list, m mVar) {
        this.f3277a = list;
        this.f3278b = mVar;
    }

    @Override // com.bytedance.sdk.component.b.a.h.a
    public m a() {
        return this.f3278b;
    }

    @Override // com.bytedance.sdk.component.b.a.h.a
    public o a(m mVar) throws IOException {
        this.f3278b = mVar;
        int i2 = this.f3279c + 1;
        this.f3279c = i2;
        if (i2 >= this.f3277a.size()) {
            return null;
        }
        return this.f3277a.get(this.f3279c).a(this);
    }
}
