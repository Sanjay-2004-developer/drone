package com.facebook.ads.redexgen.p284X;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* renamed from: com.facebook.ads.redexgen.X.Wk */
/* loaded from: assets/audience_network.dex */
public final class C5283Wk extends AbstractC4025C1 {
    public static byte[] A03;
    public final long A00;
    public final List<C5283Wk> A01;
    public final List<C5282Wj> A02;

    static {
        A05();
    }

    public static String A04(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A03, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] ^ i4) ^ 42);
        }
        return new String(copyOfRange);
    }

    public static void A05() {
        A03 = new byte[]{12, 79, 67, 66, 88, 77, 69, 66, 73, 94, 95, 22, 12, 79, 3, 10, 14, 25, 10, 28, 85, 79};
    }

    public C5283Wk(int i2, long j2) {
        super(i2);
        this.A00 = j2;
        this.A02 = new ArrayList();
        this.A01 = new ArrayList();
    }

    public final C5283Wk A06(int i2) {
        int size = this.A01.size();
        for (int i3 = 0; i3 < size; i3++) {
            C5283Wk c5283Wk = this.A01.get(i3);
            int childrenSize = ((AbstractC4025C1) c5283Wk).A00;
            if (childrenSize == i2) {
                return c5283Wk;
            }
        }
        return null;
    }

    public final C5282Wj A07(int i2) {
        int size = this.A02.size();
        for (int i3 = 0; i3 < size; i3++) {
            C5282Wj c5282Wj = this.A02.get(i3);
            int childrenSize = ((AbstractC4025C1) c5282Wj).A00;
            if (childrenSize == i2) {
                return c5282Wj;
            }
        }
        return null;
    }

    public final void A08(C5283Wk c5283Wk) {
        this.A01.add(c5283Wk);
    }

    public final void A09(C5282Wj c5282Wj) {
        this.A02.add(c5282Wj);
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC4025C1
    public final String toString() {
        return AbstractC4025C1.A02(super.A00) + A04(13, 9, 69) + Arrays.toString(this.A02.toArray()) + A04(0, 13, 6) + Arrays.toString(this.A01.toArray());
    }
}
