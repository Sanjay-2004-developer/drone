package com.google.android.gms.internal.ads;

import kotlinx.coroutines.internal.LockFreeTaskQueueCore;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
public final class zzfzi extends zzfzj {
    public static int zza(long j2) {
        int i2 = (int) j2;
        zzfty.zzg(((long) i2) == j2, "Out of range: %s", j2);
        return i2;
    }

    public static int zzb(int i2, int i3, int i4) {
        return Math.min(Math.max(i2, i3), LockFreeTaskQueueCore.MAX_CAPACITY_MASK);
    }

    public static int zzc(long j2) {
        if (j2 > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        if (j2 < -2147483648L) {
            return Integer.MIN_VALUE;
        }
        return (int) j2;
    }
}
