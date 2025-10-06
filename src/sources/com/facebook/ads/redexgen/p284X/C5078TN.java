package com.facebook.ads.redexgen.p284X;

import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.TN */
/* loaded from: assets/audience_network.dex */
public final class C5078TN extends AbstractC4648MR {
    public static byte[] A06;
    public static final int A07;
    public static final int A08;
    public static final int A09;
    public final HorizontalScrollView A00;
    public final ImageView A01;
    public final LinearLayout A02;
    public final LinearLayout A03;
    public final C34482G A04;
    public final C5371YA A05;

    public static String A0B(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A06, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] - i4) - 8);
        }
        return new String(copyOfRange);
    }

    public static void A0C() {
        A06 = new byte[]{-57, -26, -24, -16, -92, -51, -48, -44, -58, -127, -94, -59, -127, -77, -58, -47, -48, -45, -43, -54, -49, -56};
    }

    static {
        A0C();
        A09 = (int) (C4553Ku.A02 * 4.0f);
        A08 = (int) (C4553Ku.A02 * 10.0f);
        A07 = (int) (C4553Ku.A02 * 44.0f);
    }

    public C5078TN(C5371YA c5371ya, InterfaceC4419If interfaceC4419If, String str) {
        super(c5371ya, interfaceC4419If, str);
        this.A05 = c5371ya;
        this.A04 = C34492H.A00(c5371ya.A01());
        ImageView imageView = new ImageView(getContext());
        this.A01 = imageView;
        int i2 = A08;
        imageView.setPadding(i2, i2, i2, i2);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setColorFilter(-10459280);
        int i3 = A07;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i3, i3);
        layoutParams.gravity = 16;
        LinearLayout linearLayout = new LinearLayout(getContext());
        this.A02 = linearLayout;
        linearLayout.setOrientation(0);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.gravity = 17;
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(getContext());
        this.A00 = horizontalScrollView;
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        horizontalScrollView.setLayoutParams(layoutParams2);
        horizontalScrollView.addView(linearLayout, layoutParams2);
        LinearLayout linearLayout2 = new LinearLayout(getContext());
        this.A03 = linearLayout2;
        linearLayout2.setOrientation(0);
        C4590LV.A0M(linearLayout2, -218103809);
        linearLayout2.setMotionEventSplittingEnabled(false);
        linearLayout2.addView(imageView, layoutParams);
        linearLayout2.addView(horizontalScrollView, layoutParams2);
        addView(linearLayout2, new FrameLayout.LayoutParams(-1, -1));
        linearLayout2.setClickable(true);
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC4648MR
    public final void A0L() {
        this.A01.setImageBitmap(C4599Le.A01(EnumC4598Ld.CROSS));
        this.A01.setOnClickListener(new ViewOnClickListenerC4657Ma(this));
        this.A01.setContentDescription(A0B(4, 18, 89));
        C4652MV c4652mv = new C4652MV(this.A05);
        c4652mv.setData(this.A04.A0H(), EnumC4598Ld.HIDE_AD);
        c4652mv.setOnClickListener(new ViewOnClickListenerC4658Mb(this, c4652mv));
        C4652MV c4652mv2 = new C4652MV(this.A05);
        c4652mv2.setData(this.A04.A0L(), EnumC4598Ld.REPORT_AD);
        c4652mv2.setOnClickListener(new ViewOnClickListenerC4659Mc(this, c4652mv2));
        C4652MV c4652mv3 = new C4652MV(this.A05);
        c4652mv3.setData(this.A04.A0M(), EnumC4598Ld.AD_CHOICES_ICON);
        c4652mv3.setOnClickListener(new ViewOnClickListenerC4660Md(this, c4652mv3));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        int i2 = A09;
        layoutParams.setMargins(0, i2, i2, i2);
        C4590LV.A0T(this.A03);
        this.A02.removeAllViews();
        this.A02.addView(c4652mv, layoutParams);
        this.A02.addView(c4652mv2, layoutParams);
        this.A02.addView(c4652mv3, layoutParams);
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC4648MR
    public final void A0M() {
        C4590LV.A0I(this);
        C4590LV.A0J(this);
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC4648MR
    public final void A0N(C34522K c34522k, EnumC34502I enumC34502I) {
        this.A01.setOnClickListener(null);
        TextView textView = new TextView(getContext());
        C4590LV.A0X(textView, true, 14);
        textView.setText(this.A04.A0D());
        textView.setGravity(17);
        C4590LV.A0T(this.A03);
        this.A03.removeAllViews();
        this.A03.addView(textView, new LinearLayout.LayoutParams(-1, -1));
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC4648MR
    public final void A0O(C34522K c34522k, EnumC34502I enumC34502I) {
        C4590LV.A0T(this.A03);
        this.A01.setImageBitmap(C4599Le.A01(EnumC4598Ld.BACK_ARROW));
        this.A01.setOnClickListener(new ViewOnClickListenerC4661Me(this));
        this.A01.setContentDescription(A0B(0, 4, 125));
        this.A02.removeAllViews();
        this.A00.fullScroll(17);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        int i2 = A09;
        layoutParams.setMargins(0, i2, i2, i2);
        for (C34522K c34522k2 : c34522k.A05()) {
            C4652MV c4652mv = new C4652MV(this.A05);
            c4652mv.setData(c34522k2.A04(), null);
            c4652mv.setOnClickListener(new ViewOnClickListenerC4662Mf(this, c4652mv, c34522k2));
            this.A02.addView(c4652mv, layoutParams);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC4648MR
    public final boolean A0P() {
        return true;
    }
}
