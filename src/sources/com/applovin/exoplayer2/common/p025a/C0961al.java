package com.applovin.exoplayer2.common.p025a;

import com.applovin.exoplayer2.common.base.Preconditions;
import java.util.AbstractMap;
import java.util.Map;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* renamed from: com.applovin.exoplayer2.common.a.al */
/* loaded from: classes.dex */
final class C0961al<K, V> extends AbstractC0994u<K, V> {

    /* renamed from: qP */
    static final AbstractC0994u<Object, Object> f2350qP = new C0961al(null, new Object[0], 0);

    /* renamed from: oW */
    private final transient int f2351oW;

    /* renamed from: qQ */
    private final transient int[] f2352qQ;

    /* renamed from: ql */
    final transient Object[] f2353ql;

    @Override // com.applovin.exoplayer2.common.p025a.AbstractC0994u
    /* renamed from: fZ */
    boolean mo3370fZ() {
        return false;
    }

    /* renamed from: b */
    static <K, V> C0961al<K, V> m3369b(int i2, Object[] objArr) {
        if (i2 == 0) {
            return (C0961al) f2350qP;
        }
        if (i2 == 1) {
            C0983j.m3453j(objArr[0], objArr[1]);
            return new C0961al<>(null, objArr, 1);
        }
        Preconditions.checkPositionIndex(i2, objArr.length >> 1);
        return new C0961al<>(m3368a(objArr, i2, AbstractC0996w.m3561bk(i2), 0), objArr, i2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0034, code lost:
    
        r12[r7] = r5;
        r3 = r3 + 1;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static int[] m3368a(java.lang.Object[] r10, int r11, int r12, int r13) {
        /*
            r0 = 1
            if (r11 != r0) goto Le
            r11 = r10[r13]
            r12 = r13 ^ 1
            r10 = r10[r12]
            com.applovin.exoplayer2.common.p025a.C0983j.m3453j(r11, r10)
            r10 = 0
            return r10
        Le:
            int r1 = r12 + (-1)
            int[] r12 = new int[r12]
            r2 = -1
            java.util.Arrays.fill(r12, r2)
            r3 = 0
        L17:
            if (r3 >= r11) goto L74
            int r4 = r3 * 2
            int r5 = r4 + r13
            r6 = r10[r5]
            r7 = r13 ^ 1
            int r4 = r4 + r7
            r4 = r10[r4]
            com.applovin.exoplayer2.common.p025a.C0983j.m3453j(r6, r4)
            int r7 = r6.hashCode()
            int r7 = com.applovin.exoplayer2.common.p025a.C0989p.m3501bg(r7)
        L2f:
            r7 = r7 & r1
            r8 = r12[r7]
            if (r8 != r2) goto L39
            r12[r7] = r5
            int r3 = r3 + 1
            goto L17
        L39:
            r9 = r10[r8]
            boolean r9 = r9.equals(r6)
            if (r9 != 0) goto L44
            int r7 = r7 + 1
            goto L2f
        L44:
            java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r13 = "Multiple entries with same key: "
            r12.<init>(r13)
            r12.append(r6)
            java.lang.String r13 = "="
            r12.append(r13)
            r12.append(r4)
            java.lang.String r1 = " and "
            r12.append(r1)
            r1 = r10[r8]
            r12.append(r1)
            r12.append(r13)
            r13 = r8 ^ 1
            r10 = r10[r13]
            r12.append(r10)
            java.lang.String r10 = r12.toString()
            r11.<init>(r10)
            throw r11
        L74:
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.exoplayer2.common.p025a.C0961al.m3368a(java.lang.Object[], int, int, int):int[]");
    }

    private C0961al(int[] iArr, Object[] objArr, int i2) {
        this.f2352qQ = iArr;
        this.f2353ql = objArr;
        this.f2351oW = i2;
    }

    @Override // java.util.Map
    public int size() {
        return this.f2351oW;
    }

    @Override // com.applovin.exoplayer2.common.p025a.AbstractC0994u, java.util.Map
    @NullableDecl
    public V get(@NullableDecl Object obj) {
        return (V) m3367a(this.f2352qQ, this.f2353ql, this.f2351oW, 0, obj);
    }

    /* renamed from: a */
    static Object m3367a(@NullableDecl int[] iArr, @NullableDecl Object[] objArr, int i2, int i3, @NullableDecl Object obj) {
        if (obj == null) {
            return null;
        }
        if (i2 == 1) {
            if (objArr[i3].equals(obj)) {
                return objArr[i3 ^ 1];
            }
            return null;
        }
        if (iArr == null) {
            return null;
        }
        int length = iArr.length - 1;
        int m3501bg = C0989p.m3501bg(obj.hashCode());
        while (true) {
            int i4 = m3501bg & length;
            int i5 = iArr[i4];
            if (i5 == -1) {
                return null;
            }
            if (objArr[i5].equals(obj)) {
                return objArr[i5 ^ 1];
            }
            m3501bg = i4 + 1;
        }
    }

    @Override // com.applovin.exoplayer2.common.p025a.AbstractC0994u
    /* renamed from: gl */
    AbstractC0996w<Map.Entry<K, V>> mo3371gl() {
        return new a(this, this.f2353ql, 0, this.f2351oW);
    }

    /* renamed from: com.applovin.exoplayer2.common.a.al$a */
    static class a<K, V> extends AbstractC0996w<Map.Entry<K, V>> {

        /* renamed from: oW */
        private final transient int f2354oW;

        /* renamed from: qR */
        private final transient int f2355qR;

        /* renamed from: ql */
        private final transient Object[] f2356ql;

        /* renamed from: qn */
        private final transient AbstractC0994u<K, V> f2357qn;

        @Override // com.applovin.exoplayer2.common.p025a.AbstractC0990q
        /* renamed from: fZ */
        boolean mo3366fZ() {
            return true;
        }

        a(AbstractC0994u<K, V> abstractC0994u, Object[] objArr, int i2, int i3) {
            this.f2357qn = abstractC0994u;
            this.f2356ql = objArr;
            this.f2355qR = i2;
            this.f2354oW = i3;
        }

        @Override // com.applovin.exoplayer2.common.p025a.AbstractC0996w, com.applovin.exoplayer2.common.p025a.AbstractC0990q, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* renamed from: fU */
        public AbstractC0973ax<Map.Entry<K, V>> iterator() {
            return mo3380fY().iterator();
        }

        @Override // com.applovin.exoplayer2.common.p025a.AbstractC0990q
        /* renamed from: a */
        int mo3362a(Object[] objArr, int i2) {
            return mo3380fY().mo3362a(objArr, i2);
        }

        @Override // com.applovin.exoplayer2.common.p025a.AbstractC0996w
        /* renamed from: gA */
        AbstractC0992s<Map.Entry<K, V>> mo3378gA() {
            return new AbstractC0992s<Map.Entry<K, V>>() { // from class: com.applovin.exoplayer2.common.a.al.a.1
                @Override // com.applovin.exoplayer2.common.p025a.AbstractC0990q
                /* renamed from: fZ */
                public boolean mo3366fZ() {
                    return true;
                }

                @Override // java.util.List
                /* renamed from: bo, reason: merged with bridge method [inline-methods] */
                public Map.Entry<K, V> get(int i2) {
                    Preconditions.checkElementIndex(i2, a.this.f2354oW);
                    int i3 = i2 * 2;
                    return new AbstractMap.SimpleImmutableEntry(a.this.f2356ql[a.this.f2355qR + i3], a.this.f2356ql[i3 + (a.this.f2355qR ^ 1)]);
                }

                @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
                public int size() {
                    return a.this.f2354oW;
                }
            };
        }

        @Override // com.applovin.exoplayer2.common.p025a.AbstractC0990q, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            return value != null && value.equals(this.f2357qn.get(key));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f2354oW;
        }
    }

    @Override // com.applovin.exoplayer2.common.p025a.AbstractC0994u
    /* renamed from: gn */
    AbstractC0996w<K> mo3372gn() {
        return new b(this, new c(this.f2353ql, 0, this.f2351oW));
    }

    /* renamed from: com.applovin.exoplayer2.common.a.al$c */
    static final class c extends AbstractC0992s<Object> {

        /* renamed from: oU */
        private final transient int f2361oU;

        /* renamed from: oW */
        private final transient int f2362oW;

        /* renamed from: ql */
        private final transient Object[] f2363ql;

        @Override // com.applovin.exoplayer2.common.p025a.AbstractC0990q
        /* renamed from: fZ */
        boolean mo3366fZ() {
            return true;
        }

        c(Object[] objArr, int i2, int i3) {
            this.f2363ql = objArr;
            this.f2361oU = i2;
            this.f2362oW = i3;
        }

        @Override // java.util.List
        public Object get(int i2) {
            Preconditions.checkElementIndex(i2, this.f2362oW);
            return this.f2363ql[(i2 * 2) + this.f2361oU];
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f2362oW;
        }
    }

    /* renamed from: com.applovin.exoplayer2.common.a.al$b */
    static final class b<K> extends AbstractC0996w<K> {

        /* renamed from: ai */
        private final transient AbstractC0992s<K> f2359ai;

        /* renamed from: qn */
        private final transient AbstractC0994u<K, ?> f2360qn;

        @Override // com.applovin.exoplayer2.common.p025a.AbstractC0990q
        /* renamed from: fZ */
        boolean mo3366fZ() {
            return true;
        }

        b(AbstractC0994u<K, ?> abstractC0994u, AbstractC0992s<K> abstractC0992s) {
            this.f2360qn = abstractC0994u;
            this.f2359ai = abstractC0992s;
        }

        @Override // com.applovin.exoplayer2.common.p025a.AbstractC0996w, com.applovin.exoplayer2.common.p025a.AbstractC0990q, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* renamed from: fU */
        public AbstractC0973ax<K> iterator() {
            return mo3380fY().iterator();
        }

        @Override // com.applovin.exoplayer2.common.p025a.AbstractC0990q
        /* renamed from: a */
        int mo3362a(Object[] objArr, int i2) {
            return mo3380fY().mo3362a(objArr, i2);
        }

        @Override // com.applovin.exoplayer2.common.p025a.AbstractC0996w, com.applovin.exoplayer2.common.p025a.AbstractC0990q
        /* renamed from: fY */
        public AbstractC0992s<K> mo3380fY() {
            return this.f2359ai;
        }

        @Override // com.applovin.exoplayer2.common.p025a.AbstractC0990q, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@NullableDecl Object obj) {
            return this.f2360qn.get(obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f2360qn.size();
        }
    }

    @Override // com.applovin.exoplayer2.common.p025a.AbstractC0994u
    /* renamed from: gp */
    AbstractC0990q<V> mo3373gp() {
        return new c(this.f2353ql, 1, this.f2351oW);
    }
}
