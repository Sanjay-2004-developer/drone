package com.facebook.ads.redexgen.p284X;

import android.content.res.Configuration;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.facebook.ads.redexgen.X.8B */
/* loaded from: assets/audience_network.dex */
public final class C37988B extends AbstractC5010SH {
    public AbstractC4740Nv A00;
    public final ImageView A01;
    public final InterfaceC36325H A02;
    public final AtomicBoolean A03;
    public final AtomicBoolean A04;
    public final AtomicBoolean A05;

    public C37988B(C5371YA c5371ya, InterfaceC4643MM interfaceC4643MM, InterfaceC4419If interfaceC4419If, AbstractC5510aS abstractC5510aS, C37026Q c37026q, InterfaceC4614Lt interfaceC4614Lt) {
        super(c5371ya, interfaceC4643MM, interfaceC4419If, abstractC5510aS, c37026q, interfaceC4614Lt);
        this.A02 = new C5005SC(this);
        this.A04 = new AtomicBoolean(false);
        this.A03 = new AtomicBoolean(false);
        this.A05 = new AtomicBoolean(false);
        ImageView imageView = new ImageView(getContext());
        this.A01 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setAdjustViewBounds(true);
        new AsyncTaskC5063T8(imageView, super.A03).A05(super.A01.A0v().A0D().A00(), super.A01.A0v().A0D().A01()).A06(new C5004SB(this)).A07(super.A01.A0v().A0D().A07());
    }

    private AbstractC4740Nv A01(int i2) {
        if (this.A01.getParent() != null) {
            C4590LV.A0J(this.A01);
        }
        return C4741Nw.A00(new C4743Ny(super.A03, super.A04, this.A08, super.A01, this.A01, this.A0A, this.A06).A0E(this.A07.getToolbarHeight()).A0H(this.A07).A0D(i2).A0K(), null, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A05() {
        if (this.A04.get() && this.A03.get()) {
            A0P();
        }
    }

    private void A06(int i2) {
        C4590LV.A0J(this.A00);
        AbstractC4740Nv A01 = A01(i2);
        this.A00 = A01;
        C33921M colors = A01.getColors();
        AbstractC4740Nv abstractC4740Nv = this.A00;
        C4590LV.A0M(this, colors.A07(abstractC4740Nv != null && (abstractC4740Nv.A10() || (this.A00 instanceof AbstractC5053Sy))));
        this.A07.setFullscreen(this.A00.A10());
        this.A07.A06(colors, ViewOnClickListenerC5058T3.A08(super.A01));
        addView(this.A00, 0, AbstractC5010SH.A0E);
        AbstractC4740Nv abstractC4740Nv2 = this.A00;
        setUpFullscreenMode(abstractC4740Nv2 != null && abstractC4740Nv2.A10());
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC5010SH
    public final void A0Q() {
        C4590LV.A0L(this.A00);
        C4590LV.A0L(this.A07);
        this.A03.set(true);
        A05();
        int A03 = super.A01.A0v().A0D().A03();
        if (A03 > 0) {
            AbstractC4740Nv abstractC4740Nv = this.A00;
            if (abstractC4740Nv != null) {
                abstractC4740Nv.A0y();
            }
            A0R(A03, new C5003SA(this));
            return;
        }
        this.A05.set(true);
        AbstractC4613Ls abstractC4613Ls = this.A07;
        int unskippableSeconds = getCloseButtonStyle();
        abstractC4613Ls.setToolbarActionMode(unskippableSeconds);
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC5010SH
    public final void A0S(C36345J c36345j) {
        c36345j.A0N(this.A02);
        int orientation = c36345j.A0J().getResources().getConfiguration().orientation;
        A06(orientation);
        addView(this.A07, new FrameLayout.LayoutParams(-1, this.A07.getToolbarHeight()));
        C4590LV.A0H(this.A00);
        C4590LV.A0H(this.A07);
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC5010SH
    public final boolean A0T() {
        AbstractC4740Nv abstractC4740Nv = this.A00;
        return abstractC4740Nv != null && abstractC4740Nv.A11(false);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4615Lu
    public final void ACJ(boolean z) {
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4615Lu
    public final void ACj(boolean z) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getCloseButtonStyle() {
        AbstractC4740Nv abstractC4740Nv = this.A00;
        if (abstractC4740Nv != null) {
            return abstractC4740Nv.getCloseButtonStyle();
        }
        return 0;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC5010SH, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (!super.A01.A0v().A0N()) {
            A06(configuration.orientation);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC5010SH, com.facebook.ads.redexgen.p284X.InterfaceC4615Lu
    public final void onDestroy() {
        if (C4403IP.A1X(super.A03)) {
            super.A03.A0A().AFz(this.A01);
        }
        AbstractC4740Nv abstractC4740Nv = this.A00;
        if (abstractC4740Nv != null) {
            abstractC4740Nv.A0u();
        }
        super.onDestroy();
    }
}
