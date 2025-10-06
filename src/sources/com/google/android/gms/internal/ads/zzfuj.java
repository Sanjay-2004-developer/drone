package com.google.android.gms.internal.ads;

import javax.annotation.CheckForNull;

/* compiled from: com.google.android.gms:play-services-ads-lite@@22.6.0 */
/* loaded from: classes2.dex */
abstract class zzfuj extends zzfte {
    final CharSequence zzb;
    final zzftk zzc;
    int zzd = 0;
    int zze;

    protected zzfuj(zzful zzfulVar, CharSequence charSequence) {
        zzftk zzftkVar;
        zzftkVar = zzfulVar.zza;
        this.zzc = zzftkVar;
        this.zze = Integer.MAX_VALUE;
        this.zzb = charSequence;
    }

    @Override // com.google.android.gms.internal.ads.zzfte
    @CheckForNull
    protected final /* bridge */ /* synthetic */ Object zza() {
        int zzc;
        int i2 = this.zzd;
        while (true) {
            int i3 = this.zzd;
            if (i3 == -1) {
                zzb();
                return null;
            }
            int zzd = zzd(i3);
            if (zzd == -1) {
                zzd = this.zzb.length();
                this.zzd = -1;
                zzc = -1;
            } else {
                zzc = zzc(zzd);
                this.zzd = zzc;
            }
            if (zzc != i2) {
                if (i2 < zzd) {
                    this.zzb.charAt(i2);
                }
                if (i2 < zzd) {
                    this.zzb.charAt(zzd - 1);
                }
                int i4 = this.zze;
                if (i4 == 1) {
                    zzd = this.zzb.length();
                    this.zzd = -1;
                    if (zzd > i2) {
                        this.zzb.charAt(zzd - 1);
                    }
                } else {
                    this.zze = i4 - 1;
                }
                return this.zzb.subSequence(i2, zzd).toString();
            }
            int i5 = zzc + 1;
            this.zzd = i5;
            if (i5 > this.zzb.length()) {
                this.zzd = -1;
            }
        }
    }

    abstract int zzc(int i2);

    abstract int zzd(int i2);
}
