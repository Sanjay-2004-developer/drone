package com.applovin.exoplayer2.p063l;

import java.util.Arrays;

/* renamed from: com.applovin.exoplayer2.l.r */
/* loaded from: classes.dex */
public final class C1410r {
    private long[] ack;

    /* renamed from: oW */
    private int f5097oW;

    public C1410r() {
        this(32);
    }

    public C1410r(int i2) {
        this.ack = new long[i2];
    }

    /* renamed from: bo */
    public void m6005bo(long j2) {
        int i2 = this.f5097oW;
        long[] jArr = this.ack;
        if (i2 == jArr.length) {
            this.ack = Arrays.copyOf(jArr, i2 * 2);
        }
        long[] jArr2 = this.ack;
        int i3 = this.f5097oW;
        this.f5097oW = i3 + 1;
        jArr2[i3] = j2;
    }

    /* renamed from: fu */
    public long m6006fu(int i2) {
        if (i2 < 0 || i2 >= this.f5097oW) {
            throw new IndexOutOfBoundsException("Invalid index " + i2 + ", size is " + this.f5097oW);
        }
        return this.ack[i2];
    }

    public int size() {
        return this.f5097oW;
    }

    /* renamed from: pa */
    public long[] m6007pa() {
        return Arrays.copyOf(this.ack, this.f5097oW);
    }
}
