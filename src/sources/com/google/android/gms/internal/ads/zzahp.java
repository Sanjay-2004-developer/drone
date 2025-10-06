package com.google.android.gms.internal.ads;

import java.math.RoundingMode;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
final class zzahp implements zzahn {
    private final long zza;
    private final int zzb;
    private final long zzc;
    private final long zzd;
    private final long zze;
    private final long[] zzf;

    private zzahp(long j2, int i2, long j3, long j4, long[] jArr) {
        this.zza = j2;
        this.zzb = i2;
        this.zzc = j3;
        this.zzf = jArr;
        this.zzd = j4;
        this.zze = j4 != -1 ? j2 + j4 : -1L;
    }

    public static zzahp zzb(long j2, long j3, zzacy zzacyVar, zzfj zzfjVar) {
        int zzo;
        int i2 = zzacyVar.zzg;
        int i3 = zzacyVar.zzd;
        int zzf = zzfjVar.zzf();
        if ((zzf & 1) != 1 || (zzo = zzfjVar.zzo()) == 0) {
            return null;
        }
        int i4 = zzf & 6;
        long zzs = zzfs.zzs(zzo, i2 * 1000000, i3, RoundingMode.FLOOR);
        if (i4 != 6) {
            return new zzahp(j3, zzacyVar.zzc, zzs, -1L, null);
        }
        long zzt = zzfjVar.zzt();
        long[] jArr = new long[100];
        for (int i5 = 0; i5 < 100; i5++) {
            jArr[i5] = zzfjVar.zzl();
        }
        if (j2 != -1) {
            long j4 = j3 + zzt;
            if (j2 != j4) {
                zzez.zzf("XingSeeker", "XING data size mismatch: " + j2 + ", " + j4);
            }
        }
        return new zzahp(j3, zzacyVar.zzc, zzs, zzt, jArr);
    }

    private final long zze(int i2) {
        return (this.zzc * i2) / 100;
    }

    @Override // com.google.android.gms.internal.ads.zzade
    public final long zza() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzahn
    public final long zzc() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.ads.zzahn
    public final long zzd(long j2) {
        if (!zzh()) {
            return 0L;
        }
        long j3 = j2 - this.zza;
        if (j3 <= this.zzb) {
            return 0L;
        }
        long[] jArr = this.zzf;
        zzef.zzb(jArr);
        double d2 = (j3 * 256.0d) / this.zzd;
        int zzc = zzfs.zzc(jArr, (long) d2, true, true);
        long zze = zze(zzc);
        long j4 = jArr[zzc];
        int i2 = zzc + 1;
        long zze2 = zze(i2);
        return zze + Math.round((j4 == (zzc == 99 ? 256L : jArr[i2]) ? 0.0d : (d2 - j4) / (r0 - j4)) * (zze2 - zze));
    }

    @Override // com.google.android.gms.internal.ads.zzade
    public final zzadc zzg(long j2) {
        if (!zzh()) {
            zzadf zzadfVar = new zzadf(0L, this.zza + this.zzb);
            return new zzadc(zzadfVar, zzadfVar);
        }
        long max = Math.max(0L, Math.min(j2, this.zzc));
        double d2 = (max * 100.0d) / this.zzc;
        double d3 = 0.0d;
        if (d2 > 0.0d) {
            if (d2 >= 100.0d) {
                d3 = 256.0d;
            } else {
                int i2 = (int) d2;
                long[] jArr = this.zzf;
                zzef.zzb(jArr);
                double d4 = jArr[i2];
                d3 = d4 + ((d2 - i2) * ((i2 == 99 ? 256.0d : jArr[i2 + 1]) - d4));
            }
        }
        long j3 = this.zzd;
        zzadf zzadfVar2 = new zzadf(max, this.zza + Math.max(this.zzb, Math.min(Math.round((d3 / 256.0d) * j3), j3 - 1)));
        return new zzadc(zzadfVar2, zzadfVar2);
    }

    @Override // com.google.android.gms.internal.ads.zzade
    public final boolean zzh() {
        return this.zzf != null;
    }
}
