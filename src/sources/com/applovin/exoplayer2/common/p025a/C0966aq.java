package com.applovin.exoplayer2.common.p025a;

import com.applovin.exoplayer2.common.base.Preconditions;
import java.util.AbstractSet;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* renamed from: com.applovin.exoplayer2.common.a.aq */
/* loaded from: classes.dex */
public final class C0966aq {

    /* renamed from: com.applovin.exoplayer2.common.a.aq$a */
    static abstract class a<E> extends AbstractSet<E> {
        a() {
        }

        @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean removeAll(Collection<?> collection) {
            return C0966aq.m3387a((Set<?>) this, collection);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean retainAll(Collection<?> collection) {
            return super.retainAll((Collection) Preconditions.checkNotNull(collection));
        }
    }

    /* renamed from: gS */
    public static <E> HashSet<E> m3390gS() {
        return new HashSet<>();
    }

    /* renamed from: bp */
    public static <E> HashSet<E> m3389bp(int i2) {
        return new HashSet<>(C0951ab.m3307bl(i2));
    }

    /* renamed from: gT */
    public static <E> Set<E> m3391gT() {
        return Collections.newSetFromMap(C0951ab.m3313gH());
    }

    /* renamed from: com.applovin.exoplayer2.common.a.aq$b */
    public static abstract class b<E> extends AbstractSet<E> {
        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* renamed from: fU */
        public abstract AbstractC0973ax<E> iterator();

        /* synthetic */ b(AnonymousClass1 anonymousClass1) {
            this();
        }

        private b() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        @Deprecated
        public final boolean add(E e2) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        @Deprecated
        public final boolean remove(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        @Deprecated
        public final boolean addAll(Collection<? extends E> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        @Deprecated
        public final boolean removeAll(Collection<?> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        @Deprecated
        public final boolean retainAll(Collection<?> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        @Deprecated
        public final void clear() {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [E] */
    /* renamed from: com.applovin.exoplayer2.common.a.aq$1, reason: invalid class name */
    class AnonymousClass1<E> extends b<E> {

        /* renamed from: qZ */
        final /* synthetic */ Set f2372qZ;

        /* renamed from: ra */
        final /* synthetic */ Set f2373ra;

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            int size = this.f2372qZ.size();
            Iterator<E> it = this.f2373ra.iterator();
            while (it.hasNext()) {
                if (!this.f2372qZ.contains(it.next())) {
                    size++;
                }
            }
            return size;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return this.f2372qZ.isEmpty() && this.f2373ra.isEmpty();
        }

        @Override // com.applovin.exoplayer2.common.p025a.C0966aq.b, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* renamed from: fU, reason: merged with bridge method [inline-methods] */
        public AbstractC0973ax<E> iterator() {
            return new AbstractC0975b<E>() { // from class: com.applovin.exoplayer2.common.a.aq.1.1

                /* renamed from: rb */
                final Iterator<? extends E> f2374rb;

                /* renamed from: rc */
                final Iterator<? extends E> f2375rc;

                {
                    this.f2374rb = AnonymousClass1.this.f2372qZ.iterator();
                    this.f2375rc = AnonymousClass1.this.f2373ra.iterator();
                }

                @Override // com.applovin.exoplayer2.common.p025a.AbstractC0975b
                /* renamed from: eT */
                protected E mo3393eT() {
                    if (this.f2374rb.hasNext()) {
                        return this.f2374rb.next();
                    }
                    while (this.f2375rc.hasNext()) {
                        E next = this.f2375rc.next();
                        if (!AnonymousClass1.this.f2372qZ.contains(next)) {
                            return next;
                        }
                    }
                    return m3398eU();
                }
            };
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return this.f2372qZ.contains(obj) || this.f2373ra.contains(obj);
        }
    }

    /* renamed from: a */
    public static <E> b<E> m3385a(final Set<E> set, final Set<?> set2) {
        Preconditions.checkNotNull(set, "set1");
        Preconditions.checkNotNull(set2, "set2");
        return new b<E>() { // from class: com.applovin.exoplayer2.common.a.aq.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null);
            }

            @Override // com.applovin.exoplayer2.common.p025a.C0966aq.b, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            /* renamed from: fU */
            public AbstractC0973ax<E> iterator() {
                return new AbstractC0975b<E>() { // from class: com.applovin.exoplayer2.common.a.aq.2.1

                    /* renamed from: re */
                    final Iterator<E> f2379re;

                    {
                        this.f2379re = set.iterator();
                    }

                    @Override // com.applovin.exoplayer2.common.p025a.AbstractC0975b
                    /* renamed from: eT */
                    protected E mo3393eT() {
                        while (this.f2379re.hasNext()) {
                            E next = this.f2379re.next();
                            if (set2.contains(next)) {
                                return next;
                            }
                        }
                        return m3398eU();
                    }
                };
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                Iterator<E> it = set.iterator();
                int i2 = 0;
                while (it.hasNext()) {
                    if (set2.contains(it.next())) {
                        i2++;
                    }
                }
                return i2;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean isEmpty() {
                return Collections.disjoint(set2, set);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(Object obj) {
                return set.contains(obj) && set2.contains(obj);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean containsAll(Collection<?> collection) {
                return set.containsAll(collection) && set2.containsAll(collection);
            }
        };
    }

    /* renamed from: a */
    static int m3384a(Set<?> set) {
        Iterator<?> it = set.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            i2 = ~(~(i2 + (next != null ? next.hashCode() : 0)));
        }
        return i2;
    }

    /* renamed from: a */
    static boolean m3386a(Set<?> set, @NullableDecl Object obj) {
        if (set == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set2 = (Set) obj;
            try {
                if (set.size() == set2.size()) {
                    if (set.containsAll(set2)) {
                        return true;
                    }
                }
                return false;
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    /* renamed from: a */
    static boolean m3388a(Set<?> set, Iterator<?> it) {
        boolean z = false;
        while (it.hasNext()) {
            z |= set.remove(it.next());
        }
        return z;
    }

    /* renamed from: a */
    static boolean m3387a(Set<?> set, Collection<?> collection) {
        Preconditions.checkNotNull(collection);
        if (collection instanceof InterfaceC0955af) {
            collection = ((InterfaceC0955af) collection).mo3346gN();
        }
        if ((collection instanceof Set) && collection.size() > set.size()) {
            return C0998y.m3576a(set.iterator(), collection);
        }
        return m3388a(set, collection.iterator());
    }
}
