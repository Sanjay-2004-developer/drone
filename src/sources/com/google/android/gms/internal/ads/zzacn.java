package com.google.android.gms.internal.ads;

import java.io.IOException;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
public final class zzacn {
    public static int zza(zzfj zzfjVar, int i2) {
        switch (i2) {
            case 1:
                return 192;
            case 2:
            case 3:
            case 4:
            case 5:
                return 576 << (i2 - 2);
            case 6:
                return zzfjVar.zzl() + 1;
            case 7:
                return zzfjVar.zzp() + 1;
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                return 256 << (i2 - 8);
            default:
                return -1;
        }
    }

    public static long zzb(zzacf zzacfVar, zzacr zzacrVar) throws IOException {
        zzacfVar.zzj();
        zzabu zzabuVar = (zzabu) zzacfVar;
        zzabuVar.zzl(1, false);
        byte[] bArr = new byte[1];
        zzabuVar.zzm(bArr, 0, 1, false);
        int i2 = bArr[0] & 1;
        boolean z = 1 == i2;
        zzabuVar.zzl(2, false);
        int i3 = 1 != i2 ? 6 : 7;
        zzfj zzfjVar = new zzfj(i3);
        zzfjVar.zzF(zzaci.zza(zzacfVar, zzfjVar.zzI(), 0, i3));
        zzacfVar.zzj();
        zzacm zzacmVar = new zzacm();
        if (zzd(zzfjVar, zzacrVar, z, zzacmVar)) {
            return zzacmVar.zza;
        }
        throw zzcf.zza(null, null);
    }

    public static boolean zzc(zzfj zzfjVar, zzacr zzacrVar, int i2, zzacm zzacmVar) {
        int zza;
        int zzc = zzfjVar.zzc();
        long zzt = zzfjVar.zzt();
        long j2 = zzt >>> 16;
        if (j2 != i2) {
            return false;
        }
        boolean z = (j2 & 1) == 1;
        long j3 = zzt >> 12;
        long j4 = zzt >> 8;
        long j5 = zzt >> 4;
        long j6 = zzt >> 1;
        long j7 = zzt & 1;
        int i3 = (int) (j5 & 15);
        if (i3 <= 7) {
            if (i3 != zzacrVar.zzg - 1) {
                return false;
            }
        } else if (i3 > 10 || zzacrVar.zzg != 2) {
            return false;
        }
        int i4 = (int) (j6 & 7);
        if (!(i4 == 0 || i4 == zzacrVar.zzi) || j7 == 1 || !zzd(zzfjVar, zzacrVar, z, zzacmVar) || (zza = zza(zzfjVar, (int) (j3 & 15))) == -1 || zza > zzacrVar.zzb) {
            return false;
        }
        int i5 = zzacrVar.zze;
        int i6 = (int) (j4 & 15);
        if (i6 != 0) {
            if (i6 <= 11) {
                if (i6 != zzacrVar.zzf) {
                    return false;
                }
            } else if (i6 == 12) {
                if (zzfjVar.zzl() * 1000 != i5) {
                    return false;
                }
            } else {
                if (i6 > 14) {
                    return false;
                }
                int zzp = zzfjVar.zzp();
                if (i6 == 14) {
                    zzp *= 10;
                }
                if (zzp != i5) {
                    return false;
                }
            }
        }
        return zzfjVar.zzl() == zzfs.zze(zzfjVar.zzI(), zzc, zzfjVar.zzc() + (-1), 0);
    }

    private static boolean zzd(zzfj zzfjVar, zzacr zzacrVar, boolean z, zzacm zzacmVar) {
        try {
            long zzv = zzfjVar.zzv();
            if (!z) {
                zzv *= zzacrVar.zzb;
            }
            zzacmVar.zza = zzv;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }
}
