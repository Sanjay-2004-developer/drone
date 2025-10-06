package com.google.android.gms.internal.ads;

import java.util.Map;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
final class zzfwb extends zzfvo {
    final /* synthetic */ zzfwd zza;
    private final Object zzb;
    private int zzc;

    zzfwb(zzfwd zzfwdVar, int i2) {
        this.zza = zzfwdVar;
        Object[] objArr = zzfwdVar.zzb;
        objArr.getClass();
        this.zzb = objArr[i2];
        this.zzc = i2;
    }

    private final void zza() {
        int zzq;
        int i2 = this.zzc;
        if (i2 != -1 && i2 < this.zza.size()) {
            Object obj = this.zzb;
            zzfwd zzfwdVar = this.zza;
            int i3 = this.zzc;
            Object[] objArr = zzfwdVar.zzb;
            objArr.getClass();
            if (zzftt.zza(obj, objArr[i3])) {
                return;
            }
        }
        zzq = this.zza.zzq(this.zzb);
        this.zzc = zzq;
    }

    @Override // com.google.android.gms.internal.ads.zzfvo, java.util.Map.Entry
    public final Object getKey() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzfvo, java.util.Map.Entry
    public final Object getValue() {
        Map zzj = this.zza.zzj();
        if (zzj != null) {
            return zzj.get(this.zzb);
        }
        zza();
        int i2 = this.zzc;
        if (i2 == -1) {
            return null;
        }
        Object[] objArr = this.zza.zzc;
        objArr.getClass();
        return objArr[i2];
    }

    @Override // com.google.android.gms.internal.ads.zzfvo, java.util.Map.Entry
    public final Object setValue(Object obj) {
        Map zzj = this.zza.zzj();
        if (zzj != null) {
            return zzj.put(this.zzb, obj);
        }
        zza();
        int i2 = this.zzc;
        if (i2 == -1) {
            this.zza.put(this.zzb, obj);
            return null;
        }
        Object[] objArr = this.zza.zzc;
        objArr.getClass();
        Object obj2 = objArr[i2];
        objArr.getClass();
        objArr[i2] = obj;
        return obj2;
    }
}
