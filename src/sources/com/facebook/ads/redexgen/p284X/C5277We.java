package com.facebook.ads.redexgen.p284X;

import android.util.Log;
import android.util.Pair;
import android.util.SparseArray;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmInitData;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p382ts.PsExtractor;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import kotlin.p433io.encoding.Base64;
import okio.Utf8;

/* renamed from: com.facebook.ads.redexgen.X.We */
/* loaded from: assets/audience_network.dex */
public final class C5277We implements InterfaceC4003Ba {
    public static byte[] A0X;
    public static String[] A0Y = {"XdJWu", "FUlE3E4RGCFuY0n1jkLa4sDNStY", "LTfWg4MeBgD", "ea2mTe", "5aN4xnjUR54", "JRDUjTwIRED0cdRjG5ryaKaac6vLzQ8c", "s80pf3iUB", "VFz"};
    public static final InterfaceC4006Bd A0Z;
    public static final int A0a;
    public static final Format A0b;
    public static final byte[] A0c;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public long A07;
    public long A08;
    public long A09;
    public long A0A;
    public long A0B;
    public InterfaceC4005Bc A0C;
    public C4036CD A0D;
    public C4361Hh A0E;
    public boolean A0F;
    public boolean A0G;
    public InterfaceC4015Bm[] A0H;
    public InterfaceC4015Bm[] A0I;
    public final int A0J;
    public final SparseArray<C4036CD> A0K;
    public final DrmInitData A0L;
    public final InterfaceC4015Bm A0M;
    public final C4042CM A0N;
    public final C4361Hh A0O;
    public final C4361Hh A0P;
    public final C4361Hh A0Q;
    public final C4361Hh A0R;
    public final C4373Ht A0S;
    public final ArrayDeque<C5283Wk> A0T;
    public final ArrayDeque<C4035CC> A0U;
    public final List<Format> A0V;
    public final byte[] A0W;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static int A00(C4036CD c4036cd, int i2, long j2, int i3, C4361Hh c4361Hh, int i4) {
        int i5;
        int i6 = i4;
        long j3 = j2;
        c4361Hh.A0Y(8);
        int A00 = AbstractC4025C1.A00(c4361Hh.A08());
        C4042CM c4042cm = c4036cd.A05;
        C4044CO c4044co = c4036cd.A07;
        C4031C7 c4031c7 = c4044co.A07;
        c4044co.A0E[i2] = c4361Hh.A0H();
        c4044co.A0G[i2] = c4044co.A05;
        if ((A00 & 1) != 0) {
            long[] jArr = c4044co.A0G;
            jArr[i2] = jArr[i2] + c4361Hh.A08();
        }
        boolean z = (A00 & 4) != 0;
        int i7 = c4031c7.A01;
        if (z) {
            i7 = c4361Hh.A0H();
        }
        boolean z2 = (A00 & 256) != 0;
        boolean z3 = (A00 & 512) != 0;
        boolean z4 = (A00 & 1024) != 0;
        boolean z5 = (A00 & 2048) != 0;
        long j4 = 0;
        if (c4042cm.A08 != null && c4042cm.A08.length == 1 && c4042cm.A08[0] == 0) {
            j4 = C4377Hx.A0F(c4042cm.A09[0], 1000L, c4042cm.A06);
        }
        int[] iArr = c4044co.A0D;
        int[] iArr2 = c4044co.A0C;
        long[] jArr2 = c4044co.A0F;
        boolean[] zArr = c4044co.A0I;
        boolean z6 = c4042cm.A03 == 2 && (i3 & 1) != 0;
        int i8 = i6 + c4044co.A0E[i2];
        long j5 = c4042cm.A06;
        if (i2 > 0) {
            j3 = c4044co.A06;
        }
        while (i6 < i8) {
            int A0H = z2 ? c4361Hh.A0H() : c4031c7.A00;
            if (z3) {
                i5 = c4361Hh.A0H();
            } else {
                i5 = c4031c7.A03;
                if (A0Y[5].charAt(2) == 'C') {
                    throw new RuntimeException();
                }
                A0Y[6] = "dkwnFPd0";
            }
            int A08 = (i6 == 0 && z) ? i7 : z4 ? c4361Hh.A08() : c4031c7.A01;
            if (z5) {
                iArr2[i6] = (int) ((c4361Hh.A08() * 1000) / j5);
            } else {
                iArr2[i6] = 0;
            }
            jArr2[i6] = C4377Hx.A0F(j3, 1000L, j5) - j4;
            iArr[i6] = i5;
            zArr[i6] = ((A08 >> 16) & 1) == 0 && (!z6 || i6 == 0);
            j3 += A0H;
            i6++;
        }
        c4044co.A06 = j3;
        return i8;
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static Pair<Long, C5304X5> A04(C4361Hh c4361Hh, long j2) throws C38869d {
        long A0N;
        long A0N2;
        c4361Hh.A0Y(8);
        int A01 = AbstractC4025C1.A01(c4361Hh.A08());
        c4361Hh.A0Z(4);
        long A0M = c4361Hh.A0M();
        if (A01 == 0) {
            A0N = c4361Hh.A0M();
            A0N2 = j2 + c4361Hh.A0M();
        } else {
            A0N = c4361Hh.A0N();
            A0N2 = j2 + c4361Hh.A0N();
        }
        long A0F = C4377Hx.A0F(A0N, 1000000L, A0M);
        c4361Hh.A0Z(2);
        int A0I = c4361Hh.A0I();
        int[] iArr = new int[A0I];
        long[] jArr = new long[A0I];
        long[] jArr2 = new long[A0I];
        long[] jArr3 = new long[A0I];
        long j3 = A0F;
        for (int i2 = 0; i2 < A0I; i2++) {
            int A08 = c4361Hh.A08();
            if ((Integer.MIN_VALUE & A08) != 0) {
                throw new C38869d(A0A(581, 28, 126));
            }
            long A0M2 = c4361Hh.A0M();
            iArr[i2] = Integer.MAX_VALUE & A08;
            jArr[i2] = A0N2;
            jArr3[i2] = j3;
            A0N += A0M2;
            j3 = C4377Hx.A0F(A0N, 1000000L, A0M);
            jArr2[i2] = j3 - jArr3[i2];
            c4361Hh.A0Z(4);
            A0N2 += iArr[i2];
        }
        return Pair.create(Long.valueOf(A0F), new C5304X5(iArr, jArr, jArr2, jArr3));
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static C4036CD A09(C4361Hh c4361Hh, SparseArray<C4036CD> sparseArray) {
        c4361Hh.A0Y(8);
        int A00 = AbstractC4025C1.A00(c4361Hh.A08());
        C4036CD A08 = A08(sparseArray, c4361Hh.A08());
        if (A08 == null) {
            return null;
        }
        if ((A00 & 1) != 0) {
            long A0N = c4361Hh.A0N();
            A08.A07.A05 = A0N;
            A08.A07.A04 = A0N;
        }
        C4031C7 c4031c7 = A08.A04;
        A08.A07.A07 = new C4031C7((A00 & 2) != 0 ? c4361Hh.A0H() - 1 : c4031c7.A02, (A00 & 8) != 0 ? c4361Hh.A0H() : c4031c7.A00, (A00 & 16) != 0 ? c4361Hh.A0H() : c4031c7.A03, (A00 & 32) != 0 ? c4361Hh.A0H() : c4031c7.A01);
        return A08;
    }

    public static String A0A(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A0X, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] ^ i4) ^ 103);
        }
        return new String(copyOfRange);
    }

    public static void A0D() {
        A0X = new byte[]{117, 121, 84, 97, 122, 120, 53, 102, 124, 111, 112, 53, 121, 112, 102, 102, 53, 97, 125, 116, 123, 53, 125, 112, 116, 113, 112, 103, 53, 121, 112, 123, 114, 97, 125, 53, Base64.padSymbol, 96, 123, 102, 96, 101, 101, 122, 103, 97, 112, 113, 60, 59, 114, 89, 67, 69, 78, 23, 84, 88, 66, 89, 67, 23, 94, 89, 23, 68, 85, 80, 71, 23, 22, 10, 23, 6, 23, 31, 66, 89, 68, 66, 71, 71, 88, 69, 67, 82, 83, 30, 25, 119, 92, 70, 64, 75, 18, 81, 93, 71, 92, 70, 18, 91, 92, 18, 65, 85, 66, 86, 18, 19, 15, 18, 3, 18, 26, 71, 92, 65, 71, 66, 66, 93, 64, 70, 87, 86, 27, 28, 57, 13, 30, 24, 18, 26, 17, 11, 26, 27, 50, 15, 75, 58, 7, 11, 13, 30, 28, 11, 16, 13, 0, 46, 39, 38, 59, 32, 39, 46, 105, 39, 44, 46, 40, Base64.padSymbol, 32, Utf8.REPLACEMENT_BYTE, 44, 105, 38, 47, 47, 58, 44, Base64.padSymbol, 105, Base64.padSymbol, 38, 105, 58, 40, 36, 57, 37, 44, 105, 45, 40, Base64.padSymbol, 40, 103, 51, 26, 30, 25, 95, 30, 11, 16, 18, 95, 27, 26, 25, 22, 17, 26, 12, 95, 26, 7, 11, 26, 17, 27, 26, 27, 95, 30, 11, 16, 18, 95, 12, 22, 5, 26, 95, 87, 10, 17, 12, 10, 15, 15, 16, 13, 11, 26, 27, 86, 81, 30, 55, 51, 52, 114, 51, 38, Base64.padSymbol, Utf8.REPLACEMENT_BYTE, 114, 37, 59, 38, 58, 114, 62, 55, 60, 53, 38, 58, 114, 108, 114, 96, 99, 102, 101, 102, 106, 97, 100, 102, 101, 114, 122, 39, 60, 33, 39, 34, 34, Base64.padSymbol, 32, 38, 55, 54, 123, 124, Utf8.REPLACEMENT_BYTE, 22, 29, 20, 7, 27, 83, 30, 26, 0, 30, 18, 7, 16, 27, 73, 83, 15, 38, 38, 51, 37, 52, 96, 52, 47, 96, 37, 46, 35, 50, 57, 48, 52, 41, 47, 46, 96, 36, 33, 52, 33, 96, 55, 33, 51, 96, 46, 37, 39, 33, 52, 41, 54, 37, 110, 16, 57, 57, 44, 58, 43, Byte.MAX_VALUE, 43, 48, Byte.MAX_VALUE, 58, 49, 59, Byte.MAX_VALUE, 48, 57, Byte.MAX_VALUE, 50, 59, 62, 43, Byte.MAX_VALUE, 40, 62, 44, Byte.MAX_VALUE, 49, 58, 56, 62, 43, 54, 41, 58, 113, 106, 83, 64, 87, 87, 76, 65, 76, 75, 66, 5, 113, 87, 68, 70, 78, 96, 75, 70, 87, 92, 85, 81, 76, 74, 75, 103, 74, 93, 5, 85, 68, 87, 68, 72, 64, 81, 64, 87, 86, 5, 76, 86, 5, 80, 75, 86, 80, 85, 85, 74, 87, 81, 64, 65, 11, 14, 54, 52, 45, 45, 56, 57, 125, 45, 46, 46, 53, 125, 60, 41, 50, 48, 125, 117, 59, 60, 52, 49, 56, 57, 125, 41, 50, 125, 56, 37, 41, 47, 60, 62, 41, 125, 40, 40, 52, 57, 116, 54, 14, 12, 21, 21, 12, 11, 2, 69, 4, 17, 10, 8, 69, 18, 12, 17, 13, 69, 9, 0, 11, 2, 17, 13, 69, 91, 69, 87, 84, 81, 82, 81, 93, 86, 83, 81, 82, 69, 77, 16, 11, 22, 16, 21, 21, 10, 23, 17, 0, 1, 76, 75, 62, 5, 14, 19, 27, 14, 8, 31, 14, 15, 75, 6, 4, 4, 29, 75, 9, 4, 19, 69, 13, 54, Base64.padSymbol, 32, 40, Base64.padSymbol, 59, 44, Base64.padSymbol, 60, 120, 43, 57, 49, 55, 120, Base64.padSymbol, 54, 44, 42, 33, 120, 59, 55, 45, 54, 44, 98, 120, 76, 119, 113, 120, 119, 125, 117, 124, 125, 57, 112, 119, 125, 112, 107, 124, 122, 109, 57, 107, 124, Byte.MAX_VALUE, 124, 107, 124, 119, 122, 124, 58, 13, 30, 5, 13, 14, 0, 9, 76, 0, 9, 2, 11, 24, 4, 76, 8, 9, 31, 15, 30, 5, 28, 24, 5, 3, 2, 76, 5, 2, 76, 31, 11, 28, 8, 76, 10, 3, 25, 2, 8, 76, 68, 25, 2, 31, 25, 28, 28, 3, 30, 24, 9, 8, 69, 31, 14, 14, 18, 23, 29, 31, 10, 23, 17, 16, 81, 6, 83, 27, 19, 13, 25, 3, 21, 25, 23, 23, 8, 5, 4, 14, 78, 9, 4, 23, 2, 6, 25, 20, 21, 31, 95, 29, 0, 68};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    private void A0K(C5283Wk c5283Wk) throws C38869d {
        C4336HI.A06(this.A0N == null, A0A(532, 20, 12));
        DrmInitData drmInitData = this.A0L;
        if (drmInitData == null) {
            drmInitData = A05(c5283Wk.A02);
        }
        C5283Wk A06 = c5283Wk.A06(AbstractC4025C1.A0n);
        SparseArray<C4031C7> sparseArray = new SparseArray<>();
        long j2 = C7963C.TIME_UNSET;
        int size = A06.A02.size();
        for (int i2 = 0; i2 < size; i2++) {
            C5282Wj c5282Wj = A06.A02.get(i2);
            if (((AbstractC4025C1) c5282Wj).A00 == AbstractC4025C1.A1N) {
                Pair<Integer, C4031C7> A03 = A03(c5282Wj.A00);
                sparseArray.put(((Integer) A03.first).intValue(), (C4031C7) A03.second);
            } else if (((AbstractC4025C1) c5282Wj).A00 == AbstractC4025C1.A0g) {
                j2 = A01(c5282Wj.A00);
            }
        }
        SparseArray sparseArray2 = new SparseArray();
        int size2 = c5283Wk.A01.size();
        for (int i3 = 0; i3 < size2; i3++) {
            C5283Wk c5283Wk2 = c5283Wk.A01.get(i3);
            if (((AbstractC4025C1) c5283Wk2).A00 == AbstractC4025C1.A1M) {
                C4042CM A0C = C4030C6.A0C(c5283Wk2, c5283Wk.A07(AbstractC4025C1.A0o), j2, drmInitData, (this.A0J & 16) != 0, false);
                if (A0C != null) {
                    sparseArray2.put(A0C.A00, A0C);
                }
            }
        }
        int size3 = sparseArray2.size();
        if (this.A0K.size() != 0) {
            C4336HI.A04(this.A0K.size() == size3);
            for (int i4 = 0; i4 < size3; i4++) {
                C4042CM c4042cm = (C4042CM) sparseArray2.valueAt(i4);
                this.A0K.get(c4042cm.A00).A07(c4042cm, A06(sparseArray, c4042cm.A00));
            }
            return;
        }
        for (int i5 = 0; i5 < size3; i5++) {
            C4042CM c4042cm2 = (C4042CM) sparseArray2.valueAt(i5);
            C4036CD c4036cd = new C4036CD(this.A0C.AFx(i5, c4042cm2.A03));
            c4036cd.A07(c4042cm2, A06(sparseArray, c4042cm2.A00));
            this.A0K.put(c4042cm2.A00, c4036cd);
            this.A08 = Math.max(this.A08, c4042cm2.A04);
        }
        A0C();
        this.A0C.A5T();
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static void A0M(C5283Wk c5283Wk, SparseArray<C4036CD> sparseArray, int i2, byte[] bArr) throws C38869d {
        C4036CD A09 = A09(c5283Wk.A07(AbstractC4025C1.A1J).A00, sparseArray);
        if (A09 == null) {
            return;
        }
        C4044CO c4044co = A09.A07;
        long j2 = c4044co.A06;
        A09.A04();
        if (c5283Wk.A07(AbstractC4025C1.A1I) != null && (i2 & 2) == 0) {
            j2 = A02(c5283Wk.A07(AbstractC4025C1.A1I).A00);
        }
        A0N(c5283Wk, A09, j2, i2);
        C4043CN A00 = A09.A05.A00(c4044co.A07.A02);
        C5282Wj A07 = c5283Wk.A07(AbstractC4025C1.A0v);
        if (A07 != null) {
            A0P(A00, A07.A00, c4044co);
        }
        C5282Wj A072 = c5283Wk.A07(AbstractC4025C1.A0u);
        if (A072 != null) {
            A0S(A072.A00, c4044co);
        }
        C5282Wj A073 = c5283Wk.A07(AbstractC4025C1.A11);
        if (A073 != null) {
            A0T(A073.A00, c4044co);
        }
        C5282Wj A074 = c5283Wk.A07(AbstractC4025C1.A0y);
        C5282Wj A075 = c5283Wk.A07(AbstractC4025C1.A12);
        if (A074 != null && A075 != null) {
            A0V(A074.A00, A075.A00, A00 != null ? A00.A02 : null, c4044co);
        }
        int size = c5283Wk.A02.size();
        for (int i3 = 0; i3 < size; i3++) {
            C5282Wj c5282Wj = c5283Wk.A02.get(i3);
            if (A0Y[7].length() != 3) {
                throw new RuntimeException();
            }
            A0Y[7] = "89j";
            C5282Wj c5282Wj2 = c5282Wj;
            if (((AbstractC4025C1) c5282Wj2).A00 == AbstractC4025C1.A1R) {
                A0U(c5282Wj2.A00, c4044co, bArr);
            }
        }
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static void A0P(C4043CN c4043cn, C4361Hh c4361Hh, C4044CO c4044co) throws C38869d {
        int i2 = c4043cn.A00;
        c4361Hh.A0Y(8);
        if ((AbstractC4025C1.A00(c4361Hh.A08()) & 1) == 1) {
            c4361Hh.A0Z(8);
        }
        int A0E = c4361Hh.A0E();
        int A0H = c4361Hh.A0H();
        if (A0H != c4044co.A00) {
            throw new C38869d(A0A(290, 17, 20) + A0H + A0A(0, 2, 62) + c4044co.A00);
        }
        int i3 = 0;
        if (A0E == 0) {
            boolean[] zArr = c4044co.A0H;
            for (int i4 = 0; i4 < A0H; i4++) {
                int A0E2 = c4361Hh.A0E();
                i3 += A0E2;
                zArr[i4] = A0E2 > i2;
            }
        } else {
            i3 = 0 + (A0E * A0H);
            Arrays.fill(c4044co.A0H, 0, A0H, A0E > i2);
        }
        c4044co.A02(i3);
        if (A0Y[6].length() == 17) {
            throw new RuntimeException();
        }
        String[] strArr = A0Y;
        strArr[2] = "tC3WLCXP6DZ";
        strArr[4] = "0Zxl8CEli3D";
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static void A0V(C4361Hh c4361Hh, C4361Hh c4361Hh2, String str, C4044CO c4044co) throws C38869d {
        c4361Hh.A0Y(8);
        int A08 = c4361Hh.A08();
        int A082 = c4361Hh.A08();
        int i2 = A0a;
        if (A082 != i2) {
            return;
        }
        if (AbstractC4025C1.A01(A08) == 1) {
            c4361Hh.A0Z(4);
        }
        if (c4361Hh.A08() != 1) {
            throw new C38869d(A0A(50, 39, 80));
        }
        c4361Hh2.A0Y(8);
        int A083 = c4361Hh2.A08();
        if (c4361Hh2.A08() != i2) {
            return;
        }
        int A01 = AbstractC4025C1.A01(A083);
        if (A01 == 1) {
            if (c4361Hh2.A0M() == 0) {
                throw new C38869d(A0A(IronSourceError.ERROR_BN_INSTANCE_RELOAD_TIMEOUT, 55, 11));
            }
        } else if (A01 >= 2) {
            c4361Hh2.A0Z(4);
        }
        if (c4361Hh2.A0M() != 1) {
            throw new C38869d(A0A(89, 39, 85));
        }
        c4361Hh2.A0Z(1);
        int A0E = c4361Hh2.A0E();
        int i3 = (A0E & PsExtractor.VIDEO_STREAM_MASK) >> 4;
        int i4 = A0E & 15;
        boolean z = c4361Hh2.A0E() == 1;
        if (z) {
            int A0E2 = c4361Hh2.A0E();
            byte[] bArr = new byte[16];
            c4361Hh2.A0c(bArr, 0, bArr.length);
            byte[] bArr2 = null;
            if (z && A0E2 == 0) {
                int A0E3 = c4361Hh2.A0E();
                bArr2 = new byte[A0E3];
                c4361Hh2.A0c(bArr2, 0, A0E3);
            }
            c4044co.A0A = true;
            c4044co.A08 = new C4043CN(z, str, A0E2, bArr, i3, i4, bArr2);
        }
    }

    static {
        A0D();
        A0Z = new C5278Wf();
        A0a = C4377Hx.A08(A0A(682, 4, 23));
        A0c = new byte[]{-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};
        A0b = Format.A02(null, A0A(664, 18, 25), Long.MAX_VALUE);
    }

    public C5277We() {
        this(0);
    }

    public C5277We(int i2) {
        this(i2, null);
    }

    public C5277We(int i2, C4373Ht c4373Ht) {
        this(i2, c4373Ht, null, null);
    }

    public C5277We(int i2, C4373Ht c4373Ht, C4042CM c4042cm, DrmInitData drmInitData) {
        this(i2, c4373Ht, c4042cm, drmInitData, Collections.emptyList());
    }

    public C5277We(int i2, C4373Ht c4373Ht, C4042CM c4042cm, DrmInitData drmInitData, List<Format> closedCaptionFormats) {
        this(i2, c4373Ht, c4042cm, drmInitData, closedCaptionFormats, null);
    }

    public C5277We(int i2, C4373Ht c4373Ht, C4042CM c4042cm, DrmInitData drmInitData, List<Format> closedCaptionFormats, InterfaceC4015Bm interfaceC4015Bm) {
        this.A0J = (c4042cm != null ? 8 : 0) | i2;
        this.A0S = c4373Ht;
        this.A0N = c4042cm;
        this.A0L = drmInitData;
        this.A0V = Collections.unmodifiableList(closedCaptionFormats);
        this.A0M = interfaceC4015Bm;
        this.A0O = new C4361Hh(16);
        this.A0R = new C4361Hh(C4357Hd.A03);
        this.A0Q = new C4361Hh(5);
        this.A0P = new C4361Hh();
        this.A0W = new byte[16];
        this.A0T = new ArrayDeque<>();
        this.A0U = new ArrayDeque<>();
        this.A0K = new SparseArray<>();
        this.A08 = C7963C.TIME_UNSET;
        this.A0A = C7963C.TIME_UNSET;
        this.A0B = C7963C.TIME_UNSET;
        A0B();
    }

    public static long A01(C4361Hh c4361Hh) {
        c4361Hh.A0Y(8);
        int fullAtom = c4361Hh.A08();
        return AbstractC4025C1.A01(fullAtom) == 0 ? c4361Hh.A0M() : c4361Hh.A0N();
    }

    public static long A02(C4361Hh c4361Hh) {
        c4361Hh.A0Y(8);
        int fullAtom = c4361Hh.A08();
        int version = AbstractC4025C1.A01(fullAtom);
        return version == 1 ? c4361Hh.A0N() : c4361Hh.A0M();
    }

    public static Pair<Integer, C4031C7> A03(C4361Hh c4361Hh) {
        c4361Hh.A0Y(12);
        int defaultSampleDescriptionIndex = c4361Hh.A08();
        int trackId = c4361Hh.A0H();
        int defaultSampleFlags = c4361Hh.A0H();
        int defaultSampleSize = c4361Hh.A0H();
        int defaultSampleDuration = c4361Hh.A08();
        return Pair.create(Integer.valueOf(defaultSampleDescriptionIndex), new C4031C7(trackId - 1, defaultSampleFlags, defaultSampleSize, defaultSampleDuration));
    }

    public static DrmInitData A05(List<C5282Wj> list) {
        ArrayList arrayList = null;
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            C5282Wj c5282Wj = list.get(i2);
            int leafChildrenSize = ((AbstractC4025C1) c5282Wj).A00;
            if (leafChildrenSize == AbstractC4025C1.A0s) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                byte[] bArr = c5282Wj.A00.A00;
                UUID A03 = C4040CJ.A03(bArr);
                int leafChildrenSize2 = A0Y[3].length();
                if (leafChildrenSize2 != 6) {
                    throw new RuntimeException();
                }
                A0Y[7] = "tzO";
                if (A03 == null) {
                    Log.w(A0A(128, 22, 24), A0A(437, 42, 58));
                } else {
                    arrayList.add(new DrmInitData.SchemeData(A03, A0A(696, 9, 23), bArr));
                }
            }
        }
        if (arrayList == null) {
            return null;
        }
        return new DrmInitData(arrayList);
    }

    private C4031C7 A06(SparseArray<C4031C7> sparseArray, int i2) {
        if (sparseArray.size() == 1) {
            return sparseArray.valueAt(0);
        }
        return (C4031C7) C4336HI.A01(sparseArray.get(i2));
    }

    public static C4036CD A07(SparseArray<C4036CD> sparseArray) {
        C4036CD c4036cd = null;
        long trunOffset = Long.MAX_VALUE;
        int size = sparseArray.size();
        for (int i2 = 0; i2 < size; i2++) {
            C4036CD valueAt = sparseArray.valueAt(i2);
            int i3 = valueAt.A02;
            if (A0Y[1].length() == 5) {
                throw new RuntimeException();
            }
            A0Y[0] = "VXm0n";
            if (i3 != valueAt.A07.A02) {
                long nextTrackRunOffset = valueAt.A07.A0G[valueAt.A02];
                if (nextTrackRunOffset < trunOffset) {
                    c4036cd = valueAt;
                    trunOffset = nextTrackRunOffset;
                }
            }
        }
        return c4036cd;
    }

    public static C4036CD A08(SparseArray<C4036CD> sparseArray, int i2) {
        if (sparseArray.size() == 1) {
            return sparseArray.valueAt(0);
        }
        return sparseArray.get(i2);
    }

    private void A0B() {
        this.A02 = 0;
        this.A00 = 0;
    }

    /* JADX WARN: Incorrect condition in loop: B:19:0x0068 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void A0C() {
        /*
            r6 = this;
            com.facebook.ads.redexgen.X.Bm[] r0 = r6.A0I
            if (r0 != 0) goto L42
            r0 = 2
            com.facebook.ads.redexgen.X.Bm[] r5 = new com.facebook.ads.redexgen.p284X.InterfaceC4015Bm[r0]
            r6.A0I = r5
            r4 = 0
            com.facebook.ads.redexgen.X.Bm r1 = r6.A0M
            if (r1 == 0) goto L13
            int r0 = r4 + 1
            r5[r4] = r1
            r4 = r0
        L13:
            int r0 = r6.A0J
            r3 = 4
            r0 = r0 & r3
            if (r0 == 0) goto L2a
            int r2 = r4 + 1
            com.facebook.ads.redexgen.X.Bc r1 = r6.A0C
            android.util.SparseArray<com.facebook.ads.redexgen.X.CD> r0 = r6.A0K
            int r0 = r0.size()
            com.facebook.ads.redexgen.X.Bm r0 = r1.AFx(r0, r3)
            r5[r4] = r0
            r4 = r2
        L2a:
            com.facebook.ads.redexgen.X.Bm[] r0 = r6.A0I
            java.lang.Object[] r4 = java.util.Arrays.copyOf(r0, r4)
            com.facebook.ads.redexgen.X.Bm[] r4 = (com.facebook.ads.redexgen.p284X.InterfaceC4015Bm[]) r4
            r6.A0I = r4
            int r3 = r4.length
            r2 = 0
        L36:
            if (r2 >= r3) goto L42
            r1 = r4[r2]
            com.facebook.ads.internal.exoplayer2.thirdparty.Format r0 = com.facebook.ads.redexgen.p284X.C5277We.A0b
            r1.A5j(r0)
            int r2 = r2 + 1
            goto L36
        L42:
            com.facebook.ads.redexgen.X.Bm[] r3 = r6.A0H
            java.lang.String[] r1 = com.facebook.ads.redexgen.p284X.C5277We.A0Y
            r0 = 6
            r0 = r1[r0]
            int r1 = r0.length()
            r0 = 17
            if (r1 == r0) goto L8d
            java.lang.String[] r2 = com.facebook.ads.redexgen.p284X.C5277We.A0Y
            java.lang.String r1 = "8HQd7O"
            r0 = 3
            r2[r0] = r1
            if (r3 != 0) goto L8c
            java.util.List<com.facebook.ads.internal.exoplayer2.thirdparty.Format> r0 = r6.A0V
            int r0 = r0.size()
            com.facebook.ads.redexgen.X.Bm[] r0 = new com.facebook.ads.redexgen.p284X.InterfaceC4015Bm[r0]
            r6.A0H = r0
            r3 = 0
        L65:
            com.facebook.ads.redexgen.X.Bm[] r0 = r6.A0H
            int r0 = r0.length
            if (r3 >= r0) goto L8c
            com.facebook.ads.redexgen.X.Bc r2 = r6.A0C
            android.util.SparseArray<com.facebook.ads.redexgen.X.CD> r0 = r6.A0K
            int r0 = r0.size()
            int r1 = r0 + 1
            int r1 = r1 + r3
            r0 = 3
            com.facebook.ads.redexgen.X.Bm r1 = r2.AFx(r1, r0)
            java.util.List<com.facebook.ads.internal.exoplayer2.thirdparty.Format> r0 = r6.A0V
            java.lang.Object r0 = r0.get(r3)
            com.facebook.ads.internal.exoplayer2.thirdparty.Format r0 = (com.facebook.ads.internal.exoplayer2.thirdparty.Format) r0
            r1.A5j(r0)
            com.facebook.ads.redexgen.X.Bm[] r0 = r6.A0H
            r0[r3] = r1
            int r3 = r3 + 1
            goto L65
        L8c:
            return
        L8d:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.p284X.C5277We.A0C():void");
    }

    private void A0E(long j2) {
        while (!this.A0U.isEmpty()) {
            C4035CC removeFirst = this.A0U.removeFirst();
            this.A03 -= removeFirst.A00;
            long j3 = j2 + removeFirst.A01;
            C4373Ht c4373Ht = this.A0S;
            if (c4373Ht != null) {
                j3 = c4373Ht.A06(j3);
            }
            InterfaceC4015Bm[] interfaceC4015BmArr = this.A0I;
            if (A0Y[7].length() != 3) {
                throw new RuntimeException();
            }
            A0Y[7] = "ltl";
            for (InterfaceC4015Bm interfaceC4015Bm : interfaceC4015BmArr) {
                interfaceC4015Bm.AEs(j3, 1, removeFirst.A00, this.A03, null);
            }
        }
    }

    private void A0F(long j2) throws C38869d {
        while (!this.A0T.isEmpty() && this.A0T.peek().A00 == j2) {
            A0I(this.A0T.pop());
        }
        A0B();
    }

    private void A0G(InterfaceC4004Bb interfaceC4004Bb) throws IOException, InterruptedException {
        int i2 = ((int) this.A07) - this.A00;
        C4361Hh c4361Hh = this.A0E;
        if (c4361Hh != null) {
            interfaceC4004Bb.readFully(c4361Hh.A00, 8, i2);
            int atomPayloadSize = this.A01;
            A0O(new C5282Wj(atomPayloadSize, this.A0E), interfaceC4004Bb.A7a());
        } else {
            interfaceC4004Bb.AFe(i2);
        }
        A0F(interfaceC4004Bb.A7a());
        String[] strArr = A0Y;
        String str = strArr[2];
        String str2 = strArr[4];
        int atomPayloadSize2 = str.length();
        if (atomPayloadSize2 != str2.length()) {
            throw new RuntimeException();
        }
        A0Y[1] = "jmSEpbOdW733bHBoDHkBty1cmj";
    }

    private void A0H(InterfaceC4004Bb interfaceC4004Bb) throws IOException, InterruptedException {
        C4036CD c4036cd = null;
        long j2 = Long.MAX_VALUE;
        int size = this.A0K.size();
        for (int i2 = 0; i2 < size; i2++) {
            C4036CD nextTrackBundle = this.A0K.valueAt(i2);
            C4044CO c4044co = nextTrackBundle.A07;
            if (c4044co.A0B && c4044co.A04 < j2) {
                j2 = c4044co.A04;
                c4036cd = this.A0K.valueAt(i2);
            }
        }
        if (c4036cd == null) {
            this.A02 = 3;
            return;
        }
        int A7a = (int) (j2 - interfaceC4004Bb.A7a());
        if (A7a >= 0) {
            interfaceC4004Bb.AFe(A7a);
            c4036cd.A07.A04(interfaceC4004Bb);
            return;
        }
        throw new C38869d(A0A(307, 39, 39));
    }

    private void A0I(C5283Wk c5283Wk) throws C38869d {
        if (((AbstractC4025C1) c5283Wk).A00 == AbstractC4025C1.A0k) {
            A0K(c5283Wk);
            return;
        }
        int i2 = ((AbstractC4025C1) c5283Wk).A00;
        int i3 = AbstractC4025C1.A0j;
        String[] strArr = A0Y;
        if (strArr[2].length() != strArr[4].length()) {
            throw new RuntimeException();
        }
        A0Y[6] = "QeKmRdkmErMZReeQj8";
        if (i2 == i3) {
            A0J(c5283Wk);
            return;
        }
        if (this.A0T.isEmpty()) {
            return;
        }
        C5283Wk peek = this.A0T.peek();
        if (A0Y[6].length() != 17) {
            A0Y[1] = "g8UpS1NyodMZ5eBXtPatKQwsoR";
            peek.A08(c5283Wk);
        } else {
            A0Y[5] = "mkv5is6F5Mu6y6USr0b4mkDGodGLaqlp";
            peek.A08(c5283Wk);
        }
    }

    private void A0J(C5283Wk c5283Wk) throws C38869d {
        DrmInitData A05;
        A0L(c5283Wk, this.A0K, this.A0J, this.A0W);
        if (this.A0L != null) {
            A05 = null;
        } else {
            List<C5282Wj> list = c5283Wk.A02;
            int trackCount = A0Y[3].length();
            if (trackCount != 6) {
                throw new RuntimeException();
            }
            String[] strArr = A0Y;
            strArr[2] = "YTpzURZBrt0";
            strArr[4] = "jDJUPBNch9x";
            A05 = A05(list);
        }
        if (A05 != null) {
            int i2 = this.A0K.size();
            for (int trackCount2 = 0; trackCount2 < i2; trackCount2++) {
                this.A0K.valueAt(trackCount2).A06(A05);
            }
        }
        if (this.A0A != C7963C.TIME_UNSET) {
            int size = this.A0K.size();
            for (int i3 = 0; i3 < size; i3++) {
                this.A0K.valueAt(i3).A05(this.A0A);
            }
            this.A0A = C7963C.TIME_UNSET;
        }
    }

    public static void A0L(C5283Wk c5283Wk, SparseArray<C4036CD> sparseArray, int i2, byte[] bArr) throws C38869d {
        int size = c5283Wk.A01.size();
        for (int i3 = 0; i3 < size; i3++) {
            C5283Wk child = c5283Wk.A01.get(i3);
            int i4 = ((AbstractC4025C1) child).A00;
            int moofContainerChildrenSize = AbstractC4025C1.A1L;
            if (i4 == moofContainerChildrenSize) {
                A0M(child, sparseArray, i2, bArr);
            }
        }
    }

    public static void A0N(C5283Wk c5283Wk, C4036CD c4036cd, long j2, int totalSampleCount) {
        int i2 = 0;
        int i3 = 0;
        List<C5282Wj> list = c5283Wk.A02;
        int size = list.size();
        for (int trunSampleCount = 0; trunSampleCount < size; trunSampleCount++) {
            C5282Wj c5282Wj = list.get(trunSampleCount);
            if (((AbstractC4025C1) c5282Wj).A00 == AbstractC4025C1.A1O) {
                C4361Hh trunData = c5282Wj.A00;
                trunData.A0Y(12);
                int A0H = trunData.A0H();
                if (A0H > 0) {
                    i3 += A0H;
                    i2++;
                }
            }
        }
        c4036cd.A02 = 0;
        c4036cd.A00 = 0;
        c4036cd.A01 = 0;
        c4036cd.A07.A03(i2, i3);
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 0; i6 < size; i6++) {
            C5282Wj c5282Wj2 = list.get(i6);
            int trunIndex = ((AbstractC4025C1) c5282Wj2).A00;
            if (trunIndex == AbstractC4025C1.A1O) {
                i5 = A00(c4036cd, i4, j2, totalSampleCount, c5282Wj2.A00, i5);
                i4++;
            }
        }
    }

    private void A0O(C5282Wj c5282Wj, long j2) throws C38869d {
        if (!this.A0T.isEmpty()) {
            this.A0T.peek().A09(c5282Wj);
            return;
        }
        if (((AbstractC4025C1) c5282Wj).A00 == AbstractC4025C1.A13) {
            Pair<Long, C5304X5> A04 = A04(c5282Wj.A00, j2);
            this.A0B = ((Long) A04.first).longValue();
            this.A0C.AEx((InterfaceC4012Bj) A04.second);
            this.A0F = true;
            return;
        }
        if (((AbstractC4025C1) c5282Wj).A00 != AbstractC4025C1.A0Q) {
            return;
        }
        A0Q(c5282Wj.A00);
    }

    private void A0Q(C4361Hh c4361Hh) {
        InterfaceC4015Bm[] interfaceC4015BmArr = this.A0I;
        if (interfaceC4015BmArr == null || interfaceC4015BmArr.length == 0) {
            return;
        }
        c4361Hh.A0Y(12);
        int sampleSize = c4361Hh.A04();
        c4361Hh.A0Q();
        c4361Hh.A0Q();
        long A0M = c4361Hh.A0M();
        long timescale = c4361Hh.A0M();
        long A0F = C4377Hx.A0F(timescale, 1000000L, A0M);
        for (InterfaceC4015Bm interfaceC4015Bm : this.A0I) {
            c4361Hh.A0Y(12);
            interfaceC4015Bm.AEr(c4361Hh, sampleSize);
        }
        long j2 = this.A0B;
        if (j2 != C7963C.TIME_UNSET) {
            long j3 = j2 + A0F;
            C4373Ht c4373Ht = this.A0S;
            if (c4373Ht != null) {
                j3 = c4373Ht.A06(j3);
            }
            for (InterfaceC4015Bm interfaceC4015Bm2 : this.A0I) {
                interfaceC4015Bm2.AEs(j3, 1, sampleSize, 0, null);
            }
            return;
        }
        this.A0U.addLast(new C4035CC(A0F, sampleSize));
        this.A03 += sampleSize;
    }

    public static void A0R(C4361Hh c4361Hh, int i2, C4044CO c4044co) throws C38869d {
        c4361Hh.A0Y(i2 + 8);
        int fullAtom = c4361Hh.A08();
        int flags = AbstractC4025C1.A00(fullAtom);
        int fullAtom2 = flags & 1;
        if (fullAtom2 == 0) {
            int fullAtom3 = flags & 2;
            boolean z = fullAtom3 != 0;
            int sampleCount = c4361Hh.A0H();
            int fullAtom4 = c4044co.A00;
            if (sampleCount == fullAtom4) {
                Arrays.fill(c4044co.A0H, 0, sampleCount, z);
                int fullAtom5 = c4361Hh.A04();
                c4044co.A02(fullAtom5);
                c4044co.A05(c4361Hh);
                return;
            }
            StringBuilder append = new StringBuilder().append(A0A(290, 17, 20)).append(sampleCount).append(A0A(0, 2, 62));
            int fullAtom6 = c4044co.A00;
            throw new C38869d(append.append(fullAtom6).toString());
        }
        throw new C38869d(A0A(381, 56, 66));
    }

    public static void A0S(C4361Hh c4361Hh, C4044CO c4044co) throws C38869d {
        c4361Hh.A0Y(8);
        int flags = c4361Hh.A08();
        int fullAtom = AbstractC4025C1.A00(flags) & 1;
        if (fullAtom == 1) {
            c4361Hh.A0Z(8);
        }
        int A0H = c4361Hh.A0H();
        if (A0H == 1) {
            int entryCount = AbstractC4025C1.A01(flags);
            c4044co.A04 += entryCount == 0 ? c4361Hh.A0M() : c4361Hh.A0N();
            return;
        }
        throw new C38869d(A0A(552, 29, 63) + A0H);
    }

    public static void A0T(C4361Hh c4361Hh, C4044CO c4044co) throws C38869d {
        A0R(c4361Hh, 0, c4044co);
    }

    public static void A0U(C4361Hh c4361Hh, C4044CO c4044co, byte[] bArr) throws C38869d {
        c4361Hh.A0Y(8);
        c4361Hh.A0c(bArr, 0, 16);
        if (!Arrays.equals(bArr, A0c)) {
            return;
        }
        A0R(c4361Hh, 16, c4044co);
    }

    public static boolean A0W(int i2) {
        return i2 == AbstractC4025C1.A0k || i2 == AbstractC4025C1.A1M || i2 == AbstractC4025C1.A0e || i2 == AbstractC4025C1.A0i || i2 == AbstractC4025C1.A17 || i2 == AbstractC4025C1.A0j || i2 == AbstractC4025C1.A1L || i2 == AbstractC4025C1.A0n || i2 == AbstractC4025C1.A0O;
    }

    public static boolean A0X(int i2) {
        if (i2 != AbstractC4025C1.A0W && i2 != AbstractC4025C1.A0d && i2 != AbstractC4025C1.A0o && i2 != AbstractC4025C1.A13 && i2 != AbstractC4025C1.A1B) {
            int i3 = AbstractC4025C1.A1I;
            if (A0Y[6].length() != 17) {
                A0Y[0] = "0bfDB";
                if (i2 != i3 && i2 != AbstractC4025C1.A1J && i2 != AbstractC4025C1.A1K && i2 != AbstractC4025C1.A1N && i2 != AbstractC4025C1.A1O && i2 != AbstractC4025C1.A0s && i2 != AbstractC4025C1.A0v) {
                    int i4 = AbstractC4025C1.A0u;
                    if (A0Y[1].length() != 5) {
                        A0Y[5] = "GM1eDi9JpLsxcWxFcWWsCjSZthCJdr4f";
                        if (i2 != i4 && i2 != AbstractC4025C1.A11 && i2 != AbstractC4025C1.A1R && i2 != AbstractC4025C1.A0y && i2 != AbstractC4025C1.A12 && i2 != AbstractC4025C1.A0P) {
                            int i5 = AbstractC4025C1.A0g;
                            if (A0Y[3].length() == 6) {
                                A0Y[7] = "Eu3";
                                if (i2 != i5 && i2 != AbstractC4025C1.A0Q) {
                                    return false;
                                }
                            }
                        }
                    }
                }
            }
            throw new RuntimeException();
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x007c, code lost:
    
        if (r2 >= r8) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x007e, code lost:
    
        r2 = r11.A7a() - r10.A00;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x008a, code lost:
    
        if (r10.A01 != com.facebook.ads.redexgen.p284X.AbstractC4025C1.A0j) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x008c, code lost:
    
        r9 = r10.A0K.size();
        r8 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0093, code lost:
    
        if (r8 >= r9) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0095, code lost:
    
        r0 = r10.A0K.valueAt(r8).A07;
        r0.A03 = r2;
        r0.A04 = r2;
        r0.A05 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00af, code lost:
    
        if (com.facebook.ads.redexgen.p284X.C5277We.A0Y[3].length() == 6) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00c0, code lost:
    
        com.facebook.ads.redexgen.p284X.C5277We.A0Y[0] = "GrBVN";
        r8 = r8 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00b1, code lost:
    
        r7 = com.facebook.ads.redexgen.p284X.C5277We.A0Y;
        r7[2] = "tKeeSnEBB5V";
        r7[4] = "1ppH9MP2kpM";
        r8 = r8 + 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x012c, code lost:
    
        if (r10.A01 != com.facebook.ads.redexgen.p284X.AbstractC4025C1.A0c) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x012e, code lost:
    
        r10.A0D = null;
        r10.A09 = r10.A07 + r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0137, code lost:
    
        if (r10.A0F != false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0139, code lost:
    
        r10.A0C.AEx(new com.facebook.ads.redexgen.p284X.C5299X0(r10.A08, r2));
        r10.A0F = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0147, code lost:
    
        r10.A02 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x014a, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x01b5, code lost:
    
        if (A0W(r10.A01) == false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0163, code lost:
    
        if (A0X(r10.A01) == false) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0165, code lost:
    
        r3 = r10.A00;
        r2 = com.facebook.ads.redexgen.p284X.C5277We.A0Y;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0177, code lost:
    
        if (r2[2].length() == r2[4].length()) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x017f, code lost:
    
        com.facebook.ads.redexgen.p284X.C5277We.A0Y[7] = "6Yw";
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0186, code lost:
    
        if (r3 != 8) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0188, code lost:
    
        r2 = r10.A07;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x018c, code lost:
    
        if (r2 > 2147483647L) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x018e, code lost:
    
        r10.A0E = new com.facebook.ads.redexgen.p284X.C4361Hh((int) r2);
        java.lang.System.arraycopy(r10.A0O.A00, 0, r10.A0E.A00, 0, 8);
        r10.A02 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x01d9, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x01ed, code lost:
    
        throw new com.facebook.ads.redexgen.p284X.C38869d(A0A(241, 49, 53));
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x01fd, code lost:
    
        throw new com.facebook.ads.redexgen.p284X.C38869d(A0A(org.objectweb.asm.Opcodes.ARRAYLENGTH, 51, 24));
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x01a8, code lost:
    
        if (r10.A07 > 2147483647L) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x01aa, code lost:
    
        r10.A0E = null;
        r10.A02 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x020c, code lost:
    
        throw new com.facebook.ads.redexgen.p284X.C38869d(A0A(479, 53, 2));
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x01b7, code lost:
    
        r5 = (r11.A7a() + r10.A07) - 8;
        r10.A0T.push(new com.facebook.ads.redexgen.p284X.C5283Wk(r10.A01, r5));
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x01d4, code lost:
    
        if (r10.A07 != r10.A00) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x01d6, code lost:
    
        A0F(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x01da, code lost:
    
        A0B();
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0159, code lost:
    
        throw new com.facebook.ads.redexgen.p284X.C38869d(A0A(2, 48, 114));
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00d4, code lost:
    
        if (r2 >= r8) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean A0Y(com.facebook.ads.redexgen.p284X.InterfaceC4004Bb r11) throws java.io.IOException, java.lang.InterruptedException {
        /*
            Method dump skipped, instructions count: 525
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.p284X.C5277We.A0Y(com.facebook.ads.redexgen.X.Bb):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x0105, code lost:
    
        if (r0 != null) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0107, code lost:
    
        r1 = r0.A06(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x010d, code lost:
    
        if (r5.A01 == 0) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x010f, code lost:
    
        r11 = r18.A0Q.A00;
        r11[0] = 0;
        r11[1] = 0;
        r11[2] = 0;
        r10 = r5.A01 + 1;
        r17 = 4 - r5.A01;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0125, code lost:
    
        if (r18.A04 >= r18.A06) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0127, code lost:
    
        r15 = r18.A05;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0135, code lost:
    
        if (com.facebook.ads.redexgen.p284X.C5277We.A0Y[1].length() == 5) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0137, code lost:
    
        r16 = com.facebook.ads.redexgen.p284X.C5277We.A0Y;
        r16[2] = "oY9Cfc6NZLH";
        r16[4] = "IHvoiGll8tT";
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0143, code lost:
    
        if (r15 != 0) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x018f, code lost:
    
        if (r18.A0G == false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0191, code lost:
    
        r18.A0P.A0W(r15);
        r19.readFully(r18.A0P.A00, r12, r18.A05);
        r7.AEr(r18.A0P, r18.A05);
        r3 = r18.A05;
        r15 = com.facebook.ads.redexgen.p284X.C4357Hd.A02(r18.A0P.A00, r18.A0P.A07());
        r18.A0P.A0Y(A0A(686, 10, 6).equals(r5.A07.A0O) ? 1 : 0);
        r18.A0P.A0X(r15);
        com.facebook.ads.redexgen.p284X.C4238Fg.A03(r1, r18.A0P, r18.A0H);
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x01dd, code lost:
    
        r18.A04 += r3;
        r18.A05 -= r3;
        r14 = 4;
        r13 = 1;
        r12 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x01ec, code lost:
    
        r3 = r7.AEq(r19, r15, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0145, code lost:
    
        r19.readFully(r11, r17, r10);
        r18.A0Q.A0Y(r12);
        r18.A05 = r18.A0Q.A0H() - r13;
        r18.A0R.A0Y(r12);
        r7.AEr(r18.A0R, r14);
        r7.AEr(r18.A0Q, r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x016a, code lost:
    
        if (r18.A0H.length <= 0) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0176, code lost:
    
        if (com.facebook.ads.redexgen.p284X.C4357Hd.A0C(r5.A07.A0O, r11[r14]) == false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0178, code lost:
    
        r0 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0179, code lost:
    
        r18.A0G = r0;
        r18.A04 += 5;
        r18.A06 += r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0188, code lost:
    
        r0 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x018a, code lost:
    
        if (r15 != 0) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0222, code lost:
    
        r10 = r6.A0I[r8];
        r3 = null;
        r10 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0229, code lost:
    
        if (r6.A0A == false) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x022b, code lost:
    
        r10 = (r10 ? 1 : 0) | 1073741824;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0230, code lost:
    
        if (r6.A08 == null) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0232, code lost:
    
        r0 = r6.A08;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0234, code lost:
    
        r3 = r0.A01;
        r10 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0254, code lost:
    
        r0 = r5.A00(r6.A07.A02);
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0236, code lost:
    
        r7.AEs(r1, r10, r18.A06, 0, r3);
        A0E(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x024a, code lost:
    
        if (r18.A0D.A08() != false) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x024c, code lost:
    
        r18.A0D = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x024f, code lost:
    
        r18.A02 = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0253, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0210, code lost:
    
        r0 = r18.A04;
        r3 = r18.A06;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0214, code lost:
    
        if (r0 >= r3) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0216, code lost:
    
        r18.A04 += r7.AEq(r19, r3 - r0, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x020c, code lost:
    
        if (r0 != null) goto L37;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean A0Z(com.facebook.ads.redexgen.p284X.InterfaceC4004Bb r19) throws java.io.IOException, java.lang.InterruptedException {
        /*
            Method dump skipped, instructions count: 605
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.p284X.C5277We.A0Z(com.facebook.ads.redexgen.X.Bb):boolean");
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4003Ba
    public final void A8e(InterfaceC4005Bc interfaceC4005Bc) {
        this.A0C = interfaceC4005Bc;
        C4042CM c4042cm = this.A0N;
        if (c4042cm != null) {
            C4036CD c4036cd = new C4036CD(interfaceC4005Bc.AFx(0, c4042cm.A03));
            c4036cd.A07(this.A0N, new C4031C7(0, 0, 0, 0));
            this.A0K.put(0, c4036cd);
            A0C();
            this.A0C.A5T();
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4003Ba
    public final int AE9(InterfaceC4004Bb interfaceC4004Bb, C4010Bh c4010Bh) throws IOException, InterruptedException {
        while (true) {
            int i2 = this.A02;
            if (A0Y[6].length() == 17) {
                throw new RuntimeException();
            }
            A0Y[6] = "Adcvl3OLLWBEEjCvRjB7l1tHvWvuGk";
            switch (i2) {
                case 0:
                    if (!A0Y(interfaceC4004Bb)) {
                        return -1;
                    }
                    break;
                case 1:
                    A0G(interfaceC4004Bb);
                    break;
                case 2:
                    A0H(interfaceC4004Bb);
                    break;
                default:
                    if (!A0Z(interfaceC4004Bb)) {
                        break;
                    } else {
                        return 0;
                    }
            }
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4003Ba
    public final void AEw(long j2, long j3) {
        int size = this.A0K.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.A0K.valueAt(i2).A04();
        }
        this.A0U.clear();
        this.A03 = 0;
        this.A0A = j3;
        this.A0T.clear();
        A0B();
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4003Ba
    public final boolean AFg(InterfaceC4004Bb interfaceC4004Bb) throws IOException, InterruptedException {
        return C4041CK.A03(interfaceC4004Bb);
    }
}
