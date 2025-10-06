package com.google.android.gms.internal.ads;

import android.util.SparseBooleanArray;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
public final class zzah {
    private final SparseBooleanArray zza;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzah)) {
            return false;
        }
        zzah zzahVar = (zzah) obj;
        if (zzfs.zza >= 24) {
            return this.zza.equals(zzahVar.zza);
        }
        if (this.zza.size() != zzahVar.zza.size()) {
            return false;
        }
        for (int i2 = 0; i2 < this.zza.size(); i2++) {
            if (zza(i2) != zzahVar.zza(i2)) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        if (zzfs.zza >= 24) {
            return this.zza.hashCode();
        }
        int size = this.zza.size();
        for (int i2 = 0; i2 < this.zza.size(); i2++) {
            size = (size * 31) + zza(i2);
        }
        return size;
    }

    public final int zza(int i2) {
        zzef.zza(i2, 0, this.zza.size());
        return this.zza.keyAt(i2);
    }

    public final int zzb() {
        return this.zza.size();
    }

    public final boolean zzc(int i2) {
        return this.zza.get(i2);
    }
}
