package com.applovin.exoplayer2.p028e.p035g;

import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1392ai;

/* renamed from: com.applovin.exoplayer2.e.g.n */
/* loaded from: classes.dex */
final class C1132n {

    /* renamed from: AG */
    public final C1129k f3225AG;

    /* renamed from: Bq */
    public final long[] f3226Bq;

    /* renamed from: fH */
    public final long f3227fH;

    /* renamed from: jA */
    public final int f3228jA;

    /* renamed from: tR */
    public final int[] f3229tR;

    /* renamed from: tS */
    public final long[] f3230tS;

    /* renamed from: zH */
    public final int f3231zH;

    /* renamed from: zJ */
    public final int[] f3232zJ;

    public C1132n(C1129k c1129k, long[] jArr, int[] iArr, int i2, long[] jArr2, int[] iArr2, long j2) {
        C1383a.checkArgument(iArr.length == jArr2.length);
        C1383a.checkArgument(jArr.length == jArr2.length);
        C1383a.checkArgument(iArr2.length == jArr2.length);
        this.f3225AG = c1129k;
        this.f3230tS = jArr;
        this.f3229tR = iArr;
        this.f3231zH = i2;
        this.f3226Bq = jArr2;
        this.f3232zJ = iArr2;
        this.f3227fH = j2;
        this.f3228jA = jArr.length;
        if (iArr2.length > 0) {
            int length = iArr2.length - 1;
            iArr2[length] = iArr2[length] | 536870912;
        }
    }

    /* renamed from: aA */
    public int m4219aA(long j2) {
        for (int m5853a = C1392ai.m5853a(this.f3226Bq, j2, true, false); m5853a >= 0; m5853a--) {
            if ((this.f3232zJ[m5853a] & 1) != 0) {
                return m5853a;
            }
        }
        return -1;
    }

    /* renamed from: aB */
    public int m4220aB(long j2) {
        for (int m5877b = C1392ai.m5877b(this.f3226Bq, j2, true, false); m5877b < this.f3226Bq.length; m5877b++) {
            if ((this.f3232zJ[m5877b] & 1) != 0) {
                return m5877b;
            }
        }
        return -1;
    }
}
