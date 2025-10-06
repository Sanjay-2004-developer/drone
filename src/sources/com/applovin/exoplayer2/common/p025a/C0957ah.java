package com.applovin.exoplayer2.common.p025a;

/* renamed from: com.applovin.exoplayer2.common.a.ah */
/* loaded from: classes.dex */
public final class C0957ah {
    /* renamed from: c */
    public static <T> T[] m3350c(T[] tArr, int i2) {
        return (T[]) C0959aj.m3360c(tArr, i2);
    }

    /* renamed from: f */
    static Object[] m3352f(Object... objArr) {
        return m3351d(objArr, objArr.length);
    }

    /* renamed from: d */
    static Object[] m3351d(Object[] objArr, int i2) {
        for (int i3 = 0; i3 < i2; i3++) {
            m3349b(objArr[i3], i3);
        }
        return objArr;
    }

    /* renamed from: b */
    static Object m3349b(Object obj, int i2) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException("at index " + i2);
    }
}
