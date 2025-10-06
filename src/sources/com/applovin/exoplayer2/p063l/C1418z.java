package com.applovin.exoplayer2.p063l;

/* renamed from: com.applovin.exoplayer2.l.z */
/* loaded from: classes.dex */
public final class C1418z {

    /* renamed from: tf */
    private byte[] f5109tf;

    /* renamed from: uW */
    private int f5110uW;

    /* renamed from: uX */
    private int f5111uX;

    /* renamed from: uY */
    private int f5112uY;

    public C1418z(byte[] bArr, int i2, int i3) {
        m6122s(bArr, i2, i3);
    }

    /* renamed from: s */
    public void m6122s(byte[] bArr, int i2, int i3) {
        this.f5109tf = bArr;
        this.f5111uX = i2;
        this.f5110uW = i3;
        this.f5112uY = 0;
        m6112im();
    }

    /* renamed from: ph */
    public void m6121ph() {
        int i2 = this.f5112uY + 1;
        this.f5112uY = i2;
        if (i2 == 8) {
            this.f5112uY = 0;
            int i3 = this.f5111uX;
            this.f5111uX = i3 + (m6111fE(i3 + 1) ? 2 : 1);
        }
        m6112im();
    }

    /* renamed from: bR */
    public void m6115bR(int i2) {
        int i3 = this.f5111uX;
        int i4 = i2 / 8;
        int i5 = i3 + i4;
        this.f5111uX = i5;
        int i6 = this.f5112uY + (i2 - (i4 * 8));
        this.f5112uY = i6;
        if (i6 > 7) {
            this.f5111uX = i5 + 1;
            this.f5112uY = i6 - 8;
        }
        while (true) {
            i3++;
            if (i3 <= this.f5111uX) {
                if (m6111fE(i3)) {
                    this.f5111uX++;
                    i3 += 2;
                }
            } else {
                m6112im();
                return;
            }
        }
    }

    /* renamed from: fD */
    public boolean m6116fD(int i2) {
        int i3 = this.f5111uX;
        int i4 = i2 / 8;
        int i5 = i3 + i4;
        int i6 = (this.f5112uY + i2) - (i4 * 8);
        if (i6 > 7) {
            i5++;
            i6 -= 8;
        }
        while (true) {
            i3++;
            if (i3 > i5 || i5 >= this.f5110uW) {
                break;
            }
            if (m6111fE(i3)) {
                i5++;
                i3 += 2;
            }
        }
        int i7 = this.f5110uW;
        if (i5 >= i7) {
            return i5 == i7 && i6 == 0;
        }
        return true;
    }

    /* renamed from: ik */
    public boolean m6117ik() {
        boolean z = (this.f5109tf[this.f5111uX] & (128 >> this.f5112uY)) != 0;
        m6121ph();
        return z;
    }

    /* renamed from: bQ */
    public int m6114bQ(int i2) {
        int i3;
        this.f5112uY += i2;
        int i4 = 0;
        while (true) {
            i3 = this.f5112uY;
            if (i3 <= 8) {
                break;
            }
            int i5 = i3 - 8;
            this.f5112uY = i5;
            byte[] bArr = this.f5109tf;
            int i6 = this.f5111uX;
            i4 |= (bArr[i6] & 255) << i5;
            if (!m6111fE(i6 + 1)) {
                r3 = 1;
            }
            this.f5111uX = i6 + r3;
        }
        byte[] bArr2 = this.f5109tf;
        int i7 = this.f5111uX;
        int i8 = ((-1) >>> (32 - i2)) & (i4 | ((bArr2[i7] & 255) >> (8 - i3)));
        if (i3 == 8) {
            this.f5112uY = 0;
            this.f5111uX = i7 + (m6111fE(i7 + 1) ? 2 : 1);
        }
        m6112im();
        return i8;
    }

    /* renamed from: pL */
    public boolean m6118pL() {
        int i2 = this.f5111uX;
        int i3 = this.f5112uY;
        int i4 = 0;
        while (this.f5111uX < this.f5110uW && !m6117ik()) {
            i4++;
        }
        boolean z = this.f5111uX == this.f5110uW;
        this.f5111uX = i2;
        this.f5112uY = i3;
        return !z && m6116fD((i4 * 2) + 1);
    }

    /* renamed from: pM */
    public int m6119pM() {
        return m6113pO();
    }

    /* renamed from: pN */
    public int m6120pN() {
        int m6113pO = m6113pO();
        return (m6113pO % 2 == 0 ? -1 : 1) * ((m6113pO + 1) / 2);
    }

    /* renamed from: pO */
    private int m6113pO() {
        int i2 = 0;
        while (!m6117ik()) {
            i2++;
        }
        return ((1 << i2) - 1) + (i2 > 0 ? m6114bQ(i2) : 0);
    }

    /* renamed from: fE */
    private boolean m6111fE(int i2) {
        if (2 <= i2 && i2 < this.f5110uW) {
            byte[] bArr = this.f5109tf;
            if (bArr[i2] == 3 && bArr[i2 - 2] == 0 && bArr[i2 - 1] == 0) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: im */
    private void m6112im() {
        int i2;
        int i3 = this.f5111uX;
        C1383a.checkState(i3 >= 0 && (i3 < (i2 = this.f5110uW) || (i3 == i2 && this.f5112uY == 0)));
    }
}
