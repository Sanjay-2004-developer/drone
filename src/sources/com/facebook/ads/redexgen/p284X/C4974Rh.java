package com.facebook.ads.redexgen.p284X;

import android.widget.ImageView;
import android.widget.RelativeLayout;

/* renamed from: com.facebook.ads.redexgen.X.Rh */
/* loaded from: assets/audience_network.dex */
public final class C4974Rh extends C4728Nj {
    public final ImageView A00;
    public final C5371YA A01;

    public C4974Rh(C5371YA c5371ya) {
        super(c5371ya);
        this.A01 = c5371ya;
        ImageView imageView = new ImageView(c5371ya);
        this.A00 = imageView;
        imageView.setAdjustViewBounds(true);
        addView(imageView, new RelativeLayout.LayoutParams(-2, -1));
    }

    public final void A00(String str) {
        AsyncTaskC5063T8 downloadImageTask = new AsyncTaskC5063T8(this.A00, this.A01);
        downloadImageTask.A04();
        downloadImageTask.A07(str);
    }
}
