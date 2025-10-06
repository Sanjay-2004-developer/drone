package com.applovin.exoplayer2.common.p025a;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* renamed from: com.applovin.exoplayer2.common.a.c */
/* loaded from: classes.dex */
abstract class AbstractC0976c<K, V> extends AbstractC0977d<K, V> implements InterfaceC0999z<K, V> {
    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.applovin.exoplayer2.common.p025a.AbstractC0977d
    /* renamed from: fb */
    public abstract List<V> mo3342fd();

    protected AbstractC0976c(Map<K, Collection<V>> map) {
        super(map);
    }

    @Override // com.applovin.exoplayer2.common.p025a.AbstractC0977d
    /* renamed from: a */
    <E> Collection<E> mo3400a(Collection<E> collection) {
        return Collections.unmodifiableList((List) collection);
    }

    @Override // com.applovin.exoplayer2.common.p025a.AbstractC0977d
    /* renamed from: a */
    Collection<V> mo3399a(K k2, Collection<V> collection) {
        return m3411a(k2, (List) collection, null);
    }

    @Override // com.applovin.exoplayer2.common.p025a.AbstractC0977d, com.applovin.exoplayer2.common.p025a.InterfaceC0952ac
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public List<V> mo3331k(@NullableDecl K k2) {
        return (List) super.mo3331k(k2);
    }

    @Override // com.applovin.exoplayer2.common.p025a.AbstractC0977d, com.applovin.exoplayer2.common.p025a.AbstractC0979f, com.applovin.exoplayer2.common.p025a.InterfaceC0952ac
    /* renamed from: c */
    public boolean mo3327c(@NullableDecl K k2, @NullableDecl V v) {
        return super.mo3327c(k2, v);
    }

    @Override // com.applovin.exoplayer2.common.p025a.AbstractC0979f, com.applovin.exoplayer2.common.p025a.InterfaceC0952ac
    /* renamed from: fc */
    public Map<K, Collection<V>> mo3328fc() {
        return super.mo3328fc();
    }

    @Override // com.applovin.exoplayer2.common.p025a.AbstractC0979f
    public boolean equals(@NullableDecl Object obj) {
        return super.equals(obj);
    }
}
