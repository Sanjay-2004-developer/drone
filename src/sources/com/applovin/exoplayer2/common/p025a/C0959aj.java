package com.applovin.exoplayer2.common.p025a;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Map;

/* renamed from: com.applovin.exoplayer2.common.a.aj */
/* loaded from: classes.dex */
final class C0959aj {
    /* renamed from: bn */
    static <K, V> Map<K, V> m3359bn(int i2) {
        return C0985l.m3460aT(i2);
    }

    /* renamed from: gR */
    static <K, V> Map<K, V> m3361gR() {
        return C0985l.m3469fH();
    }

    /* renamed from: c */
    static <T> T[] m3360c(T[] tArr, int i2) {
        return (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), i2));
    }

    /* renamed from: a */
    static <T> T[] m3358a(Object[] objArr, int i2, int i3, T[] tArr) {
        return (T[]) Arrays.copyOfRange(objArr, i2, i3, tArr.getClass());
    }
}
