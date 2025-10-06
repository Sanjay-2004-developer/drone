package com.google.android.gms.internal.ads;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
final class zzgzt extends zzgzs {
    zzgzt() {
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001c, code lost:
    
        if (r13[r14] <= (-65)) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0047, code lost:
    
        if (r13[r14] <= (-65)) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0080, code lost:
    
        if (r13[r14] <= (-65)) goto L11;
     */
    @Override // com.google.android.gms.internal.ads.zzgzs
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final int zza(int r12, byte[] r13, int r14, int r15) {
        /*
            Method dump skipped, instructions count: 242
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzgzt.zza(int, byte[], int, int):int");
    }

    @Override // com.google.android.gms.internal.ads.zzgzs
    final String zzb(byte[] bArr, int i2, int i3) throws zzgwy {
        int length = bArr.length;
        if ((((length - i2) - i3) | i2 | i3) < 0) {
            throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(length), Integer.valueOf(i2), Integer.valueOf(i3)));
        }
        int i4 = i2 + i3;
        char[] cArr = new char[i3];
        int i5 = 0;
        while (i2 < i4) {
            byte b2 = bArr[i2];
            if (!zzgzr.zzd(b2)) {
                break;
            }
            i2++;
            cArr[i5] = (char) b2;
            i5++;
        }
        while (i2 < i4) {
            int i6 = i2 + 1;
            byte b3 = bArr[i2];
            if (zzgzr.zzd(b3)) {
                int i7 = i5 + 1;
                cArr[i5] = (char) b3;
                i2 = i6;
                while (true) {
                    i5 = i7;
                    if (i2 < i4) {
                        byte b4 = bArr[i2];
                        if (zzgzr.zzd(b4)) {
                            i2++;
                            i7 = i5 + 1;
                            cArr[i5] = (char) b4;
                        }
                    }
                }
            } else if (zzgzr.zzf(b3)) {
                if (i6 >= i4) {
                    throw zzgwy.zzd();
                }
                zzgzr.zzc(b3, bArr[i6], cArr, i5);
                i5++;
                i2 = i6 + 1;
            } else if (zzgzr.zze(b3)) {
                if (i6 >= i4 - 1) {
                    throw zzgwy.zzd();
                }
                int i8 = i6 + 1;
                zzgzr.zzb(b3, bArr[i6], bArr[i8], cArr, i5);
                i5++;
                i2 = i8 + 1;
            } else {
                if (i6 >= i4 - 2) {
                    throw zzgwy.zzd();
                }
                int i9 = i6 + 1;
                byte b5 = bArr[i6];
                int i10 = i9 + 1;
                zzgzr.zza(b3, b5, bArr[i9], bArr[i10], cArr, i5);
                i5 += 2;
                i2 = i10 + 1;
            }
        }
        return new String(cArr, 0, i5);
    }
}
