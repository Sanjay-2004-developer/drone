package com.applovin.exoplayer2;

import android.os.SystemClock;
import com.applovin.exoplayer2.C0884ab;
import com.applovin.exoplayer2.common.p026b.C1003d;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;

/* renamed from: com.applovin.exoplayer2.k */
/* loaded from: classes.dex */
public final class C1353k implements InterfaceC1472z {

    /* renamed from: aA */
    private long f4931aA;

    /* renamed from: aB */
    private long f4932aB;

    /* renamed from: aC */
    private long f4933aC;

    /* renamed from: aD */
    private long f4934aD;

    /* renamed from: aE */
    private float f4935aE;

    /* renamed from: aF */
    private float f4936aF;

    /* renamed from: aG */
    private float f4937aG;

    /* renamed from: aH */
    private long f4938aH;

    /* renamed from: aI */
    private long f4939aI;

    /* renamed from: aJ */
    private long f4940aJ;

    /* renamed from: ar */
    private final float f4941ar;

    /* renamed from: as */
    private final float f4942as;

    /* renamed from: at */
    private final long f4943at;

    /* renamed from: au */
    private final float f4944au;

    /* renamed from: av */
    private final long f4945av;

    /* renamed from: aw */
    private final long f4946aw;

    /* renamed from: ax */
    private final float f4947ax;

    /* renamed from: ay */
    private long f4948ay;

    /* renamed from: az */
    private long f4949az;

    /* renamed from: a */
    private static long m5661a(long j2, long j3, float f2) {
        return (long) ((j2 * f2) + ((1.0f - f2) * j3));
    }

    /* renamed from: com.applovin.exoplayer2.k$a */
    public static final class a {

        /* renamed from: ar */
        private float f4952ar = 0.97f;

        /* renamed from: as */
        private float f4953as = 1.03f;

        /* renamed from: at */
        private long f4954at = 1000;

        /* renamed from: aK */
        private float f4950aK = 1.0E-7f;

        /* renamed from: av */
        private long f4955av = C1253h.m4880g(20);

        /* renamed from: aL */
        private long f4951aL = C1253h.m4880g(500);

        /* renamed from: ax */
        private float f4956ax = 0.999f;

        /* renamed from: ao */
        public C1353k m5670ao() {
            return new C1353k(this.f4952ar, this.f4953as, this.f4954at, this.f4950aK, this.f4955av, this.f4951aL, this.f4956ax);
        }
    }

    private C1353k(float f2, float f3, long j2, float f4, long j3, long j4, float f5) {
        this.f4941ar = f2;
        this.f4942as = f3;
        this.f4943at = j2;
        this.f4944au = f4;
        this.f4945av = j3;
        this.f4946aw = j4;
        this.f4947ax = f5;
        this.f4948ay = C7963C.TIME_UNSET;
        this.f4949az = C7963C.TIME_UNSET;
        this.f4932aB = C7963C.TIME_UNSET;
        this.f4933aC = C7963C.TIME_UNSET;
        this.f4936aF = f2;
        this.f4935aE = f3;
        this.f4937aG = 1.0f;
        this.f4938aH = C7963C.TIME_UNSET;
        this.f4931aA = C7963C.TIME_UNSET;
        this.f4934aD = C7963C.TIME_UNSET;
        this.f4939aI = C7963C.TIME_UNSET;
        this.f4940aJ = C7963C.TIME_UNSET;
    }

    @Override // com.applovin.exoplayer2.InterfaceC1472z
    /* renamed from: a */
    public void mo5666a(C0884ab.e eVar) {
        float f2;
        float f3;
        this.f4948ay = C1253h.m4880g(eVar.f1633eI);
        this.f4932aB = C1253h.m4880g(eVar.f1634eJ);
        this.f4933aC = C1253h.m4880g(eVar.f1635eK);
        if (eVar.f1632aF != -3.4028235E38f) {
            f2 = eVar.f1632aF;
        } else {
            f2 = this.f4941ar;
        }
        this.f4936aF = f2;
        if (eVar.f1631aE != -3.4028235E38f) {
            f3 = eVar.f1631aE;
        } else {
            f3 = this.f4942as;
        }
        this.f4935aE = f3;
        m5662an();
    }

    @Override // com.applovin.exoplayer2.InterfaceC1472z
    /* renamed from: h */
    public void mo5669h(long j2) {
        this.f4949az = j2;
        m5662an();
    }

    @Override // com.applovin.exoplayer2.InterfaceC1472z
    /* renamed from: al */
    public void mo5667al() {
        long j2 = this.f4934aD;
        if (j2 == C7963C.TIME_UNSET) {
            return;
        }
        long j3 = j2 + this.f4946aw;
        this.f4934aD = j3;
        long j4 = this.f4933aC;
        if (j4 != C7963C.TIME_UNSET && j3 > j4) {
            this.f4934aD = j4;
        }
        this.f4938aH = C7963C.TIME_UNSET;
    }

    @Override // com.applovin.exoplayer2.InterfaceC1472z
    /* renamed from: a */
    public float mo5665a(long j2, long j3) {
        if (this.f4948ay == C7963C.TIME_UNSET) {
            return 1.0f;
        }
        m5663b(j2, j3);
        if (this.f4938aH != C7963C.TIME_UNSET && SystemClock.elapsedRealtime() - this.f4938aH < this.f4943at) {
            return this.f4937aG;
        }
        this.f4938aH = SystemClock.elapsedRealtime();
        m5664i(j2);
        long j4 = j2 - this.f4934aD;
        if (Math.abs(j4) < this.f4945av) {
            this.f4937aG = 1.0f;
        } else {
            this.f4937aG = C1392ai.m5849a((this.f4944au * j4) + 1.0f, this.f4936aF, this.f4935aE);
        }
        return this.f4937aG;
    }

    @Override // com.applovin.exoplayer2.InterfaceC1472z
    /* renamed from: am */
    public long mo5668am() {
        return this.f4934aD;
    }

    /* renamed from: an */
    private void m5662an() {
        long j2 = this.f4948ay;
        if (j2 != C7963C.TIME_UNSET) {
            long j3 = this.f4949az;
            if (j3 != C7963C.TIME_UNSET) {
                j2 = j3;
            }
            long j4 = this.f4932aB;
            if (j4 != C7963C.TIME_UNSET && j2 < j4) {
                j2 = j4;
            }
            long j5 = this.f4933aC;
            if (j5 != C7963C.TIME_UNSET && j2 > j5) {
                j2 = j5;
            }
        } else {
            j2 = -9223372036854775807L;
        }
        if (this.f4931aA == j2) {
            return;
        }
        this.f4931aA = j2;
        this.f4934aD = j2;
        this.f4939aI = C7963C.TIME_UNSET;
        this.f4940aJ = C7963C.TIME_UNSET;
        this.f4938aH = C7963C.TIME_UNSET;
    }

    /* renamed from: b */
    private void m5663b(long j2, long j3) {
        long j4 = j2 - j3;
        long j5 = this.f4939aI;
        if (j5 == C7963C.TIME_UNSET) {
            this.f4939aI = j4;
            this.f4940aJ = 0L;
        } else {
            long max = Math.max(j4, m5661a(j5, j4, this.f4947ax));
            this.f4939aI = max;
            this.f4940aJ = m5661a(this.f4940aJ, Math.abs(j4 - max), this.f4947ax);
        }
    }

    /* renamed from: i */
    private void m5664i(long j2) {
        long j3 = this.f4939aI + (this.f4940aJ * 3);
        if (this.f4934aD > j3) {
            float m4880g = C1253h.m4880g(this.f4943at);
            this.f4934aD = C1003d.m3600a(j3, this.f4931aA, this.f4934aD - (((long) ((this.f4937aG - 1.0f) * m4880g)) + ((long) ((this.f4935aE - 1.0f) * m4880g))));
            return;
        }
        long m5879b = C1392ai.m5879b(j2 - ((long) (Math.max(0.0f, this.f4937aG - 1.0f) / this.f4944au)), this.f4934aD, j3);
        this.f4934aD = m5879b;
        long j4 = this.f4933aC;
        if (j4 == C7963C.TIME_UNSET || m5879b <= j4) {
            return;
        }
        this.f4934aD = j4;
    }
}
