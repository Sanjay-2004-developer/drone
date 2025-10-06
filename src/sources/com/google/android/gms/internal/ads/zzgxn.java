package com.google.android.gms.internal.ads;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
final class zzgxn implements zzgxu {
    private final zzgxu[] zza;

    zzgxn(zzgxu... zzgxuVarArr) {
        this.zza = zzgxuVarArr;
    }

    @Override // com.google.android.gms.internal.ads.zzgxu
    public final zzgxt zzb(Class cls) {
        for (int i2 = 0; i2 < 2; i2++) {
            zzgxu zzgxuVar = this.zza[i2];
            if (zzgxuVar.zzc(cls)) {
                return zzgxuVar.zzb(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(String.valueOf(cls.getName())));
    }

    @Override // com.google.android.gms.internal.ads.zzgxu
    public final boolean zzc(Class cls) {
        for (int i2 = 0; i2 < 2; i2++) {
            if (this.zza[i2].zzc(cls)) {
                return true;
            }
        }
        return false;
    }
}
