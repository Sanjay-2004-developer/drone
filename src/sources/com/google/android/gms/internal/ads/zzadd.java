package com.google.android.gms.internal.ads;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
public class zzadd implements zzade {
    private final long zza;
    private final zzadc zzb;

    public zzadd(long j2, long j3) {
        this.zza = j2;
        zzadf zzadfVar = j3 == 0 ? zzadf.zza : new zzadf(0L, j3);
        this.zzb = new zzadc(zzadfVar, zzadfVar);
    }

    @Override // com.google.android.gms.internal.ads.zzade
    public final long zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzade
    public final zzadc zzg(long j2) {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzade
    public final boolean zzh() {
        return false;
    }
}
