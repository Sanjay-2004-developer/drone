package com.applovin.exoplayer2.p028e.p034f;

import com.applovin.exoplayer2.p023b.C0927r;
import com.applovin.exoplayer2.p028e.C1193w;
import com.applovin.exoplayer2.p028e.InterfaceC1192v;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.applovin.exoplayer2.p063l.C1409q;
import com.applovin.exoplayer2.p063l.C1417y;

/* renamed from: com.applovin.exoplayer2.e.f.f */
/* loaded from: classes.dex */
final class C1116f implements InterfaceC1115e {

    /* renamed from: fH */
    private final long f3046fH;

    /* renamed from: tU */
    private final long[] f3047tU;

    /* renamed from: uP */
    private final long[] f3048uP;

    /* renamed from: yO */
    private final long f3049yO;

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1192v
    /* renamed from: hU */
    public boolean mo3829hU() {
        return true;
    }

    /* renamed from: a */
    public static C1116f m4053a(long j2, long j3, C0927r.a aVar, C1417y c1417y) {
        int m6098po;
        c1417y.m6078fz(10);
        int m6107px = c1417y.m6107px();
        if (m6107px <= 0) {
            return null;
        }
        int i2 = aVar.f2159dM;
        long m5898e = C1392ai.m5898e(m6107px, (i2 >= 32000 ? 1152 : 576) * 1000000, i2);
        int m6099pp = c1417y.m6099pp();
        int m6099pp2 = c1417y.m6099pp();
        int m6099pp3 = c1417y.m6099pp();
        c1417y.m6078fz(2);
        long j4 = j3 + aVar.f2162jz;
        long[] jArr = new long[m6099pp];
        long[] jArr2 = new long[m6099pp];
        int i3 = 0;
        long j5 = j3;
        while (i3 < m6099pp) {
            int i4 = m6099pp2;
            long j6 = j4;
            jArr[i3] = (i3 * m5898e) / m6099pp;
            jArr2[i3] = Math.max(j5, j6);
            if (m6099pp3 == 1) {
                m6098po = c1417y.m6098po();
            } else if (m6099pp3 == 2) {
                m6098po = c1417y.m6099pp();
            } else if (m6099pp3 == 3) {
                m6098po = c1417y.m6103pt();
            } else {
                if (m6099pp3 != 4) {
                    return null;
                }
                m6098po = c1417y.m6085pD();
            }
            j5 += m6098po * i4;
            i3++;
            j4 = j6;
            m6099pp2 = i4;
        }
        if (j2 != -1 && j2 != j5) {
            C1409q.m6001h("VbriSeeker", "VBRI data size mismatch: " + j2 + ", " + j5);
        }
        return new C1116f(jArr, jArr2, m5898e, j5);
    }

    private C1116f(long[] jArr, long[] jArr2, long j2, long j3) {
        this.f3047tU = jArr;
        this.f3048uP = jArr2;
        this.f3046fH = j2;
        this.f3049yO = j3;
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1192v
    /* renamed from: ai */
    public InterfaceC1192v.a mo3827ai(long j2) {
        int m5853a = C1392ai.m5853a(this.f3047tU, j2, true, true);
        C1193w c1193w = new C1193w(this.f3047tU[m5853a], this.f3048uP[m5853a]);
        if (c1193w.f3738rJ >= j2 || m5853a == this.f3047tU.length - 1) {
            return new InterfaceC1192v.a(c1193w);
        }
        int i2 = m5853a + 1;
        return new InterfaceC1192v.a(c1193w, new C1193w(this.f3047tU[i2], this.f3048uP[i2]));
    }

    @Override // com.applovin.exoplayer2.p028e.p034f.InterfaceC1115e
    /* renamed from: aq */
    public long mo4030aq(long j2) {
        return this.f3047tU[C1392ai.m5853a(this.f3048uP, j2, true, true)];
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1192v
    /* renamed from: dd */
    public long mo3828dd() {
        return this.f3046fH;
    }

    @Override // com.applovin.exoplayer2.p028e.p034f.InterfaceC1115e
    /* renamed from: iF */
    public long mo4031iF() {
        return this.f3049yO;
    }
}
