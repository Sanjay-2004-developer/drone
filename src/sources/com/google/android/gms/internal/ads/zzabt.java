package com.google.android.gms.internal.ads;

import com.mbridge.msdk.playercommon.exoplayer2.C7963C;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
public class zzabt implements zzade {
    private final long zza;
    private final long zzb;
    private final int zzc;
    private final long zzd;
    private final int zze;
    private final long zzf;

    public zzabt(long j2, long j3, int i2, int i3, boolean z) {
        long zzc;
        this.zza = j2;
        this.zzb = j3;
        this.zzc = i3 == -1 ? 1 : i3;
        this.zze = i2;
        if (j2 == -1) {
            this.zzd = -1L;
            zzc = C7963C.TIME_UNSET;
        } else {
            this.zzd = j2 - j3;
            zzc = zzc(j2, j3, i2);
        }
        this.zzf = zzc;
    }

    private static long zzc(long j2, long j3, int i2) {
        return (Math.max(0L, j2 - j3) * 8000000) / i2;
    }

    @Override // com.google.android.gms.internal.ads.zzade
    public final long zza() {
        return this.zzf;
    }

    public final long zzb(long j2) {
        return zzc(j2, this.zzb, this.zze);
    }

    @Override // com.google.android.gms.internal.ads.zzade
    public final zzadc zzg(long j2) {
        long j3 = this.zzd;
        if (j3 == -1) {
            zzadf zzadfVar = new zzadf(0L, this.zzb);
            return new zzadc(zzadfVar, zzadfVar);
        }
        long j4 = this.zzc;
        long j5 = (((this.zze * j2) / 8000000) / j4) * j4;
        if (j3 != -1) {
            j5 = Math.min(j5, j3 - j4);
        }
        long max = this.zzb + Math.max(j5, 0L);
        long zzb = zzb(max);
        zzadf zzadfVar2 = new zzadf(zzb, max);
        if (this.zzd != -1 && zzb < j2) {
            long j6 = max + this.zzc;
            if (j6 < this.zza) {
                return new zzadc(zzadfVar2, new zzadf(zzb(j6), j6));
            }
        }
        return new zzadc(zzadfVar2, zzadfVar2);
    }

    @Override // com.google.android.gms.internal.ads.zzade
    public final boolean zzh() {
        return this.zzd != -1;
    }
}
