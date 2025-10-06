package com.applovin.exoplayer2.p028e;

import com.applovin.exoplayer2.p063l.C1383a;

/* renamed from: com.applovin.exoplayer2.e.y */
/* loaded from: classes.dex */
public final class C1195y {

    /* renamed from: tf */
    private final byte[] f3744tf;

    /* renamed from: uW */
    private final int f3745uW;

    /* renamed from: uX */
    private int f3746uX;

    /* renamed from: uY */
    private int f3747uY;

    public C1195y(byte[] bArr) {
        this.f3744tf = bArr;
        this.f3745uW = bArr.length;
    }

    /* renamed from: ik */
    public boolean m4514ik() {
        boolean z = (((this.f3744tf[this.f3746uX] & 255) >> this.f3747uY) & 1) == 1;
        m4513bR(1);
        return z;
    }

    /* renamed from: bQ */
    public int m4512bQ(int i2) {
        int i3 = this.f3746uX;
        int min = Math.min(i2, 8 - this.f3747uY);
        int i4 = i3 + 1;
        int i5 = ((this.f3744tf[i3] & 255) >> this.f3747uY) & (255 >> (8 - min));
        while (min < i2) {
            i5 |= (this.f3744tf[i4] & 255) << min;
            min += 8;
            i4++;
        }
        int i6 = i5 & ((-1) >>> (32 - i2));
        m4513bR(i2);
        return i6;
    }

    /* renamed from: bR */
    public void m4513bR(int i2) {
        int i3 = i2 / 8;
        int i4 = this.f3746uX + i3;
        this.f3746uX = i4;
        int i5 = this.f3747uY + (i2 - (i3 * 8));
        this.f3747uY = i5;
        if (i5 > 7) {
            this.f3746uX = i4 + 1;
            this.f3747uY = i5 - 8;
        }
        m4511im();
    }

    /* renamed from: il */
    public int m4515il() {
        return (this.f3746uX * 8) + this.f3747uY;
    }

    /* renamed from: im */
    private void m4511im() {
        int i2;
        int i3 = this.f3746uX;
        C1383a.checkState(i3 >= 0 && (i3 < (i2 = this.f3745uW) || (i3 == i2 && this.f3747uY == 0)));
    }
}
