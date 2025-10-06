package com.applovin.exoplayer2.b;

import android.media.AudioTimestamp;
import android.media.AudioTrack;
import androidx.work.WorkRequest;
import com.applovin.exoplayer2.l.ai;
import com.mbridge.msdk.playercommon.exoplayer2.C;

/* loaded from: classes.dex */
final class i {
    private int Z;
    private final a jX;
    private long jY;
    private long jZ;
    private long ka;
    private long kb;

    public i(AudioTrack audioTrack) {
        if (ai.acV >= 19) {
            this.jX = new a(audioTrack);
            Y();
        } else {
            this.jX = null;
            ax(3);
        }
    }

    public boolean G(long j2) {
        a aVar = this.jX;
        if (aVar == null || j2 - this.ka < this.jZ) {
            return false;
        }
        this.ka = j2;
        boolean dX = aVar.dX();
        int i2 = this.Z;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 != 4) {
                            throw new IllegalStateException();
                        }
                    } else if (dX) {
                        Y();
                    }
                } else if (!dX) {
                    Y();
                }
            } else if (!dX) {
                Y();
            } else if (this.jX.dW() > this.kb) {
                ax(2);
            }
        } else if (dX) {
            if (this.jX.dV() < this.jY) {
                return false;
            }
            this.kb = this.jX.dW();
            ax(1);
        } else if (j2 - this.jY > 500000) {
            ax(3);
        }
        return dX;
    }

    public void dS() {
        ax(4);
    }

    public void dT() {
        if (this.Z == 4) {
            Y();
        }
    }

    public boolean dU() {
        return this.Z == 2;
    }

    public void Y() {
        if (this.jX != null) {
            ax(0);
        }
    }

    public long dV() {
        a aVar = this.jX;
        return aVar != null ? aVar.dV() : C.TIME_UNSET;
    }

    public long dW() {
        a aVar = this.jX;
        if (aVar != null) {
            return aVar.dW();
        }
        return -1L;
    }

    private void ax(int i2) {
        this.Z = i2;
        if (i2 == 0) {
            this.ka = 0L;
            this.kb = -1L;
            this.jY = System.nanoTime() / 1000;
            this.jZ = WorkRequest.MIN_BACKOFF_MILLIS;
            return;
        }
        if (i2 == 1) {
            this.jZ = WorkRequest.MIN_BACKOFF_MILLIS;
            return;
        }
        if (i2 == 2 || i2 == 3) {
            this.jZ = 10000000L;
        } else {
            if (i2 == 4) {
                this.jZ = 500000L;
                return;
            }
            throw new IllegalStateException();
        }
    }

    private static final class a {
        private final AudioTrack kc;
        private final AudioTimestamp kd = new AudioTimestamp();
        private long ke;
        private long kf;
        private long kg;

        public a(AudioTrack audioTrack) {
            this.kc = audioTrack;
        }

        public boolean dX() {
            boolean timestamp = this.kc.getTimestamp(this.kd);
            if (timestamp) {
                long j2 = this.kd.framePosition;
                if (this.kf > j2) {
                    this.ke++;
                }
                this.kf = j2;
                this.kg = j2 + (this.ke << 32);
            }
            return timestamp;
        }

        public long dV() {
            return this.kd.nanoTime / 1000;
        }

        public long dW() {
            return this.kg;
        }
    }
}
