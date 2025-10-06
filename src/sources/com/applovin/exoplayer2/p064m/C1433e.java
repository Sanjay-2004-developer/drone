package com.applovin.exoplayer2.p064m;

import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import java.util.Arrays;

/* renamed from: com.applovin.exoplayer2.m.e */
/* loaded from: classes.dex */
final class C1433e {
    private int adB;
    private boolean ady;
    private boolean adz;
    private a adw = new a();
    private a adx = new a();
    private long adA = C7963C.TIME_UNSET;

    /* renamed from: Y */
    public void m6173Y() {
        this.adw.m6181Y();
        this.adx.m6181Y();
        this.ady = false;
        this.adA = C7963C.TIME_UNSET;
        this.adB = 0;
    }

    /* renamed from: bw */
    public void m6174bw(long j2) {
        this.adw.m6182bw(j2);
        if (this.adw.m6183qd() && !this.adz) {
            this.ady = false;
        } else if (this.adA != C7963C.TIME_UNSET) {
            if (!this.ady || this.adx.m6186qi()) {
                this.adx.m6181Y();
                this.adx.m6182bw(this.adA);
            }
            this.ady = true;
            this.adx.m6182bw(j2);
        }
        if (this.ady && this.adx.m6183qd()) {
            a aVar = this.adw;
            this.adw = this.adx;
            this.adx = aVar;
            this.ady = false;
            this.adz = false;
        }
        this.adA = j2;
        this.adB = this.adw.m6183qd() ? 0 : this.adB + 1;
    }

    /* renamed from: qd */
    public boolean m6175qd() {
        return this.adw.m6183qd();
    }

    /* renamed from: qe */
    public int m6176qe() {
        return this.adB;
    }

    /* renamed from: qf */
    public long m6177qf() {
        return m6175qd() ? this.adw.m6184qf() : C7963C.TIME_UNSET;
    }

    /* renamed from: qg */
    public long m6178qg() {
        return m6175qd() ? this.adw.m6185qg() : C7963C.TIME_UNSET;
    }

    /* renamed from: qh */
    public float m6179qh() {
        if (m6175qd()) {
            return (float) (1.0E9d / this.adw.m6185qg());
        }
        return -1.0f;
    }

    /* renamed from: com.applovin.exoplayer2.m.e$a */
    private static final class a {
        private long adA;
        private long adC;
        private long adD;
        private long adE;
        private long adF;
        private long adG;
        private final boolean[] adH = new boolean[15];
        private int adI;

        /* renamed from: Y */
        public void m6181Y() {
            this.adE = 0L;
            this.adF = 0L;
            this.adG = 0L;
            this.adI = 0;
            Arrays.fill(this.adH, false);
        }

        /* renamed from: qd */
        public boolean m6183qd() {
            return this.adE > 15 && this.adI == 0;
        }

        /* renamed from: qi */
        public boolean m6186qi() {
            long j2 = this.adE;
            if (j2 == 0) {
                return false;
            }
            return this.adH[m6180bx(j2 - 1)];
        }

        /* renamed from: qf */
        public long m6184qf() {
            return this.adG;
        }

        /* renamed from: qg */
        public long m6185qg() {
            long j2 = this.adF;
            if (j2 == 0) {
                return 0L;
            }
            return this.adG / j2;
        }

        /* renamed from: bw */
        public void m6182bw(long j2) {
            long j3 = this.adE;
            if (j3 == 0) {
                this.adC = j2;
            } else if (j3 == 1) {
                long j4 = j2 - this.adC;
                this.adD = j4;
                this.adG = j4;
                this.adF = 1L;
            } else {
                long j5 = j2 - this.adA;
                int m6180bx = m6180bx(j3);
                if (Math.abs(j5 - this.adD) <= 1000000) {
                    this.adF++;
                    this.adG += j5;
                    boolean[] zArr = this.adH;
                    if (zArr[m6180bx]) {
                        zArr[m6180bx] = false;
                        this.adI--;
                    }
                } else {
                    boolean[] zArr2 = this.adH;
                    if (!zArr2[m6180bx]) {
                        zArr2[m6180bx] = true;
                        this.adI++;
                    }
                }
            }
            this.adE++;
            this.adA = j2;
        }

        /* renamed from: bx */
        private static int m6180bx(long j2) {
            return (int) (j2 % 15);
        }
    }
}
