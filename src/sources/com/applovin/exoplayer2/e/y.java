package com.applovin.exoplayer2.e;

/* loaded from: classes.dex */
public final class y {
    private final byte[] tf;
    private final int uW;
    private int uX;
    private int uY;

    public y(byte[] bArr) {
        this.tf = bArr;
        this.uW = bArr.length;
    }

    public boolean ik() {
        boolean z = (((this.tf[this.uX] & 255) >> this.uY) & 1) == 1;
        bR(1);
        return z;
    }

    public int bQ(int i2) {
        int i3 = this.uX;
        int min = Math.min(i2, 8 - this.uY);
        int i4 = i3 + 1;
        int i5 = ((this.tf[i3] & 255) >> this.uY) & (255 >> (8 - min));
        while (min < i2) {
            i5 |= (this.tf[i4] & 255) << min;
            min += 8;
            i4++;
        }
        int i6 = i5 & ((-1) >>> (32 - i2));
        bR(i2);
        return i6;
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

    public int il() {
        return (this.uX * 8) + this.uY;
    }

    private void im() {
        int i2;
        int i3 = this.uX;
        com.applovin.exoplayer2.l.a.checkState(i3 >= 0 && (i3 < (i2 = this.uW) || (i3 == i2 && this.uY == 0)));
    }
}
