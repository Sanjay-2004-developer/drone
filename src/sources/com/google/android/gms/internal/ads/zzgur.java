package com.google.android.gms.internal.ads;

import java.io.IOException;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
final class zzgur {
    static int zza(byte[] bArr, int i2, zzguq zzguqVar) throws zzgwy {
        int zzh = zzh(bArr, i2, zzguqVar);
        int i3 = zzguqVar.zza;
        if (i3 < 0) {
            throw zzgwy.zzf();
        }
        if (i3 > bArr.length - zzh) {
            throw zzgwy.zzj();
        }
        if (i3 == 0) {
            zzguqVar.zzc = zzgve.zzb;
            return zzh;
        }
        zzguqVar.zzc = zzgve.zzv(bArr, zzh, i3);
        return zzh + i3;
    }

    static int zzb(byte[] bArr, int i2) {
        int i3 = bArr[i2] & 255;
        int i4 = bArr[i2 + 1] & 255;
        int i5 = bArr[i2 + 2] & 255;
        return ((bArr[i2 + 3] & 255) << 24) | (i4 << 8) | i3 | (i5 << 16);
    }

    static int zzc(zzgyp zzgypVar, byte[] bArr, int i2, int i3, int i4, zzguq zzguqVar) throws IOException {
        Object zze = zzgypVar.zze();
        int zzl = zzl(zze, zzgypVar, bArr, i2, i3, i4, zzguqVar);
        zzgypVar.zzf(zze);
        zzguqVar.zzc = zze;
        return zzl;
    }

    static int zzd(zzgyp zzgypVar, byte[] bArr, int i2, int i3, zzguq zzguqVar) throws IOException {
        Object zze = zzgypVar.zze();
        int zzm = zzm(zze, zzgypVar, bArr, i2, i3, zzguqVar);
        zzgypVar.zzf(zze);
        zzguqVar.zzc = zze;
        return zzm;
    }

    static int zze(zzgyp zzgypVar, int i2, byte[] bArr, int i3, int i4, zzgwv zzgwvVar, zzguq zzguqVar) throws IOException {
        int zzd = zzd(zzgypVar, bArr, i3, i4, zzguqVar);
        zzgwvVar.add(zzguqVar.zzc);
        while (zzd < i4) {
            int zzh = zzh(bArr, zzd, zzguqVar);
            if (i2 != zzguqVar.zza) {
                break;
            }
            zzd = zzd(zzgypVar, bArr, zzh, i4, zzguqVar);
            zzgwvVar.add(zzguqVar.zzc);
        }
        return zzd;
    }

    static int zzf(byte[] bArr, int i2, zzgwv zzgwvVar, zzguq zzguqVar) throws IOException {
        zzgwn zzgwnVar = (zzgwn) zzgwvVar;
        int zzh = zzh(bArr, i2, zzguqVar);
        int i3 = zzguqVar.zza + zzh;
        while (zzh < i3) {
            zzh = zzh(bArr, zzh, zzguqVar);
            zzgwnVar.zzh(zzguqVar.zza);
        }
        if (zzh == i3) {
            return zzh;
        }
        throw zzgwy.zzj();
    }

    static int zzg(int i2, byte[] bArr, int i3, int i4, zzgzh zzgzhVar, zzguq zzguqVar) throws zzgwy {
        if ((i2 >>> 3) == 0) {
            throw zzgwy.zzc();
        }
        int i5 = i2 & 7;
        if (i5 == 0) {
            int zzk = zzk(bArr, i3, zzguqVar);
            zzgzhVar.zzj(i2, Long.valueOf(zzguqVar.zzb));
            return zzk;
        }
        if (i5 == 1) {
            zzgzhVar.zzj(i2, Long.valueOf(zzn(bArr, i3)));
            return i3 + 8;
        }
        if (i5 == 2) {
            int zzh = zzh(bArr, i3, zzguqVar);
            int i6 = zzguqVar.zza;
            if (i6 < 0) {
                throw zzgwy.zzf();
            }
            if (i6 > bArr.length - zzh) {
                throw zzgwy.zzj();
            }
            if (i6 == 0) {
                zzgzhVar.zzj(i2, zzgve.zzb);
            } else {
                zzgzhVar.zzj(i2, zzgve.zzv(bArr, zzh, i6));
            }
            return zzh + i6;
        }
        if (i5 != 3) {
            if (i5 != 5) {
                throw zzgwy.zzc();
            }
            zzgzhVar.zzj(i2, Integer.valueOf(zzb(bArr, i3)));
            return i3 + 4;
        }
        int i7 = (i2 & (-8)) | 4;
        zzgzh zzf = zzgzh.zzf();
        int i8 = 0;
        while (true) {
            if (i3 >= i4) {
                break;
            }
            int zzh2 = zzh(bArr, i3, zzguqVar);
            int i9 = zzguqVar.zza;
            i8 = i9;
            if (i9 == i7) {
                i3 = zzh2;
                break;
            }
            int zzg = zzg(i8, bArr, zzh2, i4, zzf, zzguqVar);
            i8 = i9;
            i3 = zzg;
        }
        if (i3 > i4 || i8 != i7) {
            throw zzgwy.zzg();
        }
        zzgzhVar.zzj(i2, zzf);
        return i3;
    }

    static int zzh(byte[] bArr, int i2, zzguq zzguqVar) {
        int i3 = i2 + 1;
        byte b2 = bArr[i2];
        if (b2 < 0) {
            return zzi(b2, bArr, i3, zzguqVar);
        }
        zzguqVar.zza = b2;
        return i3;
    }

    static int zzi(int i2, byte[] bArr, int i3, zzguq zzguqVar) {
        byte b2 = bArr[i3];
        int i4 = i3 + 1;
        int i5 = i2 & 127;
        if (b2 >= 0) {
            zzguqVar.zza = i5 | (b2 << 7);
            return i4;
        }
        int i6 = i5 | ((b2 & Byte.MAX_VALUE) << 7);
        int i7 = i4 + 1;
        byte b3 = bArr[i4];
        if (b3 >= 0) {
            zzguqVar.zza = i6 | (b3 << 14);
            return i7;
        }
        int i8 = i6 | ((b3 & Byte.MAX_VALUE) << 14);
        int i9 = i7 + 1;
        byte b4 = bArr[i7];
        if (b4 >= 0) {
            zzguqVar.zza = i8 | (b4 << 21);
            return i9;
        }
        int i10 = i8 | ((b4 & Byte.MAX_VALUE) << 21);
        int i11 = i9 + 1;
        byte b5 = bArr[i9];
        if (b5 >= 0) {
            zzguqVar.zza = i10 | (b5 << 28);
            return i11;
        }
        int i12 = i10 | ((b5 & Byte.MAX_VALUE) << 28);
        while (true) {
            int i13 = i11 + 1;
            if (bArr[i11] >= 0) {
                zzguqVar.zza = i12;
                return i13;
            }
            i11 = i13;
        }
    }

    static int zzj(int i2, byte[] bArr, int i3, int i4, zzgwv zzgwvVar, zzguq zzguqVar) {
        zzgwn zzgwnVar = (zzgwn) zzgwvVar;
        int zzh = zzh(bArr, i3, zzguqVar);
        zzgwnVar.zzh(zzguqVar.zza);
        while (zzh < i4) {
            int zzh2 = zzh(bArr, zzh, zzguqVar);
            if (i2 != zzguqVar.zza) {
                break;
            }
            zzh = zzh(bArr, zzh2, zzguqVar);
            zzgwnVar.zzh(zzguqVar.zza);
        }
        return zzh;
    }

    static int zzk(byte[] bArr, int i2, zzguq zzguqVar) {
        long j2 = bArr[i2];
        int i3 = i2 + 1;
        if (j2 >= 0) {
            zzguqVar.zzb = j2;
            return i3;
        }
        int i4 = i3 + 1;
        byte b2 = bArr[i3];
        long j3 = (j2 & 127) | ((b2 & Byte.MAX_VALUE) << 7);
        int i5 = 7;
        while (b2 < 0) {
            int i6 = i4 + 1;
            byte b3 = bArr[i4];
            i5 += 7;
            j3 |= (b3 & Byte.MAX_VALUE) << i5;
            i4 = i6;
            b2 = b3;
        }
        zzguqVar.zzb = j3;
        return i4;
    }

    static int zzl(Object obj, zzgyp zzgypVar, byte[] bArr, int i2, int i3, int i4, zzguq zzguqVar) throws IOException {
        int zzc = ((zzgxz) zzgypVar).zzc(obj, bArr, i2, i3, i4, zzguqVar);
        zzguqVar.zzc = obj;
        return zzc;
    }

    static int zzm(Object obj, zzgyp zzgypVar, byte[] bArr, int i2, int i3, zzguq zzguqVar) throws IOException {
        int i4 = i2 + 1;
        int i5 = bArr[i2];
        if (i5 < 0) {
            i4 = zzi(i5, bArr, i4, zzguqVar);
            i5 = zzguqVar.zza;
        }
        int i6 = i4;
        if (i5 < 0 || i5 > i3 - i6) {
            throw zzgwy.zzj();
        }
        int i7 = i5 + i6;
        zzgypVar.zzi(obj, bArr, i6, i7, zzguqVar);
        zzguqVar.zzc = obj;
        return i7;
    }

    static long zzn(byte[] bArr, int i2) {
        return (bArr[i2] & 255) | ((bArr[i2 + 1] & 255) << 8) | ((bArr[i2 + 2] & 255) << 16) | ((bArr[i2 + 3] & 255) << 24) | ((bArr[i2 + 4] & 255) << 32) | ((bArr[i2 + 5] & 255) << 40) | ((bArr[i2 + 6] & 255) << 48) | ((bArr[i2 + 7] & 255) << 56);
    }
}
