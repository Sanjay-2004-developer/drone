package com.applovin.exoplayer2.b;

import com.applovin.exoplayer2.b.f;
import com.applovin.exoplayer2.l.ai;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;

/* loaded from: classes.dex */
public final class w implements f {
    private ByteBuffer kS;
    private ByteBuffer kT;
    private boolean kU;
    private int nm;
    private boolean nn;
    private v no;
    private ShortBuffer np;
    private long nq;
    private long nr;
    private float gD = 1.0f;
    private float gE = 1.0f;
    private f.a kQ = f.a.jP;
    private f.a kR = f.a.jP;
    private f.a kO = f.a.jP;
    private f.a kP = f.a.jP;

    public w() {
        ByteBuffer byteBuffer = jO;
        this.kS = byteBuffer;
        this.np = byteBuffer.asShortBuffer();
        this.kT = jO;
        this.nm = -1;
    }

    public void l(float f2) {
        if (this.gD != f2) {
            this.gD = f2;
            this.nn = true;
        }
    }

    public void m(float f2) {
        if (this.gE != f2) {
            this.gE = f2;
            this.nn = true;
        }
    }

    public long U(long j2) {
        if (this.nr >= 1024) {
            long eN = this.nq - ((v) com.applovin.exoplayer2.l.a.checkNotNull(this.no)).eN();
            if (this.kP.dM == this.kO.dM) {
                return ai.e(j2, eN, this.nr);
            }
            return ai.e(j2, eN * this.kP.dM, this.nr * this.kO.dM);
        }
        return (long) (this.gD * j2);
    }

    @Override // com.applovin.exoplayer2.b.f
    public f.a a(f.a aVar) throws f.b {
        if (aVar.jQ != 2) {
            throw new f.b(aVar);
        }
        int i2 = this.nm;
        if (i2 == -1) {
            i2 = aVar.dM;
        }
        this.kQ = aVar;
        f.a aVar2 = new f.a(i2, aVar.dL, 2);
        this.kR = aVar2;
        this.nn = true;
        return aVar2;
    }

    @Override // com.applovin.exoplayer2.b.f
    public boolean isActive() {
        return this.kR.dM != -1 && (Math.abs(this.gD - 1.0f) >= 1.0E-4f || Math.abs(this.gE - 1.0f) >= 1.0E-4f || this.kR.dM != this.kQ.dM);
    }

    @Override // com.applovin.exoplayer2.b.f
    public void d(ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
            v vVar = (v) com.applovin.exoplayer2.l.a.checkNotNull(this.no);
            ShortBuffer asShortBuffer = byteBuffer.asShortBuffer();
            int remaining = byteBuffer.remaining();
            this.nq += remaining;
            vVar.a(asShortBuffer);
            byteBuffer.position(byteBuffer.position() + remaining);
        }
    }

    @Override // com.applovin.exoplayer2.b.f
    public void dG() {
        v vVar = this.no;
        if (vVar != null) {
            vVar.dG();
        }
        this.kU = true;
    }

    @Override // com.applovin.exoplayer2.b.f
    public ByteBuffer dH() {
        int eO;
        v vVar = this.no;
        if (vVar != null && (eO = vVar.eO()) > 0) {
            if (this.kS.capacity() < eO) {
                ByteBuffer order = ByteBuffer.allocateDirect(eO).order(ByteOrder.nativeOrder());
                this.kS = order;
                this.np = order.asShortBuffer();
            } else {
                this.kS.clear();
                this.np.clear();
            }
            vVar.b(this.np);
            this.nr += eO;
            this.kS.limit(eO);
            this.kT = this.kS;
        }
        ByteBuffer byteBuffer = this.kT;
        this.kT = jO;
        return byteBuffer;
    }

    @Override // com.applovin.exoplayer2.b.f
    public boolean cR() {
        v vVar;
        return this.kU && ((vVar = this.no) == null || vVar.eO() == 0);
    }

    @Override // com.applovin.exoplayer2.b.f
    public void dI() {
        if (isActive()) {
            f.a aVar = this.kQ;
            this.kO = aVar;
            this.kP = this.kR;
            if (this.nn) {
                this.no = new v(aVar.dM, this.kO.dL, this.gD, this.gE, this.kP.dM);
            } else {
                v vVar = this.no;
                if (vVar != null) {
                    vVar.dI();
                }
            }
        }
        this.kT = jO;
        this.nq = 0L;
        this.nr = 0L;
        this.kU = false;
    }

    @Override // com.applovin.exoplayer2.b.f
    public void Y() {
        this.gD = 1.0f;
        this.gE = 1.0f;
        this.kQ = f.a.jP;
        this.kR = f.a.jP;
        this.kO = f.a.jP;
        this.kP = f.a.jP;
        ByteBuffer byteBuffer = jO;
        this.kS = byteBuffer;
        this.np = byteBuffer.asShortBuffer();
        this.kT = jO;
        this.nm = -1;
        this.nn = false;
        this.no = null;
        this.nq = 0L;
        this.nr = 0L;
        this.kU = false;
    }
}
