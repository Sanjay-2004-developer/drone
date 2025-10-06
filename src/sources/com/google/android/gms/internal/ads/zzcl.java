package com.google.android.gms.internal.ads;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
public final class zzcl {
    private final zzaf zza = new zzaf();

    public final zzcl zza(int i2) {
        this.zza.zza(i2);
        return this;
    }

    public final zzcl zzb(zzcn zzcnVar) {
        zzah zzahVar;
        zzahVar = zzcnVar.zzd;
        for (int i2 = 0; i2 < zzahVar.zzb(); i2++) {
            this.zza.zza(zzahVar.zza(i2));
        }
        return this;
    }

    public final zzcl zzc(int... iArr) {
        for (int i2 = 0; i2 < 20; i2++) {
            this.zza.zza(iArr[i2]);
        }
        return this;
    }

    public final zzcl zzd(int i2, boolean z) {
        if (z) {
            this.zza.zza(i2);
        }
        return this;
    }

    public final zzcn zze() {
        return new zzcn(this.zza.zzb(), null);
    }
}
