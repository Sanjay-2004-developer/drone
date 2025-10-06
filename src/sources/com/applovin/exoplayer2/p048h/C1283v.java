package com.applovin.exoplayer2.p048h;

import com.applovin.exoplayer2.p024c.C0941c;
import com.applovin.exoplayer2.p024c.C0945g;
import com.applovin.exoplayer2.p028e.InterfaceC1194x;
import com.applovin.exoplayer2.p048h.C1284w;
import com.applovin.exoplayer2.p062k.C1354a;
import com.applovin.exoplayer2.p062k.InterfaceC1357b;
import com.applovin.exoplayer2.p062k.InterfaceC1362g;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.applovin.exoplayer2.p063l.C1417y;
import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* renamed from: com.applovin.exoplayer2.h.v */
/* loaded from: classes.dex */
class C1283v {

    /* renamed from: Dh */
    private long f4297Dh;

    /* renamed from: Lu */
    private final InterfaceC1357b f4298Lu;

    /* renamed from: MK */
    private final int f4299MK;

    /* renamed from: ML */
    private a f4300ML;

    /* renamed from: MM */
    private a f4301MM;

    /* renamed from: MN */
    private a f4302MN;

    /* renamed from: uO */
    private final C1417y f4303uO;

    public C1283v(InterfaceC1357b interfaceC1357b) {
        this.f4298Lu = interfaceC1357b;
        int mo5679oc = interfaceC1357b.mo5679oc();
        this.f4299MK = mo5679oc;
        this.f4303uO = new C1417y(32);
        a aVar = new a(0L, mo5679oc);
        this.f4300ML = aVar;
        this.f4301MM = aVar;
        this.f4302MN = aVar;
    }

    /* renamed from: Y */
    public void m5083Y() {
        m5079a(this.f4300ML);
        a aVar = new a(0L, this.f4299MK);
        this.f4300ML = aVar;
        this.f4301MM = aVar;
        this.f4302MN = aVar;
        this.f4297Dh = 0L;
        this.f4298Lu.mo5678ob();
    }

    /* renamed from: lt */
    public void m5089lt() {
        this.f4301MM = this.f4300ML;
    }

    /* renamed from: a */
    public void m5085a(C0945g c0945g, C1284w.a aVar) {
        this.f4301MM = m5078a(this.f4301MM, c0945g, aVar, this.f4303uO);
    }

    /* renamed from: b */
    public void m5087b(C0945g c0945g, C1284w.a aVar) {
        m5078a(this.f4301MM, c0945g, aVar, this.f4303uO);
    }

    /* renamed from: aY */
    public void m5086aY(long j2) {
        if (j2 == -1) {
            return;
        }
        while (j2 >= this.f4300ML.f4308zl) {
            this.f4298Lu.mo5675a(this.f4300ML.f4306MQ);
            this.f4300ML = this.f4300ML.m5093lv();
        }
        if (this.f4301MM.f4304MO < this.f4300ML.f4304MO) {
            this.f4301MM = this.f4300ML;
        }
    }

    /* renamed from: lu */
    public long m5090lu() {
        return this.f4297Dh;
    }

    /* renamed from: a */
    public int m5084a(InterfaceC1362g interfaceC1362g, int i2, boolean z) throws IOException {
        int read = interfaceC1362g.read(this.f4302MN.f4306MQ.f4958tf, this.f4302MN.m5092aZ(this.f4297Dh), m5081dN(i2));
        if (read != -1) {
            m5082dO(read);
            return read;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    /* renamed from: c */
    public void m5088c(C1417y c1417y, int i2) {
        while (i2 > 0) {
            int m5081dN = m5081dN(i2);
            c1417y.m6110r(this.f4302MN.f4306MQ.f4958tf, this.f4302MN.m5092aZ(this.f4297Dh), m5081dN);
            i2 -= m5081dN;
            m5082dO(m5081dN);
        }
    }

    /* renamed from: a */
    private void m5079a(a aVar) {
        if (aVar.f4305MP) {
            boolean z = this.f4302MN.f4305MP;
            int i2 = (z ? 1 : 0) + (((int) (this.f4302MN.f4304MO - aVar.f4304MO)) / this.f4299MK);
            C1354a[] c1354aArr = new C1354a[i2];
            for (int i3 = 0; i3 < i2; i3++) {
                c1354aArr[i3] = aVar.f4306MQ;
                aVar = aVar.m5093lv();
            }
            this.f4298Lu.mo5676a(c1354aArr);
        }
    }

    /* renamed from: dN */
    private int m5081dN(int i2) {
        if (!this.f4302MN.f4305MP) {
            this.f4302MN.m5091a(this.f4298Lu.mo5677oa(), new a(this.f4302MN.f4308zl, this.f4299MK));
        }
        return Math.min(i2, (int) (this.f4302MN.f4308zl - this.f4297Dh));
    }

    /* renamed from: dO */
    private void m5082dO(int i2) {
        long j2 = this.f4297Dh + i2;
        this.f4297Dh = j2;
        if (j2 == this.f4302MN.f4308zl) {
            this.f4302MN = this.f4302MN.f4307MR;
        }
    }

    /* renamed from: a */
    private static a m5078a(a aVar, C0945g c0945g, C1284w.a aVar2, C1417y c1417y) {
        if (c0945g.m3280hg()) {
            aVar = m5080b(aVar, c0945g, aVar2, c1417y);
        }
        if (c0945g.m3263ha()) {
            c1417y.m6069U(4);
            a m5077a = m5077a(aVar, aVar2.f4345zr, c1417y.m6079hO(), 4);
            int m6085pD = c1417y.m6085pD();
            aVar2.f4345zr += 4;
            aVar2.f4343oW -= 4;
            c0945g.m3279by(m6085pD);
            a m5076a = m5076a(m5077a, aVar2.f4345zr, c0945g.f2302rH, m6085pD);
            aVar2.f4345zr += m6085pD;
            aVar2.f4343oW -= m6085pD;
            c0945g.m3278bx(aVar2.f4343oW);
            return m5076a(m5076a, aVar2.f4345zr, c0945g.f2305rK, aVar2.f4343oW);
        }
        c0945g.m3279by(aVar2.f4343oW);
        return m5076a(aVar, aVar2.f4345zr, c0945g.f2302rH, aVar2.f4343oW);
    }

    /* renamed from: b */
    private static a m5080b(a aVar, C0945g c0945g, C1284w.a aVar2, C1417y c1417y) {
        int i2;
        long j2 = aVar2.f4345zr;
        c1417y.m6069U(1);
        a m5077a = m5077a(aVar, j2, c1417y.m6079hO(), 1);
        long j3 = j2 + 1;
        byte b2 = c1417y.m6079hO()[0];
        boolean z = (b2 & 128) != 0;
        int i3 = b2 & Byte.MAX_VALUE;
        C0941c c0941c = c0945g.f2301rG;
        if (c0941c.f2277rk == null) {
            c0941c.f2277rk = new byte[16];
        } else {
            Arrays.fill(c0941c.f2277rk, (byte) 0);
        }
        a m5077a2 = m5077a(m5077a, j3, c0941c.f2277rk, i3);
        long j4 = j3 + i3;
        if (z) {
            c1417y.m6069U(2);
            m5077a2 = m5077a(m5077a2, j4, c1417y.m6079hO(), 2);
            j4 += 2;
            i2 = c1417y.m6099pp();
        } else {
            i2 = 1;
        }
        int[] iArr = c0941c.f2280rn;
        if (iArr == null || iArr.length < i2) {
            iArr = new int[i2];
        }
        int[] iArr2 = iArr;
        int[] iArr3 = c0941c.f2281ro;
        if (iArr3 == null || iArr3.length < i2) {
            iArr3 = new int[i2];
        }
        int[] iArr4 = iArr3;
        if (z) {
            int i4 = i2 * 6;
            c1417y.m6069U(i4);
            m5077a2 = m5077a(m5077a2, j4, c1417y.m6079hO(), i4);
            j4 += i4;
            c1417y.m6077fx(0);
            for (int i5 = 0; i5 < i2; i5++) {
                iArr2[i5] = c1417y.m6099pp();
                iArr4[i5] = c1417y.m6085pD();
            }
        } else {
            iArr2[0] = 0;
            iArr4[0] = aVar2.f4343oW - ((int) (j4 - aVar2.f4345zr));
        }
        InterfaceC1194x.a aVar3 = (InterfaceC1194x.a) C1392ai.m5848R(aVar2.f4344xZ);
        c0941c.m3264a(i2, iArr2, iArr4, aVar3.f3743uV, c0941c.f2277rk, aVar3.f3742uU, aVar3.f3740rq, aVar3.f3741rr);
        int i6 = (int) (j4 - aVar2.f4345zr);
        aVar2.f4345zr += i6;
        aVar2.f4343oW -= i6;
        return m5077a2;
    }

    /* renamed from: a */
    private static a m5076a(a aVar, long j2, ByteBuffer byteBuffer, int i2) {
        a m5075a = m5075a(aVar, j2);
        while (i2 > 0) {
            int min = Math.min(i2, (int) (m5075a.f4308zl - j2));
            byteBuffer.put(m5075a.f4306MQ.f4958tf, m5075a.m5092aZ(j2), min);
            i2 -= min;
            j2 += min;
            if (j2 == m5075a.f4308zl) {
                m5075a = m5075a.f4307MR;
            }
        }
        return m5075a;
    }

    /* renamed from: a */
    private static a m5077a(a aVar, long j2, byte[] bArr, int i2) {
        a m5075a = m5075a(aVar, j2);
        int i3 = i2;
        while (i3 > 0) {
            int min = Math.min(i3, (int) (m5075a.f4308zl - j2));
            System.arraycopy(m5075a.f4306MQ.f4958tf, m5075a.m5092aZ(j2), bArr, i2 - i3, min);
            i3 -= min;
            j2 += min;
            if (j2 == m5075a.f4308zl) {
                m5075a = m5075a.f4307MR;
            }
        }
        return m5075a;
    }

    /* renamed from: a */
    private static a m5075a(a aVar, long j2) {
        while (j2 >= aVar.f4308zl) {
            aVar = aVar.f4307MR;
        }
        return aVar;
    }

    /* renamed from: com.applovin.exoplayer2.h.v$a */
    private static final class a {

        /* renamed from: MO */
        public final long f4304MO;

        /* renamed from: MP */
        public boolean f4305MP;

        /* renamed from: MQ */
        public C1354a f4306MQ;

        /* renamed from: MR */
        public a f4307MR;

        /* renamed from: zl */
        public final long f4308zl;

        public a(long j2, int i2) {
            this.f4304MO = j2;
            this.f4308zl = j2 + i2;
        }

        /* renamed from: a */
        public void m5091a(C1354a c1354a, a aVar) {
            this.f4306MQ = c1354a;
            this.f4307MR = aVar;
            this.f4305MP = true;
        }

        /* renamed from: aZ */
        public int m5092aZ(long j2) {
            return ((int) (j2 - this.f4304MO)) + this.f4306MQ.f4957oU;
        }

        /* renamed from: lv */
        public a m5093lv() {
            this.f4306MQ = null;
            a aVar = this.f4307MR;
            this.f4307MR = null;
            return aVar;
        }
    }
}
