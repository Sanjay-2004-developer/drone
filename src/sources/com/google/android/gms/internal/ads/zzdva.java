package com.google.android.gms.internal.ads;

import android.os.RemoteException;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
final class zzdva extends com.google.android.gms.ads.internal.client.zzbg {
    final /* synthetic */ zzduu zza;
    final /* synthetic */ zzdvb zzb;

    zzdva(zzdvb zzdvbVar, zzduu zzduuVar) {
        this.zzb = zzdvbVar;
        this.zza = zzduuVar;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbh
    public final void zzc() throws RemoteException {
        long j2;
        zzdvb zzdvbVar = this.zzb;
        zzduu zzduuVar = this.zza;
        j2 = zzdvbVar.zza;
        zzduuVar.zzb(j2);
    }

    @Override // com.google.android.gms.ads.internal.client.zzbh
    public final void zzd() throws RemoteException {
        long j2;
        zzdvb zzdvbVar = this.zzb;
        zzduu zzduuVar = this.zza;
        j2 = zzdvbVar.zza;
        zzduuVar.zzc(j2);
    }

    @Override // com.google.android.gms.ads.internal.client.zzbh
    public final void zze(int i2) throws RemoteException {
        long j2;
        zzdvb zzdvbVar = this.zzb;
        zzduu zzduuVar = this.zza;
        j2 = zzdvbVar.zza;
        zzduuVar.zzd(j2, i2);
    }

    @Override // com.google.android.gms.ads.internal.client.zzbh
    public final void zzf(com.google.android.gms.ads.internal.client.zze zzeVar) throws RemoteException {
        long j2;
        zzdvb zzdvbVar = this.zzb;
        zzduu zzduuVar = this.zza;
        j2 = zzdvbVar.zza;
        zzduuVar.zzd(j2, zzeVar.zza);
    }

    @Override // com.google.android.gms.ads.internal.client.zzbh
    public final void zzg() {
    }

    @Override // com.google.android.gms.ads.internal.client.zzbh
    public final void zzh() {
    }

    @Override // com.google.android.gms.ads.internal.client.zzbh
    public final void zzi() throws RemoteException {
        long j2;
        zzdvb zzdvbVar = this.zzb;
        zzduu zzduuVar = this.zza;
        j2 = zzdvbVar.zza;
        zzduuVar.zze(j2);
    }

    @Override // com.google.android.gms.ads.internal.client.zzbh
    public final void zzj() throws RemoteException {
        long j2;
        zzdvb zzdvbVar = this.zzb;
        zzduu zzduuVar = this.zza;
        j2 = zzdvbVar.zza;
        zzduuVar.zzg(j2);
    }

    @Override // com.google.android.gms.ads.internal.client.zzbh
    public final void zzk() {
    }
}
