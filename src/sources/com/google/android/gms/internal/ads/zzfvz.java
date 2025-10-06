package com.google.android.gms.internal.ads;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
abstract class zzfvz implements Iterator {
    int zzb;
    int zzc;
    int zzd;
    final /* synthetic */ zzfwd zze;

    /* synthetic */ zzfvz(zzfwd zzfwdVar, zzfvy zzfvyVar) {
        int i2;
        this.zze = zzfwdVar;
        i2 = zzfwdVar.zzf;
        this.zzb = i2;
        this.zzc = zzfwdVar.zze();
        this.zzd = -1;
    }

    private final void zzb() {
        int i2;
        i2 = this.zze.zzf;
        if (i2 != this.zzb) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zzc >= 0;
    }

    @Override // java.util.Iterator
    public final Object next() {
        zzb();
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i2 = this.zzc;
        this.zzd = i2;
        Object zza = zza(i2);
        this.zzc = this.zze.zzf(this.zzc);
        return zza;
    }

    @Override // java.util.Iterator
    public final void remove() {
        zzb();
        zzfty.zzj(this.zzd >= 0, "no calls to next() since the last call to remove()");
        this.zzb += 32;
        zzfwd zzfwdVar = this.zze;
        int i2 = this.zzd;
        Object[] objArr = zzfwdVar.zzb;
        objArr.getClass();
        zzfwdVar.remove(objArr[i2]);
        this.zzc--;
        this.zzd = -1;
    }

    abstract Object zza(int i2);
}
