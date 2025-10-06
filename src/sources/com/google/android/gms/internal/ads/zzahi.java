package com.google.android.gms.internal.ads;

import android.util.Pair;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
final class zzahi implements zzahn {
    private final long[] zza;
    private final long[] zzb;
    private final long zzc;

    private zzahi(long[] jArr, long[] jArr2, long j2) {
        this.zza = jArr;
        this.zzb = jArr2;
        this.zzc = j2 == C7963C.TIME_UNSET ? zzfs.zzq(jArr2[jArr2.length - 1]) : j2;
    }

    public static zzahi zzb(long j2, zzagf zzagfVar, long j3) {
        int length = zzagfVar.zzd.length;
        int i2 = length + 1;
        long[] jArr = new long[i2];
        long[] jArr2 = new long[i2];
        jArr[0] = j2;
        long j4 = 0;
        jArr2[0] = 0;
        for (int i3 = 1; i3 <= length; i3++) {
            int i4 = i3 - 1;
            j2 += zzagfVar.zzb + zzagfVar.zzd[i4];
            j4 += zzagfVar.zzc + zzagfVar.zze[i4];
            jArr[i3] = j2;
            jArr2[i3] = j4;
        }
        return new zzahi(jArr, jArr2, j3);
    }

    private static Pair zze(long j2, long[] jArr, long[] jArr2) {
        int zzc = zzfs.zzc(jArr, j2, true, true);
        long j3 = jArr[zzc];
        long j4 = jArr2[zzc];
        int i2 = zzc + 1;
        if (i2 == jArr.length) {
            return Pair.create(Long.valueOf(j3), Long.valueOf(j4));
        }
        return Pair.create(Long.valueOf(j2), Long.valueOf(((long) ((jArr[i2] == j3 ? 0.0d : (j2 - j3) / (r6 - j3)) * (jArr2[i2] - j4))) + j4));
    }

    @Override // com.google.android.gms.internal.ads.zzade
    public final long zza() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzahn
    public final long zzc() {
        return -1L;
    }

    @Override // com.google.android.gms.internal.ads.zzahn
    public final long zzd(long j2) {
        return zzfs.zzq(((Long) zze(j2, this.zza, this.zzb).second).longValue());
    }

    @Override // com.google.android.gms.internal.ads.zzade
    public final zzadc zzg(long j2) {
        Pair zze = zze(zzfs.zzt(Math.max(0L, Math.min(j2, this.zzc))), this.zzb, this.zza);
        zzadf zzadfVar = new zzadf(zzfs.zzq(((Long) zze.first).longValue()), ((Long) zze.second).longValue());
        return new zzadc(zzadfVar, zzadfVar);
    }

    @Override // com.google.android.gms.internal.ads.zzade
    public final boolean zzh() {
        return true;
    }
}
