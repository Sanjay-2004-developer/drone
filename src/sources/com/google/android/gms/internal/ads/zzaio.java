package com.google.android.gms.internal.ads;

import java.io.IOException;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
final class zzaio {
    private static final int[] zza = {1769172845, 1769172786, 1769172787, 1769172788, 1769172789, 1769172790, 1769172793, 1635148593, 1752589105, 1751479857, 1635135537, 1836069937, 1836069938, 862401121, 862401122, 862417462, 862417718, 862414134, 862414646, 1295275552, 1295270176, 1714714144, 1801741417, 1295275600, 1903435808, 1297305174, 1684175153, 1769172332, 1885955686};

    public static boolean zza(zzacf zzacfVar) throws IOException {
        return zzc(zzacfVar, true, false);
    }

    public static boolean zzb(zzacf zzacfVar, boolean z) throws IOException {
        return zzc(zzacfVar, false, false);
    }

    private static boolean zzc(zzacf zzacfVar, boolean z, boolean z2) throws IOException {
        boolean z3;
        long j2;
        int i2;
        boolean z4;
        long zzd = zzacfVar.zzd();
        long j3 = 4096;
        long j4 = -1;
        if (zzd != -1 && zzd <= 4096) {
            j3 = zzd;
        }
        zzfj zzfjVar = new zzfj(64);
        int i3 = (int) j3;
        int i4 = 0;
        boolean z5 = false;
        while (i4 < i3) {
            zzfjVar.zzD(8);
            if (!zzacfVar.zzm(zzfjVar.zzI(), 0, 8, true)) {
                break;
            }
            long zzt = zzfjVar.zzt();
            int zzf = zzfjVar.zzf();
            if (zzt == 1) {
                zzacfVar.zzh(zzfjVar.zzI(), 8, 8);
                i2 = 16;
                zzfjVar.zzF(16);
                j2 = zzfjVar.zzs();
            } else {
                if (zzt == 0) {
                    long zzd2 = zzacfVar.zzd();
                    if (zzd2 != j4) {
                        zzt = (zzd2 - zzacfVar.zze()) + 8;
                    }
                }
                j2 = zzt;
                i2 = 8;
            }
            long j5 = i2;
            if (j2 < j5) {
                return false;
            }
            i4 += i2;
            if (zzf == 1836019574) {
                i3 += (int) j2;
                if (zzd != -1 && i3 > zzd) {
                    i3 = (int) zzd;
                }
            } else {
                if (zzf == 1836019558 || zzf == 1836475768) {
                    z3 = true;
                    break;
                }
                z5 |= !(zzf != 1835295092);
                long j6 = zzd;
                if ((i4 + j2) - j5 >= i3) {
                    break;
                }
                int i5 = (int) (j2 - j5);
                i4 += i5;
                if (zzf == 1718909296) {
                    if (i5 < 8) {
                        return false;
                    }
                    zzfjVar.zzD(i5);
                    zzacfVar.zzh(zzfjVar.zzI(), 0, i5);
                    int i6 = i5 >> 2;
                    for (int i7 = 0; i7 < i6; i7++) {
                        if (i7 != 1) {
                            int zzf2 = zzfjVar.zzf();
                            if ((zzf2 >>> 8) != 3368816) {
                                if (zzf2 == 1751476579) {
                                    zzf2 = 1751476579;
                                }
                                int[] iArr = zza;
                                for (int i8 = 0; i8 < 29; i8++) {
                                    if (iArr[i8] != zzf2) {
                                    }
                                }
                            }
                            z4 = true;
                            break;
                        }
                        zzfjVar.zzH(4);
                    }
                    z4 = z5;
                    if (!z4) {
                        return false;
                    }
                    z5 = z4;
                } else if (i5 != 0) {
                    zzacfVar.zzg(i5);
                }
                zzd = j6;
            }
            j4 = -1;
        }
        z3 = false;
        return z5 && z == z3;
    }
}
