package com.google.android.gms.internal.ads;

import android.net.Uri;
import java.io.IOException;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
final class zzcfw implements zzgq {
    private final zzgq zza;
    private final long zzb;
    private final zzgq zzc;
    private long zzd;
    private Uri zze;

    zzcfw(zzgq zzgqVar, int i2, zzgq zzgqVar2) {
        this.zza = zzgqVar;
        this.zzb = i2;
        this.zzc = zzgqVar2;
    }

    @Override // com.google.android.gms.internal.ads.zzt
    public final int zza(byte[] bArr, int i2, int i3) throws IOException {
        int i4;
        long j2 = this.zzd;
        long j3 = this.zzb;
        if (j2 < j3) {
            int zza = this.zza.zza(bArr, i2, (int) Math.min(i3, j3 - j2));
            long j4 = this.zzd + zza;
            this.zzd = j4;
            i4 = zza;
            j2 = j4;
        } else {
            i4 = 0;
        }
        if (j2 < this.zzb) {
            return i4;
        }
        int zza2 = this.zzc.zza(bArr, i2 + i4, i3 - i4);
        int i5 = i4 + zza2;
        this.zzd += zza2;
        return i5;
    }

    @Override // com.google.android.gms.internal.ads.zzgq
    public final long zzb(zzgv zzgvVar) throws IOException {
        zzgv zzgvVar2;
        this.zze = zzgvVar.zza;
        long j2 = this.zzb;
        long j3 = zzgvVar.zzf;
        zzgv zzgvVar3 = null;
        if (j3 >= j2) {
            zzgvVar2 = null;
        } else {
            long j4 = zzgvVar.zzg;
            long j5 = j2 - j3;
            if (j4 != -1) {
                j5 = Math.min(j4, j5);
            }
            zzgvVar2 = new zzgv(zzgvVar.zza, null, j3, j3, j5, null, 0);
        }
        long j6 = zzgvVar.zzg;
        if (j6 == -1 || zzgvVar.zzf + j6 > this.zzb) {
            long max = Math.max(this.zzb, zzgvVar.zzf);
            long j7 = zzgvVar.zzg;
            zzgvVar3 = new zzgv(zzgvVar.zza, null, max, max, j7 != -1 ? Math.min(j7, (zzgvVar.zzf + j7) - this.zzb) : -1L, null, 0);
        }
        long zzb = zzgvVar2 != null ? this.zza.zzb(zzgvVar2) : 0L;
        long zzb2 = zzgvVar3 != null ? this.zzc.zzb(zzgvVar3) : 0L;
        this.zzd = zzgvVar.zzf;
        if (zzb == -1 || zzb2 == -1) {
            return -1L;
        }
        return zzb + zzb2;
    }

    @Override // com.google.android.gms.internal.ads.zzgq
    public final Uri zzc() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.ads.zzgq
    public final void zzd() throws IOException {
        this.zza.zzd();
        this.zzc.zzd();
    }

    @Override // com.google.android.gms.internal.ads.zzgq
    public final Map zze() {
        return zzfwx.zzd();
    }

    @Override // com.google.android.gms.internal.ads.zzgq
    public final void zzf(zzhs zzhsVar) {
    }
}
