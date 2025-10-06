package com.facebook.ads.redexgen.X;

import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;

/* renamed from: com.facebook.ads.redexgen.X.Ai, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C0628Ai extends ZB {
    public final /* synthetic */ C0621Ab A00;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // com.facebook.ads.redexgen.X.ZB
    public final int A0O(View view, int i2) {
        int i3;
        AbstractC04804c A08 = A08();
        if (!A08.A24()) {
            return 0;
        }
        C04814d c04814d = (C04814d) view.getLayoutParams();
        int A0N = A0N(A08.A0k(view) - c04814d.leftMargin, A08.A0n(view) + c04814d.rightMargin, A08.A0e(), A08.A0h() - A08.A0f(), i2);
        i3 = this.A00.A02;
        return A0N + i3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0628Ai(C0621Ab c0621Ab, YA ya) {
        super(ya);
        this.A00 = c0621Ab;
    }

    @Override // com.facebook.ads.redexgen.X.ZB
    public final float A0J(DisplayMetrics displayMetrics) {
        float f2;
        f2 = this.A00.A00;
        return f2 / displayMetrics.densityDpi;
    }

    @Override // com.facebook.ads.redexgen.X.ZB
    public final int A0K() {
        return -1;
    }

    @Override // com.facebook.ads.redexgen.X.ZB
    public final PointF A0P(int i2) {
        return this.A00.A4L(i2);
    }
}
