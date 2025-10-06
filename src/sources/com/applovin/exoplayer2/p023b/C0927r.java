package com.applovin.exoplayer2.p023b;

import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;

/* renamed from: com.applovin.exoplayer2.b.r */
/* loaded from: classes.dex */
public final class C0927r {

    /* renamed from: mA */
    private static final String[] f2152mA = {MimeTypes.AUDIO_MPEG_L1, MimeTypes.AUDIO_MPEG_L2, MimeTypes.AUDIO_MPEG};

    /* renamed from: mB */
    private static final int[] f2153mB = {44100, 48000, 32000};

    /* renamed from: mC */
    private static final int[] f2154mC = {32000, 64000, 96000, 128000, 160000, 192000, 224000, 256000, 288000, 320000, 352000, 384000, 416000, 448000};

    /* renamed from: mD */
    private static final int[] f2155mD = {32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000, 176000, 192000, 224000, 256000};

    /* renamed from: mE */
    private static final int[] f2156mE = {32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000, 384000};

    /* renamed from: mF */
    private static final int[] f2157mF = {32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000};

    /* renamed from: mG */
    private static final int[] f2158mG = {8000, 16000, 24000, 32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000};

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: aI */
    public static boolean m3139aI(int i2) {
        return (i2 & (-2097152)) == -2097152;
    }

    /* renamed from: com.applovin.exoplayer2.b.r$a */
    public static final class a {

        /* renamed from: dM */
        public int f2159dM;

        /* renamed from: dv */
        public int f2160dv;

        /* renamed from: eg */
        public String f2161eg;

        /* renamed from: jz */
        public int f2162jz;

        /* renamed from: mH */
        public int f2163mH;

        /* renamed from: mI */
        public int f2164mI;

        /* renamed from: mJ */
        public int f2165mJ;

        /* renamed from: aK */
        public boolean m3150aK(int i2) {
            int i3;
            int i4;
            int i5;
            int i6;
            if (!C0927r.m3139aI(i2) || (i3 = (i2 >>> 19) & 3) == 1 || (i4 = (i2 >>> 17) & 3) == 0 || (i5 = (i2 >>> 12) & 15) == 0 || i5 == 15 || (i6 = (i2 >>> 10) & 3) == 3) {
                return false;
            }
            this.f2163mH = i3;
            this.f2161eg = C0927r.f2152mA[3 - i4];
            int i7 = C0927r.f2153mB[i6];
            this.f2159dM = i7;
            if (i3 == 2) {
                this.f2159dM = i7 / 2;
            } else if (i3 == 0) {
                this.f2159dM = i7 / 4;
            }
            int i8 = (i2 >>> 9) & 1;
            this.f2165mJ = C0927r.m3148l(i3, i4);
            if (i4 == 3) {
                int i9 = i3 == 3 ? C0927r.f2154mC[i5 - 1] : C0927r.f2155mD[i5 - 1];
                this.f2160dv = i9;
                this.f2162jz = (((i9 * 12) / this.f2159dM) + i8) * 4;
            } else {
                if (i3 == 3) {
                    int i10 = i4 == 2 ? C0927r.f2156mE[i5 - 1] : C0927r.f2157mF[i5 - 1];
                    this.f2160dv = i10;
                    this.f2162jz = ((i10 * 144) / this.f2159dM) + i8;
                } else {
                    int i11 = C0927r.f2158mG[i5 - 1];
                    this.f2160dv = i11;
                    this.f2162jz = (((i4 == 1 ? 72 : 144) * i11) / this.f2159dM) + i8;
                }
            }
            this.f2164mI = ((i2 >> 6) & 3) == 3 ? 1 : 2;
            return true;
        }
    }

    /* renamed from: aG */
    public static int m3137aG(int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        if (!m3139aI(i2) || (i3 = (i2 >>> 19) & 3) == 1 || (i4 = (i2 >>> 17) & 3) == 0 || (i5 = (i2 >>> 12) & 15) == 0 || i5 == 15 || (i6 = (i2 >>> 10) & 3) == 3) {
            return -1;
        }
        int i8 = f2153mB[i6];
        if (i3 == 2) {
            i8 /= 2;
        } else if (i3 == 0) {
            i8 /= 4;
        }
        int i9 = (i2 >>> 9) & 1;
        if (i4 == 3) {
            return ((((i3 == 3 ? f2154mC[i5 - 1] : f2155mD[i5 - 1]) * 12) / i8) + i9) * 4;
        }
        if (i3 == 3) {
            i7 = i4 == 2 ? f2156mE[i5 - 1] : f2157mF[i5 - 1];
        } else {
            i7 = f2158mG[i5 - 1];
        }
        if (i3 == 3) {
            return ((i7 * 144) / i8) + i9;
        }
        return (((i4 == 1 ? 72 : 144) * i7) / i8) + i9;
    }

    /* renamed from: aH */
    public static int m3138aH(int i2) {
        int i3;
        int i4;
        if (!m3139aI(i2) || (i3 = (i2 >>> 19) & 3) == 1 || (i4 = (i2 >>> 17) & 3) == 0) {
            return -1;
        }
        int i5 = (i2 >>> 12) & 15;
        int i6 = (i2 >>> 10) & 3;
        if (i5 == 0 || i5 == 15 || i6 == 3) {
            return -1;
        }
        return m3148l(i3, i4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l */
    public static int m3148l(int i2, int i3) {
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
