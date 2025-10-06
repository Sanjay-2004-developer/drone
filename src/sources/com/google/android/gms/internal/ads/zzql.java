package com.google.android.gms.internal.ads;

import android.media.AudioTrack;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
final class zzql {
    public final zzam zza;
    public final int zzb;
    public final int zzc;
    public final int zzd;
    public final int zze;
    public final int zzf;
    public final int zzg;
    public final int zzh;
    public final zzdv zzi;
    public final boolean zzj = false;
    public final boolean zzk = false;
    public final boolean zzl = false;

    public zzql(zzam zzamVar, int i2, int i3, int i4, int i5, int i6, int i7, int i8, zzdv zzdvVar, boolean z, boolean z2, boolean z3) {
        this.zza = zzamVar;
        this.zzb = i2;
        this.zzc = i3;
        this.zzd = i4;
        this.zze = i5;
        this.zzf = i6;
        this.zzg = i7;
        this.zzh = i8;
        this.zzi = zzdvVar;
    }

    public final AudioTrack zza(zzk zzkVar, int i2) throws zzpr {
        AudioTrack audioTrack;
        try {
            if (zzfs.zza >= 29) {
                audioTrack = new AudioTrack.Builder().setAudioAttributes(zzkVar.zza().zza).setAudioFormat(zzfs.zzv(this.zze, this.zzf, this.zzg)).setTransferMode(1).setBufferSizeInBytes(this.zzh).setSessionId(i2).setOffloadedPlayback(this.zzc == 1).build();
            } else if (zzfs.zza >= 21) {
                audioTrack = new AudioTrack(zzkVar.zza().zza, zzfs.zzv(this.zze, this.zzf, this.zzg), this.zzh, 1, i2);
            } else {
                int i3 = zzkVar.zzc;
                audioTrack = i2 == 0 ? new AudioTrack(3, this.zze, this.zzf, this.zzg, this.zzh, 1) : new AudioTrack(3, this.zze, this.zzf, this.zzg, this.zzh, 1, i2);
            }
            int state = audioTrack.getState();
            if (state == 1) {
                return audioTrack;
            }
            try {
                audioTrack.release();
            } catch (Exception unused) {
            }
            throw new zzpr(state, this.zze, this.zzf, this.zzh, this.zza, zzc(), null);
        } catch (IllegalArgumentException | UnsupportedOperationException e2) {
            throw new zzpr(0, this.zze, this.zzf, this.zzh, this.zza, zzc(), e2);
        }
    }

    public final zzpp zzb() {
        boolean z = this.zzc == 1;
        return new zzpp(this.zzg, this.zze, this.zzf, false, z, this.zzh);
    }

    public final boolean zzc() {
        return this.zzc == 1;
    }
}
