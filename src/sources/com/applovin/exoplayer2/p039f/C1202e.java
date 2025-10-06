package com.applovin.exoplayer2.p039f;

import com.applovin.exoplayer2.C1468v;
import com.applovin.exoplayer2.p023b.C0927r;
import com.applovin.exoplayer2.p024c.C0945g;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1409q;
import java.nio.ByteBuffer;

/* renamed from: com.applovin.exoplayer2.f.e */
/* loaded from: classes.dex */
final class C1202e {

    /* renamed from: Hd */
    private long f3815Hd;

    /* renamed from: He */
    private long f3816He;

    /* renamed from: Hf */
    private boolean f3817Hf;

    C1202e() {
    }

    /* renamed from: Y */
    public void m4601Y() {
        this.f3815Hd = 0L;
        this.f3816He = 0L;
        this.f3817Hf = false;
    }

    /* renamed from: a */
    public long m4602a(C1468v c1468v, C0945g c0945g) {
        if (this.f3816He == 0) {
            this.f3815Hd = c0945g.f2304rJ;
        }
        if (this.f3817Hf) {
            return c0945g.f2304rJ;
        }
        ByteBuffer byteBuffer = (ByteBuffer) C1383a.checkNotNull(c0945g.f2302rH);
        int i2 = 0;
        for (int i3 = 0; i3 < 4; i3++) {
            i2 = (i2 << 8) | (byteBuffer.get(i3) & 255);
        }
        int m3138aH = C0927r.m3138aH(i2);
        if (m3138aH == -1) {
            this.f3817Hf = true;
            this.f3816He = 0L;
            this.f3815Hd = c0945g.f2304rJ;
            C1409q.m6001h("C2Mp3TimestampTracker", "MPEG audio header is invalid.");
            return c0945g.f2304rJ;
        }
        long m4600aK = m4600aK(c1468v.f5521dM);
        this.f3816He += m3138aH;
        return m4600aK;
    }

    /* renamed from: k */
    public long m4603k(C1468v c1468v) {
        return m4600aK(c1468v.f5521dM);
    }

    /* renamed from: aK */
    private long m4600aK(long j2) {
        return this.f3815Hd + Math.max(0L, ((this.f3816He - 529) * 1000000) / j2);
    }
}
