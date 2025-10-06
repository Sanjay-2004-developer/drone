package com.applovin.exoplayer2.common.p025a;

import com.applovin.exoplayer2.common.base.Preconditions;
import java.io.Serializable;

/* renamed from: com.applovin.exoplayer2.common.a.ag */
/* loaded from: classes.dex */
final class C0956ag extends AbstractC0958ai<Comparable> implements Serializable {

    /* renamed from: qN */
    static final C0956ag f2346qN = new C0956ag();

    public String toString() {
        return "Ordering.natural()";
    }

    @Override // com.applovin.exoplayer2.common.p025a.AbstractC0958ai, java.util.Comparator
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(Comparable comparable, Comparable comparable2) {
        Preconditions.checkNotNull(comparable);
        Preconditions.checkNotNull(comparable2);
        return comparable.compareTo(comparable2);
    }

    @Override // com.applovin.exoplayer2.common.p025a.AbstractC0958ai
    /* renamed from: gO */
    public <S extends Comparable> AbstractC0958ai<S> mo3348gO() {
        return C0963an.f2370qX;
    }

    private C0956ag() {
    }
}
