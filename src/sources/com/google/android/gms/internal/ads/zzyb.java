package com.google.android.gms.internal.ads;

import android.util.Pair;
import java.util.Arrays;
import java.util.List;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
public abstract class zzyb extends zzye {
    private zzya zza;

    protected abstract Pair zzb(zzya zzyaVar, int[][][] iArr, int[] iArr2, zzuk zzukVar, zzda zzdaVar) throws zzit;

    @Override // com.google.android.gms.internal.ads.zzye
    public final zzyf zzo(zzmb[] zzmbVarArr, zzwl zzwlVar, zzuk zzukVar, zzda zzdaVar) throws zzit {
        boolean z;
        int[] iArr;
        int[] iArr2 = new int[3];
        zzdc[][] zzdcVarArr = new zzdc[3][];
        int[][][] iArr3 = new int[3][][];
        for (int i2 = 0; i2 < 3; i2++) {
            int i3 = zzwlVar.zzc;
            zzdcVarArr[i2] = new zzdc[i3];
            iArr3[i2] = new int[i3][];
        }
        int i4 = 2;
        int[] iArr4 = new int[2];
        for (int i5 = 0; i5 < 2; i5++) {
            iArr4[i5] = zzmbVarArr[i5].zze();
        }
        int i6 = 0;
        while (i6 < zzwlVar.zzc) {
            zzdc zzb = zzwlVar.zzb(i6);
            int i7 = zzb.zzd;
            int i8 = 0;
            int i9 = 2;
            int i10 = 0;
            boolean z2 = true;
            while (i8 < i4) {
                zzmb zzmbVar = zzmbVarArr[i8];
                int i11 = 0;
                int i12 = 0;
                while (true) {
                    int i13 = zzb.zzb;
                    if (i11 > 0) {
                        break;
                    }
                    i12 = Math.max(i12, zzmbVar.zzW(zzb.zzb(i11)) & 7);
                    i11++;
                }
                boolean z3 = iArr2[i8] == 0;
                if (i12 > i10) {
                    z2 = z3;
                    i9 = i8;
                    i10 = i12;
                } else if (i12 == i10 && i7 == 5 && !z2 && z3) {
                    i9 = i8;
                    i10 = i12;
                    z2 = true;
                }
                i8++;
                i4 = 2;
            }
            if (i9 == i4) {
                int i14 = zzb.zzb;
                iArr = new int[1];
            } else {
                zzmb zzmbVar2 = zzmbVarArr[i9];
                int i15 = zzb.zzb;
                int[] iArr5 = new int[1];
                int i16 = 0;
                while (true) {
                    int i17 = zzb.zzb;
                    if (i16 > 0) {
                        break;
                    }
                    iArr5[i16] = zzmbVar2.zzW(zzb.zzb(i16));
                    i16++;
                }
                iArr = iArr5;
            }
            int i18 = iArr2[i9];
            zzdcVarArr[i9][i18] = zzb;
            iArr3[i9][i18] = iArr;
            iArr2[i9] = i18 + 1;
            i6++;
            i4 = 2;
        }
        zzwl[] zzwlVarArr = new zzwl[i4];
        String[] strArr = new String[i4];
        int[] iArr6 = new int[i4];
        int i19 = 0;
        while (i19 < i4) {
            int i20 = iArr2[i19];
            zzwlVarArr[i19] = new zzwl((zzdc[]) zzfs.zzK(zzdcVarArr[i19], i20));
            iArr3[i19] = (int[][]) zzfs.zzK(iArr3[i19], i20);
            strArr[i19] = zzmbVarArr[i19].zzS();
            iArr6[i19] = zzmbVarArr[i19].zzb();
            i19++;
            i4 = 2;
        }
        zzya zzyaVar = new zzya(strArr, iArr6, zzwlVarArr, iArr4, iArr3, new zzwl((zzdc[]) zzfs.zzK(zzdcVarArr[2], iArr2[2])));
        Pair zzb2 = zzb(zzyaVar, iArr3, iArr4, zzukVar, zzdaVar);
        zzyc[] zzycVarArr = (zzyc[]) zzb2.second;
        List[] listArr = new List[zzycVarArr.length];
        for (int i21 = 0; i21 < zzycVarArr.length; i21++) {
            zzyc zzycVar = zzycVarArr[i21];
            listArr[i21] = zzycVar != null ? zzfwu.zzm(zzycVar) : zzfwu.zzl();
        }
        zzfwr zzfwrVar = new zzfwr();
        for (int i22 = 0; i22 < 2; i22++) {
            zzwl zzd = zzyaVar.zzd(i22);
            List list = listArr[i22];
            for (int i23 = 0; i23 < zzd.zzc; i23++) {
                zzdc zzb3 = zzd.zzb(i23);
                boolean z4 = zzyaVar.zza(i22, i23, false) != 0;
                int i24 = zzb3.zzb;
                int[] iArr7 = new int[1];
                boolean[] zArr = new boolean[1];
                int i25 = 0;
                while (true) {
                    int i26 = zzb3.zzb;
                    if (i25 <= 0) {
                        iArr7[i25] = zzyaVar.zzb(i22, i23, i25) & 7;
                        int i27 = 0;
                        while (true) {
                            if (i27 >= list.size()) {
                                z = false;
                                break;
                            }
                            zzyc zzycVar2 = (zzyc) list.get(i27);
                            if (zzycVar2.zze().equals(zzb3) && zzycVar2.zzb(i25) != -1) {
                                z = true;
                                break;
                            }
                            i27++;
                        }
                        zArr[i25] = z;
                        i25++;
                    }
                }
                zzfwrVar.zzf(new zzdm(zzb3, z4, iArr7, zArr));
            }
        }
        zzwl zze = zzyaVar.zze();
        for (int i28 = 0; i28 < zze.zzc; i28++) {
            zzdc zzb4 = zze.zzb(i28);
            int i29 = zzb4.zzb;
            int[] iArr8 = new int[1];
            Arrays.fill(iArr8, 0);
            int i30 = zzb4.zzb;
            zzfwrVar.zzf(new zzdm(zzb4, false, iArr8, new boolean[1]));
        }
        return new zzyf((zzmc[]) zzb2.first, (zzxy[]) zzb2.second, new zzdn(zzfwrVar.zzi()), zzyaVar);
    }

    @Override // com.google.android.gms.internal.ads.zzye
    public final void zzp(Object obj) {
        this.zza = (zzya) obj;
    }
}
