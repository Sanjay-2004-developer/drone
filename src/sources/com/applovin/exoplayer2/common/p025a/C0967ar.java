package com.applovin.exoplayer2.common.p025a;

import com.applovin.exoplayer2.common.base.Preconditions;
import com.google.errorprone.annotations.concurrent.LazyInit;
import com.ironsource.sdk.constants.C7198a;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* renamed from: com.applovin.exoplayer2.common.a.ar */
/* loaded from: classes.dex */
final class C0967ar<E> extends AbstractC0996w<E> {

    /* renamed from: rg */
    final transient E f2381rg;

    /* renamed from: rh */
    @LazyInit
    private transient int f2382rh;

    @Override // com.applovin.exoplayer2.common.p025a.AbstractC0990q
    /* renamed from: fZ */
    boolean mo3366fZ() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return 1;
    }

    C0967ar(E e2) {
        this.f2381rg = (E) Preconditions.checkNotNull(e2);
    }

    C0967ar(E e2, int i2) {
        this.f2381rg = e2;
        this.f2382rh = i2;
    }

    @Override // com.applovin.exoplayer2.common.p025a.AbstractC0990q, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return this.f2381rg.equals(obj);
    }

    @Override // com.applovin.exoplayer2.common.p025a.AbstractC0996w, com.applovin.exoplayer2.common.p025a.AbstractC0990q, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: fU */
    public AbstractC0973ax<E> iterator() {
        return C0998y.m3585z(this.f2381rg);
    }

    @Override // com.applovin.exoplayer2.common.p025a.AbstractC0996w
    /* renamed from: gA */
    AbstractC0992s<E> mo3378gA() {
        return AbstractC0992s.m3517u(this.f2381rg);
    }

    @Override // com.applovin.exoplayer2.common.p025a.AbstractC0990q
    /* renamed from: a */
    int mo3362a(Object[] objArr, int i2) {
        objArr[i2] = this.f2381rg;
        return i2 + 1;
    }

    @Override // com.applovin.exoplayer2.common.p025a.AbstractC0996w, java.util.Collection, java.util.Set
    public final int hashCode() {
        int i2 = this.f2382rh;
        if (i2 != 0) {
            return i2;
        }
        int hashCode = this.f2381rg.hashCode();
        this.f2382rh = hashCode;
        return hashCode;
    }

    @Override // com.applovin.exoplayer2.common.p025a.AbstractC0996w
    /* renamed from: gz */
    boolean mo3381gz() {
        return this.f2382rh != 0;
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return C7198a.i.f17667d + this.f2381rg.toString() + AbstractJsonLexerKt.END_LIST;
    }
}
