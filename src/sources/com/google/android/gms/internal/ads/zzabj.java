package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.List;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
public final class zzabj {
    public final List zza;
    public final int zzb;
    public final int zzc;
    public final int zzd;
    public final int zze;
    public final int zzf;
    public final int zzg;
    public final int zzh;
    public final int zzi;
    public final float zzj;
    public final String zzk;

    private zzabj(List list, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, float f2, String str) {
        this.zza = list;
        this.zzb = i2;
        this.zzc = i3;
        this.zzd = i4;
        this.zze = i5;
        this.zzf = i6;
        this.zzg = i7;
        this.zzh = i8;
        this.zzi = i9;
        this.zzj = f2;
        this.zzk = str;
    }

    public static zzabj zza(zzfj zzfjVar) throws zzcf {
        String str;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        float f2;
        try {
            zzfjVar.zzH(4);
            int zzl = (zzfjVar.zzl() & 3) + 1;
            if (zzl == 3) {
                throw new IllegalStateException();
            }
            ArrayList arrayList = new ArrayList();
            int zzl2 = zzfjVar.zzl() & 31;
            for (int i9 = 0; i9 < zzl2; i9++) {
                arrayList.add(zzb(zzfjVar));
            }
            int zzl3 = zzfjVar.zzl();
            for (int i10 = 0; i10 < zzl3; i10++) {
                arrayList.add(zzb(zzfjVar));
            }
            if (zzl2 > 0) {
                zzgf zze = zzgg.zze((byte[]) arrayList.get(0), zzl + 1, ((byte[]) arrayList.get(0)).length);
                int i11 = zze.zze;
                int i12 = zze.zzf;
                int i13 = zze.zzh + 8;
                int i14 = zze.zzi + 8;
                int i15 = zze.zzj;
                int i16 = zze.zzk;
                int i17 = zze.zzl;
                float f3 = zze.zzg;
                str = zzeh.zza(zze.zza, zze.zzb, zze.zzc);
                i7 = i16;
                i8 = i17;
                f2 = f3;
                i4 = i13;
                i5 = i14;
                i6 = i15;
                i2 = i11;
                i3 = i12;
            } else {
                str = null;
                i2 = -1;
                i3 = -1;
                i4 = -1;
                i5 = -1;
                i6 = -1;
                i7 = -1;
                i8 = -1;
                f2 = 1.0f;
            }
            return new zzabj(arrayList, zzl, i2, i3, i4, i5, i6, i7, i8, f2, str);
        } catch (ArrayIndexOutOfBoundsException e2) {
            throw zzcf.zza("Error parsing AVC config", e2);
        }
    }

    private static byte[] zzb(zzfj zzfjVar) {
        int zzp = zzfjVar.zzp();
        int zzc = zzfjVar.zzc();
        zzfjVar.zzH(zzp);
        return zzeh.zzc(zzfjVar.zzI(), zzc, zzp);
    }
}
