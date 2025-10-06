package com.facebook.ads.redexgen.X;

import android.view.View;

/* renamed from: com.facebook.ads.redexgen.X.4z, reason: invalid class name and case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C05024z {
    public C04994w A00 = new C04994w();
    public final InterfaceC05004x A01;

    public C05024z(InterfaceC05004x interfaceC05004x) {
        this.A01 = interfaceC05004x;
    }

    public final View A00(int i2, int i3, int i4, int i5) {
        int A7T = this.A01.A7T();
        int next = this.A01.A7S();
        int childEnd = i3 > i2 ? 1 : -1;
        View view = null;
        while (i2 != i3) {
            View A6H = this.A01.A6H(i2);
            int A6K = this.A01.A6K(A6H);
            int i6 = this.A01.A6J(A6H);
            this.A00.A03(A7T, next, A6K, i6);
            if (i4 != 0) {
                this.A00.A01();
                this.A00.A02(i4);
                if (this.A00.A04()) {
                    return A6H;
                }
            }
            if (i5 != 0) {
                this.A00.A01();
                this.A00.A02(i5);
                if (this.A00.A04()) {
                    view = A6H;
                }
            }
            i2 += childEnd;
        }
        return view;
    }
}
