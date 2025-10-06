package com.google.android.gms.internal.ads;

import java.io.IOException;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
final class zzgvp extends zzgvt {
    private final byte[] zza;
    private final int zzb;
    private int zzc;

    zzgvp(byte[] bArr, int i2, int i3) {
        super(null);
        int length = bArr.length;
        if (((length - i3) | i3) < 0) {
            throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(length), 0, Integer.valueOf(i3)));
        }
        this.zza = bArr;
        this.zzc = 0;
        this.zzb = i3;
    }

    @Override // com.google.android.gms.internal.ads.zzgvt
    public final void zzI() {
    }

    @Override // com.google.android.gms.internal.ads.zzgvt
    public final void zzK(int i2, boolean z) throws IOException {
        zzs(i2 << 3);
        zzJ(z ? (byte) 1 : (byte) 0);
    }

    @Override // com.google.android.gms.internal.ads.zzgvt
    public final void zzL(int i2, zzgve zzgveVar) throws IOException {
        zzs((i2 << 3) | 2);
        zzs(zzgveVar.zzd());
        zzgveVar.zzo(this);
    }

    @Override // com.google.android.gms.internal.ads.zzgvt, com.google.android.gms.internal.ads.zzgut
    public final void zza(byte[] bArr, int i2, int i3) throws IOException {
        zze(bArr, i2, i3);
    }

    @Override // com.google.android.gms.internal.ads.zzgvt
    public final int zzb() {
        return this.zzb - this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzgvt
    public final void zzh(int i2, int i3) throws IOException {
        zzs((i2 << 3) | 5);
        zzi(i3);
    }

    @Override // com.google.android.gms.internal.ads.zzgvt
    public final void zzi(int i2) throws IOException {
        try {
            byte[] bArr = this.zza;
            int i3 = this.zzc;
            int i4 = i3 + 1;
            bArr[i3] = (byte) (i2 & 255);
            int i5 = i4 + 1;
            bArr[i4] = (byte) ((i2 >> 8) & 255);
            int i6 = i5 + 1;
            bArr[i5] = (byte) ((i2 >> 16) & 255);
            this.zzc = i6 + 1;
            bArr[i6] = (byte) ((i2 >> 24) & 255);
        } catch (IndexOutOfBoundsException e2) {
            throw new zzgvq(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.zzc), Integer.valueOf(this.zzb), 1), e2);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgvt
    public final void zzj(int i2, long j2) throws IOException {
        zzs((i2 << 3) | 1);
        zzk(j2);
    }

    @Override // com.google.android.gms.internal.ads.zzgvt
    public final void zzk(long j2) throws IOException {
        try {
            byte[] bArr = this.zza;
            int i2 = this.zzc;
            int i3 = i2 + 1;
            bArr[i2] = (byte) (((int) j2) & 255);
            int i4 = i3 + 1;
            bArr[i3] = (byte) (((int) (j2 >> 8)) & 255);
            int i5 = i4 + 1;
            bArr[i4] = (byte) (((int) (j2 >> 16)) & 255);
            int i6 = i5 + 1;
            bArr[i5] = (byte) (((int) (j2 >> 24)) & 255);
            int i7 = i6 + 1;
            bArr[i6] = (byte) (((int) (j2 >> 32)) & 255);
            int i8 = i7 + 1;
            bArr[i7] = (byte) (((int) (j2 >> 40)) & 255);
            int i9 = i8 + 1;
            bArr[i8] = (byte) (((int) (j2 >> 48)) & 255);
            this.zzc = i9 + 1;
            bArr[i9] = (byte) (((int) (j2 >> 56)) & 255);
        } catch (IndexOutOfBoundsException e2) {
            throw new zzgvq(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.zzc), Integer.valueOf(this.zzb), 1), e2);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgvt
    public final void zzl(int i2, int i3) throws IOException {
        zzs(i2 << 3);
        zzm(i3);
    }

    @Override // com.google.android.gms.internal.ads.zzgvt
    public final void zzm(int i2) throws IOException {
        if (i2 >= 0) {
            zzs(i2);
        } else {
            zzu(i2);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgvt
    final void zzn(int i2, zzgxw zzgxwVar, zzgyp zzgypVar) throws IOException {
        zzs((i2 << 3) | 2);
        zzs(((zzgun) zzgxwVar).zzat(zzgypVar));
        zzgypVar.zzm(zzgxwVar, this.zze);
    }

    @Override // com.google.android.gms.internal.ads.zzgvt
    public final void zzo(int i2, String str) throws IOException {
        zzs((i2 << 3) | 2);
        zzp(str);
    }

    public final void zzp(String str) throws IOException {
        int i2 = this.zzc;
        try {
            int zzA = zzA(str.length() * 3);
            int zzA2 = zzA(str.length());
            if (zzA2 != zzA) {
                zzs(zzgzv.zze(str));
                byte[] bArr = this.zza;
                int i3 = this.zzc;
                this.zzc = zzgzv.zzd(str, bArr, i3, this.zzb - i3);
                return;
            }
            int i4 = i2 + zzA2;
            this.zzc = i4;
            int zzd = zzgzv.zzd(str, this.zza, i4, this.zzb - i4);
            this.zzc = i2;
            zzs((zzd - i2) - zzA2);
            this.zzc = zzd;
        } catch (zzgzu e2) {
            this.zzc = i2;
            zzE(str, e2);
        } catch (IndexOutOfBoundsException e3) {
            throw new zzgvq(e3);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgvt
    public final void zzq(int i2, int i3) throws IOException {
        zzs((i2 << 3) | i3);
    }

    @Override // com.google.android.gms.internal.ads.zzgvt
    public final void zzr(int i2, int i3) throws IOException {
        zzs(i2 << 3);
        zzs(i3);
    }

    @Override // com.google.android.gms.internal.ads.zzgvt
    public final void zzt(int i2, long j2) throws IOException {
        zzs(i2 << 3);
        zzu(j2);
    }

    @Override // com.google.android.gms.internal.ads.zzgvt
    public final void zzJ(byte b2) throws IOException {
        try {
            byte[] bArr = this.zza;
            int i2 = this.zzc;
            this.zzc = i2 + 1;
            bArr[i2] = b2;
        } catch (IndexOutOfBoundsException e2) {
            throw new zzgvq(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.zzc), Integer.valueOf(this.zzb), 1), e2);
        }
    }

    public final void zze(byte[] bArr, int i2, int i3) throws IOException {
        try {
            System.arraycopy(bArr, i2, this.zza, this.zzc, i3);
            this.zzc += i3;
        } catch (IndexOutOfBoundsException e2) {
            throw new zzgvq(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.zzc), Integer.valueOf(this.zzb), Integer.valueOf(i3)), e2);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgvt
    public final void zzs(int i2) throws IOException {
        while ((i2 & (-128)) != 0) {
            try {
                byte[] bArr = this.zza;
                int i3 = this.zzc;
                this.zzc = i3 + 1;
                bArr[i3] = (byte) ((i2 & 127) | 128);
                i2 >>>= 7;
            } catch (IndexOutOfBoundsException e2) {
                throw new zzgvq(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.zzc), Integer.valueOf(this.zzb), 1), e2);
            }
        }
        byte[] bArr2 = this.zza;
        int i4 = this.zzc;
        this.zzc = i4 + 1;
        bArr2[i4] = (byte) i2;
    }

    @Override // com.google.android.gms.internal.ads.zzgvt
    public final void zzu(long j2) throws IOException {
        boolean z;
        z = zzgvt.zzb;
        if (!z || this.zzb - this.zzc < 10) {
            while ((j2 & (-128)) != 0) {
                try {
                    byte[] bArr = this.zza;
                    int i2 = this.zzc;
                    this.zzc = i2 + 1;
                    bArr[i2] = (byte) ((((int) j2) & 127) | 128);
                    j2 >>>= 7;
                } catch (IndexOutOfBoundsException e2) {
                    throw new zzgvq(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.zzc), Integer.valueOf(this.zzb), 1), e2);
                }
            }
            byte[] bArr2 = this.zza;
            int i3 = this.zzc;
            this.zzc = i3 + 1;
            bArr2[i3] = (byte) j2;
            return;
        }
        while (true) {
            int i4 = (int) j2;
            if ((j2 & (-128)) == 0) {
                byte[] bArr3 = this.zza;
                int i5 = this.zzc;
                this.zzc = i5 + 1;
                zzgzq.zzq(bArr3, i5, (byte) i4);
                return;
            }
            byte[] bArr4 = this.zza;
            int i6 = this.zzc;
            this.zzc = i6 + 1;
            zzgzq.zzq(bArr4, i6, (byte) ((i4 & 127) | 128));
            j2 >>>= 7;
        }
    }
}
