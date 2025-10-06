package com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4;

import com.mbridge.msdk.playercommon.exoplayer2.util.Util;

/* loaded from: classes3.dex */
final class FixedSampleSizeRechunker {
    private static final int MAX_SAMPLE_SIZE = 8192;

    public static final class Results {
        public final long duration;
        public final int[] flags;
        public final int maximumSize;
        public final long[] offsets;
        public final int[] sizes;
        public final long[] timestamps;

        private Results(long[] jArr, int[] iArr, int i2, long[] jArr2, int[] iArr2, long j2) {
            this.offsets = jArr;
            this.sizes = iArr;
            this.maximumSize = i2;
            this.timestamps = jArr2;
            this.flags = iArr2;
            this.duration = j2;
        }
    }

    public static Results rechunk(int i2, long[] jArr, int[] iArr, long j2) {
        int i3 = 8192 / i2;
        int i4 = 0;
        for (int i5 : iArr) {
            i4 += Util.ceilDivide(i5, i3);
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
        return new Results(jArr2, iArr2, i8, jArr3, iArr3, j2 * i6);
    }

    private FixedSampleSizeRechunker() {
    }
}
