package com.bytedance.sdk.component.f.c;

import com.bytedance.sdk.component.b.a.h;
import com.bytedance.sdk.component.b.a.m;
import com.bytedance.sdk.component.b.a.o;
import java.io.IOException;

/* compiled from: TncHostInterceptor.java */
/* loaded from: classes2.dex */
public class f implements h {

    /* renamed from: a, reason: collision with root package name */
    private int f3933a;

    public void a(int i2) {
        this.f3933a = i2;
    }

    @Override // com.bytedance.sdk.component.b.a.h
    public o a(h.a aVar) throws IOException {
        IOException iOException;
        m a2 = aVar.a();
        if (g.a().a(this.f3933a).b() != null) {
            g.a().a(this.f3933a).b().e();
        }
        String gVar = a2.b().toString();
        String a3 = g.a().a(this.f3933a).a(gVar);
        if (!gVar.equals(a3)) {
            a2 = a2.g().a(a3).b();
        }
        o oVar = null;
        try {
            iOException = null;
            oVar = aVar.a(a2);
        } catch (Exception e2) {
            iOException = new IOException(e2.getMessage());
            g.a().a(this.f3933a).a(a2, e2);
        }
        g.a().a(this.f3933a).a(a2, oVar);
        if (iOException == null) {
            return oVar == null ? aVar.a(a2) : oVar;
        }
        throw iOException;
    }
}
