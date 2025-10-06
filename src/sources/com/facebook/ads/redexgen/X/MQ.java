package com.facebook.ads.redexgen.X;

import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

/* loaded from: assets/audience_network.dex */
public final class MQ extends RelativeLayout {
    public static final int A06;
    public static final int A07;
    public static final int A08;
    public static final int A09;
    public static final int A0A;
    public static final int A0B;
    public static final int A0C;
    public static final int A0D;
    public static final int A0E;
    public static final int A0F;
    public final int A00;
    public final int A01;
    public final C2G A02;
    public final YA A03;
    public final MT A04;
    public final boolean A05;

    static {
        int i2 = (int) (C0874Ku.A02 * 16.0f);
        A09 = i2;
        A0A = (int) (C0874Ku.A02 * 8.0f);
        A0D = (int) (C0874Ku.A02 * 44.0f);
        int i3 = (int) (C0874Ku.A02 * 10.0f);
        A08 = i3;
        A07 = i2 - i3;
        A0E = (int) (C0874Ku.A02 * 75.0f);
        A0B = (int) (C0874Ku.A02 * 25.0f);
        A0F = (int) (C0874Ku.A02 * 45.0f);
        A0C = (int) (C0874Ku.A02 * 15.0f);
        A06 = (int) (C0874Ku.A02 * 16.0f);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public MQ(com.facebook.ads.redexgen.X.MP r11) {
        /*
            r10 = this;
            com.facebook.ads.redexgen.X.YA r0 = com.facebook.ads.redexgen.X.MP.A01(r11)
            r10.<init>(r0)
            com.facebook.ads.redexgen.X.YA r0 = com.facebook.ads.redexgen.X.MP.A01(r11)
            r10.A03 = r0
            com.facebook.ads.redexgen.X.Y9 r0 = r0.A01()
            com.facebook.ads.redexgen.X.2G r0 = com.facebook.ads.redexgen.X.C2H.A00(r0)
            r10.A02 = r0
            com.facebook.ads.redexgen.X.MT r0 = com.facebook.ads.redexgen.X.MP.A03(r11)
            r10.A04 = r0
            boolean r0 = com.facebook.ads.redexgen.X.MP.A09(r11)
            if (r0 == 0) goto L9f
            int r0 = com.facebook.ads.redexgen.X.MQ.A0E
        L25:
            r10.A01 = r0
            boolean r0 = com.facebook.ads.redexgen.X.MP.A09(r11)
            if (r0 == 0) goto L9c
            int r0 = com.facebook.ads.redexgen.X.MQ.A0B
        L2f:
            r10.A00 = r0
            boolean r0 = com.facebook.ads.redexgen.X.MP.A0A(r11)
            r10.A05 = r0
            r0 = 1
            r10.setFocusable(r0)
            android.view.View r7 = r10.A01(r11)
            android.view.View r6 = r10.A00(r11)
            android.view.View r5 = r10.getFooterView()
            com.facebook.ads.redexgen.X.LV.A0K(r7)
            com.facebook.ads.redexgen.X.LV.A0K(r6)
            com.facebook.ads.redexgen.X.LV.A0K(r5)
            r9 = -1
            r8 = -2
            android.widget.RelativeLayout$LayoutParams r4 = new android.widget.RelativeLayout$LayoutParams
            r4.<init>(r9, r8)
            r0 = 10
            r4.addRule(r0)
            android.widget.RelativeLayout$LayoutParams r3 = new android.widget.RelativeLayout$LayoutParams
            r3.<init>(r9, r9)
            r0 = 13
            r3.addRule(r0)
            r1 = 3
            int r0 = r7.getId()
            r3.addRule(r1, r0)
            r1 = 2
            int r0 = r5.getId()
            r3.addRule(r1, r0)
            android.widget.RelativeLayout$LayoutParams r2 = new android.widget.RelativeLayout$LayoutParams
            r2.<init>(r9, r8)
            r0 = 12
            r2.addRule(r0)
            int r0 = com.facebook.ads.redexgen.X.MQ.A09
            r1 = 0
            r2.setMargins(r0, r1, r0, r0)
            r10.addView(r7, r4)
            r10.addView(r6, r3)
            r10.addView(r5, r2)
            boolean r0 = com.facebook.ads.redexgen.X.MP.A0B(r11)
            if (r0 == 0) goto L99
        L95:
            r5.setVisibility(r1)
            return
        L99:
            r1 = 8
            goto L95
        L9c:
            int r0 = com.facebook.ads.redexgen.X.MQ.A0C
            goto L2f
        L9f:
            int r0 = com.facebook.ads.redexgen.X.MQ.A0F
            goto L25
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.MQ.<init>(com.facebook.ads.redexgen.X.MP):void");
    }

    public /* synthetic */ MQ(MP mp, MN mn) {
        this(mp);
    }

    private View A00(MP mp) {
        EnumC0883Ld enumC0883Ld;
        int i2;
        String str;
        String str2;
        boolean z;
        String str3;
        String str4;
        String str5;
        ImageView imageView = new ImageView(getContext());
        int i3 = this.A00;
        imageView.setPadding(i3, i3, i3, i3);
        enumC0883Ld = mp.A01;
        imageView.setImageBitmap(C0884Le.A01(enumC0883Ld));
        imageView.setColorFilter(-1);
        int i4 = this.A01;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i4, i4);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        i2 = mp.A00;
        gradientDrawable.setColor(i2);
        LV.A0S(imageView, gradientDrawable);
        layoutParams.gravity = 17;
        int i5 = A09;
        layoutParams.setMargins(i5, 0, i5, i5);
        TextView textView = new TextView(getContext());
        LV.A0X(textView, true, 20);
        textView.setTextColor(-14934495);
        str = mp.A06;
        textView.setText(str);
        textView.setGravity(17);
        LinearLayout.LayoutParams iconParams = new LinearLayout.LayoutParams(-1, -2);
        iconParams.setMargins(i5, 0, i5, i5);
        TextView textView2 = new TextView(getContext());
        LV.A0X(textView2, false, 16);
        textView2.setTextColor(-10459280);
        str2 = mp.A05;
        textView2.setText(str2);
        textView2.setGravity(17);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.setMargins(i5, 0, i5, i5);
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        linearLayout.addView(imageView, layoutParams);
        linearLayout.addView(textView, iconParams);
        linearLayout.addView(textView2, layoutParams2);
        z = mp.A09;
        if (z) {
            LinearLayout linearLayout2 = new LinearLayout(getContext());
            linearLayout2.setOrientation(0);
            linearLayout2.setGravity(17);
            str3 = mp.A04;
            if (!TextUtils.isEmpty(str3)) {
                C0940Ni c0940Ni = new C0940Ni(this.A03);
                int i6 = A0F;
                LinearLayout.LayoutParams subtitleParams = new LinearLayout.LayoutParams(i6, i6);
                subtitleParams.setMargins(0, 0, A0A, 0);
                c0940Ni.setFullCircleCorners(true);
                T8 A05 = new T8(c0940Ni, this.A03).A05(i6, i6);
                str5 = mp.A04;
                A05.A07(str5);
                linearLayout2.addView(c0940Ni, subtitleParams);
            }
            MV mv = new MV(this.A03);
            str4 = mp.A03;
            mv.setData(str4, EnumC0883Ld.CHECKMARK);
            mv.setSelected(true);
            linearLayout2.addView(mv, new LinearLayout.LayoutParams(-2, -2));
            linearLayout.addView(linearLayout2);
        }
        return linearLayout;
    }

    private View A01(MP mp) {
        boolean z;
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        z = mp.A0A;
        if (z) {
            ImageView imageView = new ImageView(getContext());
            int i2 = A08;
            imageView.setPadding(i2, i2, i2, i2);
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            imageView.setImageBitmap(C0884Le.A01(EnumC0883Ld.CROSS));
            imageView.setOnClickListener(new MN(this));
            int i3 = A0D;
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i3, i3);
            int i4 = A07;
            layoutParams.setMargins(i4, i4, i4, i4);
            linearLayout.addView(imageView, layoutParams);
        }
        return linearLayout;
    }

    private View getFooterView() {
        ImageView imageView = new ImageView(getContext());
        imageView.setImageBitmap(C0884Le.A01(EnumC0883Ld.SETTINGS));
        imageView.setColorFilter(-13272859);
        int i2 = A06;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i2, i2);
        layoutParams.gravity = 17;
        TextView managePrefsText = new TextView(getContext());
        LV.A0X(managePrefsText, false, 16);
        managePrefsText.setTextColor(-13272859);
        int i3 = A0A;
        managePrefsText.setPadding(i3, i3, i3, i3);
        managePrefsText.setText(this.A02.A0J());
        LinearLayout.LayoutParams settingsIconParams = new LinearLayout.LayoutParams(-2, -2);
        settingsIconParams.gravity = 17;
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        linearLayout.setOnClickListener(new MO(this));
        linearLayout.addView(imageView, layoutParams);
        linearLayout.addView(managePrefsText, settingsIconParams);
        return linearLayout;
    }
}
