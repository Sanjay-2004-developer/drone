package com.facebook.ads.redexgen.p284X;

import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.facebook.ads.redexgen.X.Wu */
/* loaded from: assets/audience_network.dex */
public final class C5293Wu extends AbstractC4016Bo {
    public static byte[] A01;
    public static String[] A02 = {"lkUmj0P9ANZweJy", "AYR", "2bCiSP20yUx8Jjv69HyX94pfkMFX1Tn5", "GuptQSCxLEDTiFK9bPX0ljmbSmBcx9xx", "QILfBos", "yeLNYaj", "n8HrTtIUehfoTgx", "xV0sp6lxPyztL8QZzt7llBh4QSI4V12v"};
    public long A00;

    public static String A04(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A01, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            byte b2 = (byte) ((copyOfRange[i5] - i4) - 31);
            String[] strArr = A02;
            if (strArr[3].charAt(7) != strArr[7].charAt(7)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A02;
            strArr2[3] = "WF1W4nbxyUcfRBlDsHDD1CgmrC98ElX3";
            strArr2[7] = "aIs3tFZxis4srcfFD6vTbXobqrKXyR4d";
            copyOfRange[i5] = b2;
        }
        return new String(copyOfRange);
    }

    public static void A0A() {
        A01 = new byte[]{-40, -23, -26, -43, -24, -35, -29, -30, 5, 4, -29, -5, 10, -9, -38, -9, 10, -9};
    }

    static {
        A0A();
    }

    public C5293Wu() {
        super(null);
        this.A00 = C7963C.TIME_UNSET;
    }

    public static int A00(C4361Hh c4361Hh) {
        return c4361Hh.A0E();
    }

    public static Boolean A01(C4361Hh c4361Hh) {
        return Boolean.valueOf(c4361Hh.A0E() == 1);
    }

    public static Double A02(C4361Hh c4361Hh) {
        return Double.valueOf(Double.longBitsToDouble(c4361Hh.A0L()));
    }

    public static Object A03(C4361Hh c4361Hh, int i2) {
        switch (i2) {
            case 0:
                return A02(c4361Hh);
            case 1:
                return A01(c4361Hh);
            case 2:
                return A05(c4361Hh);
            case 3:
                return A09(c4361Hh);
            case 4:
            case 5:
            case 6:
            case 7:
            case 9:
            default:
                String[] strArr = A02;
                if (strArr[3].charAt(7) == strArr[7].charAt(7)) {
                    A02[2] = "Zl5TZ6M60aHBYOe9FM2F5W6f579JKUNd";
                    return null;
                }
                break;
            case 8:
                HashMap<String, Object> A08 = A08(c4361Hh);
                String[] strArr2 = A02;
                if (strArr2[0].length() == strArr2[6].length()) {
                    String[] strArr3 = A02;
                    strArr3[0] = "AtnlLuJZPUjXwht";
                    strArr3[6] = "kJYayAh32s2xp3N";
                    return A08;
                }
                break;
            case 10:
                return A06(c4361Hh);
            case 11:
                return A07(c4361Hh);
        }
        throw new RuntimeException();
    }

    public static String A05(C4361Hh c4361Hh) {
        int A0I = c4361Hh.A0I();
        int A06 = c4361Hh.A06();
        c4361Hh.A0Z(A0I);
        return new String(c4361Hh.A00, A06, A0I);
    }

    public static ArrayList<Object> A06(C4361Hh c4361Hh) {
        int A0H = c4361Hh.A0H();
        ArrayList<Object> arrayList = new ArrayList<>(A0H);
        for (int i2 = 0; i2 < A0H; i2++) {
            int count = A00(c4361Hh);
            arrayList.add(A03(c4361Hh, count));
        }
        return arrayList;
    }

    public static Date A07(C4361Hh c4361Hh) {
        Date date = new Date((long) A02(c4361Hh).doubleValue());
        c4361Hh.A0Z(2);
        return date;
    }

    public static HashMap<String, Object> A08(C4361Hh c4361Hh) {
        int A0H = c4361Hh.A0H();
        HashMap<String, Object> hashMap = new HashMap<>(A0H);
        for (int i2 = 0; i2 < A0H; i2++) {
            String A05 = A05(c4361Hh);
            int count = A00(c4361Hh);
            hashMap.put(A05, A03(c4361Hh, count));
        }
        return hashMap;
    }

    public static HashMap<String, Object> A09(C4361Hh c4361Hh) {
        HashMap<String, Object> hashMap = new HashMap<>();
        while (true) {
            String A05 = A05(c4361Hh);
            int A00 = A00(c4361Hh);
            if (A00 == 9) {
                return hashMap;
            }
            hashMap.put(A05, A03(c4361Hh, A00));
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC4016Bo
    public final void A0B(C4361Hh c4361Hh, long j2) throws C38869d {
        if (A00(c4361Hh) == 2) {
            if (!A04(8, 10, 119).equals(A05(c4361Hh)) || A00(c4361Hh) != 8) {
                return;
            }
            Map<String, Object> metadata = A08(c4361Hh);
            String name = A04(0, 8, 85);
            if (metadata.containsKey(name)) {
                double durationSeconds = ((Double) metadata.get(name)).doubleValue();
                if (durationSeconds > 0.0d) {
                    this.A00 = (long) (1000000.0d * durationSeconds);
                    return;
                }
                return;
            }
            return;
        }
        throw new C38869d();
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC4016Bo
    public final boolean A0C(C4361Hh c4361Hh) {
        return true;
    }

    public final long A0D() {
        return this.A00;
    }
}
