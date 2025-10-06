package com.applovin.exoplayer2.common.a;

import com.applovin.exoplayer2.common.base.Preconditions;
import java.util.AbstractMap;
import java.util.Map;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* loaded from: classes.dex */
final class al<K, V> extends u<K, V> {
    static final u<Object, Object> qP = new al(null, new Object[0], 0);
    private final transient int oW;
    private final transient int[] qQ;
    final transient Object[] ql;

    @Override // com.applovin.exoplayer2.common.a.u
    boolean fZ() {
        return false;
    }

    static <K, V> al<K, V> b(int i2, Object[] objArr) {
        if (i2 == 0) {
            return (al) qP;
        }
        if (i2 == 1) {
            j.j(objArr[0], objArr[1]);
            return new al<>(null, objArr, 1);
        }
        Preconditions.checkPositionIndex(i2, objArr.length >> 1);
        return new al<>(a(objArr, i2, w.bk(i2), 0), objArr, i2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0034, code lost:
    
        r12[r7] = r5;
        r3 = r3 + 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static int[] a(java.lang.Object[] r10, int r11, int r12, int r13) {
        /*
            r0 = 1
            if (r11 != r0) goto Le
            r11 = r10[r13]
            r12 = r13 ^ 1
            r10 = r10[r12]
            com.applovin.exoplayer2.common.a.j.j(r11, r10)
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
            com.applovin.exoplayer2.common.a.j.j(r6, r4)
            int r7 = r6.hashCode()
            int r7 = com.applovin.exoplayer2.common.a.p.bg(r7)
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
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.exoplayer2.common.a.al.a(java.lang.Object[], int, int, int):int[]");
    }

    private al(int[] iArr, Object[] objArr, int i2) {
        this.qQ = iArr;
        this.ql = objArr;
        this.oW = i2;
    }

    @Override // java.util.Map
    public int size() {
        return this.oW;
    }

    @Override // com.applovin.exoplayer2.common.a.u, java.util.Map
    @NullableDecl
    public V get(@NullableDecl Object obj) {
        return (V) a(this.qQ, this.ql, this.oW, 0, obj);
    }

    static Object a(@NullableDecl int[] iArr, @NullableDecl Object[] objArr, int i2, int i3, @NullableDecl Object obj) {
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
        int bg = p.bg(obj.hashCode());
        while (true) {
            int i4 = bg & length;
            int i5 = iArr[i4];
            if (i5 == -1) {
                return null;
            }
            if (objArr[i5].equals(obj)) {
                return objArr[i5 ^ 1];
            }
            bg = i4 + 1;
        }
    }

    @Override // com.applovin.exoplayer2.common.a.u
    w<Map.Entry<K, V>> gl() {
        return new a(this, this.ql, 0, this.oW);
    }

    static class a<K, V> extends w<Map.Entry<K, V>> {
        private final transient int oW;
        private final transient int qR;
        private final transient Object[] ql;
        private final transient u<K, V> qn;

        @Override // com.applovin.exoplayer2.common.a.q
        boolean fZ() {
            return true;
        }

        a(u<K, V> uVar, Object[] objArr, int i2, int i3) {
            this.qn = uVar;
            this.ql = objArr;
            this.qR = i2;
            this.oW = i3;
        }

        @Override // com.applovin.exoplayer2.common.a.w, com.applovin.exoplayer2.common.a.q, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* renamed from: fU */
        public ax<Map.Entry<K, V>> iterator() {
            return fY().iterator();
        }

        @Override // com.applovin.exoplayer2.common.a.q
        int a(Object[] objArr, int i2) {
            return fY().a(objArr, i2);
        }

        @Override // com.applovin.exoplayer2.common.a.w
        s<Map.Entry<K, V>> gA() {
            return new s<Map.Entry<K, V>>() { // from class: com.applovin.exoplayer2.common.a.al.a.1
                @Override // com.applovin.exoplayer2.common.a.q
                public boolean fZ() {
                    return true;
                }

                @Override // java.util.List
                /* renamed from: bo, reason: merged with bridge method [inline-methods] */
                public Map.Entry<K, V> get(int i2) {
                    Preconditions.checkElementIndex(i2, a.this.oW);
                    int i3 = i2 * 2;
                    return new AbstractMap.SimpleImmutableEntry(a.this.ql[a.this.qR + i3], a.this.ql[i3 + (a.this.qR ^ 1)]);
                }

                @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
                public int size() {
                    return a.this.oW;
                }
            };
        }

        @Override // com.applovin.exoplayer2.common.a.q, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            return value != null && value.equals(this.qn.get(key));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.oW;
        }
    }

    @Override // com.applovin.exoplayer2.common.a.u
    w<K> gn() {
        return new b(this, new c(this.ql, 0, this.oW));
    }

    static final class c extends s<Object> {
        private final transient int oU;
        private final transient int oW;
        private final transient Object[] ql;

        @Override // com.applovin.exoplayer2.common.a.q
        boolean fZ() {
            return true;
        }

        c(Object[] objArr, int i2, int i3) {
            this.ql = objArr;
            this.oU = i2;
            this.oW = i3;
        }

        @Override // java.util.List
        public Object get(int i2) {
            Preconditions.checkElementIndex(i2, this.oW);
            return this.ql[(i2 * 2) + this.oU];
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.oW;
        }
    }

    static final class b<K> extends w<K> {
        private final transient s<K> ai;
        private final transient u<K, ?> qn;

        @Override // com.applovin.exoplayer2.common.a.q
        boolean fZ() {
            return true;
        }

        b(u<K, ?> uVar, s<K> sVar) {
            this.qn = uVar;
            this.ai = sVar;
        }

        @Override // com.applovin.exoplayer2.common.a.w, com.applovin.exoplayer2.common.a.q, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* renamed from: fU */
        public ax<K> iterator() {
            return fY().iterator();
        }

        @Override // com.applovin.exoplayer2.common.a.q
        int a(Object[] objArr, int i2) {
            return fY().a(objArr, i2);
        }

        @Override // com.applovin.exoplayer2.common.a.w, com.applovin.exoplayer2.common.a.q
        public s<K> fY() {
            return this.ai;
        }

        @Override // com.applovin.exoplayer2.common.a.q, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@NullableDecl Object obj) {
            return this.qn.get(obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.qn.size();
        }
    }

    @Override // com.applovin.exoplayer2.common.a.u
    q<V> gp() {
        return new c(this.ql, 1, this.oW);
    }
}
