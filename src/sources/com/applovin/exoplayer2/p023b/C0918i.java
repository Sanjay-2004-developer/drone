package com.applovin.exoplayer2.p023b;

import android.media.AudioTimestamp;
import android.media.AudioTrack;
import androidx.work.WorkRequest;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;

/* renamed from: com.applovin.exoplayer2.b.i */
/* loaded from: classes.dex */
final class C0918i {

    /* renamed from: Z */
    private int f2001Z;

    /* renamed from: jX */
    private final a f2002jX;

    /* renamed from: jY */
    private long f2003jY;

    /* renamed from: jZ */
    private long f2004jZ;

    /* renamed from: ka */
    private long f2005ka;

    /* renamed from: kb */
    private long f2006kb;

    public C0918i(AudioTrack audioTrack) {
        if (C1392ai.acV >= 19) {
            this.f2002jX = new a(audioTrack);
            m2982Y();
        } else {
            this.f2002jX = null;
            m2980ax(3);
        }
    }

    /* renamed from: G */
    public boolean m2981G(long j2) {
        a aVar = this.f2002jX;
        if (aVar == null || j2 - this.f2005ka < this.f2004jZ) {
            return false;
        }
        this.f2005ka = j2;
        boolean m2990dX = aVar.m2990dX();
        int i2 = this.f2001Z;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 != 4) {
                            throw new IllegalStateException();
                        }
                    } else if (m2990dX) {
                        m2982Y();
                    }
                } else if (!m2990dX) {
                    m2982Y();
                }
            } else if (!m2990dX) {
                m2982Y();
            } else if (this.f2002jX.m2989dW() > this.f2006kb) {
                m2980ax(2);
            }
        } else if (m2990dX) {
            if (this.f2002jX.m2988dV() < this.f2003jY) {
                return false;
            }
            this.f2006kb = this.f2002jX.m2989dW();
            m2980ax(1);
        } else if (j2 - this.f2003jY > 500000) {
            m2980ax(3);
        }
        return m2990dX;
    }

    /* renamed from: dS */
    public void m2983dS() {
        m2980ax(4);
    }

    /* renamed from: dT */
    public void m2984dT() {
        if (this.f2001Z == 4) {
            m2982Y();
        }
    }

    /* renamed from: dU */
    public boolean m2985dU() {
        return this.f2001Z == 2;
    }

    /* renamed from: Y */
    public void m2982Y() {
        if (this.f2002jX != null) {
            m2980ax(0);
        }
    }

    /* renamed from: dV */
    public long m2986dV() {
        a aVar = this.f2002jX;
        return aVar != null ? aVar.m2988dV() : C7963C.TIME_UNSET;
    }

    /* renamed from: dW */
    public long m2987dW() {
        a aVar = this.f2002jX;
        if (aVar != null) {
            return aVar.m2989dW();
        }
        return -1L;
    }

    /* renamed from: ax */
    private void m2980ax(int i2) {
        this.f2001Z = i2;
        if (i2 == 0) {
            this.f2005ka = 0L;
            this.f2006kb = -1L;
            this.f2003jY = System.nanoTime() / 1000;
            this.f2004jZ = WorkRequest.MIN_BACKOFF_MILLIS;
            return;
        }
        if (i2 == 1) {
            this.f2004jZ = WorkRequest.MIN_BACKOFF_MILLIS;
            return;
        }
        if (i2 == 2 || i2 == 3) {
            this.f2004jZ = 10000000L;
        } else {
            if (i2 == 4) {
                this.f2004jZ = 500000L;
                return;
            }
            throw new IllegalStateException();
        }
    }

    /* renamed from: com.applovin.exoplayer2.b.i$a */
    private static final class a {

        /* renamed from: kc */
        private final AudioTrack f2007kc;

        /* renamed from: kd */
        private final AudioTimestamp f2008kd = new AudioTimestamp();

        /* renamed from: ke */
        private long f2009ke;

        /* renamed from: kf */
        private long f2010kf;

        /* renamed from: kg */
        private long f2011kg;

        public a(AudioTrack audioTrack) {
            this.f2007kc = audioTrack;
        }

        /* renamed from: dX */
        public boolean m2990dX() {
            boolean timestamp = this.f2007kc.getTimestamp(this.f2008kd);
            if (timestamp) {
                long j2 = this.f2008kd.framePosition;
                if (this.f2010kf > j2) {
                    this.f2009ke++;
                }
                this.f2010kf = j2;
                this.f2011kg = j2 + (this.f2009ke << 32);
            }
            return timestamp;
        }

        /* renamed from: dV */
        public long m2988dV() {
            return this.f2008kd.nanoTime / 1000;
        }

        /* renamed from: dW */
        public long m2989dW() {
            return this.f2011kg;
        }
    }
}
