package com.applovin.exoplayer2.common.p025a;

import com.applovin.exoplayer2.common.p025a.C0954ae;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.checkerframework.checker.nullness.compatqual.MonotonicNonNullDecl;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* renamed from: com.applovin.exoplayer2.common.a.f */
/* loaded from: classes.dex */
abstract class AbstractC0979f<K, V> implements InterfaceC0952ac<K, V> {

    /* renamed from: pA */
    @MonotonicNonNullDecl
    private transient Set<K> f2427pA;

    /* renamed from: pB */
    @MonotonicNonNullDecl
    private transient Collection<V> f2428pB;

    /* renamed from: pC */
    @MonotonicNonNullDecl
    private transient Map<K, Collection<V>> f2429pC;

    /* renamed from: pz */
    @MonotonicNonNullDecl
    private transient Collection<Map.Entry<K, V>> f2430pz;

    /* renamed from: fe */
    abstract Set<K> mo3343fe();

    /* renamed from: fg */
    abstract Collection<V> mo3413fg();

    /* renamed from: fj */
    abstract Collection<Map.Entry<K, V>> mo3416fj();

    /* renamed from: fk */
    abstract Iterator<Map.Entry<K, V>> mo3417fk();

    /* renamed from: fl */
    abstract Map<K, Collection<V>> mo3344fl();

    AbstractC0979f() {
    }

    public boolean containsValue(@NullableDecl Object obj) {
        Iterator<Collection<V>> it = mo3328fc().values().iterator();
        while (it.hasNext()) {
            if (it.next().contains(obj)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.applovin.exoplayer2.common.p025a.InterfaceC0952ac
    /* renamed from: h */
    public boolean mo3329h(@NullableDecl Object obj, @NullableDecl Object obj2) {
        Collection<V> collection = mo3328fc().get(obj);
        return collection != null && collection.contains(obj2);
    }

    @Override // com.applovin.exoplayer2.common.p025a.InterfaceC0952ac
    /* renamed from: i */
    public boolean mo3330i(@NullableDecl Object obj, @NullableDecl Object obj2) {
        Collection<V> collection = mo3328fc().get(obj);
        return collection != null && collection.remove(obj2);
    }

    @Override // com.applovin.exoplayer2.common.p025a.InterfaceC0952ac
    /* renamed from: c */
    public boolean mo3327c(@NullableDecl K k2, @NullableDecl V v) {
        return mo3331k(k2).add(v);
    }

    /* renamed from: fi */
    public Collection<Map.Entry<K, V>> mo3415fi() {
        Collection<Map.Entry<K, V>> collection = this.f2430pz;
        if (collection != null) {
            return collection;
        }
        Collection<Map.Entry<K, V>> mo3416fj = mo3416fj();
        this.f2430pz = mo3416fj;
        return mo3416fj;
    }

    /* renamed from: com.applovin.exoplayer2.common.a.f$a */
    class a extends C0954ae.b<K, V> {
        a() {
        }

        @Override // com.applovin.exoplayer2.common.p025a.C0954ae.b
        /* renamed from: fF */
        InterfaceC0952ac<K, V> mo3345fF() {
            return AbstractC0979f.this;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<Map.Entry<K, V>> iterator() {
            return AbstractC0979f.this.mo3417fk();
        }
    }

    /* renamed from: com.applovin.exoplayer2.common.a.f$b */
    class b extends AbstractC0979f<K, V>.a implements Set<Map.Entry<K, V>> {
        b() {
            super();
        }

        @Override // java.util.Collection, java.util.Set
        public int hashCode() {
            return C0966aq.m3384a(this);
        }

        @Override // java.util.Collection, java.util.Set
        public boolean equals(@NullableDecl Object obj) {
            return C0966aq.m3386a(this, obj);
        }
    }

    public Set<K> keySet() {
        Set<K> set = this.f2427pA;
        if (set != null) {
            return set;
        }
        Set<K> mo3343fe = mo3343fe();
        this.f2427pA = mo3343fe;
        return mo3343fe;
    }

    @Override // com.applovin.exoplayer2.common.p025a.InterfaceC0952ac
    public Collection<V> values() {
        Collection<V> collection = this.f2428pB;
        if (collection != null) {
            return collection;
        }
        Collection<V> mo3413fg = mo3413fg();
        this.f2428pB = mo3413fg;
        return mo3413fg;
    }

    /* renamed from: com.applovin.exoplayer2.common.a.f$c */
    class c extends AbstractCollection<V> {
        c() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            return AbstractC0979f.this.mo3414fh();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return AbstractC0979f.this.size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(@NullableDecl Object obj) {
            return AbstractC0979f.this.containsValue(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            AbstractC0979f.this.clear();
        }
    }

    /* renamed from: fh */
    Iterator<V> mo3414fh() {
        return C0951ab.m3314h(mo3415fi().iterator());
    }

    @Override // com.applovin.exoplayer2.common.p025a.InterfaceC0952ac
    /* renamed from: fc */
    public Map<K, Collection<V>> mo3328fc() {
        Map<K, Collection<V>> map = this.f2429pC;
        if (map != null) {
            return map;
        }
        Map<K, Collection<V>> mo3344fl = mo3344fl();
        this.f2429pC = mo3344fl;
        return mo3344fl;
    }

    public boolean equals(@NullableDecl Object obj) {
        return C0954ae.m3340a(this, obj);
    }

    public int hashCode() {
        return mo3328fc().hashCode();
    }

    public String toString() {
        return mo3328fc().toString();
    }
}
