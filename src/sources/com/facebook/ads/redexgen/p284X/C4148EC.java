package com.facebook.ads.redexgen.p284X;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;

/* renamed from: com.facebook.ads.redexgen.X.EC */
/* loaded from: assets/audience_network.dex */
public class C4148EC extends C5433ZB {
    public final /* synthetic */ AbstractC5419Yw A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4148EC(AbstractC5419Yw abstractC5419Yw, Context context) {
        super(context);
        this.A00 = abstractC5419Yw;
    }

    @Override // com.facebook.ads.redexgen.p284X.C5433ZB, com.facebook.ads.redexgen.p284X.AbstractC36044p
    public final void A0I(View view, C36064r c36064r, C36024n c36024n) {
        AbstractC5419Yw abstractC5419Yw = this.A00;
        int[] A0H = abstractC5419Yw.A0H(abstractC5419Yw.A00.getLayoutManager(), view);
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
}
