package com.google.android.gms.internal.ads;

import java.io.IOException;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
abstract class zzajh {
    private zzadk zzb;
    private zzach zzc;
    private zzajc zzd;
    private long zze;
    private long zzf;
    private long zzg;
    private int zzh;
    private int zzi;
    private long zzk;
    private boolean zzl;
    private boolean zzm;
    private final zzaja zza = new zzaja();
    private zzaje zzj = new zzaje();

    protected abstract long zza(zzfj zzfjVar);

    protected void zzb(boolean z) {
        int i2;
        if (z) {
            this.zzj = new zzaje();
            this.zzf = 0L;
            i2 = 0;
        } else {
            i2 = 1;
        }
        this.zzh = i2;
        this.zze = -1L;
        this.zzg = 0L;
    }

    @EnsuresNonNullIf(expression = {"#3.format"}, result = false)
    protected abstract boolean zzc(zzfj zzfjVar, long j2, zzaje zzajeVar) throws IOException;

    final int zze(zzacf zzacfVar, zzadb zzadbVar) throws IOException {
        zzef.zzb(this.zzb);
        int i2 = zzfs.zza;
        int i3 = this.zzh;
        if (i3 == 0) {
            while (this.zza.zze(zzacfVar)) {
                long zzf = zzacfVar.zzf();
                long j2 = this.zzf;
                this.zzk = zzf - j2;
                if (zzc(this.zza.zza(), j2, this.zzj)) {
                    this.zzf = zzacfVar.zzf();
                } else {
                    zzam zzamVar = this.zzj.zza;
                    this.zzi = zzamVar.zzA;
                    if (!this.zzm) {
                        this.zzb.zzl(zzamVar);
                        this.zzm = true;
                    }
                    zzajc zzajcVar = this.zzj.zzb;
                    if (zzajcVar != null) {
                        this.zzd = zzajcVar;
                    } else if (zzacfVar.zzd() == -1) {
                        this.zzd = new zzajg(null);
                    } else {
                        zzajb zzb = this.zza.zzb();
                        this.zzd = new zzaiv(this, this.zzf, zzacfVar.zzd(), zzb.zzd + zzb.zze, zzb.zzb, (zzb.zza & 4) != 0);
                    }
                    this.zzh = 2;
                    this.zza.zzd();
                }
            }
            this.zzh = 3;
            return -1;
        }
        if (i3 == 1) {
            ((zzabu) zzacfVar).zzo((int) this.zzf, false);
            this.zzh = 2;
            return 0;
        }
        if (i3 != 2) {
            return -1;
        }
        long zzd = this.zzd.zzd(zzacfVar);
        if (zzd >= 0) {
            zzadbVar.zza = zzd;
            return 1;
        }
        if (zzd < -1) {
            zzi(-(zzd + 2));
        }
        if (!this.zzl) {
            zzade zze = this.zzd.zze();
            zzef.zzb(zze);
            this.zzc.zzO(zze);
            this.zzl = true;
        }
        if (this.zzk <= 0 && !this.zza.zze(zzacfVar)) {
            this.zzh = 3;
            return -1;
        }
        this.zzk = 0L;
        zzfj zza = this.zza.zza();
        long zza2 = zza(zza);
        if (zza2 >= 0) {
            long j3 = this.zzg;
            if (j3 + zza2 >= this.zze) {
                long zzf2 = zzf(j3);
                zzadi.zzb(this.zzb, zza, zza.zzd());
                this.zzb.zzt(zzf2, 1, zza.zzd(), 0, null);
                this.zze = -1L;
            }
        }
        this.zzg += zza2;
        return 0;
    }

    protected final long zzf(long j2) {
        return (j2 * 1000000) / this.zzi;
    }

    protected final long zzg(long j2) {
        return (this.zzi * j2) / 1000000;
    }

    final void zzh(zzach zzachVar, zzadk zzadkVar) {
        this.zzc = zzachVar;
        this.zzb = zzadkVar;
        zzb(true);
    }

    protected void zzi(long j2) {
        this.zzg = j2;
    }

    final void zzj(long j2, long j3) {
        this.zza.zzc();
        if (j2 == 0) {
            zzb(!this.zzl);
            return;
        }
        if (this.zzh != 0) {
            this.zze = zzg(j3);
            zzajc zzajcVar = this.zzd;
            int i2 = zzfs.zza;
            zzajcVar.zzg(this.zze);
            this.zzh = 2;
        }
    }
}
