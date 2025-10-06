package com.applovin.exoplayer2.p063l;

import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: com.applovin.exoplayer2.l.ag */
/* loaded from: classes.dex */
public final class C1390ag {

    /* renamed from: CD */
    private long f5086CD;
    private long acS;
    private long acT;
    private final ThreadLocal<Long> acU = new ThreadLocal<>();

    public C1390ag(long j2) {
        m5832aI(j2);
    }

    /* renamed from: pS */
    public synchronized long m5835pS() {
        long j2;
        j2 = this.f5086CD;
        if (j2 == Long.MAX_VALUE || j2 == 9223372036854775806L) {
            j2 = C7963C.TIME_UNSET;
        }
        return j2;
    }

    /* renamed from: pT */
    public synchronized long m5836pT() {
        long m5835pS;
        long j2 = this.acT;
        if (j2 != C7963C.TIME_UNSET) {
            m5835pS = j2 + this.acS;
        } else {
            m5835pS = m5835pS();
        }
        return m5835pS;
    }

    /* renamed from: pU */
    public synchronized long m5837pU() {
        return this.acS;
    }

    /* renamed from: aI */
    public synchronized void m5832aI(long j2) {
        this.f5086CD = j2;
        this.acS = j2 == Long.MAX_VALUE ? 0L : -9223372036854775807L;
        this.acT = C7963C.TIME_UNSET;
    }

    /* renamed from: br */
    public synchronized long m5833br(long j2) {
        if (j2 == C7963C.TIME_UNSET) {
            return C7963C.TIME_UNSET;
        }
        long j3 = this.acT;
        if (j3 != C7963C.TIME_UNSET) {
            long m5831bu = m5831bu(j3);
            long j4 = (IjkMediaMeta.AV_CH_WIDE_RIGHT + m5831bu) / IjkMediaMeta.AV_CH_SURROUND_DIRECT_LEFT;
            long j5 = ((j4 - 1) * IjkMediaMeta.AV_CH_SURROUND_DIRECT_LEFT) + j2;
            j2 += j4 * IjkMediaMeta.AV_CH_SURROUND_DIRECT_LEFT;
            if (Math.abs(j5 - m5831bu) < Math.abs(j2 - m5831bu)) {
                j2 = j5;
            }
        }
        return m5834bs(m5830bt(j2));
    }

    /* renamed from: bs */
    public synchronized long m5834bs(long j2) {
        if (j2 == C7963C.TIME_UNSET) {
            return C7963C.TIME_UNSET;
        }
        if (this.acS == C7963C.TIME_UNSET) {
            long j3 = this.f5086CD;
            if (j3 == 9223372036854775806L) {
                j3 = ((Long) C1383a.checkNotNull(this.acU.get())).longValue();
            }
            this.acS = j3 - j2;
            notifyAll();
        }
        this.acT = j2;
        return j2 + this.acS;
    }

    /* renamed from: bt */
    public static long m5830bt(long j2) {
        return (j2 * 1000000) / 90000;
    }

    /* renamed from: bu */
    public static long m5831bu(long j2) {
        return (j2 * 90000) / 1000000;
    }
}
