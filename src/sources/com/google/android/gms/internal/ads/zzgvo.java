package com.google.android.gms.internal.ads;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
abstract class zzgvo extends zzgvt {
    final byte[] zza;
    final int zzb;
    int zzc;
    int zzd;

    zzgvo(int i2) {
        super(null);
        if (i2 < 0) {
            throw new IllegalArgumentException("bufferSize must be >= 0");
        }
        byte[] bArr = new byte[Math.max(i2, 20)];
        this.zza = bArr;
        this.zzb = bArr.length;
    }

    @Override // com.google.android.gms.internal.ads.zzgvt
    public final int zzb() {
        throw new UnsupportedOperationException("spaceLeft() can only be called on CodedOutputStreams that are writing to a flat array or ByteBuffer.");
    }

    final void zzc(byte b2) {
        int i2 = this.zzc;
        this.zzc = i2 + 1;
        this.zza[i2] = b2;
        this.zzd++;
    }

    final void zzd(int i2) {
        int i3 = this.zzc;
        int i4 = i3 + 1;
        byte[] bArr = this.zza;
        bArr[i3] = (byte) (i2 & 255);
        int i5 = i4 + 1;
        bArr[i4] = (byte) ((i2 >> 8) & 255);
        int i6 = i5 + 1;
        bArr[i5] = (byte) ((i2 >> 16) & 255);
        this.zzc = i6 + 1;
        bArr[i6] = (byte) ((i2 >> 24) & 255);
        this.zzd += 4;
    }

    final void zze(long j2) {
        int i2 = this.zzc;
        int i3 = i2 + 1;
        byte[] bArr = this.zza;
        bArr[i2] = (byte) (j2 & 255);
        int i4 = i3 + 1;
        bArr[i3] = (byte) ((j2 >> 8) & 255);
        int i5 = i4 + 1;
        bArr[i4] = (byte) ((j2 >> 16) & 255);
        int i6 = i5 + 1;
        bArr[i5] = (byte) (255 & (j2 >> 24));
        int i7 = i6 + 1;
        bArr[i6] = (byte) (((int) (j2 >> 32)) & 255);
        int i8 = i7 + 1;
        bArr[i7] = (byte) (((int) (j2 >> 40)) & 255);
        int i9 = i8 + 1;
        bArr[i8] = (byte) (((int) (j2 >> 48)) & 255);
        this.zzc = i9 + 1;
        bArr[i9] = (byte) (((int) (j2 >> 56)) & 255);
        this.zzd += 8;
    }

    final void zzf(int i2) {
        boolean z;
        z = zzgvt.zzb;
        if (!z) {
            while ((i2 & (-128)) != 0) {
                byte[] bArr = this.zza;
                int i3 = this.zzc;
                this.zzc = i3 + 1;
                bArr[i3] = (byte) ((i2 & 127) | 128);
                this.zzd++;
                i2 >>>= 7;
            }
            byte[] bArr2 = this.zza;
            int i4 = this.zzc;
            this.zzc = i4 + 1;
            bArr2[i4] = (byte) i2;
            this.zzd++;
            return;
        }
        long j2 = this.zzc;
        while ((i2 & (-128)) != 0) {
            byte[] bArr3 = this.zza;
            int i5 = this.zzc;
            this.zzc = i5 + 1;
            zzgzq.zzq(bArr3, i5, (byte) ((i2 & 127) | 128));
            i2 >>>= 7;
        }
        byte[] bArr4 = this.zza;
        int i6 = this.zzc;
        this.zzc = i6 + 1;
        zzgzq.zzq(bArr4, i6, (byte) i2);
        this.zzd += (int) (this.zzc - j2);
    }

    final void zzg(long j2) {
        boolean z;
        z = zzgvt.zzb;
        if (z) {
            long j3 = this.zzc;
            while (true) {
                int i2 = (int) j2;
                if ((j2 & (-128)) == 0) {
                    byte[] bArr = this.zza;
                    int i3 = this.zzc;
                    this.zzc = i3 + 1;
                    zzgzq.zzq(bArr, i3, (byte) i2);
                    this.zzd += (int) (this.zzc - j3);
                    return;
                }
                byte[] bArr2 = this.zza;
                int i4 = this.zzc;
                this.zzc = i4 + 1;
                zzgzq.zzq(bArr2, i4, (byte) ((i2 & 127) | 128));
                j2 >>>= 7;
            }
        } else {
            while (true) {
                int i5 = (int) j2;
                if ((j2 & (-128)) == 0) {
                    byte[] bArr3 = this.zza;
                    int i6 = this.zzc;
                    this.zzc = i6 + 1;
                    bArr3[i6] = (byte) i5;
                    this.zzd++;
                    return;
                }
                byte[] bArr4 = this.zza;
                int i7 = this.zzc;
                this.zzc = i7 + 1;
                bArr4[i7] = (byte) ((i5 & 127) | 128);
                this.zzd++;
                j2 >>>= 7;
            }
        }
    }
}
