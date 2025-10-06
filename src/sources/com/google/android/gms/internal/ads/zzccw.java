package com.google.android.gms.internal.ads;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
final class zzccw implements Runnable {
    final /* synthetic */ int zza;
    final /* synthetic */ int zzb;
    final /* synthetic */ zzcda zzc;

    zzccw(zzcda zzcdaVar, int i2, int i3) {
        this.zzc = zzcdaVar;
        this.zza = i2;
        this.zzb = i3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzcdb zzcdbVar;
        zzcdb zzcdbVar2;
        zzcda zzcdaVar = this.zzc;
        zzcdbVar = zzcdaVar.zzq;
        if (zzcdbVar != null) {
            int i2 = this.zza;
            int i3 = this.zzb;
            zzcdbVar2 = zzcdaVar.zzq;
            zzcdbVar2.zzj(i2, i3);
        }
    }
}
