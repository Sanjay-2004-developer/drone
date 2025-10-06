package com.facebook.ads.redexgen.p284X;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;

/* renamed from: com.facebook.ads.redexgen.X.Su */
/* loaded from: assets/audience_network.dex */
public final class C5049Su extends AbstractC4740Nv {
    public static final int A02 = Resources.getSystem().getDisplayMetrics().widthPixels;
    public final C4764OJ A00;
    public final C4818PB A01;

    public C5049Su(C4744Nz c4744Nz, boolean z) {
        super(c4744Nz, z);
        int id;
        int A01;
        C4764OJ c4764oj = new C4764OJ(c4744Nz.A05(), c4744Nz.A02());
        this.A00 = c4764oj;
        c4764oj.A01(getTitleDescContainer(), z);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(12);
        layoutParams.setMargins(AbstractC4740Nv.A07, AbstractC4740Nv.A07, AbstractC4740Nv.A07, AbstractC4740Nv.A07);
        getCtaButton().setLayoutParams(layoutParams);
        if (c4744Nz.A0C()) {
            C4818PB c4818pb = new C4818PB(c4744Nz.A05());
            this.A01 = c4818pb;
            c4818pb.setPageDetails(c4744Nz.A04().A0z());
            C4590LV.A0G(1007, c4818pb);
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams2.addRule(2, getCtaButton().getId());
            layoutParams2.setMargins(AbstractC4740Nv.A07, AbstractC4740Nv.A07 - (AbstractC4740Nv.A07 / 2), AbstractC4740Nv.A07, 0);
            c4818pb.setLayoutParams(layoutParams2);
            id = c4818pb.getId();
            A01 = c4744Nz.A01() - (AbstractC4740Nv.A07 / 2);
        } else {
            id = getCtaButton().getId();
            A01 = c4744Nz.A01();
            this.A01 = null;
        }
        FrameLayout frameLayout = new FrameLayout(c4744Nz.A05());
        RelativeLayout.LayoutParams ctaButtonParams = new RelativeLayout.LayoutParams(-1, -1);
        ctaButtonParams.addRule(10);
        ctaButtonParams.addRule(2, id);
        ctaButtonParams.setMargins(0, A01, 0, 0);
        frameLayout.setLayoutParams(ctaButtonParams);
        FrameLayout.LayoutParams mediaViewContainerParams = new FrameLayout.LayoutParams(-1, -2);
        mediaViewContainerParams.gravity = 17;
        mediaViewContainerParams.setMargins(AbstractC4740Nv.A07, 0, AbstractC4740Nv.A07, 0);
        frameLayout.addView(c4764oj, mediaViewContainerParams);
        addView(frameLayout);
        View view = this.A01;
        if (view != null) {
            addView(view);
        }
        addView(getCtaButton());
        getCtaButton().A0A(c4744Nz.A04(), c4744Nz.A08());
        View A022 = c4744Nz.A02();
        if (A022 != null && C4403IP.A17(getAdContextWrapper())) {
            C4707NO.A00(A022, C4403IP.A18(getAdContextWrapper()), new ViewOnClickListenerC4748O3(this));
        }
        if (C4403IP.A0z(c4744Nz.A05())) {
            getTitleDescContainer().setCTAClickListener(getCtaButton());
            View mMediaView = c4744Nz.A08();
            if (mMediaView != null) {
                c4744Nz.A08().setCTAClickListener(getCtaButton());
            }
        }
        View mMediaView2 = this.A01;
        if (mMediaView2 != null && C4403IP.A10(c4744Nz.A05())) {
            this.A01.setOnClickListener(getCtaButton());
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC4740Nv
    public final boolean A02() {
        return false;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC4740Nv
    public final boolean A0D() {
        return false;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC4740Nv
    public final void A0z(C33831D c33831d, String str, double d2, Bundle bundle) {
        super.A0z(c33831d, str, d2, bundle);
        if (d2 > 0.0d) {
            int mediaHeight = (int) ((A02 - (AbstractC4740Nv.A07 * 2)) / d2);
            this.A00.A00(mediaHeight);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC4740Nv
    public final boolean A10() {
        return false;
    }
}
