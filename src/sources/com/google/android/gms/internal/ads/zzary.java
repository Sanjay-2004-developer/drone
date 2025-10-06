package com.google.android.gms.internal.ads;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
final class zzary implements zzfow {
    final /* synthetic */ zzfnt zza;

    zzary(zzfnt zzfntVar) {
        this.zza = zzfntVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfow
    public final void zza(int i2, long j2) {
        this.zza.zzd(i2, System.currentTimeMillis() - j2);
    }

    @Override // com.google.android.gms.internal.ads.zzfow
    public final void zzb(int i2, long j2, String str) {
        this.zza.zze(i2, System.currentTimeMillis() - j2, str);
    }
}
