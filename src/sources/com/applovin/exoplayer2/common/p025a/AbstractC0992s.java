package com.applovin.exoplayer2.common.p025a;

import com.applovin.exoplayer2.common.base.Preconditions;
import com.applovin.exoplayer2.common.p025a.AbstractC0990q;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* renamed from: com.applovin.exoplayer2.common.a.s */
/* loaded from: classes.dex */
public abstract class AbstractC0992s<E> extends AbstractC0990q<E> implements List<E>, RandomAccess {

    /* renamed from: qe */
    private static final AbstractC0974ay<Object> f2472qe = new b(C0960ak.f2347qO, 0);

    @Override // com.applovin.exoplayer2.common.p025a.AbstractC0990q
    /* renamed from: fY */
    public final AbstractC0992s<E> mo3380fY() {
        return this;
    }

    /* renamed from: ga */
    public static <E> AbstractC0992s<E> m3514ga() {
        return (AbstractC0992s<E>) C0960ak.f2347qO;
    }

    /* renamed from: u */
    public static <E> AbstractC0992s<E> m3517u(E e2) {
        return m3511c(e2);
    }

    /* renamed from: k */
    public static <E> AbstractC0992s<E> m3516k(E e2, E e3) {
        return m3511c(e2, e3);
    }

    /* renamed from: a */
    public static <E> AbstractC0992s<E> m3506a(E e2, E e3, E e4, E e5, E e6) {
        return m3511c(e2, e3, e4, e5, e6);
    }

    /* renamed from: a */
    public static <E> AbstractC0992s<E> m3507a(E e2, E e3, E e4, E e5, E e6, E e7) {
        return m3511c(e2, e3, e4, e5, e6, e7);
    }

    /* renamed from: d */
    public static <E> AbstractC0992s<E> m3512d(Collection<? extends E> collection) {
        if (collection instanceof AbstractC0990q) {
            AbstractC0992s<E> mo3380fY = ((AbstractC0990q) collection).mo3380fY();
            return mo3380fY.mo3366fZ() ? m3513d(mo3380fY.toArray()) : mo3380fY;
        }
        return m3511c(collection.toArray());
    }

    /* renamed from: b */
    public static <E> AbstractC0992s<E> m3509b(E[] eArr) {
        if (eArr.length == 0) {
            return m3514ga();
        }
        return m3511c((Object[]) eArr.clone());
    }

    /* renamed from: a */
    public static <E> AbstractC0992s<E> m3508a(Comparator<? super E> comparator, Iterable<? extends E> iterable) {
        Preconditions.checkNotNull(comparator);
        Object[] m3570d = C0997x.m3570d(iterable);
        C0957ah.m3352f(m3570d);
        Arrays.sort(m3570d, comparator);
        return m3513d(m3570d);
    }

    /* renamed from: c */
    private static <E> AbstractC0992s<E> m3511c(Object... objArr) {
        return m3513d(C0957ah.m3352f(objArr));
    }

    /* renamed from: d */
    static <E> AbstractC0992s<E> m3513d(Object[] objArr) {
        return m3510b(objArr, objArr.length);
    }

    /* renamed from: b */
    static <E> AbstractC0992s<E> m3510b(Object[] objArr, int i2) {
        if (i2 == 0) {
            return m3514ga();
        }
        return new C0960ak(objArr, i2);
    }

    AbstractC0992s() {
    }

    @Override // com.applovin.exoplayer2.common.p025a.AbstractC0990q, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: fU */
    public AbstractC0973ax<E> iterator() {
        return listIterator();
    }

    @Override // java.util.List
    /* renamed from: gb, reason: merged with bridge method [inline-methods] */
    public AbstractC0974ay<E> listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    /* renamed from: bi, reason: merged with bridge method [inline-methods] */
    public AbstractC0974ay<E> listIterator(int i2) {
        Preconditions.checkPositionIndex(i2, size());
        if (isEmpty()) {
            return (AbstractC0974ay<E>) f2472qe;
        }
        return new b(this, i2);
    }

    /* renamed from: com.applovin.exoplayer2.common.a.s$b */
    static class b<E> extends AbstractC0949a<E> {

        /* renamed from: ai */
        private final AbstractC0992s<E> f2473ai;

        b(AbstractC0992s<E> abstractC0992s, int i2) {
            super(abstractC0992s.size(), i2);
            this.f2473ai = abstractC0992s;
        }

        @Override // com.applovin.exoplayer2.common.p025a.AbstractC0949a
        protected E get(int i2) {
            return this.f2473ai.get(i2);
        }
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        return C0950aa.m3298b(this, obj);
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        return C0950aa.m3300d(this, obj);
    }

    @Override // com.applovin.exoplayer2.common.p025a.AbstractC0990q, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.List
    /* renamed from: t */
    public AbstractC0992s<E> subList(int i2, int i3) {
        Preconditions.checkPositionIndexes(i2, i3, size());
        int i4 = i3 - i2;
        if (i4 == size()) {
            return this;
        }
        if (i4 == 0) {
            return m3514ga();
        }
        return m3521u(i2, i3);
    }

    /* renamed from: u */
    AbstractC0992s<E> m3521u(int i2, int i3) {
        return new c(i2, i3 - i2);
    }

    /* renamed from: com.applovin.exoplayer2.common.a.s$c */
    class c extends AbstractC0992s<E> {

        /* renamed from: fR */
        final transient int f2474fR;

        /* renamed from: oU */
        final transient int f2475oU;

        @Override // com.applovin.exoplayer2.common.p025a.AbstractC0990q
        /* renamed from: fZ */
        boolean mo3366fZ() {
            return true;
        }

        @Override // com.applovin.exoplayer2.common.p025a.AbstractC0992s, com.applovin.exoplayer2.common.p025a.AbstractC0990q, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public /* synthetic */ Iterator iterator() {
            return super.iterator();
        }

        @Override // com.applovin.exoplayer2.common.p025a.AbstractC0992s, java.util.List
        public /* synthetic */ ListIterator listIterator() {
            return super.listIterator();
        }

        @Override // com.applovin.exoplayer2.common.p025a.AbstractC0992s, java.util.List
        public /* synthetic */ ListIterator listIterator(int i2) {
            return super.listIterator(i2);
        }

        c(int i2, int i3) {
            this.f2475oU = i2;
            this.f2474fR = i3;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f2474fR;
        }

        @Override // com.applovin.exoplayer2.common.p025a.AbstractC0990q
        /* renamed from: fV */
        Object[] mo3363fV() {
            return AbstractC0992s.this.mo3363fV();
        }

        @Override // com.applovin.exoplayer2.common.p025a.AbstractC0990q
        /* renamed from: fW */
        int mo3364fW() {
            return AbstractC0992s.this.mo3364fW() + this.f2475oU;
        }

        @Override // com.applovin.exoplayer2.common.p025a.AbstractC0990q
        /* renamed from: fX */
        int mo3365fX() {
            return AbstractC0992s.this.mo3364fW() + this.f2475oU + this.f2474fR;
        }

        @Override // java.util.List
        public E get(int i2) {
            Preconditions.checkElementIndex(i2, this.f2474fR);
            return AbstractC0992s.this.get(i2 + this.f2475oU);
        }

        @Override // com.applovin.exoplayer2.common.p025a.AbstractC0992s, java.util.List
        /* renamed from: t, reason: merged with bridge method [inline-methods] */
        public AbstractC0992s<E> subList(int i2, int i3) {
            Preconditions.checkPositionIndexes(i2, i3, this.f2474fR);
            AbstractC0992s abstractC0992s = AbstractC0992s.this;
            int i4 = this.f2475oU;
            return abstractC0992s.subList(i2 + i4, i3 + i4);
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

    @Override // com.applovin.exoplayer2.common.p025a.AbstractC0990q
    /* renamed from: a */
    int mo3362a(Object[] objArr, int i2) {
        int size = size();
        for (int i3 = 0; i3 < size; i3++) {
            objArr[i2 + i3] = get(i3);
        }
        return i2 + size;
    }

    @Override // java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        return C0950aa.m3297a(this, obj);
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

    /* renamed from: gc */
    public static <E> a<E> m3515gc() {
        return new a<>();
    }

    /* renamed from: com.applovin.exoplayer2.common.a.s$a */
    public static final class a<E> extends AbstractC0990q.a<E> {
        public a() {
            this(4);
        }

        a(int i2) {
            super(i2);
        }

        @Override // com.applovin.exoplayer2.common.p025a.AbstractC0990q.a
        /* renamed from: v, reason: merged with bridge method [inline-methods] */
        public a<E> mo3504t(E e2) {
            super.mo3504t(e2);
            return this;
        }

        /* renamed from: gd */
        public AbstractC0992s<E> m3522gd() {
            this.f2469qd = true;
            return AbstractC0992s.m3510b(this.f2468qc, this.f2467oW);
        }
    }
}
