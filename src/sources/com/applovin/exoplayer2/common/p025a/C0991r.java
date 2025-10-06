package com.applovin.exoplayer2.common.p025a;

import java.io.Serializable;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* renamed from: com.applovin.exoplayer2.common.a.r */
/* loaded from: classes.dex */
class C0991r<K, V> extends AbstractC0978e<K, V> implements Serializable {

    /* renamed from: oy */
    @NullableDecl
    final V f2470oy;

    /* renamed from: pn */
    @NullableDecl
    final K f2471pn;

    C0991r(@NullableDecl K k2, @NullableDecl V v) {
        this.f2471pn = k2;
        this.f2470oy = v;
    }

    @Override // com.applovin.exoplayer2.common.p025a.AbstractC0978e, java.util.Map.Entry
    @NullableDecl
    public final K getKey() {
        return this.f2471pn;
    }

    @Override // com.applovin.exoplayer2.common.p025a.AbstractC0978e, java.util.Map.Entry
    @NullableDecl
    public final V getValue() {
        return this.f2470oy;
    }

    @Override // com.applovin.exoplayer2.common.p025a.AbstractC0978e, java.util.Map.Entry
    public final V setValue(V v) {
        throw new UnsupportedOperationException();
    }
}
