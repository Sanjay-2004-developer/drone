package com.facebook.ads.redexgen.p284X;

import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.Qt */
/* loaded from: assets/audience_network.dex */
public abstract class AbstractC4924Qt {
    public static byte[] A05;
    public C4920Qp A00;
    public EnumC4923Qs A01;
    public String A02;
    public String A03;
    public byte[] A04;

    static {
        A01();
    }

    public static String A00(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A05, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] - i4) - 21);
        }
        return new String(copyOfRange);
    }

    public static void A01() {
        A05 = new byte[]{119};
    }

    public AbstractC4924Qt(String str, C4926Qv c4926Qv, C4920Qp c4920Qp) {
        this.A03 = A00(0, 0, 77);
        if (str != null) {
            this.A03 = str;
        }
        if (c4926Qv != null && !c4926Qv.A06().isEmpty()) {
            this.A03 += A00(0, 1, 35) + c4926Qv.A06();
        }
        this.A00 = c4920Qp;
    }

    public final C4920Qp A02() {
        return this.A00;
    }

    public final EnumC4923Qs A03() {
        return this.A01;
    }

    public final String A04() {
        return this.A02;
    }

    public final String A05() {
        return this.A03;
    }

    public final byte[] A06() {
        return this.A04;
    }
}
