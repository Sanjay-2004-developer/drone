package com.applovin.exoplayer2.p063l;

import com.applovin.exoplayer2.common.base.Charsets;
import java.nio.charset.Charset;
import java.util.Arrays;
import okio.Utf8;

/* renamed from: com.applovin.exoplayer2.l.y */
/* loaded from: classes.dex */
public final class C1417y {
    private int limit;

    /* renamed from: oX */
    private int f5107oX;

    /* renamed from: tf */
    private byte[] f5108tf;

    public C1417y() {
        this.f5108tf = C1392ai.ada;
    }

    public C1417y(int i2) {
        this.f5108tf = new byte[i2];
        this.limit = i2;
    }

    public C1417y(byte[] bArr) {
        this.f5108tf = bArr;
        this.limit = bArr.length;
    }

    public C1417y(byte[] bArr, int i2) {
        this.f5108tf = bArr;
        this.limit = i2;
    }

    /* renamed from: U */
    public void m6069U(int i2) {
        m6081l(m6095pl() < i2 ? new byte[i2] : this.f5108tf, i2);
    }

    /* renamed from: I */
    public void m6068I(byte[] bArr) {
        m6081l(bArr, bArr.length);
    }

    /* renamed from: l */
    public void m6081l(byte[] bArr, int i2) {
        this.f5108tf = bArr;
        this.limit = i2;
        this.f5107oX = 0;
    }

    /* renamed from: bj */
    public void m6072bj(int i2) {
        if (i2 > m6095pl()) {
            this.f5108tf = Arrays.copyOf(this.f5108tf, i2);
        }
    }

    /* renamed from: pj */
    public int m6093pj() {
        return this.limit - this.f5107oX;
    }

    /* renamed from: pk */
    public int m6094pk() {
        return this.limit;
    }

    /* renamed from: fA */
    public void m6074fA(int i2) {
        C1383a.checkArgument(i2 >= 0 && i2 <= this.f5108tf.length);
        this.limit = i2;
    }

    /* renamed from: il */
    public int m6080il() {
        return this.f5107oX;
    }

    /* renamed from: fx */
    public void m6077fx(int i2) {
        C1383a.checkArgument(i2 >= 0 && i2 <= this.limit);
        this.f5107oX = i2;
    }

    /* renamed from: hO */
    public byte[] m6079hO() {
        return this.f5108tf;
    }

    /* renamed from: pl */
    public int m6095pl() {
        return this.f5108tf.length;
    }

    /* renamed from: fz */
    public void m6078fz(int i2) {
        m6077fx(this.f5107oX + i2);
    }

    /* renamed from: f */
    public void m6073f(C1416x c1416x, int i2) {
        m6110r(c1416x.f5103tf, 0, i2);
        c1416x.m6056fx(0);
    }

    /* renamed from: r */
    public void m6110r(byte[] bArr, int i2, int i3) {
        System.arraycopy(this.f5108tf, this.f5107oX, bArr, i2, i3);
        this.f5107oX += i3;
    }

    /* renamed from: pm */
    public int m6096pm() {
        return this.f5108tf[this.f5107oX] & 255;
    }

    /* renamed from: pn */
    public char m6097pn() {
        byte[] bArr = this.f5108tf;
        int i2 = this.f5107oX;
        return (char) ((bArr[i2 + 1] & 255) | ((bArr[i2] & 255) << 8));
    }

    /* renamed from: po */
    public int m6098po() {
        byte[] bArr = this.f5108tf;
        int i2 = this.f5107oX;
        this.f5107oX = i2 + 1;
        return bArr[i2] & 255;
    }

    /* renamed from: pp */
    public int m6099pp() {
        byte[] bArr = this.f5108tf;
        int i2 = this.f5107oX;
        int i3 = i2 + 1;
        int i4 = (bArr[i2] & 255) << 8;
        this.f5107oX = i3 + 1;
        return (bArr[i3] & 255) | i4;
    }

    /* renamed from: pq */
    public int m6100pq() {
        byte[] bArr = this.f5108tf;
        int i2 = this.f5107oX;
        int i3 = i2 + 1;
        int i4 = bArr[i2] & 255;
        this.f5107oX = i3 + 1;
        return ((bArr[i3] & 255) << 8) | i4;
    }

    /* renamed from: pr */
    public short m6101pr() {
        byte[] bArr = this.f5108tf;
        int i2 = this.f5107oX;
        int i3 = i2 + 1;
        int i4 = (bArr[i2] & 255) << 8;
        this.f5107oX = i3 + 1;
        return (short) ((bArr[i3] & 255) | i4);
    }

    /* renamed from: ps */
    public short m6102ps() {
        byte[] bArr = this.f5108tf;
        int i2 = this.f5107oX;
        int i3 = i2 + 1;
        int i4 = bArr[i2] & 255;
        this.f5107oX = i3 + 1;
        return (short) (((bArr[i3] & 255) << 8) | i4);
    }

    /* renamed from: pt */
    public int m6103pt() {
        byte[] bArr = this.f5108tf;
        int i2 = this.f5107oX;
        int i3 = i2 + 1;
        int i4 = i3 + 1;
        int i5 = ((bArr[i2] & 255) << 16) | ((bArr[i3] & 255) << 8);
        this.f5107oX = i4 + 1;
        return (bArr[i4] & 255) | i5;
    }

    /* renamed from: pu */
    public int m6104pu() {
        byte[] bArr = this.f5108tf;
        int i2 = this.f5107oX;
        int i3 = i2 + 1;
        int i4 = i3 + 1;
        int i5 = (((bArr[i2] & 255) << 24) >> 8) | ((bArr[i3] & 255) << 8);
        this.f5107oX = i4 + 1;
        return (bArr[i4] & 255) | i5;
    }

    /* renamed from: pv */
    public long m6105pv() {
        byte[] bArr = this.f5108tf;
        long j2 = (bArr[r1] & 255) << 24;
        int i2 = this.f5107oX + 1 + 1 + 1;
        long j3 = j2 | ((bArr[r2] & 255) << 16) | ((bArr[r1] & 255) << 8);
        this.f5107oX = i2 + 1;
        return j3 | (bArr[i2] & 255);
    }

    /* renamed from: pw */
    public long m6106pw() {
        byte[] bArr = this.f5108tf;
        long j2 = bArr[r1] & 255;
        int i2 = this.f5107oX + 1 + 1 + 1;
        long j3 = j2 | ((bArr[r2] & 255) << 8) | ((bArr[r1] & 255) << 16);
        this.f5107oX = i2 + 1;
        return j3 | ((bArr[i2] & 255) << 24);
    }

    /* renamed from: px */
    public int m6107px() {
        byte[] bArr = this.f5108tf;
        int i2 = this.f5107oX;
        int i3 = i2 + 1;
        int i4 = i3 + 1;
        int i5 = ((bArr[i2] & 255) << 24) | ((bArr[i3] & 255) << 16);
        int i6 = i4 + 1;
        int i7 = i5 | ((bArr[i4] & 255) << 8);
        this.f5107oX = i6 + 1;
        return (bArr[i6] & 255) | i7;
    }

    /* renamed from: py */
    public int m6108py() {
        byte[] bArr = this.f5108tf;
        int i2 = this.f5107oX;
        int i3 = i2 + 1;
        int i4 = i3 + 1;
        int i5 = (bArr[i2] & 255) | ((bArr[i3] & 255) << 8);
        int i6 = i4 + 1;
        int i7 = i5 | ((bArr[i4] & 255) << 16);
        this.f5107oX = i6 + 1;
        return ((bArr[i6] & 255) << 24) | i7;
    }

    /* renamed from: pz */
    public long m6109pz() {
        byte[] bArr = this.f5108tf;
        long j2 = (bArr[r1] & 255) << 56;
        int i2 = this.f5107oX + 1 + 1 + 1;
        long j3 = j2 | ((bArr[r2] & 255) << 48) | ((bArr[r1] & 255) << 40);
        long j4 = j3 | ((bArr[i2] & 255) << 32);
        long j5 = j4 | ((bArr[r3] & 255) << 24);
        long j6 = j5 | ((bArr[r4] & 255) << 16);
        long j7 = j6 | ((bArr[r3] & 255) << 8);
        this.f5107oX = i2 + 1 + 1 + 1 + 1 + 1;
        return j7 | (bArr[r4] & 255);
    }

    /* renamed from: pA */
    public long m6082pA() {
        byte[] bArr = this.f5108tf;
        long j2 = bArr[r1] & 255;
        int i2 = this.f5107oX + 1 + 1 + 1;
        long j3 = j2 | ((bArr[r2] & 255) << 8) | ((bArr[r1] & 255) << 16);
        long j4 = j3 | ((bArr[i2] & 255) << 24);
        long j5 = j4 | ((bArr[r3] & 255) << 32);
        long j6 = j5 | ((bArr[r4] & 255) << 40);
        long j7 = j6 | ((bArr[r3] & 255) << 48);
        this.f5107oX = i2 + 1 + 1 + 1 + 1 + 1;
        return j7 | ((bArr[r4] & 255) << 56);
    }

    /* renamed from: pB */
    public int m6083pB() {
        byte[] bArr = this.f5108tf;
        int i2 = this.f5107oX;
        int i3 = i2 + 1;
        int i4 = (bArr[i3] & 255) | ((bArr[i2] & 255) << 8);
        this.f5107oX = i3 + 1 + 2;
        return i4;
    }

    /* renamed from: pC */
    public int m6084pC() {
        return (m6098po() << 21) | (m6098po() << 14) | (m6098po() << 7) | m6098po();
    }

    /* renamed from: pD */
    public int m6085pD() {
        int m6107px = m6107px();
        if (m6107px >= 0) {
            return m6107px;
        }
        throw new IllegalStateException("Top bit not zero: " + m6107px);
    }

    /* renamed from: pE */
    public int m6086pE() {
        int m6108py = m6108py();
        if (m6108py >= 0) {
            return m6108py;
        }
        throw new IllegalStateException("Top bit not zero: " + m6108py);
    }

    /* renamed from: pF */
    public long m6087pF() {
        long m6109pz = m6109pz();
        if (m6109pz >= 0) {
            return m6109pz;
        }
        throw new IllegalStateException("Top bit not zero: " + m6109pz);
    }

    /* renamed from: pG */
    public float m6088pG() {
        return Float.intBitsToFloat(m6107px());
    }

    /* renamed from: pH */
    public double m6089pH() {
        return Double.longBitsToDouble(m6109pz());
    }

    /* renamed from: fB */
    public String m6075fB(int i2) {
        return m6071b(i2, Charsets.UTF_8);
    }

    /* renamed from: b */
    public String m6071b(int i2, Charset charset) {
        String str = new String(this.f5108tf, this.f5107oX, i2, charset);
        this.f5107oX += i2;
        return str;
    }

    /* renamed from: fC */
    public String m6076fC(int i2) {
        if (i2 == 0) {
            return "";
        }
        int i3 = this.f5107oX;
        int i4 = (i3 + i2) - 1;
        String m5927t = C1392ai.m5927t(this.f5108tf, i3, (i4 >= this.limit || this.f5108tf[i4] != 0) ? i2 : i2 - 1);
        this.f5107oX += i2;
        return m5927t;
    }

    /* renamed from: pI */
    public String m6090pI() {
        return m6070b((char) 0);
    }

    /* renamed from: b */
    public String m6070b(char c2) {
        if (m6093pj() == 0) {
            return null;
        }
        int i2 = this.f5107oX;
        while (i2 < this.limit && this.f5108tf[i2] != c2) {
            i2++;
        }
        byte[] bArr = this.f5108tf;
        int i3 = this.f5107oX;
        String m5927t = C1392ai.m5927t(bArr, i3, i2 - i3);
        this.f5107oX = i2;
        if (i2 < this.limit) {
            this.f5107oX = i2 + 1;
        }
        return m5927t;
    }

    /* renamed from: pJ */
    public String m6091pJ() {
        if (m6093pj() == 0) {
            return null;
        }
        int i2 = this.f5107oX;
        while (i2 < this.limit && !C1392ai.m5901fG(this.f5108tf[i2])) {
            i2++;
        }
        int i3 = this.f5107oX;
        if (i2 - i3 >= 3) {
            byte[] bArr = this.f5108tf;
            if (bArr[i3] == -17 && bArr[i3 + 1] == -69 && bArr[i3 + 2] == -65) {
                this.f5107oX = i3 + 3;
            }
        }
        byte[] bArr2 = this.f5108tf;
        int i4 = this.f5107oX;
        String m5927t = C1392ai.m5927t(bArr2, i4, i2 - i4);
        this.f5107oX = i2;
        int i5 = this.limit;
        if (i2 == i5) {
            return m5927t;
        }
        byte[] bArr3 = this.f5108tf;
        if (bArr3[i2] == 13) {
            int i6 = i2 + 1;
            this.f5107oX = i6;
            if (i6 == i5) {
                return m5927t;
            }
        }
        int i7 = this.f5107oX;
        if (bArr3[i7] == 10) {
            this.f5107oX = i7 + 1;
        }
        return m5927t;
    }

    /* renamed from: pK */
    public long m6092pK() {
        int i2;
        int i3;
        long j2 = this.f5108tf[this.f5107oX];
        int i4 = 7;
        while (true) {
            if (i4 < 0) {
                break;
            }
            if (((1 << i4) & j2) != 0) {
                i4--;
            } else if (i4 < 6) {
                j2 &= r6 - 1;
                i3 = 7 - i4;
            } else if (i4 == 7) {
                i3 = 1;
            }
        }
        i3 = 0;
        if (i3 == 0) {
            throw new NumberFormatException("Invalid UTF-8 sequence first byte: " + j2);
        }
        for (i2 = 1; i2 < i3; i2++) {
            if ((this.f5108tf[this.f5107oX + i2] & 192) != 128) {
                throw new NumberFormatException("Invalid UTF-8 sequence continuation byte: " + j2);
            }
            j2 = (j2 << 6) | (r3 & Utf8.REPLACEMENT_BYTE);
        }
        this.f5107oX += i3;
        return j2;
    }
}
