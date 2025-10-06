package com.applovin.exoplayer2.p063l;

import androidx.core.view.MotionEventCompat;
import java.nio.charset.Charset;

/* renamed from: com.applovin.exoplayer2.l.x */
/* loaded from: classes.dex */
public final class C1416x {

    /* renamed from: tf */
    public byte[] f5103tf;

    /* renamed from: uW */
    private int f5104uW;

    /* renamed from: uX */
    private int f5105uX;

    /* renamed from: uY */
    private int f5106uY;

    public C1416x() {
        this.f5103tf = C1392ai.ada;
    }

    public C1416x(byte[] bArr) {
        this(bArr, bArr.length);
    }

    public C1416x(byte[] bArr, int i2) {
        this.f5103tf = bArr;
        this.f5104uW = i2;
    }

    /* renamed from: I */
    public void m6050I(byte[] bArr) {
        m6061l(bArr, bArr.length);
    }

    /* renamed from: ar */
    public void m6053ar(C1417y c1417y) {
        m6061l(c1417y.m6079hO(), c1417y.m6094pk());
        m6056fx(c1417y.m6080il() * 8);
    }

    /* renamed from: l */
    public void m6061l(byte[] bArr, int i2) {
        this.f5103tf = bArr;
        this.f5105uX = 0;
        this.f5106uY = 0;
        this.f5104uW = i2;
    }

    /* renamed from: pf */
    public int m6062pf() {
        return ((this.f5104uW - this.f5105uX) * 8) - this.f5106uY;
    }

    /* renamed from: il */
    public int m6060il() {
        return (this.f5105uX * 8) + this.f5106uY;
    }

    /* renamed from: pg */
    public int m6063pg() {
        C1383a.checkState(this.f5106uY == 0);
        return this.f5105uX;
    }

    /* renamed from: fx */
    public void m6056fx(int i2) {
        int i3 = i2 / 8;
        this.f5105uX = i3;
        this.f5106uY = i2 - (i3 * 8);
        m6049im();
    }

    /* renamed from: ph */
    public void m6064ph() {
        int i2 = this.f5106uY + 1;
        this.f5106uY = i2;
        if (i2 == 8) {
            this.f5106uY = 0;
            this.f5105uX++;
        }
        m6049im();
    }

    /* renamed from: bR */
    public void m6055bR(int i2) {
        int i3 = i2 / 8;
        int i4 = this.f5105uX + i3;
        this.f5105uX = i4;
        int i5 = this.f5106uY + (i2 - (i3 * 8));
        this.f5106uY = i5;
        if (i5 > 7) {
            this.f5105uX = i4 + 1;
            this.f5106uY = i5 - 8;
        }
        m6049im();
    }

    /* renamed from: ik */
    public boolean m6059ik() {
        boolean z = (this.f5103tf[this.f5105uX] & (128 >> this.f5106uY)) != 0;
        m6064ph();
        return z;
    }

    /* renamed from: bQ */
    public int m6054bQ(int i2) {
        int i3;
        if (i2 == 0) {
            return 0;
        }
        this.f5106uY += i2;
        int i4 = 0;
        while (true) {
            i3 = this.f5106uY;
            if (i3 <= 8) {
                break;
            }
            int i5 = i3 - 8;
            this.f5106uY = i5;
            byte[] bArr = this.f5103tf;
            int i6 = this.f5105uX;
            this.f5105uX = i6 + 1;
            i4 |= (bArr[i6] & 255) << i5;
        }
        byte[] bArr2 = this.f5103tf;
        int i7 = this.f5105uX;
        int i8 = ((-1) >>> (32 - i2)) & (i4 | ((bArr2[i7] & 255) >> (8 - i3)));
        if (i3 == 8) {
            this.f5106uY = 0;
            this.f5105uX = i7 + 1;
        }
        m6049im();
        return i8;
    }

    /* renamed from: fy */
    public long m6057fy(int i2) {
        if (i2 <= 32) {
            return C1392ai.m5902fH(m6054bQ(i2));
        }
        return C1392ai.m5846O(m6054bQ(i2 - 32), m6054bQ(32));
    }

    /* renamed from: q */
    public void m6066q(byte[] bArr, int i2, int i3) {
        int i4 = (i3 >> 3) + i2;
        while (i2 < i4) {
            byte[] bArr2 = this.f5103tf;
            int i5 = this.f5105uX;
            int i6 = i5 + 1;
            this.f5105uX = i6;
            byte b2 = bArr2[i5];
            int i7 = this.f5106uY;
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
        int i9 = this.f5106uY;
        if (i9 + i8 > 8) {
            byte[] bArr3 = this.f5103tf;
            int i10 = this.f5105uX;
            this.f5105uX = i10 + 1;
            bArr[i4] = (byte) (b4 | ((bArr3[i10] & 255) << i9));
            this.f5106uY = i9 - 8;
        }
        int i11 = this.f5106uY + i8;
        this.f5106uY = i11;
        byte[] bArr4 = this.f5103tf;
        int i12 = this.f5105uX;
        bArr[i4] = (byte) (((byte) (((255 & bArr4[i12]) >> (8 - i11)) << (8 - i8))) | bArr[i4]);
        if (i11 == 8) {
            this.f5106uY = 0;
            this.f5105uX = i12 + 1;
        }
        m6049im();
    }

    /* renamed from: pi */
    public void m6065pi() {
        if (this.f5106uY == 0) {
            return;
        }
        this.f5106uY = 0;
        this.f5105uX++;
        m6049im();
    }

    /* renamed from: r */
    public void m6067r(byte[] bArr, int i2, int i3) {
        C1383a.checkState(this.f5106uY == 0);
        System.arraycopy(this.f5103tf, this.f5105uX, bArr, i2, i3);
        this.f5105uX += i3;
        m6049im();
    }

    /* renamed from: fz */
    public void m6058fz(int i2) {
        C1383a.checkState(this.f5106uY == 0);
        this.f5105uX += i2;
        m6049im();
    }

    /* renamed from: a */
    public String m6052a(int i2, Charset charset) {
        byte[] bArr = new byte[i2];
        m6067r(bArr, 0, i2);
        return new String(bArr, charset);
    }

    /* renamed from: K */
    public void m6051K(int i2, int i3) {
        if (i3 < 32) {
            i2 &= (1 << i3) - 1;
        }
        int min = Math.min(8 - this.f5106uY, i3);
        int i4 = this.f5106uY;
        int i5 = (8 - i4) - min;
        int i6 = (MotionEventCompat.ACTION_POINTER_INDEX_MASK >> i4) | ((1 << i5) - 1);
        byte[] bArr = this.f5103tf;
        int i7 = this.f5105uX;
        byte b2 = (byte) (i6 & bArr[i7]);
        bArr[i7] = b2;
        int i8 = i3 - min;
        bArr[i7] = (byte) (b2 | ((i2 >>> i8) << i5));
        int i9 = i7 + 1;
        while (i8 > 8) {
            this.f5103tf[i9] = (byte) (i2 >>> (i8 - 8));
            i8 -= 8;
            i9++;
        }
        int i10 = 8 - i8;
        byte[] bArr2 = this.f5103tf;
        byte b3 = (byte) (bArr2[i9] & ((1 << i10) - 1));
        bArr2[i9] = b3;
        bArr2[i9] = (byte) (((i2 & ((1 << i8) - 1)) << i10) | b3);
        m6055bR(i3);
        m6049im();
    }

    /* renamed from: im */
    private void m6049im() {
        int i2;
        int i3 = this.f5105uX;
        C1383a.checkState(i3 >= 0 && (i3 < (i2 = this.f5104uW) || (i3 == i2 && this.f5106uY == 0)));
    }
}
