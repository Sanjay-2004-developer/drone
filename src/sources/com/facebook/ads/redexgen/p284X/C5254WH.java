package com.facebook.ads.redexgen.p284X;

import android.util.Log;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* renamed from: com.facebook.ads.redexgen.X.WH */
/* loaded from: assets/audience_network.dex */
public final class C5254WH implements InterfaceC4060Cg {
    public static byte[] A0E;
    public static String[] A0F = {"NvpEV7R7ZS5uNQ5TFb57EvhjwIZCTQku", "DdUDSiCrGQUoEviiVingxcQFfwNbDa", "hetlnsRY2wqGSQpiRITV", "h6jp2Z", "H3YUjFwBN5I", "HDGGogJPAHFPfOUxVzLcmHcfpTDLo", "fvYnB4Gz7ZvwaQ8Y4EtF6ZMgsdzNJKEV", "DcduA0DmY9P8nwkm6XpLf73k0ckt"};
    public long A00;
    public long A01;
    public InterfaceC4015Bm A02;
    public C4065Cl A03;
    public String A04;
    public boolean A05;
    public final C4069Cp A0B;
    public final boolean[] A0D = new boolean[3];
    public final C4066Cm A0A = new C4066Cm(32, 128);
    public final C4066Cm A08 = new C4066Cm(33, 128);
    public final C4066Cm A06 = new C4066Cm(34, 128);
    public final C4066Cm A07 = new C4066Cm(39, 128);
    public final C4066Cm A09 = new C4066Cm(40, 128);
    public final C4361Hh A0C = new C4361Hh();

    public static String A01(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A0E, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] ^ i4) ^ 41);
        }
        return new String(copyOfRange);
    }

    public static void A02() {
        String[] strArr = A0F;
        if (strArr[4].length() == strArr[2].length()) {
            throw new RuntimeException();
        }
        A0F[3] = "YNSDJ1";
        A0E = new byte[]{121, 3, 7, 4, 99, 84, 80, 85, 84, 67, 126, 69, 78, 83, 91, 78, 72, 95, 78, 79, 11, 74, 88, 91, 78, 72, 95, 116, 89, 74, 95, 66, 68, 116, 66, 79, 72, 11, 93, 74, 71, 94, 78, 17, 11, 78, 81, 92, 93, 87, 23, 80, 93, 78, 91};
    }

    static {
        A02();
    }

    public C5254WH(C4069Cp c4069Cp) {
        this.A0B = c4069Cp;
    }

    public static Format A00(String str, C4066Cm c4066Cm, C4066Cm c4066Cm2, C4066Cm c4066Cm3) {
        byte[] bArr = new byte[c4066Cm.A00 + c4066Cm2.A00 + c4066Cm3.A00];
        System.arraycopy(c4066Cm.A01, 0, bArr, 0, c4066Cm.A00);
        System.arraycopy(c4066Cm2.A01, 0, bArr, c4066Cm.A00, c4066Cm2.A00);
        System.arraycopy(c4066Cm3.A01, 0, bArr, c4066Cm.A00 + c4066Cm2.A00, c4066Cm3.A00);
        C4362Hi c4362Hi = new C4362Hi(c4066Cm2.A01, 0, c4066Cm2.A00);
        c4362Hi.A07(44);
        int i2 = c4362Hi.A05(3);
        c4362Hi.A06();
        c4362Hi.A07(88);
        c4362Hi.A07(8);
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            if (c4362Hi.A0A()) {
                i3 += 89;
            }
            if (c4362Hi.A0A()) {
                i3 += 8;
            }
        }
        c4362Hi.A07(i3);
        if (i2 > 0) {
            c4362Hi.A07((8 - i2) * 2);
        }
        c4362Hi.A04();
        int chromaFormatIdc = c4362Hi.A04();
        if (chromaFormatIdc == 3) {
            c4362Hi.A06();
        }
        int picHeightInLumaSamples = c4362Hi.A04();
        int confWinLeftOffset = c4362Hi.A04();
        if (A0F[1].length() == 12) {
            throw new RuntimeException();
        }
        String[] strArr = A0F;
        strArr[4] = "a8PzOvYW3xW";
        strArr[2] = "i4yWj6LgSPQERWLdQfta";
        if (c4362Hi.A0A()) {
            int toSkip = c4362Hi.A04();
            int A04 = c4362Hi.A04();
            int subHeightC = c4362Hi.A04();
            int A042 = c4362Hi.A04();
            picHeightInLumaSamples -= (toSkip + A04) * ((chromaFormatIdc == 1 || chromaFormatIdc == 2) ? 2 : 1);
            confWinLeftOffset -= (subHeightC + A042) * (chromaFormatIdc == 1 ? 2 : 1);
        }
        c4362Hi.A04();
        c4362Hi.A04();
        int A043 = c4362Hi.A04();
        for (int i5 = c4362Hi.A0A() ? 0 : i2; i5 <= i2; i5++) {
            c4362Hi.A04();
            c4362Hi.A04();
            c4362Hi.A04();
        }
        c4362Hi.A04();
        c4362Hi.A04();
        c4362Hi.A04();
        c4362Hi.A04();
        c4362Hi.A04();
        c4362Hi.A04();
        if (c4362Hi.A0A() && c4362Hi.A0A()) {
            A05(c4362Hi);
        }
        c4362Hi.A07(2);
        if (c4362Hi.A0A()) {
            c4362Hi.A07(8);
            c4362Hi.A04();
            c4362Hi.A04();
            c4362Hi.A06();
        }
        A06(c4362Hi);
        if (c4362Hi.A0A()) {
            for (int i6 = 0; i6 < c4362Hi.A04(); i6++) {
                c4362Hi.A07(A043 + 4 + 1);
            }
        }
        c4362Hi.A07(2);
        float f2 = 1.0f;
        if (c4362Hi.A0A() && c4362Hi.A0A()) {
            int log2MaxPicOrderCntLsbMinus4 = c4362Hi.A05(8);
            if (log2MaxPicOrderCntLsbMinus4 == 255) {
                int A05 = c4362Hi.A05(16);
                int A052 = c4362Hi.A05(16);
                if (A05 != 0 && A052 != 0) {
                    f2 = A05 / A052;
                }
            } else {
                float[] fArr = C4357Hd.A04;
                String[] strArr2 = A0F;
                if (strArr2[4].length() == strArr2[2].length()) {
                    throw new RuntimeException();
                }
                String[] strArr3 = A0F;
                strArr3[4] = "Mq8kmMTSiz0";
                strArr3[2] = "TBAE07oWZ5Khy7farxDr";
                if (log2MaxPicOrderCntLsbMinus4 < fArr.length) {
                    f2 = C4357Hd.A04[log2MaxPicOrderCntLsbMinus4];
                } else {
                    Log.w(A01(0, 10, 24), A01(10, 35, 2) + log2MaxPicOrderCntLsbMinus4);
                }
            }
        }
        String A01 = A01(45, 10, 17);
        List singletonList = Collections.singletonList(bArr);
        if (A0F[3].length() != 6) {
            String[] strArr4 = A0F;
            strArr4[7] = "REKIidOCsv4ptzsgivtfnGOww6JG";
            strArr4[5] = "T94vPaWVm7jdMSWQElc8luWGTOlSo";
            return Format.A03(str, A01, null, -1, -1, picHeightInLumaSamples, confWinLeftOffset, -1.0f, singletonList, -1, f2, null);
        }
        String[] strArr5 = A0F;
        strArr5[7] = "W2GdBlThEFkhmpYhDIzNH9YY1BaI";
        strArr5[5] = "0yDCfDeoWht2juYgXJKTHBbNY9ana";
        return Format.A03(str, A01, null, -1, -1, picHeightInLumaSamples, confWinLeftOffset, -1.0f, singletonList, -1, f2, null);
    }

    private void A03(long j2, int i2, int i3, long j3) {
        if (this.A05) {
            this.A03.A02(j2, i2);
        } else {
            this.A0A.A04(i3);
            this.A08.A04(i3);
            this.A06.A04(i3);
            if (this.A0A.A03() && this.A08.A03() && this.A06.A03()) {
                this.A02.A5j(A00(this.A04, this.A0A, this.A08, this.A06));
                this.A05 = true;
            }
        }
        if (this.A07.A04(i3)) {
            C4066Cm c4066Cm = this.A07;
            if (A0F[1].length() == 12) {
                throw new RuntimeException();
            }
            A0F[3] = "Yba7mj";
            this.A0C.A0b(this.A07.A01, C4357Hd.A02(c4066Cm.A01, this.A07.A00));
            this.A0C.A0Z(5);
            this.A0B.A02(j3, this.A0C);
        }
        if (this.A09.A04(i3)) {
            this.A0C.A0b(this.A09.A01, C4357Hd.A02(this.A09.A01, this.A09.A00));
            this.A0C.A0Z(5);
            this.A0B.A02(j3, this.A0C);
        }
    }

    private void A04(long j2, int i2, int i3, long j3) {
        if (this.A05) {
            this.A03.A03(j2, i2, i3, j3);
        } else {
            this.A0A.A01(i3);
            this.A08.A01(i3);
            this.A06.A01(i3);
        }
        this.A07.A01(i3);
        this.A09.A01(i3);
    }

    public static void A05(C4362Hi c4362Hi) {
        for (int i2 = 0; i2 < 4; i2++) {
            int i3 = 0;
            while (i3 < 6) {
                int matrixId = 1;
                if (!c4362Hi.A0A()) {
                    c4362Hi.A04();
                } else {
                    int sizeId = i2 << 1;
                    int min = Math.min(64, 1 << (sizeId + 4));
                    if (i2 > 1) {
                        c4362Hi.A03();
                    }
                    for (int sizeId2 = 0; sizeId2 < min; sizeId2++) {
                        c4362Hi.A03();
                    }
                }
                if (i2 == 3) {
                    matrixId = 3;
                }
                i3 += matrixId;
            }
        }
    }

    public static void A06(C4362Hi c4362Hi) {
        int A04 = c4362Hi.A04();
        boolean z = false;
        int numNegativePics = 0;
        for (int stRpsIdx = 0; stRpsIdx < A04; stRpsIdx++) {
            if (stRpsIdx != 0) {
                z = c4362Hi.A0A();
            }
            if (z) {
                c4362Hi.A06();
                c4362Hi.A04();
                for (int i2 = 0; i2 <= numNegativePics; i2++) {
                    if (c4362Hi.A0A()) {
                        c4362Hi.A06();
                    }
                }
            } else {
                int previousNumDeltaPocs = c4362Hi.A04();
                int A042 = c4362Hi.A04();
                numNegativePics = previousNumDeltaPocs + A042;
                for (int numShortTermRefPicSets = 0; numShortTermRefPicSets < previousNumDeltaPocs; numShortTermRefPicSets++) {
                    c4362Hi.A04();
                    c4362Hi.A06();
                }
                for (int numShortTermRefPicSets2 = 0; numShortTermRefPicSets2 < A042; numShortTermRefPicSets2++) {
                    c4362Hi.A04();
                    c4362Hi.A06();
                }
            }
        }
    }

    private void A07(byte[] bArr, int i2, int i3) {
        if (this.A05) {
            this.A03.A04(bArr, i2, i3);
        } else {
            this.A0A.A02(bArr, i2, i3);
            this.A08.A02(bArr, i2, i3);
            this.A06.A02(bArr, i2, i3);
        }
        this.A07.A02(bArr, i2, i3);
        this.A09.A02(bArr, i2, i3);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4060Cg
    public final void A4O(C4361Hh c4361Hh) {
        while (true) {
            int A04 = c4361Hh.A04();
            if (A0F[1].length() == 12) {
                throw new RuntimeException();
            }
            String[] strArr = A0F;
            strArr[0] = "AvzYB124iDQiX3hdxqfkLksaQ25q0Ga1";
            strArr[6] = "Nv2bR4D3VQ28suo5ivBlL2099SuCEJEb";
            if (A04 > 0) {
                int A06 = c4361Hh.A06();
                int A07 = c4361Hh.A07();
                byte[] bArr = c4361Hh.A00;
                long j2 = this.A01;
                int offset = c4361Hh.A04();
                this.A01 = j2 + offset;
                InterfaceC4015Bm interfaceC4015Bm = this.A02;
                int offset2 = c4361Hh.A04();
                interfaceC4015Bm.AEr(c4361Hh, offset2);
                while (A06 < A07) {
                    int A042 = C4357Hd.A04(bArr, A06, A07, this.A0D);
                    if (A042 == A07) {
                        A07(bArr, A06, A07);
                        return;
                    }
                    int bytesWrittenPastPosition = C4357Hd.A00(bArr, A042);
                    int i2 = A042 - A06;
                    if (i2 > 0) {
                        A07(bArr, A06, A042);
                    }
                    int i3 = A07 - A042;
                    long j3 = this.A01 - i3;
                    int offset3 = i2 < 0 ? -i2 : 0;
                    A03(j3, i3, offset3, this.A00);
                    long absolutePosition = this.A00;
                    A04(j3, i3, bytesWrittenPastPosition, absolutePosition);
                    A06 = A042 + 3;
                }
            } else {
                return;
            }
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4060Cg
    public final void A4l(InterfaceC4005Bc interfaceC4005Bc, C4073Cu c4073Cu) {
        c4073Cu.A05();
        this.A04 = c4073Cu.A04();
        InterfaceC4015Bm AFx = interfaceC4005Bc.AFx(c4073Cu.A03(), 2);
        this.A02 = AFx;
        this.A03 = new C4065Cl(AFx);
        this.A0B.A03(interfaceC4005Bc, c4073Cu);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4060Cg
    public final void ADi() {
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4060Cg
    public final void ADj(long j2, boolean z) {
        this.A00 = j2;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4060Cg
    public final void AEv() {
        C4357Hd.A0B(this.A0D);
        this.A0A.A00();
        this.A08.A00();
        this.A06.A00();
        this.A07.A00();
        this.A09.A00();
        this.A03.A01();
        this.A01 = 0L;
    }
}
