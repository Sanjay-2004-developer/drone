package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.List;
import javax.annotation.CheckForNull;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
abstract class zzgal extends zzgaa {

    @CheckForNull
    private List zza;

    zzgal(zzfwp zzfwpVar, boolean z) {
        super(zzfwpVar, z, true);
        List emptyList = zzfwpVar.isEmpty() ? Collections.emptyList() : zzfxi.zza(zzfwpVar.size());
        for (int i2 = 0; i2 < zzfwpVar.size(); i2++) {
            emptyList.add(null);
        }
        this.zza = emptyList;
    }

    abstract Object zzG(List list);

    @Override // com.google.android.gms.internal.ads.zzgaa
    final void zzf(int i2, Object obj) {
        List list = this.zza;
        if (list != null) {
            list.set(i2, new zzgak(obj));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgaa
    final void zzu() {
        List list = this.zza;
        if (list != null) {
            zzc(zzG(list));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgaa
    final void zzy(int i2) {
        super.zzy(i2);
        this.zza = null;
    }
}
