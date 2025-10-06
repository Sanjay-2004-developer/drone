package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
abstract class zzgzs {
    zzgzs() {
    }

    static final String zzd(ByteBuffer byteBuffer, int i2, int i3) throws zzgwy {
        if ((((byteBuffer.limit() - i2) - i3) | i2 | i3) < 0) {
            throw new ArrayIndexOutOfBoundsException(String.format("buffer limit=%d, index=%d, limit=%d", Integer.valueOf(byteBuffer.limit()), Integer.valueOf(i2), Integer.valueOf(i3)));
        }
        int i4 = i2 + i3;
        char[] cArr = new char[i3];
        int i5 = 0;
        while (i2 < i4) {
            byte b2 = byteBuffer.get(i2);
            if (!zzgzr.zzd(b2)) {
                break;
            }
            i2++;
            cArr[i5] = (char) b2;
            i5++;
        }
        int i6 = i5;
        while (i2 < i4) {
            int i7 = i2 + 1;
            byte b3 = byteBuffer.get(i2);
            if (zzgzr.zzd(b3)) {
                int i8 = i6 + 1;
                cArr[i6] = (char) b3;
                i2 = i7;
                while (true) {
                    i6 = i8;
                    if (i2 < i4) {
                        byte b4 = byteBuffer.get(i2);
                        if (zzgzr.zzd(b4)) {
                            i2++;
                            i8 = i6 + 1;
                            cArr[i6] = (char) b4;
                        }
                    }
                }
            } else if (zzgzr.zzf(b3)) {
                if (i7 >= i4) {
                    throw zzgwy.zzd();
                }
                zzgzr.zzc(b3, byteBuffer.get(i7), cArr, i6);
                i6++;
                i2 = i7 + 1;
            } else if (zzgzr.zze(b3)) {
                if (i7 >= i4 - 1) {
                    throw zzgwy.zzd();
                }
                int i9 = i7 + 1;
                zzgzr.zzb(b3, byteBuffer.get(i7), byteBuffer.get(i9), cArr, i6);
                i6++;
                i2 = i9 + 1;
            } else {
                if (i7 >= i4 - 2) {
                    throw zzgwy.zzd();
                }
                int i10 = i7 + 1;
                byte b5 = byteBuffer.get(i7);
                int i11 = i10 + 1;
                zzgzr.zza(b3, b5, byteBuffer.get(i10), byteBuffer.get(i11), cArr, i6);
                i6 += 2;
                i2 = i11 + 1;
            }
        }
        return new String(cArr, 0, i6);
    }

    abstract int zza(int i2, byte[] bArr, int i3, int i4);

    abstract String zzb(byte[] bArr, int i2, int i3) throws zzgwy;

    final boolean zzc(byte[] bArr, int i2, int i3) {
        return zza(0, bArr, i2, i3) == 0;
    }
}
