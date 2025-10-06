package com.facebook.ads.redexgen.p284X;

import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.TM */
/* loaded from: assets/audience_network.dex */
public final class C5077TM extends AbstractC4648MR {
    public static byte[] A05;
    public static final int A06;
    public static final int A07;
    public static final int A08;
    public final ImageView A00;
    public final LinearLayout A01;
    public final ScrollView A02;
    public final C34482G A03;
    public final C5371YA A04;

    public static String A0B(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A05, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] ^ i4) ^ 55);
        }
        return new String(copyOfRange);
    }

    public static void A0C() {
        A05 = new byte[]{53, 22, 20, 28, 105, 70, 69, 89, 79, 10, 107, 78, 10, 120, 79, 90, 69, 88, 94, 67, 68, 77};
    }

    static {
        A0C();
        A08 = (int) (C4553Ku.A02 * 8.0f);
        A07 = (int) (C4553Ku.A02 * 10.0f);
        A06 = (int) (C4553Ku.A02 * 44.0f);
    }

    public C5077TM(C5371YA c5371ya, InterfaceC4419If interfaceC4419If, String str) {
        super(c5371ya, interfaceC4419If, str);
        this.A04 = c5371ya;
        this.A03 = C34492H.A00(c5371ya.A01());
        ImageView imageView = new ImageView(getContext());
        this.A00 = imageView;
        int i2 = A07;
        imageView.setPadding(i2, i2, i2, i2);
        imageView.setColorFilter(-10459280);
        int i3 = A06;
        LinearLayout.LayoutParams closeButtonParams = new LinearLayout.LayoutParams(i3, i3);
        closeButtonParams.gravity = 3;
        imageView.setLayoutParams(closeButtonParams);
        ScrollView scrollView = new ScrollView(getContext());
        this.A02 = scrollView;
        scrollView.setFillViewport(true);
        C4590LV.A0M(scrollView, -218103809);
        LinearLayout linearLayout = new LinearLayout(getContext());
        this.A01 = linearLayout;
        linearLayout.setOrientation(1);
        int i4 = A08;
        linearLayout.setPadding(i4, i4, i4, i4);
        scrollView.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
        addView(scrollView, new FrameLayout.LayoutParams(-1, -1));
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC4648MR
    public final void A0L() {
        this.A00.setImageBitmap(C4599Le.A01(EnumC4598Ld.CROSS));
        this.A00.setOnClickListener(new ViewOnClickListenerC4667Mk(this));
        this.A00.setContentDescription(A0B(4, 18, 29));
        C4652MV c4652mv = new C4652MV(this.A04);
        c4652mv.setData(this.A03.A0H(), EnumC4598Ld.HIDE_AD);
        c4652mv.setOnClickListener(new ViewOnClickListenerC4668Ml(this, c4652mv));
        C4652MV c4652mv2 = new C4652MV(this.A04);
        c4652mv2.setData(this.A03.A0L(), EnumC4598Ld.REPORT_AD);
        c4652mv2.setOnClickListener(new ViewOnClickListenerC4669Mm(this, c4652mv2));
        C4652MV c4652mv3 = new C4652MV(this.A04);
        c4652mv3.setData(this.A03.A0M(), EnumC4598Ld.AD_CHOICES_ICON);
        c4652mv3.setOnClickListener(new ViewOnClickListenerC4670Mn(this, c4652mv3));
        LinearLayout.LayoutParams menuParams = new LinearLayout.LayoutParams(-2, -2);
        int i2 = A08;
        menuParams.setMargins(i2, i2, i2, i2);
        menuParams.gravity = 17;
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, 0);
        layoutParams.gravity = 17;
        layoutParams.weight = 1.0f;
        C4590LV.A0T(this.A01);
        this.A01.removeAllViews();
        this.A01.addView(this.A00);
        this.A01.addView(linearLayout, layoutParams);
        linearLayout.addView(c4652mv, menuParams);
        linearLayout.addView(c4652mv2, menuParams);
        linearLayout.addView(c4652mv3, menuParams);
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC4648MR
    public final void A0M() {
        C4590LV.A0I(this);
        C4590LV.A0J(this);
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC4648MR
    public final void A0N(C34522K c34522k, EnumC34502I enumC34502I) {
        String A0H;
        EnumC4598Ld enumC4598Ld;
        int i2;
        this.A00.setOnClickListener(null);
        if (enumC34502I == EnumC34502I.A05) {
            A0H = this.A03.A0F();
            enumC4598Ld = EnumC4598Ld.REPORT_AD;
            i2 = -552389;
        } else {
            A0H = this.A03.A0H();
            enumC4598Ld = EnumC4598Ld.HIDE_AD;
            i2 = -13272859;
        }
        C4646MP A0I = new C4646MP(this.A04, this.A0B).A0I(A0H);
        String title = this.A03.A0D();
        C4646MP A0H2 = A0I.A0H(title);
        String title2 = c34522k.A04();
        C4647MQ adHiddenView = A0H2.A0F(title2).A0K(false).A0E(enumC4598Ld).A0D(i2).A0L(false).A0J(false).A0M();
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0);
        layoutParams.gravity = 17;
        layoutParams.weight = 1.0f;
        C4590LV.A0T(this.A01);
        this.A02.fullScroll(33);
        this.A01.removeAllViews();
        this.A01.addView(adHiddenView, layoutParams);
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC4648MR
    public final void A0O(C34522K c34522k, EnumC34502I enumC34502I) {
        boolean isReportFlow = enumC34502I == EnumC34502I.A05;
        C4666Mj c4666Mj = new C4666Mj(this.A04, c34522k, this.A0B, isReportFlow ? EnumC4598Ld.REPORT_AD : EnumC4598Ld.HIDE_AD);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, 0);
        layoutParams.gravity = 17;
        layoutParams.weight = 1.0f;
        this.A00.setImageBitmap(C4599Le.A01(EnumC4598Ld.BACK_ARROW));
        this.A00.setOnClickListener(new ViewOnClickListenerC4671Mo(this));
        this.A00.setContentDescription(A0B(0, 4, 64));
        C4590LV.A0T(this.A01);
        this.A02.fullScroll(33);
        this.A01.removeAllViews();
        this.A01.addView(this.A00);
        this.A01.addView(c4666Mj, layoutParams);
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC4648MR
    public final boolean A0P() {
        return true;
    }
}
