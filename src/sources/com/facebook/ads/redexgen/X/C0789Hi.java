package com.facebook.ads.redexgen.X;

/* renamed from: com.facebook.ads.redexgen.X.Hi, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0789Hi {
    public static String[] A04 = {"BtHKr", "GAfuq", "1TcIbYyYGpE6Ekv4glvvfZz9bC", "q9fmd3d0ImW5Daxca", "ooOXUvpeMSptobOLnq6qd7gNdq", "VwsWXVZM3brBJlmy9", "pSziVAe", "zUHU2CyO73eexnRwL2LOOWJW4Jr0bcWv"};
    public int A00;
    public int A01;
    public int A02;
    public byte[] A03;

    public C0789Hi(byte[] bArr, int i2, int i3) {
        A08(bArr, i2, i3);
    }

    private int A00() {
        int i2 = 0;
        while (!A0A()) {
            i2++;
        }
        int i3 = (1 << i2) - 1;
        int leadingZeros = i2 > 0 ? A05(i2) : 0;
        return i3 + leadingZeros;
    }

    private void A01() {
        boolean z;
        int i2 = this.A02;
        if (i2 >= 0) {
            int i3 = this.A01;
            if (A04[1].length() == 29) {
                throw new RuntimeException();
            }
            String[] strArr = A04;
            strArr[6] = "f06qvbC";
            strArr[0] = "HuIz9";
            if (i2 < i3 || (i2 == i3 && this.A00 == 0)) {
                z = true;
                HI.A04(z);
            }
        }
        z = false;
        HI.A04(z);
    }

    private boolean A02(int i2) {
        if (2 <= i2 && i2 < this.A01) {
            byte[] bArr = this.A03;
            byte b2 = bArr[i2];
            String[] strArr = A04;
            if (strArr[6].length() != strArr[0].length()) {
                String[] strArr2 = A04;
                strArr2[5] = "Jod3dkhqFQ8qWj2s5";
                strArr2[3] = "0zxF2BZpdiUX5xaGz";
                if (b2 == 3 && bArr[i2 - 2] == 0) {
                    byte b3 = bArr[i2 - 1];
                    String[] strArr3 = A04;
                    if (strArr3[6].length() != strArr3[0].length()) {
                        String[] strArr4 = A04;
                        strArr4[6] = "lQKXp2Z";
                        strArr4[0] = "Kosug";
                        if (b3 == 0) {
                            return true;
                        }
                    }
                }
            }
            throw new RuntimeException();
        }
        return false;
    }

    public final int A03() {
        int A00 = A00();
        int codeNum = A00 % 2;
        int i2 = codeNum == 0 ? -1 : 1;
        int codeNum2 = A00 + 1;
        return i2 * (codeNum2 / 2);
    }

    public final int A04() {
        return A00();
    }

    public final int A05(int i2) {
        int i3;
        int i4 = 0;
        int returnValue = this.A00;
        this.A00 = returnValue + i2;
        while (true) {
            i3 = this.A00;
            if (i3 <= 8) {
                break;
            }
            int i5 = i3 - 8;
            this.A00 = i5;
            byte[] bArr = this.A03;
            int i6 = this.A02;
            int returnValue2 = bArr[i6];
            i4 |= (returnValue2 & 255) << i5;
            int returnValue3 = i6 + 1;
            if (!A02(returnValue3)) {
                r7 = 1;
            }
            this.A02 = i6 + r7;
        }
        byte[] bArr2 = this.A03;
        int i7 = this.A02;
        int returnValue4 = bArr2[i7];
        int i8 = returnValue4 & 255;
        String[] strArr = A04;
        String str = strArr[5];
        String str2 = strArr[3];
        int length = str.length();
        int returnValue5 = str2.length();
        if (length != returnValue5) {
            throw new RuntimeException();
        }
        A04[7] = "CI85ryy9UuGcWp4q0bXmx78DrLL4QG6i";
        int returnValue6 = 8 - i3;
        int i9 = i4 | (i8 >> returnValue6);
        int returnValue7 = (-1) >>> (32 - i2);
        int i10 = i9 & returnValue7;
        if (i3 == 8) {
            this.A00 = 0;
            int returnValue8 = i7 + 1;
            this.A02 = i7 + (A02(returnValue8) ? 2 : 1);
        }
        A01();
        return i10;
    }

    public final void A06() {
        int i2 = this.A00 + 1;
        this.A00 = i2;
        if (i2 == 8) {
            this.A00 = 0;
            int i3 = this.A02;
            this.A02 = i3 + (A02(i3 + 1) ? 2 : 1);
        }
        A01();
    }

    public final void A07(int i2) {
        int i3 = this.A02;
        int oldByteOffset = i2 / 8;
        int numBytes = this.A02 + oldByteOffset;
        this.A02 = numBytes;
        int i4 = this.A00 + (i2 - (oldByteOffset * 8));
        this.A00 = i4;
        if (i4 > 7) {
            int i5 = numBytes + 1;
            String[] strArr = A04;
            if (strArr[2].length() != strArr[4].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A04;
            strArr2[2] = "WKnUhbHg5PXpVOXLjQbslPOixC";
            strArr2[4] = "5elOCNAU3UTje1WUqtoqjArHkZ";
            this.A02 = i5;
            this.A00 = i4 - 8;
        }
        int numBytes2 = i3 + 1;
        while (numBytes2 <= this.A02) {
            if (A02(numBytes2)) {
                this.A02++;
                numBytes2 += 2;
            }
            numBytes2++;
        }
        A01();
    }

    public final void A08(byte[] bArr, int i2, int i3) {
        this.A03 = bArr;
        this.A02 = i2;
        this.A01 = i3;
        this.A00 = 0;
        A01();
    }

    /* JADX WARN: Incorrect condition in loop: B:3:0x0009 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean A09() {
        /*
            r7 = this;
            int r6 = r7.A02
            int r5 = r7.A00
            r4 = 0
        L5:
            int r1 = r7.A02
            int r0 = r7.A01
            if (r1 >= r0) goto L14
            boolean r0 = r7.A0A()
            if (r0 != 0) goto L14
            int r4 = r4 + 1
            goto L5
        L14:
            int r3 = r7.A02
            int r0 = r7.A01
            r2 = 0
            r1 = 1
            if (r3 != r0) goto L2e
            r0 = 1
        L1d:
            r7.A02 = r6
            r7.A00 = r5
            if (r0 != 0) goto L2d
            int r0 = r4 * 2
            int r0 = r0 + r1
            boolean r0 = r7.A0B(r0)
            if (r0 == 0) goto L2d
            r2 = 1
        L2d:
            return r2
        L2e:
            r0 = 0
            goto L1d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.C0789Hi.A09():boolean");
    }

    public final boolean A0A() {
        boolean returnValue = (this.A03[this.A02] & (128 >> this.A00)) != 0;
        A06();
        return returnValue;
    }

    public final boolean A0B(int i2) {
        int numBytes = this.A02;
        int oldByteOffset = i2 / 8;
        int i3 = this.A02 + oldByteOffset;
        int newBitOffset = (this.A00 + i2) - (oldByteOffset * 8);
        if (newBitOffset > 7) {
            i3++;
            newBitOffset -= 8;
        }
        int newByteOffset = numBytes + 1;
        while (newByteOffset <= i3 && i3 < this.A01) {
            if (A02(newByteOffset)) {
                i3++;
                newByteOffset += 2;
            }
            newByteOffset++;
        }
        int oldByteOffset2 = this.A01;
        if (i3 >= oldByteOffset2) {
            return i3 == oldByteOffset2 && newBitOffset == 0;
        }
        return true;
    }
}
