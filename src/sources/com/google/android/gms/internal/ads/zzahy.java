package com.google.android.gms.internal.ads;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.p382ts.PsExtractor;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
final class zzahy implements zzahv {
    private final zzfj zza;
    private final int zzb;
    private final int zzc;
    private int zzd;
    private int zze;

    public zzahy(zzahr zzahrVar) {
        zzfj zzfjVar = zzahrVar.zza;
        this.zza = zzfjVar;
        zzfjVar.zzG(12);
        this.zzc = zzfjVar.zzo() & 255;
        this.zzb = zzfjVar.zzo();
    }

    @Override // com.google.android.gms.internal.ads.zzahv
    public final int zza() {
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.zzahv
    public final int zzb() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzahv
    public final int zzc() {
        int i2 = this.zzc;
        if (i2 == 8) {
            return this.zza.zzl();
        }
        if (i2 == 16) {
            return this.zza.zzp();
        }
        int i3 = this.zzd;
        this.zzd = i3 + 1;
        if (i3 % 2 != 0) {
            return this.zze & 15;
        }
        int zzl = this.zza.zzl();
        this.zze = zzl;
        return (zzl & PsExtractor.VIDEO_STREAM_MASK) >> 4;
    }
}
