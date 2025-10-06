package com.google.android.gms.internal.ads;

import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import java.io.IOException;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
public final class zzuc implements zzui, zzuh {
    public final zzuk zza;
    private final long zzb;
    private zzum zzc;
    private zzui zzd;
    private zzuh zze;
    private long zzf = C7963C.TIME_UNSET;
    private final zzyn zzg;

    public zzuc(zzuk zzukVar, zzyn zzynVar, long j2) {
        this.zza = zzukVar;
        this.zzg = zzynVar;
        this.zzb = j2;
    }

    private final long zzv(long j2) {
        long j3 = this.zzf;
        return j3 != C7963C.TIME_UNSET ? j3 : j2;
    }

    @Override // com.google.android.gms.internal.ads.zzui
    public final long zza(long j2, zzmd zzmdVar) {
        zzui zzuiVar = this.zzd;
        int i2 = zzfs.zza;
        return zzuiVar.zza(j2, zzmdVar);
    }

    @Override // com.google.android.gms.internal.ads.zzui, com.google.android.gms.internal.ads.zzwc
    public final long zzb() {
        zzui zzuiVar = this.zzd;
        int i2 = zzfs.zza;
        return zzuiVar.zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzui, com.google.android.gms.internal.ads.zzwc
    public final long zzc() {
        zzui zzuiVar = this.zzd;
        int i2 = zzfs.zza;
        return zzuiVar.zzc();
    }

    @Override // com.google.android.gms.internal.ads.zzui
    public final long zzd() {
        zzui zzuiVar = this.zzd;
        int i2 = zzfs.zza;
        return zzuiVar.zzd();
    }

    @Override // com.google.android.gms.internal.ads.zzui
    public final long zze(long j2) {
        zzui zzuiVar = this.zzd;
        int i2 = zzfs.zza;
        return zzuiVar.zze(j2);
    }

    @Override // com.google.android.gms.internal.ads.zzwb
    public final /* bridge */ /* synthetic */ void zzf(zzwc zzwcVar) {
        zzuh zzuhVar = this.zze;
        int i2 = zzfs.zza;
        zzuhVar.zzf(this);
    }

    @Override // com.google.android.gms.internal.ads.zzui
    public final long zzg(zzxy[] zzxyVarArr, boolean[] zArr, zzwa[] zzwaVarArr, boolean[] zArr2, long j2) {
        long j3;
        long j4 = this.zzf;
        if (j4 == C7963C.TIME_UNSET || j2 != this.zzb) {
            j3 = j2;
        } else {
            this.zzf = C7963C.TIME_UNSET;
            j3 = j4;
        }
        zzui zzuiVar = this.zzd;
        int i2 = zzfs.zza;
        return zzuiVar.zzg(zzxyVarArr, zArr, zzwaVarArr, zArr2, j3);
    }

    @Override // com.google.android.gms.internal.ads.zzuh
    public final void zzh(zzui zzuiVar) {
        zzuh zzuhVar = this.zze;
        int i2 = zzfs.zza;
        zzuhVar.zzh(this);
    }

    @Override // com.google.android.gms.internal.ads.zzui
    public final zzwl zzi() {
        zzui zzuiVar = this.zzd;
        int i2 = zzfs.zza;
        return zzuiVar.zzi();
    }

    @Override // com.google.android.gms.internal.ads.zzui
    public final void zzj(long j2, boolean z) {
        zzui zzuiVar = this.zzd;
        int i2 = zzfs.zza;
        zzuiVar.zzj(j2, false);
    }

    @Override // com.google.android.gms.internal.ads.zzui
    public final void zzk() throws IOException {
        try {
            zzui zzuiVar = this.zzd;
            if (zzuiVar != null) {
                zzuiVar.zzk();
                return;
            }
            zzum zzumVar = this.zzc;
            if (zzumVar != null) {
                zzumVar.zzz();
            }
        } catch (IOException e2) {
            throw e2;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzui
    public final void zzl(zzuh zzuhVar, long j2) {
        this.zze = zzuhVar;
        zzui zzuiVar = this.zzd;
        if (zzuiVar != null) {
            zzuiVar.zzl(this, zzv(this.zzb));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzui, com.google.android.gms.internal.ads.zzwc
    public final void zzm(long j2) {
        zzui zzuiVar = this.zzd;
        int i2 = zzfs.zza;
        zzuiVar.zzm(j2);
    }

    public final long zzn() {
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.ads.zzui, com.google.android.gms.internal.ads.zzwc
    public final boolean zzo(zzla zzlaVar) {
        zzui zzuiVar = this.zzd;
        return zzuiVar != null && zzuiVar.zzo(zzlaVar);
    }

    @Override // com.google.android.gms.internal.ads.zzui, com.google.android.gms.internal.ads.zzwc
    public final boolean zzp() {
        zzui zzuiVar = this.zzd;
        return zzuiVar != null && zzuiVar.zzp();
    }

    public final long zzq() {
        return this.zzb;
    }

    public final void zzr(zzuk zzukVar) {
        long zzv = zzv(this.zzb);
        zzum zzumVar = this.zzc;
        zzumVar.getClass();
        zzui zzI = zzumVar.zzI(zzukVar, this.zzg, zzv);
        this.zzd = zzI;
        if (this.zze != null) {
            zzI.zzl(this, zzv);
        }
    }

    public final void zzs(long j2) {
        this.zzf = j2;
    }

    public final void zzu(zzum zzumVar) {
        zzef.zzf(this.zzc == null);
        this.zzc = zzumVar;
    }

    public final void zzt() {
        zzui zzuiVar = this.zzd;
        if (zzuiVar != null) {
            zzum zzumVar = this.zzc;
            zzumVar.getClass();
            zzumVar.zzG(zzuiVar);
        }
    }
}
