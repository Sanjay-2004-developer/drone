package com.applovin.exoplayer2.common.p025a;

import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* renamed from: com.applovin.exoplayer2.common.a.am */
/* loaded from: classes.dex */
final class C0962am<E> extends AbstractC0996w<E> {

    /* renamed from: qT */
    static final C0962am<Object> f2364qT = new C0962am<>(new Object[0], 0, null, 0, 0);

    /* renamed from: dS */
    private final transient int f2365dS;

    /* renamed from: oW */
    private final transient int f2366oW;

    /* renamed from: qU */
    final transient Object[] f2367qU;

    /* renamed from: qV */
    final transient Object[] f2368qV;

    /* renamed from: qW */
    private final transient int f2369qW;

    @Override // com.applovin.exoplayer2.common.p025a.AbstractC0990q
    /* renamed from: fW */
    int mo3364fW() {
        return 0;
    }

    @Override // com.applovin.exoplayer2.common.p025a.AbstractC0990q
    /* renamed from: fZ */
    boolean mo3366fZ() {
        return false;
    }

    @Override // com.applovin.exoplayer2.common.p025a.AbstractC0996w
    /* renamed from: gz */
    boolean mo3381gz() {
        return true;
    }

    C0962am(Object[] objArr, int i2, Object[] objArr2, int i3, int i4) {
        this.f2367qU = objArr;
        this.f2368qV = objArr2;
        this.f2369qW = i3;
        this.f2365dS = i2;
        this.f2366oW = i4;
    }

    @Override // com.applovin.exoplayer2.common.p025a.AbstractC0990q, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(@NullableDecl Object obj) {
        Object[] objArr = this.f2368qV;
        if (obj == null || objArr == null) {
            return false;
        }
        int m3502s = C0989p.m3502s(obj);
        while (true) {
            int i2 = m3502s & this.f2369qW;
            Object obj2 = objArr[i2];
            if (obj2 == null) {
                return false;
            }
            if (obj2.equals(obj)) {
                return true;
            }
            m3502s = i2 + 1;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.f2366oW;
    }

    @Override // com.applovin.exoplayer2.common.p025a.AbstractC0996w, com.applovin.exoplayer2.common.p025a.AbstractC0990q, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: fU */
    public AbstractC0973ax<E> iterator() {
        return mo3380fY().iterator();
    }

    @Override // com.applovin.exoplayer2.common.p025a.AbstractC0990q
    /* renamed from: fV */
    Object[] mo3363fV() {
        return this.f2367qU;
    }

    @Override // com.applovin.exoplayer2.common.p025a.AbstractC0990q
    /* renamed from: fX */
    int mo3365fX() {
        return this.f2366oW;
    }

    @Override // com.applovin.exoplayer2.common.p025a.AbstractC0990q
    /* renamed from: a */
    int mo3362a(Object[] objArr, int i2) {
        System.arraycopy(this.f2367qU, 0, objArr, i2, this.f2366oW);
        return i2 + this.f2366oW;
    }

    @Override // com.applovin.exoplayer2.common.p025a.AbstractC0996w
    /* renamed from: gA */
    AbstractC0992s<E> mo3378gA() {
        return AbstractC0992s.m3510b(this.f2367qU, this.f2366oW);
    }

    @Override // com.applovin.exoplayer2.common.p025a.AbstractC0996w, java.util.Collection, java.util.Set
    public int hashCode() {
        return this.f2365dS;
    }
}
