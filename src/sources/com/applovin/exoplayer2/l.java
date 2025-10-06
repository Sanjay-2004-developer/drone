package com.applovin.exoplayer2;

import com.mbridge.msdk.playercommon.exoplayer2.C;

/* loaded from: classes.dex */
public class l implements aa {
    private final com.applovin.exoplayer2.k.m aM;
    private final long aN;
    private final long aO;
    private final long aP;
    private final long aQ;
    private final int aR;
    private final boolean aS;
    private final long aT;
    private final boolean aU;
    private int aV;
    private boolean aW;

    public l() {
        this(new com.applovin.exoplayer2.k.m(true, 65536), 50000, 50000, 2500, 5000, -1, false, 0, false);
    }

    protected l(com.applovin.exoplayer2.k.m mVar, int i2, int i3, int i4, int i5, int i6, boolean z, int i7, boolean z2) {
        a(i4, 0, "bufferForPlaybackMs", "0");
        a(i5, 0, "bufferForPlaybackAfterRebufferMs", "0");
        a(i2, i4, "minBufferMs", "bufferForPlaybackMs");
        a(i2, i5, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        a(i3, i2, "maxBufferMs", "minBufferMs");
        a(i7, 0, "backBufferDurationMs", "0");
        this.aM = mVar;
        this.aN = h.g(i2);
        this.aO = h.g(i3);
        this.aP = h.g(i4);
        this.aQ = h.g(i5);
        this.aR = i6;
        this.aV = i6 == -1 ? C.DEFAULT_VIDEO_BUFFER_SIZE : i6;
        this.aS = z;
        this.aT = h.g(i7);
        this.aU = z2;
    }

    @Override // com.applovin.exoplayer2.aa
    public void ap() {
        e(false);
    }

    @Override // com.applovin.exoplayer2.aa
    public void a(ar[] arVarArr, com.applovin.exoplayer2.h.ad adVar, com.applovin.exoplayer2.j.d[] dVarArr) {
        int i2 = this.aR;
        if (i2 == -1) {
            i2 = a(arVarArr, dVarArr);
        }
        this.aV = i2;
        this.aM.fj(i2);
    }

    @Override // com.applovin.exoplayer2.aa
    public void ab() {
        e(true);
    }

    @Override // com.applovin.exoplayer2.aa
    public void aq() {
        e(true);
    }

    @Override // com.applovin.exoplayer2.aa
    public com.applovin.exoplayer2.k.b ar() {
        return this.aM;
    }

    @Override // com.applovin.exoplayer2.aa
    public long as() {
        return this.aT;
    }

    @Override // com.applovin.exoplayer2.aa
    public boolean at() {
        return this.aU;
    }

    @Override // com.applovin.exoplayer2.aa
    public boolean b(long j2, long j3, float f2) {
        boolean z = true;
        boolean z2 = this.aM.ok() >= this.aV;
        long j4 = this.aN;
        if (f2 > 1.0f) {
            j4 = Math.min(com.applovin.exoplayer2.l.ai.a(j4, f2), this.aO);
        }
        if (j3 < Math.max(j4, 500000L)) {
            if (!this.aS && z2) {
                z = false;
            }
            this.aW = z;
            if (!z && j3 < 500000) {
                com.applovin.exoplayer2.l.q.h("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
            }
        } else if (j3 >= this.aO || z2) {
            this.aW = false;
        }
        return this.aW;
    }

    @Override // com.applovin.exoplayer2.aa
    public boolean a(long j2, float f2, boolean z, long j3) {
        long b2 = com.applovin.exoplayer2.l.ai.b(j2, f2);
        long j4 = z ? this.aQ : this.aP;
        if (j3 != C.TIME_UNSET) {
            j4 = Math.min(j3 / 2, j4);
        }
        return j4 <= 0 || b2 >= j4 || (!this.aS && this.aM.ok() >= this.aV);
    }

    protected int a(ar[] arVarArr, com.applovin.exoplayer2.j.d[] dVarArr) {
        int i2 = 0;
        for (int i3 = 0; i3 < arVarArr.length; i3++) {
            if (dVarArr[i3] != null) {
                i2 += s(arVarArr[i3].M());
            }
        }
        return Math.max(C.DEFAULT_VIDEO_BUFFER_SIZE, i2);
    }

    private void e(boolean z) {
        int i2 = this.aR;
        if (i2 == -1) {
            i2 = C.DEFAULT_VIDEO_BUFFER_SIZE;
        }
        this.aV = i2;
        this.aW = false;
        if (z) {
            this.aM.Y();
        }
    }

    private static int s(int i2) {
        switch (i2) {
            case -2:
                return 0;
            case -1:
            default:
                throw new IllegalArgumentException();
            case 0:
                return 144310272;
            case 1:
                return C.DEFAULT_VIDEO_BUFFER_SIZE;
            case 2:
                return 131072000;
            case 3:
            case 4:
            case 5:
            case 6:
                return 131072;
        }
    }

    private static void a(int i2, int i3, String str, String str2) {
        com.applovin.exoplayer2.l.a.checkArgument(i2 >= i3, str + " cannot be less than " + str2);
    }
}
