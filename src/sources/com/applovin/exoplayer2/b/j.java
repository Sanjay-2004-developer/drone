package com.applovin.exoplayer2.b;

import android.media.AudioTrack;
import android.os.SystemClock;
import androidx.work.WorkRequest;
import com.applovin.exoplayer2.l.ai;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
final class j {
    private long kA;
    private int kB;
    private int kC;
    private long kD;
    private long kE;
    private long kF;
    private long kG;
    private long kH;
    private long kI;
    private boolean kJ;
    private long kK;
    private long kL;
    private AudioTrack kc;
    private final a kh;
    private final long[] ki;
    private int kj;
    private int kk;
    private i kl;
    private int km;
    private boolean kn;
    private long ko;
    private float kp;
    private boolean kq;
    private long kr;
    private long ks;
    private Method kt;
    private long ku;
    private boolean kv;
    private boolean kw;
    private long kx;
    private long ky;
    private long kz;

    public interface a {
        void E(long j2);

        void P(long j2);

        void a(long j2, long j3, long j4, long j5);

        void b(long j2, long j3, long j4, long j5);

        void c(int i2, long j2);
    }

    public j(a aVar) {
        this.kh = (a) com.applovin.exoplayer2.l.a.checkNotNull(aVar);
        if (ai.acV >= 18) {
            try {
                this.kt = AudioTrack.class.getMethod("getLatency", null);
            } catch (NoSuchMethodException unused) {
            }
        }
        this.ki = new long[10];
    }

    public void a(AudioTrack audioTrack, boolean z, int i2, int i3, int i4) {
        this.kc = audioTrack;
        this.kj = i3;
        this.kk = i4;
        this.kl = new i(audioTrack);
        this.km = audioTrack.getSampleRate();
        this.kn = z && ay(i2);
        boolean fJ = ai.fJ(i2);
        this.kw = fJ;
        this.ko = fJ ? O(i4 / i3) : -9223372036854775807L;
        this.ky = 0L;
        this.kz = 0L;
        this.kA = 0L;
        this.kv = false;
        this.kD = C.TIME_UNSET;
        this.kE = C.TIME_UNSET;
        this.kx = 0L;
        this.ku = 0L;
        this.kp = 1.0f;
    }

    public void i(float f2) {
        this.kp = f2;
        i iVar = this.kl;
        if (iVar != null) {
            iVar.Y();
        }
    }

    public long F(boolean z) {
        long j2;
        if (((AudioTrack) com.applovin.exoplayer2.l.a.checkNotNull(this.kc)).getPlayState() == 3) {
            dZ();
        }
        long nanoTime = System.nanoTime() / 1000;
        i iVar = (i) com.applovin.exoplayer2.l.a.checkNotNull(this.kl);
        boolean dU = iVar.dU();
        if (dU) {
            j2 = O(iVar.dW()) + ai.a(nanoTime - iVar.dV(), this.kp);
        } else {
            if (this.kC == 0) {
                j2 = ec();
            } else {
                j2 = this.kr + nanoTime;
            }
            if (!z) {
                j2 = Math.max(0L, j2 - this.ku);
            }
        }
        if (this.kJ != dU) {
            this.kL = this.kI;
            this.kK = this.kH;
        }
        long j3 = nanoTime - this.kL;
        if (j3 < 1000000) {
            long a2 = this.kK + ai.a(j3, this.kp);
            long j4 = (j3 * 1000) / 1000000;
            j2 = ((j2 * j4) + ((1000 - j4) * a2)) / 1000;
        }
        if (!this.kq) {
            long j5 = this.kH;
            if (j2 > j5) {
                this.kq = true;
                this.kh.E(System.currentTimeMillis() - com.applovin.exoplayer2.h.f(ai.b(com.applovin.exoplayer2.h.f(j2 - j5), this.kp)));
            }
        }
        this.kI = nanoTime;
        this.kH = j2;
        this.kJ = dU;
        return j2;
    }

    public void start() {
        ((i) com.applovin.exoplayer2.l.a.checkNotNull(this.kl)).Y();
    }

    public boolean v() {
        return ((AudioTrack) com.applovin.exoplayer2.l.a.checkNotNull(this.kc)).getPlayState() == 3;
    }

    public boolean H(long j2) {
        int playState = ((AudioTrack) com.applovin.exoplayer2.l.a.checkNotNull(this.kc)).getPlayState();
        if (this.kn) {
            if (playState == 2) {
                this.kv = false;
                return false;
            }
            if (playState == 1 && ed() == 0) {
                return false;
            }
        }
        boolean z = this.kv;
        boolean M = M(j2);
        this.kv = M;
        if (z && !M && playState != 1) {
            this.kh.c(this.kk, com.applovin.exoplayer2.h.f(this.ko));
        }
        return true;
    }

    public int I(long j2) {
        return this.kk - ((int) (j2 - (ed() * this.kj)));
    }

    public long J(long j2) {
        return com.applovin.exoplayer2.h.f(O(j2 - ed()));
    }

    public boolean K(long j2) {
        return this.kE != C.TIME_UNSET && j2 > 0 && SystemClock.elapsedRealtime() - this.kE >= 200;
    }

    public void L(long j2) {
        this.kF = ed();
        this.kD = SystemClock.elapsedRealtime() * 1000;
        this.kG = j2;
    }

    public boolean M(long j2) {
        return j2 > ed() || eb();
    }

    public boolean dY() {
        ea();
        if (this.kD != C.TIME_UNSET) {
            return false;
        }
        ((i) com.applovin.exoplayer2.l.a.checkNotNull(this.kl)).Y();
        return true;
    }

    public void Y() {
        ea();
        this.kc = null;
        this.kl = null;
    }

    private void dZ() {
        long ec = ec();
        if (ec == 0) {
            return;
        }
        long nanoTime = System.nanoTime() / 1000;
        if (nanoTime - this.ks >= WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS) {
            long[] jArr = this.ki;
            int i2 = this.kB;
            jArr[i2] = ec - nanoTime;
            this.kB = (i2 + 1) % 10;
            int i3 = this.kC;
            if (i3 < 10) {
                this.kC = i3 + 1;
            }
            this.ks = nanoTime;
            this.kr = 0L;
            int i4 = 0;
            while (true) {
                int i5 = this.kC;
                if (i4 >= i5) {
                    break;
                }
                this.kr += this.ki[i4] / i5;
                i4++;
            }
        }
        if (this.kn) {
            return;
        }
        h(nanoTime, ec);
        N(nanoTime);
    }

    private void h(long j2, long j3) {
        i iVar = (i) com.applovin.exoplayer2.l.a.checkNotNull(this.kl);
        if (iVar.G(j2)) {
            long dV = iVar.dV();
            long dW = iVar.dW();
            if (Math.abs(dV - j2) > 5000000) {
                this.kh.b(dW, dV, j2, j3);
                iVar.dS();
            } else if (Math.abs(O(dW) - j3) > 5000000) {
                this.kh.a(dW, dV, j2, j3);
                iVar.dS();
            } else {
                iVar.dT();
            }
        }
    }

    private void N(long j2) {
        Method method;
        if (!this.kw || (method = this.kt) == null || j2 - this.kx < 500000) {
            return;
        }
        try {
            long intValue = (((Integer) ai.R((Integer) method.invoke(com.applovin.exoplayer2.l.a.checkNotNull(this.kc), new Object[0]))).intValue() * 1000) - this.ko;
            this.ku = intValue;
            long max = Math.max(intValue, 0L);
            this.ku = max;
            if (max > 5000000) {
                this.kh.P(max);
                this.ku = 0L;
            }
        } catch (Exception unused) {
            this.kt = null;
        }
        this.kx = j2;
    }

    private long O(long j2) {
        return (j2 * 1000000) / this.km;
    }

    private void ea() {
        this.kr = 0L;
        this.kC = 0;
        this.kB = 0;
        this.ks = 0L;
        this.kI = 0L;
        this.kL = 0L;
        this.kq = false;
    }

    private boolean eb() {
        return this.kn && ((AudioTrack) com.applovin.exoplayer2.l.a.checkNotNull(this.kc)).getPlayState() == 2 && ed() == 0;
    }

    private static boolean ay(int i2) {
        return ai.acV < 23 && (i2 == 5 || i2 == 6);
    }

    private long ec() {
        return O(ed());
    }

    private long ed() {
        AudioTrack audioTrack = (AudioTrack) com.applovin.exoplayer2.l.a.checkNotNull(this.kc);
        if (this.kD != C.TIME_UNSET) {
            return Math.min(this.kG, this.kF + ((((SystemClock.elapsedRealtime() * 1000) - this.kD) * this.km) / 1000000));
        }
        int playState = audioTrack.getPlayState();
        if (playState == 1) {
            return 0L;
        }
        long playbackHeadPosition = audioTrack.getPlaybackHeadPosition() & 4294967295L;
        if (this.kn) {
            if (playState == 2 && playbackHeadPosition == 0) {
                this.kA = this.ky;
            }
            playbackHeadPosition += this.kA;
        }
        if (ai.acV <= 29) {
            if (playbackHeadPosition == 0 && this.ky > 0 && playState == 3) {
                if (this.kE == C.TIME_UNSET) {
                    this.kE = SystemClock.elapsedRealtime();
                }
                return this.ky;
            }
            this.kE = C.TIME_UNSET;
        }
        if (this.ky > playbackHeadPosition) {
            this.kz++;
        }
        this.ky = playbackHeadPosition;
        return playbackHeadPosition + (this.kz << 32);
    }
}
