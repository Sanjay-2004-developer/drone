package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
public final class zzws extends zzwu {
    private final zzym zzd;
    private final zzfwu zze;
    private final zzeg zzf;

    protected zzws(zzdc zzdcVar, int[] iArr, int i2, zzym zzymVar, long j2, long j3, long j4, int i3, int i4, float f2, float f3, List list, zzeg zzegVar) {
        super(zzdcVar, iArr, 0);
        this.zzd = zzymVar;
        this.zze = zzfwu.zzj(list);
        this.zzf = zzegVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* bridge */ /* synthetic */ zzfwu zzf(zzxx[] zzxxVarArr) {
        int i2;
        int i3;
        ArrayList arrayList = new ArrayList();
        char c2 = 0;
        int i4 = 0;
        while (true) {
            i2 = 2;
            i3 = 1;
            if (i4 >= 2) {
                break;
            }
            zzxx zzxxVar = zzxxVarArr[i4];
            if (zzxxVar == null || zzxxVar.zzb.length <= 1) {
                arrayList.add(null);
            } else {
                zzfwr zzfwrVar = new zzfwr();
                zzfwrVar.zzf(new zzwq(0L, 0L));
                arrayList.add(zzfwrVar);
            }
            i4++;
        }
        long[][] jArr = new long[2][];
        for (int i5 = 0; i5 < 2; i5++) {
            zzxx zzxxVar2 = zzxxVarArr[i5];
            if (zzxxVar2 == null) {
                jArr[i5] = new long[0];
            } else {
                jArr[i5] = new long[zzxxVar2.zzb.length];
                int i6 = 0;
                while (true) {
                    int[] iArr = zzxxVar2.zzb;
                    if (i6 >= iArr.length) {
                        break;
                    }
                    long j2 = zzxxVar2.zza.zzb(iArr[i6]).zzi;
                    long[] jArr2 = jArr[i5];
                    if (j2 == -1) {
                        j2 = 0;
                    }
                    jArr2[i6] = j2;
                    i6++;
                }
                Arrays.sort(jArr[i5]);
            }
        }
        int[] iArr2 = new int[2];
        long[] jArr3 = new long[2];
        for (int i7 = 0; i7 < 2; i7++) {
            long[] jArr4 = jArr[i7];
            jArr3[i7] = jArr4.length == 0 ? 0L : jArr4[0];
        }
        zzg(arrayList, jArr3);
        zzfxf zza = zzfxy.zzc(zzfyd.zzc()).zzb(2).zza();
        int i8 = 0;
        while (i8 < i2) {
            int length = jArr[i8].length;
            if (length > i3) {
                double[] dArr = new double[length];
                int i9 = 0;
                while (true) {
                    long[] jArr5 = jArr[i8];
                    double d2 = 0.0d;
                    if (i9 >= jArr5.length) {
                        break;
                    }
                    long j3 = jArr5[i9];
                    if (j3 != -1) {
                        d2 = Math.log(j3);
                    }
                    dArr[i9] = d2;
                    i9++;
                }
                int i10 = length - 1;
                double d3 = dArr[i10] - dArr[c2];
                int i11 = 0;
                while (i11 < i10) {
                    double d4 = dArr[i11];
                    i11++;
                    zza.zzq(Double.valueOf(d3 == 0.0d ? 1.0d : (((d4 + dArr[i11]) * 0.5d) - dArr[c2]) / d3), Integer.valueOf(i8));
                    c2 = 0;
                }
            }
            i8++;
            c2 = 0;
            i2 = 2;
            i3 = 1;
        }
        zzfwu zzj = zzfwu.zzj(zza.zzr());
        for (int i12 = 0; i12 < zzj.size(); i12++) {
            int intValue = ((Integer) zzj.get(i12)).intValue();
            int i13 = iArr2[intValue] + 1;
            iArr2[intValue] = i13;
            jArr3[intValue] = jArr[intValue][i13];
            zzg(arrayList, jArr3);
        }
        for (int i14 = 0; i14 < 2; i14++) {
            if (arrayList.get(i14) != null) {
                long j4 = jArr3[i14];
                jArr3[i14] = j4 + j4;
            }
        }
        zzg(arrayList, jArr3);
        zzfwr zzfwrVar2 = new zzfwr();
        for (int i15 = 0; i15 < arrayList.size(); i15++) {
            zzfwr zzfwrVar3 = (zzfwr) arrayList.get(i15);
            zzfwrVar2.zzf(zzfwrVar3 == null ? zzfwu.zzl() : zzfwrVar3.zzi());
        }
        return zzfwrVar2.zzi();
    }

    private static void zzg(List list, long[] jArr) {
        long j2 = 0;
        for (int i2 = 0; i2 < 2; i2++) {
            j2 += jArr[i2];
        }
        for (int i3 = 0; i3 < list.size(); i3++) {
            zzfwr zzfwrVar = (zzfwr) list.get(i3);
            if (zzfwrVar != null) {
                zzfwrVar.zzf(new zzwq(j2, jArr[i3]));
            }
        }
    }
}
