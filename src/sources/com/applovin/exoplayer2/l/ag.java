package com.applovin.exoplayer2.l;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* loaded from: classes.dex */
public final class ag {
    private long CD;
    private long acS;
    private long acT;
    private final ThreadLocal<Long> acU = new ThreadLocal<>();

    public ag(long j2) {
        aI(j2);
    }

    public synchronized long pS() {
        long j2;
        j2 = this.CD;
        if (j2 == Long.MAX_VALUE || j2 == 9223372036854775806L) {
            j2 = C.TIME_UNSET;
        }
        return j2;
    }

    public synchronized long pT() {
        long pS;
        long j2 = this.acT;
        if (j2 != C.TIME_UNSET) {
            pS = j2 + this.acS;
        } else {
            pS = pS();
        }
        return pS;
    }

    public synchronized long pU() {
        return this.acS;
    }

    public synchronized void aI(long j2) {
        this.CD = j2;
        this.acS = j2 == Long.MAX_VALUE ? 0L : -9223372036854775807L;
        this.acT = C.TIME_UNSET;
    }

    public synchronized long br(long j2) {
        if (j2 == C.TIME_UNSET) {
            return C.TIME_UNSET;
        }
        long j3 = this.acT;
        if (j3 != C.TIME_UNSET) {
            long bu = bu(j3);
            long j4 = (IjkMediaMeta.AV_CH_WIDE_RIGHT + bu) / IjkMediaMeta.AV_CH_SURROUND_DIRECT_LEFT;
            long j5 = ((j4 - 1) * IjkMediaMeta.AV_CH_SURROUND_DIRECT_LEFT) + j2;
            j2 += j4 * IjkMediaMeta.AV_CH_SURROUND_DIRECT_LEFT;
            if (Math.abs(j5 - bu) < Math.abs(j2 - bu)) {
                j2 = j5;
            }
        }
        return bs(bt(j2));
    }

    public synchronized long bs(long j2) {
        if (j2 == C.TIME_UNSET) {
            return C.TIME_UNSET;
        }
        if (this.acS == C.TIME_UNSET) {
            long j3 = this.CD;
            if (j3 == 9223372036854775806L) {
                j3 = ((Long) a.checkNotNull(this.acU.get())).longValue();
            }
            this.acS = j3 - j2;
            notifyAll();
        }
        this.acT = j2;
        return j2 + this.acS;
    }

    public static long bt(long j2) {
        return (j2 * 1000000) / 90000;
    }

    public static long bu(long j2) {
        return (j2 * 90000) / 1000000;
    }
}
