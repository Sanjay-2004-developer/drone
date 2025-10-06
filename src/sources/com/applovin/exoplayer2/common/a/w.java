package com.applovin.exoplayer2.common.a;

import com.applovin.exoplayer2.common.base.Preconditions;
import com.google.errorprone.annotations.concurrent.LazyInit;
import java.util.Arrays;
import java.util.Collection;
import java.util.Set;
import java.util.SortedSet;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* loaded from: classes.dex */
public abstract class w<E> extends q<E> implements Set<E> {

    @NullableDecl
    @LazyInit
    private transient s<E> qw;

    private static boolean v(int i2, int i3) {
        return i2 < (i3 >> 1) + (i3 >> 2);
    }

    @Override // com.applovin.exoplayer2.common.a.q, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: fU, reason: merged with bridge method [inline-methods] */
    public abstract ax<E> iterator();

    boolean gz() {
        return false;
    }

    public static <E> w<E> gy() {
        return am.qT;
    }

    public static <E> w<E> y(E e2) {
        return new ar(e2);
    }

    public static <E> w<E> m(E e2, E e3) {
        return a(2, e2, e3);
    }

    public static <E> w<E> a(E e2, E e3, E e4) {
        return a(3, e2, e3, e4);
    }

    private static <E> w<E> a(int i2, Object... objArr) {
        if (i2 == 0) {
            return gy();
        }
        if (i2 == 1) {
            return y(objArr[0]);
        }
        int bk = bk(i2);
        Object[] objArr2 = new Object[bk];
        int i3 = bk - 1;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 0; i6 < i2; i6++) {
            Object b2 = ah.b(objArr[i6], i6);
            int hashCode = b2.hashCode();
            int bg = p.bg(hashCode);
            while (true) {
                int i7 = bg & i3;
                Object obj = objArr2[i7];
                if (obj == null) {
                    objArr[i5] = b2;
                    objArr2[i7] = b2;
                    i4 += hashCode;
                    i5++;
                    break;
                }
                if (obj.equals(b2)) {
                    break;
                }
                bg++;
            }
        }
        Arrays.fill(objArr, i5, i2, (Object) null);
        if (i5 == 1) {
            return new ar(objArr[0], i4);
        }
        if (bk(i5) < bk / 2) {
            return a(i5, objArr);
        }
        if (v(i5, objArr.length)) {
            objArr = Arrays.copyOf(objArr, i5);
        }
        return new am(objArr, i4, objArr2, i3, i5);
    }

    static int bk(int i2) {
        int max = Math.max(i2, 2);
        if (max < 751619276) {
            int highestOneBit = Integer.highestOneBit(max - 1) << 1;
            while (highestOneBit * 0.7d < max) {
                highestOneBit <<= 1;
            }
            return highestOneBit;
        }
        Preconditions.checkArgument(max < 1073741824, "collection too large");
        return 1073741824;
    }

    public static <E> w<E> e(Collection<? extends E> collection) {
        if ((collection instanceof w) && !(collection instanceof SortedSet)) {
            w<E> wVar = (w) collection;
            if (!wVar.fZ()) {
                return wVar;
            }
        }
        Object[] array = collection.toArray();
        return a(array.length, array);
    }

    public static <E> w<E> e(E[] eArr) {
        int length = eArr.length;
        if (length == 0) {
            return gy();
        }
        if (length == 1) {
            return y(eArr[0]);
        }
        return a(eArr.length, (Object[]) eArr.clone());
    }

    w() {
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(@NullableDecl Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof w) && gz() && ((w) obj).gz() && hashCode() != obj.hashCode()) {
            return false;
        }
        return aq.a(this, obj);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return aq.a(this);
    }

    @Override // com.applovin.exoplayer2.common.a.q
    public s<E> fY() {
        s<E> sVar = this.qw;
        if (sVar != null) {
            return sVar;
        }
        s<E> gA = gA();
        this.qw = gA;
        return gA;
    }

    s<E> gA() {
        return s.d(toArray());
    }
}
