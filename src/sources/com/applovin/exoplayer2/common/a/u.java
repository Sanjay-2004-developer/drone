package com.applovin.exoplayer2.common.a;

import com.applovin.exoplayer2.common.a.q;
import com.google.errorprone.annotations.concurrent.LazyInit;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.SortedMap;
import org.checkerframework.checker.nullness.compatqual.MonotonicNonNullDecl;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* loaded from: classes.dex */
public abstract class u<K, V> implements Serializable, Map<K, V> {
    static final Map.Entry<?, ?>[] qg = new Map.Entry[0];

    @LazyInit
    private transient w<Map.Entry<K, V>> qh;

    @LazyInit
    private transient w<K> qi;

    @LazyInit
    private transient q<V> qj;

    abstract boolean fZ();

    public abstract V get(@NullableDecl Object obj);

    abstract w<Map.Entry<K, V>> gl();

    abstract w<K> gn();

    abstract q<V> gp();

    public static <K, V> u<K, V> gi() {
        return (u<K, V>) al.qP;
    }

    public static <K, V> a<K, V> gj() {
        return new a<>();
    }

    public static class a<K, V> {
        int oW;

        @MonotonicNonNullDecl
        Comparator<? super V> qk;
        Object[] ql;
        boolean qm;

        public a() {
            this(4);
        }

        a(int i2) {
            this.ql = new Object[i2 * 2];
            this.oW = 0;
            this.qm = false;
        }

        private void bj(int i2) {
            int i3 = i2 * 2;
            Object[] objArr = this.ql;
            if (i3 > objArr.length) {
                this.ql = Arrays.copyOf(objArr, q.b.s(objArr.length, i3));
                this.qm = false;
            }
        }

        public a<K, V> l(K k2, V v) {
            bj(this.oW + 1);
            j.j(k2, v);
            Object[] objArr = this.ql;
            int i2 = this.oW;
            objArr[i2 * 2] = k2;
            objArr[(i2 * 2) + 1] = v;
            this.oW = i2 + 1;
            return this;
        }

        public a<K, V> b(Map.Entry<? extends K, ? extends V> entry) {
            return l(entry.getKey(), entry.getValue());
        }

        public a<K, V> b(Iterable<? extends Map.Entry<? extends K, ? extends V>> iterable) {
            if (iterable instanceof Collection) {
                bj(this.oW + ((Collection) iterable).size());
            }
            Iterator<? extends Map.Entry<? extends K, ? extends V>> it = iterable.iterator();
            while (it.hasNext()) {
                b(it.next());
            }
            return this;
        }

        public u<K, V> gq() {
            gr();
            this.qm = true;
            return al.b(this.oW, this.ql);
        }

        void gr() {
            int i2;
            if (this.qk != null) {
                if (this.qm) {
                    this.ql = Arrays.copyOf(this.ql, this.oW * 2);
                }
                Map.Entry[] entryArr = new Map.Entry[this.oW];
                int i3 = 0;
                while (true) {
                    i2 = this.oW;
                    if (i3 >= i2) {
                        break;
                    }
                    Object[] objArr = this.ql;
                    int i4 = i3 * 2;
                    entryArr[i3] = new AbstractMap.SimpleImmutableEntry(objArr[i4], objArr[i4 + 1]);
                    i3++;
                }
                Arrays.sort(entryArr, 0, i2, ai.b(this.qk).a(ab.gG()));
                for (int i5 = 0; i5 < this.oW; i5++) {
                    int i6 = i5 * 2;
                    this.ql[i6] = entryArr[i5].getKey();
                    this.ql[i6 + 1] = entryArr[i5].getValue();
                }
            }
        }
    }

    public static <K, V> u<K, V> a(Map<? extends K, ? extends V> map) {
        if ((map instanceof u) && !(map instanceof SortedMap)) {
            u<K, V> uVar = (u) map;
            if (!uVar.fZ()) {
                return uVar;
            }
        }
        return a(map.entrySet());
    }

    public static <K, V> u<K, V> a(Iterable<? extends Map.Entry<? extends K, ? extends V>> iterable) {
        a aVar = new a(iterable instanceof Collection ? ((Collection) iterable).size() : 4);
        aVar.b(iterable);
        return aVar.gq();
    }

    u() {
    }

    @Override // java.util.Map
    @Deprecated
    public final V put(K k2, V v) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    public final V remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    public final void putAll(Map<? extends K, ? extends V> map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Map
    public boolean containsKey(@NullableDecl Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.Map
    public boolean containsValue(@NullableDecl Object obj) {
        return values().contains(obj);
    }

    @Override // java.util.Map
    public final V getOrDefault(@NullableDecl Object obj, @NullableDecl V v) {
        V v2 = get(obj);
        return v2 != null ? v2 : v;
    }

    @Override // java.util.Map
    /* renamed from: gk, reason: merged with bridge method [inline-methods] */
    public w<Map.Entry<K, V>> entrySet() {
        w<Map.Entry<K, V>> wVar = this.qh;
        if (wVar != null) {
            return wVar;
        }
        w<Map.Entry<K, V>> gl = gl();
        this.qh = gl;
        return gl;
    }

    @Override // java.util.Map
    /* renamed from: gm, reason: merged with bridge method [inline-methods] */
    public w<K> keySet() {
        w<K> wVar = this.qi;
        if (wVar != null) {
            return wVar;
        }
        w<K> gn = gn();
        this.qi = gn;
        return gn;
    }

    @Override // java.util.Map
    /* renamed from: go, reason: merged with bridge method [inline-methods] */
    public q<V> values() {
        q<V> qVar = this.qj;
        if (qVar != null) {
            return qVar;
        }
        q<V> gp = gp();
        this.qj = gp;
        return gp;
    }

    @Override // java.util.Map
    public boolean equals(@NullableDecl Object obj) {
        return ab.d(this, obj);
    }

    @Override // java.util.Map
    public int hashCode() {
        return aq.a(entrySet());
    }

    public String toString() {
        return ab.b(this);
    }
}
