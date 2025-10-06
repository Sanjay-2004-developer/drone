package com.facebook.ads.redexgen.p284X;

import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;

/* renamed from: com.facebook.ads.redexgen.X.Sx */
/* loaded from: assets/audience_network.dex */
public final class C5052Sx extends AbstractC4740Nv {
    public C5052Sx(C4744Nz c4744Nz, boolean z) {
        super(c4744Nz, true);
        FrameLayout.LayoutParams layoutParams;
        RelativeLayout relativeLayout = new RelativeLayout(c4744Nz.A05());
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams2.addRule(12);
        C4590LV.A0R(relativeLayout, getAdContextWrapper());
        LinearLayout linearLayout = new LinearLayout(c4744Nz.A05());
        linearLayout.setOrientation(!z ? 1 : 0);
        linearLayout.setGravity(80);
        C4590LV.A0K(linearLayout);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams3.setMargins(AbstractC4740Nv.A07, 0, AbstractC4740Nv.A07, AbstractC4740Nv.A07);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(z ? -2 : -1, -2);
        layoutParams4.setMargins(z ? AbstractC4740Nv.A07 : 0, z ? 0 : AbstractC4740Nv.A07, 0, 0);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(z ? 0 : -1, -2);
        layoutParams5.setMargins(0, 0, 0, 0);
        layoutParams5.weight = 1.0f;
        linearLayout.addView(getTitleDescContainer(), layoutParams5);
        if (c4744Nz.A0C() && !z) {
            C4818PB c4818pb = new C4818PB(c4744Nz.A05());
            c4818pb.setPageDetails(c4744Nz.A04().A0z());
            int A04 = this.A06.A04().A0u().A00().A04(true);
            c4818pb.A02(A04, A04);
            C4590LV.A0G(1007, c4818pb);
            LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams6.setMargins(0, AbstractC4740Nv.A07, 0, 0);
            linearLayout.addView(c4818pb, layoutParams6);
            if (C4403IP.A10(c4744Nz.A05())) {
                c4818pb.setOnClickListener(getCtaButton());
            }
        }
        linearLayout.addView(getCtaButton(), layoutParams4);
        relativeLayout.addView(linearLayout, layoutParams3);
        getCtaButton().A0A(c4744Nz.A04(), c4744Nz.A08());
        View A02 = c4744Nz.A02();
        if (A02 != null && C4403IP.A17(getAdContextWrapper())) {
            if (z) {
                layoutParams = new FrameLayout.LayoutParams(-2, -1);
            } else {
                layoutParams = new FrameLayout.LayoutParams(-1, -2);
            }
            layoutParams.gravity = 17;
            FrameLayout frameLayout = new FrameLayout(c4744Nz.A05());
            frameLayout.addView(A02, layoutParams);
            addView(frameLayout, new RelativeLayout.LayoutParams(-1, -1));
            C4707NO.A00(A02, C4403IP.A18(getAdContextWrapper()), new ViewOnClickListenerC4739Nu(this));
        } else if (A02 != null) {
            addView(A02, new RelativeLayout.LayoutParams(-1, -1));
        }
        addView(relativeLayout, layoutParams2);
        if (C4403IP.A0z(c4744Nz.A05())) {
            getTitleDescContainer().setCTAClickListener(getCtaButton());
            if (c4744Nz.A08() != null) {
                c4744Nz.A08().setCTAClickListener(getCtaButton());
            }
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC4740Nv
    public final void A0z(C33831D c33831d, String str, double d2, Bundle bundle) {
        super.A0z(c33831d, str, d2, bundle);
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC4740Nv
    public final boolean A10() {
        return true;
    }
}
