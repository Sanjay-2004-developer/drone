package com.bykv.p106vk.openvk.preload.p127a.p129b.p130a;

import com.bykv.p106vk.openvk.preload.p127a.AbstractC1999t;
import com.bykv.p106vk.openvk.preload.p127a.C1985f;
import com.bykv.p106vk.openvk.preload.p127a.InterfaceC2000u;
import com.bykv.p106vk.openvk.preload.p127a.p129b.C1963b;
import com.bykv.p106vk.openvk.preload.p127a.p129b.C1967c;
import com.bykv.p106vk.openvk.preload.p127a.p129b.InterfaceC1973i;
import com.bykv.p106vk.openvk.preload.p127a.p133c.C1978a;
import com.bykv.p106vk.openvk.preload.p127a.p134d.C1980a;
import com.bykv.p106vk.openvk.preload.p127a.p134d.C1982c;
import com.bykv.p106vk.openvk.preload.p127a.p134d.EnumC1981b;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Iterator;

/* compiled from: CollectionTypeAdapterFactory.java */
/* renamed from: com.bykv.vk.openvk.preload.a.b.a.b */
/* loaded from: classes.dex */
public final class C1950b implements InterfaceC2000u {

    /* renamed from: a */
    private final C1967c f6212a;

    public C1950b(C1967c c1967c) {
        this.f6212a = c1967c;
    }

    /* compiled from: CollectionTypeAdapterFactory.java */
    /* renamed from: com.bykv.vk.openvk.preload.a.b.a.b$a */
    static final class a<E> extends AbstractC1999t<Collection<E>> {

        /* renamed from: a */
        private final AbstractC1999t<E> f6213a;

        /* renamed from: b */
        private final InterfaceC1973i<? extends Collection<E>> f6214b;

        @Override // com.bykv.p106vk.openvk.preload.p127a.AbstractC1999t
        /* renamed from: a */
        public final /* synthetic */ void mo10717a(C1982c c1982c, Object obj) throws IOException {
            Collection collection = (Collection) obj;
            if (collection == null) {
                c1982c.mo10769e();
                return;
            }
            c1982c.mo10759a();
            Iterator<E> it = collection.iterator();
            while (it.hasNext()) {
                this.f6213a.mo10717a(c1982c, it.next());
            }
            c1982c.mo10765b();
        }

        public a(C1985f c1985f, Type type, AbstractC1999t<E> abstractC1999t, InterfaceC1973i<? extends Collection<E>> interfaceC1973i) {
            this.f6213a = new C1961m(c1985f, abstractC1999t, type);
            this.f6214b = interfaceC1973i;
        }

        @Override // com.bykv.p106vk.openvk.preload.p127a.AbstractC1999t
        /* renamed from: a */
        public final /* synthetic */ Object mo10716a(C1980a c1980a) throws IOException {
            if (c1980a.mo10746f() == EnumC1981b.NULL) {
                c1980a.mo10751k();
                return null;
            }
            Collection<E> mo10815a = this.f6214b.mo10815a();
            c1980a.mo10739a();
            while (c1980a.mo10745e()) {
                mo10815a.add(this.f6213a.mo10716a(c1980a));
            }
            c1980a.mo10742b();
            return mo10815a;
        }
    }

    @Override // com.bykv.p106vk.openvk.preload.p127a.InterfaceC2000u
    /* renamed from: a */
    public final <T> AbstractC1999t<T> mo10730a(C1985f c1985f, C1978a<T> c1978a) {
        Type type = c1978a.f6428c;
        Class<? super T> cls = c1978a.f6427b;
        if (!Collection.class.isAssignableFrom(cls)) {
            return null;
        }
        Type m10796a = C1963b.m10796a(type, (Class<?>) cls);
        return new a(c1985f, m10796a, c1985f.m10892a((C1978a) C1978a.m10851a(m10796a)), this.f6212a.m10814a(c1978a));
    }
}
