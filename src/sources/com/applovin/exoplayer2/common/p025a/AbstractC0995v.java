package com.applovin.exoplayer2.common.p025a;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.checkerframework.checker.nullness.compatqual.MonotonicNonNullDecl;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* renamed from: com.applovin.exoplayer2.common.a.v */
/* loaded from: classes.dex */
public abstract class AbstractC0995v<K, V> extends AbstractC0980g<K, V> implements Serializable {

    /* renamed from: oW */
    final transient int f2485oW;

    /* renamed from: qn */
    final transient AbstractC0994u<K, ? extends AbstractC0990q<V>> f2486qn;

    @Override // com.applovin.exoplayer2.common.p025a.InterfaceC0952ac
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public abstract AbstractC0990q<V> mo3331k(K k2);

    @Override // com.applovin.exoplayer2.common.p025a.AbstractC0979f
    public /* bridge */ /* synthetic */ boolean equals(@NullableDecl Object obj) {
        return super.equals(obj);
    }

    @Override // com.applovin.exoplayer2.common.p025a.AbstractC0979f, com.applovin.exoplayer2.common.p025a.InterfaceC0952ac
    /* renamed from: h */
    public /* bridge */ /* synthetic */ boolean mo3329h(@NullableDecl Object obj, @NullableDecl Object obj2) {
        return super.mo3329h(obj, obj2);
    }

    @Override // com.applovin.exoplayer2.common.p025a.AbstractC0979f
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // com.applovin.exoplayer2.common.p025a.AbstractC0979f
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    /* renamed from: com.applovin.exoplayer2.common.a.v$a */
    public static class a<K, V> {

        /* renamed from: qk */
        @MonotonicNonNullDecl
        Comparator<? super V> f2494qk;

        /* renamed from: qt */
        Map<K, Collection<V>> f2495qt = C0959aj.m3361gR();

        /* renamed from: qu */
        @MonotonicNonNullDecl
        Comparator<? super K> f2496qu;

        /* renamed from: gx */
        Collection<V> m3558gx() {
            return new ArrayList();
        }

        /* renamed from: b */
        public a<K, V> mo3531b(K k2, Iterable<? extends V> iterable) {
            if (k2 == null) {
                throw new NullPointerException("null key in entry: null=" + C0997x.m3569c(iterable));
            }
            Collection<V> collection = this.f2495qt.get(k2);
            if (collection != null) {
                for (V v : iterable) {
                    C0983j.m3453j(k2, v);
                    collection.add(v);
                }
                return this;
            }
            Iterator<? extends V> it = iterable.iterator();
            if (!it.hasNext()) {
                return this;
            }
            Collection<V> m3558gx = m3558gx();
            while (it.hasNext()) {
                V next = it.next();
                C0983j.m3453j(k2, next);
                m3558gx.add(next);
            }
            this.f2495qt.put(k2, m3558gx);
            return this;
        }

        /* renamed from: b */
        public a<K, V> mo3532b(K k2, V... vArr) {
            return mo3531b((a<K, V>) k2, Arrays.asList(vArr));
        }

        /* renamed from: gh */
        public AbstractC0995v<K, V> mo3534gh() {
            Collection entrySet = this.f2495qt.entrySet();
            Comparator<? super K> comparator = this.f2496qu;
            if (comparator != null) {
                entrySet = AbstractC0958ai.m3353b(comparator).m3357gQ().m3356g(entrySet);
            }
            return C0993t.m3524a(entrySet, this.f2494qk);
        }
    }

    AbstractC0995v(AbstractC0994u<K, ? extends AbstractC0990q<V>> abstractC0994u, int i2) {
        this.f2486qn = abstractC0994u;
        this.f2485oW = i2;
    }

    @Override // com.applovin.exoplayer2.common.p025a.InterfaceC0952ac
    @Deprecated
    public void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // com.applovin.exoplayer2.common.p025a.AbstractC0979f, com.applovin.exoplayer2.common.p025a.InterfaceC0952ac
    @Deprecated
    /* renamed from: c */
    public boolean mo3327c(K k2, V v) {
        throw new UnsupportedOperationException();
    }

    @Override // com.applovin.exoplayer2.common.p025a.AbstractC0979f, com.applovin.exoplayer2.common.p025a.InterfaceC0952ac
    @Deprecated
    /* renamed from: i */
    public boolean mo3330i(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    /* renamed from: fZ */
    boolean m3548fZ() {
        return this.f2486qn.mo3370fZ();
    }

    @Override // com.applovin.exoplayer2.common.p025a.AbstractC0979f
    public boolean containsValue(@NullableDecl Object obj) {
        return obj != null && super.containsValue(obj);
    }

    @Override // com.applovin.exoplayer2.common.p025a.InterfaceC0952ac
    public int size() {
        return this.f2485oW;
    }

    @Override // com.applovin.exoplayer2.common.p025a.AbstractC0979f
    /* renamed from: gm, reason: merged with bridge method [inline-methods] */
    public AbstractC0996w<K> keySet() {
        return this.f2486qn.keySet();
    }

    @Override // com.applovin.exoplayer2.common.p025a.AbstractC0979f
    /* renamed from: fe */
    Set<K> mo3343fe() {
        throw new AssertionError("unreachable");
    }

    @Override // com.applovin.exoplayer2.common.p025a.AbstractC0979f, com.applovin.exoplayer2.common.p025a.InterfaceC0952ac
    /* renamed from: gs, reason: merged with bridge method [inline-methods] */
    public AbstractC0994u<K, Collection<V>> mo3328fc() {
        return this.f2486qn;
    }

    @Override // com.applovin.exoplayer2.common.p025a.AbstractC0979f
    /* renamed from: fl */
    Map<K, Collection<V>> mo3344fl() {
        throw new AssertionError("should never be called");
    }

    @Override // com.applovin.exoplayer2.common.p025a.AbstractC0979f
    /* renamed from: gt, reason: merged with bridge method [inline-methods] */
    public AbstractC0990q<Map.Entry<K, V>> mo3415fi() {
        return (AbstractC0990q) super.mo3415fi();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.applovin.exoplayer2.common.p025a.AbstractC0979f
    /* renamed from: gu, reason: merged with bridge method [inline-methods] */
    public AbstractC0990q<Map.Entry<K, V>> mo3416fj() {
        return new b(this);
    }

    /* renamed from: com.applovin.exoplayer2.common.a.v$b */
    private static class b<K, V> extends AbstractC0990q<Map.Entry<K, V>> {

        /* renamed from: qv */
        final AbstractC0995v<K, V> f2497qv;

        b(AbstractC0995v<K, V> abstractC0995v) {
            this.f2497qv = abstractC0995v;
        }

        @Override // com.applovin.exoplayer2.common.p025a.AbstractC0990q, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* renamed from: fU */
        public AbstractC0973ax<Map.Entry<K, V>> iterator() {
            return this.f2497qv.mo3417fk();
        }

        @Override // com.applovin.exoplayer2.common.p025a.AbstractC0990q
        /* renamed from: fZ */
        boolean mo3366fZ() {
            return this.f2497qv.m3548fZ();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return this.f2497qv.size();
        }

        @Override // com.applovin.exoplayer2.common.p025a.AbstractC0990q, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return this.f2497qv.mo3329h(entry.getKey(), entry.getValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.applovin.exoplayer2.common.p025a.AbstractC0979f
    /* renamed from: gv, reason: merged with bridge method [inline-methods] */
    public AbstractC0973ax<Map.Entry<K, V>> mo3417fk() {
        return new AbstractC0973ax<Map.Entry<K, V>>() { // from class: com.applovin.exoplayer2.common.a.v.1

            /* renamed from: qo */
            final Iterator<? extends Map.Entry<K, ? extends AbstractC0990q<V>>> f2487qo;

            /* renamed from: qp */
            K f2488qp = null;

            /* renamed from: qq */
            Iterator<V> f2489qq = C0998y.m3582gB();

            {
                this.f2487qo = AbstractC0995v.this.f2486qn.entrySet().iterator();
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f2489qq.hasNext() || this.f2487qo.hasNext();
            }

            @Override // java.util.Iterator
            /* renamed from: fp, reason: merged with bridge method [inline-methods] */
            public Map.Entry<K, V> next() {
                if (!this.f2489qq.hasNext()) {
                    Map.Entry<K, ? extends AbstractC0990q<V>> next = this.f2487qo.next();
                    this.f2488qp = next.getKey();
                    this.f2489qq = next.getValue().iterator();
                }
                return C0951ab.m3315n(this.f2488qp, this.f2489qq.next());
            }
        };
    }

    @Override // com.applovin.exoplayer2.common.p025a.AbstractC0979f, com.applovin.exoplayer2.common.p025a.InterfaceC0952ac
    /* renamed from: go, reason: merged with bridge method [inline-methods] */
    public AbstractC0990q<V> values() {
        return (AbstractC0990q) super.values();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.applovin.exoplayer2.common.p025a.AbstractC0979f
    /* renamed from: gp, reason: merged with bridge method [inline-methods] */
    public AbstractC0990q<V> mo3413fg() {
        return new c(this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.applovin.exoplayer2.common.p025a.AbstractC0979f
    /* renamed from: gw, reason: merged with bridge method [inline-methods] */
    public AbstractC0973ax<V> mo3414fh() {
        return new AbstractC0973ax<V>() { // from class: com.applovin.exoplayer2.common.a.v.2

            /* renamed from: qq */
            Iterator<V> f2491qq = C0998y.m3582gB();

            /* renamed from: qs */
            Iterator<? extends AbstractC0990q<V>> f2493qs;

            {
                this.f2493qs = AbstractC0995v.this.f2486qn.values().iterator();
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f2491qq.hasNext() || this.f2493qs.hasNext();
            }

            @Override // java.util.Iterator
            public V next() {
                if (!this.f2491qq.hasNext()) {
                    this.f2491qq = this.f2493qs.next().iterator();
                }
                return this.f2491qq.next();
            }
        };
    }

    /* renamed from: com.applovin.exoplayer2.common.a.v$c */
    private static final class c<K, V> extends AbstractC0990q<V> {

        /* renamed from: qv */
        private final transient AbstractC0995v<K, V> f2498qv;

        @Override // com.applovin.exoplayer2.common.p025a.AbstractC0990q
        /* renamed from: fZ */
        boolean mo3366fZ() {
            return true;
        }

        c(AbstractC0995v<K, V> abstractC0995v) {
            this.f2498qv = abstractC0995v;
        }

        @Override // com.applovin.exoplayer2.common.p025a.AbstractC0990q, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@NullableDecl Object obj) {
            return this.f2498qv.containsValue(obj);
        }

        @Override // com.applovin.exoplayer2.common.p025a.AbstractC0990q, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* renamed from: fU */
        public AbstractC0973ax<V> iterator() {
            return this.f2498qv.mo3414fh();
        }

        @Override // com.applovin.exoplayer2.common.p025a.AbstractC0990q
        /* renamed from: a */
        int mo3362a(Object[] objArr, int i2) {
            AbstractC0973ax<? extends AbstractC0990q<V>> it = this.f2498qv.f2486qn.values().iterator();
            while (it.hasNext()) {
                i2 = it.next().mo3362a(objArr, i2);
            }
            return i2;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return this.f2498qv.size();
        }
    }
}
