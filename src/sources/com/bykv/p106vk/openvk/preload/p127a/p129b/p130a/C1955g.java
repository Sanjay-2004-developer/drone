package com.bykv.p106vk.openvk.preload.p127a.p129b.p130a;

import com.bykv.p106vk.openvk.preload.p127a.AbstractC1990k;
import com.bykv.p106vk.openvk.preload.p127a.AbstractC1999t;
import com.bykv.p106vk.openvk.preload.p127a.C1985f;
import com.bykv.p106vk.openvk.preload.p127a.C1988i;
import com.bykv.p106vk.openvk.preload.p127a.C1992m;
import com.bykv.p106vk.openvk.preload.p127a.C1993n;
import com.bykv.p106vk.openvk.preload.p127a.C1995p;
import com.bykv.p106vk.openvk.preload.p127a.C1997r;
import com.bykv.p106vk.openvk.preload.p127a.InterfaceC2000u;
import com.bykv.p106vk.openvk.preload.p127a.p129b.AbstractC1970f;
import com.bykv.p106vk.openvk.preload.p127a.p129b.C1963b;
import com.bykv.p106vk.openvk.preload.p127a.p129b.C1967c;
import com.bykv.p106vk.openvk.preload.p127a.p129b.C1975k;
import com.bykv.p106vk.openvk.preload.p127a.p129b.InterfaceC1973i;
import com.bykv.p106vk.openvk.preload.p127a.p133c.C1978a;
import com.bykv.p106vk.openvk.preload.p127a.p134d.C1980a;
import com.bykv.p106vk.openvk.preload.p127a.p134d.C1982c;
import com.bykv.p106vk.openvk.preload.p127a.p134d.EnumC1981b;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Map;

/* compiled from: MapTypeAdapterFactory.java */
/* renamed from: com.bykv.vk.openvk.preload.a.b.a.g */
/* loaded from: classes.dex */
public final class C1955g implements InterfaceC2000u {

    /* renamed from: a */
    final boolean f6229a;

    /* renamed from: b */
    private final C1967c f6230b;

    public C1955g(C1967c c1967c, boolean z) {
        this.f6230b = c1967c;
        this.f6229a = z;
    }

    /* compiled from: MapTypeAdapterFactory.java */
    /* renamed from: com.bykv.vk.openvk.preload.a.b.a.g$a */
    final class a<K, V> extends AbstractC1999t<Map<K, V>> {

        /* renamed from: b */
        private final AbstractC1999t<K> f6232b;

        /* renamed from: c */
        private final AbstractC1999t<V> f6233c;

        /* renamed from: d */
        private final InterfaceC1973i<? extends Map<K, V>> f6234d;

        @Override // com.bykv.p106vk.openvk.preload.p127a.AbstractC1999t
        /* renamed from: a */
        public final /* synthetic */ void mo10717a(C1982c c1982c, Object obj) throws IOException {
            String str;
            Map map = (Map) obj;
            if (map == null) {
                c1982c.mo10769e();
                return;
            }
            if (!C1955g.this.f6229a) {
                c1982c.mo10767c();
                for (Map.Entry<K, V> entry : map.entrySet()) {
                    c1982c.mo10763a(String.valueOf(entry.getKey()));
                    this.f6233c.mo10717a(c1982c, entry.getValue());
                }
                c1982c.mo10768d();
                return;
            }
            ArrayList arrayList = new ArrayList(map.size());
            ArrayList arrayList2 = new ArrayList(map.size());
            int i2 = 0;
            boolean z = false;
            for (Map.Entry<K, V> entry2 : map.entrySet()) {
                AbstractC1990k m10911a = this.f6232b.m10911a((AbstractC1999t<K>) entry2.getKey());
                arrayList.add(m10911a);
                arrayList2.add(entry2.getValue());
                z |= (m10911a instanceof C1988i) || (m10911a instanceof C1993n);
            }
            if (z) {
                c1982c.mo10759a();
                int size = arrayList.size();
                while (i2 < size) {
                    c1982c.mo10759a();
                    C1975k.m10846a((AbstractC1990k) arrayList.get(i2), c1982c);
                    this.f6233c.mo10717a(c1982c, arrayList2.get(i2));
                    c1982c.mo10765b();
                    i2++;
                }
                c1982c.mo10765b();
                return;
            }
            c1982c.mo10767c();
            int size2 = arrayList.size();
            while (i2 < size2) {
                AbstractC1990k abstractC1990k = (AbstractC1990k) arrayList.get(i2);
                if (abstractC1990k instanceof C1995p) {
                    C1995p m10907g = abstractC1990k.m10907g();
                    if (m10907g.f6520a instanceof Number) {
                        str = String.valueOf(m10907g.mo10899a());
                    } else if (m10907g.f6520a instanceof Boolean) {
                        str = Boolean.toString(m10907g.mo10905f());
                    } else if (m10907g.f6520a instanceof String) {
                        str = m10907g.mo10901b();
                    } else {
                        throw new AssertionError();
                    }
                } else {
                    if (!(abstractC1990k instanceof C1992m)) {
                        throw new AssertionError();
                    }
                    str = "null";
                }
                c1982c.mo10763a(str);
                this.f6233c.mo10717a(c1982c, arrayList2.get(i2));
                i2++;
            }
            c1982c.mo10768d();
        }

        public a(C1985f c1985f, Type type, AbstractC1999t<K> abstractC1999t, Type type2, AbstractC1999t<V> abstractC1999t2, InterfaceC1973i<? extends Map<K, V>> interfaceC1973i) {
            this.f6232b = new C1961m(c1985f, abstractC1999t, type);
            this.f6233c = new C1961m(c1985f, abstractC1999t2, type2);
            this.f6234d = interfaceC1973i;
        }

        @Override // com.bykv.p106vk.openvk.preload.p127a.AbstractC1999t
        /* renamed from: a */
        public final /* synthetic */ Object mo10716a(C1980a c1980a) throws IOException {
            EnumC1981b mo10746f = c1980a.mo10746f();
            if (mo10746f == EnumC1981b.NULL) {
                c1980a.mo10751k();
                return null;
            }
            Map<K, V> mo10815a = this.f6234d.mo10815a();
            if (mo10746f == EnumC1981b.BEGIN_ARRAY) {
                c1980a.mo10739a();
                while (c1980a.mo10745e()) {
                    c1980a.mo10739a();
                    K mo10716a = this.f6232b.mo10716a(c1980a);
                    if (mo10815a.put(mo10716a, this.f6233c.mo10716a(c1980a)) != null) {
                        throw new C1997r("duplicate key: ".concat(String.valueOf(mo10716a)));
                    }
                    c1980a.mo10742b();
                }
                c1980a.mo10742b();
            } else {
                c1980a.mo10743c();
                while (c1980a.mo10745e()) {
                    AbstractC1970f.f6391a.mo10830a(c1980a);
                    K mo10716a2 = this.f6232b.mo10716a(c1980a);
                    if (mo10815a.put(mo10716a2, this.f6233c.mo10716a(c1980a)) != null) {
                        throw new C1997r("duplicate key: ".concat(String.valueOf(mo10716a2)));
                    }
                }
                c1980a.mo10744d();
            }
            return mo10815a;
        }
    }

    @Override // com.bykv.p106vk.openvk.preload.p127a.InterfaceC2000u
    /* renamed from: a */
    public final <T> AbstractC1999t<T> mo10730a(C1985f c1985f, C1978a<T> c1978a) {
        AbstractC1999t<Boolean> abstractC1999t;
        Type type = c1978a.f6428c;
        if (!Map.class.isAssignableFrom(c1978a.f6427b)) {
            return null;
        }
        Type[] m10803b = C1963b.m10803b(type, C1963b.m10801b(type));
        Type type2 = m10803b[0];
        if (type2 == Boolean.TYPE || type2 == Boolean.class) {
            abstractC1999t = C1962n.f6301f;
        } else {
            abstractC1999t = c1985f.m10892a((C1978a) C1978a.m10851a(type2));
        }
        AbstractC1999t<T> m10892a = c1985f.m10892a((C1978a) C1978a.m10851a(m10803b[1]));
        InterfaceC1973i<T> m10814a = this.f6230b.m10814a(c1978a);
        return new a(c1985f, m10803b[0], abstractC1999t, m10803b[1], m10892a, m10814a);
    }
}
