package com.applovin.exoplayer2.p039f;

import com.applovin.exoplayer2.p024c.C0945g;
import com.applovin.exoplayer2.p063l.C1383a;
import java.nio.ByteBuffer;

/* renamed from: com.applovin.exoplayer2.f.d */
/* loaded from: classes.dex */
final class C1201d extends C0945g {

    /* renamed from: Hb */
    private long f3812Hb;

    /* renamed from: Hc */
    private int f3813Hc;

    /* renamed from: jA */
    private int f3814jA;

    public C1201d() {
        super(2);
        this.f3813Hc = 32;
    }

    @Override // com.applovin.exoplayer2.p024c.C0945g, com.applovin.exoplayer2.p024c.AbstractC0939a
    public void clear() {
        super.clear();
        this.f3814jA = 0;
    }

    /* renamed from: cQ */
    public void m4594cQ(int i2) {
        C1383a.checkArgument(i2 > 0);
        this.f3813Hc = i2;
    }

    /* renamed from: jQ */
    public long m4597jQ() {
        return this.f2304rJ;
    }

    /* renamed from: jR */
    public long m4598jR() {
        return this.f3812Hb;
    }

    /* renamed from: iI */
    public int m4596iI() {
        return this.f3814jA;
    }

    /* renamed from: jS */
    public boolean m4599jS() {
        return this.f3814jA > 0;
    }

    /* renamed from: d */
    public boolean m4595d(C0945g c0945g) {
        C1383a.checkArgument(!c0945g.m3280hg());
        C1383a.checkArgument(!c0945g.m3263ha());
        C1383a.checkArgument(!c0945g.m3261gY());
        if (!m4593e(c0945g)) {
            return false;
        }
        int i2 = this.f3814jA;
        this.f3814jA = i2 + 1;
        if (i2 == 0) {
            this.f2304rJ = c0945g.f2304rJ;
            if (c0945g.m3262gZ()) {
                m3256bs(1);
            }
        }
        if (c0945g.m3260gX()) {
            m3256bs(Integer.MIN_VALUE);
        }
        ByteBuffer byteBuffer = c0945g.f2302rH;
        if (byteBuffer != null) {
            m3279by(byteBuffer.remaining());
            this.f2302rH.put(byteBuffer);
        }
        this.f3812Hb = c0945g.f2304rJ;
        return true;
    }

    /* renamed from: e */
    private boolean m4593e(C0945g c0945g) {
        if (!m4599jS()) {
            return true;
        }
        if (this.f3814jA >= this.f3813Hc || c0945g.m3260gX() != m3260gX()) {
            return false;
        }
        ByteBuffer byteBuffer = c0945g.f2302rH;
        return byteBuffer == null || this.f2302rH == null || this.f2302rH.position() + byteBuffer.remaining() <= 3072000;
    }
}
