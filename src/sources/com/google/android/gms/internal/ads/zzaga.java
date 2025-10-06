package com.google.android.gms.internal.ads;

import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Locale;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
public final class zzaga {
    public static final zzafy zza = new zzafy() { // from class: com.google.android.gms.internal.ads.zzafx
    };

    /* JADX WARN: Removed duplicated region for block: B:6:0x00ac A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x00ad  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.google.android.gms.internal.ads.zzcb zza(byte[] r11, int r12, com.google.android.gms.internal.ads.zzafy r13, com.google.android.gms.internal.ads.zzafb r14) {
        /*
            Method dump skipped, instructions count: 278
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzaga.zza(byte[], int, com.google.android.gms.internal.ads.zzafy, com.google.android.gms.internal.ads.zzafb):com.google.android.gms.internal.ads.zzcb");
    }

    private static int zzb(int i2) {
        return (i2 == 0 || i2 == 3) ? 1 : 2;
    }

    private static int zzc(byte[] bArr, int i2, int i3) {
        int zzd = zzd(bArr, i2);
        if (i3 == 0 || i3 == 3) {
            return zzd;
        }
        while (true) {
            int length = bArr.length;
            if (zzd >= length - 1) {
                return length;
            }
            int i4 = zzd + 1;
            if ((zzd - i2) % 2 == 0 && bArr[i4] == 0) {
                return zzd;
            }
            zzd = zzd(bArr, i4);
        }
    }

    private static int zzd(byte[] bArr, int i2) {
        while (true) {
            int length = bArr.length;
            if (i2 >= length) {
                return length;
            }
            if (bArr[i2] == 0) {
                return i2;
            }
            i2++;
        }
    }

    private static int zze(zzfj zzfjVar, int i2) {
        byte[] zzI = zzfjVar.zzI();
        int zzc = zzfjVar.zzc();
        int i3 = zzc;
        while (true) {
            int i4 = i3 + 1;
            if (i4 >= zzc + i2) {
                return i2;
            }
            if ((zzI[i3] & 255) == 255 && zzI[i4] == 0) {
                System.arraycopy(zzI, i3 + 2, zzI, i4, (i2 - (i3 - zzc)) - 2);
                i2--;
            }
            i3 = i4;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:204:0x026e, code lost:
    
        if (r9 == 67) goto L139;
     */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0484  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x04e0  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x04f7 A[Catch: all -> 0x051c, TRY_LEAVE, TryCatch #1 {all -> 0x051c, blocks: (B:57:0x04f7, B:96:0x0219, B:107:0x0270, B:109:0x0282, B:113:0x02c7, B:115:0x02a4, B:117:0x02bd, B:129:0x0309, B:136:0x0350, B:139:0x0385, B:142:0x0396, B:143:0x039e, B:145:0x03a4, B:148:0x03ab, B:153:0x03af, B:160:0x03d1, B:163:0x03fc, B:165:0x0406, B:167:0x0439, B:168:0x0445, B:170:0x044b, B:173:0x0452, B:178:0x0456, B:181:0x046b, B:192:0x0496, B:194:0x04c0, B:196:0x04cf, B:197:0x04e6), top: B:46:0x00f4 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static com.google.android.gms.internal.ads.zzagb zzf(int r35, com.google.android.gms.internal.ads.zzfj r36, boolean r37, int r38, com.google.android.gms.internal.ads.zzafy r39) {
        /*
            Method dump skipped, instructions count: 1338
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzaga.zzf(int, com.google.android.gms.internal.ads.zzfj, boolean, int, com.google.android.gms.internal.ads.zzafy):com.google.android.gms.internal.ads.zzagb");
    }

    private static zzfwu zzg(byte[] bArr, int i2, int i3) {
        if (i3 >= bArr.length) {
            return zzfwu.zzm("");
        }
        zzfwr zzfwrVar = new zzfwr();
        int zzc = zzc(bArr, i3, i2);
        while (i3 < zzc) {
            zzfwrVar.zzf(new String(bArr, i3, zzc - i3, zzj(i2)));
            i3 = zzb(i2) + zzc;
            zzc = zzc(bArr, i3, i2);
        }
        zzfwu zzi = zzfwrVar.zzi();
        return zzi.isEmpty() ? zzfwu.zzm("") : zzi;
    }

    private static String zzh(byte[] bArr, int i2, int i3, Charset charset) {
        return (i3 <= i2 || i3 > bArr.length) ? "" : new String(bArr, i2, i3 - i2, charset);
    }

    private static String zzi(int i2, int i3, int i4, int i5, int i6) {
        return i2 == 2 ? String.format(Locale.US, "%c%c%c", Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5)) : String.format(Locale.US, "%c%c%c%c", Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6));
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0045, code lost:
    
        r4 = false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static boolean zzk(com.google.android.gms.internal.ads.zzfj r21, int r22, int r23, boolean r24) {
        /*
            r1 = r21
            r0 = r22
            int r2 = r21.zzc()
        L8:
            int r3 = r21.zza()     // Catch: java.lang.Throwable -> La5
            r4 = 1
            r5 = r23
            if (r3 < r5) goto La1
            r3 = 3
            r6 = 0
            if (r0 < r3) goto L22
            int r7 = r21.zzf()     // Catch: java.lang.Throwable -> La5
            long r8 = r21.zzt()     // Catch: java.lang.Throwable -> La5
            int r10 = r21.zzp()     // Catch: java.lang.Throwable -> La5
            goto L2c
        L22:
            int r7 = r21.zzn()     // Catch: java.lang.Throwable -> La5
            int r8 = r21.zzn()     // Catch: java.lang.Throwable -> La5
            long r8 = (long) r8     // Catch: java.lang.Throwable -> La5
            r10 = 0
        L2c:
            r11 = 0
            if (r7 != 0) goto L38
            int r7 = (r8 > r11 ? 1 : (r8 == r11 ? 0 : -1))
            if (r7 != 0) goto L38
            if (r10 != 0) goto L38
            goto La1
        L38:
            r7 = 4
            if (r0 != r7) goto L67
            if (r24 != 0) goto L67
            r13 = 8421504(0x808080, double:4.160776E-317)
            long r13 = r13 & r8
            int r15 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
            if (r15 == 0) goto L47
        L45:
            r4 = 0
            goto La1
        L47:
            r11 = 255(0xff, double:1.26E-321)
            long r13 = r8 & r11
            r15 = 8
            long r15 = r8 >> r15
            r17 = 16
            long r17 = r8 >> r17
            r19 = 24
            long r8 = r8 >> r19
            long r15 = r15 & r11
            long r11 = r17 & r11
            r17 = 7
            long r15 = r15 << r17
            long r13 = r13 | r15
            r15 = 14
            long r11 = r11 << r15
            long r11 = r11 | r13
            r13 = 21
            long r8 = r8 << r13
            long r8 = r8 | r11
        L67:
            if (r0 != r7) goto L77
            r3 = r10 & 64
            if (r3 == 0) goto L6e
            goto L6f
        L6e:
            r4 = 0
        L6f:
            r3 = r10 & 1
            r20 = r4
            r4 = r3
            r3 = r20
            goto L87
        L77:
            if (r0 != r3) goto L85
            r3 = r10 & 32
            if (r3 == 0) goto L7f
            r3 = 1
            goto L80
        L7f:
            r3 = 0
        L80:
            r7 = r10 & 128(0x80, float:1.794E-43)
            if (r7 == 0) goto L86
            goto L87
        L85:
            r3 = 0
        L86:
            r4 = 0
        L87:
            if (r4 == 0) goto L8b
            int r3 = r3 + 4
        L8b:
            long r3 = (long) r3     // Catch: java.lang.Throwable -> La5
            int r7 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
            if (r7 >= 0) goto L91
            goto L45
        L91:
            int r3 = r21.zza()     // Catch: java.lang.Throwable -> La5
            long r3 = (long) r3     // Catch: java.lang.Throwable -> La5
            int r7 = (r3 > r8 ? 1 : (r3 == r8 ? 0 : -1))
            if (r7 >= 0) goto L9b
            goto L45
        L9b:
            int r3 = (int) r8     // Catch: java.lang.Throwable -> La5
            r1.zzH(r3)     // Catch: java.lang.Throwable -> La5
            goto L8
        La1:
            r1.zzG(r2)
            return r4
        La5:
            r0 = move-exception
            r1.zzG(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzaga.zzk(com.google.android.gms.internal.ads.zzfj, int, int, boolean):boolean");
    }

    private static byte[] zzl(byte[] bArr, int i2, int i3) {
        return i3 <= i2 ? zzfs.zzf : Arrays.copyOfRange(bArr, i2, i3);
    }

    private static Charset zzj(int i2) {
        return i2 != 1 ? i2 != 2 ? i2 != 3 ? zzftl.zzb : zzftl.zzc : zzftl.zzd : zzftl.zzf;
    }
}
