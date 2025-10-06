package com.facebook.ads.redexgen.X;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* renamed from: com.facebook.ads.redexgen.X.Hz, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0806Hz {
    public static byte[] A05;
    public static String[] A06 = {"BmLXPPjgF3W3yl6sHxYVjODx4Gc4ZSvN", "I4b0P0MoHEzHAP7yyYIBBQ151YdBHOwS", "TnUUZ2ELhZytD28RyaEX2mWW0X", "N95", "x88QxZ2XVEltUSPssGjwLeARzs7qYdf0", "T8gtGJunXdUSumjdX3X9mxIBVL", "lBAIpAErMYY7sFwVqjboSux", "Abd"};
    public final float A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final List<byte[]> A04;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static C0806Hz A00(C0788Hh c0788Hh) throws C05989d {
        try {
            c0788Hh.A0Z(4);
            int A0E = (c0788Hh.A0E() & 3) + 1;
            if (A0E == 3) {
                throw new IllegalStateException();
            }
            ArrayList arrayList = new ArrayList();
            int A0E2 = c0788Hh.A0E() & 31;
            for (int i2 = 0; i2 < A0E2; i2++) {
                arrayList.add(A03(c0788Hh));
            }
            int A0E3 = c0788Hh.A0E();
            for (int i3 = 0; i3 < A0E3; i3++) {
                arrayList.add(A03(c0788Hh));
            }
            int i4 = -1;
            int i5 = -1;
            float f2 = 1.0f;
            if (A0E2 > 0) {
                C0783Hc A062 = C0784Hd.A06((byte[]) arrayList.get(0), A0E, ((byte[]) arrayList.get(0)).length);
                i4 = A062.A06;
                i5 = A062.A02;
                f2 = A062.A00;
            } else {
                String[] strArr = A06;
                if (strArr[3].length() != strArr[7].length()) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A06;
                strArr2[2] = "uBIRbiuvHYy0oHv2RJvgJqXQ4A";
                strArr2[5] = "sPpQgCzWXqIb9lVIC566YsDxxs";
            }
            return new C0806Hz(arrayList, A0E, i4, i5, f2);
        } catch (ArrayIndexOutOfBoundsException e2) {
            throw new C05989d(A01(0, 24, 65), e2);
        }
    }

    public static String A01(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A05, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] - i4) - 108);
        }
        return new String(copyOfRange);
    }

    public static void A02() {
        A05 = new byte[]{-14, 31, 31, 28, 31, -51, 29, 14, 31, 32, 22, 27, 20, -51, -18, 3, -16, -51, 16, 28, 27, 19, 22, 20};
    }

    static {
        A02();
    }

    public C0806Hz(List<byte[]> initializationData, int i2, int i3, int i4, float f2) {
        this.A04 = initializationData;
        this.A02 = i2;
        this.A03 = i3;
        this.A01 = i4;
        this.A00 = f2;
    }

    public static byte[] A03(C0788Hh c0788Hh) {
        int A0I = c0788Hh.A0I();
        int offset = c0788Hh.A06();
        c0788Hh.A0Z(A0I);
        return HM.A08(c0788Hh.A00, offset, A0I);
    }
}
