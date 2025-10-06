package com.applovin.exoplayer2.common.p025a;

import java.util.Collection;
import java.util.Map;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* renamed from: com.applovin.exoplayer2.common.a.ac */
/* loaded from: classes.dex */
public interface InterfaceC0952ac<K, V> {
    /* renamed from: c */
    boolean mo3327c(@NullableDecl K k2, @NullableDecl V v);

    void clear();

    /* renamed from: fc */
    Map<K, Collection<V>> mo3328fc();

    /* renamed from: h */
    boolean mo3329h(@NullableDecl Object obj, @NullableDecl Object obj2);

    /* renamed from: i */
    boolean mo3330i(@NullableDecl Object obj, @NullableDecl Object obj2);

    /* renamed from: k */
    Collection<V> mo3331k(@NullableDecl K k2);

    int size();

    Collection<V> values();
}
