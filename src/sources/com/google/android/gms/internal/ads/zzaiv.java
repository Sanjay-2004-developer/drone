package com.google.android.gms.internal.ads;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
final class zzaiv implements zzajc {
    private final zzajb zza;
    private final long zzb;
    private final long zzc;
    private final zzajh zzd;
    private int zze;
    private long zzf;
    private long zzg;
    private long zzh;
    private long zzi;
    private long zzj;
    private long zzk;
    private long zzl;

    public zzaiv(zzajh zzajhVar, long j2, long j3, long j4, long j5, boolean z) {
        zzef.zzd(j2 >= 0 && j3 > j2);
        this.zzd = zzajhVar;
        this.zzb = j2;
        this.zzc = j3;
        if (j4 == j3 - j2 || z) {
            this.zzf = j5;
            this.zze = 4;
        } else {
            this.zze = 0;
        }
        this.zza = new zzajb();
    }

    @Override // com.google.android.gms.internal.ads.zzajc
    public final /* bridge */ /* synthetic */ zzade zze() {
        zzait zzaitVar = null;
        if (this.zzf != 0) {
            return new zzaiu(this, zzaitVar);
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzajc
    public final void zzg(long j2) {
        this.zzh = Math.max(0L, Math.min(j2, this.zzf - 1));
        this.zze = 2;
        this.zzi = this.zzb;
        this.zzj = this.zzc;
        this.zzk = 0L;
        this.zzl = this.zzf;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00a8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00a9  */
    @Override // com.google.android.gms.internal.ads.zzajc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long zzd(com.google.android.gms.internal.ads.zzacf r22) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 352
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzaiv.zzd(com.google.android.gms.internal.ads.zzacf):long");
    }
}
