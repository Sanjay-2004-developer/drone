package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
public final class zzio {
    private final long zza;
    private final long zzb;
    private long zzc = C7963C.TIME_UNSET;
    private long zzd = C7963C.TIME_UNSET;
    private long zzf = C7963C.TIME_UNSET;
    private long zzg = C7963C.TIME_UNSET;
    private float zzj = 0.97f;
    private float zzi = 1.03f;
    private float zzk = 1.0f;
    private long zzl = C7963C.TIME_UNSET;
    private long zze = C7963C.TIME_UNSET;
    private long zzh = C7963C.TIME_UNSET;
    private long zzm = C7963C.TIME_UNSET;
    private long zzn = C7963C.TIME_UNSET;

    /* synthetic */ zzio(float f2, float f3, long j2, float f4, long j3, long j4, float f5, zzin zzinVar) {
        this.zza = j3;
        this.zzb = j4;
    }

    private static long zzf(long j2, long j3, float f2) {
        return (long) ((j2 * 0.999f) + (j3 * 9.999871E-4f));
    }

    private final void zzg() {
        long j2 = this.zzc;
        if (j2 != C7963C.TIME_UNSET) {
            long j3 = this.zzd;
            if (j3 != C7963C.TIME_UNSET) {
                j2 = j3;
            }
            long j4 = this.zzf;
            if (j4 != C7963C.TIME_UNSET && j2 < j4) {
                j2 = j4;
            }
            long j5 = this.zzg;
            if (j5 != C7963C.TIME_UNSET && j2 > j5) {
                j2 = j5;
            }
        } else {
            j2 = -9223372036854775807L;
        }
        if (this.zze == j2) {
            return;
        }
        this.zze = j2;
        this.zzh = j2;
        this.zzm = C7963C.TIME_UNSET;
        this.zzn = C7963C.TIME_UNSET;
        this.zzl = C7963C.TIME_UNSET;
    }

    public final long zzb() {
        return this.zzh;
    }

    public final void zzc() {
        long j2 = this.zzh;
        if (j2 == C7963C.TIME_UNSET) {
            return;
        }
        long j3 = j2 + this.zzb;
        this.zzh = j3;
        long j4 = this.zzg;
        if (j4 != C7963C.TIME_UNSET && j3 > j4) {
            this.zzh = j4;
        }
        this.zzl = C7963C.TIME_UNSET;
    }

    public final void zzd(zzbi zzbiVar) {
        long j2 = zzbiVar.zzc;
        this.zzc = zzfs.zzq(C7963C.TIME_UNSET);
        long j3 = zzbiVar.zzd;
        this.zzf = zzfs.zzq(C7963C.TIME_UNSET);
        long j4 = zzbiVar.zze;
        this.zzg = zzfs.zzq(C7963C.TIME_UNSET);
        float f2 = zzbiVar.zzf;
        this.zzj = 0.97f;
        float f3 = zzbiVar.zzg;
        this.zzi = 1.03f;
        zzg();
    }

    public final void zze(long j2) {
        this.zzd = j2;
        zzg();
    }

    public final float zza(long j2, long j3) {
        if (this.zzc == C7963C.TIME_UNSET) {
            return 1.0f;
        }
        long j4 = j2 - j3;
        long j5 = this.zzm;
        if (j5 == C7963C.TIME_UNSET) {
            this.zzm = j4;
            this.zzn = 0L;
        } else {
            long max = Math.max(j4, zzf(j5, j4, 0.999f));
            this.zzm = max;
            this.zzn = zzf(this.zzn, Math.abs(j4 - max), 0.999f);
        }
        if (this.zzl != C7963C.TIME_UNSET && SystemClock.elapsedRealtime() - this.zzl < 1000) {
            return this.zzk;
        }
        this.zzl = SystemClock.elapsedRealtime();
        long j6 = this.zzm + (this.zzn * 3);
        if (this.zzh > j6) {
            float zzq = zzfs.zzq(1000L);
            long[] jArr = {j6, this.zze, this.zzh - (((long) ((this.zzk - 1.0f) * zzq)) + ((long) ((this.zzi - 1.0f) * zzq)))};
            for (int i2 = 1; i2 < 3; i2++) {
                long j7 = jArr[i2];
                if (j7 > j6) {
                    j6 = j7;
                }
            }
            this.zzh = j6;
        } else {
            j6 = Math.max(this.zzh, Math.min(j2 - ((long) (Math.max(0.0f, this.zzk - 1.0f) / 1.0E-7f)), j6));
            this.zzh = j6;
            long j8 = this.zzg;
            if (j8 != C7963C.TIME_UNSET && j6 > j8) {
                this.zzh = j8;
                j6 = j8;
            }
        }
        long j9 = j2 - j6;
        if (Math.abs(j9) < this.zza) {
            this.zzk = 1.0f;
            return 1.0f;
        }
        float max2 = Math.max(this.zzj, Math.min((j9 * 1.0E-7f) + 1.0f, this.zzi));
        this.zzk = max2;
        return max2;
    }
}
