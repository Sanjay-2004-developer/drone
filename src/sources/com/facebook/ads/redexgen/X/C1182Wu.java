package com.facebook.ads.redexgen.X;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.facebook.ads.redexgen.X.Wu, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C1182Wu extends AbstractC0657Bo {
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

    public C1182Wu() {
        super(null);
        this.A00 = C.TIME_UNSET;
    }

    public static int A00(C0788Hh c0788Hh) {
        return c0788Hh.A0E();
    }

    public static Boolean A01(C0788Hh c0788Hh) {
        return Boolean.valueOf(c0788Hh.A0E() == 1);
    }

    public static Double A02(C0788Hh c0788Hh) {
        return Double.valueOf(Double.longBitsToDouble(c0788Hh.A0L()));
    }

    public static Object A03(C0788Hh c0788Hh, int i2) {
        switch (i2) {
            case 0:
                return A02(c0788Hh);
            case 1:
                return A01(c0788Hh);
            case 2:
                return A05(c0788Hh);
            case 3:
                return A09(c0788Hh);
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
                HashMap<String, Object> A08 = A08(c0788Hh);
                String[] strArr2 = A02;
                if (strArr2[0].length() == strArr2[6].length()) {
                    String[] strArr3 = A02;
                    strArr3[0] = "AtnlLuJZPUjXwht";
                    strArr3[6] = "kJYayAh32s2xp3N";
                    return A08;
                }
                break;
            case 10:
                return A06(c0788Hh);
            case 11:
                return A07(c0788Hh);
        }
        throw new RuntimeException();
    }

    public static String A05(C0788Hh c0788Hh) {
        int A0I = c0788Hh.A0I();
        int A06 = c0788Hh.A06();
        c0788Hh.A0Z(A0I);
        return new String(c0788Hh.A00, A06, A0I);
    }

    public static ArrayList<Object> A06(C0788Hh c0788Hh) {
        int A0H = c0788Hh.A0H();
        ArrayList<Object> arrayList = new ArrayList<>(A0H);
        for (int i2 = 0; i2 < A0H; i2++) {
            int count = A00(c0788Hh);
            arrayList.add(A03(c0788Hh, count));
        }
        return arrayList;
    }

    public static Date A07(C0788Hh c0788Hh) {
        Date date = new Date((long) A02(c0788Hh).doubleValue());
        c0788Hh.A0Z(2);
        return date;
    }

    public static HashMap<String, Object> A08(C0788Hh c0788Hh) {
        int A0H = c0788Hh.A0H();
        HashMap<String, Object> hashMap = new HashMap<>(A0H);
        for (int i2 = 0; i2 < A0H; i2++) {
            String A05 = A05(c0788Hh);
            int count = A00(c0788Hh);
            hashMap.put(A05, A03(c0788Hh, count));
        }
        return hashMap;
    }

    public static HashMap<String, Object> A09(C0788Hh c0788Hh) {
        HashMap<String, Object> hashMap = new HashMap<>();
        while (true) {
            String A05 = A05(c0788Hh);
            int A00 = A00(c0788Hh);
            if (A00 == 9) {
                return hashMap;
            }
            hashMap.put(A05, A03(c0788Hh, A00));
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0657Bo
    public final void A0B(C0788Hh c0788Hh, long j2) throws C05989d {
        if (A00(c0788Hh) == 2) {
            if (!A04(8, 10, 119).equals(A05(c0788Hh)) || A00(c0788Hh) != 8) {
                return;
            }
            Map<String, Object> metadata = A08(c0788Hh);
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
        throw new C05989d();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0657Bo
    public final boolean A0C(C0788Hh c0788Hh) {
        return true;
    }

    public final long A0D() {
        return this.A00;
    }
}
