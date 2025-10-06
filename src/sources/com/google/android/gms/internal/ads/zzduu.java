package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import com.ironsource.mediationsdk.testSuite.adBridge.C7123b;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
public final class zzduu {
    private final zzblb zza;

    zzduu(zzblb zzblbVar) {
        this.zza = zzblbVar;
    }

    private final void zzs(zzdut zzdutVar) throws RemoteException {
        String zza = zzdut.zza(zzdutVar);
        zzcbn.zzi("Dispatching AFMA event on publisher webview: ".concat(zza));
        this.zza.zzb(zza);
    }

    public final void zza() throws RemoteException {
        zzs(new zzdut("initialize", null));
    }

    public final void zzb(long j2) throws RemoteException {
        zzdut zzdutVar = new zzdut("interstitial", null);
        zzdutVar.zza = Long.valueOf(j2);
        zzdutVar.zzc = C7123b.f16626f;
        this.zza.zzb(zzdut.zza(zzdutVar));
    }

    public final void zzc(long j2) throws RemoteException {
        zzdut zzdutVar = new zzdut("interstitial", null);
        zzdutVar.zza = Long.valueOf(j2);
        zzdutVar.zzc = C7123b.f16627g;
        zzs(zzdutVar);
    }

    public final void zzd(long j2, int i2) throws RemoteException {
        zzdut zzdutVar = new zzdut("interstitial", null);
        zzdutVar.zza = Long.valueOf(j2);
        zzdutVar.zzc = "onAdFailedToLoad";
        zzdutVar.zzd = Integer.valueOf(i2);
        zzs(zzdutVar);
    }

    public final void zze(long j2) throws RemoteException {
        zzdut zzdutVar = new zzdut("interstitial", null);
        zzdutVar.zza = Long.valueOf(j2);
        zzdutVar.zzc = C7123b.f16630j;
        zzs(zzdutVar);
    }

    public final void zzf(long j2) throws RemoteException {
        zzdut zzdutVar = new zzdut("interstitial", null);
        zzdutVar.zza = Long.valueOf(j2);
        zzdutVar.zzc = "onNativeAdObjectNotAvailable";
        zzs(zzdutVar);
    }

    public final void zzg(long j2) throws RemoteException {
        zzdut zzdutVar = new zzdut("interstitial", null);
        zzdutVar.zza = Long.valueOf(j2);
        zzdutVar.zzc = C7123b.f16623c;
        zzs(zzdutVar);
    }

    public final void zzh(long j2) throws RemoteException {
        zzdut zzdutVar = new zzdut("creation", null);
        zzdutVar.zza = Long.valueOf(j2);
        zzdutVar.zzc = "nativeObjectCreated";
        zzs(zzdutVar);
    }

    public final void zzi(long j2) throws RemoteException {
        zzdut zzdutVar = new zzdut("creation", null);
        zzdutVar.zza = Long.valueOf(j2);
        zzdutVar.zzc = "nativeObjectNotCreated";
        zzs(zzdutVar);
    }

    public final void zzj(long j2) throws RemoteException {
        zzdut zzdutVar = new zzdut("rewarded", null);
        zzdutVar.zza = Long.valueOf(j2);
        zzdutVar.zzc = C7123b.f16626f;
        zzs(zzdutVar);
    }

    public final void zzk(long j2) throws RemoteException {
        zzdut zzdutVar = new zzdut("rewarded", null);
        zzdutVar.zza = Long.valueOf(j2);
        zzdutVar.zzc = "onRewardedAdClosed";
        zzs(zzdutVar);
    }

    public final void zzl(long j2, zzbxg zzbxgVar) throws RemoteException {
        zzdut zzdutVar = new zzdut("rewarded", null);
        zzdutVar.zza = Long.valueOf(j2);
        zzdutVar.zzc = "onUserEarnedReward";
        zzdutVar.zze = zzbxgVar.zzf();
        zzdutVar.zzf = Integer.valueOf(zzbxgVar.zze());
        zzs(zzdutVar);
    }

    public final void zzm(long j2, int i2) throws RemoteException {
        zzdut zzdutVar = new zzdut("rewarded", null);
        zzdutVar.zza = Long.valueOf(j2);
        zzdutVar.zzc = "onRewardedAdFailedToLoad";
        zzdutVar.zzd = Integer.valueOf(i2);
        zzs(zzdutVar);
    }

    public final void zzn(long j2, int i2) throws RemoteException {
        zzdut zzdutVar = new zzdut("rewarded", null);
        zzdutVar.zza = Long.valueOf(j2);
        zzdutVar.zzc = "onRewardedAdFailedToShow";
        zzdutVar.zzd = Integer.valueOf(i2);
        zzs(zzdutVar);
    }

    public final void zzo(long j2) throws RemoteException {
        zzdut zzdutVar = new zzdut("rewarded", null);
        zzdutVar.zza = Long.valueOf(j2);
        zzdutVar.zzc = "onAdImpression";
        zzs(zzdutVar);
    }

    public final void zzp(long j2) throws RemoteException {
        zzdut zzdutVar = new zzdut("rewarded", null);
        zzdutVar.zza = Long.valueOf(j2);
        zzdutVar.zzc = "onRewardedAdLoaded";
        zzs(zzdutVar);
    }

    public final void zzq(long j2) throws RemoteException {
        zzdut zzdutVar = new zzdut("rewarded", null);
        zzdutVar.zza = Long.valueOf(j2);
        zzdutVar.zzc = "onNativeAdObjectNotAvailable";
        zzs(zzdutVar);
    }

    public final void zzr(long j2) throws RemoteException {
        zzdut zzdutVar = new zzdut("rewarded", null);
        zzdutVar.zza = Long.valueOf(j2);
        zzdutVar.zzc = "onRewardedAdOpened";
        zzs(zzdutVar);
    }
}
