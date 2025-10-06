package com.facebook.ads.redexgen.p284X;

import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.objectweb.asm.Opcodes;

/* renamed from: com.facebook.ads.redexgen.X.P3 */
/* loaded from: assets/audience_network.dex */
public final class C4810P3 extends LinearLayout {
    public LinearLayout A00;
    public final int A01;
    public final C5371YA A02;
    public final C4727Ni A03;
    public final C4733No A04;
    public static final int A07 = (int) (C4553Ku.A02 * 16.0f);
    public static final int A08 = (int) (C4553Ku.A02 * 16.0f);
    public static final int A06 = (int) (C4553Ku.A02 * 8.0f);
    public static final int A05 = (int) (C4553Ku.A02 * 72.0f);

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C4810P3(com.facebook.ads.redexgen.p284X.C4808P1 r7) {
        /*
            r6 = this;
            com.facebook.ads.redexgen.X.YA r0 = com.facebook.ads.redexgen.p284X.C4808P1.A04(r7)
            r6.<init>(r0)
            com.facebook.ads.redexgen.X.YA r1 = com.facebook.ads.redexgen.p284X.C4808P1.A04(r7)
            r6.A02 = r1
            com.facebook.ads.redexgen.X.Ni r0 = new com.facebook.ads.redexgen.X.Ni
            r0.<init>(r1)
            r6.A03 = r0
            com.facebook.ads.redexgen.X.No r0 = new com.facebook.ads.redexgen.X.No
            com.facebook.ads.redexgen.X.1M r2 = com.facebook.ads.redexgen.p284X.C4808P1.A02(r7)
            r3 = 1
            r4 = 0
            r5 = 1
            r0.<init>(r1, r2, r3, r4, r5)
            r6.A04 = r0
            int r0 = com.facebook.ads.redexgen.p284X.C4808P1.A00(r7)
            r6.A01 = r0
            r6.A03(r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.p284X.C4810P3.<init>(com.facebook.ads.redexgen.X.P1):void");
    }

    public /* synthetic */ C4810P3(C4808P1 c4808p1, C5001S8 c5001s8) {
        this(c4808p1);
    }

    private void A00() {
        A01(this.A03, 150);
        A01(this.A04, Opcodes.TABLESWITCH);
        LinearLayout linearLayout = this.A00;
        if (linearLayout != null) {
            A01(linearLayout, Opcodes.ARRAYLENGTH);
        }
    }

    private void A01(View view, int i2) {
        view.setTranslationY(i2);
        view.setScaleY(0.75f);
        view.setScaleX(0.75f);
        view.animate().translationYBy(-i2).scaleX(1.0f).scaleY(1.0f).setDuration(300L).setInterpolator(new DecelerateInterpolator(2.0f));
    }

    private void A02(C4808P1 c4808p1) {
        String str;
        String str2;
        String str3;
        str = c4808p1.A03;
        if (!TextUtils.isEmpty(str)) {
            LinearLayout linearLayout = new LinearLayout(getContext());
            this.A00 = linearLayout;
            linearLayout.setGravity(17);
            LinearLayout linearLayout2 = this.A00;
            int i2 = A08;
            linearLayout2.setPadding(i2, i2 / 2, i2, i2 / 2);
            LinearLayout.LayoutParams informativeTextViewParams = new LinearLayout.LayoutParams(-2, -2);
            informativeTextViewParams.setMargins(0, i2 / 2, 0, 0);
            TextView textView = new TextView(getContext());
            textView.setTextColor(-1);
            C4590LV.A0X(textView, false, 16);
            str2 = c4808p1.A03;
            textView.setText(str2);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            ImageView imageView = new ImageView(getContext());
            AsyncTaskC5063T8 A04 = new AsyncTaskC5063T8(imageView, this.A02).A04();
            str3 = c4808p1.A02;
            A04.A07(str3);
            int i3 = A07;
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(i3, i3);
            layoutParams2.setMargins(0, 0, i2 / 2, 0);
            this.A00.addView(imageView, layoutParams2);
            this.A00.addView(textView, layoutParams);
            GradientDrawable bgDrawable = new GradientDrawable();
            bgDrawable.setCornerRadius(100.0f);
            bgDrawable.setColor(469762047);
            C4590LV.A0S(this.A00, bgDrawable);
            addView(this.A00, informativeTextViewParams);
        }
    }

    private void A03(C4808P1 c4808p1) {
        C33901K c33901k;
        C34031X c34031x;
        C33901K c33901k2;
        C34031X c34031x2;
        C4590LV.A0M(this.A03, 0);
        this.A03.setRadius(50);
        c33901k = c4808p1.A04;
        if (c33901k.A00() == EnumC33881I.A05) {
            this.A03.setFullCircleCorners(true);
        } else {
            this.A03.setRadius(A06);
        }
        AsyncTaskC5063T8 A04 = new AsyncTaskC5063T8(this.A03, this.A02).A04();
        c34031x = c4808p1.A05;
        A04.A07(c34031x.A01());
        C4733No c4733No = this.A04;
        c33901k2 = c4808p1.A04;
        String A062 = c33901k2.A06();
        c34031x2 = c4808p1.A05;
        c4733No.A03(A062, c34031x2.A03(), null, false, true);
        this.A04.getDescriptionTextView().setAlpha(0.8f);
        this.A04.setAlignment(17);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        int i2 = A08;
        layoutParams.setMargins(0, i2, 0, i2 / 2);
        View view = this.A03;
        int i3 = A05;
        ViewGroup.LayoutParams titleAndDescriptionParams = new LinearLayout.LayoutParams(i3, i3);
        addView(view, titleAndDescriptionParams);
        addView(this.A04, layoutParams);
        A02(c4808p1);
        C4590LV.A0M(this, -14473425);
        setGravity(17);
        setOrientation(1);
    }

    public final void A04(InterfaceC4809P2 interfaceC4809P2) {
        A00();
        postDelayed(new C5001S8(this, interfaceC4809P2), this.A01);
    }
}
