package com.google.android.gms.internal.ads;

import java.nio.charset.Charset;
import java.util.Arrays;
import okio.Utf8;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
public final class zzfj {
    private static final zzfwz zza = zzfwz.zzo(zzftl.zza, zzftl.zzc, zzftl.zzf, zzftl.zzd, zzftl.zze);
    private byte[] zzb;
    private int zzc;
    private int zzd;

    public zzfj() {
        this.zzb = zzfs.zzf;
    }

    public zzfj(byte[] bArr, int i2) {
        this.zzb = bArr;
        this.zzd = i2;
    }

    public final void zzA(int i2) {
        byte[] bArr = this.zzb;
        if (i2 > bArr.length) {
            this.zzb = Arrays.copyOf(bArr, i2);
        }
    }

    public final void zzB(zzfi zzfiVar, int i2) {
        zzC(zzfiVar.zza, 0, i2);
        zzfiVar.zzj(0);
    }

    public final void zzC(byte[] bArr, int i2, int i3) {
        System.arraycopy(this.zzb, this.zzc, bArr, i2, i3);
        this.zzc += i3;
    }

    public final void zzD(int i2) {
        byte[] bArr = this.zzb;
        if (bArr.length < i2) {
            bArr = new byte[i2];
        }
        zzE(bArr, i2);
    }

    public final void zzE(byte[] bArr, int i2) {
        this.zzb = bArr;
        this.zzd = i2;
        this.zzc = 0;
    }

    public final void zzF(int i2) {
        boolean z = false;
        if (i2 >= 0 && i2 <= this.zzb.length) {
            z = true;
        }
        zzef.zzd(z);
        this.zzd = i2;
    }

    public final void zzG(int i2) {
        boolean z = false;
        if (i2 >= 0 && i2 <= this.zzd) {
            z = true;
        }
        zzef.zzd(z);
        this.zzc = i2;
    }

    public final void zzH(int i2) {
        zzG(this.zzc + i2);
    }

    public final byte[] zzI() {
        return this.zzb;
    }

    public final int zza() {
        return this.zzd - this.zzc;
    }

    public final int zzb() {
        return this.zzb.length;
    }

    public final int zzc() {
        return this.zzc;
    }

    public final int zzd() {
        return this.zzd;
    }

    public final int zze() {
        return this.zzb[this.zzc] & 255;
    }

    public final int zzf() {
        byte[] bArr = this.zzb;
        int i2 = this.zzc;
        int i3 = i2 + 1;
        int i4 = bArr[i2] & 255;
        int i5 = i3 + 1;
        int i6 = bArr[i3] & 255;
        int i7 = i5 + 1;
        int i8 = bArr[i5] & 255;
        this.zzc = i7 + 1;
        return (bArr[i7] & 255) | (i4 << 24) | (i6 << 16) | (i8 << 8);
    }

    public final int zzg() {
        byte[] bArr = this.zzb;
        int i2 = this.zzc;
        int i3 = i2 + 1;
        int i4 = bArr[i2] & 255;
        int i5 = i3 + 1;
        int i6 = bArr[i3] & 255;
        this.zzc = i5 + 1;
        return (bArr[i5] & 255) | ((i4 << 24) >> 8) | (i6 << 8);
    }

    public final int zzh() {
        byte[] bArr = this.zzb;
        int i2 = this.zzc;
        int i3 = i2 + 1;
        int i4 = bArr[i2] & 255;
        int i5 = i3 + 1;
        int i6 = bArr[i3] & 255;
        int i7 = i5 + 1;
        int i8 = bArr[i5] & 255;
        this.zzc = i7 + 1;
        return ((bArr[i7] & 255) << 24) | i4 | (i6 << 8) | (i8 << 16);
    }

    public final int zzi() {
        int zzh = zzh();
        if (zzh >= 0) {
            return zzh;
        }
        throw new IllegalStateException("Top bit not zero: " + zzh);
    }

    public final int zzj() {
        byte[] bArr = this.zzb;
        int i2 = this.zzc;
        int i3 = i2 + 1;
        int i4 = bArr[i2] & 255;
        this.zzc = i3 + 1;
        return ((bArr[i3] & 255) << 8) | i4;
    }

    public final int zzk() {
        return (zzl() << 21) | (zzl() << 14) | (zzl() << 7) | zzl();
    }

    public final int zzl() {
        byte[] bArr = this.zzb;
        int i2 = this.zzc;
        this.zzc = i2 + 1;
        return bArr[i2] & 255;
    }

    public final int zzm() {
        byte[] bArr = this.zzb;
        int i2 = this.zzc;
        int i3 = i2 + 1;
        int i4 = bArr[i2] & 255;
        int i5 = bArr[i3] & 255;
        this.zzc = i3 + 1 + 2;
        return i5 | (i4 << 8);
    }

    public final int zzn() {
        byte[] bArr = this.zzb;
        int i2 = this.zzc;
        int i3 = i2 + 1;
        int i4 = bArr[i2] & 255;
        int i5 = i3 + 1;
        int i6 = bArr[i3] & 255;
        this.zzc = i5 + 1;
        return (bArr[i5] & 255) | (i4 << 16) | (i6 << 8);
    }

    public final int zzo() {
        int zzf = zzf();
        if (zzf >= 0) {
            return zzf;
        }
        throw new IllegalStateException("Top bit not zero: " + zzf);
    }

    public final int zzp() {
        byte[] bArr = this.zzb;
        int i2 = this.zzc;
        int i3 = i2 + 1;
        int i4 = bArr[i2] & 255;
        this.zzc = i3 + 1;
        return (bArr[i3] & 255) | (i4 << 8);
    }

    public final long zzq() {
        byte[] bArr = this.zzb;
        int i2 = this.zzc;
        int i3 = i2 + 1;
        long j2 = bArr[i2];
        int i4 = i3 + 1;
        long j3 = bArr[i3];
        int i5 = i4 + 1;
        long j4 = bArr[i4];
        int i6 = i5 + 1;
        long j5 = bArr[i5];
        int i7 = i6 + 1;
        long j6 = bArr[i6];
        int i8 = i7 + 1;
        long j7 = bArr[i7];
        int i9 = i8 + 1;
        long j8 = bArr[i8];
        this.zzc = i9 + 1;
        return ((bArr[i9] & 255) << 56) | ((j8 & 255) << 48) | (j2 & 255) | ((j3 & 255) << 8) | ((j4 & 255) << 16) | ((j5 & 255) << 24) | ((j6 & 255) << 32) | ((j7 & 255) << 40);
    }

    public final long zzr() {
        byte[] bArr = this.zzb;
        int i2 = this.zzc;
        int i3 = i2 + 1;
        long j2 = bArr[i2];
        int i4 = i3 + 1;
        long j3 = bArr[i3];
        long j4 = bArr[i4];
        this.zzc = i4 + 1 + 1;
        return ((bArr[r2] & 255) << 24) | (j2 & 255) | ((j3 & 255) << 8) | ((j4 & 255) << 16);
    }

    public final long zzs() {
        byte[] bArr = this.zzb;
        int i2 = this.zzc;
        int i3 = i2 + 1;
        long j2 = bArr[i2];
        int i4 = i3 + 1;
        long j3 = bArr[i3];
        int i5 = i4 + 1;
        long j4 = bArr[i4];
        int i6 = i5 + 1;
        long j5 = bArr[i5];
        int i7 = i6 + 1;
        long j6 = bArr[i6];
        int i8 = i7 + 1;
        long j7 = bArr[i7];
        long j8 = bArr[i8];
        this.zzc = i8 + 1 + 1;
        return (bArr[r3] & 255) | ((j2 & 255) << 56) | ((j3 & 255) << 48) | ((j4 & 255) << 40) | ((j5 & 255) << 32) | ((j6 & 255) << 24) | ((j7 & 255) << 16) | ((j8 & 255) << 8);
    }

    public final long zzt() {
        byte[] bArr = this.zzb;
        int i2 = this.zzc;
        int i3 = i2 + 1;
        long j2 = bArr[i2];
        int i4 = i3 + 1;
        long j3 = bArr[i3];
        long j4 = bArr[i4];
        this.zzc = i4 + 1 + 1;
        return (bArr[r2] & 255) | ((j2 & 255) << 24) | ((j3 & 255) << 16) | ((j4 & 255) << 8);
    }

    public final long zzu() {
        long zzs = zzs();
        if (zzs >= 0) {
            return zzs;
        }
        throw new IllegalStateException("Top bit not zero: " + zzs);
    }

    public final long zzv() {
        int i2;
        int i3;
        long j2 = this.zzb[this.zzc];
        int i4 = 7;
        while (true) {
            i2 = 0;
            if (i4 < 0) {
                break;
            }
            if (((1 << i4) & j2) != 0) {
                i4--;
            } else if (i4 < 6) {
                j2 &= r7 - 1;
                i2 = 7 - i4;
            } else if (i4 == 7) {
                i2 = 1;
            }
        }
        if (i2 == 0) {
            throw new NumberFormatException("Invalid UTF-8 sequence first byte: " + j2);
        }
        for (i3 = 1; i3 < i2; i3++) {
            if ((this.zzb[this.zzc + i3] & 192) != 128) {
                throw new NumberFormatException("Invalid UTF-8 sequence continuation byte: " + j2);
            }
            j2 = (j2 << 6) | (r2 & Utf8.REPLACEMENT_BYTE);
        }
        this.zzc += i2;
        return j2;
    }

    public final String zzw(char c2) {
        int i2 = this.zzd;
        int i3 = this.zzc;
        if (i2 - i3 == 0) {
            return null;
        }
        while (i3 < this.zzd && this.zzb[i3] != 0) {
            i3++;
        }
        byte[] bArr = this.zzb;
        int i4 = this.zzc;
        String zzz = zzfs.zzz(bArr, i4, i3 - i4);
        this.zzc = i3;
        if (i3 < this.zzd) {
            this.zzc = i3 + 1;
        }
        return zzz;
    }

    public final String zzx(int i2) {
        if (i2 == 0) {
            return "";
        }
        int i3 = this.zzc;
        int i4 = (i3 + i2) - 1;
        String zzz = zzfs.zzz(this.zzb, i3, (i4 >= this.zzd || this.zzb[i4] != 0) ? i2 : i2 - 1);
        this.zzc += i2;
        return zzz;
    }

    public final String zzy(int i2, Charset charset) {
        byte[] bArr = this.zzb;
        int i3 = this.zzc;
        String str = new String(bArr, i3, i2, charset);
        this.zzc = i3 + i2;
        return str;
    }

    public final short zzz() {
        byte[] bArr = this.zzb;
        int i2 = this.zzc;
        int i3 = i2 + 1;
        int i4 = bArr[i2] & 255;
        this.zzc = i3 + 1;
        return (short) ((bArr[i3] & 255) | (i4 << 8));
    }

    public zzfj(int i2) {
        this.zzb = new byte[i2];
        this.zzd = i2;
    }

    public zzfj(byte[] bArr) {
        this.zzb = bArr;
        this.zzd = bArr.length;
    }
}
