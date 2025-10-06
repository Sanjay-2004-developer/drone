package com.applovin.exoplayer2.b;

import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;

/* loaded from: classes.dex */
public final class r {
    private static final String[] mA = {MimeTypes.AUDIO_MPEG_L1, MimeTypes.AUDIO_MPEG_L2, MimeTypes.AUDIO_MPEG};
    private static final int[] mB = {44100, 48000, 32000};
    private static final int[] mC = {32000, 64000, 96000, 128000, 160000, 192000, 224000, 256000, 288000, 320000, 352000, 384000, 416000, 448000};
    private static final int[] mD = {32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000, 176000, 192000, 224000, 256000};
    private static final int[] mE = {32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000, 384000};
    private static final int[] mF = {32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000};
    private static final int[] mG = {8000, 16000, 24000, 32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000};

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean aI(int i2) {
        return (i2 & (-2097152)) == -2097152;
    }

    public static final class a {
        public int dM;
        public int dv;
        public String eg;
        public int jz;
        public int mH;
        public int mI;
        public int mJ;

        public boolean aK(int i2) {
            int i3;
            int i4;
            int i5;
            int i6;
            if (!r.aI(i2) || (i3 = (i2 >>> 19) & 3) == 1 || (i4 = (i2 >>> 17) & 3) == 0 || (i5 = (i2 >>> 12) & 15) == 0 || i5 == 15 || (i6 = (i2 >>> 10) & 3) == 3) {
                return false;
            }
            this.mH = i3;
            this.eg = r.mA[3 - i4];
            int i7 = r.mB[i6];
            this.dM = i7;
            if (i3 == 2) {
                this.dM = i7 / 2;
            } else if (i3 == 0) {
                this.dM = i7 / 4;
            }
            int i8 = (i2 >>> 9) & 1;
            this.mJ = r.l(i3, i4);
            if (i4 == 3) {
                int i9 = i3 == 3 ? r.mC[i5 - 1] : r.mD[i5 - 1];
                this.dv = i9;
                this.jz = (((i9 * 12) / this.dM) + i8) * 4;
            } else {
                if (i3 == 3) {
                    int i10 = i4 == 2 ? r.mE[i5 - 1] : r.mF[i5 - 1];
                    this.dv = i10;
                    this.jz = ((i10 * 144) / this.dM) + i8;
                } else {
                    int i11 = r.mG[i5 - 1];
                    this.dv = i11;
                    this.jz = (((i4 == 1 ? 72 : 144) * i11) / this.dM) + i8;
                }
            }
            this.mI = ((i2 >> 6) & 3) == 3 ? 1 : 2;
            return true;
        }
    }

    public static int aG(int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        if (!aI(i2) || (i3 = (i2 >>> 19) & 3) == 1 || (i4 = (i2 >>> 17) & 3) == 0 || (i5 = (i2 >>> 12) & 15) == 0 || i5 == 15 || (i6 = (i2 >>> 10) & 3) == 3) {
            return -1;
        }
        int i8 = mB[i6];
        if (i3 == 2) {
            i8 /= 2;
        } else if (i3 == 0) {
            i8 /= 4;
        }
        int i9 = (i2 >>> 9) & 1;
        if (i4 == 3) {
            return ((((i3 == 3 ? mC[i5 - 1] : mD[i5 - 1]) * 12) / i8) + i9) * 4;
        }
        if (i3 == 3) {
            i7 = i4 == 2 ? mE[i5 - 1] : mF[i5 - 1];
        } else {
            i7 = mG[i5 - 1];
        }
        if (i3 == 3) {
            return ((i7 * 144) / i8) + i9;
        }
        return (((i4 == 1 ? 72 : 144) * i7) / i8) + i9;
    }

    public static int aH(int i2) {
        int i3;
        int i4;
        if (!aI(i2) || (i3 = (i2 >>> 19) & 3) == 1 || (i4 = (i2 >>> 17) & 3) == 0) {
            return -1;
        }
        int i5 = (i2 >>> 12) & 15;
        int i6 = (i2 >>> 10) & 3;
        if (i5 == 0 || i5 == 15 || i6 == 3) {
            return -1;
        }
        return l(i3, i4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int l(int i2, int i3) {
        if (i3 == 1) {
            return i2 == 3 ? 1152 : 576;
        }
        if (i3 == 2) {
            return 1152;
        }
        if (i3 == 3) {
            return 384;
        }
        throw new IllegalArgumentException();
    }
}
