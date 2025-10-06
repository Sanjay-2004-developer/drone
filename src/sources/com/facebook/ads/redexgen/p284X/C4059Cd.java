package com.facebook.ads.redexgen.p284X;

import android.util.Log;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.cooingdv.rcufo.libs.verticalseekbar.VerticalSeekBar;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p382ts.PsExtractor;
import java.util.Arrays;
import okio.Utf8;
import org.objectweb.asm.Opcodes;

/* renamed from: com.facebook.ads.redexgen.X.Cd */
/* loaded from: assets/audience_network.dex */
public final class C4059Cd {
    public static byte[] A00;
    public static String[] A01 = {"7VlHbmI4sHauhoCWaFlUZM9mZRV70mzp", "LqGkn09UNvdqUAgssIpSCyoRJ1iI6QKK", "ZmFU8Mfu7g0bs6JKYNiQ5l9NQyV6", "IM1BduvbFOrOx4pkelis2wS2axXVXfJJ", "7P5Q", "68Q2Pgf", "FTYWHoYlDOl1N68V4e618z2hAoSaWMYg", "QxGNaBvq4MkZwy6AnQRq9NbnhINTK41p"};

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static C4058Cc A04(C4361Hh c4361Hh) throws C38869d {
        A0A(1, c4361Hh, false);
        long A0K = c4361Hh.A0K();
        int A0E = c4361Hh.A0E();
        long A0K2 = c4361Hh.A0K();
        int A0A = c4361Hh.A0A();
        int A0A2 = c4361Hh.A0A();
        int A0A3 = c4361Hh.A0A();
        int A0E2 = c4361Hh.A0E();
        return new C4058Cc(A0K, A0E, A0K2, A0A, A0A2, A0A3, (int) Math.pow(2.0d, A0E2 & 15), (int) Math.pow(2.0d, (A0E2 & PsExtractor.VIDEO_STREAM_MASK) >> 4), (c4361Hh.A0E() & 1) > 0, Arrays.copyOf(c4361Hh.A00, c4361Hh.A07()));
    }

    public static String A05(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A00, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] ^ i4) ^ 2);
        }
        return new String(copyOfRange);
    }

    public static void A06() {
        A00 = new byte[]{116, 77, 80, 64, 75, 81, 119, 86, 75, 78, 28, 1, 9, 28, 26, 13, 28, 29, 89, 26, 17, 24, 11, 24, 26, 13, 28, 11, 10, 89, 94, 15, 22, 11, 27, 16, 10, 94, 87, 74, 66, 87, 81, 70, 87, 86, 18, 81, 93, 86, 87, 18, 80, 93, 93, 89, 18, 70, 93, 18, 65, 70, 83, 64, 70, 18, 69, 91, 70, 90, 18, 105, 2, 74, 7, 4, 30, 18, 2, 74, 6, 1, 30, 18, 2, 74, 6, 0, 111, 18, 83, 70, 18, 78, 83, 91, 78, 72, 95, 78, 79, 11, 67, 78, 74, 79, 78, 89, 11, 95, 82, 91, 78, 11, 70, 76, 79, 79, 82, 0, 84, 89, 80, 69, 0, 71, 82, 69, 65, 84, 69, 82, 0, 84, 72, 65, 78, 0, 17, 0, 78, 79, 84, 0, 68, 69, 67, 79, 68, 65, 66, 76, 69, 26, 0, 49, 37, 54, 58, 62, 57, 48, 119, 53, 62, 35, 119, 54, 49, 35, 50, 37, 119, 58, 56, 51, 50, 36, 119, 57, 56, 35, 119, 36, 50, 35, 119, 54, 36, 119, 50, 47, 39, 50, 52, 35, 50, 51, 48, 36, 55, 59, Utf8.REPLACEMENT_BYTE, 56, 49, 118, 52, Utf8.REPLACEMENT_BYTE, 34, 118, 51, 46, 38, 51, 53, 34, 51, 50, 118, 34, 57, 118, 52, 51, 118, 37, 51, 34, 16, 19, 19, 23, 9, 12, 92, 8, 5, 12, 25, 92, 27, 14, 25, 29, 8, 25, 14, 92, 8, 20, 29, 18, 92, 78, 92, 18, 19, 8, 92, 24, 25, 31, 19, 24, 29, 30, 16, 25, 70, 92, 104, 100, 117, 117, 108, 107, 98, 37, 113, 124, 117, 96, 37, 106, 113, 109, 96, 119, 37, 113, 109, 100, 107, 37, 53, 37, 107, 106, 113, 37, 118, 112, 117, 117, 106, 119, 113, 96, 97, Utf8.REPLACEMENT_BYTE, 37, 93, 65, 76, 78, 72, 69, 66, 65, 73, 72, 95, 13, 66, 75, 13, 89, 68, 64, 72, 13, 73, 66, 64, 76, 68, 67, 13, 89, 95, 76, 67, 94, 75, 66, 95, 64, 94, 13, 67, 66, 89, 13, 87, 72, 95, 66, 72, 73, 13, 66, 88, 89, 114, 101, 115, 105, 100, 117, 101, 84, 121, 112, 101, 32, 103, 114, 101, 97, 116, 101, 114, 32, 116, 104, 97, 110, 32, 50, 32, 105, 115, 32, 110, 111, 116, 32, 100, 101, 99, 111, 100, 97, 98, 108, 101, 107, 112, Utf8.REPLACEMENT_BYTE, 109, 122, 108, 122, 109, 105, 122, 123, Utf8.REPLACEMENT_BYTE, 125, 118, 107, 108, Utf8.REPLACEMENT_BYTE, 114, 106, 108, 107, Utf8.REPLACEMENT_BYTE, 125, 122, Utf8.REPLACEMENT_BYTE, 101, 122, 109, 112, Utf8.REPLACEMENT_BYTE, 126, 121, 107, 122, 109, Utf8.REPLACEMENT_BYTE, 114, 126, 111, 111, 118, 113, 120, Utf8.REPLACEMENT_BYTE, 124, 112, 106, 111, 115, 118, 113, 120, Utf8.REPLACEMENT_BYTE, 108, 107, 122, 111, 108, 82, 73, 73, 6, 85, 78, 73, 84, 82, 6, 78, 67, 71, 66, 67, 84, 28, 6};
        if (A01[2].length() != 28) {
            throw new RuntimeException();
        }
        String[] strArr = A01;
        strArr[6] = "mgdhOJqoKNbrHZTmAlzuBC741swozh2A";
        strArr[0] = "We2DdWBOrlseFOiGq0myNglhwb5nF2sN";
    }

    static {
        A06();
    }

    public static int A00(int i2) {
        int val = 0;
        while (i2 > 0) {
            val++;
            i2 >>>= 1;
        }
        return val;
    }

    public static long A01(long j2, long j3) {
        return (long) Math.floor(Math.pow(j2, 1.0d / j3));
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x00bf, code lost:
    
        if (r12 <= 2) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00c1, code lost:
    
        if (r12 == 1) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00c3, code lost:
    
        if (r12 != r0) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00ea, code lost:
    
        return new com.facebook.ads.redexgen.p284X.C4055CZ(r9, r10, r11, r12, r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00c5, code lost:
    
        r14.A03(32);
        r14.A03(32);
        r4 = r14.A02(4) + 1;
        r14.A03(1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00d5, code lost:
    
        if (r12 != 1) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00d7, code lost:
    
        if (r9 == 0) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00d9, code lost:
    
        r0 = A01(r10, r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00df, code lost:
    
        r0 = (int) (r4 * r0);
        r14.A03(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00eb, code lost:
    
        r0 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00ee, code lost:
    
        r0 = r10 * r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0116, code lost:
    
        throw new com.facebook.ads.redexgen.p284X.C38869d(A05(228, 42, 126) + r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00f3, code lost:
    
        if (r12 <= 2) goto L36;
     */
    /* JADX WARN: Incorrect condition in loop: B:48:0x0083 */
    /* JADX WARN: Incorrect condition in loop: B:7:0x0025 */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00f2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.facebook.ads.redexgen.p284X.C4055CZ A02(com.facebook.ads.redexgen.p284X.C4053CX r14) throws com.facebook.ads.redexgen.p284X.C38869d {
        /*
            Method dump skipped, instructions count: 316
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.p284X.C4059Cd.A02(com.facebook.ads.redexgen.X.CX):com.facebook.ads.redexgen.X.CZ");
    }

    public static C4056Ca A03(C4361Hh c4361Hh) throws C38869d {
        A0A(3, c4361Hh, false);
        int length = (int) c4361Hh.A0K();
        String A0S = c4361Hh.A0S(length);
        int length2 = A0S.length();
        int i2 = 7 + 4 + length2;
        long A0K = c4361Hh.A0K();
        int length3 = (int) A0K;
        String[] strArr = new String[length3];
        int i3 = i2 + 4;
        int i4 = 0;
        while (true) {
            long j2 = i4;
            if (A01[3].charAt(18) != 'i') {
                throw new RuntimeException();
            }
            A01[5] = "ziwCMa4";
            if (j2 < A0K) {
                int length4 = (int) c4361Hh.A0K();
                strArr[i4] = c4361Hh.A0S(length4);
                int length5 = strArr[i4].length();
                i3 = i3 + 4 + length5;
                i4++;
            } else {
                int length6 = c4361Hh.A0E();
                if ((length6 & 1) != 0) {
                    return new C4056Ca(A0S, strArr, i3 + 1);
                }
                String vendor = A05(Opcodes.IFNULL, 30, 84);
                throw new C38869d(vendor);
            }
        }
    }

    public static void A07(int i2, C4053CX c4053cx) throws C38869d {
        int j2;
        int A02 = c4053cx.A02(6) + 1;
        for (int i3 = 0; i3 < A02; i3++) {
            int A022 = c4053cx.A02(16);
            switch (A022) {
                case 0:
                    if (c4053cx.A04()) {
                        j2 = c4053cx.A02(4) + 1;
                    } else {
                        j2 = 1;
                    }
                    if (c4053cx.A04()) {
                        int i4 = c4053cx.A02(8);
                        int i5 = i4 + 1;
                        for (int i6 = 0; i6 < i5; i6++) {
                            int mappingsCount = i2 - 1;
                            c4053cx.A03(A00(mappingsCount));
                            int mappingsCount2 = i2 - 1;
                            c4053cx.A03(A00(mappingsCount2));
                        }
                    }
                    int mappingsCount3 = c4053cx.A02(2);
                    if (mappingsCount3 == 0) {
                        if (j2 > 1) {
                            for (int i7 = 0; i7 < i2; i7++) {
                                c4053cx.A03(4);
                                String[] strArr = A01;
                                String str = strArr[6];
                                String str2 = strArr[0];
                                int charAt = str.charAt(31);
                                int mappingsCount4 = str2.charAt(31);
                                if (charAt == mappingsCount4) {
                                    throw new RuntimeException();
                                }
                                String[] strArr2 = A01;
                                strArr2[6] = "Wlyx46da0LhUJCMQF7d9pJYsMbXYpIdM";
                                strArr2[0] = "HglI0wxUFDuveiNJ2qiTiY5BYhneBiG1";
                            }
                        }
                        for (int mappingsCount5 = 0; mappingsCount5 < j2; mappingsCount5++) {
                            c4053cx.A03(8);
                            c4053cx.A03(8);
                            c4053cx.A03(8);
                        }
                        break;
                    } else {
                        throw new C38869d(A05(TTAdConstant.LANDING_PAGE_TYPE_CODE, 58, 29));
                    }
                default:
                    Log.e(A05(0, 10, 32), A05(VerticalSeekBar.ROTATION_ANGLE_CW_270, 41, 7) + A022);
                    break;
            }
        }
    }

    public static void A08(C4053CX c4053cx) throws C38869d {
        int A02 = c4053cx.A02(6) + 1;
        for (int maximumClass = 0; maximumClass < A02; maximumClass++) {
            int floorType = c4053cx.A02(16);
            switch (floorType) {
                case 0:
                    c4053cx.A03(8);
                    c4053cx.A03(16);
                    c4053cx.A03(16);
                    c4053cx.A03(6);
                    c4053cx.A03(8);
                    int floorCount = c4053cx.A02(4);
                    int floorCount2 = floorCount + 1;
                    for (int i2 = 0; i2 < floorCount2; i2++) {
                        c4053cx.A03(8);
                    }
                    break;
                case 1:
                    int count = c4053cx.A02(5);
                    int i3 = -1;
                    int[] iArr = new int[count];
                    for (int floorCount3 = 0; floorCount3 < count; floorCount3++) {
                        iArr[floorCount3] = c4053cx.A02(4);
                        if (iArr[floorCount3] > i3) {
                            i3 = iArr[floorCount3];
                        }
                    }
                    int[] iArr2 = new int[i3 + 1];
                    for (int i4 = 0; i4 < iArr2.length; i4++) {
                        iArr2[i4] = c4053cx.A02(3) + 1;
                        int A022 = c4053cx.A02(2);
                        if (A022 > 0) {
                            c4053cx.A03(8);
                        }
                        for (int floorCount4 = 0; floorCount4 < (1 << A022); floorCount4++) {
                            c4053cx.A03(8);
                        }
                    }
                    c4053cx.A03(2);
                    int partitions = c4053cx.A02(4);
                    int i5 = 0;
                    int floorCount5 = 0;
                    for (int i6 = 0; i6 < count; i6++) {
                        i5 += iArr2[iArr[i6]];
                        while (floorCount5 < i5) {
                            c4053cx.A03(partitions);
                            floorCount5++;
                        }
                    }
                    break;
                default:
                    throw new C38869d(A05(114, 41, 34) + floorType);
            }
        }
    }

    public static void A09(C4053CX c4053cx) throws C38869d {
        int A02 = c4053cx.A02(6) + 1;
        for (int i2 = 0; i2 < A02; i2++) {
            int residueCount = c4053cx.A02(16);
            if (residueCount <= 2) {
                c4053cx.A03(24);
                c4053cx.A03(24);
                c4053cx.A03(24);
                int A022 = c4053cx.A02(6) + 1;
                c4053cx.A03(8);
                int[] iArr = new int[A022];
                for (int i3 = 0; i3 < A022; i3++) {
                    int i4 = 0;
                    int residueCount2 = c4053cx.A02(3);
                    if (c4053cx.A04()) {
                        i4 = c4053cx.A02(5);
                    }
                    iArr[i3] = (i4 * 8) + residueCount2;
                }
                for (int i5 = 0; i5 < A022; i5++) {
                    for (int i6 = 0; i6 < 8; i6++) {
                        int residueCount3 = iArr[i5];
                        if ((residueCount3 & (1 << i6)) != 0) {
                            c4053cx.A03(8);
                        }
                    }
                }
            } else {
                throw new C38869d(A05(363, 43, 2));
            }
        }
    }

    public static boolean A0A(int i2, C4361Hh c4361Hh, boolean z) throws C38869d {
        if (c4361Hh.A04() < 7) {
            if (z) {
                return false;
            }
            throw new C38869d(A05(464, 18, 36) + c4361Hh.A04());
        }
        if (c4361Hh.A0E() != i2) {
            if (z) {
                return false;
            }
            throw new C38869d(A05(93, 21, 41) + Integer.toHexString(i2));
        }
        if (c4361Hh.A0E() != 118 || c4361Hh.A0E() != 111 || c4361Hh.A0E() != 114 || c4361Hh.A0E() != 98 || c4361Hh.A0E() != 105 || c4361Hh.A0E() != 115) {
            if (z) {
                return false;
            }
            throw new C38869d(A05(10, 28, 123));
        }
        return true;
    }

    public static C4057Cb[] A0B(C4053CX c4053cx) {
        int A02 = c4053cx.A02(6) + 1;
        C4057Cb[] c4057CbArr = new C4057Cb[A02];
        for (int windowType = 0; windowType < A02; windowType++) {
            boolean A04 = c4053cx.A04();
            int A022 = c4053cx.A02(16);
            int i2 = c4053cx.A02(16);
            c4057CbArr[windowType] = new C4057Cb(A04, A022, i2, c4053cx.A02(8));
        }
        return c4057CbArr;
    }

    public static C4057Cb[] A0C(C4361Hh c4361Hh, int i2) throws C38869d {
        A0A(5, c4361Hh, false);
        int A0E = c4361Hh.A0E() + 1;
        C4053CX c4053cx = new C4053CX(c4361Hh.A00);
        int numberOfBooks = c4361Hh.A06();
        c4053cx.A03(numberOfBooks * 8);
        for (int numberOfBooks2 = 0; numberOfBooks2 < A0E; numberOfBooks2++) {
            A02(c4053cx);
        }
        int numberOfBooks3 = c4053cx.A02(6);
        int timeCount = numberOfBooks3 + 1;
        for (int i3 = 0; i3 < timeCount; i3++) {
            int numberOfBooks4 = c4053cx.A02(16);
            if (numberOfBooks4 != 0) {
                throw new C38869d(A05(311, 52, 47));
            }
        }
        A08(c4053cx);
        A09(c4053cx);
        A07(i2, c4053cx);
        C4057Cb[] A0B = A0B(c4053cx);
        if (c4053cx.A04()) {
            return A0B;
        }
        throw new C38869d(A05(155, 43, 85));
    }
}
