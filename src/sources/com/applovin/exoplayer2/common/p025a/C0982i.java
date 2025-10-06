package com.applovin.exoplayer2.common.p025a;

import com.applovin.exoplayer2.common.base.Function;
import com.applovin.exoplayer2.common.base.Objects;
import com.applovin.exoplayer2.common.base.Preconditions;
import java.io.Serializable;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* renamed from: com.applovin.exoplayer2.common.a.i */
/* loaded from: classes.dex */
final class C0982i<F, T> extends AbstractC0958ai<F> implements Serializable {

    /* renamed from: pE */
    final Function<F, ? extends T> f2434pE;

    /* renamed from: pF */
    final AbstractC0958ai<T> f2435pF;

    C0982i(Function<F, ? extends T> function, AbstractC0958ai<T> abstractC0958ai) {
        this.f2434pE = (Function) Preconditions.checkNotNull(function);
        this.f2435pF = (AbstractC0958ai) Preconditions.checkNotNull(abstractC0958ai);
    }

    @Override // com.applovin.exoplayer2.common.p025a.AbstractC0958ai, java.util.Comparator
    public int compare(F f2, F f3) {
        return this.f2435pF.compare(this.f2434pE.apply(f2), this.f2434pE.apply(f3));
    }

    @Override // java.util.Comparator
    public boolean equals(@NullableDecl Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0982i)) {
            return false;
        }
        C0982i c0982i = (C0982i) obj;
        return this.f2434pE.equals(c0982i.f2434pE) && this.f2435pF.equals(c0982i.f2435pF);
    }

    public int hashCode() {
        return Objects.hashCode(this.f2434pE, this.f2435pF);
    }

    public String toString() {
        return this.f2435pF + ".onResultOf(" + this.f2434pE + ")";
    }
}
