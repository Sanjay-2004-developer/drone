package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
public final class zzgji {
    public static byte[] zza(byte[] bArr, byte[] bArr2) {
        long zzb = zzb(bArr, 0, 0);
        long zzb2 = zzb(bArr, 3, 2) & 67108611;
        long zzb3 = zzb(bArr, 6, 4) & 67092735;
        long zzb4 = zzb(bArr, 9, 6) & 66076671;
        long zzb5 = zzb(bArr, 12, 8) & 1048575;
        int i2 = 17;
        byte[] bArr3 = new byte[17];
        long j2 = 0;
        long j3 = 0;
        long j4 = 0;
        long j5 = 0;
        long j6 = 0;
        int i3 = 0;
        while (true) {
            int length = bArr2.length;
            if (i3 >= length) {
                long j7 = j2 + (j3 >> 26);
                long j8 = j7 & 67108863;
                long j9 = j4 + (j7 >> 26);
                long j10 = j9 & 67108863;
                long j11 = j5 + (j9 >> 26);
                long j12 = j11 & 67108863;
                long j13 = j6 + ((j11 >> 26) * 5);
                long j14 = j13 & 67108863;
                long j15 = j14 + 5;
                long j16 = (j3 & 67108863) + (j13 >> 26);
                long j17 = j16 + (j15 >> 26);
                long j18 = (j17 >> 26) + j8;
                long j19 = j10 + (j18 >> 26);
                long j20 = (j12 + (j19 >> 26)) - 67108864;
                long j21 = j20 >> 63;
                long j22 = ~j21;
                long j23 = (j16 & j21) | (j17 & 67108863 & j22);
                long j24 = (j8 & j21) | (j18 & 67108863 & j22);
                long j25 = (j10 & j21) | (j19 & 67108863 & j22);
                long j26 = (j12 & j21) | (j20 & j22);
                long zzc = (((j21 & j14) | (j15 & 67108863 & j22) | (j23 << 26)) & 4294967295L) + zzc(bArr, 16);
                long zzc2 = (((j23 >> 6) | (j24 << 20)) & 4294967295L) + zzc(bArr, 20);
                long zzc3 = (((j24 >> 12) | (j25 << 14)) & 4294967295L) + zzc(bArr, 24);
                long zzc4 = (((j25 >> 18) | (j26 << 8)) & 4294967295L) + zzc(bArr, 28);
                byte[] bArr4 = new byte[16];
                zzd(bArr4, zzc & 4294967295L, 0);
                long j27 = zzc2 + (zzc >> 32);
                zzd(bArr4, j27 & 4294967295L, 4);
                long j28 = zzc3 + (j27 >> 32);
                zzd(bArr4, j28 & 4294967295L, 8);
                zzd(bArr4, (zzc4 + (j28 >> 32)) & 4294967295L, 12);
                return bArr4;
            }
            int min = Math.min(16, length - i3);
            System.arraycopy(bArr2, i3, bArr3, 0, min);
            bArr3[min] = 1;
            if (min != 16) {
                Arrays.fill(bArr3, min + 1, i2, (byte) 0);
            }
            long j29 = zzb5 * 5;
            long j30 = zzb4 * 5;
            long j31 = zzb3 * 5;
            long zzb6 = j6 + zzb(bArr3, 0, 0);
            long zzb7 = j3 + zzb(bArr3, 3, 2);
            long zzb8 = j2 + zzb(bArr3, 6, 4);
            long zzb9 = j4 + zzb(bArr3, 9, 6);
            long zzb10 = j5 + (zzb(bArr3, 12, 8) | (bArr3[16] << 24));
            long j32 = zzb7 * zzb;
            long j33 = zzb7 * zzb2;
            long j34 = zzb7 * zzb3;
            long j35 = zzb9 * zzb;
            long j36 = zzb7 * zzb4;
            long j37 = zzb10 * zzb;
            long j38 = (zzb6 * zzb) + (zzb7 * j29) + (zzb8 * j30) + (zzb9 * j31) + (zzb2 * 5 * zzb10);
            long j39 = (zzb6 * zzb2) + j32 + (zzb8 * j29) + (zzb9 * j30) + (j31 * zzb10) + (j38 >> 26);
            long j40 = (zzb6 * zzb3) + j33 + (zzb8 * zzb) + (zzb9 * j29) + (j30 * zzb10) + (j39 >> 26);
            long j41 = (zzb6 * zzb4) + j34 + (zzb8 * zzb2) + j35 + (zzb10 * j29) + (j40 >> 26);
            long j42 = (zzb6 * zzb5) + j36 + (zzb8 * zzb3) + (zzb9 * zzb2) + j37 + (j41 >> 26);
            long j43 = (j38 & 67108863) + ((j42 >> 26) * 5);
            j3 = (j39 & 67108863) + (j43 >> 26);
            i3 += 16;
            j2 = j40 & 67108863;
            j4 = j41 & 67108863;
            j5 = j42 & 67108863;
            i2 = 17;
            j6 = j43 & 67108863;
        }
    }

    private static long zzb(byte[] bArr, int i2, int i3) {
        return (zzc(bArr, i2) >> i3) & 67108863;
    }

    private static long zzc(byte[] bArr, int i2) {
        int i3 = bArr[i2] & 255;
        int i4 = bArr[i2 + 1] & 255;
        int i5 = bArr[i2 + 2] & 255;
        return (((bArr[i2 + 3] & 255) << 24) | (i4 << 8) | i3 | (i5 << 16)) & 4294967295L;
    }

    private static void zzd(byte[] bArr, long j2, int i2) {
        for (int i3 = 0; i3 < 4; i3++) {
            bArr[i2 + i3] = (byte) (255 & j2);
            j2 >>= 8;
        }
    }
}
