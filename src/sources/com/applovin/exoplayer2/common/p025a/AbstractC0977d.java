package com.applovin.exoplayer2.common.p025a;

import com.applovin.exoplayer2.common.base.Preconditions;
import com.applovin.exoplayer2.common.p025a.AbstractC0979f;
import com.applovin.exoplayer2.common.p025a.C0951ab;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.RandomAccess;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import org.checkerframework.checker.nullness.compatqual.MonotonicNonNullDecl;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* renamed from: com.applovin.exoplayer2.common.a.d */
/* loaded from: classes.dex */
abstract class AbstractC0977d<K, V> extends AbstractC0979f<K, V> implements Serializable {

    /* renamed from: pf */
    private transient Map<K, Collection<V>> f2392pf;

    /* renamed from: pg */
    private transient int f2393pg;

    /* renamed from: fd */
    abstract Collection<V> mo3342fd();

    /* renamed from: a */
    static /* synthetic */ int m3402a(AbstractC0977d abstractC0977d, int i2) {
        int i3 = abstractC0977d.f2393pg + i2;
        abstractC0977d.f2393pg = i3;
        return i3;
    }

    /* renamed from: b */
    static /* synthetic */ int m3405b(AbstractC0977d abstractC0977d) {
        int i2 = abstractC0977d.f2393pg;
        abstractC0977d.f2393pg = i2 - 1;
        return i2;
    }

    /* renamed from: b */
    static /* synthetic */ int m3406b(AbstractC0977d abstractC0977d, int i2) {
        int i3 = abstractC0977d.f2393pg - i2;
        abstractC0977d.f2393pg = i3;
        return i3;
    }

    /* renamed from: c */
    static /* synthetic */ int m3408c(AbstractC0977d abstractC0977d) {
        int i2 = abstractC0977d.f2393pg;
        abstractC0977d.f2393pg = i2 + 1;
        return i2;
    }

    protected AbstractC0977d(Map<K, Collection<V>> map) {
        Preconditions.checkArgument(map.isEmpty());
        this.f2392pf = map;
    }

    /* renamed from: l */
    Collection<V> m3419l(@NullableDecl K k2) {
        return mo3342fd();
    }

    @Override // com.applovin.exoplayer2.common.p025a.InterfaceC0952ac
    public int size() {
        return this.f2393pg;
    }

    @Override // com.applovin.exoplayer2.common.p025a.AbstractC0979f, com.applovin.exoplayer2.common.p025a.InterfaceC0952ac
    /* renamed from: c */
    public boolean mo3327c(@NullableDecl K k2, @NullableDecl V v) {
        Collection<V> collection = this.f2392pf.get(k2);
        if (collection == null) {
            Collection<V> m3419l = m3419l(k2);
            if (m3419l.add(v)) {
                this.f2393pg++;
                this.f2392pf.put(k2, m3419l);
                return true;
            }
            throw new AssertionError("New Collection violated the Collection spec");
        }
        if (!collection.add(v)) {
            return false;
        }
        this.f2393pg++;
        return true;
    }

    /* renamed from: a */
    <E> Collection<E> mo3400a(Collection<E> collection) {
        return Collections.unmodifiableCollection(collection);
    }

    @Override // com.applovin.exoplayer2.common.p025a.InterfaceC0952ac
    public void clear() {
        Iterator<Collection<V>> it = this.f2392pf.values().iterator();
        while (it.hasNext()) {
            it.next().clear();
        }
        this.f2392pf.clear();
        this.f2393pg = 0;
    }

    @Override // com.applovin.exoplayer2.common.p025a.InterfaceC0952ac
    /* renamed from: k */
    public Collection<V> mo3331k(@NullableDecl K k2) {
        Collection<V> collection = this.f2392pf.get(k2);
        if (collection == null) {
            collection = m3419l(k2);
        }
        return mo3399a((AbstractC0977d<K, V>) k2, (Collection) collection);
    }

    /* renamed from: a */
    Collection<V> mo3399a(@NullableDecl K k2, Collection<V> collection) {
        return new i(k2, collection, null);
    }

    /* renamed from: a */
    final List<V> m3411a(@NullableDecl K k2, List<V> list, @NullableDecl AbstractC0977d<K, V>.i iVar) {
        if (list instanceof RandomAccess) {
            return new f(k2, list, iVar);
        }
        return new j(k2, list, iVar);
    }

    /* renamed from: com.applovin.exoplayer2.common.a.d$i */
    class i extends AbstractCollection<V> {

        /* renamed from: pn */
        @NullableDecl
        final K f2418pn;

        /* renamed from: pt */
        Collection<V> f2419pt;

        /* renamed from: pu */
        @NullableDecl
        final AbstractC0977d<K, V>.i f2420pu;

        /* renamed from: pv */
        @NullableDecl
        final Collection<V> f2421pv;

        i(@NullableDecl K k2, Collection<V> collection, @NullableDecl AbstractC0977d<K, V>.i iVar) {
            this.f2418pn = k2;
            this.f2419pt = collection;
            this.f2420pu = iVar;
            this.f2421pv = iVar == null ? null : iVar.m3445fz();
        }

        /* renamed from: fw */
        void m3442fw() {
            Collection<V> collection;
            AbstractC0977d<K, V>.i iVar = this.f2420pu;
            if (iVar != null) {
                iVar.m3442fw();
                if (this.f2420pu.m3445fz() != this.f2421pv) {
                    throw new ConcurrentModificationException();
                }
            } else {
                if (!this.f2419pt.isEmpty() || (collection = (Collection) AbstractC0977d.this.f2392pf.get(this.f2418pn)) == null) {
                    return;
                }
                this.f2419pt = collection;
            }
        }

        /* renamed from: fx */
        void m3443fx() {
            AbstractC0977d<K, V>.i iVar = this.f2420pu;
            if (iVar != null) {
                iVar.m3443fx();
            } else if (this.f2419pt.isEmpty()) {
                AbstractC0977d.this.f2392pf.remove(this.f2418pn);
            }
        }

        K getKey() {
            return this.f2418pn;
        }

        /* renamed from: fy */
        void m3444fy() {
            AbstractC0977d<K, V>.i iVar = this.f2420pu;
            if (iVar == null) {
                AbstractC0977d.this.f2392pf.put(this.f2418pn, this.f2419pt);
            } else {
                iVar.m3444fy();
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            m3442fw();
            return this.f2419pt.size();
        }

        @Override // java.util.Collection
        public boolean equals(@NullableDecl Object obj) {
            if (obj == this) {
                return true;
            }
            m3442fw();
            return this.f2419pt.equals(obj);
        }

        @Override // java.util.Collection
        public int hashCode() {
            m3442fw();
            return this.f2419pt.hashCode();
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            m3442fw();
            return this.f2419pt.toString();
        }

        /* renamed from: fz */
        Collection<V> m3445fz() {
            return this.f2419pt;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            m3442fw();
            return new a();
        }

        /* renamed from: com.applovin.exoplayer2.common.a.d$i$a */
        class a implements Iterator<V> {

            /* renamed from: pk */
            final Iterator<V> f2422pk;

            /* renamed from: pw */
            final Collection<V> f2423pw;

            a() {
                this.f2423pw = i.this.f2419pt;
                this.f2422pk = AbstractC0977d.m3407b(i.this.f2419pt);
            }

            a(Iterator<V> it) {
                this.f2423pw = i.this.f2419pt;
                this.f2422pk = it;
            }

            /* renamed from: fB */
            void m3446fB() {
                i.this.m3442fw();
                if (i.this.f2419pt != this.f2423pw) {
                    throw new ConcurrentModificationException();
                }
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                m3446fB();
                return this.f2422pk.hasNext();
            }

            @Override // java.util.Iterator
            public V next() {
                m3446fB();
                return this.f2422pk.next();
            }

            @Override // java.util.Iterator
            public void remove() {
                this.f2422pk.remove();
                AbstractC0977d.m3405b(AbstractC0977d.this);
                i.this.m3443fx();
            }

            /* renamed from: fC */
            Iterator<V> m3447fC() {
                m3446fB();
                return this.f2422pk;
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean add(V v) {
            m3442fw();
            boolean isEmpty = this.f2419pt.isEmpty();
            boolean add = this.f2419pt.add(v);
            if (add) {
                AbstractC0977d.m3408c(AbstractC0977d.this);
                if (isEmpty) {
                    m3444fy();
                }
            }
            return add;
        }

        /* renamed from: fA */
        AbstractC0977d<K, V>.i m3441fA() {
            return this.f2420pu;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean addAll(Collection<? extends V> collection) {
            if (collection.isEmpty()) {
                return false;
            }
            int size = size();
            boolean addAll = this.f2419pt.addAll(collection);
            if (addAll) {
                AbstractC0977d.m3402a(AbstractC0977d.this, this.f2419pt.size() - size);
                if (size == 0) {
                    m3444fy();
                }
            }
            return addAll;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            m3442fw();
            return this.f2419pt.contains(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean containsAll(Collection<?> collection) {
            m3442fw();
            return this.f2419pt.containsAll(collection);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            int size = size();
            if (size == 0) {
                return;
            }
            this.f2419pt.clear();
            AbstractC0977d.m3406b(AbstractC0977d.this, size);
            m3443fx();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object obj) {
            m3442fw();
            boolean remove = this.f2419pt.remove(obj);
            if (remove) {
                AbstractC0977d.m3405b(AbstractC0977d.this);
                m3443fx();
            }
            return remove;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean removeAll(Collection<?> collection) {
            if (collection.isEmpty()) {
                return false;
            }
            int size = size();
            boolean removeAll = this.f2419pt.removeAll(collection);
            if (removeAll) {
                AbstractC0977d.m3402a(AbstractC0977d.this, this.f2419pt.size() - size);
                m3443fx();
            }
            return removeAll;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean retainAll(Collection<?> collection) {
            Preconditions.checkNotNull(collection);
            int size = size();
            boolean retainAll = this.f2419pt.retainAll(collection);
            if (retainAll) {
                AbstractC0977d.m3402a(AbstractC0977d.this, this.f2419pt.size() - size);
                m3443fx();
            }
            return retainAll;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static <E> Iterator<E> m3407b(Collection<E> collection) {
        if (collection instanceof List) {
            return ((List) collection).listIterator();
        }
        return collection.iterator();
    }

    /* renamed from: com.applovin.exoplayer2.common.a.d$j */
    class j extends AbstractC0977d<K, V>.i implements List<V> {
        j(@NullableDecl K k2, List<V> list, @NullableDecl AbstractC0977d<K, V>.i iVar) {
            super(k2, list, iVar);
        }

        /* renamed from: fD */
        List<V> m3448fD() {
            return (List) m3445fz();
        }

        @Override // java.util.List
        public boolean addAll(int i2, Collection<? extends V> collection) {
            if (collection.isEmpty()) {
                return false;
            }
            int size = size();
            boolean addAll = m3448fD().addAll(i2, collection);
            if (addAll) {
                AbstractC0977d.m3402a(AbstractC0977d.this, m3445fz().size() - size);
                if (size == 0) {
                    m3444fy();
                }
            }
            return addAll;
        }

        @Override // java.util.List
        public V get(int i2) {
            m3442fw();
            return m3448fD().get(i2);
        }

        @Override // java.util.List
        public V set(int i2, V v) {
            m3442fw();
            return m3448fD().set(i2, v);
        }

        @Override // java.util.List
        public void add(int i2, V v) {
            m3442fw();
            boolean isEmpty = m3445fz().isEmpty();
            m3448fD().add(i2, v);
            AbstractC0977d.m3408c(AbstractC0977d.this);
            if (isEmpty) {
                m3444fy();
            }
        }

        @Override // java.util.List
        public V remove(int i2) {
            m3442fw();
            V remove = m3448fD().remove(i2);
            AbstractC0977d.m3405b(AbstractC0977d.this);
            m3443fx();
            return remove;
        }

        @Override // java.util.List
        public int indexOf(Object obj) {
            m3442fw();
            return m3448fD().indexOf(obj);
        }

        @Override // java.util.List
        public int lastIndexOf(Object obj) {
            m3442fw();
            return m3448fD().lastIndexOf(obj);
        }

        @Override // java.util.List
        public ListIterator<V> listIterator() {
            m3442fw();
            return new a();
        }

        @Override // java.util.List
        public ListIterator<V> listIterator(int i2) {
            m3442fw();
            return new a(i2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.List
        public List<V> subList(int i2, int i3) {
            m3442fw();
            return AbstractC0977d.this.m3411a(getKey(), m3448fD().subList(i2, i3), m3441fA() == null ? this : m3441fA());
        }

        /* renamed from: com.applovin.exoplayer2.common.a.d$j$a */
        private class a extends AbstractC0977d<K, V>.i.a implements ListIterator<V> {
            a() {
                super();
            }

            public a(int i2) {
                super(j.this.m3448fD().listIterator(i2));
            }

            /* renamed from: fE */
            private ListIterator<V> m3449fE() {
                return (ListIterator) m3447fC();
            }

            @Override // java.util.ListIterator
            public boolean hasPrevious() {
                return m3449fE().hasPrevious();
            }

            @Override // java.util.ListIterator
            public V previous() {
                return m3449fE().previous();
            }

            @Override // java.util.ListIterator
            public int nextIndex() {
                return m3449fE().nextIndex();
            }

            @Override // java.util.ListIterator
            public int previousIndex() {
                return m3449fE().previousIndex();
            }

            @Override // java.util.ListIterator
            public void set(V v) {
                m3449fE().set(v);
            }

            @Override // java.util.ListIterator
            public void add(V v) {
                boolean isEmpty = j.this.isEmpty();
                m3449fE().add(v);
                AbstractC0977d.m3408c(AbstractC0977d.this);
                if (isEmpty) {
                    j.this.m3444fy();
                }
            }
        }
    }

    /* renamed from: com.applovin.exoplayer2.common.a.d$f */
    private class f extends AbstractC0977d<K, V>.j implements RandomAccess {
        f(@NullableDecl K k2, List<V> list, @NullableDecl AbstractC0977d<K, V>.i iVar) {
            super(k2, list, iVar);
        }
    }

    @Override // com.applovin.exoplayer2.common.p025a.AbstractC0979f
    /* renamed from: fe */
    Set<K> mo3343fe() {
        return new c(this.f2392pf);
    }

    /* renamed from: ff */
    final Set<K> m3412ff() {
        Map<K, Collection<V>> map = this.f2392pf;
        if (map instanceof NavigableMap) {
            return new e((NavigableMap) this.f2392pf);
        }
        if (map instanceof SortedMap) {
            return new h((SortedMap) this.f2392pf);
        }
        return new c(this.f2392pf);
    }

    /* renamed from: com.applovin.exoplayer2.common.a.d$c */
    private class c extends C0951ab.c<K, Collection<V>> {
        c(Map<K, Collection<V>> map) {
            super(map);
        }

        @Override // com.applovin.exoplayer2.common.p025a.C0951ab.c, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            final Iterator<Map.Entry<K, Collection<V>>> it = m3322fo().entrySet().iterator();
            return new Iterator<K>() { // from class: com.applovin.exoplayer2.common.a.d.c.1

                /* renamed from: pp */
                @NullableDecl
                Map.Entry<K, Collection<V>> f2408pp;

                @Override // java.util.Iterator
                public boolean hasNext() {
                    return it.hasNext();
                }

                @Override // java.util.Iterator
                public K next() {
                    Map.Entry<K, Collection<V>> entry = (Map.Entry) it.next();
                    this.f2408pp = entry;
                    return entry.getKey();
                }

                @Override // java.util.Iterator
                public void remove() {
                    C0983j.m3451I(this.f2408pp != null);
                    Collection<V> value = this.f2408pp.getValue();
                    it.remove();
                    AbstractC0977d.m3406b(AbstractC0977d.this, value.size());
                    value.clear();
                    this.f2408pp = null;
                }
            };
        }

        @Override // com.applovin.exoplayer2.common.p025a.C0951ab.c, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            int i2;
            Collection<V> remove = m3322fo().remove(obj);
            if (remove != null) {
                i2 = remove.size();
                remove.clear();
                AbstractC0977d.m3406b(AbstractC0977d.this, i2);
            } else {
                i2 = 0;
            }
            return i2 > 0;
        }

        @Override // com.applovin.exoplayer2.common.p025a.C0951ab.c, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            C0998y.m3581e(iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean containsAll(Collection<?> collection) {
            return m3322fo().keySet().containsAll(collection);
        }

        @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
        public boolean equals(@NullableDecl Object obj) {
            return this == obj || m3322fo().keySet().equals(obj);
        }

        @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
        public int hashCode() {
            return m3322fo().keySet().hashCode();
        }
    }

    /* renamed from: com.applovin.exoplayer2.common.a.d$h */
    private class h extends AbstractC0977d<K, V>.c implements SortedSet<K> {
        h(SortedMap<K, Collection<V>> sortedMap) {
            super(sortedMap);
        }

        /* renamed from: fv */
        SortedMap<K, Collection<V>> mo3437fv() {
            return (SortedMap) super.m3322fo();
        }

        @Override // java.util.SortedSet
        public Comparator<? super K> comparator() {
            return mo3437fv().comparator();
        }

        @Override // java.util.SortedSet
        public K first() {
            return mo3437fv().firstKey();
        }

        public SortedSet<K> headSet(K k2) {
            return new h(mo3437fv().headMap(k2));
        }

        @Override // java.util.SortedSet
        public K last() {
            return mo3437fv().lastKey();
        }

        public SortedSet<K> subSet(K k2, K k3) {
            return new h(mo3437fv().subMap(k2, k3));
        }

        public SortedSet<K> tailSet(K k2) {
            return new h(mo3437fv().tailMap(k2));
        }
    }

    /* renamed from: com.applovin.exoplayer2.common.a.d$e */
    class e extends AbstractC0977d<K, V>.h implements NavigableSet<K> {
        e(NavigableMap<K, Collection<V>> navigableMap) {
            super(navigableMap);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.applovin.exoplayer2.common.p025a.AbstractC0977d.h
        /* renamed from: fq, reason: merged with bridge method [inline-methods] */
        public NavigableMap<K, Collection<V>> mo3437fv() {
            return (NavigableMap) super.mo3437fv();
        }

        @Override // java.util.NavigableSet
        public K lower(K k2) {
            return mo3437fv().lowerKey(k2);
        }

        @Override // java.util.NavigableSet
        public K floor(K k2) {
            return mo3437fv().floorKey(k2);
        }

        @Override // java.util.NavigableSet
        public K ceiling(K k2) {
            return mo3437fv().ceilingKey(k2);
        }

        @Override // java.util.NavigableSet
        public K higher(K k2) {
            return mo3437fv().higherKey(k2);
        }

        @Override // java.util.NavigableSet
        public K pollFirst() {
            return (K) C0998y.m3580d(iterator());
        }

        @Override // java.util.NavigableSet
        public K pollLast() {
            return (K) C0998y.m3580d(descendingIterator());
        }

        @Override // java.util.NavigableSet
        public NavigableSet<K> descendingSet() {
            return new e(mo3437fv().descendingMap());
        }

        @Override // java.util.NavigableSet
        public Iterator<K> descendingIterator() {
            return descendingSet().iterator();
        }

        @Override // com.applovin.exoplayer2.common.p025a.AbstractC0977d.h, java.util.SortedSet, java.util.NavigableSet
        /* renamed from: q, reason: merged with bridge method [inline-methods] */
        public NavigableSet<K> headSet(K k2) {
            return headSet(k2, false);
        }

        @Override // java.util.NavigableSet
        public NavigableSet<K> headSet(K k2, boolean z) {
            return new e(mo3437fv().headMap(k2, z));
        }

        @Override // com.applovin.exoplayer2.common.p025a.AbstractC0977d.h, java.util.SortedSet, java.util.NavigableSet
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public NavigableSet<K> subSet(K k2, K k3) {
            return subSet(k2, true, k3, false);
        }

        @Override // java.util.NavigableSet
        public NavigableSet<K> subSet(K k2, boolean z, K k3, boolean z2) {
            return new e(mo3437fv().subMap(k2, z, k3, z2));
        }

        @Override // com.applovin.exoplayer2.common.p025a.AbstractC0977d.h, java.util.SortedSet, java.util.NavigableSet
        /* renamed from: r, reason: merged with bridge method [inline-methods] */
        public NavigableSet<K> tailSet(K k2) {
            return tailSet(k2, true);
        }

        @Override // java.util.NavigableSet
        public NavigableSet<K> tailSet(K k2, boolean z) {
            return new e(mo3437fv().tailMap(k2, z));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: m */
    public void m3410m(Object obj) {
        Collection collection = (Collection) C0951ab.m3308c(this.f2392pf, obj);
        if (collection != null) {
            int size = collection.size();
            collection.clear();
            this.f2393pg -= size;
        }
    }

    /* renamed from: com.applovin.exoplayer2.common.a.d$b */
    private abstract class b<T> implements Iterator<T> {

        /* renamed from: pm */
        final Iterator<Map.Entry<K, Collection<V>>> f2404pm;

        /* renamed from: pn */
        @NullableDecl
        K f2405pn = null;

        /* renamed from: pl */
        @MonotonicNonNullDecl
        Collection<V> f2403pl = null;

        /* renamed from: po */
        Iterator<V> f2406po = C0998y.m3584gD();

        /* renamed from: d */
        abstract T mo3420d(K k2, V v);

        b() {
            this.f2404pm = AbstractC0977d.this.f2392pf.entrySet().iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f2404pm.hasNext() || this.f2406po.hasNext();
        }

        @Override // java.util.Iterator
        public T next() {
            if (!this.f2406po.hasNext()) {
                Map.Entry<K, Collection<V>> next = this.f2404pm.next();
                this.f2405pn = next.getKey();
                Collection<V> value = next.getValue();
                this.f2403pl = value;
                this.f2406po = value.iterator();
            }
            return mo3420d(this.f2405pn, this.f2406po.next());
        }

        @Override // java.util.Iterator
        public void remove() {
            this.f2406po.remove();
            if (this.f2403pl.isEmpty()) {
                this.f2404pm.remove();
            }
            AbstractC0977d.m3405b(AbstractC0977d.this);
        }
    }

    @Override // com.applovin.exoplayer2.common.p025a.AbstractC0979f, com.applovin.exoplayer2.common.p025a.InterfaceC0952ac
    public Collection<V> values() {
        return super.values();
    }

    @Override // com.applovin.exoplayer2.common.p025a.AbstractC0979f
    /* renamed from: fg */
    Collection<V> mo3413fg() {
        return new AbstractC0979f.c();
    }

    @Override // com.applovin.exoplayer2.common.p025a.AbstractC0979f
    /* renamed from: fh */
    Iterator<V> mo3414fh() {
        return new AbstractC0977d<K, V>.b<V>() { // from class: com.applovin.exoplayer2.common.a.d.1
            @Override // com.applovin.exoplayer2.common.p025a.AbstractC0977d.b
            /* renamed from: d */
            V mo3420d(K k2, V v) {
                return v;
            }
        };
    }

    @Override // com.applovin.exoplayer2.common.p025a.AbstractC0979f
    /* renamed from: fi */
    public Collection<Map.Entry<K, V>> mo3415fi() {
        return super.mo3415fi();
    }

    @Override // com.applovin.exoplayer2.common.p025a.AbstractC0979f
    /* renamed from: fj */
    Collection<Map.Entry<K, V>> mo3416fj() {
        if (this instanceof InterfaceC0965ap) {
            return new AbstractC0979f.b();
        }
        return new AbstractC0979f.a();
    }

    @Override // com.applovin.exoplayer2.common.p025a.AbstractC0979f
    /* renamed from: fk */
    Iterator<Map.Entry<K, V>> mo3417fk() {
        return new AbstractC0977d<K, V>.b<Map.Entry<K, V>>() { // from class: com.applovin.exoplayer2.common.a.d.2
            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // com.applovin.exoplayer2.common.p025a.AbstractC0977d.b
            /* renamed from: e, reason: merged with bridge method [inline-methods] */
            public Map.Entry<K, V> mo3420d(K k2, V v) {
                return C0951ab.m3315n(k2, v);
            }
        };
    }

    @Override // com.applovin.exoplayer2.common.p025a.AbstractC0979f
    /* renamed from: fl */
    Map<K, Collection<V>> mo3344fl() {
        return new a(this.f2392pf);
    }

    /* renamed from: fm */
    final Map<K, Collection<V>> m3418fm() {
        Map<K, Collection<V>> map = this.f2392pf;
        if (map instanceof NavigableMap) {
            return new d((NavigableMap) this.f2392pf);
        }
        if (map instanceof SortedMap) {
            return new g((SortedMap) this.f2392pf);
        }
        return new a(this.f2392pf);
    }

    /* renamed from: com.applovin.exoplayer2.common.a.d$a */
    private class a extends C0951ab.e<K, Collection<V>> {

        /* renamed from: pi */
        final transient Map<K, Collection<V>> f2397pi;

        a(Map<K, Collection<V>> map) {
            this.f2397pi = map;
        }

        @Override // com.applovin.exoplayer2.common.p025a.C0951ab.e
        /* renamed from: fn */
        protected Set<Map.Entry<K, Collection<V>>> mo3326fn() {
            return new C9410a();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return C0951ab.m3306b(this.f2397pi, obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public Collection<V> get(Object obj) {
            Collection<V> collection = (Collection) C0951ab.m3304a(this.f2397pi, obj);
            if (collection == null) {
                return null;
            }
            return AbstractC0977d.this.mo3399a((AbstractC0977d) obj, (Collection) collection);
        }

        @Override // com.applovin.exoplayer2.common.p025a.C0951ab.e, java.util.AbstractMap, java.util.Map
        public Set<K> keySet() {
            return AbstractC0977d.this.keySet();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return this.f2397pi.size();
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* renamed from: n, reason: merged with bridge method [inline-methods] */
        public Collection<V> remove(Object obj) {
            Collection<V> remove = this.f2397pi.remove(obj);
            if (remove == null) {
                return null;
            }
            Collection<V> mo3342fd = AbstractC0977d.this.mo3342fd();
            mo3342fd.addAll(remove);
            AbstractC0977d.m3406b(AbstractC0977d.this, remove.size());
            remove.clear();
            return mo3342fd;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean equals(@NullableDecl Object obj) {
            return this == obj || this.f2397pi.equals(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int hashCode() {
            return this.f2397pi.hashCode();
        }

        @Override // java.util.AbstractMap
        public String toString() {
            return this.f2397pi.toString();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public void clear() {
            if (this.f2397pi == AbstractC0977d.this.f2392pf) {
                AbstractC0977d.this.clear();
            } else {
                C0998y.m3581e(new b());
            }
        }

        /* renamed from: a */
        Map.Entry<K, Collection<V>> m3422a(Map.Entry<K, Collection<V>> entry) {
            K key = entry.getKey();
            return C0951ab.m3315n(key, AbstractC0977d.this.mo3399a((AbstractC0977d) key, (Collection) entry.getValue()));
        }

        /* renamed from: com.applovin.exoplayer2.common.a.d$a$a, reason: collision with other inner class name */
        class C9410a extends C0951ab.b<K, Collection<V>> {
            C9410a() {
            }

            @Override // com.applovin.exoplayer2.common.p025a.C0951ab.b
            /* renamed from: fo */
            Map<K, Collection<V>> mo3321fo() {
                return a.this;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<Map.Entry<K, Collection<V>>> iterator() {
                return a.this.new b();
            }

            @Override // com.applovin.exoplayer2.common.p025a.C0951ab.b, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(Object obj) {
                return C0984k.m3454a(a.this.f2397pi.entrySet(), obj);
            }

            @Override // com.applovin.exoplayer2.common.p025a.C0951ab.b, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(Object obj) {
                if (!contains(obj)) {
                    return false;
                }
                AbstractC0977d.this.m3410m(((Map.Entry) obj).getKey());
                return true;
            }
        }

        /* renamed from: com.applovin.exoplayer2.common.a.d$a$b */
        class b implements Iterator<Map.Entry<K, Collection<V>>> {

            /* renamed from: pk */
            final Iterator<Map.Entry<K, Collection<V>>> f2400pk;

            /* renamed from: pl */
            @NullableDecl
            Collection<V> f2401pl;

            b() {
                this.f2400pk = a.this.f2397pi.entrySet().iterator();
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f2400pk.hasNext();
            }

            @Override // java.util.Iterator
            /* renamed from: fp, reason: merged with bridge method [inline-methods] */
            public Map.Entry<K, Collection<V>> next() {
                Map.Entry<K, Collection<V>> next = this.f2400pk.next();
                this.f2401pl = next.getValue();
                return a.this.m3422a(next);
            }

            @Override // java.util.Iterator
            public void remove() {
                C0983j.m3451I(this.f2401pl != null);
                this.f2400pk.remove();
                AbstractC0977d.m3406b(AbstractC0977d.this, this.f2401pl.size());
                this.f2401pl.clear();
                this.f2401pl = null;
            }
        }
    }

    /* renamed from: com.applovin.exoplayer2.common.a.d$g */
    private class g extends AbstractC0977d<K, V>.a implements SortedMap<K, Collection<V>> {

        /* renamed from: ps */
        @MonotonicNonNullDecl
        SortedSet<K> f2415ps;

        g(SortedMap<K, Collection<V>> sortedMap) {
            super(sortedMap);
        }

        /* renamed from: fv */
        SortedMap<K, Collection<V>> mo3433fv() {
            return (SortedMap) this.f2397pi;
        }

        @Override // java.util.SortedMap
        public Comparator<? super K> comparator() {
            return mo3433fv().comparator();
        }

        @Override // java.util.SortedMap
        public K firstKey() {
            return mo3433fv().firstKey();
        }

        @Override // java.util.SortedMap
        public K lastKey() {
            return mo3433fv().lastKey();
        }

        public SortedMap<K, Collection<V>> headMap(K k2) {
            return new g(mo3433fv().headMap(k2));
        }

        public SortedMap<K, Collection<V>> subMap(K k2, K k3) {
            return new g(mo3433fv().subMap(k2, k3));
        }

        public SortedMap<K, Collection<V>> tailMap(K k2) {
            return new g(mo3433fv().tailMap(k2));
        }

        @Override // com.applovin.exoplayer2.common.p025a.AbstractC0977d.a, com.applovin.exoplayer2.common.p025a.C0951ab.e, java.util.AbstractMap, java.util.Map
        /* renamed from: fu */
        public SortedSet<K> keySet() {
            SortedSet<K> sortedSet = this.f2415ps;
            if (sortedSet != null) {
                return sortedSet;
            }
            SortedSet<K> mo3431ft = mo3431ft();
            this.f2415ps = mo3431ft;
            return mo3431ft;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.applovin.exoplayer2.common.p025a.C0951ab.e
        /* renamed from: ft */
        public SortedSet<K> mo3431ft() {
            return new h(mo3433fv());
        }
    }

    /* renamed from: com.applovin.exoplayer2.common.a.d$d */
    class d extends AbstractC0977d<K, V>.g implements NavigableMap<K, Collection<V>> {
        d(NavigableMap<K, Collection<V>> navigableMap) {
            super(navigableMap);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.applovin.exoplayer2.common.p025a.AbstractC0977d.g
        /* renamed from: fq, reason: merged with bridge method [inline-methods] */
        public NavigableMap<K, Collection<V>> mo3433fv() {
            return (NavigableMap) super.mo3433fv();
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> lowerEntry(K k2) {
            Map.Entry<K, Collection<V>> lowerEntry = mo3433fv().lowerEntry(k2);
            if (lowerEntry == null) {
                return null;
            }
            return m3422a(lowerEntry);
        }

        @Override // java.util.NavigableMap
        public K lowerKey(K k2) {
            return mo3433fv().lowerKey(k2);
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> floorEntry(K k2) {
            Map.Entry<K, Collection<V>> floorEntry = mo3433fv().floorEntry(k2);
            if (floorEntry == null) {
                return null;
            }
            return m3422a(floorEntry);
        }

        @Override // java.util.NavigableMap
        public K floorKey(K k2) {
            return mo3433fv().floorKey(k2);
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> ceilingEntry(K k2) {
            Map.Entry<K, Collection<V>> ceilingEntry = mo3433fv().ceilingEntry(k2);
            if (ceilingEntry == null) {
                return null;
            }
            return m3422a(ceilingEntry);
        }

        @Override // java.util.NavigableMap
        public K ceilingKey(K k2) {
            return mo3433fv().ceilingKey(k2);
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> higherEntry(K k2) {
            Map.Entry<K, Collection<V>> higherEntry = mo3433fv().higherEntry(k2);
            if (higherEntry == null) {
                return null;
            }
            return m3422a(higherEntry);
        }

        @Override // java.util.NavigableMap
        public K higherKey(K k2) {
            return mo3433fv().higherKey(k2);
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> firstEntry() {
            Map.Entry<K, Collection<V>> firstEntry = mo3433fv().firstEntry();
            if (firstEntry == null) {
                return null;
            }
            return m3422a(firstEntry);
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> lastEntry() {
            Map.Entry<K, Collection<V>> lastEntry = mo3433fv().lastEntry();
            if (lastEntry == null) {
                return null;
            }
            return m3422a(lastEntry);
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> pollFirstEntry() {
            return m3426a(entrySet().iterator());
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> pollLastEntry() {
            return m3426a(descendingMap().entrySet().iterator());
        }

        /* renamed from: a */
        Map.Entry<K, Collection<V>> m3426a(Iterator<Map.Entry<K, Collection<V>>> it) {
            if (!it.hasNext()) {
                return null;
            }
            Map.Entry<K, Collection<V>> next = it.next();
            Collection<V> mo3342fd = AbstractC0977d.this.mo3342fd();
            mo3342fd.addAll(next.getValue());
            it.remove();
            return C0951ab.m3315n(next.getKey(), AbstractC0977d.this.mo3400a(mo3342fd));
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, Collection<V>> descendingMap() {
            return new d(mo3433fv().descendingMap());
        }

        @Override // com.applovin.exoplayer2.common.p025a.AbstractC0977d.g, com.applovin.exoplayer2.common.p025a.AbstractC0977d.a, com.applovin.exoplayer2.common.p025a.C0951ab.e, java.util.AbstractMap, java.util.Map
        /* renamed from: fr, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public NavigableSet<K> keySet() {
            return (NavigableSet) super.keySet();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.applovin.exoplayer2.common.p025a.AbstractC0977d.g
        /* renamed from: fs, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public NavigableSet<K> mo3431ft() {
            return new e(mo3433fv());
        }

        @Override // java.util.NavigableMap
        public NavigableSet<K> navigableKeySet() {
            return mo3432fu();
        }

        @Override // java.util.NavigableMap
        public NavigableSet<K> descendingKeySet() {
            return descendingMap().navigableKeySet();
        }

        @Override // com.applovin.exoplayer2.common.p025a.AbstractC0977d.g, java.util.SortedMap, java.util.NavigableMap
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public NavigableMap<K, Collection<V>> subMap(K k2, K k3) {
            return subMap(k2, true, k3, false);
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, Collection<V>> subMap(K k2, boolean z, K k3, boolean z2) {
            return new d(mo3433fv().subMap(k2, z, k3, z2));
        }

        @Override // com.applovin.exoplayer2.common.p025a.AbstractC0977d.g, java.util.SortedMap, java.util.NavigableMap
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public NavigableMap<K, Collection<V>> headMap(K k2) {
            return headMap(k2, false);
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, Collection<V>> headMap(K k2, boolean z) {
            return new d(mo3433fv().headMap(k2, z));
        }

        @Override // com.applovin.exoplayer2.common.p025a.AbstractC0977d.g, java.util.SortedMap, java.util.NavigableMap
        /* renamed from: p, reason: merged with bridge method [inline-methods] */
        public NavigableMap<K, Collection<V>> tailMap(K k2) {
            return tailMap(k2, true);
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, Collection<V>> tailMap(K k2, boolean z) {
            return new d(mo3433fv().tailMap(k2, z));
        }
    }
}
