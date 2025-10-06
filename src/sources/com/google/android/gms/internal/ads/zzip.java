package com.google.android.gms.internal.ads;

import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
public final class zzip implements zzkw {
    private final zzyn zzb;
    private final long zzc;
    private final long zzd;
    private final long zze;
    private final long zzf;
    private final long zzg;
    private int zzh;
    private boolean zzi;

    public zzip() {
        zzyn zzynVar = new zzyn(true, 65536);
        zzj(2500, 0, "bufferForPlaybackMs", "0");
        zzj(5000, 0, "bufferForPlaybackAfterRebufferMs", "0");
        zzj(50000, 2500, "minBufferMs", "bufferForPlaybackMs");
        zzj(50000, 5000, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        zzj(50000, 50000, "maxBufferMs", "minBufferMs");
        zzj(0, 0, "backBufferDurationMs", "0");
        this.zzb = zzynVar;
        this.zzc = zzfs.zzq(50000L);
        this.zzd = zzfs.zzq(50000L);
        this.zze = zzfs.zzq(2500L);
        this.zzf = zzfs.zzq(DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
        this.zzh = C7963C.DEFAULT_VIDEO_BUFFER_SIZE;
        this.zzg = zzfs.zzq(0L);
    }

    private static void zzj(int i2, int i3, String str, String str2) {
        zzef.zze(i2 >= i3, str + " cannot be less than " + str2);
    }

    private final void zzk(boolean z) {
        this.zzh = C7963C.DEFAULT_VIDEO_BUFFER_SIZE;
        this.zzi = false;
        if (z) {
            this.zzb.zze();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzkw
    public final long zza() {
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.ads.zzkw
    public final void zzb() {
        zzk(false);
    }

    @Override // com.google.android.gms.internal.ads.zzkw
    public final void zzc() {
        zzk(true);
    }

    @Override // com.google.android.gms.internal.ads.zzkw
    public final void zzd() {
        zzk(true);
    }

    @Override // com.google.android.gms.internal.ads.zzkw
    public final void zze(zzda zzdaVar, zzuk zzukVar, zzlz[] zzlzVarArr, zzwl zzwlVar, zzxy[] zzxyVarArr) {
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int length = zzlzVarArr.length;
            int i4 = C7963C.DEFAULT_VIDEO_BUFFER_SIZE;
            if (i2 >= 2) {
                int max = Math.max(C7963C.DEFAULT_VIDEO_BUFFER_SIZE, i3);
                this.zzh = max;
                this.zzb.zzf(max);
                return;
            } else {
                if (zzxyVarArr[i2] != null) {
                    if (zzlzVarArr[i2].zzb() != 1) {
                        i4 = 131072000;
                    }
                    i3 += i4;
                }
                i2++;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzkw
    public final boolean zzf() {
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzkw
    public final boolean zzg(long j2, long j3, float f2) {
        int zza = this.zzb.zza();
        int i2 = this.zzh;
        long j4 = this.zzc;
        if (f2 > 1.0f) {
            j4 = Math.min(zzfs.zzo(j4, f2), this.zzd);
        }
        if (j3 < Math.max(j4, 500000L)) {
            boolean z = zza < i2;
            this.zzi = z;
            if (!z && j3 < 500000) {
                zzez.zzf("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
            }
        } else if (j3 >= this.zzd || zza >= i2) {
            this.zzi = false;
        }
        return this.zzi;
    }

    @Override // com.google.android.gms.internal.ads.zzkw
    public final boolean zzh(zzda zzdaVar, zzuk zzukVar, long j2, float f2, boolean z, long j3) {
        long zzp = zzfs.zzp(j2, f2);
        long j4 = z ? this.zzf : this.zze;
        if (j3 != C7963C.TIME_UNSET) {
            j4 = Math.min(j3 / 2, j4);
        }
        return j4 <= 0 || zzp >= j4 || this.zzb.zza() >= this.zzh;
    }

    @Override // com.google.android.gms.internal.ads.zzkw
    public final zzyn zzi() {
        return this.zzb;
    }
}
