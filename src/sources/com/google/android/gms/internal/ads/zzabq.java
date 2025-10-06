package com.google.android.gms.internal.ads;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.IOException;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
public class zzabq {
    protected final zzabk zza;
    protected final zzabp zzb;
    protected zzabm zzc;
    private final int zzd;

    protected zzabq(zzabn zzabnVar, zzabp zzabpVar, long j2, long j3, long j4, long j5, long j6, long j7, int i2) {
        this.zzb = zzabpVar;
        this.zzd = i2;
        this.zza = new zzabk(zzabnVar, j2, 0L, j4, j5, j6, j7);
    }

    protected static final int zzf(zzacf zzacfVar, long j2, zzadb zzadbVar) {
        if (j2 == zzacfVar.zzf()) {
            return 0;
        }
        zzadbVar.zza = j2;
        return 1;
    }

    protected static final boolean zzg(zzacf zzacfVar, long j2) throws IOException {
        long zzf = j2 - zzacfVar.zzf();
        if (zzf < 0 || zzf > PlaybackStateCompat.ACTION_SET_REPEAT_MODE) {
            return false;
        }
        ((zzabu) zzacfVar).zzo((int) zzf, false);
        return true;
    }

    public final int zza(zzacf zzacfVar, zzadb zzadbVar) throws IOException {
        long j2;
        long j3;
        long j4;
        long j5;
        int i2;
        long j6;
        long j7;
        long j8;
        long j9;
        long j10;
        long j11;
        long j12;
        while (true) {
            zzabm zzabmVar = this.zzc;
            zzef.zzb(zzabmVar);
            j2 = zzabmVar.zzf;
            j3 = zzabmVar.zzg;
            long j13 = j3 - j2;
            int i3 = this.zzd;
            j4 = zzabmVar.zzh;
            if (j13 <= i3) {
                zzc(false, j2);
                return zzf(zzacfVar, j2, zzadbVar);
            }
            if (!zzg(zzacfVar, j4)) {
                return zzf(zzacfVar, j4, zzadbVar);
            }
            zzacfVar.zzj();
            zzabp zzabpVar = this.zzb;
            j5 = zzabmVar.zzb;
            zzabo zza = zzabpVar.zza(zzacfVar, j5);
            i2 = zza.zzb;
            if (i2 == -3) {
                zzc(false, j4);
                return zzf(zzacfVar, j4, zzadbVar);
            }
            if (i2 == -2) {
                j11 = zza.zzc;
                j12 = zza.zzd;
                zzabm.zzh(zzabmVar, j11, j12);
            } else {
                if (i2 != -1) {
                    j6 = zza.zzd;
                    zzg(zzacfVar, j6);
                    j7 = zza.zzd;
                    zzc(true, j7);
                    j8 = zza.zzd;
                    return zzf(zzacfVar, j8, zzadbVar);
                }
                j9 = zza.zzc;
                j10 = zza.zzd;
                zzabm.zzg(zzabmVar, j9, j10);
            }
        }
    }

    public final zzade zzb() {
        return this.zza;
    }

    protected final void zzc(boolean z, long j2) {
        this.zzc = null;
        this.zzb.zzb();
    }

    public final void zzd(long j2) {
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        zzabm zzabmVar = this.zzc;
        if (zzabmVar != null) {
            j7 = zzabmVar.zza;
            if (j7 == j2) {
                return;
            }
        }
        zzabk zzabkVar = this.zza;
        long zzf = zzabkVar.zzf(j2);
        j3 = zzabkVar.zzc;
        j4 = zzabkVar.zzd;
        j5 = zzabkVar.zze;
        j6 = zzabkVar.zzf;
        this.zzc = new zzabm(j2, zzf, 0L, j3, j4, j5, j6);
    }

    public final boolean zze() {
        return this.zzc != null;
    }
}
