package com.facebook.ads.redexgen.p284X;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.facebook.ads.internal.protocol.AdPlacementType;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import org.objectweb.asm.Opcodes;

/* renamed from: com.facebook.ads.redexgen.X.Jg */
/* loaded from: assets/audience_network.dex */
public final class C4480Jg {
    public static byte[] A0E;
    public static String[] A0F = {"D9utVieqpHmzq", "1reJ20tywIkt8c03XFg68iFkPgUpcQh9", "1hiVgm3FzyAWthqubctijKn7iSl8t7OZ", "2MGbhVYWK6vnLzanQZMPK5FLJbU6N2Mg", "tHlP6Jv5sj70nCQXOaNATx3kiWqPf1Tp", "kSrICwDX6P2QTtBsWrInLj9wi3Ca9feR", "Z5GcmA6HHHf7tKUPWv2sbOMAsuTj15Gl", "CZogAanemwBaq"};
    public int A00;
    public C37537S A01;
    public EnumC4459JL A02;
    public C4566L7 A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public final AdPlacementType A0B;
    public final C4464JQ A0C;
    public final String A0D;

    public static String A01(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A0E, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] - i4) - 87);
        }
        return new String(copyOfRange);
    }

    public static void A02() {
        A0E = new byte[]{-69, -68, -91, -88, -61, -87, -68, -76, -87, -74, -83, -87, -78, -89, -87, -61, -72, -67, -76, -87, 18, 21, 48, 35, 22, 33, 32, 35, 37, 26, 31, 24, 48, 20, 32, 31, 23, 26, 24, 48, 29, 18, 36, 37, 48, 38, 33, 21, 18, 37, 22, 48, 37, 26, 30, 22, 10, 17, 12, 39, 17, 12, -32, -25, -30, -3, -14, -25, -21, -29, -3, -14, -19, -23, -29, -20, -29, -20, -23, -27, -18, -12, -1, -14, -27, -15, -11, -27, -13, -12, -1, -23, -28, -73, -61, -60, -60, -75, -50, -49, -41, -39, -23, -53, -50, -23, -45, -50, 11, 30, 26, 24, 7, 37, 14, 15, 20, 26, 25, -16, -19, -15, -17, -16, -4, -5, -10, -8, -13, -65, -70, -68, -73, -43, -68, -62, -73, -67, -4, 6, 18, 0, 8, -1, 7, -4, 18, -12, -9, 18, -8, 11, 3, -8, 5, -4, -8, 1, -10, -8, -14, -18, 6, -7, -20, -6, -5, -7, -16, -22, -5, -20, -21, -43, -54, -36, -35, -24, -36, -54, -33, -50, -51, -24, -43, -40, -52, -54, -43, -50, 22, 29, 21, 39, 9, 12, 27, 39, 26, 13, 25, 29, 13, 27, 28, 13, 12, -86, -90, -101, -99, -97, -89, -97, -88, -82, -71, -93, -98, -59, -63, -74, -72, -70, -62, -70, -61, -55, -44, -55, -50, -59, -70, 39, 26, 38, 42, 26, 40, 41, 52, 41, 30, 34, 26, 28, 29, 10, 12, 20, 40, 29, 27, 10, 12, 14, -49, -64, -56, -53, -57, -68, -49, -64, -38, -60, -65, 14, -1, 13, 14, 25, 7, 9, -2, -1, -30, -44, -49, -33, -45};
    }

    static {
        A02();
    }

    public C4480Jg(C37537S c37537s, String str, C4566L7 c4566l7, EnumC4459JL enumC4459JL, String str2, int i2, boolean z, boolean z2, C4464JQ c4464jq, String str3, String str4, String str5) {
        this.A01 = c37537s;
        this.A06 = str;
        this.A03 = c4566l7;
        this.A02 = enumC4459JL;
        this.A0D = str2;
        this.A00 = i2;
        this.A0A = z;
        this.A08 = z2;
        this.A0C = c4464jq;
        this.A0B = enumC4459JL.A04();
        this.A07 = str3;
        this.A05 = str4;
        this.A04 = str5;
    }

    private long A00() {
        SharedPreferences A00 = C4492Jt.A00(this.A01);
        String A01 = A01(0, 0, 83);
        String A012 = A01(Opcodes.LRETURN, 17, 50);
        String string = A00.getString(A012, A01);
        if (string == null) {
            return 0L;
        }
        String locale = Locale.getDefault().toString();
        if (A0F[5].length() != 32) {
            throw new RuntimeException();
        }
        String[] strArr = A0F;
        strArr[7] = "UbRIo10SAcnK0";
        strArr[0] = "rMKDtS17rDD7f";
        if (string.equals(locale)) {
            return C34492H.A00(this.A01.A01()).A09();
        }
        A00.edit().putString(A012, Locale.getDefault().toString()).apply();
        return 0L;
    }

    private void A03(Map<String, String> params, String str, String str2) {
        params.put(str, str2);
    }

    public final int A04() {
        return this.A00;
    }

    public final EnumC4459JL A05() {
        return this.A02;
    }

    public final C4566L7 A06() {
        return this.A03;
    }

    public final String A07() {
        return this.A06;
    }

    public final Map<String, String> A08(Map<String, String> map) {
        String A01;
        HashMap hashMap = new HashMap(map);
        A03(hashMap, A01(125, 4, 91), C367962.A00().A03());
        if (C367962.A00().A04()) {
            A01 = A01(0, 1, 52);
        } else {
            A01 = A01(1, 1, 52);
        }
        A03(hashMap, A01(129, 9, 31), A01);
        A03(hashMap, A01(93, 5, 29), String.valueOf(this.A08));
        String idfaFlag = A01(207, 12, 3);
        A03(hashMap, idfaFlag, this.A06);
        if (this.A0B != AdPlacementType.UNKNOWN) {
            A03(hashMap, A01(219, 14, 30), this.A0B.toString().toLowerCase());
        }
        C4566L7 c4566l7 = this.A03;
        if (c4566l7 != null) {
            A03(hashMap, A01(276, 5, 52), String.valueOf(c4566l7.A01()));
            A03(hashMap, A01(119, 6, 81), String.valueOf(this.A03.A00()));
        }
        EnumC4459JL enumC4459JL = this.A02;
        if (enumC4459JL != null) {
            A03(hashMap, A01(256, 11, 36), String.valueOf(enumC4459JL.A03()));
        }
        boolean z = this.A0A;
        String[] strArr = A0F;
        String idfaFlag2 = strArr[1];
        if (idfaFlag2.charAt(22) == strArr[3].charAt(22)) {
            String[] strArr2 = A0F;
            strArr2[1] = "IzDezfH0vo2hFBj3g0HaogFvU1PF9PgW";
            strArr2[3] = "07eFZyxYDfzIdCogAj5SagFmNdTPnXPY";
            if (z) {
                String A012 = A01(267, 9, 99);
                String A013 = A01(1, 1, 52);
                String[] strArr3 = A0F;
                String idfaFlag3 = strArr3[7];
                if (idfaFlag3.length() == strArr3[0].length()) {
                    A0F[5] = "fhkQkDUQCs0vTSuMh05aUEfBswduYuq5";
                    A03(hashMap, A012, A013);
                }
            }
            String str = this.A0D;
            if (str != null) {
                A03(hashMap, A01(98, 10, 51), str);
            }
            int i2 = this.A00;
            if (i2 != 0) {
                String idfaFlag4 = A01(Opcodes.ARRAYLENGTH, 17, 113);
                A03(hashMap, idfaFlag4, String.valueOf(i2));
            }
            boolean z2 = this.A09;
            if (z2) {
                String idfaFlag5 = A01(138, 22, 92);
                A03(hashMap, idfaFlag5, String.valueOf(z2));
            }
            A03(hashMap, A01(Opcodes.IF_ICMPNE, 13, 80), String.valueOf(C4591LW.A02(this.A01)));
            A03(hashMap, A01(233, 12, 126), C4581LM.A05(System.currentTimeMillis()));
            if (this.A0C.A06() && this.A0C.A04() != null) {
                A03(hashMap, A01(56, 6, 113), this.A0C.A04());
            }
            String A05 = this.A0C.A05();
            if (!TextUtils.isEmpty(A05)) {
                A03(hashMap, A01(62, 14, 71), A05);
            }
            String str2 = this.A07;
            if (str2 != null) {
                A03(hashMap, A01(245, 11, 114), str2);
            }
            A03(hashMap, A01(76, 17, 73), UUID.randomUUID().toString());
            A03(hashMap, A01(20, 36, 122), C4581LM.A06(A00()));
            String str3 = this.A05;
            if (str3 != null) {
                A03(hashMap, A01(108, 11, 111), str3);
            }
            String str4 = this.A04;
            if (str4 != null) {
                if (A0F[5].length() == 32) {
                    String[] strArr4 = A0F;
                    strArr4[1] = "oug9irQjulGDcN1zjjec1oFwPujMP8yb";
                    strArr4[3] = "P1fPvVUp9X55Q5Xl2H8DBdFxzWSw3WjN";
                    A03(hashMap, A01(2, 18, 13), str4);
                }
            }
            return hashMap;
        }
        throw new RuntimeException();
    }
}
