package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
public final class zzla {
    public final long zza;
    public final float zzb;
    public final long zzc;

    /* synthetic */ zzla(zzky zzkyVar, zzkz zzkzVar) {
        long j2;
        float f2;
        long j3;
        j2 = zzkyVar.zza;
        this.zza = j2;
        f2 = zzkyVar.zzb;
        this.zzb = f2;
        j3 = zzkyVar.zzc;
        this.zzc = j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzla)) {
            return false;
        }
        zzla zzlaVar = (zzla) obj;
        return this.zza == zzlaVar.zza && this.zzb == zzlaVar.zzb && this.zzc == zzlaVar.zzc;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.zza), Float.valueOf(this.zzb), Long.valueOf(this.zzc)});
    }

    public final zzky zza() {
        return new zzky(this, null);
    }
}
