package com.google.android.gms.internal.ads;

import java.math.RoundingMode;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
final class zzalw implements zzade {
    private final zzalt zza;
    private final int zzb;
    private final long zzc;
    private final long zzd;
    private final long zze;

    public zzalw(zzalt zzaltVar, int i2, long j2, long j3) {
        this.zza = zzaltVar;
        this.zzb = i2;
        this.zzc = j2;
        long j4 = (j3 - j2) / zzaltVar.zzd;
        this.zzd = j4;
        this.zze = zzb(j4);
    }

    private final long zzb(long j2) {
        return zzfs.zzs(j2 * this.zzb, 1000000L, this.zza.zzc, RoundingMode.FLOOR);
    }

    @Override // com.google.android.gms.internal.ads.zzade
    public final long zza() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.ads.zzade
    public final zzadc zzg(long j2) {
        long max = Math.max(0L, Math.min((this.zza.zzc * j2) / (this.zzb * 1000000), this.zzd - 1));
        long zzb = zzb(max);
        zzadf zzadfVar = new zzadf(zzb, this.zzc + (this.zza.zzd * max));
        if (zzb >= j2 || max == this.zzd - 1) {
            return new zzadc(zzadfVar, zzadfVar);
        }
        long j3 = max + 1;
        return new zzadc(zzadfVar, new zzadf(zzb(j3), this.zzc + (j3 * this.zza.zzd)));
    }

    @Override // com.google.android.gms.internal.ads.zzade
    public final boolean zzh() {
        return true;
    }
}
