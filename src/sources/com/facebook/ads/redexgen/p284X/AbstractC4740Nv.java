package com.facebook.ads.redexgen.p284X;

import android.content.res.Configuration;
import android.os.Bundle;
import android.widget.RelativeLayout;
import java.util.HashMap;

/* renamed from: com.facebook.ads.redexgen.X.Nv */
/* loaded from: assets/audience_network.dex */
public abstract class AbstractC4740Nv extends RelativeLayout {
    public static final int A07 = (int) (C4553Ku.A02 * 16.0f);
    public static final int A08 = (int) (C4553Ku.A02 * 28.0f);
    public C33921M A00;
    public boolean A01;
    public final C5371YA A02;
    public final InterfaceC4419If A03;
    public final ViewOnClickListenerC5058T3 A04;
    public final C4733No A05;
    public final C4744Nz A06;

    public abstract boolean A10();

    public AbstractC4740Nv(C4744Nz c4744Nz, boolean z) {
        super(c4744Nz.A05());
        C33921M A00;
        this.A06 = c4744Nz;
        C5371YA A05 = c4744Nz.A05();
        this.A02 = A05;
        this.A03 = c4744Nz.A06();
        if (c4744Nz.A00() == 1) {
            A00 = c4744Nz.A04().A0u().A01();
        } else {
            A00 = c4744Nz.A04().A0u().A00();
        }
        this.A00 = A00;
        this.A01 = z;
        ViewOnClickListenerC5058T3 viewOnClickListenerC5058T3 = new ViewOnClickListenerC5058T3(c4744Nz.A05(), c4744Nz.A04().A0K(), this.A00, c4744Nz.A04().A0v().A0F().A06(), c4744Nz.A06(), c4744Nz.A09(), c4744Nz.A0B(), c4744Nz.A07(), c4744Nz.A04().A0x());
        this.A04 = viewOnClickListenerC5058T3;
        viewOnClickListenerC5058T3.setRoundedCornersEnabled(A00());
        viewOnClickListenerC5058T3.setViewShowsOverMedia(A0D());
        C4590LV.A0G(1001, viewOnClickListenerC5058T3);
        C4733No c4733No = new C4733No(A05, this.A00, this.A01, A01(), A02());
        this.A05 = c4733No;
        C4590LV.A0K(c4733No);
    }

    public boolean A00() {
        return true;
    }

    public boolean A01() {
        return true;
    }

    public boolean A02() {
        return true;
    }

    public void A0B(C373575 c373575) {
    }

    public void A0C(C373271 c373271) {
    }

    public boolean A0D() {
        return true;
    }

    public void A0u() {
    }

    public void A0v() {
    }

    public void A0w() {
    }

    public void A0x() {
    }

    public void A0y() {
    }

    public void A0z(C33831D c33831d, String str, double d2, Bundle bundle) {
        this.A05.A03(c33831d.A0E().A05(), c33831d.A0E().A01(), null, false, !A10() && d2 > 0.0d && d2 < 1.0d);
        this.A04.setCta(c33831d.A0F(), str, new HashMap());
    }

    public boolean A11(boolean z) {
        return false;
    }

    public C5371YA getAdContextWrapper() {
        return this.A02;
    }

    public InterfaceC4419If getAdEventManager() {
        return this.A03;
    }

    public int getCloseButtonStyle() {
        return 0;
    }

    public C33921M getColors() {
        return this.A00;
    }

    public ViewOnClickListenerC5058T3 getCtaButton() {
        return this.A04;
    }

    public C4733No getTitleDescContainer() {
        return this.A05;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        C33921M A00;
        super.onConfigurationChanged(configuration);
        if (configuration.orientation == 1) {
            A00 = this.A06.A04().A0u().A01();
        } else {
            A00 = this.A06.A04().A0u().A00();
        }
        this.A00 = A00;
        this.A04.setViewShowsOverMedia(A0D());
        this.A04.setUpButtonColors(this.A00);
        this.A05.A02(this.A00, this.A01);
    }
}
