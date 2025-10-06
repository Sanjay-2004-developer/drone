package com.applovin.exoplayer2.common.p025a;

import com.applovin.exoplayer2.common.p025a.AbstractC0990q;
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

/* renamed from: com.applovin.exoplayer2.common.a.u */
/* loaded from: classes.dex */
public abstract class AbstractC0994u<K, V> implements Serializable, Map<K, V> {

    /* renamed from: qg */
    static final Map.Entry<?, ?>[] f2477qg = new Map.Entry[0];

    /* renamed from: qh */
    @LazyInit
    private transient AbstractC0996w<Map.Entry<K, V>> f2478qh;

    /* renamed from: qi */
    @LazyInit
    private transient AbstractC0996w<K> f2479qi;

    /* renamed from: qj */
    @LazyInit
    private transient AbstractC0990q<V> f2480qj;

    /* renamed from: fZ */
    abstract boolean mo3370fZ();

    public abstract V get(@NullableDecl Object obj);

    /* renamed from: gl */
    abstract AbstractC0996w<Map.Entry<K, V>> mo3371gl();

    /* renamed from: gn */
    abstract AbstractC0996w<K> mo3372gn();

    /* renamed from: gp */
    abstract AbstractC0990q<V> mo3373gp();

    /* renamed from: gi */
    public static <K, V> AbstractC0994u<K, V> m3537gi() {
        return (AbstractC0994u<K, V>) C0961al.f2350qP;
    }

    /* renamed from: gj */
    public static <K, V> a<K, V> m3538gj() {
        return new a<>();
    }

    /* renamed from: com.applovin.exoplayer2.common.a.u$a */
    public static class a<K, V> {

        /* renamed from: oW */
        int f2481oW;

        /* renamed from: qk */
        @MonotonicNonNullDecl
        Comparator<? super V> f2482qk;

        /* renamed from: ql */
        Object[] f2483ql;

        /* renamed from: qm */
        boolean f2484qm;

        public a() {
            this(4);
        }

        a(int i2) {
            this.f2483ql = new Object[i2 * 2];
            this.f2481oW = 0;
            this.f2484qm = false;
        }

        /* renamed from: bj */
        private void m3542bj(int i2) {
            int i3 = i2 * 2;
            Object[] objArr = this.f2483ql;
            if (i3 > objArr.length) {
                this.f2483ql = Arrays.copyOf(objArr, AbstractC0990q.b.m3505s(objArr.length, i3));
                this.f2484qm = false;
            }
        }

        /* renamed from: l */
        public a<K, V> m3547l(K k2, V v) {
            m3542bj(this.f2481oW + 1);
            C0983j.m3453j(k2, v);
            Object[] objArr = this.f2483ql;
            int i2 = this.f2481oW;
            objArr[i2 * 2] = k2;
            objArr[(i2 * 2) + 1] = v;
            this.f2481oW = i2 + 1;
            return this;
        }

        /* renamed from: b */
        public a<K, V> m3544b(Map.Entry<? extends K, ? extends V> entry) {
            return m3547l(entry.getKey(), entry.getValue());
        }

        /* renamed from: b */
        public a<K, V> m3543b(Iterable<? extends Map.Entry<? extends K, ? extends V>> iterable) {
            if (iterable instanceof Collection) {
                m3542bj(this.f2481oW + ((Collection) iterable).size());
            }
            Iterator<? extends Map.Entry<? extends K, ? extends V>> it = iterable.iterator();
            while (it.hasNext()) {
                m3544b(it.next());
            }
            return this;
        }

        /* renamed from: gq */
        public AbstractC0994u<K, V> m3545gq() {
            m3546gr();
            this.f2484qm = true;
            return C0961al.m3369b(this.f2481oW, this.f2483ql);
        }

        /* renamed from: gr */
        void m3546gr() {
            int i2;
            if (this.f2482qk != null) {
                if (this.f2484qm) {
                    this.f2483ql = Arrays.copyOf(this.f2483ql, this.f2481oW * 2);
                }
                Map.Entry[] entryArr = new Map.Entry[this.f2481oW];
                int i3 = 0;
                while (true) {
                    i2 = this.f2481oW;
                    if (i3 >= i2) {
                        break;
                    }
                    Object[] objArr = this.f2483ql;
                    int i4 = i3 * 2;
                    entryArr[i3] = new AbstractMap.SimpleImmutableEntry(objArr[i4], objArr[i4 + 1]);
                    i3++;
                }
                Arrays.sort(entryArr, 0, i2, AbstractC0958ai.m3353b(this.f2482qk).m3355a(C0951ab.m3312gG()));
                for (int i5 = 0; i5 < this.f2481oW; i5++) {
                    int i6 = i5 * 2;
                    this.f2483ql[i6] = entryArr[i5].getKey();
                    this.f2483ql[i6 + 1] = entryArr[i5].getValue();
                }
            }
        }
    }

    /* renamed from: a */
    public static <K, V> AbstractC0994u<K, V> m3536a(Map<? extends K, ? extends V> map) {
        if ((map instanceof AbstractC0994u) && !(map instanceof SortedMap)) {
            AbstractC0994u<K, V> abstractC0994u = (AbstractC0994u) map;
            if (!abstractC0994u.mo3370fZ()) {
                return abstractC0994u;
            }
        }
        return m3535a(map.entrySet());
    }

    /* renamed from: a */
    public static <K, V> AbstractC0994u<K, V> m3535a(Iterable<? extends Map.Entry<? extends K, ? extends V>> iterable) {
        a aVar = new a(iterable instanceof Collection ? ((Collection) iterable).size() : 4);
        aVar.m3543b(iterable);
        return aVar.m3545gq();
    }

    AbstractC0994u() {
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
    public AbstractC0996w<Map.Entry<K, V>> entrySet() {
        AbstractC0996w<Map.Entry<K, V>> abstractC0996w = this.f2478qh;
        if (abstractC0996w != null) {
            return abstractC0996w;
        }
        AbstractC0996w<Map.Entry<K, V>> mo3371gl = mo3371gl();
        this.f2478qh = mo3371gl;
        return mo3371gl;
    }

    @Override // java.util.Map
    /* renamed from: gm, reason: merged with bridge method [inline-methods] */
    public AbstractC0996w<K> keySet() {
        AbstractC0996w<K> abstractC0996w = this.f2479qi;
        if (abstractC0996w != null) {
            return abstractC0996w;
        }
        AbstractC0996w<K> mo3372gn = mo3372gn();
        this.f2479qi = mo3372gn;
        return mo3372gn;
    }

    @Override // java.util.Map
    /* renamed from: go, reason: merged with bridge method [inline-methods] */
    public AbstractC0990q<V> values() {
        AbstractC0990q<V> abstractC0990q = this.f2480qj;
        if (abstractC0990q != null) {
            return abstractC0990q;
        }
        AbstractC0990q<V> mo3373gp = mo3373gp();
        this.f2480qj = mo3373gp;
        return mo3373gp;
    }

    @Override // java.util.Map
    public boolean equals(@NullableDecl Object obj) {
        return C0951ab.m3309d(this, obj);
    }

    @Override // java.util.Map
    public int hashCode() {
        return C0966aq.m3384a(entrySet());
    }

    public String toString() {
        return C0951ab.m3305b(this);
    }
}
