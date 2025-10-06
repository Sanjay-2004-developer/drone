package com.applovin.exoplayer2.l;

import androidx.core.view.MotionEventCompat;
import java.nio.charset.Charset;

/* loaded from: classes.dex */
public final class x {
    public byte[] tf;
    private int uW;
    private int uX;
    private int uY;

    public x() {
        this.tf = ai.ada;
    }

    public x(byte[] bArr) {
        this(bArr, bArr.length);
    }

    public x(byte[] bArr, int i2) {
        this.tf = bArr;
        this.uW = i2;
    }

    public void I(byte[] bArr) {
        l(bArr, bArr.length);
    }

    public void ar(y yVar) {
        l(yVar.hO(), yVar.pk());
        fx(yVar.il() * 8);
    }

    public void l(byte[] bArr, int i2) {
        this.tf = bArr;
        this.uX = 0;
        this.uY = 0;
        this.uW = i2;
    }

    public int pf() {
        return ((this.uW - this.uX) * 8) - this.uY;
    }

    public int il() {
        return (this.uX * 8) + this.uY;
    }

    public int pg() {
        a.checkState(this.uY == 0);
        return this.uX;
    }

    public void fx(int i2) {
        int i3 = i2 / 8;
        this.uX = i3;
        this.uY = i2 - (i3 * 8);
        im();
    }

    public void ph() {
        int i2 = this.uY + 1;
        this.uY = i2;
        if (i2 == 8) {
            this.uY = 0;
            this.uX++;
        }
        im();
    }

    public void bR(int i2) {
        int i3 = i2 / 8;
        int i4 = this.uX + i3;
        this.uX = i4;
        int i5 = this.uY + (i2 - (i3 * 8));
        this.uY = i5;
        if (i5 > 7) {
            this.uX = i4 + 1;
            this.uY = i5 - 8;
        }
        im();
    }

    public boolean ik() {
        boolean z = (this.tf[this.uX] & (128 >> this.uY)) != 0;
        ph();
        return z;
    }

    public int bQ(int i2) {
        int i3;
        if (i2 == 0) {
            return 0;
        }
        this.uY += i2;
        int i4 = 0;
        while (true) {
            i3 = this.uY;
            if (i3 <= 8) {
                break;
            }
            int i5 = i3 - 8;
            this.uY = i5;
            byte[] bArr = this.tf;
            int i6 = this.uX;
            this.uX = i6 + 1;
            i4 |= (bArr[i6] & 255) << i5;
        }
        byte[] bArr2 = this.tf;
        int i7 = this.uX;
        int i8 = ((-1) >>> (32 - i2)) & (i4 | ((bArr2[i7] & 255) >> (8 - i3)));
        if (i3 == 8) {
            this.uY = 0;
            this.uX = i7 + 1;
        }
        im();
        return i8;
    }

    public long fy(int i2) {
        if (i2 <= 32) {
            return ai.fH(bQ(i2));
        }
        return ai.O(bQ(i2 - 32), bQ(32));
    }

    public void q(byte[] bArr, int i2, int i3) {
        int i4 = (i3 >> 3) + i2;
        while (i2 < i4) {
            byte[] bArr2 = this.tf;
            int i5 = this.uX;
            int i6 = i5 + 1;
            this.uX = i6;
            byte b2 = bArr2[i5];
            int i7 = this.uY;
            byte b3 = (byte) (b2 << i7);
            bArr[i2] = b3;
            bArr[i2] = (byte) (((255 & bArr2[i6]) >> (8 - i7)) | b3);
            i2++;
        }
        int i8 = i3 & 7;
        if (i8 == 0) {
            return;
        }
        byte b4 = (byte) (bArr[i4] & (255 >> i8));
        bArr[i4] = b4;
        int i9 = this.uY;
        if (i9 + i8 > 8) {
            byte[] bArr3 = this.tf;
            int i10 = this.uX;
            this.uX = i10 + 1;
            bArr[i4] = (byte) (b4 | ((bArr3[i10] & 255) << i9));
            this.uY = i9 - 8;
        }
        int i11 = this.uY + i8;
        this.uY = i11;
        byte[] bArr4 = this.tf;
        int i12 = this.uX;
        bArr[i4] = (byte) (((byte) (((255 & bArr4[i12]) >> (8 - i11)) << (8 - i8))) | bArr[i4]);
        if (i11 == 8) {
            this.uY = 0;
            this.uX = i12 + 1;
        }
        im();
    }

    public void pi() {
        if (this.uY == 0) {
            return;
        }
        this.uY = 0;
        this.uX++;
        im();
    }

    public void r(byte[] bArr, int i2, int i3) {
        a.checkState(this.uY == 0);
        System.arraycopy(this.tf, this.uX, bArr, i2, i3);
        this.uX += i3;
        im();
    }

    public void fz(int i2) {
        a.checkState(this.uY == 0);
        this.uX += i2;
        im();
    }

    public String a(int i2, Charset charset) {
        byte[] bArr = new byte[i2];
        r(bArr, 0, i2);
        return new String(bArr, charset);
    }

    public void K(int i2, int i3) {
        if (i3 < 32) {
            i2 &= (1 << i3) - 1;
        }
        int min = Math.min(8 - this.uY, i3);
        int i4 = this.uY;
        int i5 = (8 - i4) - min;
        int i6 = (MotionEventCompat.ACTION_POINTER_INDEX_MASK >> i4) | ((1 << i5) - 1);
        byte[] bArr = this.tf;
        int i7 = this.uX;
        byte b2 = (byte) (i6 & bArr[i7]);
        bArr[i7] = b2;
        int i8 = i3 - min;
        bArr[i7] = (byte) (b2 | ((i2 >>> i8) << i5));
        int i9 = i7 + 1;
        while (i8 > 8) {
            this.tf[i9] = (byte) (i2 >>> (i8 - 8));
            i8 -= 8;
            i9++;
        }
        int i10 = 8 - i8;
        byte[] bArr2 = this.tf;
        byte b3 = (byte) (bArr2[i9] & ((1 << i10) - 1));
        bArr2[i9] = b3;
        bArr2[i9] = (byte) (((i2 & ((1 << i8) - 1)) << i10) | b3);
        bR(i3);
        im();
    }

    private void im() {
        int i2;
        int i3 = this.uX;
        a.checkState(i3 >= 0 && (i3 < (i2 = this.uW) || (i3 == i2 && this.uY == 0)));
    }
}
