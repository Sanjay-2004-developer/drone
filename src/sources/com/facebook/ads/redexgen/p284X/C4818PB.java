package com.facebook.ads.redexgen.p284X;

import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

/* renamed from: com.facebook.ads.redexgen.X.PB */
/* loaded from: assets/audience_network.dex */
public final class C4818PB extends LinearLayout {
    public static final int A04 = (int) (C4553Ku.A02 * 32.0f);
    public static final int A05 = (int) (C4553Ku.A02 * 8.0f);
    public TextView A00;
    public TextView A01;
    public C4727Ni A02;
    public final C5371YA A03;

    public C4818PB(C5371YA c5371ya) {
        super(c5371ya);
        this.A03 = c5371ya;
        A00(c5371ya);
    }

    private final void A00(C5371YA c5371ya) {
        setGravity(16);
        C4727Ni c4727Ni = new C4727Ni(c5371ya);
        this.A02 = c4727Ni;
        c4727Ni.setFullCircleCorners(true);
        int i2 = A04;
        LinearLayout.LayoutParams pageImageViewParams = new LinearLayout.LayoutParams(i2, i2);
        pageImageViewParams.setMargins(0, 0, A05, 0);
        addView(this.A02, pageImageViewParams);
        LinearLayout pageInfoView = new LinearLayout(c5371ya);
        pageInfoView.setOrientation(1);
        this.A00 = new TextView(c5371ya);
        ViewGroup.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        C4590LV.A0X(this.A00, true, 16);
        this.A00.setEllipsize(TextUtils.TruncateAt.END);
        this.A00.setSingleLine(true);
        TextView textView = new TextView(c5371ya);
        this.A01 = textView;
        C4590LV.A0X(textView, false, 14);
        pageInfoView.addView(this.A00);
        pageInfoView.addView(this.A01);
        addView(pageInfoView, layoutParams);
    }

    public final void A01() {
        this.A02.setImageBitmap(null);
        this.A00.setText("");
        this.A01.setText("");
    }

    public final void A02(int i2, int i3) {
        this.A00.setTextColor(i2);
        this.A01.setTextColor(i3);
    }

    public void setPageDetails(C34031X c34031x) {
        AsyncTaskC5063T8 asyncTaskC5063T8 = new AsyncTaskC5063T8(this.A02, this.A03);
        int i2 = A04;
        asyncTaskC5063T8.A05(i2, i2);
        asyncTaskC5063T8.A07(c34031x.A01());
        this.A00.setText(c34031x.A02());
        this.A01.setText(c34031x.A03());
    }
}
