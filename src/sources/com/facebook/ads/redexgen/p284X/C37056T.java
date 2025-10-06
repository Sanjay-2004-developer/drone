package com.facebook.ads.redexgen.p284X;

import java.util.Arrays;
import org.json.JSONObject;
import org.objectweb.asm.Opcodes;

/* renamed from: com.facebook.ads.redexgen.X.6T */
/* loaded from: assets/audience_network.dex */
public final class C37056T {
    public static int A00;
    public static int A01;
    public static int A02;
    public static int A03;
    public static int A04;
    public static int A05;
    public static int A06;
    public static int A07;
    public static byte[] A08;
    public static final String A09;

    public static String A00(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A08, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] - i4) - 62);
        }
        return new String(copyOfRange);
    }

    public static void A01() {
        A08 = new byte[]{-120, -90, -88, -83, -86, 101, -87, -82, -72, -80, 101, -85, -90, -82, -79, -70, -73, -86, 115, -63, -33, -31, -26, -29, -98, -30, -25, -15, -23, -98, -15, -13, -31, -31, -29, -15, -15, -84, -63, -33, -31, -26, -29, -98, -30, -19, -11, -20, -22, -19, -33, -30, -98, -28, -33, -25, -22, -13, -16, -29, -84, -127, -97, -95, -90, -93, 94, -90, -89, -78, 108, -72, -42, -40, -35, -38, -107, -30, -34, -24, -24, -93, -83, -80, -85, -81, -66, -79, -83, -64, -75, -62, -79, -85, -65, -75, -58, -79, -85, -82, -59, -64, -79, -65, -55, -52, -57, -53, -38, -51, -55, -36, -47, -34, -51, -57, -36, -31, -40, -51, -95, -92, -97, -90, -81, -78, -83, -95, -76, -97, -76, -71, -80, -91, 21, 24, 19, 38, 25, 37, 41, 25, 39, 40, 19, 29, 24, -79, -60, -60, -75, -67, -64, -60, -78, -80, -78, -73, -76, 24, 22, 24, 29, 26, 20, 24, 36, 35, 41, 26, 45, 41, -50, -55, -47, -44, -35, -38, -51, -57, -38, -51, -55, -37, -41, -42, 22, 26, 14, 20, 18, 11, 14, 0, 3, -2, 19, 8, 12, 4, 5, 2, -4};
    }

    static {
        A01();
        A09 = C37056T.class.getSimpleName();
        A05 = C37847x.A0o;
        A06 = C37847x.A0s;
        A02 = C37847x.A0l;
        A01 = C37847x.A0k;
        A03 = C37847x.A0m;
        A00 = C37847x.A0i;
        A04 = C37847x.A0n;
        A07 = C37847x.A0t;
    }

    public static void A02(C37537S c37537s, C36956J c36956j, int i2, String str, long j2) {
        if (!A06(c37537s)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(A00(120, 14, 2), c36956j.A01);
            jSONObject.put(A00(134, 13, 118), c36956j.A02);
            if (j2 > 0) {
                jSONObject.put(A00(Opcodes.ATHROW, 9, 97), C4581LM.A06(System.currentTimeMillis() - j2));
            }
            C37857y c37857y = new C37857y(str);
            c37857y.A05(jSONObject);
            c37857y.A03(1);
            c37537s.A07().A9N(A00(154, 5, 17), i2, c37857y);
        } catch (Throwable deLogException) {
            c37537s.A07().A3Y(deLogException);
        }
    }

    public static void A03(C37537S c37537s, C37006O c37006o, String str, int i2, String str2, Long l2, Long l3) {
        if (A06(c37537s)) {
            A05(c37537s, c37006o.A05, c37006o.A06, c37006o.A07, A00(Opcodes.INVOKEDYNAMIC, 5, 111), str, i2, str2, l2, l3, null);
        }
    }

    public static void A04(C37537S c37537s, C37046S c37046s, boolean z) {
        if (!A06(c37537s)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(A00(120, 14, 2), c37046s.A01);
            jSONObject.put(A00(134, 13, 118), c37046s.A03);
            jSONObject.put(A00(104, 16, 42), c37046s.A02);
            jSONObject.put(A00(Opcodes.IF_ICMPEQ, 13, 119), c37046s.A00);
            if (C4403IP.A1v(c37537s)) {
                jSONObject.put(A00(200, 3, 82), c37046s.A04);
            }
            String A002 = z ? A00(61, 10, 0) : A00(71, 11, 55);
            int i2 = z ? A05 : A06;
            C37857y c37857y = new C37857y(A002);
            c37857y.A05(jSONObject);
            c37857y.A03(1);
            c37537s.A07().A9N(A00(154, 5, 17), i2, c37857y);
        } catch (Throwable th) {
            c37537s.A07().A3Y(th);
        }
    }

    public static void A05(C37537S c37537s, String str, String str2, String str3, String str4, String str5, int i2, String str6, Long l2, Long l3, Integer num) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(A00(120, 14, 2), str);
            jSONObject.put(A00(134, 13, 118), str2);
            jSONObject.put(A00(104, 16, 42), str4);
            if (str6 != null) {
                jSONObject.put(A00(Opcodes.IRETURN, 14, 42), str6);
            }
            if (l2 != null) {
                jSONObject.put(A00(82, 22, 14), String.valueOf(l2));
            }
            if (l3 != null) {
                jSONObject.put(A00(Opcodes.ATHROW, 9, 97), String.valueOf(l3));
            }
            if (num != null) {
                jSONObject.put(A00(Opcodes.I2S, 7, 18), String.valueOf(num));
            }
            jSONObject.put(A00(Opcodes.IF_ICMPEQ, 13, 119), str5);
            if (C4403IP.A1v(c37537s)) {
                jSONObject.put(A00(200, 3, 82), str3);
            }
            String message = A00(19, 19, 64);
            if (i2 == A03) {
                message = A00(38, 23, 64);
            } else if (i2 == A01) {
                message = A00(0, 19, 7);
            }
            C37857y c37857y = new C37857y(message);
            c37857y.A05(jSONObject);
            c37857y.A03(1);
            c37537s.A07().A9N(A00(154, 5, 17), i2, c37857y);
        } catch (Throwable th) {
            c37537s.A07().A3Y(th);
        }
    }

    public static boolean A06(C37537S c37537s) {
        int A062;
        if (c37537s.A04().A8o()) {
            A062 = 1;
        } else {
            A062 = C4405IR.A06(c37537s);
        }
        if (A062 == 0) {
            return false;
        }
        return A062 <= 0 || c37537s.A08().A00() <= 1.0d / ((double) A062);
    }
}
