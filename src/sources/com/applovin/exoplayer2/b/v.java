package com.applovin.exoplayer2.b;

import java.nio.ShortBuffer;
import java.util.Arrays;

/* loaded from: classes.dex */
final class v {
    private final int dL;
    private final float gD;
    private final float gE;
    private final int mT;
    private final float mU;
    private final int mV;
    private final int mW;
    private final int mX;
    private final short[] mY;
    private short[] mZ;
    private int na;
    private short[] nb;
    private int nc;
    private short[] nd;
    private int ne;
    private int nf;
    private int ng;
    private int nh;
    private int ni;
    private int nj;
    private int nk;
    private int nl;

    public v(int i2, int i3, float f2, float f3, int i4) {
        this.mT = i2;
        this.dL = i3;
        this.gD = f2;
        this.gE = f3;
        this.mU = i2 / i4;
        this.mV = i2 / 400;
        int i5 = i2 / 65;
        this.mW = i5;
        int i6 = i5 * 2;
        this.mX = i6;
        this.mY = new short[i6];
        this.mZ = new short[i6 * i3];
        this.nb = new short[i6 * i3];
        this.nd = new short[i6 * i3];
    }

    public int eN() {
        return this.na * this.dL * 2;
    }

    public void a(ShortBuffer shortBuffer) {
        int remaining = shortBuffer.remaining();
        int i2 = this.dL;
        int i3 = remaining / i2;
        short[] a2 = a(this.mZ, this.na, i3);
        this.mZ = a2;
        shortBuffer.get(a2, this.na * this.dL, ((i2 * i3) * 2) / 2);
        this.na += i3;
        eP();
    }

    public void b(ShortBuffer shortBuffer) {
        int min = Math.min(shortBuffer.remaining() / this.dL, this.nc);
        shortBuffer.put(this.nb, 0, this.dL * min);
        int i2 = this.nc - min;
        this.nc = i2;
        short[] sArr = this.nb;
        int i3 = this.dL;
        System.arraycopy(sArr, min * i3, sArr, 0, i2 * i3);
    }

    public void dG() {
        int i2;
        int i3 = this.na;
        float f2 = this.gD;
        float f3 = this.gE;
        int i4 = this.nc + ((int) ((((i3 / (f2 / f3)) + this.ne) / (this.mU * f3)) + 0.5f));
        this.mZ = a(this.mZ, i3, (this.mX * 2) + i3);
        int i5 = 0;
        while (true) {
            i2 = this.mX;
            int i6 = this.dL;
            if (i5 >= i2 * 2 * i6) {
                break;
            }
            this.mZ[(i6 * i3) + i5] = 0;
            i5++;
        }
        this.na += i2 * 2;
        eP();
        if (this.nc > i4) {
            this.nc = i4;
        }
        this.na = 0;
        this.nh = 0;
        this.ne = 0;
    }

    public void dI() {
        this.na = 0;
        this.nc = 0;
        this.ne = 0;
        this.nf = 0;
        this.ng = 0;
        this.nh = 0;
        this.ni = 0;
        this.nj = 0;
        this.nk = 0;
        this.nl = 0;
    }

    public int eO() {
        return this.nc * this.dL * 2;
    }

    private short[] a(short[] sArr, int i2, int i3) {
        int length = sArr.length;
        int i4 = this.dL;
        int i5 = length / i4;
        return i2 + i3 <= i5 ? sArr : Arrays.copyOf(sArr, (((i5 * 3) / 2) + i3) * i4);
    }

    private void aL(int i2) {
        int i3 = this.na - i2;
        short[] sArr = this.mZ;
        int i4 = this.dL;
        System.arraycopy(sArr, i2 * i4, sArr, 0, i4 * i3);
        this.na = i3;
    }

    private void b(short[] sArr, int i2, int i3) {
        short[] a2 = a(this.nb, this.nc, i3);
        this.nb = a2;
        int i4 = this.dL;
        System.arraycopy(sArr, i2 * i4, a2, this.nc * i4, i4 * i3);
        this.nc += i3;
    }

    private int aM(int i2) {
        int min = Math.min(this.mX, this.nh);
        b(this.mZ, i2, min);
        this.nh -= min;
        return min;
    }

    private void c(short[] sArr, int i2, int i3) {
        int i4 = this.mX / i3;
        int i5 = this.dL;
        int i6 = i3 * i5;
        int i7 = i2 * i5;
        for (int i8 = 0; i8 < i4; i8++) {
            int i9 = 0;
            for (int i10 = 0; i10 < i6; i10++) {
                i9 += sArr[(i8 * i6) + i7 + i10];
            }
            this.mY[i8] = (short) (i9 / i6);
        }
    }

    private int a(short[] sArr, int i2, int i3, int i4) {
        int i5 = i2 * this.dL;
        int i6 = 255;
        int i7 = 1;
        int i8 = 0;
        int i9 = 0;
        while (i3 <= i4) {
            int i10 = 0;
            for (int i11 = 0; i11 < i3; i11++) {
                i10 += Math.abs(sArr[i5 + i11] - sArr[(i5 + i3) + i11]);
            }
            if (i10 * i8 < i7 * i3) {
                i8 = i3;
                i7 = i10;
            }
            if (i10 * i6 > i9 * i3) {
                i6 = i3;
                i9 = i10;
            }
            i3++;
        }
        this.nk = i7 / i8;
        this.nl = i9 / i6;
        return i8;
    }

    private boolean n(int i2, int i3) {
        return i2 != 0 && this.ni != 0 && i3 <= i2 * 3 && i2 * 2 > this.nj * 3;
    }

    private int a(short[] sArr, int i2) {
        int i3;
        int i4 = this.mT;
        int i5 = i4 > 4000 ? i4 / 4000 : 1;
        if (this.dL == 1 && i5 == 1) {
            i3 = a(sArr, i2, this.mV, this.mW);
        } else {
            c(sArr, i2, i5);
            int a2 = a(this.mY, 0, this.mV / i5, this.mW / i5);
            if (i5 != 1) {
                int i6 = a2 * i5;
                int i7 = i5 * 4;
                int i8 = i6 - i7;
                int i9 = i6 + i7;
                int i10 = this.mV;
                if (i8 < i10) {
                    i8 = i10;
                }
                int i11 = this.mW;
                if (i9 > i11) {
                    i9 = i11;
                }
                if (this.dL == 1) {
                    i3 = a(sArr, i2, i8, i9);
                } else {
                    c(sArr, i2, 1);
                    i3 = a(this.mY, 0, i8, i9);
                }
            } else {
                i3 = a2;
            }
        }
        int i12 = n(this.nk, this.nl) ? this.ni : i3;
        this.nj = this.nk;
        this.ni = i3;
        return i12;
    }

    private void aN(int i2) {
        int i3 = this.nc - i2;
        short[] a2 = a(this.nd, this.ne, i3);
        this.nd = a2;
        short[] sArr = this.nb;
        int i4 = this.dL;
        System.arraycopy(sArr, i2 * i4, a2, this.ne * i4, i4 * i3);
        this.nc = i2;
        this.ne += i3;
    }

    private void aO(int i2) {
        if (i2 == 0) {
            return;
        }
        short[] sArr = this.nd;
        int i3 = this.dL;
        System.arraycopy(sArr, i2 * i3, sArr, 0, (this.ne - i2) * i3);
        this.ne -= i2;
    }

    private short b(short[] sArr, int i2, int i3, int i4) {
        short s2 = sArr[i2];
        short s3 = sArr[i2 + this.dL];
        int i5 = this.ng * i3;
        int i6 = this.nf;
        int i7 = i6 * i4;
        int i8 = (i6 + 1) * i4;
        int i9 = i8 - i5;
        int i10 = i8 - i7;
        return (short) (((s2 * i9) + ((i10 - i9) * s3)) / i10);
    }

    private void a(float f2, int i2) {
        int i3;
        int i4;
        if (this.nc == i2) {
            return;
        }
        int i5 = this.mT;
        int i6 = (int) (i5 / f2);
        while (true) {
            if (i6 <= 16384 && i5 <= 16384) {
                break;
            }
            i6 /= 2;
            i5 /= 2;
        }
        aN(i2);
        int i7 = 0;
        while (true) {
            int i8 = this.ne;
            if (i7 < i8 - 1) {
                while (true) {
                    i3 = this.nf;
                    int i9 = (i3 + 1) * i6;
                    i4 = this.ng;
                    if (i9 <= i4 * i5) {
                        break;
                    }
                    this.nb = a(this.nb, this.nc, 1);
                    int i10 = 0;
                    while (true) {
                        int i11 = this.dL;
                        if (i10 < i11) {
                            this.nb[(this.nc * i11) + i10] = b(this.nd, (i11 * i7) + i10, i5, i6);
                            i10++;
                        }
                    }
                    this.ng++;
                    this.nc++;
                }
                int i12 = i3 + 1;
                this.nf = i12;
                if (i12 == i5) {
                    this.nf = 0;
                    com.applovin.exoplayer2.l.a.checkState(i4 == i6);
                    this.ng = 0;
                }
                i7++;
            } else {
                aO(i8 - 1);
                return;
            }
        }
    }

    private int a(short[] sArr, int i2, float f2, int i3) {
        int i4;
        if (f2 >= 2.0f) {
            i4 = (int) (i3 / (f2 - 1.0f));
        } else {
            this.nh = (int) ((i3 * (2.0f - f2)) / (f2 - 1.0f));
            i4 = i3;
        }
        short[] a2 = a(this.nb, this.nc, i4);
        this.nb = a2;
        a(i4, this.dL, a2, this.nc, sArr, i2, sArr, i2 + i3);
        this.nc += i4;
        return i4;
    }

    private int b(short[] sArr, int i2, float f2, int i3) {
        int i4;
        if (f2 < 0.5f) {
            i4 = (int) ((i3 * f2) / (1.0f - f2));
        } else {
            this.nh = (int) ((i3 * ((2.0f * f2) - 1.0f)) / (1.0f - f2));
            i4 = i3;
        }
        int i5 = i3 + i4;
        short[] a2 = a(this.nb, this.nc, i5);
        this.nb = a2;
        int i6 = this.dL;
        System.arraycopy(sArr, i2 * i6, a2, this.nc * i6, i6 * i3);
        a(i4, this.dL, this.nb, this.nc + i3, sArr, i2 + i3, sArr, i2);
        this.nc += i5;
        return i4;
    }

    private void k(float f2) {
        int b2;
        int i2 = this.na;
        if (i2 < this.mX) {
            return;
        }
        int i3 = 0;
        do {
            if (this.nh > 0) {
                b2 = aM(i3);
            } else {
                int a2 = a(this.mZ, i3);
                if (f2 > 1.0d) {
                    b2 = a2 + a(this.mZ, i3, f2, a2);
                } else {
                    b2 = b(this.mZ, i3, f2, a2);
                }
            }
            i3 += b2;
        } while (this.mX + i3 <= i2);
        aL(i3);
    }

    private void eP() {
        int i2 = this.nc;
        float f2 = this.gD;
        float f3 = this.gE;
        float f4 = f2 / f3;
        float f5 = this.mU * f3;
        double d2 = f4;
        if (d2 > 1.00001d || d2 < 0.99999d) {
            k(f4);
        } else {
            b(this.mZ, 0, this.na);
            this.na = 0;
        }
        if (f5 != 1.0f) {
            a(f5, i2);
        }
    }

    private static void a(int i2, int i3, short[] sArr, int i4, short[] sArr2, int i5, short[] sArr3, int i6) {
        for (int i7 = 0; i7 < i3; i7++) {
            int i8 = (i4 * i3) + i7;
            int i9 = (i6 * i3) + i7;
            int i10 = (i5 * i3) + i7;
            for (int i11 = 0; i11 < i2; i11++) {
                sArr[i8] = (short) (((sArr2[i10] * (i2 - i11)) + (sArr3[i9] * i11)) / i2);
                i8 += i3;
                i10 += i3;
                i9 += i3;
            }
        }
    }
}
