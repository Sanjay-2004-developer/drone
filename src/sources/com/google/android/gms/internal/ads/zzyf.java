package com.google.android.gms.internal.ads;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
public final class zzyf {
    public final int zza;
    public final zzmc[] zzb;
    public final zzxy[] zzc;
    public final zzdn zzd;
    public final Object zze;

    public zzyf(zzmc[] zzmcVarArr, zzxy[] zzxyVarArr, zzdn zzdnVar, Object obj) {
        this.zzb = zzmcVarArr;
        this.zzc = (zzxy[]) zzxyVarArr.clone();
        this.zzd = zzdnVar;
        this.zze = obj;
        this.zza = zzmcVarArr.length;
    }

    public final boolean zza(zzyf zzyfVar, int i2) {
        return zzyfVar != null && zzfs.zzF(this.zzb[i2], zzyfVar.zzb[i2]) && zzfs.zzF(this.zzc[i2], zzyfVar.zzc[i2]);
    }

    public final boolean zzb(int i2) {
        return this.zzb[i2] != null;
    }
}
