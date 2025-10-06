package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
final class zzahq extends zzahs {
    public final long zza;
    public final List zzb;
    public final List zzc;

    public zzahq(int i2, long j2) {
        super(i2);
        this.zza = j2;
        this.zzb = new ArrayList();
        this.zzc = new ArrayList();
    }

    @Override // com.google.android.gms.internal.ads.zzahs
    public final String toString() {
        List list = this.zzb;
        return zzf(this.zzd) + " leaves: " + Arrays.toString(list.toArray()) + " containers: " + Arrays.toString(this.zzc.toArray());
    }

    public final zzahq zza(int i2) {
        int size = this.zzc.size();
        for (int i3 = 0; i3 < size; i3++) {
            zzahq zzahqVar = (zzahq) this.zzc.get(i3);
            if (zzahqVar.zzd == i2) {
                return zzahqVar;
            }
        }
        return null;
    }

    public final zzahr zzb(int i2) {
        int size = this.zzb.size();
        for (int i3 = 0; i3 < size; i3++) {
            zzahr zzahrVar = (zzahr) this.zzb.get(i3);
            if (zzahrVar.zzd == i2) {
                return zzahrVar;
            }
        }
        return null;
    }

    public final void zzc(zzahq zzahqVar) {
        this.zzc.add(zzahqVar);
    }

    public final void zzd(zzahr zzahrVar) {
        this.zzb.add(zzahrVar);
    }
}
