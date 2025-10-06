package com.applovin.exoplayer2.p023b;

import com.applovin.exoplayer2.p063l.C1383a;
import java.nio.ShortBuffer;
import java.util.Arrays;

/* renamed from: com.applovin.exoplayer2.b.v */
/* loaded from: classes.dex */
final class C0931v {

    /* renamed from: dL */
    private final int f2178dL;

    /* renamed from: gD */
    private final float f2179gD;

    /* renamed from: gE */
    private final float f2180gE;

    /* renamed from: mT */
    private final int f2181mT;

    /* renamed from: mU */
    private final float f2182mU;

    /* renamed from: mV */
    private final int f2183mV;

    /* renamed from: mW */
    private final int f2184mW;

    /* renamed from: mX */
    private final int f2185mX;

    /* renamed from: mY */
    private final short[] f2186mY;

    /* renamed from: mZ */
    private short[] f2187mZ;

    /* renamed from: na */
    private int f2188na;

    /* renamed from: nb */
    private short[] f2189nb;

    /* renamed from: nc */
    private int f2190nc;

    /* renamed from: nd */
    private short[] f2191nd;

    /* renamed from: ne */
    private int f2192ne;

    /* renamed from: nf */
    private int f2193nf;

    /* renamed from: ng */
    private int f2194ng;

    /* renamed from: nh */
    private int f2195nh;

    /* renamed from: ni */
    private int f2196ni;

    /* renamed from: nj */
    private int f2197nj;

    /* renamed from: nk */
    private int f2198nk;

    /* renamed from: nl */
    private int f2199nl;

    public C0931v(int i2, int i3, float f2, float f3, int i4) {
        this.f2181mT = i2;
        this.f2178dL = i3;
        this.f2179gD = f2;
        this.f2180gE = f3;
        this.f2182mU = i2 / i4;
        this.f2183mV = i2 / 400;
        int i5 = i2 / 65;
        this.f2184mW = i5;
        int i6 = i5 * 2;
        this.f2185mX = i6;
        this.f2186mY = new short[i6];
        this.f2187mZ = new short[i6 * i3];
        this.f2189nb = new short[i6 * i3];
        this.f2191nd = new short[i6 * i3];
    }

    /* renamed from: eN */
    public int m3187eN() {
        return this.f2188na * this.f2178dL * 2;
    }

    /* renamed from: a */
    public void m3183a(ShortBuffer shortBuffer) {
        int remaining = shortBuffer.remaining();
        int i2 = this.f2178dL;
        int i3 = remaining / i2;
        short[] m3171a = m3171a(this.f2187mZ, this.f2188na, i3);
        this.f2187mZ = m3171a;
        shortBuffer.get(m3171a, this.f2188na * this.f2178dL, ((i2 * i3) * 2) / 2);
        this.f2188na += i3;
        m3180eP();
    }

    /* renamed from: b */
    public void m3184b(ShortBuffer shortBuffer) {
        int min = Math.min(shortBuffer.remaining() / this.f2178dL, this.f2190nc);
        shortBuffer.put(this.f2189nb, 0, this.f2178dL * min);
        int i2 = this.f2190nc - min;
        this.f2190nc = i2;
        short[] sArr = this.f2189nb;
        int i3 = this.f2178dL;
        System.arraycopy(sArr, min * i3, sArr, 0, i2 * i3);
    }

    /* renamed from: dG */
    public void m3185dG() {
        int i2;
        int i3 = this.f2188na;
        float f2 = this.f2179gD;
        float f3 = this.f2180gE;
        int i4 = this.f2190nc + ((int) ((((i3 / (f2 / f3)) + this.f2192ne) / (this.f2182mU * f3)) + 0.5f));
        this.f2187mZ = m3171a(this.f2187mZ, i3, (this.f2185mX * 2) + i3);
        int i5 = 0;
        while (true) {
            i2 = this.f2185mX;
            int i6 = this.f2178dL;
            if (i5 >= i2 * 2 * i6) {
                break;
            }
            this.f2187mZ[(i6 * i3) + i5] = 0;
            i5++;
        }
        this.f2188na += i2 * 2;
        m3180eP();
        if (this.f2190nc > i4) {
            this.f2190nc = i4;
        }
        this.f2188na = 0;
        this.f2195nh = 0;
        this.f2192ne = 0;
    }

    /* renamed from: dI */
    public void m3186dI() {
        this.f2188na = 0;
        this.f2190nc = 0;
        this.f2192ne = 0;
        this.f2193nf = 0;
        this.f2194ng = 0;
        this.f2195nh = 0;
        this.f2196ni = 0;
        this.f2197nj = 0;
        this.f2198nk = 0;
        this.f2199nl = 0;
    }

    /* renamed from: eO */
    public int m3188eO() {
        return this.f2190nc * this.f2178dL * 2;
    }

    /* renamed from: a */
    private short[] m3171a(short[] sArr, int i2, int i3) {
        int length = sArr.length;
        int i4 = this.f2178dL;
        int i5 = length / i4;
        return i2 + i3 <= i5 ? sArr : Arrays.copyOf(sArr, (((i5 * 3) / 2) + i3) * i4);
    }

    /* renamed from: aL */
    private void m3172aL(int i2) {
        int i3 = this.f2188na - i2;
        short[] sArr = this.f2187mZ;
        int i4 = this.f2178dL;
        System.arraycopy(sArr, i2 * i4, sArr, 0, i4 * i3);
        this.f2188na = i3;
    }

    /* renamed from: b */
    private void m3178b(short[] sArr, int i2, int i3) {
        short[] m3171a = m3171a(this.f2189nb, this.f2190nc, i3);
        this.f2189nb = m3171a;
        int i4 = this.f2178dL;
        System.arraycopy(sArr, i2 * i4, m3171a, this.f2190nc * i4, i4 * i3);
        this.f2190nc += i3;
    }

    /* renamed from: aM */
    private int m3173aM(int i2) {
        int min = Math.min(this.f2185mX, this.f2195nh);
        m3178b(this.f2187mZ, i2, min);
        this.f2195nh -= min;
        return min;
    }

    /* renamed from: c */
    private void m3179c(short[] sArr, int i2, int i3) {
        int i4 = this.f2185mX / i3;
        int i5 = this.f2178dL;
        int i6 = i3 * i5;
        int i7 = i2 * i5;
        for (int i8 = 0; i8 < i4; i8++) {
            int i9 = 0;
            for (int i10 = 0; i10 < i6; i10++) {
                i9 += sArr[(i8 * i6) + i7 + i10];
            }
            this.f2186mY[i8] = (short) (i9 / i6);
        }
    }

    /* renamed from: a */
    private int m3168a(short[] sArr, int i2, int i3, int i4) {
        int i5 = i2 * this.f2178dL;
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
        this.f2198nk = i7 / i8;
        this.f2199nl = i9 / i6;
        return i8;
    }

    /* renamed from: n */
    private boolean m3182n(int i2, int i3) {
        return i2 != 0 && this.f2196ni != 0 && i3 <= i2 * 3 && i2 * 2 > this.f2197nj * 3;
    }

    /* renamed from: a */
    private int m3166a(short[] sArr, int i2) {
        int i3;
        int i4 = this.f2181mT;
        int i5 = i4 > 4000 ? i4 / 4000 : 1;
        if (this.f2178dL == 1 && i5 == 1) {
            i3 = m3168a(sArr, i2, this.f2183mV, this.f2184mW);
        } else {
            m3179c(sArr, i2, i5);
            int m3168a = m3168a(this.f2186mY, 0, this.f2183mV / i5, this.f2184mW / i5);
            if (i5 != 1) {
                int i6 = m3168a * i5;
                int i7 = i5 * 4;
                int i8 = i6 - i7;
                int i9 = i6 + i7;
                int i10 = this.f2183mV;
                if (i8 < i10) {
                    i8 = i10;
                }
                int i11 = this.f2184mW;
                if (i9 > i11) {
                    i9 = i11;
                }
                if (this.f2178dL == 1) {
                    i3 = m3168a(sArr, i2, i8, i9);
                } else {
                    m3179c(sArr, i2, 1);
                    i3 = m3168a(this.f2186mY, 0, i8, i9);
                }
            } else {
                i3 = m3168a;
            }
        }
        int i12 = m3182n(this.f2198nk, this.f2199nl) ? this.f2196ni : i3;
        this.f2197nj = this.f2198nk;
        this.f2196ni = i3;
        return i12;
    }

    /* renamed from: aN */
    private void m3174aN(int i2) {
        int i3 = this.f2190nc - i2;
        short[] m3171a = m3171a(this.f2191nd, this.f2192ne, i3);
        this.f2191nd = m3171a;
        short[] sArr = this.f2189nb;
        int i4 = this.f2178dL;
        System.arraycopy(sArr, i2 * i4, m3171a, this.f2192ne * i4, i4 * i3);
        this.f2190nc = i2;
        this.f2192ne += i3;
    }

    /* renamed from: aO */
    private void m3175aO(int i2) {
        if (i2 == 0) {
            return;
        }
        short[] sArr = this.f2191nd;
        int i3 = this.f2178dL;
        System.arraycopy(sArr, i2 * i3, sArr, 0, (this.f2192ne - i2) * i3);
        this.f2192ne -= i2;
    }

    /* renamed from: b */
    private short m3177b(short[] sArr, int i2, int i3, int i4) {
        short s2 = sArr[i2];
        short s3 = sArr[i2 + this.f2178dL];
        int i5 = this.f2194ng * i3;
        int i6 = this.f2193nf;
        int i7 = i6 * i4;
        int i8 = (i6 + 1) * i4;
        int i9 = i8 - i5;
        int i10 = i8 - i7;
        return (short) (((s2 * i9) + ((i10 - i9) * s3)) / i10);
    }

    /* renamed from: a */
    private void m3169a(float f2, int i2) {
        int i3;
        int i4;
        if (this.f2190nc == i2) {
            return;
        }
        int i5 = this.f2181mT;
        int i6 = (int) (i5 / f2);
        while (true) {
            if (i6 <= 16384 && i5 <= 16384) {
                break;
            }
            i6 /= 2;
            i5 /= 2;
        }
        m3174aN(i2);
        int i7 = 0;
        while (true) {
            int i8 = this.f2192ne;
            if (i7 < i8 - 1) {
                while (true) {
                    i3 = this.f2193nf;
                    int i9 = (i3 + 1) * i6;
                    i4 = this.f2194ng;
                    if (i9 <= i4 * i5) {
                        break;
                    }
                    this.f2189nb = m3171a(this.f2189nb, this.f2190nc, 1);
                    int i10 = 0;
                    while (true) {
                        int i11 = this.f2178dL;
                        if (i10 < i11) {
                            this.f2189nb[(this.f2190nc * i11) + i10] = m3177b(this.f2191nd, (i11 * i7) + i10, i5, i6);
                            i10++;
                        }
                    }
                    this.f2194ng++;
                    this.f2190nc++;
                }
                int i12 = i3 + 1;
                this.f2193nf = i12;
                if (i12 == i5) {
                    this.f2193nf = 0;
                    C1383a.checkState(i4 == i6);
                    this.f2194ng = 0;
                }
                i7++;
            } else {
                m3175aO(i8 - 1);
                return;
            }
        }
    }

    /* renamed from: a */
    private int m3167a(short[] sArr, int i2, float f2, int i3) {
        int i4;
        if (f2 >= 2.0f) {
            i4 = (int) (i3 / (f2 - 1.0f));
        } else {
            this.f2195nh = (int) ((i3 * (2.0f - f2)) / (f2 - 1.0f));
            i4 = i3;
        }
        short[] m3171a = m3171a(this.f2189nb, this.f2190nc, i4);
        this.f2189nb = m3171a;
        m3170a(i4, this.f2178dL, m3171a, this.f2190nc, sArr, i2, sArr, i2 + i3);
        this.f2190nc += i4;
        return i4;
    }

    /* renamed from: b */
    private int m3176b(short[] sArr, int i2, float f2, int i3) {
        int i4;
        if (f2 < 0.5f) {
            i4 = (int) ((i3 * f2) / (1.0f - f2));
        } else {
            this.f2195nh = (int) ((i3 * ((2.0f * f2) - 1.0f)) / (1.0f - f2));
            i4 = i3;
        }
        int i5 = i3 + i4;
        short[] m3171a = m3171a(this.f2189nb, this.f2190nc, i5);
        this.f2189nb = m3171a;
        int i6 = this.f2178dL;
        System.arraycopy(sArr, i2 * i6, m3171a, this.f2190nc * i6, i6 * i3);
        m3170a(i4, this.f2178dL, this.f2189nb, this.f2190nc + i3, sArr, i2 + i3, sArr, i2);
        this.f2190nc += i5;
        return i4;
    }

    /* renamed from: k */
    private void m3181k(float f2) {
        int m3176b;
        int i2 = this.f2188na;
        if (i2 < this.f2185mX) {
            return;
        }
        int i3 = 0;
        do {
            if (this.f2195nh > 0) {
                m3176b = m3173aM(i3);
            } else {
                int m3166a = m3166a(this.f2187mZ, i3);
                if (f2 > 1.0d) {
                    m3176b = m3166a + m3167a(this.f2187mZ, i3, f2, m3166a);
                } else {
                    m3176b = m3176b(this.f2187mZ, i3, f2, m3166a);
                }
            }
            i3 += m3176b;
        } while (this.f2185mX + i3 <= i2);
        m3172aL(i3);
    }

    /* renamed from: eP */
    private void m3180eP() {
        int i2 = this.f2190nc;
        float f2 = this.f2179gD;
        float f3 = this.f2180gE;
        float f4 = f2 / f3;
        float f5 = this.f2182mU * f3;
        double d2 = f4;
        if (d2 > 1.00001d || d2 < 0.99999d) {
            m3181k(f4);
        } else {
            m3178b(this.f2187mZ, 0, this.f2188na);
            this.f2188na = 0;
        }
        if (f5 != 1.0f) {
            m3169a(f5, i2);
        }
    }

    /* renamed from: a */
    private static void m3170a(int i2, int i3, short[] sArr, int i4, short[] sArr2, int i5, short[] sArr3, int i6) {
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
