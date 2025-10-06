package com.applovin.exoplayer2.l;

import com.applovin.exoplayer2.am;

/* loaded from: classes.dex */
public final class ac implements s {
    private boolean GL;
    private long acM;
    private long acN;
    private final d bR;
    private am gy = am.gC;

    public ac(d dVar) {
        this.bR = dVar;
    }

    public void start() {
        if (this.GL) {
            return;
        }
        this.acN = this.bR.oK();
        this.GL = true;
    }

    public void W() {
        if (this.GL) {
            d(au());
            this.GL = false;
        }
    }

    public void d(long j2) {
        this.acM = j2;
        if (this.GL) {
            this.acN = this.bR.oK();
        }
    }

    @Override // com.applovin.exoplayer2.l.s
    public long au() {
        long x;
        long j2 = this.acM;
        if (!this.GL) {
            return j2;
        }
        long oK = this.bR.oK() - this.acN;
        if (this.gy.gD == 1.0f) {
            x = com.applovin.exoplayer2.h.g(oK);
        } else {
            x = this.gy.x(oK);
        }
        return j2 + x;
    }

    @Override // com.applovin.exoplayer2.l.s
    public void a(am amVar) {
        if (this.GL) {
            d(au());
        }
        this.gy = amVar;
    }

    @Override // com.applovin.exoplayer2.l.s
    public am av() {
        return this.gy;
    }
}
