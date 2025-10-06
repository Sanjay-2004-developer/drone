package com.facebook.ads.redexgen.p284X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.facebook.ads.AdOptionsView;
import com.facebook.ads.MediaView;
import com.facebook.ads.NativeBannerAd;
import java.util.ArrayList;

/* renamed from: com.facebook.ads.redexgen.X.Re */
/* loaded from: assets/audience_network.dex */
public final class C4971Re extends LinearLayout implements InterfaceC4841PY {
    public final NativeBannerAd A00;
    public final C5371YA A01;
    public final ArrayList<View> A02;
    public static final int A04 = (int) (C4553Ku.A02 * 42.0f);
    public static final int A03 = (int) (C4553Ku.A02 * 48.0f);
    public static final int A05 = (int) (C4553Ku.A02 * 54.0f);
    public static final int A07 = (int) (C4553Ku.A02 * 4.0f);
    public static final int A06 = (int) (C4553Ku.A02 * 8.0f);

    public C4971Re(C5371YA c5371ya, NativeBannerAd nativeBannerAd, C4446J6 c4446j6, EnumC4447J7 enumC4447J7, MediaView mediaView, AdOptionsView adOptionsView) {
        super(c5371ya);
        LinearLayout.LayoutParams ctaButtonParams;
        ViewGroup.LayoutParams layoutParams;
        ArrayList<View> arrayList = new ArrayList<>();
        this.A02 = arrayList;
        this.A00 = nativeBannerAd;
        this.A01 = c5371ya;
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        int A00 = A00(enumC4447J7);
        C4728Nj c4728Nj = new C4728Nj(c5371ya);
        c4728Nj.setFullCircleCorners(true);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(A00, A00);
        layoutParams2.gravity = 16;
        c4728Nj.addView(mediaView, new LinearLayout.LayoutParams(-1, -1));
        linearLayout.addView(c4728Nj, layoutParams2);
        C4838PV c4838pv = new C4838PV(c5371ya, nativeBannerAd, enumC4447J7, c4446j6, adOptionsView);
        int i2 = A06;
        c4838pv.setPadding(i2, 0, 0, 0);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(0, -2);
        layoutParams3.weight = 1.0f;
        layoutParams3.gravity = 16;
        linearLayout.addView(c4838pv, layoutParams3);
        if (enumC4447J7 != EnumC4447J7.A0A) {
            setPadding(i2, i2, i2, i2);
            setOrientation(1);
            ctaButtonParams = new LinearLayout.LayoutParams(-1, 0);
            layoutParams = new LinearLayout.LayoutParams(-1, -2);
            linearLayout.setPadding(0, 0, 0, i2);
        } else {
            int i3 = A07;
            setPadding(i3, i3, i3, i3);
            setOrientation(0);
            ctaButtonParams = new LinearLayout.LayoutParams(0, -1);
            layoutParams = new LinearLayout.LayoutParams(-2, -1);
            linearLayout.setPadding(0, 0, i3, 0);
        }
        ctaButtonParams.weight = 1.0f;
        addView(linearLayout, ctaButtonParams);
        TextView textView = new TextView(getContext());
        int i4 = A07;
        textView.setPadding(i2, i4, i2, i4);
        c4446j6.A05(textView);
        textView.setText(nativeBannerAd.getAdCallToAction());
        addView(textView, layoutParams);
        arrayList.add(mediaView);
        arrayList.add(textView);
    }

    public static int A00(EnumC4447J7 enumC4447J7) {
        switch (C4839PW.A00[enumC4447J7.ordinal()]) {
            case 1:
                return A04;
            case 2:
                return A03;
            default:
                return A05;
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4841PY
    public View getView() {
        return this;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4841PY
    public ArrayList<View> getViewsForInteraction() {
        return this.A02;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4841PY
    public final void unregisterView() {
        this.A00.unregisterView();
    }
}
