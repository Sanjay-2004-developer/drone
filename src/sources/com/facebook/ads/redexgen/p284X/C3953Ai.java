package com.facebook.ads.redexgen.p284X;

import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;

/* renamed from: com.facebook.ads.redexgen.X.Ai */
/* loaded from: assets/audience_network.dex */
public class C3953Ai extends C5433ZB {
    public final /* synthetic */ C3946Ab A00;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // com.facebook.ads.redexgen.p284X.C5433ZB
    public final int A0O(View view, int i2) {
        int i3;
        AbstractC35914c A08 = A08();
        if (!A08.A24()) {
            return 0;
        }
        C35924d c35924d = (C35924d) view.getLayoutParams();
        int A0N = A0N(A08.A0k(view) - c35924d.leftMargin, A08.A0n(view) + c35924d.rightMargin, A08.A0e(), A08.A0h() - A08.A0f(), i2);
        i3 = this.A00.A02;
        return A0N + i3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3953Ai(C3946Ab c3946Ab, C5371YA c5371ya) {
        super(c5371ya);
        this.A00 = c3946Ab;
    }

    @Override // com.facebook.ads.redexgen.p284X.C5433ZB
    public final float A0J(DisplayMetrics displayMetrics) {
        float f2;
        f2 = this.A00.A00;
        return f2 / displayMetrics.densityDpi;
    }

    @Override // com.facebook.ads.redexgen.p284X.C5433ZB
    public final int A0K() {
        return -1;
    }

    @Override // com.facebook.ads.redexgen.p284X.C5433ZB
    public final PointF A0P(int i2) {
        return this.A00.A4L(i2);
    }
}
