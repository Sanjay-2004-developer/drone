package com.applovin.exoplayer2.common.p025a;

import com.applovin.exoplayer2.common.base.Preconditions;
import com.google.errorprone.annotations.concurrent.LazyInit;
import java.util.Arrays;
import java.util.Collection;
import java.util.Set;
import java.util.SortedSet;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* renamed from: com.applovin.exoplayer2.common.a.w */
/* loaded from: classes.dex */
public abstract class AbstractC0996w<E> extends AbstractC0990q<E> implements Set<E> {

    /* renamed from: qw */
    @NullableDecl
    @LazyInit
    private transient AbstractC0992s<E> f2499qw;

    /* renamed from: v */
    private static boolean m3566v(int i2, int i3) {
        return i2 < (i3 >> 1) + (i3 >> 2);
    }

    @Override // com.applovin.exoplayer2.common.p025a.AbstractC0990q, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: fU, reason: merged with bridge method [inline-methods] */
    public abstract AbstractC0973ax<E> iterator();

    /* renamed from: gz */
    boolean mo3381gz() {
        return false;
    }

    /* renamed from: gy */
    public static <E> AbstractC0996w<E> m3564gy() {
        return C0962am.f2364qT;
    }

    /* renamed from: y */
    public static <E> AbstractC0996w<E> m3567y(E e2) {
        return new C0967ar(e2);
    }

    /* renamed from: m */
    public static <E> AbstractC0996w<E> m3565m(E e2, E e3) {
        return m3559a(2, e2, e3);
    }

    /* renamed from: a */
    public static <E> AbstractC0996w<E> m3560a(E e2, E e3, E e4) {
        return m3559a(3, e2, e3, e4);
    }

    /* renamed from: a */
    private static <E> AbstractC0996w<E> m3559a(int i2, Object... objArr) {
        if (i2 == 0) {
            return m3564gy();
        }
        if (i2 == 1) {
            return m3567y(objArr[0]);
        }
        int m3561bk = m3561bk(i2);
        Object[] objArr2 = new Object[m3561bk];
        int i3 = m3561bk - 1;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 0; i6 < i2; i6++) {
            Object m3349b = C0957ah.m3349b(objArr[i6], i6);
            int hashCode = m3349b.hashCode();
            int m3501bg = C0989p.m3501bg(hashCode);
            while (true) {
                int i7 = m3501bg & i3;
                Object obj = objArr2[i7];
                if (obj == null) {
                    objArr[i5] = m3349b;
                    objArr2[i7] = m3349b;
                    i4 += hashCode;
                    i5++;
                    break;
                }
                if (obj.equals(m3349b)) {
                    break;
                }
                m3501bg++;
            }
        }
        Arrays.fill(objArr, i5, i2, (Object) null);
        if (i5 == 1) {
            return new C0967ar(objArr[0], i4);
        }
        if (m3561bk(i5) < m3561bk / 2) {
            return m3559a(i5, objArr);
        }
        if (m3566v(i5, objArr.length)) {
            objArr = Arrays.copyOf(objArr, i5);
        }
        return new C0962am(objArr, i4, objArr2, i3, i5);
    }

    /* renamed from: bk */
    static int m3561bk(int i2) {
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

    /* renamed from: e */
    public static <E> AbstractC0996w<E> m3562e(Collection<? extends E> collection) {
        if ((collection instanceof AbstractC0996w) && !(collection instanceof SortedSet)) {
            AbstractC0996w<E> abstractC0996w = (AbstractC0996w) collection;
            if (!abstractC0996w.mo3366fZ()) {
                return abstractC0996w;
            }
        }
        Object[] array = collection.toArray();
        return m3559a(array.length, array);
    }

    /* renamed from: e */
    public static <E> AbstractC0996w<E> m3563e(E[] eArr) {
        int length = eArr.length;
        if (length == 0) {
            return m3564gy();
        }
        if (length == 1) {
            return m3567y(eArr[0]);
        }
        return m3559a(eArr.length, (Object[]) eArr.clone());
    }

    AbstractC0996w() {
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(@NullableDecl Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof AbstractC0996w) && mo3381gz() && ((AbstractC0996w) obj).mo3381gz() && hashCode() != obj.hashCode()) {
            return false;
        }
        return C0966aq.m3386a(this, obj);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return C0966aq.m3384a(this);
    }

    @Override // com.applovin.exoplayer2.common.p025a.AbstractC0990q
    /* renamed from: fY */
    public AbstractC0992s<E> mo3380fY() {
        AbstractC0992s<E> abstractC0992s = this.f2499qw;
        if (abstractC0992s != null) {
            return abstractC0992s;
        }
        AbstractC0992s<E> mo3378gA = mo3378gA();
        this.f2499qw = mo3378gA;
        return mo3378gA;
    }

    /* renamed from: gA */
    AbstractC0992s<E> mo3378gA() {
        return AbstractC0992s.m3513d(toArray());
    }
}
