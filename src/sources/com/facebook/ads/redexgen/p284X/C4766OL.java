package com.facebook.ads.redexgen.p284X;

import android.graphics.Typeface;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.core.view.ViewCompat;
import java.util.HashMap;
import java.util.Locale;

/* renamed from: com.facebook.ads.redexgen.X.OL */
/* loaded from: assets/audience_network.dex */
public final class C4766OL extends FrameLayout {
    public final int A00;
    public final RelativeLayout A01;
    public final ViewOnClickListenerC5058T3 A02;
    public final C4744Nz A03;
    public static final int A06 = (int) (C4553Ku.A02 * 36.0f);
    public static final int A07 = (int) (C4553Ku.A02 * 36.0f);
    public static final int A04 = (int) (C4553Ku.A02 * 23.0f);
    public static final int A05 = (int) (C4553Ku.A02 * 3.0f);
    public static final int A08 = (int) (C4553Ku.A02 * 4.0f);

    public C4766OL(C4744Nz c4744Nz, String str, C33921M c33921m, InterfaceC4714NV interfaceC4714NV) {
        super(c4744Nz.A05());
        this.A03 = c4744Nz;
        this.A00 = c33921m.A08(true);
        RelativeLayout relativeLayout = new RelativeLayout(c4744Nz.A05());
        this.A01 = relativeLayout;
        addView(relativeLayout, new FrameLayout.LayoutParams(-1, -1));
        relativeLayout.setClickable(false);
        A01(str);
        ViewOnClickListenerC5058T3 viewOnClickListenerC5058T3 = new ViewOnClickListenerC5058T3(c4744Nz.A05(), c4744Nz.A04().A0K(), null, c4744Nz.A06(), c4744Nz.A09(), c4744Nz.A0B(), c4744Nz.A07(), c4744Nz.A04().A0x());
        this.A02 = viewOnClickListenerC5058T3;
        viewOnClickListenerC5058T3.setCta(c4744Nz.A04().A0v().A0F(), c4744Nz.A04().A11(), new HashMap(), interfaceC4714NV);
        viewOnClickListenerC5058T3.setIsInAppBrowser(true);
        addView(viewOnClickListenerC5058T3, new FrameLayout.LayoutParams(-1, -1));
    }

    private void A00(View view) {
        ImageView imageView = new ImageView(this.A03.A05());
        imageView.setImageBitmap(C4599Le.A01(EnumC4598Ld.MINIMIZE_ARROW));
        imageView.setRotation(180.0f);
        imageView.setClickable(false);
        imageView.setColorFilter(this.A00);
        int i2 = A04;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i2, i2);
        int i3 = A05;
        imageView.setPadding(i3, i3, i3, i3);
        layoutParams.addRule(2, view.getId());
        layoutParams.addRule(14);
        this.A01.addView(imageView, layoutParams);
    }

    private void A01(String str) {
        Button button = new Button(this.A03.A05());
        C4590LV.A0K(button);
        int i2 = A07;
        button.setPadding(i2, 0, i2, 0);
        button.setText(str.toUpperCase(Locale.getDefault()));
        button.setTextSize(14.0f);
        button.setTypeface(Typeface.defaultFromStyle(1));
        C4590LV.A0O(button, this.A00, A08);
        button.setTextColor(ViewCompat.MEASURED_STATE_MASK);
        RelativeLayout.LayoutParams ctaParams = new RelativeLayout.LayoutParams(-2, A06);
        ctaParams.addRule(12);
        ctaParams.addRule(14);
        this.A01.addView(button, ctaParams);
        A00(button);
    }

    public final void A02(String str) {
        this.A02.A09(str);
    }

    @Override // android.view.View
    public final boolean performClick() {
        return this.A02.performClick();
    }

    public void setAutoClickTime(AbstractC5510aS abstractC5510aS, AbstractC4613Ls abstractC4613Ls) {
        this.A02.A0A(abstractC5510aS, abstractC4613Ls);
    }
}
