package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.util.Base64;
import java.io.IOException;
import java.net.URLDecoder;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
public final class zzgo extends zzgk {
    private zzgv zza;
    private byte[] zzb;
    private int zzc;
    private int zzd;

    public zzgo() {
        super(false);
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
        byte[] bArr2 = this.zzb;
        int i5 = zzfs.zza;
        System.arraycopy(bArr2, this.zzc, bArr, i2, min);
        this.zzc += min;
        this.zzd -= min;
        zzg(min);
        return min;
    }

    @Override // com.google.android.gms.internal.ads.zzgq
    public final long zzb(zzgv zzgvVar) throws IOException {
        zzi(zzgvVar);
        this.zza = zzgvVar;
        Uri normalizeScheme = zzgvVar.zza.normalizeScheme();
        String scheme = normalizeScheme.getScheme();
        zzef.zze("data".equals(scheme), "Unsupported scheme: ".concat(String.valueOf(scheme)));
        String schemeSpecificPart = normalizeScheme.getSchemeSpecificPart();
        int i2 = zzfs.zza;
        String[] split = schemeSpecificPart.split(",", -1);
        if (split.length != 2) {
            throw zzcf.zzb("Unexpected URI format: ".concat(String.valueOf(String.valueOf(normalizeScheme))), null);
        }
        String str = split[1];
        if (split[0].contains(";base64")) {
            try {
                this.zzb = Base64.decode(str, 0);
            } catch (IllegalArgumentException e2) {
                throw zzcf.zzb("Error while parsing Base64 encoded string: ".concat(String.valueOf(str)), e2);
            }
        } else {
            this.zzb = URLDecoder.decode(str, zzftl.zza.name()).getBytes(zzftl.zzc);
        }
        long j2 = zzgvVar.zzf;
        int length = this.zzb.length;
        if (j2 > length) {
            this.zzb = null;
            throw new zzgr(2008);
        }
        int i3 = (int) j2;
        this.zzc = i3;
        int i4 = length - i3;
        this.zzd = i4;
        long j3 = zzgvVar.zzg;
        if (j3 != -1) {
            this.zzd = (int) Math.min(i4, j3);
        }
        zzj(zzgvVar);
        long j4 = zzgvVar.zzg;
        return j4 != -1 ? j4 : this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzgq
    public final Uri zzc() {
        zzgv zzgvVar = this.zza;
        if (zzgvVar != null) {
            return zzgvVar.zza;
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzgq
    public final void zzd() {
        if (this.zzb != null) {
            this.zzb = null;
            zzh();
        }
        this.zza = null;
    }
}
