package com.applovin.exoplayer2.common.p025a;

import com.applovin.exoplayer2.common.base.Preconditions;

/* renamed from: com.applovin.exoplayer2.common.a.ak */
/* loaded from: classes.dex */
class C0960ak<E> extends AbstractC0992s<E> {

    /* renamed from: qO */
    static final AbstractC0992s<Object> f2347qO = new C0960ak(new Object[0], 0);

    /* renamed from: oW */
    private final transient int f2348oW;

    /* renamed from: qA */
    final transient Object[] f2349qA;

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

    C0960ak(Object[] objArr, int i2) {
        this.f2349qA = objArr;
        this.f2348oW = i2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f2348oW;
    }

    @Override // com.applovin.exoplayer2.common.p025a.AbstractC0990q
    /* renamed from: fV */
    Object[] mo3363fV() {
        return this.f2349qA;
    }

    @Override // com.applovin.exoplayer2.common.p025a.AbstractC0990q
    /* renamed from: fX */
    int mo3365fX() {
        return this.f2348oW;
    }

    @Override // com.applovin.exoplayer2.common.p025a.AbstractC0992s, com.applovin.exoplayer2.common.p025a.AbstractC0990q
    /* renamed from: a */
    int mo3362a(Object[] objArr, int i2) {
        System.arraycopy(this.f2349qA, 0, objArr, i2, this.f2348oW);
        return i2 + this.f2348oW;
    }

    @Override // java.util.List
    public E get(int i2) {
        Preconditions.checkElementIndex(i2, this.f2348oW);
        return (E) this.f2349qA[i2];
    }
}
