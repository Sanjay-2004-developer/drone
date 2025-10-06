package com.facebook.ads.redexgen.p284X;

import com.facebook.ads.internal.exoplayer2.thirdparty.Format;

/* renamed from: com.facebook.ads.redexgen.X.Eq */
/* loaded from: assets/audience_network.dex */
public final class C4188Eq {
    public static String[] A0I = {"AXNp2q2PpEahITHLh", "xQEpoEpGgC2eanPxpW7aZYHhG9yms2rq", "3j6TAof", "i8THqobYCLYXuqAnsJGXzeKTVyKCbEfb", "ggw9auSRsP4B09On0iatBfmdaYF861sQ", "10OfiNQ0BRtOqE95ZnYZi1qGxLNxD1sx", "iFzh6NRuyiOyJdjYiPViJ2RhowiTnlD0", "JJpEbWQFS8eJaCoVgzG8fIG9CRI9jzfg"};
    public int A00;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public Format A08;
    public int A01 = 1000;
    public int[] A0D = new int[1000];
    public long[] A0E = new long[1000];
    public long[] A0F = new long[1000];
    public int[] A0B = new int[1000];
    public int[] A0C = new int[1000];
    public C4014Bl[] A0H = new C4014Bl[1000];
    public Format[] A0G = new Format[1000];
    public long A06 = Long.MIN_VALUE;
    public long A07 = Long.MIN_VALUE;
    public boolean A09 = true;
    public boolean A0A = true;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public final synchronized int A09(C38809X c38809x, C5313XE c5313xe, boolean z, boolean z2, Format format, C4187Ep c4187Ep) {
        if (!A0I()) {
            if (z2) {
                c5313xe.A02(4);
                return -4;
            }
            Format format2 = this.A08;
            if (format2 == null || (!z && format2 == format)) {
                return -3;
            }
            c38809x.A00 = format2;
            return -5;
        }
        int A00 = A00(this.A03);
        if (z || this.A0G[A00] != format) {
            c38809x.A00 = this.A0G[A00];
            return -5;
        }
        if (c5313xe.A0B()) {
            return -3;
        }
        c5313xe.A00 = this.A0F[A00];
        c5313xe.A02(this.A0B[A00]);
        c4187Ep.A00 = this.A0C[A00];
        c4187Ep.A01 = this.A0E[A00];
        c4187Ep.A02 = this.A0H[A00];
        this.A03++;
        return -4;
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public final synchronized void A0G(long j2, int i2, long j3, int i3, C4014Bl c4014Bl) {
        if (this.A0A) {
            if ((i2 & 1) == 0) {
                return;
            } else {
                this.A0A = false;
            }
        }
        C4336HI.A04(!this.A09);
        A04(j2);
        int A00 = A00(this.A02);
        this.A0F[A00] = j2;
        long[] jArr = this.A0E;
        jArr[A00] = j3;
        this.A0C[A00] = i3;
        this.A0B[A00] = i2;
        this.A0H[A00] = c4014Bl;
        this.A0G[A00] = this.A08;
        this.A0D[A00] = this.A05;
        int i4 = this.A02 + 1;
        this.A02 = i4;
        int i5 = this.A01;
        if (i4 == i5) {
            int i6 = i5 + 1000;
            int[] iArr = new int[i6];
            long[] jArr2 = new long[i6];
            long[] jArr3 = new long[i6];
            int[] iArr2 = new int[i6];
            int[] iArr3 = new int[i6];
            C4014Bl[] c4014BlArr = new C4014Bl[i6];
            Format[] formatArr = new Format[i6];
            int i7 = this.A04;
            int i8 = i5 - i7;
            System.arraycopy(jArr, i7, jArr2, 0, i8);
            System.arraycopy(this.A0F, this.A04, jArr3, 0, i8);
            System.arraycopy(this.A0B, this.A04, iArr2, 0, i8);
            System.arraycopy(this.A0C, this.A04, iArr3, 0, i8);
            System.arraycopy(this.A0H, this.A04, c4014BlArr, 0, i8);
            System.arraycopy(this.A0G, this.A04, formatArr, 0, i8);
            System.arraycopy(this.A0D, this.A04, iArr, 0, i8);
            int i9 = this.A04;
            System.arraycopy(this.A0E, 0, jArr2, i8, i9);
            System.arraycopy(this.A0F, 0, jArr3, i8, i9);
            System.arraycopy(this.A0B, 0, iArr2, i8, i9);
            System.arraycopy(this.A0C, 0, iArr3, i8, i9);
            System.arraycopy(this.A0H, 0, c4014BlArr, i8, i9);
            System.arraycopy(this.A0G, 0, formatArr, i8, i9);
            System.arraycopy(this.A0D, 0, iArr, i8, i9);
            this.A0E = jArr2;
            this.A0F = jArr3;
            this.A0B = iArr2;
            this.A0C = iArr3;
            this.A0H = c4014BlArr;
            this.A0G = formatArr;
            this.A0D = iArr;
            this.A04 = 0;
            this.A02 = this.A01;
            this.A01 = i6;
        }
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public final synchronized boolean A0J(long j2) {
        if (this.A02 == 0) {
            return j2 > this.A06;
        }
        if (Math.max(this.A06, A03(this.A03)) >= j2) {
            return false;
        }
        int i2 = this.A02;
        int A00 = A00(i2 - 1);
        while (i2 > this.A03 && this.A0F[A00] >= j2) {
            i2--;
            A00--;
            if (A00 == -1) {
                A00 = this.A01 - 1;
            }
        }
        A0C(this.A00 + i2);
        return true;
    }

    private int A00(int i2) {
        int i3 = this.A04 + i2;
        int relativeIndex = this.A01;
        return i3 < relativeIndex ? i3 : i3 - relativeIndex;
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0014, code lost:
    
        if ((r0 & 1) != 0) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int A01(int r6, int r7, long r8, boolean r10) {
        /*
            r5 = this;
            r4 = -1
            r3 = 0
        L2:
            if (r3 >= r7) goto L21
            long[] r0 = r5.A0F
            r1 = r0[r6]
            int r0 = (r1 > r8 ? 1 : (r1 == r8 ? 0 : -1))
            if (r0 > 0) goto L21
            if (r10 == 0) goto L16
            int[] r0 = r5.A0B
            r0 = r0[r6]
            r0 = r0 & 1
            if (r0 == 0) goto L17
        L16:
            r4 = r3
        L17:
            int r6 = r6 + 1
            int r0 = r5.A01
            if (r6 != r0) goto L1e
            r6 = 0
        L1e:
            int r3 = r3 + 1
            goto L2
        L21:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.p284X.C4188Eq.A01(int, int, long, boolean):int");
    }

    private long A02(int i2) {
        this.A06 = Math.max(this.A06, A03(i2));
        int i3 = this.A02 - i2;
        this.A02 = i3;
        this.A00 += i2;
        int i4 = this.A04 + i2;
        this.A04 = i4;
        int i5 = this.A01;
        if (i4 >= i5) {
            this.A04 = i4 - i5;
        }
        int i6 = this.A03 - i2;
        this.A03 = i6;
        if (i6 < 0) {
            this.A03 = 0;
        }
        if (i3 == 0) {
            int i7 = this.A04;
            if (i7 != 0) {
                i5 = i7;
            }
            return this.A0E[i5 - 1] + this.A0C[r1];
        }
        return this.A0E[this.A04];
    }

    private long A03(int i2) {
        if (i2 == 0) {
            return Long.MIN_VALUE;
        }
        long j2 = Long.MIN_VALUE;
        int A00 = A00(i2 - 1);
        for (int i3 = 0; i3 < i2; i3++) {
            j2 = Math.max(j2, this.A0F[A00]);
            int i4 = this.A0B[A00];
            if ((i4 & 1) != 0) {
                break;
            }
            A00--;
            if (A00 == -1) {
                int i5 = this.A01;
                String[] strArr = A0I;
                if (strArr[6].charAt(24) == strArr[3].charAt(24)) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A0I;
                strArr2[2] = "ogUh654";
                strArr2[5] = "2cGjVSXzBWiJJ6u2fOJU9D000d34dgjx";
                A00 = i5 - 1;
            }
        }
        return j2;
    }

    private final synchronized void A04(long j2) {
        this.A07 = Math.max(this.A07, j2);
    }

    public final int A05() {
        return this.A00 + this.A03;
    }

    public final int A06() {
        return this.A00 + this.A02;
    }

    public final synchronized int A07() {
        int i2;
        int skipCount = this.A02;
        i2 = skipCount - this.A03;
        this.A03 = skipCount;
        return i2;
    }

    public final synchronized int A08(long j2, boolean z, boolean z2) {
        int A00 = A00(this.A03);
        if (!A0I() || j2 < this.A0F[A00] || (j2 > this.A07 && !z2)) {
            return -1;
        }
        int i2 = this.A02;
        int relativeReadIndex = this.A03;
        int offset = A01(A00, i2 - relativeReadIndex, j2, z);
        if (offset == -1) {
            return -1;
        }
        int relativeReadIndex2 = this.A03;
        this.A03 = relativeReadIndex2 + offset;
        return offset;
    }

    public final synchronized long A0A() {
        int i2 = this.A02;
        if (i2 == 0) {
            return -1L;
        }
        return A02(i2);
    }

    public final synchronized long A0B() {
        return this.A07;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long A0C(int r6) {
        /*
            r5 = this;
            int r2 = r5.A06()
            int r2 = r2 - r6
            r4 = 1
            if (r2 < 0) goto L2b
            int r1 = r5.A02
            int r0 = r5.A03
            int r1 = r1 - r0
            if (r2 > r1) goto L2b
            r0 = 1
        L10:
            com.facebook.ads.redexgen.p284X.C4336HI.A03(r0)
            int r0 = r5.A02
            int r0 = r0 - r2
            r5.A02 = r0
            long r2 = r5.A06
            long r0 = r5.A03(r0)
            long r0 = java.lang.Math.max(r2, r0)
            r5.A07 = r0
            int r0 = r5.A02
            if (r0 != 0) goto L2d
            r0 = 0
            return r0
        L2b:
            r0 = 0
            goto L10
        L2d:
            int r0 = r0 - r4
            int r1 = r5.A00(r0)
            long[] r0 = r5.A0E
            r2 = r0[r1]
            int[] r0 = r5.A0C
            r0 = r0[r1]
            long r0 = (long) r0
            long r2 = r2 + r0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.p284X.C4188Eq.A0C(int):long");
    }

    public final synchronized long A0D(long j2, boolean z, boolean z2) {
        int i2;
        int i3 = this.A02;
        if (i3 != 0) {
            long[] jArr = this.A0F;
            int searchLength = this.A04;
            if (j2 >= jArr[searchLength]) {
                if (z2 && (i2 = this.A03) != i3) {
                    i3 = i2 + 1;
                }
                int A01 = A01(searchLength, i3, j2, z);
                if (A01 == -1) {
                    return -1L;
                }
                return A02(A01);
            }
        }
        return -1L;
    }

    public final synchronized Format A0E() {
        return this.A09 ? null : this.A08;
    }

    public final synchronized void A0F() {
        this.A03 = 0;
    }

    public final void A0H(boolean z) {
        this.A02 = 0;
        this.A00 = 0;
        this.A04 = 0;
        this.A03 = 0;
        this.A0A = true;
        this.A06 = Long.MIN_VALUE;
        this.A07 = Long.MIN_VALUE;
        if (z) {
            this.A08 = null;
            this.A09 = true;
        }
    }

    public final synchronized boolean A0I() {
        return this.A03 != this.A02;
    }

    public final synchronized boolean A0K(Format format) {
        if (format == null) {
            this.A09 = true;
            return false;
        }
        this.A09 = false;
        if (C4377Hx.A0g(format, this.A08)) {
            return false;
        }
        this.A08 = format;
        return true;
    }
}
