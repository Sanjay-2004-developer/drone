package com.facebook.ads.redexgen.p284X;

import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: com.facebook.ads.redexgen.X.Ht */
/* loaded from: assets/audience_network.dex */
public final class C4373Ht {
    public long A00;
    public long A01;
    public volatile long A02 = C7963C.TIME_UNSET;

    public C4373Ht(long j2) {
        A02(j2);
    }

    public static long A00(long j2) {
        return (1000000 * j2) / 90000;
    }

    public static long A01(long j2) {
        return (90000 * j2) / 1000000;
    }

    private final synchronized void A02(long j2) {
        C4336HI.A04(this.A02 == C7963C.TIME_UNSET);
        this.A00 = j2;
    }

    public final long A03() {
        return this.A00;
    }

    public final long A04() {
        if (this.A02 != C7963C.TIME_UNSET) {
            return this.A01 + this.A02;
        }
        long j2 = this.A00;
        return j2 != Long.MAX_VALUE ? j2 : C7963C.TIME_UNSET;
    }

    public final long A05() {
        if (this.A00 == Long.MAX_VALUE) {
            return 0L;
        }
        return this.A02 == C7963C.TIME_UNSET ? C7963C.TIME_UNSET : this.A01;
    }

    public final long A06(long j2) {
        if (j2 == C7963C.TIME_UNSET) {
            return C7963C.TIME_UNSET;
        }
        if (this.A02 != C7963C.TIME_UNSET) {
            this.A02 = j2;
        } else {
            long j3 = this.A00;
            if (j3 != Long.MAX_VALUE) {
                this.A01 = j3 - j2;
            }
            synchronized (this) {
                this.A02 = j2;
                notifyAll();
            }
        }
        return this.A01 + j2;
    }

    public final long A07(long j2) {
        if (j2 == C7963C.TIME_UNSET) {
            return C7963C.TIME_UNSET;
        }
        if (this.A02 != C7963C.TIME_UNSET) {
            long A01 = A01(this.A02);
            long closestWrapCount = (IjkMediaMeta.AV_CH_WIDE_RIGHT + A01) / IjkMediaMeta.AV_CH_SURROUND_DIRECT_LEFT;
            long j3 = ((closestWrapCount - 1) * IjkMediaMeta.AV_CH_SURROUND_DIRECT_LEFT) + j2;
            long j4 = (IjkMediaMeta.AV_CH_SURROUND_DIRECT_LEFT * closestWrapCount) + j2;
            long lastPts = j3 - A01;
            long abs = Math.abs(lastPts);
            long lastPts2 = j4 - A01;
            if (abs >= Math.abs(lastPts2)) {
                j3 = j4;
            }
            j2 = j3;
        }
        long lastPts3 = A00(j2);
        return A06(lastPts3);
    }

    public final void A08() {
        this.A02 = C7963C.TIME_UNSET;
    }
}
