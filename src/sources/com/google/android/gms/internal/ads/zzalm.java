package com.google.android.gms.internal.ads;

import com.mbridge.msdk.playercommon.exoplayer2.C7963C;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
public final class zzalm {
    public static int zza(byte[] bArr, int i2, int i3) {
        while (i2 < i3 && bArr[i2] != 71) {
            i2++;
        }
        return i2;
    }

    public static long zzb(zzfj zzfjVar, int i2, int i3) {
        zzfjVar.zzG(i2);
        if (zzfjVar.zza() < 5) {
            return C7963C.TIME_UNSET;
        }
        int zzf = zzfjVar.zzf();
        if ((8388608 & zzf) != 0 || ((zzf >> 8) & 8191) != i3 || (zzf & 32) == 0 || zzfjVar.zzl() < 7 || zzfjVar.zza() < 7 || (zzfjVar.zzl() & 16) != 16) {
            return C7963C.TIME_UNSET;
        }
        byte[] bArr = new byte[6];
        zzfjVar.zzC(bArr, 0, 6);
        long j2 = bArr[0];
        long j3 = bArr[1];
        long j4 = bArr[2];
        long j5 = bArr[3] & 255;
        return ((j2 & 255) << 25) | ((j3 & 255) << 17) | ((j4 & 255) << 9) | (j5 + j5) | ((bArr[4] & 255) >> 7);
    }
}
