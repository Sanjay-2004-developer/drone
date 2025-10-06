package com.applovin.exoplayer2.common.a;

import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* loaded from: classes.dex */
final class am<E> extends w<E> {
    static final am<Object> qT = new am<>(new Object[0], 0, null, 0, 0);
    private final transient int dS;
    private final transient int oW;
    final transient Object[] qU;
    final transient Object[] qV;
    private final transient int qW;

    @Override // com.applovin.exoplayer2.common.a.q
    int fW() {
        return 0;
    }

    @Override // com.applovin.exoplayer2.common.a.q
    boolean fZ() {
        return false;
    }

    @Override // com.applovin.exoplayer2.common.a.w
    boolean gz() {
        return true;
    }

    am(Object[] objArr, int i2, Object[] objArr2, int i3, int i4) {
        this.qU = objArr;
        this.qV = objArr2;
        this.qW = i3;
        this.dS = i2;
        this.oW = i4;
    }

    @Override // com.applovin.exoplayer2.common.a.q, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(@NullableDecl Object obj) {
        Object[] objArr = this.qV;
        if (obj == null || objArr == null) {
            return false;
        }
        int s2 = p.s(obj);
        while (true) {
            int i2 = s2 & this.qW;
            Object obj2 = objArr[i2];
            if (obj2 == null) {
                return false;
            }
            if (obj2.equals(obj)) {
                return true;
            }
            s2 = i2 + 1;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.oW;
    }

    @Override // com.applovin.exoplayer2.common.a.w, com.applovin.exoplayer2.common.a.q, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: fU */
    public ax<E> iterator() {
        return fY().iterator();
    }

    @Override // com.applovin.exoplayer2.common.a.q
    Object[] fV() {
        return this.qU;
    }

    @Override // com.applovin.exoplayer2.common.a.q
    int fX() {
        return this.oW;
    }

    @Override // com.applovin.exoplayer2.common.a.q
    int a(Object[] objArr, int i2) {
        System.arraycopy(this.qU, 0, objArr, i2, this.oW);
        return i2 + this.oW;
    }

    @Override // com.applovin.exoplayer2.common.a.w
    s<E> gA() {
        return s.b(this.qU, this.oW);
    }

    @Override // com.applovin.exoplayer2.common.a.w, java.util.Collection, java.util.Set
    public int hashCode() {
        return this.dS;
    }
}
