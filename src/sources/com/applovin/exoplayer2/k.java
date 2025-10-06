package com.applovin.exoplayer2;

import android.os.SystemClock;
import com.applovin.exoplayer2.ab;
import com.mbridge.msdk.playercommon.exoplayer2.C;

/* loaded from: classes.dex */
public final class k implements z {
    private long aA;
    private long aB;
    private long aC;
    private long aD;
    private float aE;
    private float aF;
    private float aG;
    private long aH;
    private long aI;
    private long aJ;
    private final float ar;
    private final float as;
    private final long at;
    private final float au;
    private final long av;
    private final long aw;
    private final float ax;
    private long ay;
    private long az;

    private static long a(long j2, long j3, float f2) {
        return (long) ((j2 * f2) + ((1.0f - f2) * j3));
    }

    public static final class a {
        private float ar = 0.97f;
        private float as = 1.03f;
        private long at = 1000;
        private float aK = 1.0E-7f;
        private long av = h.g(20);
        private long aL = h.g(500);
        private float ax = 0.999f;

        public k ao() {
            return new k(this.ar, this.as, this.at, this.aK, this.av, this.aL, this.ax);
        }
    }

    private k(float f2, float f3, long j2, float f4, long j3, long j4, float f5) {
        this.ar = f2;
        this.as = f3;
        this.at = j2;
        this.au = f4;
        this.av = j3;
        this.aw = j4;
        this.ax = f5;
        this.ay = C.TIME_UNSET;
        this.az = C.TIME_UNSET;
        this.aB = C.TIME_UNSET;
        this.aC = C.TIME_UNSET;
        this.aF = f2;
        this.aE = f3;
        this.aG = 1.0f;
        this.aH = C.TIME_UNSET;
        this.aA = C.TIME_UNSET;
        this.aD = C.TIME_UNSET;
        this.aI = C.TIME_UNSET;
        this.aJ = C.TIME_UNSET;
    }

    @Override // com.applovin.exoplayer2.z
    public void a(ab.e eVar) {
        float f2;
        float f3;
        this.ay = h.g(eVar.eI);
        this.aB = h.g(eVar.eJ);
        this.aC = h.g(eVar.eK);
        if (eVar.aF != -3.4028235E38f) {
            f2 = eVar.aF;
        } else {
            f2 = this.ar;
        }
        this.aF = f2;
        if (eVar.aE != -3.4028235E38f) {
            f3 = eVar.aE;
        } else {
            f3 = this.as;
        }
        this.aE = f3;
        an();
    }

    @Override // com.applovin.exoplayer2.z
    public void h(long j2) {
        this.az = j2;
        an();
    }

    @Override // com.applovin.exoplayer2.z
    public void al() {
        long j2 = this.aD;
        if (j2 == C.TIME_UNSET) {
            return;
        }
        long j3 = j2 + this.aw;
        this.aD = j3;
        long j4 = this.aC;
        if (j4 != C.TIME_UNSET && j3 > j4) {
            this.aD = j4;
        }
        this.aH = C.TIME_UNSET;
    }

    @Override // com.applovin.exoplayer2.z
    public float a(long j2, long j3) {
        if (this.ay == C.TIME_UNSET) {
            return 1.0f;
        }
        b(j2, j3);
        if (this.aH != C.TIME_UNSET && SystemClock.elapsedRealtime() - this.aH < this.at) {
            return this.aG;
        }
        this.aH = SystemClock.elapsedRealtime();
        i(j2);
        long j4 = j2 - this.aD;
        if (Math.abs(j4) < this.av) {
            this.aG = 1.0f;
        } else {
            this.aG = com.applovin.exoplayer2.l.ai.a((this.au * j4) + 1.0f, this.aF, this.aE);
        }
        return this.aG;
    }

    @Override // com.applovin.exoplayer2.z
    public long am() {
        return this.aD;
    }

    private void an() {
        long j2 = this.ay;
        if (j2 != C.TIME_UNSET) {
            long j3 = this.az;
            if (j3 != C.TIME_UNSET) {
                j2 = j3;
            }
            long j4 = this.aB;
            if (j4 != C.TIME_UNSET && j2 < j4) {
                j2 = j4;
            }
            long j5 = this.aC;
            if (j5 != C.TIME_UNSET && j2 > j5) {
                j2 = j5;
            }
        } else {
            j2 = -9223372036854775807L;
        }
        if (this.aA == j2) {
            return;
        }
        this.aA = j2;
        this.aD = j2;
        this.aI = C.TIME_UNSET;
        this.aJ = C.TIME_UNSET;
        this.aH = C.TIME_UNSET;
    }

    private void b(long j2, long j3) {
        long j4 = j2 - j3;
        long j5 = this.aI;
        if (j5 == C.TIME_UNSET) {
            this.aI = j4;
            this.aJ = 0L;
        } else {
            long max = Math.max(j4, a(j5, j4, this.ax));
            this.aI = max;
            this.aJ = a(this.aJ, Math.abs(j4 - max), this.ax);
        }
    }

    private void i(long j2) {
        long j3 = this.aI + (this.aJ * 3);
        if (this.aD > j3) {
            float g2 = h.g(this.at);
            this.aD = com.applovin.exoplayer2.common.b.d.a(j3, this.aA, this.aD - (((long) ((this.aG - 1.0f) * g2)) + ((long) ((this.aE - 1.0f) * g2))));
            return;
        }
        long b2 = com.applovin.exoplayer2.l.ai.b(j2 - ((long) (Math.max(0.0f, this.aG - 1.0f) / this.au)), this.aD, j3);
        this.aD = b2;
        long j4 = this.aC;
        if (j4 == C.TIME_UNSET || b2 <= j4) {
            return;
        }
        this.aD = j4;
    }
}
