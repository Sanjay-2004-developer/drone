package com.google.android.gms.internal.ads;

import java.io.IOException;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
final class zzvj implements zzwa {
    final /* synthetic */ zzvm zza;
    private final int zzb;

    public zzvj(zzvm zzvmVar, int i2) {
        this.zza = zzvmVar;
        this.zzb = i2;
    }

    @Override // com.google.android.gms.internal.ads.zzwa
    public final int zza(zzkv zzkvVar, zzib zzibVar, int i2) {
        return this.zza.zzf(this.zzb, zzkvVar, zzibVar, i2);
    }

    @Override // com.google.android.gms.internal.ads.zzwa
    public final int zzb(long j2) {
        return this.zza.zzh(this.zzb, j2);
    }

    @Override // com.google.android.gms.internal.ads.zzwa
    public final void zzd() throws IOException {
        this.zza.zzI(this.zzb);
    }

    @Override // com.google.android.gms.internal.ads.zzwa
    public final boolean zze() {
        return this.zza.zzP(this.zzb);
    }
}
