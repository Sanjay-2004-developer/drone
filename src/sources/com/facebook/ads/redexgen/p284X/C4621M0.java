package com.facebook.ads.redexgen.p284X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.facebook.ads.internal.api.AdNativeComponentView;

/* renamed from: com.facebook.ads.redexgen.X.M0 */
/* loaded from: assets/audience_network.dex */
public final class C4621M0 extends AdNativeComponentView {
    public static final int A01 = (int) (C4553Ku.A02 * 1.0f);
    public final ImageView A00;

    public C4621M0(C5371YA c5371ya) {
        super(c5371ya);
        C4633MC c4633mc = new C4633MC(c5371ya);
        this.A00 = c4633mc;
        c4633mc.setScaleType(ImageView.ScaleType.CENTER_CROP);
        EnumC4558Kz.A04(c4633mc, EnumC4558Kz.A0A);
        addView(c4633mc, new ViewGroup.LayoutParams(-1, -1));
        C4590LV.A0M(c4633mc, -2130706433);
        int i2 = A01;
        setPadding(i2, i2, i2, i2);
    }

    @Override // com.facebook.ads.internal.api.AdNativeComponentView
    public View getAdContentsView() {
        return this.A00;
    }

    public ImageView getImageCardView() {
        return this.A00;
    }
}
