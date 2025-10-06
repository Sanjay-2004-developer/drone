package com.applovin.exoplayer2.common.a;

import com.applovin.exoplayer2.common.a.q;
import com.applovin.exoplayer2.common.base.Preconditions;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public abstract class s<E> extends q<E> implements List<E>, RandomAccess {
    private static final ay<Object> qe = new b(ak.qO, 0);

    @Override // com.applovin.exoplayer2.common.a.q
    public final s<E> fY() {
        return this;
    }

    public static <E> s<E> ga() {
        return (s<E>) ak.qO;
    }

    public static <E> s<E> u(E e2) {
        return c(e2);
    }

    public static <E> s<E> k(E e2, E e3) {
        return c(e2, e3);
    }

    public static <E> s<E> a(E e2, E e3, E e4, E e5, E e6) {
        return c(e2, e3, e4, e5, e6);
    }

    public static <E> s<E> a(E e2, E e3, E e4, E e5, E e6, E e7) {
        return c(e2, e3, e4, e5, e6, e7);
    }

    public static <E> s<E> d(Collection<? extends E> collection) {
        if (collection instanceof q) {
            s<E> fY = ((q) collection).fY();
            return fY.fZ() ? d(fY.toArray()) : fY;
        }
        return c(collection.toArray());
    }

    public static <E> s<E> b(E[] eArr) {
        if (eArr.length == 0) {
            return ga();
        }
        return c((Object[]) eArr.clone());
    }

    public static <E> s<E> a(Comparator<? super E> comparator, Iterable<? extends E> iterable) {
        Preconditions.checkNotNull(comparator);
        Object[] d2 = x.d(iterable);
        ah.f(d2);
        Arrays.sort(d2, comparator);
        return d(d2);
    }

    private static <E> s<E> c(Object... objArr) {
        return d(ah.f(objArr));
    }

    static <E> s<E> d(Object[] objArr) {
        return b(objArr, objArr.length);
    }

    static <E> s<E> b(Object[] objArr, int i2) {
        if (i2 == 0) {
            return ga();
        }
        return new ak(objArr, i2);
    }

    s() {
    }

    @Override // com.applovin.exoplayer2.common.a.q, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: fU */
    public ax<E> iterator() {
        return listIterator();
    }

    @Override // java.util.List
    /* renamed from: gb, reason: merged with bridge method [inline-methods] */
    public ay<E> listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    /* renamed from: bi, reason: merged with bridge method [inline-methods] */
    public ay<E> listIterator(int i2) {
        Preconditions.checkPositionIndex(i2, size());
        if (isEmpty()) {
            return (ay<E>) qe;
        }
        return new b(this, i2);
    }

    static class b<E> extends com.applovin.exoplayer2.common.a.a<E> {
        private final s<E> ai;

        b(s<E> sVar, int i2) {
            super(sVar.size(), i2);
            this.ai = sVar;
        }

        @Override // com.applovin.exoplayer2.common.a.a
        protected E get(int i2) {
            return this.ai.get(i2);
        }
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        return aa.b(this, obj);
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        return aa.d(this, obj);
    }

    @Override // com.applovin.exoplayer2.common.a.q, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.List
    /* renamed from: t */
    public s<E> subList(int i2, int i3) {
        Preconditions.checkPositionIndexes(i2, i3, size());
        int i4 = i3 - i2;
        if (i4 == size()) {
            return this;
        }
        if (i4 == 0) {
            return ga();
        }
        return u(i2, i3);
    }

    s<E> u(int i2, int i3) {
        return new c(i2, i3 - i2);
    }

    class c extends s<E> {
        final transient int fR;
        final transient int oU;

        @Override // com.applovin.exoplayer2.common.a.q
        boolean fZ() {
            return true;
        }

        @Override // com.applovin.exoplayer2.common.a.s, com.applovin.exoplayer2.common.a.q, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public /* synthetic */ Iterator iterator() {
            return super.iterator();
        }

        @Override // com.applovin.exoplayer2.common.a.s, java.util.List
        public /* synthetic */ ListIterator listIterator() {
            return super.listIterator();
        }

        @Override // com.applovin.exoplayer2.common.a.s, java.util.List
        public /* synthetic */ ListIterator listIterator(int i2) {
            return super.listIterator(i2);
        }

        c(int i2, int i3) {
            this.oU = i2;
            this.fR = i3;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.fR;
        }

        @Override // com.applovin.exoplayer2.common.a.q
        Object[] fV() {
            return s.this.fV();
        }

        @Override // com.applovin.exoplayer2.common.a.q
        int fW() {
            return s.this.fW() + this.oU;
        }

        @Override // com.applovin.exoplayer2.common.a.q
        int fX() {
            return s.this.fW() + this.oU + this.fR;
        }

        @Override // java.util.List
        public E get(int i2) {
            Preconditions.checkElementIndex(i2, this.fR);
            return s.this.get(i2 + this.oU);
        }

        @Override // com.applovin.exoplayer2.common.a.s, java.util.List
        /* renamed from: t, reason: merged with bridge method [inline-methods] */
        public s<E> subList(int i2, int i3) {
            Preconditions.checkPositionIndexes(i2, i3, this.fR);
            s sVar = s.this;
            int i4 = this.oU;
            return sVar.subList(i2 + i4, i3 + i4);
        }
    }

    @Override // java.util.List
    @Deprecated
    public final boolean addAll(int i2, Collection<? extends E> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    @Deprecated
    public final E set(int i2, E e2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    @Deprecated
    public final void add(int i2, E e2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    @Deprecated
    public final E remove(int i2) {
        throw new UnsupportedOperationException();
    }

    @Override // com.applovin.exoplayer2.common.a.q
    int a(Object[] objArr, int i2) {
        int size = size();
        for (int i3 = 0; i3 < size; i3++) {
            objArr[i2 + i3] = get(i3);
        }
        return i2 + size;
    }

    @Override // java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        return aa.a(this, obj);
    }

    @Override // java.util.Collection, java.util.List
    public int hashCode() {
        int size = size();
        int i2 = 1;
        for (int i3 = 0; i3 < size; i3++) {
            i2 = ~(~((i2 * 31) + get(i3).hashCode()));
        }
        return i2;
    }

    public static <E> a<E> gc() {
        return new a<>();
    }

    public static final class a<E> extends q.a<E> {
        public a() {
            this(4);
        }

        a(int i2) {
            super(i2);
        }

        @Override // com.applovin.exoplayer2.common.a.q.a
        /* renamed from: v, reason: merged with bridge method [inline-methods] */
        public a<E> t(E e2) {
            super.t(e2);
            return this;
        }

        public s<E> gd() {
            this.qd = true;
            return s.b(this.qc, this.oW);
        }
    }
}
