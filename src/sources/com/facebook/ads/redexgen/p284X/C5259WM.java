package com.facebook.ads.redexgen.p284X;

import android.util.SparseArray;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import okio.Utf8;

/* renamed from: com.facebook.ads.redexgen.X.WM */
/* loaded from: assets/audience_network.dex */
public final class C5259WM implements InterfaceC4072Ct {
    public static byte[] A02;
    public static String[] A03 = {"W3zpeZwD9Fi1kBaR", "uMdULlbYt84VxY86rM0TiEJbhaqKcXZ1", "Usin4k2UYlEJmIUoIPMyl4MixoDpG9ii", "hBZpg4XSGRsBFeFqV0aqL6EoVOREEldE", "UimonN4w5kzXtUMO8SJw69s6gFNeuD2Z", "uuKAqm4Yer5CcRyJ", "zRTcmdaM3Tn4RRVoPrSr5tVrwuK6PMWw", "taTU185R1PVUiY2ntZzDAqagtcVNoAEE"};
    public final int A00;
    public final List<Format> A01;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    private C4069Cp A00(C4071Cs c4071Cs) {
        String A01;
        int i2;
        if (A03(32)) {
            return new C4069Cp(this.A01);
        }
        C4361Hh c4361Hh = new C4361Hh(c4071Cs.A03);
        List<Format> list = this.A01;
        while (c4361Hh.A04() > 0) {
            int A0E = c4361Hh.A0E();
            int A06 = c4361Hh.A06() + c4361Hh.A0E();
            if (A0E == 134) {
                list = new ArrayList<>();
                int A0E2 = c4361Hh.A0E() & 31;
                for (int i3 = 0; i3 < A0E2; i3++) {
                    String A0S = c4361Hh.A0S(3);
                    int A0E3 = c4361Hh.A0E();
                    if ((A0E3 & 128) != 0) {
                        A01 = A01(19, 19, 101);
                        i2 = A0E3 & 63;
                    } else {
                        A01 = A01(0, 19, 66);
                        i2 = 1;
                    }
                    list.add(Format.A08(null, A01, null, -1, 0, A0S, i2, null));
                    c4361Hh.A0Z(2);
                }
            }
            c4361Hh.A0Y(A06);
        }
        return new C4069Cp(list);
    }

    public static String A01(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A02, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] ^ i4) ^ 51);
        }
        return new String(copyOfRange);
    }

    public static void A02() {
        A02 = new byte[]{16, 1, 1, 29, 24, 18, 16, 5, 24, 30, 31, 94, 18, 20, 16, 92, 71, 65, 73, 55, 38, 38, 58, Utf8.REPLACEMENT_BYTE, 53, 55, 34, Utf8.REPLACEMENT_BYTE, 57, 56, 121, 53, 51, 55, 123, 97, 102, 110};
    }

    static {
        A02();
    }

    public C5259WM() {
        this(0);
    }

    public C5259WM(int i2) {
        this(i2, Collections.emptyList());
    }

    public C5259WM(int i2, List<Format> list) {
        this.A00 = i2;
        if (!A03(32) && list.isEmpty()) {
            list = Collections.singletonList(Format.A00(null, A01(0, 19, 66), 0, null));
        }
        this.A01 = list;
    }

    private boolean A03(int i2) {
        return (this.A00 & i2) != 0;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4072Ct
    public final SparseArray<InterfaceC4074Cv> A4a() {
        return new SparseArray<>();
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4072Ct
    public final InterfaceC4074Cv A4f(int i2, C4071Cs c4071Cs) {
        switch (i2) {
            case 2:
                return new C5250WD(new C5256WJ());
            case 3:
            case 4:
                return new C5250WD(new C5251WE(c4071Cs.A01));
            case 15:
                if (A03(2)) {
                    return null;
                }
                return new C5250WD(new C5260WN(false, c4071Cs.A01));
            case 17:
                boolean A032 = A03(2);
                String[] strArr = A03;
                if (strArr[4].charAt(2) == strArr[3].charAt(2)) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A03;
                strArr2[2] = "Zsc3HcoanD4hgKlowrimr1mcCeCJ4aqm";
                strArr2[6] = "fbfbpCk06enibsJo0cAFVF7ae3oKLvDz";
                if (A032) {
                    return null;
                }
                return new C5250WD(new C5252WF(c4071Cs.A01));
            case 21:
                return new C5250WD(new C5253WG());
            case 27:
                boolean A033 = A03(4);
                String[] strArr3 = A03;
                if (strArr3[7].charAt(13) != strArr3[1].charAt(13)) {
                    throw new RuntimeException();
                }
                String[] strArr4 = A03;
                strArr4[2] = "MnHqmUaQQZIE89AoLzdx0BMakHNAXRZh";
                strArr4[6] = "UBVzW5fdc0gZ9W3oa8if0wBLwl14wyCB";
                if (A033) {
                    return null;
                }
                return new C5250WD(new C5255WI(A00(c4071Cs), A03(1), A03(8)));
            case 36:
                return new C5250WD(new C5254WH(A00(c4071Cs)));
            case 89:
                return new C5250WD(new C5257WK(c4071Cs.A02));
            case 129:
            case 135:
                return new C5250WD(new C5263WQ(c4071Cs.A01));
            case 130:
            case 138:
                return new C5250WD(new C5258WL(c4071Cs.A01));
            case 134:
                if (A03(16)) {
                    return null;
                }
                return new C5247WA(new C5246W9());
            default:
                return null;
        }
    }
}
