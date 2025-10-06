package com.google.android.gms.internal.ads;

import androidx.core.view.MotionEventCompat;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
public final class zzfi {
    public byte[] zza;
    private int zzb;
    private int zzc;
    private int zzd;

    public zzfi() {
        this.zza = zzfs.zzf;
    }

    public zzfi(byte[] bArr, int i2) {
        this.zza = bArr;
        this.zzd = i2;
    }

    private final void zzo() {
        int i2;
        int i3 = this.zzb;
        boolean z = false;
        if (i3 >= 0 && (i3 < (i2 = this.zzd) || (i3 == i2 && this.zzc == 0))) {
            z = true;
        }
        zzef.zzf(z);
    }

    public final int zza() {
        return ((this.zzd - this.zzb) * 8) - this.zzc;
    }

    public final int zzb() {
        zzef.zzf(this.zzc == 0);
        return this.zzb;
    }

    public final int zzc() {
        return (this.zzb * 8) + this.zzc;
    }

    public final int zzd(int i2) {
        int i3;
        if (i2 == 0) {
            return 0;
        }
        this.zzc += i2;
        int i4 = 0;
        while (true) {
            i3 = this.zzc;
            if (i3 <= 8) {
                break;
            }
            int i5 = i3 - 8;
            this.zzc = i5;
            byte[] bArr = this.zza;
            int i6 = this.zzb;
            this.zzb = i6 + 1;
            i4 |= (bArr[i6] & 255) << i5;
        }
        byte[] bArr2 = this.zza;
        int i7 = this.zzb;
        int i8 = i4 | ((bArr2[i7] & 255) >> (8 - i3));
        int i9 = 32 - i2;
        if (i3 == 8) {
            this.zzc = 0;
            this.zzb = i7 + 1;
        }
        int i10 = ((-1) >>> i9) & i8;
        zzo();
        return i10;
    }

    public final void zze() {
        if (this.zzc == 0) {
            return;
        }
        this.zzc = 0;
        this.zzb++;
        zzo();
    }

    public final void zzf(int i2, int i3) {
        int min = Math.min(8 - this.zzc, 14);
        int i4 = this.zzc;
        int i5 = (8 - i4) - min;
        int i6 = MotionEventCompat.ACTION_POINTER_INDEX_MASK >> i4;
        byte[] bArr = this.zza;
        int i7 = this.zzb;
        byte b2 = (byte) ((i6 | ((1 << i5) - 1)) & bArr[i7]);
        bArr[i7] = b2;
        int i8 = 14 - min;
        int i9 = i2 & 16383;
        bArr[i7] = (byte) (b2 | ((i9 >>> i8) << i5));
        int i10 = i7 + 1;
        while (i8 > 8) {
            i8 -= 8;
            this.zza[i10] = (byte) (i9 >>> i8);
            i10++;
        }
        byte[] bArr2 = this.zza;
        byte b3 = (byte) (bArr2[i10] & ((1 << r0) - 1));
        bArr2[i10] = b3;
        bArr2[i10] = (byte) (((i9 & ((1 << i8) - 1)) << (8 - i8)) | b3);
        zzl(14);
        zzo();
    }

    public final void zzg(byte[] bArr, int i2, int i3) {
        int i4;
        int i5 = 0;
        while (true) {
            i4 = i3 >> 3;
            if (i5 >= i4) {
                break;
            }
            byte[] bArr2 = this.zza;
            int i6 = this.zzb;
            int i7 = i6 + 1;
            this.zzb = i7;
            byte b2 = bArr2[i6];
            int i8 = this.zzc;
            byte b3 = (byte) (b2 << i8);
            bArr[i5] = b3;
            bArr[i5] = (byte) (((bArr2[i7] & 255) >> (8 - i8)) | b3);
            i5++;
        }
        int i9 = i3 & 7;
        if (i9 == 0) {
            return;
        }
        byte b4 = (byte) (bArr[i4] & (255 >> i9));
        bArr[i4] = b4;
        int i10 = this.zzc;
        if (i10 + i9 > 8) {
            byte[] bArr3 = this.zza;
            int i11 = this.zzb;
            this.zzb = i11 + 1;
            b4 = (byte) (b4 | ((bArr3[i11] & 255) << i10));
            bArr[i4] = b4;
            i10 -= 8;
        }
        int i12 = i10 + i9;
        this.zzc = i12;
        byte[] bArr4 = this.zza;
        int i13 = this.zzb;
        bArr[i4] = (byte) (((byte) (((255 & bArr4[i13]) >> (8 - i12)) << (8 - i9))) | b4);
        if (i12 == 8) {
            this.zzc = 0;
            this.zzb = i13 + 1;
        }
        zzo();
    }

    public final void zzh(zzfj zzfjVar) {
        zzi(zzfjVar.zzI(), zzfjVar.zzd());
        zzj(zzfjVar.zzc() * 8);
    }

    public final void zzi(byte[] bArr, int i2) {
        this.zza = bArr;
        this.zzb = 0;
        this.zzc = 0;
        this.zzd = i2;
    }

    public final void zzj(int i2) {
        int i3 = i2 / 8;
        this.zzb = i3;
        this.zzc = i2 - (i3 * 8);
        zzo();
    }

    public final void zzk() {
        int i2 = this.zzc + 1;
        this.zzc = i2;
        if (i2 == 8) {
            this.zzc = 0;
            this.zzb++;
        }
        zzo();
    }

    public final void zzl(int i2) {
        int i3 = i2 / 8;
        int i4 = this.zzb + i3;
        this.zzb = i4;
        int i5 = this.zzc + (i2 - (i3 * 8));
        this.zzc = i5;
        if (i5 > 7) {
            this.zzb = i4 + 1;
            this.zzc = i5 - 8;
        }
        zzo();
    }

    public final void zzm(int i2) {
        zzef.zzf(this.zzc == 0);
        this.zzb += i2;
        zzo();
    }

    public final boolean zzn() {
        int i2 = this.zza[this.zzb] & (128 >> this.zzc);
        zzk();
        return i2 != 0;
    }
}
