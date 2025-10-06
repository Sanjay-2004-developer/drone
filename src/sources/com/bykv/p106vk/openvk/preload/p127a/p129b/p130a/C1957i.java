package com.bykv.p106vk.openvk.preload.p127a.p129b.p130a;

import com.bykv.p106vk.openvk.preload.p127a.AbstractC1999t;
import com.bykv.p106vk.openvk.preload.p127a.C1985f;
import com.bykv.p106vk.openvk.preload.p127a.C1997r;
import com.bykv.p106vk.openvk.preload.p127a.InterfaceC1984e;
import com.bykv.p106vk.openvk.preload.p127a.InterfaceC2000u;
import com.bykv.p106vk.openvk.preload.p127a.p128a.InterfaceC1942b;
import com.bykv.p106vk.openvk.preload.p127a.p128a.InterfaceC1943c;
import com.bykv.p106vk.openvk.preload.p127a.p129b.C1963b;
import com.bykv.p106vk.openvk.preload.p127a.p129b.C1967c;
import com.bykv.p106vk.openvk.preload.p127a.p129b.C1968d;
import com.bykv.p106vk.openvk.preload.p127a.p129b.InterfaceC1973i;
import com.bykv.p106vk.openvk.preload.p127a.p129b.p132b.AbstractC1965b;
import com.bykv.p106vk.openvk.preload.p127a.p133c.C1978a;
import com.bykv.p106vk.openvk.preload.p127a.p134d.C1980a;
import com.bykv.p106vk.openvk.preload.p127a.p134d.C1982c;
import com.bykv.p106vk.openvk.preload.p127a.p134d.EnumC1981b;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: ReflectiveTypeAdapterFactory.java */
/* renamed from: com.bykv.vk.openvk.preload.a.b.a.i */
/* loaded from: classes.dex */
public final class C1957i implements InterfaceC2000u {

    /* renamed from: a */
    private final C1967c f6238a;

    /* renamed from: b */
    private final InterfaceC1984e f6239b;

    /* renamed from: c */
    private final C1968d f6240c;

    /* renamed from: d */
    private final C1952d f6241d;

    /* renamed from: e */
    private final AbstractC1965b f6242e = AbstractC1965b.m10809a();

    public C1957i(C1967c c1967c, InterfaceC1984e interfaceC1984e, C1968d c1968d, C1952d c1952d) {
        this.f6238a = c1967c;
        this.f6239b = interfaceC1984e;
        this.f6240c = c1968d;
        this.f6241d = c1952d;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x00b1 A[RETURN] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean m10772a(java.lang.reflect.Field r9, boolean r10) {
        /*
            r8 = this;
            com.bykv.vk.openvk.preload.a.b.d r0 = r8.f6240c
            java.lang.Class r1 = r9.getType()
            boolean r1 = r0.m10823a(r1)
            r2 = 0
            r3 = 1
            if (r1 != 0) goto L17
            boolean r1 = r0.m10824a(r10)
            if (r1 == 0) goto L15
            goto L17
        L15:
            r1 = 0
            goto L18
        L17:
            r1 = 1
        L18:
            if (r1 != 0) goto Lb2
            int r1 = r0.f6379c
            int r4 = r9.getModifiers()
            r1 = r1 & r4
            if (r1 == 0) goto L26
        L23:
            r9 = 1
            goto Laf
        L26:
            double r4 = r0.f6378b
            r6 = -4616189618054758400(0xbff0000000000000, double:-1.0)
            int r1 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r1 == 0) goto L45
            java.lang.Class<com.bykv.vk.openvk.preload.a.a.d> r1 = com.bykv.p106vk.openvk.preload.p127a.p128a.InterfaceC1944d.class
            java.lang.annotation.Annotation r1 = r9.getAnnotation(r1)
            com.bykv.vk.openvk.preload.a.a.d r1 = (com.bykv.p106vk.openvk.preload.p127a.p128a.InterfaceC1944d) r1
            java.lang.Class<com.bykv.vk.openvk.preload.a.a.e> r4 = com.bykv.p106vk.openvk.preload.p127a.p128a.InterfaceC1945e.class
            java.lang.annotation.Annotation r4 = r9.getAnnotation(r4)
            com.bykv.vk.openvk.preload.a.a.e r4 = (com.bykv.p106vk.openvk.preload.p127a.p128a.InterfaceC1945e) r4
            boolean r1 = r0.m10822a(r1, r4)
            if (r1 != 0) goto L45
            goto L23
        L45:
            boolean r1 = r9.isSynthetic()
            if (r1 == 0) goto L4c
            goto L23
        L4c:
            boolean r1 = r0.f6381e
            if (r1 == 0) goto L6a
            java.lang.Class<com.bykv.vk.openvk.preload.a.a.a> r1 = com.bykv.p106vk.openvk.preload.p127a.p128a.InterfaceC1941a.class
            java.lang.annotation.Annotation r1 = r9.getAnnotation(r1)
            com.bykv.vk.openvk.preload.a.a.a r1 = (com.bykv.p106vk.openvk.preload.p127a.p128a.InterfaceC1941a) r1
            if (r1 == 0) goto L23
            if (r10 == 0) goto L63
            boolean r1 = r1.m10718a()
            if (r1 != 0) goto L6a
            goto L69
        L63:
            boolean r1 = r1.m10719b()
            if (r1 != 0) goto L6a
        L69:
            goto L23
        L6a:
            boolean r1 = r0.f6380d
            if (r1 != 0) goto L79
            java.lang.Class r1 = r9.getType()
            boolean r1 = com.bykv.p106vk.openvk.preload.p127a.p129b.C1968d.m10820c(r1)
            if (r1 == 0) goto L79
            goto L23
        L79:
            java.lang.Class r1 = r9.getType()
            boolean r1 = com.bykv.p106vk.openvk.preload.p127a.p129b.C1968d.m10819b(r1)
            if (r1 == 0) goto L84
            goto L23
        L84:
            if (r10 == 0) goto L89
            java.util.List<com.bykv.vk.openvk.preload.a.b> r10 = r0.f6382f
            goto L8b
        L89:
            java.util.List<com.bykv.vk.openvk.preload.a.b> r10 = r0.f6383g
        L8b:
            boolean r0 = r10.isEmpty()
            if (r0 != 0) goto Lae
            com.bykv.vk.openvk.preload.a.c r0 = new com.bykv.vk.openvk.preload.a.c
            r0.<init>(r9)
            java.util.Iterator r9 = r10.iterator()
        L9a:
            boolean r10 = r9.hasNext()
            if (r10 == 0) goto Lae
            java.lang.Object r10 = r9.next()
            com.bykv.vk.openvk.preload.a.b r10 = (com.bykv.p106vk.openvk.preload.p127a.InterfaceC1946b) r10
            boolean r10 = r10.m10726a()
            if (r10 == 0) goto L9a
            goto L23
        Lae:
            r9 = 0
        Laf:
            if (r9 != 0) goto Lb2
            return r3
        Lb2:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bykv.p106vk.openvk.preload.p127a.p129b.p130a.C1957i.m10772a(java.lang.reflect.Field, boolean):boolean");
    }

    /* renamed from: a */
    private List<String> m10770a(Field field) {
        InterfaceC1943c interfaceC1943c = (InterfaceC1943c) field.getAnnotation(InterfaceC1943c.class);
        if (interfaceC1943c == null) {
            return Collections.singletonList(this.f6239b.mo10854a(field));
        }
        String m10722a = interfaceC1943c.m10722a();
        String[] m10723b = interfaceC1943c.m10723b();
        if (m10723b.length == 0) {
            return Collections.singletonList(m10722a);
        }
        ArrayList arrayList = new ArrayList(m10723b.length + 1);
        arrayList.add(m10722a);
        for (String str : m10723b) {
            arrayList.add(str);
        }
        return arrayList;
    }

    /* renamed from: a */
    private Map<String, b> m10771a(final C1985f c1985f, C1978a<?> c1978a, Class<?> cls) {
        C1978a<?> c1978a2;
        int i2;
        int i3;
        Field[] fieldArr;
        Class<?> cls2;
        Type type;
        C1957i c1957i = this;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (cls.isInterface()) {
            return linkedHashMap;
        }
        Type type2 = c1978a.f6428c;
        Class<?> cls3 = cls;
        C1978a<?> c1978a3 = c1978a;
        while (cls3 != Object.class) {
            Field[] declaredFields = cls3.getDeclaredFields();
            int length = declaredFields.length;
            boolean z = false;
            int i4 = 0;
            while (i4 < length) {
                final Field field = declaredFields[i4];
                boolean m10772a = c1957i.m10772a(field, true);
                boolean m10772a2 = c1957i.m10772a(field, z);
                if (m10772a || m10772a2) {
                    c1957i.f6242e.mo10808a(field);
                    Type m10798a = C1963b.m10798a(c1978a3.f6428c, cls3, field.getGenericType());
                    List<String> m10770a = c1957i.m10770a(field);
                    int size = m10770a.size();
                    c1978a2 = c1978a3;
                    b bVar = null;
                    int i5 = 0;
                    while (i5 < size) {
                        Type type3 = type2;
                        String str = m10770a.get(i5);
                        boolean z2 = i5 != 0 ? false : m10772a;
                        final C1978a<?> m10851a = C1978a.m10851a(m10798a);
                        Class<? super Object> cls4 = m10851a.f6427b;
                        boolean z3 = (cls4 instanceof Class) && cls4.isPrimitive();
                        InterfaceC1942b interfaceC1942b = (InterfaceC1942b) field.getAnnotation(InterfaceC1942b.class);
                        AbstractC1999t<?> m10736a = interfaceC1942b != null ? C1952d.m10736a(c1957i.f6238a, c1985f, m10851a, interfaceC1942b) : null;
                        boolean z4 = m10736a != null;
                        if (m10736a == null) {
                            m10736a = c1985f.m10892a((C1978a) m10851a);
                        }
                        final AbstractC1999t<?> abstractC1999t = m10736a;
                        int i6 = i5;
                        int i7 = size;
                        List<String> list = m10770a;
                        Field field2 = field;
                        int i8 = i4;
                        final boolean z5 = z4;
                        int i9 = length;
                        Field[] fieldArr2 = declaredFields;
                        Class<?> cls5 = cls3;
                        final boolean z6 = z3;
                        b bVar2 = (b) linkedHashMap.put(str, new b(str, z2, m10772a2) { // from class: com.bykv.vk.openvk.preload.a.b.a.i.1
                            @Override // com.bykv.p106vk.openvk.preload.p127a.p129b.p130a.C1957i.b
                            /* renamed from: a */
                            final void mo10774a(C1982c c1982c, Object obj) throws IOException, IllegalAccessException {
                                (z5 ? abstractC1999t : new C1961m(c1985f, abstractC1999t, m10851a.f6428c)).mo10717a(c1982c, field.get(obj));
                            }

                            @Override // com.bykv.p106vk.openvk.preload.p127a.p129b.p130a.C1957i.b
                            /* renamed from: a */
                            final void mo10773a(C1980a c1980a, Object obj) throws IOException, IllegalAccessException {
                                Object mo10716a = abstractC1999t.mo10716a(c1980a);
                                if (mo10716a == null && z6) {
                                    return;
                                }
                                field.set(obj, mo10716a);
                            }

                            @Override // com.bykv.p106vk.openvk.preload.p127a.p129b.p130a.C1957i.b
                            /* renamed from: a */
                            public final boolean mo10775a(Object obj) throws IOException, IllegalAccessException {
                                return this.f6253i && field.get(obj) != obj;
                            }
                        });
                        if (bVar == null) {
                            bVar = bVar2;
                        }
                        i5 = i6 + 1;
                        c1957i = this;
                        cls3 = cls5;
                        m10772a = z2;
                        type2 = type3;
                        length = i9;
                        size = i7;
                        m10770a = list;
                        field = field2;
                        i4 = i8;
                        declaredFields = fieldArr2;
                    }
                    i2 = i4;
                    i3 = length;
                    fieldArr = declaredFields;
                    cls2 = cls3;
                    type = type2;
                    if (bVar != null) {
                        throw new IllegalArgumentException(type + " declares multiple JSON fields named " + bVar.f6252h);
                    }
                } else {
                    i2 = i4;
                    i3 = length;
                    fieldArr = declaredFields;
                    cls2 = cls3;
                    type = type2;
                    c1978a2 = c1978a3;
                }
                i4 = i2 + 1;
                c1957i = this;
                c1978a3 = c1978a2;
                cls3 = cls2;
                type2 = type;
                length = i3;
                declaredFields = fieldArr;
                z = false;
            }
            Class<?> cls6 = cls3;
            c1978a3 = C1978a.m10851a(C1963b.m10798a(c1978a3.f6428c, cls6, cls6.getGenericSuperclass()));
            cls3 = c1978a3.f6427b;
            c1957i = this;
        }
        return linkedHashMap;
    }

    /* compiled from: ReflectiveTypeAdapterFactory.java */
    /* renamed from: com.bykv.vk.openvk.preload.a.b.a.i$b */
    static abstract class b {

        /* renamed from: h */
        final String f6252h;

        /* renamed from: i */
        final boolean f6253i;

        /* renamed from: j */
        final boolean f6254j;

        /* renamed from: a */
        abstract void mo10773a(C1980a c1980a, Object obj) throws IOException, IllegalAccessException;

        /* renamed from: a */
        abstract void mo10774a(C1982c c1982c, Object obj) throws IOException, IllegalAccessException;

        /* renamed from: a */
        abstract boolean mo10775a(Object obj) throws IOException, IllegalAccessException;

        protected b(String str, boolean z, boolean z2) {
            this.f6252h = str;
            this.f6253i = z;
            this.f6254j = z2;
        }
    }

    /* compiled from: ReflectiveTypeAdapterFactory.java */
    /* renamed from: com.bykv.vk.openvk.preload.a.b.a.i$a */
    public static final class a<T> extends AbstractC1999t<T> {

        /* renamed from: a */
        private final InterfaceC1973i<T> f6250a;

        /* renamed from: b */
        private final Map<String, b> f6251b;

        a(InterfaceC1973i<T> interfaceC1973i, Map<String, b> map) {
            this.f6250a = interfaceC1973i;
            this.f6251b = map;
        }

        @Override // com.bykv.p106vk.openvk.preload.p127a.AbstractC1999t
        /* renamed from: a */
        public final T mo10716a(C1980a c1980a) throws IOException {
            if (c1980a.mo10746f() == EnumC1981b.NULL) {
                c1980a.mo10751k();
                return null;
            }
            T mo10815a = this.f6250a.mo10815a();
            try {
                c1980a.mo10743c();
                while (c1980a.mo10745e()) {
                    b bVar = this.f6251b.get(c1980a.mo10748h());
                    if (bVar != null && bVar.f6254j) {
                        bVar.mo10773a(c1980a, mo10815a);
                    }
                    c1980a.mo10755o();
                }
                c1980a.mo10744d();
                return mo10815a;
            } catch (IllegalAccessException e2) {
                throw new AssertionError(e2);
            } catch (IllegalStateException e3) {
                throw new C1997r(e3);
            }
        }

        @Override // com.bykv.p106vk.openvk.preload.p127a.AbstractC1999t
        /* renamed from: a */
        public final void mo10717a(C1982c c1982c, T t) throws IOException {
            if (t == null) {
                c1982c.mo10769e();
                return;
            }
            c1982c.mo10767c();
            try {
                for (b bVar : this.f6251b.values()) {
                    if (bVar.mo10775a(t)) {
                        c1982c.mo10763a(bVar.f6252h);
                        bVar.mo10774a(c1982c, t);
                    }
                }
                c1982c.mo10768d();
            } catch (IllegalAccessException e2) {
                throw new AssertionError(e2);
            }
        }
    }

    @Override // com.bykv.p106vk.openvk.preload.p127a.InterfaceC2000u
    /* renamed from: a */
    public final <T> AbstractC1999t<T> mo10730a(C1985f c1985f, C1978a<T> c1978a) {
        Class<? super T> cls = c1978a.f6427b;
        if (Object.class.isAssignableFrom(cls)) {
            return new a(this.f6238a.m10814a(c1978a), m10771a(c1985f, c1978a, cls));
        }
        return null;
    }
}
