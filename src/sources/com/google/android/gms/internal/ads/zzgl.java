package com.google.android.gms.internal.ads;

import android.net.Uri;
import java.io.IOException;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
public final class zzgl extends zzgk {
    private final byte[] zza;
    private Uri zzb;
    private int zzc;
    private int zzd;
    private boolean zze;

    public zzgl(byte[] bArr) {
        super(false);
        zzef.zzd(bArr.length > 0);
        this.zza = bArr;
    }

    @Override // com.google.android.gms.internal.ads.zzt
    public final int zza(byte[] bArr, int i2, int i3) {
        if (i3 == 0) {
            return 0;
        }
        int i4 = this.zzd;
        if (i4 == 0) {
            return -1;
        }
        int min = Math.min(i3, i4);
        System.arraycopy(this.zza, this.zzc, bArr, i2, min);
        this.zzc += min;
        this.zzd -= min;
        zzg(min);
        return min;
    }

    @Override // com.google.android.gms.internal.ads.zzgq
    public final long zzb(zzgv zzgvVar) throws IOException {
        this.zzb = zzgvVar.zza;
        zzi(zzgvVar);
        long j2 = zzgvVar.zzf;
        int length = this.zza.length;
        if (j2 > length) {
            throw new zzgr(2008);
        }
        int i2 = (int) j2;
        this.zzc = i2;
        int i3 = length - i2;
        this.zzd = i3;
        long j3 = zzgvVar.zzg;
        if (j3 != -1) {
            this.zzd = (int) Math.min(i3, j3);
        }
        this.zze = true;
        zzj(zzgvVar);
        long j4 = zzgvVar.zzg;
        return j4 != -1 ? j4 : this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzgq
    public final Uri zzc() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzgq
    public final void zzd() {
        if (this.zze) {
            this.zze = false;
            zzh();
        }
        this.zzb = null;
    }
}
