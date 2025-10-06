package com.applovin.exoplayer2.common.p026b;

import com.applovin.exoplayer2.common.base.Preconditions;

/* renamed from: com.applovin.exoplayer2.common.b.d */
/* loaded from: classes.dex */
public final class C1003d {
    /* renamed from: ae */
    public static int m3601ae(long j2) {
        return (int) (j2 ^ (j2 >>> 32));
    }

    /* renamed from: j */
    public static int m3602j(long j2, long j3) {
        if (j2 < j3) {
            return -1;
        }
        return j2 > j3 ? 1 : 0;
    }

    /* renamed from: a */
    public static long m3600a(long... jArr) {
        Preconditions.checkArgument(jArr.length > 0);
        long j2 = jArr[0];
        for (int i2 = 1; i2 < jArr.length; i2++) {
            long j3 = jArr[i2];
            if (j3 > j2) {
                j2 = j3;
            }
        }
        return j2;
    }
}
