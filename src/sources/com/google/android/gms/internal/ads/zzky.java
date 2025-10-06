package com.google.android.gms.internal.ads;

import com.mbridge.msdk.playercommon.exoplayer2.C7963C;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
public final class zzky {
    private long zza;
    private float zzb;
    private long zzc;

    public zzky() {
        this.zza = C7963C.TIME_UNSET;
        this.zzb = -3.4028235E38f;
        this.zzc = C7963C.TIME_UNSET;
    }

    /* synthetic */ zzky(zzla zzlaVar, zzkx zzkxVar) {
        this.zza = zzlaVar.zza;
        this.zzb = zzlaVar.zzb;
        this.zzc = zzlaVar.zzc;
    }

    public final zzky zzd(long j2) {
        boolean z = true;
        if (j2 < 0) {
            if (j2 == C7963C.TIME_UNSET) {
                j2 = -9223372036854775807L;
            } else {
                z = false;
            }
        }
        zzef.zzd(z);
        this.zzc = j2;
        return this;
    }

    public final zzky zze(long j2) {
        this.zza = j2;
        return this;
    }

    public final zzky zzf(float f2) {
        boolean z = true;
        if (f2 <= 0.0f && f2 != -3.4028235E38f) {
            z = false;
        }
        zzef.zzd(z);
        this.zzb = f2;
        return this;
    }

    public final zzla zzg() {
        return new zzla(this, null);
    }
}
