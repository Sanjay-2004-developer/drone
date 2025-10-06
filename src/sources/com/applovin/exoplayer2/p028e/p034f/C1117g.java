package com.applovin.exoplayer2.p028e.p034f;

import com.applovin.exoplayer2.p023b.C0927r;
import com.applovin.exoplayer2.p028e.C1193w;
import com.applovin.exoplayer2.p028e.InterfaceC1192v;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.applovin.exoplayer2.p063l.C1409q;
import com.applovin.exoplayer2.p063l.C1417y;

/* renamed from: com.applovin.exoplayer2.e.f.g */
/* loaded from: classes.dex */
final class C1117g implements InterfaceC1115e {

    /* renamed from: fH */
    private final long f3050fH;

    /* renamed from: tX */
    private final long f3051tX;

    /* renamed from: yO */
    private final long f3052yO;

    /* renamed from: zi */
    private final long f3053zi;

    /* renamed from: zj */
    private final int f3054zj;

    /* renamed from: zk */
    private final long[] f3055zk;

    /* renamed from: b */
    public static C1117g m4054b(long j2, long j3, C0927r.a aVar, C1417y c1417y) {
        int m6085pD;
        int i2 = aVar.f2165mJ;
        int i3 = aVar.f2159dM;
        int m6107px = c1417y.m6107px();
        if ((m6107px & 1) != 1 || (m6085pD = c1417y.m6085pD()) == 0) {
            return null;
        }
        long m5898e = C1392ai.m5898e(m6085pD, i2 * 1000000, i3);
        if ((m6107px & 6) != 6) {
            return new C1117g(j3, aVar.f2162jz, m5898e);
        }
        long m6105pv = c1417y.m6105pv();
        long[] jArr = new long[100];
        for (int i4 = 0; i4 < 100; i4++) {
            jArr[i4] = c1417y.m6098po();
        }
        if (j2 != -1) {
            long j4 = j3 + m6105pv;
            if (j2 != j4) {
                C1409q.m6001h("XingSeeker", "XING data size mismatch: " + j2 + ", " + j4);
            }
        }
        return new C1117g(j3, aVar.f2162jz, m5898e, m6105pv, jArr);
    }

    private C1117g(long j2, int i2, long j3) {
        this(j2, i2, j3, -1L, null);
    }

    private C1117g(long j2, int i2, long j3, long j4, long[] jArr) {
        this.f3053zi = j2;
        this.f3054zj = i2;
        this.f3050fH = j3;
        this.f3055zk = jArr;
        this.f3051tX = j4;
        this.f3052yO = j4 != -1 ? j2 + j4 : -1L;
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1192v
    /* renamed from: hU */
    public boolean mo3829hU() {
        return this.f3055zk != null;
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1192v
    /* renamed from: ai */
    public InterfaceC1192v.a mo3827ai(long j2) {
        if (!mo3829hU()) {
            return new InterfaceC1192v.a(new C1193w(0L, this.f3053zi + this.f3054zj));
        }
        long m5879b = C1392ai.m5879b(j2, 0L, this.f3050fH);
        double d2 = (m5879b * 100.0d) / this.f3050fH;
        double d3 = 0.0d;
        if (d2 > 0.0d) {
            if (d2 >= 100.0d) {
                d3 = 256.0d;
            } else {
                int i2 = (int) d2;
                double d4 = ((long[]) C1383a.m5792N(this.f3055zk))[i2];
                d3 = d4 + ((d2 - i2) * ((i2 == 99 ? 256.0d : r3[i2 + 1]) - d4));
            }
        }
        return new InterfaceC1192v.a(new C1193w(m5879b, this.f3053zi + C1392ai.m5879b(Math.round((d3 / 256.0d) * this.f3051tX), this.f3054zj, this.f3051tX - 1)));
    }

    @Override // com.applovin.exoplayer2.p028e.p034f.InterfaceC1115e
    /* renamed from: aq */
    public long mo4030aq(long j2) {
        long j3 = j2 - this.f3053zi;
        if (!mo3829hU() || j3 <= this.f3054zj) {
            return 0L;
        }
        long[] jArr = (long[]) C1383a.m5792N(this.f3055zk);
        double d2 = (j3 * 256.0d) / this.f3051tX;
        int m5853a = C1392ai.m5853a(jArr, (long) d2, true, true);
        long m4055ce = m4055ce(m5853a);
        long j4 = jArr[m5853a];
        int i2 = m5853a + 1;
        long m4055ce2 = m4055ce(i2);
        return m4055ce + Math.round((j4 == (m5853a == 99 ? 256L : jArr[i2]) ? 0.0d : (d2 - j4) / (r0 - j4)) * (m4055ce2 - m4055ce));
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1192v
    /* renamed from: dd */
    public long mo3828dd() {
        return this.f3050fH;
    }

    @Override // com.applovin.exoplayer2.p028e.p034f.InterfaceC1115e
    /* renamed from: iF */
    public long mo4031iF() {
        return this.f3052yO;
    }

    /* renamed from: ce */
    private long m4055ce(int i2) {
        return (this.f3050fH * i2) / 100;
    }
}
