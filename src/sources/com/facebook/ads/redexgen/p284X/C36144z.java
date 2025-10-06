package com.facebook.ads.redexgen.p284X;

import android.view.View;

/* renamed from: com.facebook.ads.redexgen.X.4z */
/* loaded from: assets/audience_network.dex */
public final class C36144z {
    public C36114w A00 = new C36114w();
    public final InterfaceC36124x A01;

    public C36144z(InterfaceC36124x interfaceC36124x) {
        this.A01 = interfaceC36124x;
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
