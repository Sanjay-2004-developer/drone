package org.objectweb.asm;

/* loaded from: classes4.dex */
public class ByteVector {
    byte[] data;
    int length;

    public ByteVector() {
        this.data = new byte[64];
    }

    public ByteVector(int i2) {
        this.data = new byte[i2];
    }

    ByteVector(byte[] bArr) {
        this.data = bArr;
        this.length = bArr.length;
    }

    public ByteVector putByte(int i2) {
        int i3 = this.length;
        int i4 = i3 + 1;
        if (i4 > this.data.length) {
            enlarge(1);
        }
        this.data[i3] = (byte) i2;
        this.length = i4;
        return this;
    }

    final ByteVector put11(int i2, int i3) {
        int i4 = this.length;
        if (i4 + 2 > this.data.length) {
            enlarge(2);
        }
        byte[] bArr = this.data;
        int i5 = i4 + 1;
        bArr[i4] = (byte) i2;
        bArr[i5] = (byte) i3;
        this.length = i5 + 1;
        return this;
    }

    public ByteVector putShort(int i2) {
        int i3 = this.length;
        if (i3 + 2 > this.data.length) {
            enlarge(2);
        }
        byte[] bArr = this.data;
        int i4 = i3 + 1;
        bArr[i3] = (byte) (i2 >>> 8);
        bArr[i4] = (byte) i2;
        this.length = i4 + 1;
        return this;
    }

    final ByteVector put12(int i2, int i3) {
        int i4 = this.length;
        if (i4 + 3 > this.data.length) {
            enlarge(3);
        }
        byte[] bArr = this.data;
        int i5 = i4 + 1;
        bArr[i4] = (byte) i2;
        int i6 = i5 + 1;
        bArr[i5] = (byte) (i3 >>> 8);
        bArr[i6] = (byte) i3;
        this.length = i6 + 1;
        return this;
    }

    final ByteVector put112(int i2, int i3, int i4) {
        int i5 = this.length;
        if (i5 + 4 > this.data.length) {
            enlarge(4);
        }
        byte[] bArr = this.data;
        int i6 = i5 + 1;
        bArr[i5] = (byte) i2;
        int i7 = i6 + 1;
        bArr[i6] = (byte) i3;
        int i8 = i7 + 1;
        bArr[i7] = (byte) (i4 >>> 8);
        bArr[i8] = (byte) i4;
        this.length = i8 + 1;
        return this;
    }

    public ByteVector putInt(int i2) {
        int i3 = this.length;
        if (i3 + 4 > this.data.length) {
            enlarge(4);
        }
        byte[] bArr = this.data;
        int i4 = i3 + 1;
        bArr[i3] = (byte) (i2 >>> 24);
        int i5 = i4 + 1;
        bArr[i4] = (byte) (i2 >>> 16);
        int i6 = i5 + 1;
        bArr[i5] = (byte) (i2 >>> 8);
        bArr[i6] = (byte) i2;
        this.length = i6 + 1;
        return this;
    }

    final ByteVector put122(int i2, int i3, int i4) {
        int i5 = this.length;
        if (i5 + 5 > this.data.length) {
            enlarge(5);
        }
        byte[] bArr = this.data;
        int i6 = i5 + 1;
        bArr[i5] = (byte) i2;
        int i7 = i6 + 1;
        bArr[i6] = (byte) (i3 >>> 8);
        int i8 = i7 + 1;
        bArr[i7] = (byte) i3;
        int i9 = i8 + 1;
        bArr[i8] = (byte) (i4 >>> 8);
        bArr[i9] = (byte) i4;
        this.length = i9 + 1;
        return this;
    }

    public ByteVector putLong(long j2) {
        int i2 = this.length;
        if (i2 + 8 > this.data.length) {
            enlarge(8);
        }
        byte[] bArr = this.data;
        int i3 = (int) (j2 >>> 32);
        int i4 = i2 + 1;
        bArr[i2] = (byte) (i3 >>> 24);
        int i5 = i4 + 1;
        bArr[i4] = (byte) (i3 >>> 16);
        int i6 = i5 + 1;
        bArr[i5] = (byte) (i3 >>> 8);
        int i7 = i6 + 1;
        bArr[i6] = (byte) i3;
        int i8 = (int) j2;
        int i9 = i7 + 1;
        bArr[i7] = (byte) (i8 >>> 24);
        int i10 = i9 + 1;
        bArr[i9] = (byte) (i8 >>> 16);
        int i11 = i10 + 1;
        bArr[i10] = (byte) (i8 >>> 8);
        bArr[i11] = (byte) i8;
        this.length = i11 + 1;
        return this;
    }

    public ByteVector putUTF8(String str) {
        int length = str.length();
        if (length > 65535) {
            throw new IllegalArgumentException("UTF8 string too large");
        }
        int i2 = this.length;
        if (i2 + 2 + length > this.data.length) {
            enlarge(length + 2);
        }
        byte[] bArr = this.data;
        int i3 = i2 + 1;
        bArr[i2] = (byte) (length >>> 8);
        int i4 = i3 + 1;
        bArr[i3] = (byte) length;
        int i5 = 0;
        while (i5 < length) {
            char charAt = str.charAt(i5);
            if (charAt >= 1 && charAt <= 127) {
                bArr[i4] = (byte) charAt;
                i5++;
                i4++;
            } else {
                this.length = i4;
                return encodeUtf8(str, i5, 65535);
            }
        }
        this.length = i4;
        return this;
    }

    final ByteVector encodeUtf8(String str, int i2, int i3) {
        int i4;
        int length = str.length();
        int i5 = i2;
        int i6 = i5;
        while (i5 < length) {
            char charAt = str.charAt(i5);
            i6 = (charAt < 1 || charAt > 127) ? charAt <= 2047 ? i6 + 2 : i6 + 3 : i6 + 1;
            i5++;
        }
        if (i6 > i3) {
            throw new IllegalArgumentException("UTF8 string too large");
        }
        int i7 = this.length;
        int i8 = (i7 - i2) - 2;
        if (i8 >= 0) {
            byte[] bArr = this.data;
            bArr[i8] = (byte) (i6 >>> 8);
            bArr[i8 + 1] = (byte) i6;
        }
        if ((i7 + i6) - i2 > this.data.length) {
            enlarge(i6 - i2);
        }
        int i9 = this.length;
        while (i2 < length) {
            char charAt2 = str.charAt(i2);
            if (charAt2 >= 1 && charAt2 <= 127) {
                i4 = i9 + 1;
                this.data[i9] = (byte) charAt2;
            } else if (charAt2 <= 2047) {
                byte[] bArr2 = this.data;
                int i10 = i9 + 1;
                bArr2[i9] = (byte) (((charAt2 >> 6) & 31) | 192);
                i9 = i10 + 1;
                bArr2[i10] = (byte) ((charAt2 & '?') | 128);
                i2++;
            } else {
                byte[] bArr3 = this.data;
                int i11 = i9 + 1;
                bArr3[i9] = (byte) (((charAt2 >> '\f') & 15) | 224);
                int i12 = i11 + 1;
                bArr3[i11] = (byte) (((charAt2 >> 6) & 63) | 128);
                i4 = i12 + 1;
                bArr3[i12] = (byte) ((charAt2 & '?') | 128);
            }
            i9 = i4;
            i2++;
        }
        this.length = i9;
        return this;
    }

    public ByteVector putByteArray(byte[] bArr, int i2, int i3) {
        if (this.length + i3 > this.data.length) {
            enlarge(i3);
        }
        if (bArr != null) {
            System.arraycopy(bArr, i2, this.data, this.length, i3);
        }
        this.length += i3;
        return this;
    }

    private void enlarge(int i2) {
        byte[] bArr = this.data;
        int length = bArr.length * 2;
        int i3 = this.length;
        int i4 = i2 + i3;
        if (length <= i4) {
            length = i4;
        }
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 0, bArr2, 0, i3);
        this.data = bArr2;
    }
}
