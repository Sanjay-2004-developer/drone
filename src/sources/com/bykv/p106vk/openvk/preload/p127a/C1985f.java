package com.bykv.p106vk.openvk.preload.p127a;

import com.bykv.p106vk.openvk.preload.p127a.p129b.C1967c;
import com.bykv.p106vk.openvk.preload.p127a.p129b.C1968d;
import com.bykv.p106vk.openvk.preload.p127a.p129b.C1975k;
import com.bykv.p106vk.openvk.preload.p127a.p129b.p130a.C1948a;
import com.bykv.p106vk.openvk.preload.p127a.p129b.p130a.C1950b;
import com.bykv.p106vk.openvk.preload.p127a.p129b.p130a.C1951c;
import com.bykv.p106vk.openvk.preload.p127a.p129b.p130a.C1952d;
import com.bykv.p106vk.openvk.preload.p127a.p129b.p130a.C1955g;
import com.bykv.p106vk.openvk.preload.p127a.p129b.p130a.C1956h;
import com.bykv.p106vk.openvk.preload.p127a.p129b.p130a.C1957i;
import com.bykv.p106vk.openvk.preload.p127a.p129b.p130a.C1958j;
import com.bykv.p106vk.openvk.preload.p127a.p129b.p130a.C1959k;
import com.bykv.p106vk.openvk.preload.p127a.p129b.p130a.C1962n;
import com.bykv.p106vk.openvk.preload.p127a.p133c.C1978a;
import com.bykv.p106vk.openvk.preload.p127a.p134d.C1980a;
import com.bykv.p106vk.openvk.preload.p127a.p134d.C1982c;
import com.bykv.p106vk.openvk.preload.p127a.p134d.C1983d;
import com.bykv.p106vk.openvk.preload.p127a.p134d.EnumC1981b;
import java.io.EOFException;
import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;

/* compiled from: Gson.java */
/* renamed from: com.bykv.vk.openvk.preload.a.f */
/* loaded from: classes.dex */
public final class C1985f {

    /* renamed from: r */
    private static final C1978a<?> f6474r = C1978a.m10850a(Object.class);

    /* renamed from: a */
    final List<InterfaceC2000u> f6475a;

    /* renamed from: b */
    final C1968d f6476b;

    /* renamed from: c */
    final InterfaceC1984e f6477c;

    /* renamed from: d */
    final Map<Type, InterfaceC1987h<?>> f6478d;

    /* renamed from: e */
    final boolean f6479e;

    /* renamed from: f */
    final boolean f6480f;

    /* renamed from: g */
    final boolean f6481g;

    /* renamed from: h */
    final boolean f6482h;

    /* renamed from: i */
    final boolean f6483i;

    /* renamed from: j */
    public final boolean f6484j;

    /* renamed from: k */
    final boolean f6485k;

    /* renamed from: l */
    final String f6486l;

    /* renamed from: m */
    final int f6487m;

    /* renamed from: n */
    final int f6488n;

    /* renamed from: o */
    final EnumC1998s f6489o;

    /* renamed from: p */
    final List<InterfaceC2000u> f6490p;

    /* renamed from: q */
    final List<InterfaceC2000u> f6491q;

    /* renamed from: s */
    private final ThreadLocal<Map<C1978a<?>, a<?>>> f6492s;

    /* renamed from: t */
    private final Map<C1978a<?>, AbstractC1999t<?>> f6493t;

    /* renamed from: u */
    private final C1967c f6494u;

    /* renamed from: v */
    private final C1952d f6495v;

    public C1985f() {
        this(C1968d.f6377a, EnumC1979d.IDENTITY, Collections.emptyMap(), false, false, false, true, false, false, false, EnumC1998s.DEFAULT, null, 2, 2, Collections.emptyList(), Collections.emptyList(), Collections.emptyList());
    }

    public C1985f(C1968d c1968d, InterfaceC1984e interfaceC1984e, Map<Type, InterfaceC1987h<?>> map, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, EnumC1998s enumC1998s, String str, int i2, int i3, List<InterfaceC2000u> list, List<InterfaceC2000u> list2, List<InterfaceC2000u> list3) {
        final AbstractC1999t<Number> abstractC1999t;
        AbstractC1999t<Number> abstractC1999t2;
        AbstractC1999t<Number> abstractC1999t3;
        this.f6492s = new ThreadLocal<>();
        this.f6493t = new ConcurrentHashMap();
        this.f6476b = c1968d;
        this.f6477c = interfaceC1984e;
        this.f6478d = map;
        C1967c c1967c = new C1967c(map);
        this.f6494u = c1967c;
        this.f6479e = z;
        this.f6480f = z2;
        this.f6481g = z3;
        this.f6482h = z4;
        this.f6483i = z5;
        this.f6484j = z6;
        this.f6485k = z7;
        this.f6489o = enumC1998s;
        this.f6486l = str;
        this.f6487m = i2;
        this.f6488n = i3;
        this.f6490p = list;
        this.f6491q = list2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(C1962n.f6294Y);
        arrayList.add(C1956h.f6235a);
        arrayList.add(c1968d);
        arrayList.addAll(list3);
        arrayList.add(C1962n.f6273D);
        arrayList.add(C1962n.f6308m);
        arrayList.add(C1962n.f6302g);
        arrayList.add(C1962n.f6304i);
        arrayList.add(C1962n.f6306k);
        if (enumC1998s == EnumC1998s.DEFAULT) {
            abstractC1999t = C1962n.f6315t;
        } else {
            abstractC1999t = new AbstractC1999t<Number>() { // from class: com.bykv.vk.openvk.preload.a.f.3
                @Override // com.bykv.p106vk.openvk.preload.p127a.AbstractC1999t
                /* renamed from: a */
                public final /* synthetic */ void mo10717a(C1982c c1982c, Number number) throws IOException {
                    Number number2 = number;
                    if (number2 == null) {
                        c1982c.mo10769e();
                    } else {
                        c1982c.mo10766b(number2.toString());
                    }
                }

                @Override // com.bykv.p106vk.openvk.preload.p127a.AbstractC1999t
                /* renamed from: a */
                public final /* synthetic */ Number mo10716a(C1980a c1980a) throws IOException {
                    if (c1980a.mo10746f() == EnumC1981b.NULL) {
                        c1980a.mo10751k();
                        return null;
                    }
                    return Long.valueOf(c1980a.mo10753m());
                }
            };
        }
        arrayList.add(C1962n.m10781a(Long.TYPE, Long.class, abstractC1999t));
        Class cls = Double.TYPE;
        if (z7) {
            abstractC1999t2 = C1962n.f6317v;
        } else {
            abstractC1999t2 = new AbstractC1999t<Number>() { // from class: com.bykv.vk.openvk.preload.a.f.1
                @Override // com.bykv.p106vk.openvk.preload.p127a.AbstractC1999t
                /* renamed from: a */
                public final /* synthetic */ void mo10717a(C1982c c1982c, Number number) throws IOException {
                    Number number2 = number;
                    if (number2 == null) {
                        c1982c.mo10769e();
                    } else {
                        C1985f.m10886a(number2.doubleValue());
                        c1982c.mo10762a(number2);
                    }
                }

                @Override // com.bykv.p106vk.openvk.preload.p127a.AbstractC1999t
                /* renamed from: a */
                public final /* synthetic */ Number mo10716a(C1980a c1980a) throws IOException {
                    if (c1980a.mo10746f() == EnumC1981b.NULL) {
                        c1980a.mo10751k();
                        return null;
                    }
                    return Double.valueOf(c1980a.mo10752l());
                }
            };
        }
        arrayList.add(C1962n.m10781a(cls, Double.class, abstractC1999t2));
        Class cls2 = Float.TYPE;
        if (z7) {
            abstractC1999t3 = C1962n.f6316u;
        } else {
            abstractC1999t3 = new AbstractC1999t<Number>() { // from class: com.bykv.vk.openvk.preload.a.f.2
                @Override // com.bykv.p106vk.openvk.preload.p127a.AbstractC1999t
                /* renamed from: a */
                public final /* synthetic */ void mo10717a(C1982c c1982c, Number number) throws IOException {
                    Number number2 = number;
                    if (number2 == null) {
                        c1982c.mo10769e();
                    } else {
                        C1985f.m10886a(number2.floatValue());
                        c1982c.mo10762a(number2);
                    }
                }

                @Override // com.bykv.p106vk.openvk.preload.p127a.AbstractC1999t
                /* renamed from: a */
                public final /* synthetic */ Number mo10716a(C1980a c1980a) throws IOException {
                    if (c1980a.mo10746f() == EnumC1981b.NULL) {
                        c1980a.mo10751k();
                        return null;
                    }
                    return Float.valueOf((float) c1980a.mo10752l());
                }
            };
        }
        arrayList.add(C1962n.m10781a(cls2, Float.class, abstractC1999t3));
        arrayList.add(C1962n.f6319x);
        arrayList.add(C1962n.f6310o);
        arrayList.add(C1962n.f6312q);
        arrayList.add(C1962n.m10780a(AtomicLong.class, new AbstractC1999t<AtomicLong>() { // from class: com.bykv.vk.openvk.preload.a.f.4
            @Override // com.bykv.p106vk.openvk.preload.p127a.AbstractC1999t
            /* renamed from: a */
            public final /* synthetic */ void mo10717a(C1982c c1982c, AtomicLong atomicLong) throws IOException {
                AbstractC1999t.this.mo10717a(c1982c, Long.valueOf(atomicLong.get()));
            }

            @Override // com.bykv.p106vk.openvk.preload.p127a.AbstractC1999t
            /* renamed from: a */
            public final /* synthetic */ AtomicLong mo10716a(C1980a c1980a) throws IOException {
                return new AtomicLong(((Number) AbstractC1999t.this.mo10716a(c1980a)).longValue());
            }
        }.m10912a()));
        arrayList.add(C1962n.m10780a(AtomicLongArray.class, new AbstractC1999t<AtomicLongArray>() { // from class: com.bykv.vk.openvk.preload.a.f.5
            @Override // com.bykv.p106vk.openvk.preload.p127a.AbstractC1999t
            /* renamed from: a */
            public final /* synthetic */ void mo10717a(C1982c c1982c, AtomicLongArray atomicLongArray) throws IOException {
                AtomicLongArray atomicLongArray2 = atomicLongArray;
                c1982c.mo10759a();
                int length = atomicLongArray2.length();
                for (int i4 = 0; i4 < length; i4++) {
                    AbstractC1999t.this.mo10717a(c1982c, Long.valueOf(atomicLongArray2.get(i4)));
                }
                c1982c.mo10765b();
            }

            @Override // com.bykv.p106vk.openvk.preload.p127a.AbstractC1999t
            /* renamed from: a */
            public final /* synthetic */ AtomicLongArray mo10716a(C1980a c1980a) throws IOException {
                ArrayList arrayList2 = new ArrayList();
                c1980a.mo10739a();
                while (c1980a.mo10745e()) {
                    arrayList2.add(Long.valueOf(((Number) AbstractC1999t.this.mo10716a(c1980a)).longValue()));
                }
                c1980a.mo10742b();
                int size = arrayList2.size();
                AtomicLongArray atomicLongArray = new AtomicLongArray(size);
                for (int i4 = 0; i4 < size; i4++) {
                    atomicLongArray.set(i4, ((Long) arrayList2.get(i4)).longValue());
                }
                return atomicLongArray;
            }
        }.m10912a()));
        arrayList.add(C1962n.f6314s);
        arrayList.add(C1962n.f6321z);
        arrayList.add(C1962n.f6275F);
        arrayList.add(C1962n.f6277H);
        arrayList.add(C1962n.m10780a(BigDecimal.class, C1962n.f6271B));
        arrayList.add(C1962n.m10780a(BigInteger.class, C1962n.f6272C));
        arrayList.add(C1962n.f6279J);
        arrayList.add(C1962n.f6281L);
        arrayList.add(C1962n.f6285P);
        arrayList.add(C1962n.f6287R);
        arrayList.add(C1962n.f6292W);
        arrayList.add(C1962n.f6283N);
        arrayList.add(C1962n.f6299d);
        arrayList.add(C1951c.f6215a);
        arrayList.add(C1962n.f6290U);
        arrayList.add(C1959k.f6257a);
        arrayList.add(C1958j.f6255a);
        arrayList.add(C1962n.f6288S);
        arrayList.add(C1948a.f6208a);
        arrayList.add(C1962n.f6297b);
        arrayList.add(new C1950b(c1967c));
        arrayList.add(new C1955g(c1967c, z2));
        C1952d c1952d = new C1952d(c1967c);
        this.f6495v = c1952d;
        arrayList.add(c1952d);
        arrayList.add(C1962n.f6295Z);
        arrayList.add(new C1957i(c1967c, interfaceC1984e, c1968d, c1952d));
        this.f6475a = Collections.unmodifiableList(arrayList);
    }

    /* renamed from: a */
    static void m10886a(double d2) {
        if (Double.isNaN(d2) || Double.isInfinite(d2)) {
            throw new IllegalArgumentException(d2 + " is not a valid double value as per JSON specification. To override this behavior, use GsonBuilder.serializeSpecialFloatingPointValues() method.");
        }
    }

    /* renamed from: a */
    public final <T> AbstractC1999t<T> m10892a(C1978a<T> c1978a) {
        boolean z;
        AbstractC1999t<T> abstractC1999t = (AbstractC1999t) this.f6493t.get(c1978a == null ? f6474r : c1978a);
        if (abstractC1999t != null) {
            return abstractC1999t;
        }
        Map<C1978a<?>, a<?>> map = this.f6492s.get();
        if (map == null) {
            map = new HashMap<>();
            this.f6492s.set(map);
            z = true;
        } else {
            z = false;
        }
        a<?> aVar = map.get(c1978a);
        if (aVar != null) {
            return aVar;
        }
        try {
            a<?> aVar2 = new a<>();
            map.put(c1978a, aVar2);
            Iterator<InterfaceC2000u> it = this.f6475a.iterator();
            while (it.hasNext()) {
                AbstractC1999t<T> mo10730a = it.next().mo10730a(this, c1978a);
                if (mo10730a != null) {
                    if (aVar2.f6500a != null) {
                        throw new AssertionError();
                    }
                    aVar2.f6500a = mo10730a;
                    this.f6493t.put(c1978a, mo10730a);
                    return mo10730a;
                }
            }
            throw new IllegalArgumentException("GSON (pangle-v3200) cannot handle ".concat(String.valueOf(c1978a)));
        } finally {
            map.remove(c1978a);
            if (z) {
                this.f6492s.remove();
            }
        }
    }

    /* renamed from: a */
    public final <T> AbstractC1999t<T> m10893a(InterfaceC2000u interfaceC2000u, C1978a<T> c1978a) {
        if (!this.f6475a.contains(interfaceC2000u)) {
            interfaceC2000u = this.f6495v;
        }
        boolean z = false;
        for (InterfaceC2000u interfaceC2000u2 : this.f6475a) {
            if (z) {
                AbstractC1999t<T> mo10730a = interfaceC2000u2.mo10730a(this, c1978a);
                if (mo10730a != null) {
                    return mo10730a;
                }
            } else if (interfaceC2000u2 == interfaceC2000u) {
                z = true;
            }
        }
        throw new IllegalArgumentException("GSON cannot serialize ".concat(String.valueOf(c1978a)));
    }

    /* renamed from: a */
    public final <T> AbstractC1999t<T> m10894a(Class<T> cls) {
        return m10892a((C1978a) C1978a.m10850a((Class) cls));
    }

    /* renamed from: a */
    public final String m10896a(Object obj) {
        if (obj == null) {
            return m10884a((AbstractC1990k) C1992m.f6518a);
        }
        return m10885a(obj, obj.getClass());
    }

    /* renamed from: a */
    private String m10885a(Object obj, Type type) {
        StringWriter stringWriter = new StringWriter();
        m10891a(obj, type, stringWriter);
        return stringWriter.toString();
    }

    /* renamed from: a */
    private void m10891a(Object obj, Type type, Appendable appendable) throws C1991l {
        try {
            m10890a(obj, type, m10883a(C1975k.m10845a(appendable)));
        } catch (IOException e2) {
            throw new C1991l(e2);
        }
    }

    /* renamed from: a */
    private void m10890a(Object obj, Type type, C1982c c1982c) throws C1991l {
        AbstractC1999t m10892a = m10892a((C1978a) C1978a.m10851a(type));
        boolean z = c1982c.f6465c;
        c1982c.f6465c = true;
        boolean z2 = c1982c.f6466d;
        c1982c.f6466d = this.f6482h;
        boolean z3 = c1982c.f6467e;
        c1982c.f6467e = this.f6479e;
        try {
            try {
                try {
                    m10892a.mo10717a(c1982c, obj);
                } catch (IOException e2) {
                    throw new C1991l(e2);
                }
            } catch (AssertionError e3) {
                AssertionError assertionError = new AssertionError("AssertionError (GSON pangle-v3200): " + e3.getMessage());
                assertionError.initCause(e3);
                throw assertionError;
            }
        } finally {
            c1982c.f6465c = z;
            c1982c.f6466d = z2;
            c1982c.f6467e = z3;
        }
    }

    /* renamed from: a */
    private String m10884a(AbstractC1990k abstractC1990k) {
        StringWriter stringWriter = new StringWriter();
        m10888a(abstractC1990k, stringWriter);
        return stringWriter.toString();
    }

    /* renamed from: a */
    private void m10888a(AbstractC1990k abstractC1990k, Appendable appendable) throws C1991l {
        try {
            m10887a(abstractC1990k, m10883a(C1975k.m10845a(appendable)));
        } catch (IOException e2) {
            throw new C1991l(e2);
        }
    }

    /* renamed from: a */
    private C1982c m10883a(Writer writer) throws IOException {
        if (this.f6481g) {
            writer.write(")]}'\n");
        }
        C1982c c1982c = new C1982c(writer);
        if (this.f6483i) {
            c1982c.m10882c("  ");
        }
        c1982c.f6467e = this.f6479e;
        return c1982c;
    }

    /* renamed from: a */
    public static void m10889a(Object obj, C1980a c1980a) {
        if (obj != null) {
            try {
                if (c1980a.mo10746f() == EnumC1981b.END_DOCUMENT) {
                } else {
                    throw new C1991l("JSON document was not fully consumed.");
                }
            } catch (C1983d e2) {
                throw new C1997r(e2);
            } catch (IOException e3) {
                throw new C1991l(e3);
            }
        }
    }

    /* compiled from: Gson.java */
    /* renamed from: com.bykv.vk.openvk.preload.a.f$a */
    static class a<T> extends AbstractC1999t<T> {

        /* renamed from: a */
        AbstractC1999t<T> f6500a;

        a() {
        }

        @Override // com.bykv.p106vk.openvk.preload.p127a.AbstractC1999t
        /* renamed from: a */
        public final T mo10716a(C1980a c1980a) throws IOException {
            AbstractC1999t<T> abstractC1999t = this.f6500a;
            if (abstractC1999t == null) {
                throw new IllegalStateException();
            }
            return abstractC1999t.mo10716a(c1980a);
        }

        @Override // com.bykv.p106vk.openvk.preload.p127a.AbstractC1999t
        /* renamed from: a */
        public final void mo10717a(C1982c c1982c, T t) throws IOException {
            AbstractC1999t<T> abstractC1999t = this.f6500a;
            if (abstractC1999t == null) {
                throw new IllegalStateException();
            }
            abstractC1999t.mo10717a(c1982c, t);
        }
    }

    public final String toString() {
        return "{serializeNulls:" + this.f6479e + ",factories:" + this.f6475a + ",instanceCreators:" + this.f6494u + "}";
    }

    /* renamed from: a */
    private void m10887a(AbstractC1990k abstractC1990k, C1982c c1982c) throws C1991l {
        boolean z = c1982c.f6465c;
        c1982c.f6465c = true;
        boolean z2 = c1982c.f6466d;
        c1982c.f6466d = this.f6482h;
        boolean z3 = c1982c.f6467e;
        c1982c.f6467e = this.f6479e;
        try {
            try {
                C1975k.m10846a(abstractC1990k, c1982c);
            } catch (IOException e2) {
                throw new C1991l(e2);
            } catch (AssertionError e3) {
                AssertionError assertionError = new AssertionError("AssertionError (GSON pangle-v3200): " + e3.getMessage());
                assertionError.initCause(e3);
                throw assertionError;
            }
        } finally {
            c1982c.f6465c = z;
            c1982c.f6466d = z2;
            c1982c.f6467e = z3;
        }
    }

    /* renamed from: a */
    public final <T> T m10895a(C1980a c1980a, Type type) throws C1991l, C1997r {
        boolean z = c1980a.f6437a;
        boolean z2 = true;
        c1980a.f6437a = true;
        try {
            try {
                try {
                    c1980a.mo10746f();
                    z2 = false;
                    return m10892a((C1978a) C1978a.m10851a(type)).mo10716a(c1980a);
                } catch (EOFException e2) {
                    if (!z2) {
                        throw new C1997r(e2);
                    }
                    c1980a.f6437a = z;
                    return null;
                } catch (AssertionError e3) {
                    AssertionError assertionError = new AssertionError("AssertionError (GSON pangle-v3200): " + e3.getMessage());
                    assertionError.initCause(e3);
                    throw assertionError;
                }
            } catch (IOException e4) {
                throw new C1997r(e4);
            } catch (IllegalStateException e5) {
                throw new C1997r(e5);
            }
        } finally {
            c1980a.f6437a = z;
        }
    }
}
