package com.applovin.exoplayer2.l;

import com.applovin.exoplayer2.common.base.Charsets;
import java.nio.charset.Charset;
import java.util.Arrays;
import okio.Utf8;

/* loaded from: classes.dex */
public final class y {
    private int limit;
    private int oX;
    private byte[] tf;

    public y() {
        this.tf = ai.ada;
    }

    public y(int i2) {
        this.tf = new byte[i2];
        this.limit = i2;
    }

    public y(byte[] bArr) {
        this.tf = bArr;
        this.limit = bArr.length;
    }

    public y(byte[] bArr, int i2) {
        this.tf = bArr;
        this.limit = i2;
    }

    public void U(int i2) {
        l(pl() < i2 ? new byte[i2] : this.tf, i2);
    }

    public void I(byte[] bArr) {
        l(bArr, bArr.length);
    }

    public void l(byte[] bArr, int i2) {
        this.tf = bArr;
        this.limit = i2;
        this.oX = 0;
    }

    public void bj(int i2) {
        if (i2 > pl()) {
            this.tf = Arrays.copyOf(this.tf, i2);
        }
    }

    public int pj() {
        return this.limit - this.oX;
    }

    public int pk() {
        return this.limit;
    }

    public void fA(int i2) {
        a.checkArgument(i2 >= 0 && i2 <= this.tf.length);
        this.limit = i2;
    }

    public int il() {
        return this.oX;
    }

    public void fx(int i2) {
        a.checkArgument(i2 >= 0 && i2 <= this.limit);
        this.oX = i2;
    }

    public byte[] hO() {
        return this.tf;
    }

    public int pl() {
        return this.tf.length;
    }

    public void fz(int i2) {
        fx(this.oX + i2);
    }

    public void f(x xVar, int i2) {
        r(xVar.tf, 0, i2);
        xVar.fx(0);
    }

    public void r(byte[] bArr, int i2, int i3) {
        System.arraycopy(this.tf, this.oX, bArr, i2, i3);
        this.oX += i3;
    }

    public int pm() {
        return this.tf[this.oX] & 255;
    }

    public char pn() {
        byte[] bArr = this.tf;
        int i2 = this.oX;
        return (char) ((bArr[i2 + 1] & 255) | ((bArr[i2] & 255) << 8));
    }

    public int po() {
        byte[] bArr = this.tf;
        int i2 = this.oX;
        this.oX = i2 + 1;
        return bArr[i2] & 255;
    }

    public int pp() {
        byte[] bArr = this.tf;
        int i2 = this.oX;
        int i3 = i2 + 1;
        int i4 = (bArr[i2] & 255) << 8;
        this.oX = i3 + 1;
        return (bArr[i3] & 255) | i4;
    }

    public int pq() {
        byte[] bArr = this.tf;
        int i2 = this.oX;
        int i3 = i2 + 1;
        int i4 = bArr[i2] & 255;
        this.oX = i3 + 1;
        return ((bArr[i3] & 255) << 8) | i4;
    }

    public short pr() {
        byte[] bArr = this.tf;
        int i2 = this.oX;
        int i3 = i2 + 1;
        int i4 = (bArr[i2] & 255) << 8;
        this.oX = i3 + 1;
        return (short) ((bArr[i3] & 255) | i4);
    }

    public short ps() {
        byte[] bArr = this.tf;
        int i2 = this.oX;
        int i3 = i2 + 1;
        int i4 = bArr[i2] & 255;
        this.oX = i3 + 1;
        return (short) (((bArr[i3] & 255) << 8) | i4);
    }

    public int pt() {
        byte[] bArr = this.tf;
        int i2 = this.oX;
        int i3 = i2 + 1;
        int i4 = i3 + 1;
        int i5 = ((bArr[i2] & 255) << 16) | ((bArr[i3] & 255) << 8);
        this.oX = i4 + 1;
        return (bArr[i4] & 255) | i5;
    }

    public int pu() {
        byte[] bArr = this.tf;
        int i2 = this.oX;
        int i3 = i2 + 1;
        int i4 = i3 + 1;
        int i5 = (((bArr[i2] & 255) << 24) >> 8) | ((bArr[i3] & 255) << 8);
        this.oX = i4 + 1;
        return (bArr[i4] & 255) | i5;
    }

    public long pv() {
        byte[] bArr = this.tf;
        long j2 = (bArr[r1] & 255) << 24;
        int i2 = this.oX + 1 + 1 + 1;
        long j3 = j2 | ((bArr[r2] & 255) << 16) | ((bArr[r1] & 255) << 8);
        this.oX = i2 + 1;
        return j3 | (bArr[i2] & 255);
    }

    public long pw() {
        byte[] bArr = this.tf;
        long j2 = bArr[r1] & 255;
        int i2 = this.oX + 1 + 1 + 1;
        long j3 = j2 | ((bArr[r2] & 255) << 8) | ((bArr[r1] & 255) << 16);
        this.oX = i2 + 1;
        return j3 | ((bArr[i2] & 255) << 24);
    }

    public int px() {
        byte[] bArr = this.tf;
        int i2 = this.oX;
        int i3 = i2 + 1;
        int i4 = i3 + 1;
        int i5 = ((bArr[i2] & 255) << 24) | ((bArr[i3] & 255) << 16);
        int i6 = i4 + 1;
        int i7 = i5 | ((bArr[i4] & 255) << 8);
        this.oX = i6 + 1;
        return (bArr[i6] & 255) | i7;
    }

    public int py() {
        byte[] bArr = this.tf;
        int i2 = this.oX;
        int i3 = i2 + 1;
        int i4 = i3 + 1;
        int i5 = (bArr[i2] & 255) | ((bArr[i3] & 255) << 8);
        int i6 = i4 + 1;
        int i7 = i5 | ((bArr[i4] & 255) << 16);
        this.oX = i6 + 1;
        return ((bArr[i6] & 255) << 24) | i7;
    }

    public long pz() {
        byte[] bArr = this.tf;
        long j2 = (bArr[r1] & 255) << 56;
        int i2 = this.oX + 1 + 1 + 1;
        long j3 = j2 | ((bArr[r2] & 255) << 48) | ((bArr[r1] & 255) << 40);
        long j4 = j3 | ((bArr[i2] & 255) << 32);
        long j5 = j4 | ((bArr[r3] & 255) << 24);
        long j6 = j5 | ((bArr[r4] & 255) << 16);
        long j7 = j6 | ((bArr[r3] & 255) << 8);
        this.oX = i2 + 1 + 1 + 1 + 1 + 1;
        return j7 | (bArr[r4] & 255);
    }

    public long pA() {
        byte[] bArr = this.tf;
        long j2 = bArr[r1] & 255;
        int i2 = this.oX + 1 + 1 + 1;
        long j3 = j2 | ((bArr[r2] & 255) << 8) | ((bArr[r1] & 255) << 16);
        long j4 = j3 | ((bArr[i2] & 255) << 24);
        long j5 = j4 | ((bArr[r3] & 255) << 32);
        long j6 = j5 | ((bArr[r4] & 255) << 40);
        long j7 = j6 | ((bArr[r3] & 255) << 48);
        this.oX = i2 + 1 + 1 + 1 + 1 + 1;
        return j7 | ((bArr[r4] & 255) << 56);
    }

    public int pB() {
        byte[] bArr = this.tf;
        int i2 = this.oX;
        int i3 = i2 + 1;
        int i4 = (bArr[i3] & 255) | ((bArr[i2] & 255) << 8);
        this.oX = i3 + 1 + 2;
        return i4;
    }

    public int pC() {
        return (po() << 21) | (po() << 14) | (po() << 7) | po();
    }

    public int pD() {
        int px = px();
        if (px >= 0) {
            return px;
        }
        throw new IllegalStateException("Top bit not zero: " + px);
    }

    public int pE() {
        int py = py();
        if (py >= 0) {
            return py;
        }
        throw new IllegalStateException("Top bit not zero: " + py);
    }

    public long pF() {
        long pz = pz();
        if (pz >= 0) {
            return pz;
        }
        throw new IllegalStateException("Top bit not zero: " + pz);
    }

    public float pG() {
        return Float.intBitsToFloat(px());
    }

    public double pH() {
        return Double.longBitsToDouble(pz());
    }

    public String fB(int i2) {
        return b(i2, Charsets.UTF_8);
    }

    public String b(int i2, Charset charset) {
        String str = new String(this.tf, this.oX, i2, charset);
        this.oX += i2;
        return str;
    }

    public String fC(int i2) {
        if (i2 == 0) {
            return "";
        }
        int i3 = this.oX;
        int i4 = (i3 + i2) - 1;
        String t = ai.t(this.tf, i3, (i4 >= this.limit || this.tf[i4] != 0) ? i2 : i2 - 1);
        this.oX += i2;
        return t;
    }

    public String pI() {
        return b((char) 0);
    }

    public String b(char c2) {
        if (pj() == 0) {
            return null;
        }
        int i2 = this.oX;
        while (i2 < this.limit && this.tf[i2] != c2) {
            i2++;
        }
        byte[] bArr = this.tf;
        int i3 = this.oX;
        String t = ai.t(bArr, i3, i2 - i3);
        this.oX = i2;
        if (i2 < this.limit) {
            this.oX = i2 + 1;
        }
        return t;
    }

    public String pJ() {
        if (pj() == 0) {
            return null;
        }
        int i2 = this.oX;
        while (i2 < this.limit && !ai.fG(this.tf[i2])) {
            i2++;
        }
        int i3 = this.oX;
        if (i2 - i3 >= 3) {
            byte[] bArr = this.tf;
            if (bArr[i3] == -17 && bArr[i3 + 1] == -69 && bArr[i3 + 2] == -65) {
                this.oX = i3 + 3;
            }
        }
        byte[] bArr2 = this.tf;
        int i4 = this.oX;
        String t = ai.t(bArr2, i4, i2 - i4);
        this.oX = i2;
        int i5 = this.limit;
        if (i2 == i5) {
            return t;
        }
        byte[] bArr3 = this.tf;
        if (bArr3[i2] == 13) {
            int i6 = i2 + 1;
            this.oX = i6;
            if (i6 == i5) {
                return t;
            }
        }
        int i7 = this.oX;
        if (bArr3[i7] == 10) {
            this.oX = i7 + 1;
        }
        return t;
    }

    public long pK() {
        int i2;
        int i3;
        long j2 = this.tf[this.oX];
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
            if ((this.tf[this.oX + i2] & 192) != 128) {
                throw new NumberFormatException("Invalid UTF-8 sequence continuation byte: " + j2);
            }
            j2 = (j2 << 6) | (r3 & Utf8.REPLACEMENT_BYTE);
        }
        this.oX += i3;
        return j2;
    }
}
