package com.facebook.ads.redexgen.X;

import android.graphics.drawable.GradientDrawable;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.Lq, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0896Lq extends LinearLayout {
    public static byte[] A04;
    public static final int A05;
    public static final int A06;
    public static final int A07;
    public static final int A08;
    public static final int A09;
    public final ImageView A00;
    public final ImageView A01;
    public final C2G A02;
    public final YA A03;

    public static String A02(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A04, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] ^ i4) ^ 91);
        }
        return new String(copyOfRange);
    }

    public static void A03() {
        A04 = new byte[]{118, 83};
    }

    static {
        A03();
        A08 = (int) (C0874Ku.A02 * 50.0f);
        A05 = (int) (C0874Ku.A02 * 10.0f);
        A06 = (int) (C0874Ku.A02 * 20.0f);
        A09 = (int) (C0874Ku.A02 * 4.0f);
        A07 = (int) (C0874Ku.A02 * 12.0f);
    }

    public C0896Lq(YA ya, int i2) {
        super(ya);
        this.A03 = ya;
        this.A02 = C2H.A00(ya.A01());
        setOrientation(0);
        this.A00 = new ImageView(ya);
        this.A01 = new ImageView(ya);
        A04(i2);
    }

    private void A04(int i2) {
        EnumC0883Ld enumC0883Ld;
        A05(this.A00, EnumC0883Ld.AD_CHOICES_ICON);
        if (i2 == 2) {
            int i3 = A05;
            setPadding(i3, i3 / 3, i3, i3 / 3);
            TextView textView = new TextView(this.A03);
            textView.setText(A02(0, 2, 108));
            textView.setTextColor(-1);
            textView.setPadding(0, i3 / 2, i3 / 2, i3 / 2);
            LV.A0X(textView, true, 13);
            LinearLayout.LayoutParams textViewParams = new LinearLayout.LayoutParams(-2, -2);
            textViewParams.gravity = 16;
            addView(textView, textViewParams);
            int i4 = A07;
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i4, i4);
            layoutParams.gravity = 16;
            addView(this.A00, layoutParams);
            return;
        }
        int i5 = A05;
        setPadding(i5, i5, i5, i5);
        if (i2 == 1) {
            enumC0883Ld = EnumC0883Ld.AN_INFO_ICON;
        } else {
            enumC0883Ld = EnumC0883Ld.DEFAULT_INFO_ICON;
        }
        A05(this.A01, enumC0883Ld);
        int i6 = A06;
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(i6, i6);
        layoutParams2.gravity = 17;
        addView(this.A01, layoutParams2);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(i6, i6);
        layoutParams3.setMargins(A09, 0, 0, 0);
        layoutParams3.gravity = 17;
        addView(this.A00, layoutParams3);
    }

    public static void A05(ImageView imageView, EnumC0883Ld enumC0883Ld) {
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setImageBitmap(C0884Le.A01(enumC0883Ld));
        imageView.setColorFilter(-1);
    }

    public void setAdDetails(C1X c1x, String str, C0820In c0820In, InterfaceC0899Lt interfaceC0899Lt) {
        setOnClickListener(new ViewOnClickListenerC0895Lp(this, c0820In, interfaceC0899Lt, str, c1x));
    }

    @Override // android.view.View
    public void setBackgroundColor(int i2) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(A08);
        gradientDrawable.setColor(i2);
        LV.A0S(this, gradientDrawable);
    }

    public void setIconColors(int i2) {
        this.A00.setColorFilter(i2);
        this.A01.setColorFilter(i2);
    }
}
