package com.google.android.gms.internal.ads;

/* compiled from: com.google.android.gms:play-services-ads-lite@@22.6.0 */
/* loaded from: classes2.dex */
final class zzfue extends zzfuj {
    final /* synthetic */ zzfuf zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzfue(zzfuf zzfufVar, zzful zzfulVar, CharSequence charSequence) {
        super(zzfulVar, charSequence);
        this.zza = zzfufVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfuj
    final int zzc(int i2) {
        return i2 + 1;
    }

    @Override // com.google.android.gms.internal.ads.zzfuj
    final int zzd(int i2) {
        CharSequence charSequence = this.zzb;
        int length = charSequence.length();
        zzfty.zzb(i2, length, "index");
        while (i2 < length) {
            zzfuf zzfufVar = this.zza;
            if (zzfufVar.zza.zzb(charSequence.charAt(i2))) {
                return i2;
            }
            i2++;
        }
        return -1;
    }
}
