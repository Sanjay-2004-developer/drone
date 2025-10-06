package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.List;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
public final class zzacv {
    public final List zza;
    public final int zzb;
    public final int zzc;
    public final int zzd;
    public final int zze;
    public final int zzf;
    public final int zzg;
    public final float zzh;
    public final String zzi;

    private zzacv(List list, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, float f2, String str) {
        this.zza = list;
        this.zzb = i2;
        this.zzc = i5;
        this.zzd = i6;
        this.zze = i7;
        this.zzf = i8;
        this.zzg = i9;
        this.zzh = f2;
        this.zzi = str;
    }

    public static zzacv zza(zzfj zzfjVar) throws zzcf {
        int i2;
        int i3;
        int i4;
        try {
            zzfjVar.zzH(21);
            int zzl = zzfjVar.zzl() & 3;
            int zzl2 = zzfjVar.zzl();
            int zzc = zzfjVar.zzc();
            int i5 = 0;
            int i6 = 0;
            for (int i7 = 0; i7 < zzl2; i7++) {
                zzfjVar.zzH(1);
                int zzp = zzfjVar.zzp();
                for (int i8 = 0; i8 < zzp; i8++) {
                    int zzp2 = zzfjVar.zzp();
                    i6 += zzp2 + 4;
                    zzfjVar.zzH(zzp2);
                }
            }
            zzfjVar.zzG(zzc);
            byte[] bArr = new byte[i6];
            String str = null;
            int i9 = 0;
            int i10 = 0;
            int i11 = -1;
            int i12 = -1;
            int i13 = -1;
            int i14 = -1;
            int i15 = -1;
            int i16 = -1;
            int i17 = -1;
            float f2 = 1.0f;
            while (i9 < zzl2) {
                int zzl3 = zzfjVar.zzl() & 63;
                int zzp3 = zzfjVar.zzp();
                int i18 = 0;
                while (i18 < zzp3) {
                    int zzp4 = zzfjVar.zzp();
                    int i19 = zzl2;
                    System.arraycopy(zzgg.zza, i5, bArr, i10, 4);
                    int i20 = i10 + 4;
                    System.arraycopy(zzfjVar.zzI(), zzfjVar.zzc(), bArr, i20, zzp4);
                    int i21 = i20 + zzp4;
                    if (zzl3 == 33 && i18 == 0) {
                        zzgd zzc2 = zzgg.zzc(bArr, i20 + 2, i21);
                        i11 = zzc2.zzi;
                        i12 = zzc2.zzj;
                        i13 = zzc2.zze + 8;
                        i14 = zzc2.zzf + 8;
                        int i22 = zzc2.zzl;
                        int i23 = zzc2.zzm;
                        int i24 = zzc2.zzn;
                        i2 = i21;
                        float f3 = zzc2.zzk;
                        i3 = zzl3;
                        i4 = zzp3;
                        str = zzeh.zzb(zzc2.zza, zzc2.zzb, zzc2.zzc, zzc2.zzd, zzc2.zzg, zzc2.zzh);
                        f2 = f3;
                        i15 = i22;
                        i17 = i24;
                        i16 = i23;
                        i18 = 0;
                    } else {
                        i2 = i21;
                        i3 = zzl3;
                        i4 = zzp3;
                    }
                    zzfjVar.zzH(zzp4);
                    i18++;
                    zzl2 = i19;
                    i10 = i2;
                    zzl3 = i3;
                    zzp3 = i4;
                    i5 = 0;
                }
                i9++;
                i5 = 0;
            }
            return new zzacv(i6 == 0 ? Collections.emptyList() : Collections.singletonList(bArr), zzl + 1, i11, i12, i13, i14, i15, i16, i17, f2, str);
        } catch (ArrayIndexOutOfBoundsException e2) {
            throw zzcf.zza("Error parsing HEVC config", e2);
        }
    }
}
