package com.google.android.gms.internal.ads;

import java.io.EOFException;
import java.io.IOException;
import org.checkerframework.dataflow.qual.Pure;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
public final class zzaci {
    public static int zza(zzacf zzacfVar, byte[] bArr, int i2, int i3) throws IOException {
        int i4 = 0;
        while (i4 < i3) {
            int zzb = zzacfVar.zzb(bArr, i2 + i4, i3 - i4);
            if (zzb == -1) {
                break;
            }
            i4 += zzb;
        }
        return i4;
    }

    @Pure
    public static void zzb(boolean z, String str) throws zzcf {
        if (!z) {
            throw zzcf.zza(str, null);
        }
    }

    public static boolean zzc(zzacf zzacfVar, byte[] bArr, int i2, int i3, boolean z) throws IOException {
        try {
            return zzacfVar.zzm(bArr, 0, i3, z);
        } catch (EOFException e2) {
            if (z) {
                return false;
            }
            throw e2;
        }
    }

    public static boolean zzd(zzacf zzacfVar, byte[] bArr, int i2, int i3) throws IOException {
        try {
            ((zzabu) zzacfVar).zzn(bArr, i2, i3, false);
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }

    public static boolean zze(zzacf zzacfVar, int i2) throws IOException {
        try {
            ((zzabu) zzacfVar).zzo(i2, false);
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }
}
