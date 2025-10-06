package com.bytedance.sdk.component.p206f.p209c;

import com.bytedance.sdk.component.p173b.p174a.AbstractC2342m;
import com.bytedance.sdk.component.p173b.p174a.AbstractC2344o;
import com.bytedance.sdk.component.p173b.p174a.InterfaceC2337h;
import java.io.IOException;

/* compiled from: TncHostInterceptor.java */
/* renamed from: com.bytedance.sdk.component.f.c.f */
/* loaded from: classes2.dex */
public class C2493f implements InterfaceC2337h {

    /* renamed from: a */
    private int f8631a;

    /* renamed from: a */
    public void m13333a(int i2) {
        this.f8631a = i2;
    }

    @Override // com.bytedance.sdk.component.p173b.p174a.InterfaceC2337h
    /* renamed from: a */
    public AbstractC2344o mo12313a(InterfaceC2337h.a aVar) throws IOException {
        IOException iOException;
        AbstractC2342m mo12314a = aVar.mo12314a();
        if (C2494g.m13334a().m13336a(this.f8631a).m13326b() != null) {
            C2494g.m13334a().m13336a(this.f8631a).m13326b().m13291e();
        }
        String c2336g = mo12314a.mo12442b().toString();
        String m13320a = C2494g.m13334a().m13336a(this.f8631a).m13320a(c2336g);
        if (!c2336g.equals(m13320a)) {
            mo12314a = mo12314a.m12447g().m12454a(m13320a).m12457b();
        }
        AbstractC2344o abstractC2344o = null;
        try {
            iOException = null;
            abstractC2344o = aVar.mo12315a(mo12314a);
        } catch (Exception e2) {
            iOException = new IOException(e2.getMessage());
            C2494g.m13334a().m13336a(this.f8631a).m13323a(mo12314a, e2);
        }
        C2494g.m13334a().m13336a(this.f8631a).m13322a(mo12314a, abstractC2344o);
        if (iOException == null) {
            return abstractC2344o == null ? aVar.mo12315a(mo12314a) : abstractC2344o;
        }
        throw iOException;
    }
}
