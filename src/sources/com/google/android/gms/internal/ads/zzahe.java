package com.google.android.gms.internal.ads;

import java.io.IOException;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
final class zzahe {
    private final zzfj zza = new zzfj(8);
    private int zzb;

    private final long zzb(zzacf zzacfVar) throws IOException {
        int i2;
        zzabu zzabuVar = (zzabu) zzacfVar;
        int i3 = 0;
        zzabuVar.zzm(this.zza.zzI(), 0, 1, false);
        int i4 = this.zza.zzI()[0] & 255;
        if (i4 == 0) {
            return Long.MIN_VALUE;
        }
        int i5 = 128;
        int i6 = 0;
        while (true) {
            i2 = i6 + 1;
            if ((i4 & i5) != 0) {
                break;
            }
            i5 >>= 1;
            i6 = i2;
        }
        int i7 = i4 & (~i5);
        zzabuVar.zzm(this.zza.zzI(), 1, i6, false);
        while (i3 < i6) {
            i3++;
            i7 = (this.zza.zzI()[i3] & 255) + (i7 << 8);
        }
        this.zzb += i2;
        return i7;
    }

    public final boolean zza(zzacf zzacfVar) throws IOException {
        long zzd = zzacfVar.zzd();
        long j2 = 1024;
        if (zzd != -1 && zzd <= 1024) {
            j2 = zzd;
        }
        zzabu zzabuVar = (zzabu) zzacfVar;
        zzabuVar.zzm(this.zza.zzI(), 0, 4, false);
        long zzt = this.zza.zzt();
        this.zzb = 4;
        while (zzt != 440786851) {
            int i2 = (int) j2;
            int i3 = this.zzb + 1;
            this.zzb = i3;
            if (i3 == i2) {
                return false;
            }
            zzabuVar.zzm(this.zza.zzI(), 0, 1, false);
            zzt = ((zzt << 8) & (-256)) | (this.zza.zzI()[0] & 255);
        }
        long zzb = zzb(zzacfVar);
        long j3 = this.zzb;
        if (zzb != Long.MIN_VALUE) {
            long j4 = j3 + zzb;
            if (zzd == -1 || j4 < zzd) {
                while (true) {
                    long j5 = this.zzb;
                    if (j5 < j4) {
                        if (zzb(zzacfVar) == Long.MIN_VALUE) {
                            return false;
                        }
                        long zzb2 = zzb(zzacfVar);
                        if (zzb2 < 0) {
                            return false;
                        }
                        if (zzb2 != 0) {
                            int i4 = (int) zzb2;
                            zzabuVar.zzl(i4, false);
                            this.zzb += i4;
                        }
                    } else if (j5 == j4) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
