package com.facebook.ads.redexgen.p284X;

import android.util.Log;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.D2 */
/* loaded from: assets/audience_network.dex */
public final class C4080D2 implements InterfaceC5285Wm {
    public static byte[] A05;
    public static String[] A06 = {"ilqNaxLa84KwPxLclQkuXaDAjXKjVBay", "YYRGnxFlW9XodSzMr5d0AgWnEUGN8SAb", "TFjL0s25LaCBEteV0vZTEC31LOIwZtzx", "GUmZTVO9tTTKl3Mpcsedxo5lbewk1Lj3", "rxyeYW6RMQKKTnfalukPqNZ2KBfsB6S5", "mDRU4t7MoPNm7z5QI5KjgmazMAxk28NE", "eki8tF0EBXj6l5GM9f5RfEnwS82fHKRK", "1REkWmsZMDj0bgzORsQu3VEtsLn99tZ6"};
    public final int A00;
    public final long A01;
    public final long A02;
    public final long A03;
    public final long[] A04;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static C4080D2 A01(long j2, long j3, C4009Bg c4009Bg, C4361Hh c4361Hh) {
        int A0H;
        int i2 = c4009Bg.A04;
        int i3 = c4009Bg.A03;
        int A08 = c4361Hh.A08();
        if ((A08 & 1) != 1 || (A0H = c4361Hh.A0H()) == 0) {
            return null;
        }
        long A0F = C4377Hx.A0F(A0H, i2 * 1000000, i3);
        if ((A08 & 6) != 6) {
            return new C4080D2(j3, c4009Bg.A02, A0F);
        }
        long A0H2 = c4361Hh.A0H();
        long[] jArr = new long[100];
        for (int i4 = 0; i4 < 100; i4++) {
            jArr[i4] = c4361Hh.A0E();
        }
        if (j2 != -1 && j2 != j3 + A0H2) {
            Log.w(A02(27, 10, 25), A02(2, 25, 119) + j2 + A02(0, 2, 77) + (j3 + A0H2));
        }
        return new C4080D2(j3, c4009Bg.A02, A0F, A0H2, jArr);
    }

    public static String A02(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A05, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] - i4) - 111);
        }
        return new String(copyOfRange);
    }

    public static void A03() {
        A05 = new byte[]{-24, -36, 62, 47, 52, 45, 6, 74, 71, 90, 71, 6, 89, 79, 96, 75, 6, 83, 79, 89, 83, 71, 90, 73, 78, 32, 6, -32, -15, -10, -17, -37, -19, -19, -13, -19, -6};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 15 out of bounds for length 15
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.restartVar(DebugInfoParser.java:193)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:141)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:636)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    @Override // com.facebook.ads.redexgen.p284X.InterfaceC5285Wm
    public final long A7z(long j2) {
        long j3 = j2 - this.A02;
        if (!A95()) {
            return 0L;
        }
        int i2 = this.A00;
        String[] strArr = A06;
        if (strArr[5].charAt(8) == strArr[2].charAt(8)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A06;
        strArr2[5] = "W8nk4dNFk5UYs2ixe7nvUw2jVo0XpVlf";
        strArr2[2] = "94Ku6bJ3HPlMD7WZMvisRyq3A9jYmrd2";
        if (j3 <= i2) {
            return 0L;
        }
        double d2 = (j3 * 256.0d) / this.A01;
        int A0B = C4377Hx.A0B(this.A04, (long) d2, true, true);
        long A00 = A00(A0B);
        long j4 = this.A04[A0B];
        long A002 = A00(A0B + 1);
        return Math.round((A002 - A00) * (j4 == (A0B == 99 ? 256L : this.A04[A0B + 1]) ? 0.0d : (d2 - j4) / (r8 - j4))) + A00;
    }

    static {
        A03();
    }

    public C4080D2(long j2, int i2, long j3) {
        this(j2, i2, j3, -1L, null);
    }

    public C4080D2(long j2, int i2, long j3, long j4, long[] jArr) {
        this.A02 = j2;
        this.A00 = i2;
        this.A03 = j3;
        this.A01 = j4;
        this.A04 = jArr;
    }

    private long A00(int i2) {
        return (this.A03 * i2) / 100;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4012Bj
    public final long A6k() {
        return this.A03;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4012Bj
    public final C4011Bi A7l(long j2) {
        double scaledPosition;
        if (!A95()) {
            return new C4011Bi(new C4013Bk(0L, this.A02 + this.A00));
        }
        long A0E = C4377Hx.A0E(j2, 0L, this.A03);
        double d2 = (A0E * 100.0d) / this.A03;
        if (d2 <= 0.0d) {
            scaledPosition = 0.0d;
        } else if (d2 >= 100.0d) {
            scaledPosition = 256.0d;
        } else {
            int i2 = (int) d2;
            double prevScaledPosition = this.A04[i2];
            double d3 = i2 == 99 ? 256.0d : r5[i2 + 1];
            double d4 = i2;
            String[] strArr = A06;
            if (strArr[1].charAt(15) != strArr[6].charAt(15)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A06;
            strArr2[5] = "OMtgh7AGIO6dejZGwnLWpymQ4IFINQQk";
            strArr2[2] = "IsjlGA9bpSadN6h09kE1zH4HNrdroVjr";
            scaledPosition = ((d3 - prevScaledPosition) * (d2 - d4)) + prevScaledPosition;
        }
        long round = Math.round((scaledPosition / 256.0d) * this.A01);
        long positionOffset = this.A00;
        return new C4011Bi(new C4013Bk(A0E, this.A02 + C4377Hx.A0E(round, positionOffset, this.A01 - 1)));
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4012Bj
    public final boolean A95() {
        return this.A04 != null;
    }
}
