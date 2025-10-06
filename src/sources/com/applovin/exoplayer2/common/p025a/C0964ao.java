package com.applovin.exoplayer2.common.p025a;

import com.applovin.exoplayer2.common.base.Preconditions;
import java.io.Serializable;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* renamed from: com.applovin.exoplayer2.common.a.ao */
/* loaded from: classes.dex */
final class C0964ao<T> extends AbstractC0958ai<T> implements Serializable {

    /* renamed from: qY */
    final AbstractC0958ai<? super T> f2371qY;

    C0964ao(AbstractC0958ai<? super T> abstractC0958ai) {
        this.f2371qY = (AbstractC0958ai) Preconditions.checkNotNull(abstractC0958ai);
    }

    @Override // com.applovin.exoplayer2.common.p025a.AbstractC0958ai, java.util.Comparator
    public int compare(T t, T t2) {
        return this.f2371qY.compare(t2, t);
    }

    @Override // com.applovin.exoplayer2.common.p025a.AbstractC0958ai
    /* renamed from: gO */
    public <S extends T> AbstractC0958ai<S> mo3348gO() {
        return this.f2371qY;
    }

    public int hashCode() {
        return -this.f2371qY.hashCode();
    }

    @Override // java.util.Comparator
    public boolean equals(@NullableDecl Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0964ao) {
            return this.f2371qY.equals(((C0964ao) obj).f2371qY);
        }
        return false;
    }

    public String toString() {
        return this.f2371qY + ".reverse()";
    }
}
