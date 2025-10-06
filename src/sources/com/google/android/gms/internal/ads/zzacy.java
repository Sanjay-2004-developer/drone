package com.google.android.gms.internal.ads;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
public final class zzacy {
    public int zza;
    public String zzb;
    public int zzc;
    public int zzd;
    public int zze;
    public int zzf;
    public int zzg;

    public final boolean zza(int i2) {
        boolean zzm;
        int i3;
        int i4;
        int i5;
        int i6;
        String[] strArr;
        int[] iArr;
        int zzl;
        int[] iArr2;
        int[] iArr3;
        int i7;
        int[] iArr4;
        int[] iArr5;
        int i8;
        int[] iArr6;
        zzm = zzacz.zzm(i2);
        if (!zzm || (i3 = (i2 >>> 19) & 3) == 1 || (i4 = (i2 >>> 17) & 3) == 0 || (i5 = (i2 >>> 12) & 15) == 0 || i5 == 15 || (i6 = (i2 >>> 10) & 3) == 3) {
            return false;
        }
        int i9 = i5 - 1;
        this.zza = i3;
        strArr = zzacz.zza;
        this.zzb = strArr[3 - i4];
        iArr = zzacz.zzb;
        int i10 = iArr[i6];
        this.zzd = i10;
        if (i3 == 2) {
            i10 /= 2;
            this.zzd = i10;
        } else if (i3 == 0) {
            i10 /= 4;
            this.zzd = i10;
        }
        int i11 = (i2 >>> 9) & 1;
        zzl = zzacz.zzl(i3, i4);
        this.zzg = zzl;
        if (i4 == 3) {
            if (i3 == 3) {
                iArr6 = zzacz.zzc;
                i8 = iArr6[i9];
            } else {
                iArr5 = zzacz.zzd;
                i8 = iArr5[i9];
            }
            this.zzf = i8;
            this.zzc = (((i8 * 12) / i10) + i11) * 4;
        } else {
            if (i3 == 3) {
                if (i4 == 2) {
                    iArr4 = zzacz.zze;
                    i7 = iArr4[i9];
                } else {
                    iArr3 = zzacz.zzf;
                    i7 = iArr3[i9];
                }
                this.zzf = i7;
                this.zzc = ((i7 * 144) / i10) + i11;
            } else {
                iArr2 = zzacz.zzg;
                int i12 = iArr2[i9];
                this.zzf = i12;
                this.zzc = (((i4 == 1 ? 72 : 144) * i12) / i10) + i11;
            }
        }
        this.zze = ((i2 >> 6) & 3) == 3 ? 1 : 2;
        return true;
    }
}
