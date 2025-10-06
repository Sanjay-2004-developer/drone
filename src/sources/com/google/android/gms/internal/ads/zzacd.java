package com.google.android.gms.internal.ads;

import java.io.EOFException;
import java.io.IOException;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
public final class zzacd implements zzadk {
    private final byte[] zza = new byte[4096];

    @Override // com.google.android.gms.internal.ads.zzadk
    public final /* synthetic */ int zzf(zzt zztVar, int i2, boolean z) {
        return zzadi.zza(this, zztVar, i2, z);
    }

    @Override // com.google.android.gms.internal.ads.zzadk
    public final int zzg(zzt zztVar, int i2, boolean z, int i3) throws IOException {
        int zza = zztVar.zza(this.zza, 0, Math.min(4096, i2));
        if (zza != -1) {
            return zza;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // com.google.android.gms.internal.ads.zzadk
    public final void zzl(zzam zzamVar) {
    }

    @Override // com.google.android.gms.internal.ads.zzadk
    public final /* synthetic */ void zzr(zzfj zzfjVar, int i2) {
        zzadi.zzb(this, zzfjVar, i2);
    }

    @Override // com.google.android.gms.internal.ads.zzadk
    public final void zzs(zzfj zzfjVar, int i2, int i3) {
        zzfjVar.zzH(i2);
    }

    @Override // com.google.android.gms.internal.ads.zzadk
    public final void zzt(long j2, int i2, int i3, int i4, zzadj zzadjVar) {
    }
}
