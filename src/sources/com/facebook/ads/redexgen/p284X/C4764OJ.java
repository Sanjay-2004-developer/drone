package com.facebook.ads.redexgen.p284X;

import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;

/* renamed from: com.facebook.ads.redexgen.X.OJ */
/* loaded from: assets/audience_network.dex */
public final class C4764OJ extends RelativeLayout {
    public final View A00;
    public final C4728Nj A01;

    public C4764OJ(C5371YA c5371ya, View view) {
        super(c5371ya);
        this.A00 = view;
        C4728Nj c4728Nj = new C4728Nj(c5371ya);
        this.A01 = c4728Nj;
        C4590LV.A0K(c4728Nj);
    }

    public final void A00(int i2) {
        this.A00.setLayoutParams(new RelativeLayout.LayoutParams(-1, i2));
    }

    public final void A01(C4733No c4733No, boolean z) {
        this.A01.addView(this.A00, new RelativeLayout.LayoutParams(-1, -2));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(8, this.A00.getId());
        if (c4733No != null) {
            if (z) {
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
                c4733No.setAlignment(3);
                layoutParams2.setMargins(AbstractC4740Nv.A07 / 2, AbstractC4740Nv.A07 / 2, AbstractC4740Nv.A07 / 2, AbstractC4740Nv.A07 / 2);
                linearLayout.addView(c4733No, layoutParams2);
                GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{-1778384896, 0});
                gradientDrawable.setCornerRadius(0.0f);
                gradientDrawable.setGradientType(0);
                C4590LV.A0S(linearLayout, gradientDrawable);
            } else {
                RelativeLayout.LayoutParams insideLayoutParams = new RelativeLayout.LayoutParams(-1, -2);
                insideLayoutParams.addRule(3, this.A01.getId());
                insideLayoutParams.setMargins(0, AbstractC4740Nv.A07, 0, 0);
                c4733No.setAlignment(17);
                addView(c4733No, insideLayoutParams);
            }
        }
        this.A01.addView(linearLayout, layoutParams);
        addView(this.A01, new RelativeLayout.LayoutParams(-1, -2));
    }
}
