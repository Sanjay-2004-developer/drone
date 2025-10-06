package com.applovin.exoplayer2.common.p025a;

import com.applovin.exoplayer2.common.base.Preconditions;
import java.io.Serializable;
import java.util.Comparator;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* renamed from: com.applovin.exoplayer2.common.a.m */
/* loaded from: classes.dex */
final class C0986m<T> extends AbstractC0958ai<T> implements Serializable {

    /* renamed from: pV */
    final Comparator<T> f2460pV;

    C0986m(Comparator<T> comparator) {
        this.f2460pV = (Comparator) Preconditions.checkNotNull(comparator);
    }

    @Override // com.applovin.exoplayer2.common.p025a.AbstractC0958ai, java.util.Comparator
    public int compare(T t, T t2) {
        return this.f2460pV.compare(t, t2);
    }

    @Override // java.util.Comparator
    public boolean equals(@NullableDecl Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0986m) {
            return this.f2460pV.equals(((C0986m) obj).f2460pV);
        }
        return false;
    }

    public int hashCode() {
        return this.f2460pV.hashCode();
    }

    public String toString() {
        return this.f2460pV.toString();
    }
}
