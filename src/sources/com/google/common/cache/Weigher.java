package com.google.common.cache;

@ElementTypesAreNonnullByDefault
/* loaded from: classes3.dex */
public interface Weigher<K, V> {
    int weigh(K k2, V v);
}
