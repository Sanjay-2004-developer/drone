package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
public final class zzzf {
    private static final Comparator zza = new Comparator() { // from class: com.google.android.gms.internal.ads.zzzb
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return ((zzze) obj).zza - ((zzze) obj2).zza;
        }
    };
    private static final Comparator zzb = new Comparator() { // from class: com.google.android.gms.internal.ads.zzzc
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return Float.compare(((zzze) obj).zzc, ((zzze) obj2).zzc);
        }
    };
    private int zzf;
    private int zzg;
    private int zzh;
    private final zzze[] zzd = new zzze[5];
    private final ArrayList zzc = new ArrayList();
    private int zze = -1;

    public zzzf(int i2) {
    }

    public final float zza(float f2) {
        if (this.zze != 0) {
            Collections.sort(this.zzc, zzb);
            this.zze = 0;
        }
        float f3 = this.zzg;
        int i2 = 0;
        for (int i3 = 0; i3 < this.zzc.size(); i3++) {
            float f4 = 0.5f * f3;
            zzze zzzeVar = (zzze) this.zzc.get(i3);
            i2 += zzzeVar.zzb;
            if (i2 >= f4) {
                return zzzeVar.zzc;
            }
        }
        if (this.zzc.isEmpty()) {
            return Float.NaN;
        }
        return ((zzze) this.zzc.get(r6.size() - 1)).zzc;
    }

    public final void zzb(int i2, float f2) {
        zzze zzzeVar;
        if (this.zze != 1) {
            Collections.sort(this.zzc, zza);
            this.zze = 1;
        }
        int i3 = this.zzh;
        if (i3 > 0) {
            zzze[] zzzeVarArr = this.zzd;
            int i4 = i3 - 1;
            this.zzh = i4;
            zzzeVar = zzzeVarArr[i4];
        } else {
            zzzeVar = new zzze(null);
        }
        int i5 = this.zzf;
        this.zzf = i5 + 1;
        zzzeVar.zza = i5;
        zzzeVar.zzb = i2;
        zzzeVar.zzc = f2;
        this.zzc.add(zzzeVar);
        this.zzg += i2;
        while (true) {
            int i6 = this.zzg;
            if (i6 <= 2000) {
                return;
            }
            int i7 = i6 - 2000;
            zzze zzzeVar2 = (zzze) this.zzc.get(0);
            int i8 = zzzeVar2.zzb;
            if (i8 <= i7) {
                this.zzg -= i8;
                this.zzc.remove(0);
                int i9 = this.zzh;
                if (i9 < 5) {
                    zzze[] zzzeVarArr2 = this.zzd;
                    this.zzh = i9 + 1;
                    zzzeVarArr2[i9] = zzzeVar2;
                }
            } else {
                zzzeVar2.zzb = i8 - i7;
                this.zzg -= i7;
            }
        }
    }

    public final void zzc() {
        this.zzc.clear();
        this.zze = -1;
        this.zzf = 0;
        this.zzg = 0;
    }
}
