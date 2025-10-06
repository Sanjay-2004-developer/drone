package com.facebook.ads.redexgen.p284X;

import android.util.DisplayMetrics;
import android.view.View;
import android.widget.RelativeLayout;

/* renamed from: com.facebook.ads.redexgen.X.JN */
/* loaded from: assets/audience_network.dex */
public final class C4461JN {
    public static EnumC4459JL A00(DisplayMetrics displayMetrics) {
        int i2 = (int) (displayMetrics.widthPixels / displayMetrics.density);
        int screenWidth = displayMetrics.heightPixels;
        int screenHeight = (int) (screenWidth / displayMetrics.density);
        if (C4554Kv.A04(i2, screenHeight)) {
            return EnumC4459JL.A0H;
        }
        if (screenHeight > i2) {
            return EnumC4459JL.A0J;
        }
        return EnumC4459JL.A0G;
    }

    public static void A01(DisplayMetrics displayMetrics, View view, EnumC4457JJ enumC4457JJ) {
        int ceil;
        int i2 = (int) (displayMetrics.widthPixels / displayMetrics.density);
        int screenWidth = enumC4457JJ.A03();
        if (i2 >= screenWidth) {
            ceil = displayMetrics.widthPixels;
        } else {
            int screenWidth2 = enumC4457JJ.A03();
            ceil = (int) Math.ceil(screenWidth2 * displayMetrics.density);
        }
        int screenWidth3 = enumC4457JJ.A02();
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(ceil, (int) Math.ceil(screenWidth3 * displayMetrics.density));
        layoutParams.addRule(14, -1);
        view.setLayoutParams(layoutParams);
    }
}
