package com.google.android.gms.internal.ads;

import com.mbridge.msdk.playercommon.exoplayer2.C7963C;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
public final class zzue extends zzda {
    private final zzbs zzc;

    public zzue(zzbs zzbsVar) {
        this.zzc = zzbsVar;
    }

    @Override // com.google.android.gms.internal.ads.zzda
    public final int zza(Object obj) {
        return obj == zzud.zzd ? 0 : -1;
    }

    @Override // com.google.android.gms.internal.ads.zzda
    public final int zzb() {
        return 1;
    }

    @Override // com.google.android.gms.internal.ads.zzda
    public final int zzc() {
        return 1;
    }

    @Override // com.google.android.gms.internal.ads.zzda
    public final zzcx zzd(int i2, zzcx zzcxVar, boolean z) {
        zzcxVar.zzl(z ? 0 : null, z ? zzud.zzd : null, 0, C7963C.TIME_UNSET, 0L, zzd.zza, true);
        return zzcxVar;
    }

    @Override // com.google.android.gms.internal.ads.zzda
    public final zzcz zze(int i2, zzcz zzczVar, long j2) {
        zzczVar.zza(zzcz.zza, this.zzc, null, C7963C.TIME_UNSET, C7963C.TIME_UNSET, C7963C.TIME_UNSET, false, true, null, 0L, C7963C.TIME_UNSET, 0, 0, 0L);
        zzczVar.zzm = true;
        return zzczVar;
    }

    @Override // com.google.android.gms.internal.ads.zzda
    public final Object zzf(int i2) {
        return zzud.zzd;
    }
}
