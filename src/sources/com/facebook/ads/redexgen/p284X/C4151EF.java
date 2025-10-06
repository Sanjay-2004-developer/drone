package com.facebook.ads.redexgen.p284X;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;

/* renamed from: com.facebook.ads.redexgen.X.EF */
/* loaded from: assets/audience_network.dex */
public class C4151EF extends C5433ZB {
    public final /* synthetic */ C4150EE A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4151EF(C4150EE c4150ee, Context context) {
        super(context);
        this.A00 = c4150ee;
    }

    @Override // com.facebook.ads.redexgen.p284X.C5433ZB, com.facebook.ads.redexgen.p284X.AbstractC36044p
    public final void A0I(View view, C36064r c36064r, C36024n c36024n) {
        C4150EE c4150ee = this.A00;
        int[] A0H = c4150ee.A0H(((AbstractC5419Yw) c4150ee).A00.getLayoutManager(), view);
        int time = A0H[0];
        int dy = A0H[1];
        int dx = A0M(Math.max(Math.abs(time), Math.abs(dy)));
        if (dx > 0) {
            c36024n.A04(time, dy, dx, ((C5433ZB) this).A04);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.C5433ZB
    public final float A0J(DisplayMetrics displayMetrics) {
        return 100.0f / displayMetrics.densityDpi;
    }

    @Override // com.facebook.ads.redexgen.p284X.C5433ZB
    public final int A0L(int i2) {
        return Math.min(100, super.A0L(i2));
    }
}
