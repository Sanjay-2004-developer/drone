package com.applovin.exoplayer2.e.g;

import com.applovin.exoplayer2.v;

/* loaded from: classes.dex */
public final class k {
    public final long AP;
    public final long AQ;
    public final int AR;
    public final long[] AS;
    public final long[] AT;
    private final l[] AU;
    public final int bs;
    public final v dU;
    public final long fH;
    public final int wo;
    public final int zD;

    public k(int i2, int i3, long j2, long j3, long j4, v vVar, int i4, l[] lVarArr, int i5, long[] jArr, long[] jArr2) {
        this.zD = i2;
        this.bs = i3;
        this.AP = j2;
        this.AQ = j3;
        this.fH = j4;
        this.dU = vVar;
        this.AR = i4;
        this.AU = lVarArr;
        this.wo = i5;
        this.AS = jArr;
        this.AT = jArr2;
    }

    public l cp(int i2) {
        l[] lVarArr = this.AU;
        if (lVarArr == null) {
            return null;
        }
        return lVarArr[i2];
    }
}
