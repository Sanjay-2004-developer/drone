package com.google.android.gms.internal.ads;

import com.mbridge.msdk.playercommon.exoplayer2.C7963C;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
final class zzlc {
    public final zzui zza;
    public final Object zzb;
    public boolean zzd;
    public boolean zze;
    public zzld zzf;
    public boolean zzg;
    private final zzmb[] zzi;
    private final zzye zzj;
    private final zzlr zzk;
    private zzlc zzl;
    private zzyf zzn;
    private long zzo;
    private zzwl zzm = zzwl.zza;
    public final zzwa[] zzc = new zzwa[2];
    private final boolean[] zzh = new boolean[2];

    public zzlc(zzmb[] zzmbVarArr, long j2, zzye zzyeVar, zzyn zzynVar, zzlr zzlrVar, zzld zzldVar, zzyf zzyfVar) {
        this.zzi = zzmbVarArr;
        this.zzo = j2;
        this.zzj = zzyeVar;
        this.zzk = zzlrVar;
        this.zzb = zzldVar.zza.zza;
        this.zzf = zzldVar;
        this.zzn = zzyfVar;
        zzuk zzukVar = zzldVar.zza;
        long j3 = zzldVar.zzb;
        long j4 = zzldVar.zzd;
        zzui zzp = zzlrVar.zzp(zzukVar, zzynVar, j3);
        this.zza = j4 != C7963C.TIME_UNSET ? new zztp(zzp, true, 0L, j4) : zzp;
    }

    private final void zzs() {
        if (!zzu()) {
            return;
        }
        int i2 = 0;
        while (true) {
            zzyf zzyfVar = this.zzn;
            if (i2 >= zzyfVar.zza) {
                return;
            }
            zzyfVar.zzb(i2);
            zzxy zzxyVar = this.zzn.zzc[i2];
            i2++;
        }
    }

    private final void zzt() {
        if (!zzu()) {
            return;
        }
        int i2 = 0;
        while (true) {
            zzyf zzyfVar = this.zzn;
            if (i2 >= zzyfVar.zza) {
                return;
            }
            zzyfVar.zzb(i2);
            zzxy zzxyVar = this.zzn.zzc[i2];
            i2++;
        }
    }

    private final boolean zzu() {
        return this.zzl == null;
    }

    public final long zza(zzyf zzyfVar, long j2, boolean z) {
        return zzb(zzyfVar, j2, false, new boolean[2]);
    }

    public final long zzb(zzyf zzyfVar, long j2, boolean z, boolean[] zArr) {
        int i2 = 0;
        while (true) {
            boolean z2 = true;
            if (i2 >= zzyfVar.zza) {
                break;
            }
            boolean[] zArr2 = this.zzh;
            if (z || !zzyfVar.zza(this.zzn, i2)) {
                z2 = false;
            }
            zArr2[i2] = z2;
            i2++;
        }
        int i3 = 0;
        while (true) {
            zzmb[] zzmbVarArr = this.zzi;
            if (i3 >= 2) {
                break;
            }
            zzmbVarArr[i3].zzb();
            i3++;
        }
        zzs();
        this.zzn = zzyfVar;
        zzt();
        long zzg = this.zza.zzg(zzyfVar.zzc, this.zzh, this.zzc, zArr, j2);
        int i4 = 0;
        while (true) {
            zzmb[] zzmbVarArr2 = this.zzi;
            if (i4 >= 2) {
                break;
            }
            zzmbVarArr2[i4].zzb();
            i4++;
        }
        this.zze = false;
        int i5 = 0;
        while (true) {
            zzwa[] zzwaVarArr = this.zzc;
            if (i5 >= 2) {
                return zzg;
            }
            if (zzwaVarArr[i5] != null) {
                zzef.zzf(zzyfVar.zzb(i5));
                this.zzi[i5].zzb();
                this.zze = true;
            } else {
                zzef.zzf(zzyfVar.zzc[i5] == null);
            }
            i5++;
        }
    }

    public final long zzc() {
        if (!this.zzd) {
            return this.zzf.zzb;
        }
        long zzb = this.zze ? this.zza.zzb() : Long.MIN_VALUE;
        return zzb == Long.MIN_VALUE ? this.zzf.zze : zzb;
    }

    public final long zzd() {
        if (this.zzd) {
            return this.zza.zzc();
        }
        return 0L;
    }

    public final long zze() {
        return this.zzo;
    }

    public final long zzf() {
        return this.zzf.zzb + this.zzo;
    }

    public final zzlc zzg() {
        return this.zzl;
    }

    public final zzwl zzh() {
        return this.zzm;
    }

    public final zzyf zzi() {
        return this.zzn;
    }

    public final zzyf zzj(float f2, zzda zzdaVar) throws zzit {
        zzyf zzo = this.zzj.zzo(this.zzi, this.zzm, this.zzf.zza, zzdaVar);
        for (zzxy zzxyVar : zzo.zzc) {
        }
        return zzo;
    }

    public final void zzk(long j2, float f2, long j3) {
        zzef.zzf(zzu());
        long j4 = j2 - this.zzo;
        zzky zzkyVar = new zzky();
        zzkyVar.zze(j4);
        zzkyVar.zzf(f2);
        zzkyVar.zzd(j3);
        this.zza.zzo(new zzla(zzkyVar, null));
    }

    public final void zzl(float f2, zzda zzdaVar) throws zzit {
        this.zzd = true;
        this.zzm = this.zza.zzi();
        zzyf zzj = zzj(f2, zzdaVar);
        zzld zzldVar = this.zzf;
        long j2 = zzldVar.zzb;
        long j3 = zzldVar.zze;
        if (j3 != C7963C.TIME_UNSET && j2 >= j3) {
            j2 = Math.max(0L, j3 - 1);
        }
        long zza = zza(zzj, j2, false);
        long j4 = this.zzo;
        zzld zzldVar2 = this.zzf;
        this.zzo = j4 + (zzldVar2.zzb - zza);
        this.zzf = zzldVar2.zzb(zza);
    }

    public final void zzm(long j2) {
        zzef.zzf(zzu());
        if (this.zzd) {
            this.zza.zzm(j2 - this.zzo);
        }
    }

    public final void zzn() {
        zzs();
        zzui zzuiVar = this.zza;
        try {
            boolean z = zzuiVar instanceof zztp;
            zzlr zzlrVar = this.zzk;
            if (z) {
                zzlrVar.zzi(((zztp) zzuiVar).zza);
            } else {
                zzlrVar.zzi(zzuiVar);
            }
        } catch (RuntimeException e2) {
            zzez.zzd("MediaPeriodHolder", "Period release failed.", e2);
        }
    }

    public final void zzo(zzlc zzlcVar) {
        if (zzlcVar == this.zzl) {
            return;
        }
        zzs();
        this.zzl = zzlcVar;
        zzt();
    }

    public final void zzp(long j2) {
        this.zzo = 1000000000000L;
    }

    public final void zzq() {
        zzui zzuiVar = this.zza;
        if (zzuiVar instanceof zztp) {
            long j2 = this.zzf.zzd;
            if (j2 == C7963C.TIME_UNSET) {
                j2 = Long.MIN_VALUE;
            }
            ((zztp) zzuiVar).zzn(0L, j2);
        }
    }

    public final boolean zzr() {
        if (this.zzd) {
            return !this.zze || this.zza.zzb() == Long.MIN_VALUE;
        }
        return false;
    }
}
