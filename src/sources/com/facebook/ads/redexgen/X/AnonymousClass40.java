package com.facebook.ads.redexgen.X;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* renamed from: com.facebook.ads.redexgen.X.40, reason: invalid class name */
/* loaded from: assets/audience_network.dex */
public final class AnonymousClass40 {
    public static byte[] A03;
    public static String[] A04 = {"QoGKHhEqLDc7cPbroRD", "LQzzwNJ4o6QHlfYkxXGOUA5ejYw8qpDj", "6ipC3ASGLl4rMOedI", "OPBJh0aCf", "l4bQelOwEyQeTpTSi", "DWBJmVB67PV4ItRyT2e9caL16z1NK91I", "0G1mJvoVA", "nRnK55wdJbrp31Rh0MWe0TNMbF4aeg8Y"};
    public final InterfaceC04773z A01;
    public final C04763y A00 = new C04763y();
    public final List<View> A02 = new ArrayList();

    public static String A01(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A03, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] - i4) - 78);
        }
        return new String(copyOfRange);
    }

    public static void A02() {
        if (A04[5].charAt(2) != 'B') {
            throw new RuntimeException();
        }
        A04[1] = "YzFnrN17WwgSKMGcQI3u7PJ5Pdf81qGi";
        A03 = new byte[]{-81, -93, -21, -20, -25, -25, -24, -15, -93, -17, -20, -10, -9, -67, -23, -25, -18, -34, -29, -36, -107, -23, -28, -107, -22, -29, -35, -34, -39, -38, -107, -42, -107, -21, -34, -38, -20, -107, -23, -35, -42, -23, -107, -20, -42, -24, -107, -29, -28, -23, -107, -35, -34, -39, -39, -38, -29, -35, -48, -52, -34, -121, -48, -38, -121, -43, -42, -37, -121, -56, -121, -54, -49, -48, -45, -53, -109, -121, -54, -56, -43, -43, -42, -37, -121, -49, -48, -53, -52, -121};
    }

    static {
        A02();
    }

    public AnonymousClass40(InterfaceC04773z interfaceC04773z) {
        this.A01 = interfaceC04773z;
    }

    private int A00(int i2) {
        if (i2 < 0) {
            return -1;
        }
        int offset = this.A01.A6I();
        int limit = i2;
        while (limit < offset) {
            int A032 = i2 - (limit - this.A00.A03(limit));
            if (A032 == 0) {
                while (this.A00.A08(limit)) {
                    limit++;
                }
                return limit;
            }
            limit += A032;
        }
        return -1;
    }

    private void A03(View view) {
        this.A02.add(view);
        this.A01.ABG(view);
    }

    private boolean A04(View view) {
        if (this.A02.remove(view)) {
            this.A01.ABn(view);
            return true;
        }
        return false;
    }

    public final int A05() {
        return this.A01.A6I() - this.A02.size();
    }

    public final int A06() {
        return this.A01.A6I();
    }

    public final int A07(View view) {
        int A8d = this.A01.A8d(view);
        if (A8d == -1 || this.A00.A08(A8d)) {
            return -1;
        }
        int index = this.A00.A03(A8d);
        return A8d - index;
    }

    public final View A08(int i2) {
        int size = this.A02.size();
        for (int i3 = 0; i3 < size; i3++) {
            View view = this.A02.get(i3);
            AbstractC04974u A6L = this.A01.A6L(view);
            int count = A6L.A0I();
            if (count == i2 && !A6L.A0b() && !A6L.A0c()) {
                return view;
            }
        }
        return null;
    }

    public final View A09(int i2) {
        return this.A01.A6H(A00(i2));
    }

    public final View A0A(int i2) {
        return this.A01.A6H(i2);
    }

    public final void A0B() {
        this.A00.A04();
        for (int size = this.A02.size() - 1; size >= 0; size--) {
            this.A01.ABn(this.A02.get(size));
            this.A02.remove(size);
        }
        this.A01.AEW();
    }

    public final void A0C(int i2) {
        int A00 = A00(i2);
        this.A00.A09(A00);
        this.A01.A52(A00);
    }

    public final void A0D(int i2) {
        int A00 = A00(i2);
        View view = this.A01.A6H(A00);
        if (view == null) {
            return;
        }
        if (this.A00.A09(A00)) {
            A04(view);
        }
        this.A01.AEa(A00);
        if (A04[4].length() == 16) {
            throw new RuntimeException();
        }
        A04[7] = "KJlsfCUfVwwQNNRDjM0AzdkkAy1m1QjD";
    }

    public final void A0E(View view) {
        int A8d = this.A01.A8d(view);
        if (A8d >= 0) {
            this.A00.A06(A8d);
            A03(view);
            return;
        }
        throw new IllegalArgumentException(A01(57, 33, 25) + view);
    }

    public final void A0F(View view) {
        int A8d = this.A01.A8d(view);
        if (A8d < 0) {
            return;
        }
        if (this.A00.A09(A8d)) {
            A04(view);
        }
        this.A01.AEa(A8d);
    }

    public final void A0G(View view) {
        int A8d = this.A01.A8d(view);
        if (A8d >= 0) {
            if (this.A00.A08(A8d)) {
                this.A00.A05(A8d);
                A04(view);
                return;
            }
            throw new RuntimeException(A01(14, 43, 39) + view);
        }
        throw new IllegalArgumentException(A01(57, 33, 25) + view);
    }

    public final void A0H(View view, int i2, ViewGroup.LayoutParams layoutParams, boolean z) {
        int A00;
        if (i2 < 0) {
            A00 = this.A01.A6I();
        } else {
            A00 = A00(i2);
        }
        C04763y c04763y = this.A00;
        if (A04[5].charAt(2) != 'B') {
            throw new RuntimeException();
        }
        A04[1] = "KHr0McsaN13zWmBdzhmfm62h5mt8zSB0";
        c04763y.A07(A00, z);
        if (z) {
            A03(view);
        }
        this.A01.A3a(view, A00, layoutParams);
    }

    public final void A0I(View view, int i2, boolean z) {
        int A00;
        if (i2 < 0) {
            A00 = this.A01.A6I();
        } else {
            A00 = A00(i2);
        }
        this.A00.A07(A00, z);
        if (z) {
            A03(view);
        }
        this.A01.addView(view, A00);
    }

    public final void A0J(View view, boolean z) {
        A0I(view, -1, z);
    }

    public final boolean A0K(View view) {
        return this.A02.contains(view);
    }

    public final boolean A0L(View view) {
        int A8d = this.A01.A8d(view);
        if (A8d == -1) {
            A04(view);
            if (A04[5].charAt(2) != 'B') {
                throw new RuntimeException();
            }
            A04[0] = "HipCYWSrBpzIS13Odtj";
            return true;
        }
        if (this.A00.A08(A8d)) {
            this.A00.A09(A8d);
            A04(view);
            this.A01.AEa(A8d);
            return true;
        }
        return false;
    }

    public final String toString() {
        return this.A00.toString() + A01(0, 14, 53) + this.A02.size();
    }
}
