package com.bykv.p106vk.openvk.preload.p127a.p129b.p130a;

import com.bykv.p106vk.openvk.preload.p127a.AbstractC1999t;
import com.bykv.p106vk.openvk.preload.p127a.C1985f;
import com.bykv.p106vk.openvk.preload.p127a.InterfaceC2000u;
import com.bykv.p106vk.openvk.preload.p127a.p129b.C1963b;
import com.bykv.p106vk.openvk.preload.p127a.p133c.C1978a;
import com.bykv.p106vk.openvk.preload.p127a.p134d.C1980a;
import com.bykv.p106vk.openvk.preload.p127a.p134d.C1982c;
import com.bykv.p106vk.openvk.preload.p127a.p134d.EnumC1981b;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.ArrayList;

/* compiled from: ArrayTypeAdapter.java */
/* renamed from: com.bykv.vk.openvk.preload.a.b.a.a */
/* loaded from: classes.dex */
public final class C1948a<E> extends AbstractC1999t<Object> {

    /* renamed from: a */
    public static final InterfaceC2000u f6208a = new InterfaceC2000u() { // from class: com.bykv.vk.openvk.preload.a.b.a.a.1
        @Override // com.bykv.p106vk.openvk.preload.p127a.InterfaceC2000u
        /* renamed from: a */
        public final <T> AbstractC1999t<T> mo10730a(C1985f c1985f, C1978a<T> c1978a) {
            Type type = c1978a.f6428c;
            if (!(type instanceof GenericArrayType) && (!(type instanceof Class) || !((Class) type).isArray())) {
                return null;
            }
            Type m10805d = C1963b.m10805d(type);
            return new C1948a(c1985f, c1985f.m10892a((C1978a) C1978a.m10851a(m10805d)), C1963b.m10801b(m10805d));
        }
    };

    /* renamed from: b */
    private final Class<E> f6209b;

    /* renamed from: c */
    private final AbstractC1999t<E> f6210c;

    public C1948a(C1985f c1985f, AbstractC1999t<E> abstractC1999t, Class<E> cls) {
        this.f6210c = new C1961m(c1985f, abstractC1999t, cls);
        this.f6209b = cls;
    }

    @Override // com.bykv.p106vk.openvk.preload.p127a.AbstractC1999t
    /* renamed from: a */
    public final Object mo10716a(C1980a c1980a) throws IOException {
        if (c1980a.mo10746f() == EnumC1981b.NULL) {
            c1980a.mo10751k();
            return null;
        }
        ArrayList arrayList = new ArrayList();
        c1980a.mo10739a();
        while (c1980a.mo10745e()) {
            arrayList.add(this.f6210c.mo10716a(c1980a));
        }
        c1980a.mo10742b();
        int size = arrayList.size();
        Object newInstance = Array.newInstance((Class<?>) this.f6209b, size);
        for (int i2 = 0; i2 < size; i2++) {
            Array.set(newInstance, i2, arrayList.get(i2));
        }
        return newInstance;
    }

    @Override // com.bykv.p106vk.openvk.preload.p127a.AbstractC1999t
    /* renamed from: a */
    public final void mo10717a(C1982c c1982c, Object obj) throws IOException {
        if (obj == null) {
            c1982c.mo10769e();
            return;
        }
        c1982c.mo10759a();
        int length = Array.getLength(obj);
        for (int i2 = 0; i2 < length; i2++) {
            this.f6210c.mo10717a(c1982c, Array.get(obj, i2));
        }
        c1982c.mo10765b();
    }
}
