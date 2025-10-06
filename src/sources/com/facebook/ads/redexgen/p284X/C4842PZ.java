package com.facebook.ads.redexgen.p284X;

import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.facebook.ads.AdOptionsView;
import com.facebook.ads.NativeAd;

/* renamed from: com.facebook.ads.redexgen.X.PZ */
/* loaded from: assets/audience_network.dex */
public final class C4842PZ extends LinearLayout {
    public static final int A00 = (int) (C4553Ku.A02 * 32.0f);
    public static final int A01 = (int) (C4553Ku.A02 * 8.0f);

    public C4842PZ(C5371YA c5371ya, NativeAd nativeAd, C4446J6 c4446j6, C4727Ni c4727Ni, AdOptionsView adOptionsView) {
        super(c5371ya);
        setOrientation(0);
        c4727Ni.setFullCircleCorners(true);
        int i2 = A00;
        LinearLayout.LayoutParams iconViewParams = new LinearLayout.LayoutParams(i2, i2);
        iconViewParams.gravity = 16;
        iconViewParams.setMargins(0, 0, A01, 0);
        addView(c4727Ni, iconViewParams);
        TextView textView = new TextView(c5371ya);
        c4446j6.A08(textView);
        textView.setMaxLines(1);
        textView.setText(nativeAd.getAdvertiserName());
        TextView sponsoredTextView = new TextView(c5371ya);
        c4446j6.A06(sponsoredTextView);
        sponsoredTextView.setMaxLines(1);
        sponsoredTextView.setText(nativeAd.getSponsoredTranslation());
        LinearLayout linearLayout = new LinearLayout(c5371ya);
        linearLayout.setOrientation(1);
        LinearLayout.LayoutParams iconViewParams2 = new LinearLayout.LayoutParams(0, -2);
        iconViewParams2.weight = 1.0f;
        iconViewParams2.gravity = 16;
        LinearLayout.LayoutParams textContainerParams = new LinearLayout.LayoutParams(-1, -2);
        linearLayout.addView(textView, textContainerParams);
        LinearLayout.LayoutParams textContainerParams2 = new LinearLayout.LayoutParams(-1, -2);
        linearLayout.addView(sponsoredTextView, textContainerParams2);
        addView(linearLayout, iconViewParams2);
        ViewGroup.LayoutParams textContainerParams3 = new LinearLayout.LayoutParams(-2, -2);
        addView(adOptionsView, textContainerParams3);
    }
}
