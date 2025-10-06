package com.applovin.exoplayer2.common.a;

import com.applovin.exoplayer2.common.base.Preconditions;
import com.google.errorprone.annotations.concurrent.LazyInit;
import com.ironsource.sdk.constants.a;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes.dex */
final class ar<E> extends w<E> {
    final transient E rg;

    @LazyInit
    private transient int rh;

    @Override // com.applovin.exoplayer2.common.a.q
    boolean fZ() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return 1;
    }

    ar(E e2) {
        this.rg = (E) Preconditions.checkNotNull(e2);
    }

    ar(E e2, int i2) {
        this.rg = e2;
        this.rh = i2;
    }

    @Override // com.applovin.exoplayer2.common.a.q, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return this.rg.equals(obj);
    }

    @Override // com.applovin.exoplayer2.common.a.w, com.applovin.exoplayer2.common.a.q, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: fU */
    public ax<E> iterator() {
        return y.z(this.rg);
    }

    @Override // com.applovin.exoplayer2.common.a.w
    s<E> gA() {
        return s.u(this.rg);
    }

    @Override // com.applovin.exoplayer2.common.a.q
    int a(Object[] objArr, int i2) {
        objArr[i2] = this.rg;
        return i2 + 1;
    }

    @Override // com.applovin.exoplayer2.common.a.w, java.util.Collection, java.util.Set
    public final int hashCode() {
        int i2 = this.rh;
        if (i2 != 0) {
            return i2;
        }
        int hashCode = this.rg.hashCode();
        this.rh = hashCode;
        return hashCode;
    }

    @Override // com.applovin.exoplayer2.common.a.w
    boolean gz() {
        return this.rh != 0;
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return a.i.f11175d + this.rg.toString() + AbstractJsonLexerKt.END_LIST;
    }
}
