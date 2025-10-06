package com.google.android.gms.internal.ads;

import java.io.IOException;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
public final class zzadl {
    private final byte[] zza = new byte[10];
    private boolean zzb;
    private int zzc;
    private long zzd;
    private int zze;
    private int zzf;
    private int zzg;

    public final void zza(zzadk zzadkVar, zzadj zzadjVar) {
        if (this.zzc > 0) {
            zzadkVar.zzt(this.zzd, this.zze, this.zzf, this.zzg, zzadjVar);
            this.zzc = 0;
        }
    }

    public final void zzb() {
        this.zzb = false;
        this.zzc = 0;
    }

    public final void zzd(zzacf zzacfVar) throws IOException {
        if (this.zzb) {
            return;
        }
        zzacfVar.zzh(this.zza, 0, 10);
        zzacfVar.zzj();
        byte[] bArr = this.zza;
        int i2 = zzabf.zza;
        if (bArr[4] == -8 && bArr[5] == 114 && bArr[6] == 111 && (bArr[7] & 254) == 186) {
            this.zzb = true;
        }
    }

    public final void zzc(zzadk zzadkVar, long j2, int i2, int i3, int i4, zzadj zzadjVar) {
        if (this.zzg > i3 + i4) {
            throw new IllegalStateException("TrueHD chunk samples must be contiguous in the sample queue.");
        }
        if (this.zzb) {
            int i5 = this.zzc;
            int i6 = i5 + 1;
            this.zzc = i6;
            if (i5 == 0) {
                this.zzd = j2;
                this.zze = i2;
                this.zzf = 0;
            }
            this.zzf += i3;
            this.zzg = i4;
            if (i6 >= 16) {
                zza(zzadkVar, zzadjVar);
            }
        }
    }
}
