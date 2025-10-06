package com.facebook.ads.redexgen.p284X;

import android.view.View;
import android.view.ViewGroup;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.Z7 */
/* loaded from: assets/audience_network.dex */
public class C5429Z7 implements InterfaceC35533z {
    public static byte[] A01;
    public static String[] A02 = {"m0v39bkLL0n2S0xNgN89hz2dGOcTpwho", "Je1TSnUfgjz87J45b10M9zAxXIUpZahJ", "5NPz60Ycb2xlrnlJbjQuqitLPDDjbzHA", "GN4TkK3T6zCNiBjoupvxTPY", "uEyRXI1LEgEguUOEBvXDLSZ", "uM6injuc1j2LJ4wHPsuMaMxVec9yzmkB", "WB5Y9xOLXhFok7BjZ8qu5ygjzkxXvdjS", "QTx8NC78KyDJtqbkFzNokRxLjqTFyIiz"};
    public final /* synthetic */ C4149ED A00;

    public static String A00(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A01, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] - i4) - 37);
        }
        return new String(copyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{-39, -9, 2, 2, -5, -6, -74, -9, 10, 10, -9, -7, -2, -74, 5, 4, -74, -9, -74, -7, -2, -1, 2, -6, -74, 13, -2, -1, -7, -2, -74, -1, 9, -74, 4, 5, 10, -74, -6, -5, 10, -9, -7, -2, -5, -6, -48, -74, -75, -77, -66, -66, -73, -74, 114, -74, -73, -58, -77, -75, -70, 114, -63, -64, 114, -77, -64, 114, -77, -66, -60, -73, -77, -74, -53, 114, -74, -73, -58, -77, -75, -70, -73, -74, 114, -75, -70, -69, -66, -74, 114};
    }

    static {
        A01();
    }

    public C5429Z7(C4149ED c4149ed) {
        this.A00 = c4149ed;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC35533z
    public final void A3a(View view, int i2, ViewGroup.LayoutParams layoutParams) {
        AbstractC36094u A0F = C4149ED.A0F(view);
        if (A0F != null) {
            if (A0F.A0e() || A0F.A0h()) {
                A0F.A0P();
            } else {
                throw new IllegalArgumentException(A00(0, 48, 113) + A0F + this.A00.A1I());
            }
        }
        this.A00.attachViewToParent(view, i2, layoutParams);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC35533z
    public final void A52(int i2) {
        AbstractC36094u A0F;
        View view = A6H(i2);
        if (view != null && (A0F = C4149ED.A0F(view)) != null) {
            if (!A0F.A0e() || A0F.A0h()) {
                A0F.A0T(256);
            } else {
                throw new IllegalArgumentException(A00(48, 43, 45) + A0F + this.A00.A1I());
            }
        }
        this.A00.detachViewFromParent(i2);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC35533z
    public final View A6H(int i2) {
        return this.A00.getChildAt(i2);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC35533z
    public final int A6I() {
        return this.A00.getChildCount();
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC35533z
    public final AbstractC36094u A6L(View view) {
        return C4149ED.A0F(view);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC35533z
    public final int A8d(View view) {
        return this.A00.indexOfChild(view);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC35533z
    public final void ABG(View view) {
        AbstractC36094u A0F = C4149ED.A0F(view);
        if (A0F != null) {
            A0F.A07(this.A00);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC35533z
    public final void ABn(View view) {
        AbstractC36094u A0F = C4149ED.A0F(view);
        if (A0F != null) {
            A0F.A08(this.A00);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC35533z
    public final void AEW() {
        int A6I = A6I();
        for (int i2 = 0; i2 < A6I; i2++) {
            View A6H = A6H(i2);
            this.A00.A1j(A6H);
            A6H.clearAnimation();
        }
        this.A00.removeAllViews();
        String[] strArr = A02;
        String str = strArr[3];
        String str2 = strArr[4];
        int length = str.length();
        int count = str2.length();
        if (length != count) {
            throw new RuntimeException();
        }
        A02[2] = "YVtNrV2twtC96zFGqk3M5li58NeZhLji";
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC35533z
    public final void AEa(int i2) {
        View childAt = this.A00.getChildAt(i2);
        if (childAt != null) {
            this.A00.A1j(childAt);
            childAt.clearAnimation();
        }
        C4149ED c4149ed = this.A00;
        if (A02[2].charAt(25) == 'R') {
            throw new RuntimeException();
        }
        A02[2] = "BurwQQkBxJzMJJK1acCycPqXpvrCcXzS";
        c4149ed.removeViewAt(i2);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC35533z
    public final void addView(View view, int i2) {
        this.A00.addView(view, i2);
        this.A00.A1i(view);
    }
}
