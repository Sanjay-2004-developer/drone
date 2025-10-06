package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import javax.annotation.ParametersAreNonnullByDefault;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
@ParametersAreNonnullByDefault
/* loaded from: classes2.dex */
public final class zzawg {
    int zza;
    private final Object zzb = new Object();
    private final List zzc = new LinkedList();

    public final zzawf zza(boolean z) {
        synchronized (this.zzb) {
            zzawf zzawfVar = null;
            if (this.zzc.isEmpty()) {
                zzcbn.zze("Queue empty");
                return null;
            }
            int i2 = 0;
            if (this.zzc.size() < 2) {
                zzawf zzawfVar2 = (zzawf) this.zzc.get(0);
                if (z) {
                    this.zzc.remove(0);
                } else {
                    zzawfVar2.zzi();
                }
                return zzawfVar2;
            }
            int i3 = Integer.MIN_VALUE;
            int i4 = 0;
            for (zzawf zzawfVar3 : this.zzc) {
                int zzb = zzawfVar3.zzb();
                if (zzb > i3) {
                    i2 = i4;
                }
                int i5 = zzb > i3 ? zzb : i3;
                if (zzb > i3) {
                    zzawfVar = zzawfVar3;
                }
                i4++;
                i3 = i5;
            }
            this.zzc.remove(i2);
            return zzawfVar;
        }
    }

    public final void zzb(zzawf zzawfVar) {
        synchronized (this.zzb) {
            if (this.zzc.size() >= 10) {
                zzcbn.zze("Queue is full, current size = " + this.zzc.size());
                this.zzc.remove(0);
            }
            int i2 = this.zza;
            this.zza = i2 + 1;
            zzawfVar.zzj(i2);
            zzawfVar.zzn();
            this.zzc.add(zzawfVar);
        }
    }

    public final boolean zzc(zzawf zzawfVar) {
        synchronized (this.zzb) {
            Iterator it = this.zzc.iterator();
            while (it.hasNext()) {
                zzawf zzawfVar2 = (zzawf) it.next();
                if (com.google.android.gms.ads.internal.zzt.zzo().zzi().zzN()) {
                    if (!com.google.android.gms.ads.internal.zzt.zzo().zzi().zzO() && !zzawfVar.equals(zzawfVar2) && zzawfVar2.zzf().equals(zzawfVar.zzf())) {
                        it.remove();
                        return true;
                    }
                } else if (!zzawfVar.equals(zzawfVar2) && zzawfVar2.zzd().equals(zzawfVar.zzd())) {
                    it.remove();
                    return true;
                }
            }
            return false;
        }
    }

    public final boolean zzd(zzawf zzawfVar) {
        synchronized (this.zzb) {
            return this.zzc.contains(zzawfVar);
        }
    }
}
