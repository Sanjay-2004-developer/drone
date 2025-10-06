package com.google.android.gms.internal.ads;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
abstract class zzxs {
    public final int zza;
    public final zzdc zzb;
    public final int zzc;
    public final zzam zzd;

    public zzxs(int i2, zzdc zzdcVar, int i3) {
        this.zza = i2;
        this.zzb = zzdcVar;
        this.zzc = i3;
        this.zzd = zzdcVar.zzb(i3);
    }

    public abstract int zzb();

    public abstract boolean zzc(zzxs zzxsVar);
}
