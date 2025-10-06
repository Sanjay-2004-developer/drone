package com.applovin.exoplayer2.e.g;

import com.applovin.exoplayer2.l.ai;

/* loaded from: classes.dex */
final class d {

    public static final class a {
        public final int[] tR;
        public final long[] tS;
        public final long zE;
        public final int zH;
        public final long[] zI;
        public final int[] zJ;

        private a(long[] jArr, int[] iArr, int i2, long[] jArr2, int[] iArr2, long j2) {
            this.tS = jArr;
            this.tR = iArr;
            this.zH = i2;
            this.zI = jArr2;
            this.zJ = iArr2;
            this.zE = j2;
        }
    }

    public static a a(int i2, long[] jArr, int[] iArr, long j2) {
        int i3 = 8192 / i2;
        int i4 = 0;
        for (int i5 : iArr) {
            i4 += ai.N(i5, i3);
        }
        long[] jArr2 = new long[i4];
        int[] iArr2 = new int[i4];
        long[] jArr3 = new long[i4];
        int[] iArr3 = new int[i4];
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        for (int i9 = 0; i9 < iArr.length; i9++) {
            int i10 = iArr[i9];
            long j3 = jArr[i9];
            while (i10 > 0) {
                int min = Math.min(i3, i10);
                jArr2[i7] = j3;
                int i11 = i2 * min;
                iArr2[i7] = i11;
                i8 = Math.max(i8, i11);
                jArr3[i7] = i6 * j2;
                iArr3[i7] = 1;
                j3 += iArr2[i7];
                i6 += min;
                i10 -= min;
                i7++;
            }
        }
        return new a(jArr2, iArr2, i8, jArr3, iArr3, j2 * i6);
    }
}
