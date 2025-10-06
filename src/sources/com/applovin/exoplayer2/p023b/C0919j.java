package com.applovin.exoplayer2.p023b;

import android.media.AudioTrack;
import android.os.SystemClock;
import androidx.work.WorkRequest;
import com.applovin.exoplayer2.C1253h;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import java.lang.reflect.Method;

/* renamed from: com.applovin.exoplayer2.b.j */
/* loaded from: classes.dex */
final class C0919j {

    /* renamed from: kA */
    private long f2012kA;

    /* renamed from: kB */
    private int f2013kB;

    /* renamed from: kC */
    private int f2014kC;

    /* renamed from: kD */
    private long f2015kD;

    /* renamed from: kE */
    private long f2016kE;

    /* renamed from: kF */
    private long f2017kF;

    /* renamed from: kG */
    private long f2018kG;

    /* renamed from: kH */
    private long f2019kH;

    /* renamed from: kI */
    private long f2020kI;

    /* renamed from: kJ */
    private boolean f2021kJ;

    /* renamed from: kK */
    private long f2022kK;

    /* renamed from: kL */
    private long f2023kL;

    /* renamed from: kc */
    private AudioTrack f2024kc;

    /* renamed from: kh */
    private final a f2025kh;

    /* renamed from: ki */
    private final long[] f2026ki;

    /* renamed from: kj */
    private int f2027kj;

    /* renamed from: kk */
    private int f2028kk;

    /* renamed from: kl */
    private C0918i f2029kl;

    /* renamed from: km */
    private int f2030km;

    /* renamed from: kn */
    private boolean f2031kn;

    /* renamed from: ko */
    private long f2032ko;

    /* renamed from: kp */
    private float f2033kp;

    /* renamed from: kq */
    private boolean f2034kq;

    /* renamed from: kr */
    private long f2035kr;

    /* renamed from: ks */
    private long f2036ks;

    /* renamed from: kt */
    private Method f2037kt;

    /* renamed from: ku */
    private long f2038ku;

    /* renamed from: kv */
    private boolean f2039kv;

    /* renamed from: kw */
    private boolean f2040kw;

    /* renamed from: kx */
    private long f2041kx;

    /* renamed from: ky */
    private long f2042ky;

    /* renamed from: kz */
    private long f2043kz;

    /* renamed from: com.applovin.exoplayer2.b.j$a */
    public interface a {
        /* renamed from: E */
        void mo3012E(long j2);

        /* renamed from: P */
        void mo3013P(long j2);

        /* renamed from: a */
        void mo3014a(long j2, long j3, long j4, long j5);

        /* renamed from: b */
        void mo3015b(long j2, long j3, long j4, long j5);

        /* renamed from: c */
        void mo3016c(int i2, long j2);
    }

    public C0919j(a aVar) {
        this.f2025kh = (a) C1383a.checkNotNull(aVar);
        if (C1392ai.acV >= 18) {
            try {
                this.f2037kt = AudioTrack.class.getMethod("getLatency", null);
            } catch (NoSuchMethodException unused) {
            }
        }
        this.f2026ki = new long[10];
    }

    /* renamed from: a */
    public void m3008a(AudioTrack audioTrack, boolean z, int i2, int i3, int i4) {
        this.f2024kc = audioTrack;
        this.f2027kj = i3;
        this.f2028kk = i4;
        this.f2029kl = new C0918i(audioTrack);
        this.f2030km = audioTrack.getSampleRate();
        this.f2031kn = z && m2993ay(i2);
        boolean m5904fJ = C1392ai.m5904fJ(i2);
        this.f2040kw = m5904fJ;
        this.f2032ko = m5904fJ ? m2992O(i4 / i3) : -9223372036854775807L;
        this.f2042ky = 0L;
        this.f2043kz = 0L;
        this.f2012kA = 0L;
        this.f2039kv = false;
        this.f2015kD = C7963C.TIME_UNSET;
        this.f2016kE = C7963C.TIME_UNSET;
        this.f2041kx = 0L;
        this.f2038ku = 0L;
        this.f2033kp = 1.0f;
    }

    /* renamed from: i */
    public void m3010i(float f2) {
        this.f2033kp = f2;
        C0918i c0918i = this.f2029kl;
        if (c0918i != null) {
            c0918i.m2982Y();
        }
    }

    /* renamed from: F */
    public long m3000F(boolean z) {
        long j2;
        if (((AudioTrack) C1383a.checkNotNull(this.f2024kc)).getPlayState() == 3) {
            m2994dZ();
        }
        long nanoTime = System.nanoTime() / 1000;
        C0918i c0918i = (C0918i) C1383a.checkNotNull(this.f2029kl);
        boolean m2985dU = c0918i.m2985dU();
        if (m2985dU) {
            j2 = m2992O(c0918i.m2987dW()) + C1392ai.m5854a(nanoTime - c0918i.m2986dV(), this.f2033kp);
        } else {
            if (this.f2014kC == 0) {
                j2 = m2997ec();
            } else {
                j2 = this.f2035kr + nanoTime;
            }
            if (!z) {
                j2 = Math.max(0L, j2 - this.f2038ku);
            }
        }
        if (this.f2021kJ != m2985dU) {
            this.f2023kL = this.f2020kI;
            this.f2022kK = this.f2019kH;
        }
        long j3 = nanoTime - this.f2023kL;
        if (j3 < 1000000) {
            long m5854a = this.f2022kK + C1392ai.m5854a(j3, this.f2033kp);
            long j4 = (j3 * 1000) / 1000000;
            j2 = ((j2 * j4) + ((1000 - j4) * m5854a)) / 1000;
        }
        if (!this.f2034kq) {
            long j5 = this.f2019kH;
            if (j2 > j5) {
                this.f2034kq = true;
                this.f2025kh.mo3012E(System.currentTimeMillis() - C1253h.m4879f(C1392ai.m5878b(C1253h.m4879f(j2 - j5), this.f2033kp)));
            }
        }
        this.f2020kI = nanoTime;
        this.f2019kH = j2;
        this.f2021kJ = m2985dU;
        return j2;
    }

    public void start() {
        ((C0918i) C1383a.checkNotNull(this.f2029kl)).m2982Y();
    }

    /* renamed from: v */
    public boolean m3011v() {
        return ((AudioTrack) C1383a.checkNotNull(this.f2024kc)).getPlayState() == 3;
    }

    /* renamed from: H */
    public boolean m3001H(long j2) {
        int playState = ((AudioTrack) C1383a.checkNotNull(this.f2024kc)).getPlayState();
        if (this.f2031kn) {
            if (playState == 2) {
                this.f2039kv = false;
                return false;
            }
            if (playState == 1 && m2998ed() == 0) {
                return false;
            }
        }
        boolean z = this.f2039kv;
        boolean m3006M = m3006M(j2);
        this.f2039kv = m3006M;
        if (z && !m3006M && playState != 1) {
            this.f2025kh.mo3016c(this.f2028kk, C1253h.m4879f(this.f2032ko));
        }
        return true;
    }

    /* renamed from: I */
    public int m3002I(long j2) {
        return this.f2028kk - ((int) (j2 - (m2998ed() * this.f2027kj)));
    }

    /* renamed from: J */
    public long m3003J(long j2) {
        return C1253h.m4879f(m2992O(j2 - m2998ed()));
    }

    /* renamed from: K */
    public boolean m3004K(long j2) {
        return this.f2016kE != C7963C.TIME_UNSET && j2 > 0 && SystemClock.elapsedRealtime() - this.f2016kE >= 200;
    }

    /* renamed from: L */
    public void m3005L(long j2) {
        this.f2017kF = m2998ed();
        this.f2015kD = SystemClock.elapsedRealtime() * 1000;
        this.f2018kG = j2;
    }

    /* renamed from: M */
    public boolean m3006M(long j2) {
        return j2 > m2998ed() || m2996eb();
    }

    /* renamed from: dY */
    public boolean m3009dY() {
        m2995ea();
        if (this.f2015kD != C7963C.TIME_UNSET) {
            return false;
        }
        ((C0918i) C1383a.checkNotNull(this.f2029kl)).m2982Y();
        return true;
    }

    /* renamed from: Y */
    public void m3007Y() {
        m2995ea();
        this.f2024kc = null;
        this.f2029kl = null;
    }

    /* renamed from: dZ */
    private void m2994dZ() {
        long m2997ec = m2997ec();
        if (m2997ec == 0) {
            return;
        }
        long nanoTime = System.nanoTime() / 1000;
        if (nanoTime - this.f2036ks >= WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS) {
            long[] jArr = this.f2026ki;
            int i2 = this.f2013kB;
            jArr[i2] = m2997ec - nanoTime;
            this.f2013kB = (i2 + 1) % 10;
            int i3 = this.f2014kC;
            if (i3 < 10) {
                this.f2014kC = i3 + 1;
            }
            this.f2036ks = nanoTime;
            this.f2035kr = 0L;
            int i4 = 0;
            while (true) {
                int i5 = this.f2014kC;
                if (i4 >= i5) {
                    break;
                }
                this.f2035kr += this.f2026ki[i4] / i5;
                i4++;
            }
        }
        if (this.f2031kn) {
            return;
        }
        m2999h(nanoTime, m2997ec);
        m2991N(nanoTime);
    }

    /* renamed from: h */
    private void m2999h(long j2, long j3) {
        C0918i c0918i = (C0918i) C1383a.checkNotNull(this.f2029kl);
        if (c0918i.m2981G(j2)) {
            long m2986dV = c0918i.m2986dV();
            long m2987dW = c0918i.m2987dW();
            if (Math.abs(m2986dV - j2) > 5000000) {
                this.f2025kh.mo3015b(m2987dW, m2986dV, j2, j3);
                c0918i.m2983dS();
            } else if (Math.abs(m2992O(m2987dW) - j3) > 5000000) {
                this.f2025kh.mo3014a(m2987dW, m2986dV, j2, j3);
                c0918i.m2983dS();
            } else {
                c0918i.m2984dT();
            }
        }
    }

    /* renamed from: N */
    private void m2991N(long j2) {
        Method method;
        if (!this.f2040kw || (method = this.f2037kt) == null || j2 - this.f2041kx < 500000) {
            return;
        }
        try {
            long intValue = (((Integer) C1392ai.m5848R((Integer) method.invoke(C1383a.checkNotNull(this.f2024kc), new Object[0]))).intValue() * 1000) - this.f2032ko;
            this.f2038ku = intValue;
            long max = Math.max(intValue, 0L);
            this.f2038ku = max;
            if (max > 5000000) {
                this.f2025kh.mo3013P(max);
                this.f2038ku = 0L;
            }
        } catch (Exception unused) {
            this.f2037kt = null;
        }
        this.f2041kx = j2;
    }

    /* renamed from: O */
    private long m2992O(long j2) {
        return (j2 * 1000000) / this.f2030km;
    }

    /* renamed from: ea */
    private void m2995ea() {
        this.f2035kr = 0L;
        this.f2014kC = 0;
        this.f2013kB = 0;
        this.f2036ks = 0L;
        this.f2020kI = 0L;
        this.f2023kL = 0L;
        this.f2034kq = false;
    }

    /* renamed from: eb */
    private boolean m2996eb() {
        return this.f2031kn && ((AudioTrack) C1383a.checkNotNull(this.f2024kc)).getPlayState() == 2 && m2998ed() == 0;
    }

    /* renamed from: ay */
    private static boolean m2993ay(int i2) {
        return C1392ai.acV < 23 && (i2 == 5 || i2 == 6);
    }

    /* renamed from: ec */
    private long m2997ec() {
        return m2992O(m2998ed());
    }

    /* renamed from: ed */
    private long m2998ed() {
        AudioTrack audioTrack = (AudioTrack) C1383a.checkNotNull(this.f2024kc);
        if (this.f2015kD != C7963C.TIME_UNSET) {
            return Math.min(this.f2018kG, this.f2017kF + ((((SystemClock.elapsedRealtime() * 1000) - this.f2015kD) * this.f2030km) / 1000000));
        }
        int playState = audioTrack.getPlayState();
        if (playState == 1) {
            return 0L;
        }
        long playbackHeadPosition = audioTrack.getPlaybackHeadPosition() & 4294967295L;
        if (this.f2031kn) {
            if (playState == 2 && playbackHeadPosition == 0) {
                this.f2012kA = this.f2042ky;
            }
            playbackHeadPosition += this.f2012kA;
        }
        if (C1392ai.acV <= 29) {
            if (playbackHeadPosition == 0 && this.f2042ky > 0 && playState == 3) {
                if (this.f2016kE == C7963C.TIME_UNSET) {
                    this.f2016kE = SystemClock.elapsedRealtime();
                }
                return this.f2042ky;
            }
            this.f2016kE = C7963C.TIME_UNSET;
        }
        if (this.f2042ky > playbackHeadPosition) {
            this.f2043kz++;
        }
        this.f2042ky = playbackHeadPosition;
        return playbackHeadPosition + (this.f2043kz << 32);
    }
}
