package com.facebook.ads.redexgen.p284X;

import java.nio.charset.Charset;
import java.util.Arrays;
import kotlin.p433io.encoding.Base64;

/* renamed from: com.facebook.ads.redexgen.X.Hh */
/* loaded from: assets/audience_network.dex */
public final class C4361Hh {
    public static byte[] A03;
    public static String[] A04 = {"oSbtVRwphkTFlAHrFUFfvlQVewHH9uZD", "ke9406sA8vEe4ogcratlCLLRCygX4Y6v", "LkVrMYKeL4j", "rD3J2lWEcQES1OY4rXh7UnGCqOy7njew", "qJRaOB7ViewD6", "qa5huEKLFbsop1eqm4Yriado9DIEiYjV", "GSl3McmMnOZYTOuxGBg0tC3pnH", "ySC3qX4TjccxO5mLdOZ"};
    public byte[] A00;
    public int A01;
    public int A02;

    public static String A00(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A03, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            byte b2 = copyOfRange[i5];
            String[] strArr = A04;
            if (strArr[6].length() == strArr[4].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A04;
            strArr2[5] = "EdmI6fYX5kJGCYPfpqvG1yUufp2PCRFX";
            strArr2[3] = "bDUsxAC2PGUD72vhZpZ7z8M6PcC6y0P6";
            copyOfRange[i5] = (byte) ((b2 - i4) - 116);
        }
        return new String(copyOfRange);
    }

    public static void A01() {
        A03 = new byte[]{50, 87, 95, 74, 85, 82, 77, 9, 62, Base64.padSymbol, 47, 22, 33, 9, 92, 78, 90, 94, 78, 87, 76, 78, 9, 76, 88, 87, 93, 82, 87, 94, 74, 93, 82, 88, 87, 9, 75, 98, 93, 78, 35, 9, 41, 78, 86, 65, 76, 73, 68, 0, 53, 52, 38, 13, 24, 0, 83, 69, 81, 85, 69, 78, 67, 69, 0, 70, 73, 82, 83, 84, 0, 66, 89, 84, 69, 26, 0, -35, -8, -7, -87, -21, -14, -3, -87, -9, -8, -3, -87, 3, -18, -5, -8, -61, -87, -32, -33, -47, -72, -61};
    }

    static {
        A01();
    }

    public C4361Hh() {
    }

    public C4361Hh(int i2) {
        this.A00 = new byte[i2];
        this.A01 = i2;
    }

    public C4361Hh(byte[] bArr) {
        this.A00 = bArr;
        this.A01 = bArr.length;
    }

    public C4361Hh(byte[] bArr, int i2) {
        this.A00 = bArr;
        this.A01 = i2;
    }

    public final char A02() {
        byte[] bArr = this.A00;
        int i2 = this.A02;
        return (char) ((bArr[i2 + 1] & 255) | ((bArr[i2] & 255) << 8));
    }

    public final double A03() {
        return Double.longBitsToDouble(A0L());
    }

    public final int A04() {
        return this.A01 - this.A02;
    }

    public final int A05() {
        byte[] bArr = this.A00;
        if (bArr == null) {
            return 0;
        }
        return bArr.length;
    }

    public final int A06() {
        return this.A02;
    }

    public final int A07() {
        return this.A01;
    }

    public final int A08() {
        byte[] bArr = this.A00;
        int i2 = this.A02;
        int i3 = i2 + 1;
        this.A02 = i3;
        int i4 = (bArr[i2] & 255) << 24;
        int i5 = i3 + 1;
        this.A02 = i5;
        int i6 = i4 | ((bArr[i3] & 255) << 16);
        int i7 = i5 + 1;
        this.A02 = i7;
        int i8 = i6 | ((bArr[i5] & 255) << 8);
        this.A02 = i7 + 1;
        return (bArr[i7] & 255) | i8;
    }

    public final int A09() {
        byte[] bArr = this.A00;
        int i2 = this.A02;
        int i3 = i2 + 1;
        this.A02 = i3;
        int i4 = ((bArr[i2] & 255) << 24) >> 8;
        int i5 = i3 + 1;
        this.A02 = i5;
        int i6 = i4 | ((bArr[i3] & 255) << 8);
        this.A02 = i5 + 1;
        return (bArr[i5] & 255) | i6;
    }

    public final int A0A() {
        byte[] bArr = this.A00;
        int i2 = this.A02;
        int i3 = i2 + 1;
        this.A02 = i3;
        int i4 = bArr[i2] & 255;
        int i5 = i3 + 1;
        this.A02 = i5;
        int i6 = i4 | ((bArr[i3] & 255) << 8);
        int i7 = i5 + 1;
        this.A02 = i7;
        int i8 = i6 | ((bArr[i5] & 255) << 16);
        this.A02 = i7 + 1;
        return ((bArr[i7] & 255) << 24) | i8;
    }

    public final int A0B() {
        int A0A = A0A();
        if (A0A >= 0) {
            return A0A;
        }
        throw new IllegalStateException(A00(77, 18, 21) + A0A);
    }

    public final int A0C() {
        byte[] bArr = this.A00;
        int i2 = this.A02;
        int i3 = i2 + 1;
        this.A02 = i3;
        int i4 = bArr[i2] & 255;
        this.A02 = i3 + 1;
        return ((bArr[i3] & 255) << 8) | i4;
    }

    public final int A0D() {
        int b2 = A0E();
        int b1 = A0E();
        int b4 = A0E();
        int b3 = A0E();
        int b22 = (b2 << 21) | (b1 << 14);
        int b12 = b4 << 7;
        return b22 | b12 | b3;
    }

    public final int A0E() {
        byte[] bArr = this.A00;
        int i2 = this.A02;
        this.A02 = i2 + 1;
        return bArr[i2] & 255;
    }

    public final int A0F() {
        byte[] bArr = this.A00;
        int i2 = this.A02;
        int i3 = i2 + 1;
        this.A02 = i3;
        int i4 = (bArr[i2] & 255) << 8;
        int i5 = i3 + 1;
        this.A02 = i5;
        int i6 = (bArr[i3] & 255) | i4;
        int result = i5 + 2;
        this.A02 = result;
        return i6;
    }

    public final int A0G() {
        byte[] bArr = this.A00;
        int i2 = this.A02;
        int i3 = i2 + 1;
        this.A02 = i3;
        int i4 = (bArr[i2] & 255) << 16;
        int i5 = i3 + 1;
        this.A02 = i5;
        int i6 = i4 | ((bArr[i3] & 255) << 8);
        this.A02 = i5 + 1;
        return (bArr[i5] & 255) | i6;
    }

    public final int A0H() {
        int A08 = A08();
        if (A08 >= 0) {
            return A08;
        }
        throw new IllegalStateException(A00(77, 18, 21) + A08);
    }

    public final int A0I() {
        byte[] bArr = this.A00;
        int i2 = this.A02;
        int i3 = i2 + 1;
        this.A02 = i3;
        int i4 = (bArr[i2] & 255) << 8;
        this.A02 = i3 + 1;
        return (bArr[i3] & 255) | i4;
    }

    public final long A0J() {
        byte[] bArr = this.A00;
        int i2 = this.A02 + 1;
        this.A02 = i2;
        int i3 = i2 + 1;
        this.A02 = i3;
        int i4 = i3 + 1;
        this.A02 = i4;
        long j2 = (bArr[r0] & 255) | ((bArr[i2] & 255) << 8) | ((bArr[i3] & 255) << 16);
        int i5 = i4 + 1;
        this.A02 = i5;
        long j3 = j2 | ((bArr[i4] & 255) << 24);
        int i6 = i5 + 1;
        this.A02 = i6;
        long j4 = j3 | ((bArr[i5] & 255) << 32);
        int i7 = i6 + 1;
        this.A02 = i7;
        long j5 = j4 | ((bArr[i6] & 255) << 40);
        int i8 = i7 + 1;
        this.A02 = i8;
        long j6 = j5 | ((bArr[i7] & 255) << 48);
        this.A02 = i8 + 1;
        return ((bArr[i8] & 255) << 56) | j6;
    }

    public final long A0K() {
        byte[] bArr = this.A00;
        int i2 = this.A02 + 1;
        this.A02 = i2;
        int i3 = i2 + 1;
        this.A02 = i3;
        int i4 = i3 + 1;
        this.A02 = i4;
        long j2 = (bArr[r0] & 255) | ((bArr[i2] & 255) << 8) | ((bArr[i3] & 255) << 16);
        this.A02 = i4 + 1;
        return ((bArr[i4] & 255) << 24) | j2;
    }

    public final long A0L() {
        byte[] bArr = this.A00;
        int i2 = this.A02 + 1;
        this.A02 = i2;
        int i3 = i2 + 1;
        this.A02 = i3;
        long j2 = ((bArr[r0] & 255) << 56) | ((bArr[i2] & 255) << 48);
        int i4 = i3 + 1;
        this.A02 = i4;
        long j3 = j2 | ((bArr[i3] & 255) << 40);
        int i5 = i4 + 1;
        this.A02 = i5;
        long j4 = j3 | ((bArr[i4] & 255) << 32);
        int i6 = i5 + 1;
        this.A02 = i6;
        long j5 = j4 | ((bArr[i5] & 255) << 24);
        int i7 = i6 + 1;
        this.A02 = i7;
        long j6 = j5 | ((bArr[i6] & 255) << 16);
        int i8 = i7 + 1;
        this.A02 = i8;
        long j7 = j6 | ((bArr[i7] & 255) << 8);
        this.A02 = i8 + 1;
        return (bArr[i8] & 255) | j7;
    }

    public final long A0M() {
        byte[] bArr = this.A00;
        int i2 = this.A02 + 1;
        this.A02 = i2;
        int i3 = i2 + 1;
        this.A02 = i3;
        long j2 = ((bArr[r0] & 255) << 24) | ((bArr[i2] & 255) << 16);
        int i4 = i3 + 1;
        this.A02 = i4;
        long j3 = j2 | ((bArr[i3] & 255) << 8);
        this.A02 = i4 + 1;
        return (bArr[i4] & 255) | j3;
    }

    public final long A0N() {
        long A0L = A0L();
        if (A0L >= 0) {
            return A0L;
        }
        throw new IllegalStateException(A00(77, 18, 21) + A0L);
    }

    public final long A0O() {
        int i2 = 0;
        byte[] bArr = this.A00;
        int length = this.A02;
        long value = bArr[length];
        int i3 = 7;
        while (true) {
            if (i3 < 0) {
                break;
            }
            int length2 = 1 << i3;
            if ((length2 & value) != 0) {
                i3--;
            } else if (i3 < 6) {
                int length3 = 1 << i3;
                value &= length3 - 1;
                i2 = 7 - i3;
            } else if (i3 == 7) {
                i2 = 1;
            }
        }
        if (i2 != 0) {
            for (int i4 = 1; i4 < i2; i4++) {
                byte[] bArr2 = this.A00;
                int i5 = this.A02;
                int i6 = A04[2].length();
                if (i6 != 11) {
                    throw new RuntimeException();
                }
                A04[2] = "bgE5KGMxqsO";
                int i7 = bArr2[i5 + i4];
                int i8 = i7 & 192;
                if (i8 == 128) {
                    int length4 = i7 & 63;
                    value = (value << 6) | length4;
                } else {
                    throw new NumberFormatException(A00(0, 42, 117) + value);
                }
            }
            int length5 = this.A02;
            this.A02 = length5 + i2;
            return value;
        }
        throw new NumberFormatException(A00(42, 35, 108) + value);
    }

    /* JADX WARN: Incorrect condition in loop: B:7:0x000c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String A0P() {
        /*
            r6 = this;
            int r0 = r6.A04()
            if (r0 != 0) goto L8
            r0 = 0
            return r0
        L8:
            int r3 = r6.A02
        La:
            int r0 = r6.A01
            if (r3 >= r0) goto L1b
            byte[] r0 = r6.A00
            r0 = r0[r3]
            boolean r0 = com.facebook.ads.redexgen.p284X.C4377Hx.A0d(r0)
            if (r0 != 0) goto L1b
            int r3 = r3 + 1
            goto La
        L1b:
            int r5 = r6.A02
            int r0 = r3 - r5
            r4 = 3
            if (r0 < r4) goto L3d
            byte[] r2 = r6.A00
            r1 = r2[r5]
            r0 = -17
            if (r1 != r0) goto L3d
            int r0 = r5 + 1
            r1 = r2[r0]
            r0 = -69
            if (r1 != r0) goto L3d
            int r0 = r5 + 2
            r1 = r2[r0]
            r0 = -65
            if (r1 != r0) goto L3d
            int r5 = r5 + r4
            r6.A02 = r5
        L3d:
            byte[] r2 = r6.A00
            int r1 = r6.A02
            int r0 = r3 - r1
            java.lang.String r5 = com.facebook.ads.redexgen.p284X.C4377Hx.A0R(r2, r1, r0)
            r6.A02 = r3
            int r2 = r6.A01
            if (r3 != r2) goto L4e
            return r5
        L4e:
            byte[] r4 = r6.A00
            r1 = r4[r3]
            r0 = 13
            if (r1 != r0) goto L5d
            int r0 = r3 + 1
            r6.A02 = r0
            if (r0 != r2) goto L5d
            return r5
        L5d:
            int r3 = r6.A02
            java.lang.String[] r1 = com.facebook.ads.redexgen.p284X.C4361Hh.A04
            r0 = 0
            r1 = r1[r0]
            r0 = 27
            char r1 = r1.charAt(r0)
            r0 = 105(0x69, float:1.47E-43)
            if (r1 == r0) goto La5
            java.lang.String[] r2 = com.facebook.ads.redexgen.p284X.C4361Hh.A04
            java.lang.String r1 = "dK52fOK8jWv7xyi3a3n"
            r0 = 7
            r2[r0] = r1
            r1 = r4[r3]
            r0 = 10
            if (r1 != r0) goto L9a
            int r3 = r3 + 1
            java.lang.String[] r1 = com.facebook.ads.redexgen.p284X.C4361Hh.A04
            r0 = 0
            r1 = r1[r0]
            r0 = 27
            char r1 = r1.charAt(r0)
            r0 = 105(0x69, float:1.47E-43)
            if (r1 == r0) goto L9b
            java.lang.String[] r2 = com.facebook.ads.redexgen.p284X.C4361Hh.A04
            java.lang.String r1 = "CzkRNJa9FDUHAtzqy7ViO0FrfGLEXvBM"
            r0 = 5
            r2[r0] = r1
            java.lang.String r1 = "L6K2rBVJE7KS5cY2UbZwATPHMS3LrQAX"
            r0 = 3
            r2[r0] = r1
            r6.A02 = r3
        L9a:
            return r5
        L9b:
            java.lang.String[] r2 = com.facebook.ads.redexgen.p284X.C4361Hh.A04
            java.lang.String r1 = "fuXjTapUFN2iKU6xFo1uSk4UrCSPBhbp"
            r0 = 0
            r2[r0] = r1
            r6.A02 = r3
            goto L9a
        La5:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.p284X.C4361Hh.A0P():java.lang.String");
    }

    /* JADX WARN: Incorrect condition in loop: B:7:0x000c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String A0Q() {
        /*
            r4 = this;
            int r0 = r4.A04()
            if (r0 != 0) goto L8
            r0 = 0
            return r0
        L8:
            int r3 = r4.A02
        La:
            int r0 = r4.A01
            if (r3 >= r0) goto L17
            byte[] r0 = r4.A00
            r0 = r0[r3]
            if (r0 == 0) goto L17
            int r3 = r3 + 1
            goto La
        L17:
            byte[] r2 = r4.A00
            int r1 = r4.A02
            int r0 = r3 - r1
            java.lang.String r1 = com.facebook.ads.redexgen.p284X.C4377Hx.A0R(r2, r1, r0)
            r4.A02 = r3
            int r0 = r4.A01
            if (r3 >= r0) goto L2b
            int r0 = r3 + 1
            r4.A02 = r0
        L2b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.p284X.C4361Hh.A0Q():java.lang.String");
    }

    public final String A0R(int i2) {
        if (i2 == 0) {
            return A00(0, 0, 25);
        }
        int i3 = i2;
        int lastIndex = this.A02;
        int stringLength = lastIndex + i2;
        int i4 = stringLength - 1;
        int stringLength2 = this.A01;
        if (i4 < stringLength2) {
            int stringLength3 = this.A00[i4];
            if (stringLength3 == 0) {
                i3--;
            }
        }
        String A0R = C4377Hx.A0R(this.A00, lastIndex, i3);
        String[] strArr = A04;
        String str = strArr[6];
        String str2 = strArr[4];
        int length = str.length();
        int stringLength4 = str2.length();
        if (length == stringLength4) {
            throw new RuntimeException();
        }
        String[] strArr2 = A04;
        strArr2[6] = "dyM2aynMSNvMWhKjh5bvH5o1wH";
        strArr2[4] = "u6o51QVZzHu50";
        int stringLength5 = this.A02;
        this.A02 = stringLength5 + i2;
        return A0R;
    }

    public final String A0S(int i2) {
        return A0T(i2, Charset.forName(A00(95, 5, 23)));
    }

    public final String A0T(int i2, Charset charset) {
        String str = new String(this.A00, this.A02, i2, charset);
        this.A02 += i2;
        return str;
    }

    public final short A0U() {
        byte[] bArr = this.A00;
        int i2 = this.A02;
        int i3 = i2 + 1;
        this.A02 = i3;
        int i4 = (bArr[i2] & 255) << 8;
        this.A02 = i3 + 1;
        return (short) ((bArr[i3] & 255) | i4);
    }

    public final void A0V() {
        this.A02 = 0;
        this.A01 = 0;
    }

    public final void A0W(int i2) {
        A0b(A05() < i2 ? new byte[i2] : this.A00, i2);
    }

    public final void A0X(int i2) {
        C4336HI.A03(i2 >= 0 && i2 <= this.A00.length);
        this.A01 = i2;
    }

    public final void A0Y(int i2) {
        C4336HI.A03(i2 >= 0 && i2 <= this.A01);
        this.A02 = i2;
    }

    public final void A0Z(int i2) {
        A0Y(this.A02 + i2);
    }

    public final void A0a(C4360Hg c4360Hg, int i2) {
        A0c(c4360Hg.A00, 0, i2);
        c4360Hg.A07(0);
    }

    public final void A0b(byte[] bArr, int i2) {
        this.A00 = bArr;
        this.A01 = i2;
        this.A02 = 0;
    }

    public final void A0c(byte[] bArr, int i2, int i3) {
        System.arraycopy(this.A00, this.A02, bArr, i2, i3);
        this.A02 += i3;
    }
}
