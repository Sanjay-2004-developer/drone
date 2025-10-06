package com.bykv.p106vk.openvk.preload.p127a.p129b.p130a;

import com.bykv.p106vk.openvk.preload.p127a.AbstractC1999t;
import com.bykv.p106vk.openvk.preload.p127a.C1985f;
import com.bykv.p106vk.openvk.preload.p127a.p129b.p130a.C1957i;
import com.bykv.p106vk.openvk.preload.p127a.p133c.C1978a;
import com.bykv.p106vk.openvk.preload.p127a.p134d.C1980a;
import com.bykv.p106vk.openvk.preload.p127a.p134d.C1982c;
import java.io.IOException;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;

/* compiled from: TypeAdapterRuntimeTypeWrapper.java */
/* renamed from: com.bykv.vk.openvk.preload.a.b.a.m */
/* loaded from: classes.dex */
final class C1961m<T> extends AbstractC1999t<T> {

    /* renamed from: a */
    private final C1985f f6267a;

    /* renamed from: b */
    private final AbstractC1999t<T> f6268b;

    /* renamed from: c */
    private final Type f6269c;

    C1961m(C1985f c1985f, AbstractC1999t<T> abstractC1999t, Type type) {
        this.f6267a = c1985f;
        this.f6268b = abstractC1999t;
        this.f6269c = type;
    }

    @Override // com.bykv.p106vk.openvk.preload.p127a.AbstractC1999t
    /* renamed from: a */
    public final T mo10716a(C1980a c1980a) throws IOException {
        return this.f6268b.mo10716a(c1980a);
    }

    @Override // com.bykv.p106vk.openvk.preload.p127a.AbstractC1999t
    /* renamed from: a */
    public final void mo10717a(C1982c c1982c, T t) throws IOException {
        AbstractC1999t<T> abstractC1999t = this.f6268b;
        Type type = this.f6269c;
        if (t != null && (type == Object.class || (type instanceof TypeVariable) || (type instanceof Class))) {
            type = t.getClass();
        }
        if (type != this.f6269c) {
            abstractC1999t = this.f6267a.m10892a((C1978a) C1978a.m10851a(type));
            if (abstractC1999t instanceof C1957i.a) {
                AbstractC1999t<T> abstractC1999t2 = this.f6268b;
                if (!(abstractC1999t2 instanceof C1957i.a)) {
                    abstractC1999t = abstractC1999t2;
                }
            }
        }
        abstractC1999t.mo10717a(c1982c, t);
    }
}
