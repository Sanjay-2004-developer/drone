package com.google.android.gms.internal.measurement;

import java.io.IOException;

/* compiled from: com.google.android.gms:play-services-measurement-base@@20.1.2 */
/* loaded from: classes2.dex */
final class zzip {
    static int zza(byte[] bArr, int i2, zzio zzioVar) throws zzkm {
        int zzj = zzj(bArr, i2, zzioVar);
        int i3 = zzioVar.zza;
        if (i3 < 0) {
            throw zzkm.zzd();
        }
        if (i3 > bArr.length - zzj) {
            throw zzkm.zzf();
        }
        if (i3 == 0) {
            zzioVar.zzc = zzjb.zzb;
            return zzj;
        }
        zzioVar.zzc = zzjb.zzl(bArr, zzj, i3);
        return zzj + i3;
    }

    static int zzb(byte[] bArr, int i2) {
        return ((bArr[i2 + 3] & 255) << 24) | (bArr[i2] & 255) | ((bArr[i2 + 1] & 255) << 8) | ((bArr[i2 + 2] & 255) << 16);
    }

    static int zzc(zzlu zzluVar, byte[] bArr, int i2, int i3, int i4, zzio zzioVar) throws IOException {
        zzlm zzlmVar = (zzlm) zzluVar;
        Object zze = zzlmVar.zze();
        int zzc = zzlmVar.zzc(zze, bArr, i2, i3, i4, zzioVar);
        zzlmVar.zzf(zze);
        zzioVar.zzc = zze;
        return zzc;
    }

    static int zzd(zzlu zzluVar, byte[] bArr, int i2, int i3, zzio zzioVar) throws IOException {
        int i4 = i2 + 1;
        int i5 = bArr[i2];
        if (i5 < 0) {
            i4 = zzk(i5, bArr, i4, zzioVar);
            i5 = zzioVar.zza;
        }
        int i6 = i4;
        if (i5 < 0 || i5 > i3 - i6) {
            throw zzkm.zzf();
        }
        Object zze = zzluVar.zze();
        int i7 = i5 + i6;
        zzluVar.zzh(zze, bArr, i6, i7, zzioVar);
        zzluVar.zzf(zze);
        zzioVar.zzc = zze;
        return i7;
    }

    static int zze(zzlu zzluVar, int i2, byte[] bArr, int i3, int i4, zzkj zzkjVar, zzio zzioVar) throws IOException {
        int zzd = zzd(zzluVar, bArr, i3, i4, zzioVar);
        zzkjVar.add(zzioVar.zzc);
        while (zzd < i4) {
            int zzj = zzj(bArr, zzd, zzioVar);
            if (i2 != zzioVar.zza) {
                break;
            }
            zzd = zzd(zzluVar, bArr, zzj, i4, zzioVar);
            zzkjVar.add(zzioVar.zzc);
        }
        return zzd;
    }

    static int zzf(byte[] bArr, int i2, zzkj zzkjVar, zzio zzioVar) throws IOException {
        zzkd zzkdVar = (zzkd) zzkjVar;
        int zzj = zzj(bArr, i2, zzioVar);
        int i3 = zzioVar.zza + zzj;
        while (zzj < i3) {
            zzj = zzj(bArr, zzj, zzioVar);
            zzkdVar.zzh(zzioVar.zza);
        }
        if (zzj == i3) {
            return zzj;
        }
        throw zzkm.zzf();
    }

    static int zzg(byte[] bArr, int i2, zzio zzioVar) throws zzkm {
        int zzj = zzj(bArr, i2, zzioVar);
        int i3 = zzioVar.zza;
        if (i3 < 0) {
            throw zzkm.zzd();
        }
        if (i3 == 0) {
            zzioVar.zzc = "";
            return zzj;
        }
        zzioVar.zzc = new String(bArr, zzj, i3, zzkk.zzb);
        return zzj + i3;
    }

    static int zzh(byte[] bArr, int i2, zzio zzioVar) throws zzkm {
        int zzj = zzj(bArr, i2, zzioVar);
        int i3 = zzioVar.zza;
        if (i3 < 0) {
            throw zzkm.zzd();
        }
        if (i3 == 0) {
            zzioVar.zzc = "";
            return zzj;
        }
        zzioVar.zzc = zzna.zzd(bArr, zzj, i3);
        return zzj + i3;
    }

    static int zzi(int i2, byte[] bArr, int i3, int i4, zzmm zzmmVar, zzio zzioVar) throws zzkm {
        if ((i2 >>> 3) == 0) {
            throw zzkm.zzb();
        }
        int i5 = i2 & 7;
        if (i5 == 0) {
            int zzm = zzm(bArr, i3, zzioVar);
            zzmmVar.zzh(i2, Long.valueOf(zzioVar.zzb));
            return zzm;
        }
        if (i5 == 1) {
            zzmmVar.zzh(i2, Long.valueOf(zzn(bArr, i3)));
            return i3 + 8;
        }
        if (i5 == 2) {
            int zzj = zzj(bArr, i3, zzioVar);
            int i6 = zzioVar.zza;
            if (i6 < 0) {
                throw zzkm.zzd();
            }
            if (i6 > bArr.length - zzj) {
                throw zzkm.zzf();
            }
            if (i6 == 0) {
                zzmmVar.zzh(i2, zzjb.zzb);
            } else {
                zzmmVar.zzh(i2, zzjb.zzl(bArr, zzj, i6));
            }
            return zzj + i6;
        }
        if (i5 != 3) {
            if (i5 != 5) {
                throw zzkm.zzb();
            }
            zzmmVar.zzh(i2, Integer.valueOf(zzb(bArr, i3)));
            return i3 + 4;
        }
        int i7 = (i2 & (-8)) | 4;
        zzmm zze = zzmm.zze();
        int i8 = 0;
        while (true) {
            if (i3 >= i4) {
                break;
            }
            int zzj2 = zzj(bArr, i3, zzioVar);
            int i9 = zzioVar.zza;
            if (i9 == i7) {
                i8 = i9;
                i3 = zzj2;
                break;
            }
            i8 = i9;
            i3 = zzi(i9, bArr, zzj2, i4, zze, zzioVar);
        }
        if (i3 > i4 || i8 != i7) {
            throw zzkm.zze();
        }
        zzmmVar.zzh(i2, zze);
        return i3;
    }

    static int zzj(byte[] bArr, int i2, zzio zzioVar) {
        int i3 = i2 + 1;
        byte b2 = bArr[i2];
        if (b2 < 0) {
            return zzk(b2, bArr, i3, zzioVar);
        }
        zzioVar.zza = b2;
        return i3;
    }

    static int zzk(int i2, byte[] bArr, int i3, zzio zzioVar) {
        int i4 = i2 & 127;
        int i5 = i3 + 1;
        byte b2 = bArr[i3];
        if (b2 >= 0) {
            zzioVar.zza = i4 | (b2 << 7);
            return i5;
        }
        int i6 = i4 | ((b2 & Byte.MAX_VALUE) << 7);
        int i7 = i5 + 1;
        byte b3 = bArr[i5];
        if (b3 >= 0) {
            zzioVar.zza = i6 | (b3 << 14);
            return i7;
        }
        int i8 = i6 | ((b3 & Byte.MAX_VALUE) << 14);
        int i9 = i7 + 1;
        byte b4 = bArr[i7];
        if (b4 >= 0) {
            zzioVar.zza = i8 | (b4 << 21);
            return i9;
        }
        int i10 = i8 | ((b4 & Byte.MAX_VALUE) << 21);
        int i11 = i9 + 1;
        byte b5 = bArr[i9];
        if (b5 >= 0) {
            zzioVar.zza = i10 | (b5 << 28);
            return i11;
        }
        int i12 = i10 | ((b5 & Byte.MAX_VALUE) << 28);
        while (true) {
            int i13 = i11 + 1;
            if (bArr[i11] >= 0) {
                zzioVar.zza = i12;
                return i13;
            }
            i11 = i13;
        }
    }

    static int zzl(int i2, byte[] bArr, int i3, int i4, zzkj zzkjVar, zzio zzioVar) {
        zzkd zzkdVar = (zzkd) zzkjVar;
        int zzj = zzj(bArr, i3, zzioVar);
        zzkdVar.zzh(zzioVar.zza);
        while (zzj < i4) {
            int zzj2 = zzj(bArr, zzj, zzioVar);
            if (i2 != zzioVar.zza) {
                break;
            }
            zzj = zzj(bArr, zzj2, zzioVar);
            zzkdVar.zzh(zzioVar.zza);
        }
        return zzj;
    }

    static int zzm(byte[] bArr, int i2, zzio zzioVar) {
        int i3 = i2 + 1;
        long j2 = bArr[i2];
        if (j2 >= 0) {
            zzioVar.zzb = j2;
            return i3;
        }
        int i4 = i3 + 1;
        byte b2 = bArr[i3];
        long j3 = (j2 & 127) | ((b2 & Byte.MAX_VALUE) << 7);
        int i5 = 7;
        while (b2 < 0) {
            int i6 = i4 + 1;
            i5 += 7;
            j3 |= (r10 & Byte.MAX_VALUE) << i5;
            b2 = bArr[i4];
            i4 = i6;
        }
        zzioVar.zzb = j3;
        return i4;
    }

    static long zzn(byte[] bArr, int i2) {
        return ((bArr[i2 + 7] & 255) << 56) | (bArr[i2] & 255) | ((bArr[i2 + 1] & 255) << 8) | ((bArr[i2 + 2] & 255) << 16) | ((bArr[i2 + 3] & 255) << 24) | ((bArr[i2 + 4] & 255) << 32) | ((bArr[i2 + 5] & 255) << 40) | ((bArr[i2 + 6] & 255) << 48);
    }
}
