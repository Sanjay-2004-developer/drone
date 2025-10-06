package com.facebook.ads.redexgen.X;

import android.graphics.Rect;
import android.view.View;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.4M, reason: invalid class name */
/* loaded from: assets/audience_network.dex */
public abstract class C4M {
    public static byte[] A03;
    public int A00;
    public final Rect A01;
    public final AbstractC04804c A02;

    static {
        A04();
    }

    public static String A03(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A03, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] ^ i4) ^ 54);
        }
        return new String(copyOfRange);
    }

    public static void A04() {
        A03 = new byte[]{84, 83, 75, 92, 81, 84, 89, 29, 82, 79, 84, 88, 83, 73, 92, 73, 84, 82, 83};
    }

    public abstract int A06();

    public abstract int A07();

    public abstract int A08();

    public abstract int A09();

    public abstract int A0A();

    public abstract int A0B();

    public abstract int A0C(View view);

    public abstract int A0D(View view);

    public abstract int A0E(View view);

    public abstract int A0F(View view);

    public abstract int A0G(View view);

    public abstract int A0H(View view);

    public abstract void A0J(int i2);

    public C4M(AbstractC04804c abstractC04804c) {
        this.A00 = Integer.MIN_VALUE;
        this.A01 = new Rect();
        this.A02 = abstractC04804c;
    }

    public /* synthetic */ C4M(AbstractC04804c abstractC04804c, ZA za) {
        this(abstractC04804c);
    }

    public static ZA A00(AbstractC04804c abstractC04804c) {
        return new ZA(abstractC04804c);
    }

    public static Z9 A01(AbstractC04804c abstractC04804c) {
        return new Z9(abstractC04804c);
    }

    public static C4M A02(AbstractC04804c abstractC04804c, int i2) {
        switch (i2) {
            case 0:
                return A00(abstractC04804c);
            case 1:
                return A01(abstractC04804c);
            default:
                throw new IllegalArgumentException(A03(0, 19, 11));
        }
    }

    public final int A05() {
        if (Integer.MIN_VALUE == this.A00) {
            return 0;
        }
        return A0B() - this.A00;
    }

    public final void A0I() {
        this.A00 = A0B();
    }
}
