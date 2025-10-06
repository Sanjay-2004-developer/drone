package com.applovin.exoplayer2.common.p025a;

import com.applovin.exoplayer2.common.base.Preconditions;
import java.util.Iterator;

/* renamed from: com.applovin.exoplayer2.common.a.aw */
/* loaded from: classes.dex */
abstract class AbstractC0972aw<F, T> implements Iterator<T> {

    /* renamed from: ri */
    final Iterator<? extends F> f2383ri;

    /* renamed from: A */
    abstract T mo3316A(F f2);

    AbstractC0972aw(Iterator<? extends F> it) {
        this.f2383ri = (Iterator) Preconditions.checkNotNull(it);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f2383ri.hasNext();
    }

    @Override // java.util.Iterator
    public final T next() {
        return mo3316A(this.f2383ri.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f2383ri.remove();
    }
}
