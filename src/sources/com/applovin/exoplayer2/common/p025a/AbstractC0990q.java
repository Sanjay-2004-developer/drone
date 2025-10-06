package com.applovin.exoplayer2.common.p025a;

import com.applovin.exoplayer2.common.base.Preconditions;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Arrays;
import java.util.Collection;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* renamed from: com.applovin.exoplayer2.common.a.q */
/* loaded from: classes.dex */
public abstract class AbstractC0990q<E> extends AbstractCollection<E> implements Serializable {

    /* renamed from: qb */
    private static final Object[] f2466qb = new Object[0];

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public abstract boolean contains(@NullableDecl Object obj);

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: fU */
    public abstract AbstractC0973ax<E> iterator();

    /* renamed from: fV */
    Object[] mo3363fV() {
        return null;
    }

    /* renamed from: fZ */
    abstract boolean mo3366fZ();

    AbstractC0990q() {
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final Object[] toArray() {
        return toArray(f2466qb);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final <T> T[] toArray(T[] tArr) {
        Preconditions.checkNotNull(tArr);
        int size = size();
        if (tArr.length < size) {
            Object[] mo3363fV = mo3363fV();
            if (mo3363fV != null) {
                return (T[]) C0959aj.m3358a(mo3363fV, mo3364fW(), mo3365fX(), tArr);
            }
            tArr = (T[]) C0957ah.m3350c(tArr, size);
        } else if (tArr.length > size) {
            tArr[size] = null;
        }
        mo3362a(tArr, 0);
        return tArr;
    }

    /* renamed from: fW */
    int mo3364fW() {
        throw new UnsupportedOperationException();
    }

    /* renamed from: fX */
    int mo3365fX() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean add(E e2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean addAll(Collection<? extends E> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean removeAll(Collection<?> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean retainAll(Collection<?> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    /* renamed from: fY */
    public AbstractC0992s<E> mo3380fY() {
        return isEmpty() ? AbstractC0992s.m3514ga() : AbstractC0992s.m3513d(toArray());
    }

    /* renamed from: a */
    int mo3362a(Object[] objArr, int i2) {
        AbstractC0973ax<E> it = iterator();
        while (it.hasNext()) {
            objArr[i2] = it.next();
            i2++;
        }
        return i2;
    }

    /* renamed from: com.applovin.exoplayer2.common.a.q$b */
    public static abstract class b<E> {
        /* renamed from: s */
        static int m3505s(int i2, int i3) {
            if (i3 < 0) {
                throw new AssertionError("cannot store more than MAX_VALUE elements");
            }
            int i4 = i2 + (i2 >> 1) + 1;
            if (i4 < i3) {
                i4 = Integer.highestOneBit(i3 - 1) << 1;
            }
            if (i4 < 0) {
                return Integer.MAX_VALUE;
            }
            return i4;
        }

        b() {
        }
    }

    /* renamed from: com.applovin.exoplayer2.common.a.q$a */
    static abstract class a<E> extends b<E> {

        /* renamed from: oW */
        int f2467oW;

        /* renamed from: qc */
        Object[] f2468qc;

        /* renamed from: qd */
        boolean f2469qd;

        a(int i2) {
            C0983j.m3452a(i2, "initialCapacity");
            this.f2468qc = new Object[i2];
            this.f2467oW = 0;
        }

        /* renamed from: bh */
        private void m3503bh(int i2) {
            Object[] objArr = this.f2468qc;
            if (objArr.length < i2) {
                this.f2468qc = Arrays.copyOf(objArr, m3505s(objArr.length, i2));
                this.f2469qd = false;
            } else if (this.f2469qd) {
                this.f2468qc = (Object[]) objArr.clone();
                this.f2469qd = false;
            }
        }

        /* renamed from: t */
        public a<E> mo3504t(E e2) {
            Preconditions.checkNotNull(e2);
            m3503bh(this.f2467oW + 1);
            Object[] objArr = this.f2468qc;
            int i2 = this.f2467oW;
            this.f2467oW = i2 + 1;
            objArr[i2] = e2;
            return this;
        }
    }
}
