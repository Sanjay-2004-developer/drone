package com.applovin.exoplayer2.common.p025a;

import com.applovin.exoplayer2.common.base.Preconditions;

/* renamed from: com.applovin.exoplayer2.common.a.j */
/* loaded from: classes.dex */
final class C0983j {
    /* renamed from: j */
    static void m3453j(Object obj, Object obj2) {
        if (obj == null) {
            throw new NullPointerException("null key in entry: null=" + obj2);
        }
        if (obj2 != null) {
            return;
        }
        throw new NullPointerException("null value in entry: " + obj + "=null");
    }

    /* renamed from: a */
    static int m3452a(int i2, String str) {
        if (i2 >= 0) {
            return i2;
        }
        throw new IllegalArgumentException(str + " cannot be negative but was: " + i2);
    }

    /* renamed from: I */
    static void m3451I(boolean z) {
        Preconditions.checkState(z, "no calls to next() since the last call to remove()");
    }
}
