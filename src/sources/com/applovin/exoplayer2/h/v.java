package com.applovin.exoplayer2.h;

import com.applovin.exoplayer2.e.x;
import com.applovin.exoplayer2.h.w;
import com.applovin.exoplayer2.l.ai;
import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* loaded from: classes.dex */
class v {
    private long Dh;
    private final com.applovin.exoplayer2.k.b Lu;
    private final int MK;
    private a ML;
    private a MM;
    private a MN;
    private final com.applovin.exoplayer2.l.y uO;

    public v(com.applovin.exoplayer2.k.b bVar) {
        this.Lu = bVar;
        int oc = bVar.oc();
        this.MK = oc;
        this.uO = new com.applovin.exoplayer2.l.y(32);
        a aVar = new a(0L, oc);
        this.ML = aVar;
        this.MM = aVar;
        this.MN = aVar;
    }

    public void Y() {
        a(this.ML);
        a aVar = new a(0L, this.MK);
        this.ML = aVar;
        this.MM = aVar;
        this.MN = aVar;
        this.Dh = 0L;
        this.Lu.ob();
    }

    public void lt() {
        this.MM = this.ML;
    }

    public void a(com.applovin.exoplayer2.c.g gVar, w.a aVar) {
        this.MM = a(this.MM, gVar, aVar, this.uO);
    }

    public void b(com.applovin.exoplayer2.c.g gVar, w.a aVar) {
        a(this.MM, gVar, aVar, this.uO);
    }

    public void aY(long j2) {
        if (j2 == -1) {
            return;
        }
        while (j2 >= this.ML.zl) {
            this.Lu.a(this.ML.MQ);
            this.ML = this.ML.lv();
        }
        if (this.MM.MO < this.ML.MO) {
            this.MM = this.ML;
        }
    }

    public long lu() {
        return this.Dh;
    }

    public int a(com.applovin.exoplayer2.k.g gVar, int i2, boolean z) throws IOException {
        int read = gVar.read(this.MN.MQ.tf, this.MN.aZ(this.Dh), dN(i2));
        if (read != -1) {
            dO(read);
            return read;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    public void c(com.applovin.exoplayer2.l.y yVar, int i2) {
        while (i2 > 0) {
            int dN = dN(i2);
            yVar.r(this.MN.MQ.tf, this.MN.aZ(this.Dh), dN);
            i2 -= dN;
            dO(dN);
        }
    }

    private void a(a aVar) {
        if (aVar.MP) {
            boolean z = this.MN.MP;
            int i2 = (z ? 1 : 0) + (((int) (this.MN.MO - aVar.MO)) / this.MK);
            com.applovin.exoplayer2.k.a[] aVarArr = new com.applovin.exoplayer2.k.a[i2];
            for (int i3 = 0; i3 < i2; i3++) {
                aVarArr[i3] = aVar.MQ;
                aVar = aVar.lv();
            }
            this.Lu.a(aVarArr);
        }
    }

    private int dN(int i2) {
        if (!this.MN.MP) {
            this.MN.a(this.Lu.oa(), new a(this.MN.zl, this.MK));
        }
        return Math.min(i2, (int) (this.MN.zl - this.Dh));
    }

    private void dO(int i2) {
        long j2 = this.Dh + i2;
        this.Dh = j2;
        if (j2 == this.MN.zl) {
            this.MN = this.MN.MR;
        }
    }

    private static a a(a aVar, com.applovin.exoplayer2.c.g gVar, w.a aVar2, com.applovin.exoplayer2.l.y yVar) {
        if (gVar.hg()) {
            aVar = b(aVar, gVar, aVar2, yVar);
        }
        if (gVar.ha()) {
            yVar.U(4);
            a a2 = a(aVar, aVar2.zr, yVar.hO(), 4);
            int pD = yVar.pD();
            aVar2.zr += 4;
            aVar2.oW -= 4;
            gVar.by(pD);
            a a3 = a(a2, aVar2.zr, gVar.rH, pD);
            aVar2.zr += pD;
            aVar2.oW -= pD;
            gVar.bx(aVar2.oW);
            return a(a3, aVar2.zr, gVar.rK, aVar2.oW);
        }
        gVar.by(aVar2.oW);
        return a(aVar, aVar2.zr, gVar.rH, aVar2.oW);
    }

    private static a b(a aVar, com.applovin.exoplayer2.c.g gVar, w.a aVar2, com.applovin.exoplayer2.l.y yVar) {
        int i2;
        long j2 = aVar2.zr;
        yVar.U(1);
        a a2 = a(aVar, j2, yVar.hO(), 1);
        long j3 = j2 + 1;
        byte b2 = yVar.hO()[0];
        boolean z = (b2 & 128) != 0;
        int i3 = b2 & Byte.MAX_VALUE;
        com.applovin.exoplayer2.c.c cVar = gVar.rG;
        if (cVar.rk == null) {
            cVar.rk = new byte[16];
        } else {
            Arrays.fill(cVar.rk, (byte) 0);
        }
        a a3 = a(a2, j3, cVar.rk, i3);
        long j4 = j3 + i3;
        if (z) {
            yVar.U(2);
            a3 = a(a3, j4, yVar.hO(), 2);
            j4 += 2;
            i2 = yVar.pp();
        } else {
            i2 = 1;
        }
        int[] iArr = cVar.rn;
        if (iArr == null || iArr.length < i2) {
            iArr = new int[i2];
        }
        int[] iArr2 = iArr;
        int[] iArr3 = cVar.ro;
        if (iArr3 == null || iArr3.length < i2) {
            iArr3 = new int[i2];
        }
        int[] iArr4 = iArr3;
        if (z) {
            int i4 = i2 * 6;
            yVar.U(i4);
            a3 = a(a3, j4, yVar.hO(), i4);
            j4 += i4;
            yVar.fx(0);
            for (int i5 = 0; i5 < i2; i5++) {
                iArr2[i5] = yVar.pp();
                iArr4[i5] = yVar.pD();
            }
        } else {
            iArr2[0] = 0;
            iArr4[0] = aVar2.oW - ((int) (j4 - aVar2.zr));
        }
        x.a aVar3 = (x.a) ai.R(aVar2.xZ);
        cVar.a(i2, iArr2, iArr4, aVar3.uV, cVar.rk, aVar3.uU, aVar3.rq, aVar3.rr);
        int i6 = (int) (j4 - aVar2.zr);
        aVar2.zr += i6;
        aVar2.oW -= i6;
        return a3;
    }

    private static a a(a aVar, long j2, ByteBuffer byteBuffer, int i2) {
        a a2 = a(aVar, j2);
        while (i2 > 0) {
            int min = Math.min(i2, (int) (a2.zl - j2));
            byteBuffer.put(a2.MQ.tf, a2.aZ(j2), min);
            i2 -= min;
            j2 += min;
            if (j2 == a2.zl) {
                a2 = a2.MR;
            }
        }
        return a2;
    }

    private static a a(a aVar, long j2, byte[] bArr, int i2) {
        a a2 = a(aVar, j2);
        int i3 = i2;
        while (i3 > 0) {
            int min = Math.min(i3, (int) (a2.zl - j2));
            System.arraycopy(a2.MQ.tf, a2.aZ(j2), bArr, i2 - i3, min);
            i3 -= min;
            j2 += min;
            if (j2 == a2.zl) {
                a2 = a2.MR;
            }
        }
        return a2;
    }

    private static a a(a aVar, long j2) {
        while (j2 >= aVar.zl) {
            aVar = aVar.MR;
        }
        return aVar;
    }

    private static final class a {
        public final long MO;
        public boolean MP;
        public com.applovin.exoplayer2.k.a MQ;
        public a MR;
        public final long zl;

        public a(long j2, int i2) {
            this.MO = j2;
            this.zl = j2 + i2;
        }

        public void a(com.applovin.exoplayer2.k.a aVar, a aVar2) {
            this.MQ = aVar;
            this.MR = aVar2;
            this.MP = true;
        }

        public int aZ(long j2) {
            return ((int) (j2 - this.MO)) + this.MQ.oU;
        }

        public a lv() {
            this.MQ = null;
            a aVar = this.MR;
            this.MR = null;
            return aVar;
        }
    }
}
