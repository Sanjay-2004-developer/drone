package com.applovin.exoplayer2.p063l;

import java.util.Arrays;

/* renamed from: com.applovin.exoplayer2.l.af */
/* loaded from: classes.dex */
public final class C1389af<V> {
    private int acR;

    /* renamed from: oW */
    private int f5083oW;

    /* renamed from: pJ */
    private V[] f5084pJ;

    /* renamed from: zI */
    private long[] f5085zI;

    public C1389af() {
        this(10);
    }

    public C1389af(int i2) {
        this.f5085zI = new long[i2];
        this.f5084pJ = (V[]) newArray(i2);
    }

    /* renamed from: a */
    public synchronized void m5828a(long j2, V v) {
        m5824bq(j2);
        m5827pR();
        m5823b(j2, v);
    }

    public synchronized void clear() {
        this.acR = 0;
        this.f5083oW = 0;
        Arrays.fill(this.f5084pJ, (Object) null);
    }

    public synchronized int size() {
        return this.f5083oW;
    }

    public synchronized V pollFirst() {
        return this.f5083oW == 0 ? null : m5826pQ();
    }

    /* renamed from: bp */
    public synchronized V m5829bp(long j2) {
        return m5825g(j2, true);
    }

    /* renamed from: g */
    private V m5825g(long j2, boolean z) {
        V v = null;
        long j3 = Long.MAX_VALUE;
        while (this.f5083oW > 0) {
            long j4 = j2 - this.f5085zI[this.acR];
            if (j4 < 0 && (z || (-j4) >= j3)) {
                break;
            }
            v = m5826pQ();
            j3 = j4;
        }
        return v;
    }

    /* renamed from: pQ */
    private V m5826pQ() {
        C1383a.checkState(this.f5083oW > 0);
        V[] vArr = this.f5084pJ;
        int i2 = this.acR;
        V v = vArr[i2];
        vArr[i2] = null;
        this.acR = (i2 + 1) % vArr.length;
        this.f5083oW--;
        return v;
    }

    /* renamed from: bq */
    private void m5824bq(long j2) {
        if (this.f5083oW > 0) {
            if (j2 <= this.f5085zI[((this.acR + r0) - 1) % this.f5084pJ.length]) {
                clear();
            }
        }
    }

    /* renamed from: pR */
    private void m5827pR() {
        int length = this.f5084pJ.length;
        if (this.f5083oW < length) {
            return;
        }
        int i2 = length * 2;
        long[] jArr = new long[i2];
        V[] vArr = (V[]) newArray(i2);
        int i3 = this.acR;
        int i4 = length - i3;
        System.arraycopy(this.f5085zI, i3, jArr, 0, i4);
        System.arraycopy(this.f5084pJ, this.acR, vArr, 0, i4);
        int i5 = this.acR;
        if (i5 > 0) {
            System.arraycopy(this.f5085zI, 0, jArr, i4, i5);
            System.arraycopy(this.f5084pJ, 0, vArr, i4, this.acR);
        }
        this.f5085zI = jArr;
        this.f5084pJ = vArr;
        this.acR = 0;
    }

    /* renamed from: b */
    private void m5823b(long j2, V v) {
        int i2 = this.acR;
        int i3 = this.f5083oW;
        V[] vArr = this.f5084pJ;
        int length = (i2 + i3) % vArr.length;
        this.f5085zI[length] = j2;
        vArr[length] = v;
        this.f5083oW = i3 + 1;
    }

    private static <V> V[] newArray(int i2) {
        return (V[]) new Object[i2];
    }
}
