package com.google.android.gms.internal.ads;

import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
public final class zzfq {
    private long zza;
    private long zzb;
    private long zzc;
    private final ThreadLocal zzd = new ThreadLocal();

    public zzfq(long j2) {
        zzf(0L);
    }

    public final synchronized long zza(long j2) {
        if (!zzg()) {
            long j3 = this.zza;
            if (j3 == 9223372036854775806L) {
                Long l2 = (Long) this.zzd.get();
                l2.getClass();
                j3 = l2.longValue();
            }
            this.zzb = j3 - j2;
            notifyAll();
        }
        this.zzc = j2;
        return j2 + this.zzb;
    }

    public final synchronized long zzb(long j2) {
        if (j2 == C7963C.TIME_UNSET) {
            return C7963C.TIME_UNSET;
        }
        long j3 = this.zzc;
        if (j3 != C7963C.TIME_UNSET) {
            long j4 = (j3 * 90000) / 1000000;
            long j5 = (IjkMediaMeta.AV_CH_WIDE_RIGHT + j4) / IjkMediaMeta.AV_CH_SURROUND_DIRECT_LEFT;
            long j6 = (((-1) + j5) * IjkMediaMeta.AV_CH_SURROUND_DIRECT_LEFT) + j2;
            j2 += j5 * IjkMediaMeta.AV_CH_SURROUND_DIRECT_LEFT;
            if (Math.abs(j6 - j4) < Math.abs(j2 - j4)) {
                j2 = j6;
            }
        }
        return zza((j2 * 1000000) / 90000);
    }

    public final synchronized long zzc() {
        long j2 = this.zza;
        return (j2 == Long.MAX_VALUE || j2 == 9223372036854775806L) ? C7963C.TIME_UNSET : j2;
    }

    public final synchronized long zzd() {
        long j2;
        j2 = this.zzc;
        return j2 != C7963C.TIME_UNSET ? j2 + this.zzb : zzc();
    }

    public final synchronized long zze() {
        return this.zzb;
    }

    public final synchronized void zzf(long j2) {
        this.zza = j2;
        this.zzb = j2 == Long.MAX_VALUE ? 0L : -9223372036854775807L;
        this.zzc = C7963C.TIME_UNSET;
    }

    public final synchronized boolean zzg() {
        return this.zzb != C7963C.TIME_UNSET;
    }
}
