package com.google.android.gms.internal.ads;

import java.math.BigInteger;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
final class zzaiu implements zzade {
    final /* synthetic */ zzaiv zza;

    /* synthetic */ zzaiu(zzaiv zzaivVar, zzait zzaitVar) {
        this.zza = zzaivVar;
    }

    @Override // com.google.android.gms.internal.ads.zzade
    public final long zza() {
        zzajh zzajhVar;
        long j2;
        zzaiv zzaivVar = this.zza;
        zzajhVar = zzaivVar.zzd;
        j2 = zzaivVar.zzf;
        return zzajhVar.zzf(j2);
    }

    @Override // com.google.android.gms.internal.ads.zzade
    public final zzadc zzg(long j2) {
        zzajh zzajhVar;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        long j8;
        zzaiv zzaivVar = this.zza;
        zzajhVar = zzaivVar.zzd;
        long zzg = zzajhVar.zzg(j2);
        j3 = zzaivVar.zzb;
        BigInteger valueOf = BigInteger.valueOf(zzg);
        zzaiv zzaivVar2 = this.zza;
        j4 = zzaivVar2.zzc;
        j5 = zzaivVar2.zzb;
        BigInteger multiply = valueOf.multiply(BigInteger.valueOf(j4 - j5));
        j6 = this.zza.zzf;
        long longValue = j3 + multiply.divide(BigInteger.valueOf(j6)).longValue();
        zzaiv zzaivVar3 = this.zza;
        j7 = zzaivVar3.zzb;
        j8 = zzaivVar3.zzc;
        zzadf zzadfVar = new zzadf(j2, Math.max(j7, Math.min(longValue - 30000, j8 - 1)));
        return new zzadc(zzadfVar, zzadfVar);
    }

    @Override // com.google.android.gms.internal.ads.zzade
    public final boolean zzh() {
        return true;
    }
}
