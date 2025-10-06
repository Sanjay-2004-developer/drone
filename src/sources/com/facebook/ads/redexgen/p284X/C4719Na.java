package com.facebook.ads.redexgen.p284X;

import android.os.Build;
import android.widget.Button;
import java.util.Locale;

/* renamed from: com.facebook.ads.redexgen.X.Na */
/* loaded from: assets/audience_network.dex */
public class C4719Na extends Button {
    public static final int A0A = (int) (C4553Ku.A02 * 16.0f);
    public static final int A0B = (int) (C4553Ku.A02 * 4.0f);
    public int A00;
    public int A01;
    public C33921M A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public final float A06;
    public final int A07;
    public final Runnable A08;
    public final Runnable A09;

    public C4719Na(C5371YA c5371ya, C33921M c33921m) {
        super(c5371ya);
        this.A03 = false;
        this.A01 = 0;
        this.A00 = 0;
        this.A04 = true;
        this.A05 = false;
        this.A08 = new C5057T2(this);
        this.A09 = new C5056T1(this);
        this.A02 = c33921m;
        this.A07 = C4403IP.A04(c5371ya);
        this.A06 = C4403IP.A00(c5371ya);
        C4590LV.A0X(this, false, 16);
        setGravity(17);
        A03();
    }

    private void A03() {
        C33921M c33921m = this.A02;
        if (c33921m != null) {
            this.A00 = c33921m.A08(this.A05);
            this.A01 = this.A02.A09(this.A05);
        }
        C4590LV.A0O(this, this.A00, this.A04 ? A0B : 0);
        setTextColor(this.A01);
    }

    private void A04() {
        if (this.A07 < 0 || this.A03) {
            return;
        }
        this.A03 = true;
        if (C4403IP.A27(getContext()) && Build.VERSION.SDK_INT >= 16) {
            postDelayed(this.A08, this.A07);
        }
    }

    public C33921M getColorInfo() {
        return this.A02;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        A04();
    }

    public void setRoundedCornersEnabled(boolean z) {
        this.A04 = z;
        A03();
    }

    public void setText(String str) {
        super.setText((CharSequence) str.toUpperCase(Locale.US));
    }

    public void setUpButtonColors(C33921M c33921m) {
        this.A02 = c33921m;
        A03();
    }

    public void setViewShowsOverMedia(boolean z) {
        this.A05 = z;
        A03();
    }
}
