package com.applovin.exoplayer2.common.p025a;

import com.applovin.exoplayer2.common.base.Preconditions;
import java.io.Serializable;

/* renamed from: com.applovin.exoplayer2.common.a.an */
/* loaded from: classes.dex */
final class C0963an extends AbstractC0958ai<Comparable> implements Serializable {

    /* renamed from: qX */
    static final C0963an f2370qX = new C0963an();

    public String toString() {
        return "Ordering.natural().reverse()";
    }

    @Override // com.applovin.exoplayer2.common.p025a.AbstractC0958ai, java.util.Comparator
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(Comparable comparable, Comparable comparable2) {
        Preconditions.checkNotNull(comparable);
        if (comparable == comparable2) {
            return 0;
        }
        return comparable2.compareTo(comparable);
    }

    @Override // com.applovin.exoplayer2.common.p025a.AbstractC0958ai
    /* renamed from: gO */
    public <S extends Comparable> AbstractC0958ai<S> mo3348gO() {
        return AbstractC0958ai.m3354gP();
    }

    private C0963an() {
    }
}
