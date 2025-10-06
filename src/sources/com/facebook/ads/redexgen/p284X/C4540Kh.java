package com.facebook.ads.redexgen.p284X;

import com.facebook.ads.AdSize;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.facebook.ads.redexgen.X.Kh */
/* loaded from: assets/audience_network.dex */
public final class C4540Kh {
    public static byte[] A00;
    public static String[] A01 = {"gFe3mTVqEc", "o3XICwck3thy8t5khkuFfgIyTYcE10rb", "CXZamXhEArpjjLRWzP01hTJHhdHKIPhL", "oFEH5ENhqq8Jzm18l75xaKQx7AXJNwzV", "R1QKRY6v8stJjzPTGoE1sFm3d511QSKK", "fRlItu1oZcW1vgjv2TfsauDW1x1gg146", "rMZj8KW6uJSswCV0wJ61u4oJuHgPLcpr", "VRcOG4k1oxgWu574CIBxVkEWQ"};
    public static final Map<EnumC4457JJ, EnumC4459JL> A02;

    public static String A06(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A00, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] ^ i4) ^ 25);
        }
        return new String(copyOfRange);
    }

    public static void A07() {
        A00 = new byte[]{125, 95, 80, 25, 74, 30, 93, 76, 91, 95, 74, 91, 30, Byte.MAX_VALUE, 90, 109, 87, 68, 91, 30, 75, 77, 87, 80, 89, 30, 74, 86, 87, 77, 30, 73, 87, 90, 74, 86, 30, 95, 80, 90, 30, 86, 91, 87, 89, 86, 74, 16, 115, 72, 77, 72, 73, 81, 72, 6, 103, 66, 117, 79, 92, 67, 6, 82, 95, 86, 67, 8};
    }

    static {
        A07();
        HashMap hashMap = new HashMap();
        A02 = hashMap;
        hashMap.put(EnumC4457JJ.A08, EnumC4459JL.A0C);
        hashMap.put(EnumC4457JJ.A06, EnumC4459JL.A0E);
        hashMap.put(EnumC4457JJ.A05, EnumC4459JL.A0D);
    }

    public static AdSize A00(EnumC4457JJ enumC4457JJ) {
        return AdSize.fromWidthAndHeight(enumC4457JJ.A03(), enumC4457JJ.A02());
    }

    public static AdSize A01(EnumC4459JL enumC4459JL) {
        for (Map.Entry<EnumC4457JJ, EnumC4459JL> entry : A02.entrySet()) {
            if (entry.getValue() == enumC4459JL) {
                return A00(entry.getKey());
            }
        }
        AdSize adSize = AdSize.BANNER_320_50;
        if (A01[2].charAt(13) != 'L') {
            throw new RuntimeException();
        }
        String[] strArr = A01;
        strArr[3] = "8yxIcOBY3dyXYw8tx9RnPYEelWv3PiEU";
        strArr[5] = "RuT7gwLbx9UlwnZGushHq4GsGVsr9kdh";
        return adSize;
    }

    public static EnumC4457JJ A02(int i2) {
        switch (i2) {
            case 4:
                return EnumC4457JJ.A04;
            case 5:
                return EnumC4457JJ.A05;
            case 6:
                return EnumC4457JJ.A06;
            case 7:
                return EnumC4457JJ.A08;
            case 100:
                return EnumC4457JJ.A07;
            default:
                throw new IllegalArgumentException(A06(48, 20, 63));
        }
    }

    public static EnumC4457JJ A03(int i2, int i3) {
        if (EnumC4457JJ.A07.A02() == i3 && EnumC4457JJ.A07.A03() == i2) {
            EnumC4457JJ enumC4457JJ = EnumC4457JJ.A07;
            if (A01[2].charAt(13) != 'L') {
                throw new RuntimeException();
            }
            String[] strArr = A01;
            strArr[4] = "oPyqycdUDaMLkpnFUSD1lOVVut5Ak4ux";
            strArr[6] = "t44MnsVi8idfM7jbHI01veBsrnLqKP4H";
            return enumC4457JJ;
        }
        if (EnumC4457JJ.A04.A02() == i3 && EnumC4457JJ.A04.A03() == i2) {
            return EnumC4457JJ.A04;
        }
        if (EnumC4457JJ.A05.A02() == i3 && EnumC4457JJ.A05.A03() == i2) {
            EnumC4457JJ enumC4457JJ2 = EnumC4457JJ.A05;
            if (A01[1].charAt(1) == 'd') {
                throw new RuntimeException();
            }
            String[] strArr2 = A01;
            strArr2[4] = "zTuOoFSTcjvo6siKnZ91TQqR6FN8Kxgy";
            strArr2[6] = "bIxUq8CGRMwo1zGvdui1T5X5wsDAfXTH";
            return enumC4457JJ2;
        }
        if (EnumC4457JJ.A06.A02() == i3 && EnumC4457JJ.A06.A03() == i2) {
            return EnumC4457JJ.A06;
        }
        if (EnumC4457JJ.A08.A02() == i3 && EnumC4457JJ.A08.A03() == i2) {
            return EnumC4457JJ.A08;
        }
        throw new IllegalArgumentException(A06(0, 48, 39));
    }

    public static EnumC4457JJ A04(AdSize adSize) {
        return A03(adSize.getWidth(), adSize.getHeight());
    }

    public static EnumC4459JL A05(EnumC4457JJ enumC4457JJ) {
        EnumC4459JL adTemplate = A02.get(enumC4457JJ);
        if (adTemplate == null) {
            EnumC4459JL enumC4459JL = EnumC4459JL.A0F;
            if (A01[1].charAt(1) == 'd') {
                throw new RuntimeException();
            }
            String[] strArr = A01;
            strArr[3] = "UG6JCyDXDBzWMb76AfK0hQ3l3bgkgswO";
            strArr[5] = "9YhmwLNWXnVy8pTRO5fFllqJZ4ALiPvn";
            return enumC4459JL;
        }
        return adTemplate;
    }
}
