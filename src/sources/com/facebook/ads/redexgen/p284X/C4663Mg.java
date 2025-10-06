package com.facebook.ads.redexgen.p284X;

import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

/* renamed from: com.facebook.ads.redexgen.X.Mg */
/* loaded from: assets/audience_network.dex */
public final class C4663Mg extends LinearLayout {
    public final ImageView A00;
    public final LinearLayout A01;
    public final TextView A02;
    public static final int A05 = (int) (C4553Ku.A02 * 8.0f);
    public static final int A06 = (int) (C4553Ku.A02 * 14.5d);
    public static final int A04 = (int) (C4553Ku.A02 * 20.0f);
    public static final LinearLayout.LayoutParams A03 = new LinearLayout.LayoutParams(-1, -2);

    public C4663Mg(C5371YA c5371ya) {
        super(c5371ya);
        ImageView imageView = new ImageView(c5371ya);
        this.A00 = imageView;
        imageView.setColorFilter(-10459280);
        int i2 = A04;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i2, i2);
        layoutParams.gravity = 16;
        imageView.setLayoutParams(layoutParams);
        LinearLayout linearLayout = new LinearLayout(c5371ya);
        this.A01 = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setPadding(A05 * 2, 0, 0, 0);
        LinearLayout.LayoutParams layoutParams2 = A03;
        linearLayout.setLayoutParams(layoutParams2);
        TextView textView = new TextView(c5371ya);
        this.A02 = textView;
        C4590LV.A0X(textView, true, 16);
        textView.setTextColor(-14934495);
        linearLayout.addView(textView, layoutParams2);
        setOrientation(0);
        addView(imageView);
        addView(linearLayout);
    }

    public void setInfo(EnumC4598Ld enumC4598Ld, String str, String str2) {
        this.A00.setImageBitmap(C4599Le.A01(enumC4598Ld));
        this.A02.setText(str);
        if (!TextUtils.isEmpty(str2)) {
            TextView textView = new TextView(getContext());
            C4590LV.A0X(textView, false, 14);
            textView.setTextColor(-10459280);
            textView.setText(str2);
            this.A01.addView(textView, A03);
            int i2 = A05;
            setPadding(0, i2, 0, i2);
            return;
        }
        int i3 = A06;
        setPadding(0, i3, 0, i3);
    }
}
