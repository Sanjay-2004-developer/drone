package com.facebook.ads.redexgen.p284X;

import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import java.util.Map;

/* renamed from: com.facebook.ads.redexgen.X.PE */
/* loaded from: assets/audience_network.dex */
public final class C4821PE extends FrameLayout {
    public static final int A08 = (int) (C4553Ku.A02 * 16.0f);
    public C3923AE A00;
    public C4843Pa A01;
    public C373676 A02;
    public C4491Jr A03;
    public C37176j A04;
    public C36906E A05;
    public final C5371YA A06;
    public final C4427In A07;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public final void A04(InterfaceC4419If interfaceC4419If, String str, Map<String, String> map) {
        A02();
        this.A02 = new C373676(this.A06, interfaceC4419If, this.A00, str, map);
        if (C4403IP.A1Y(this.A06)) {
            this.A01 = new C4843Pa(this.A06, interfaceC4419If, this.A00, str, map);
        } else {
            this.A01 = null;
        }
    }

    public C4821PE(C5371YA c5371ya, C4427In c4427In) {
        super(c5371ya);
        this.A07 = c4427In;
        this.A06 = c5371ya;
        setUpView(c5371ya);
    }

    public final void A01() {
        this.A00.A0e(true, 10);
    }

    public final void A02() {
        C4843Pa c4843Pa = this.A01;
        if (c4843Pa != null) {
            c4843Pa.A0A();
            this.A01 = null;
        }
        C373676 c373676 = this.A02;
        if (c373676 != null) {
            c373676.A0g();
            this.A02 = null;
        }
    }

    public final void A03(AbstractC38228a abstractC38228a) {
        this.A00.getEventBus().A05(abstractC38228a);
    }

    public final void A05(EnumC4852Pj enumC4852Pj) {
        this.A00.A0b(enumC4852Pj, 13);
    }

    public final boolean A06() {
        return this.A00.A0k();
    }

    public C4964RX getSimpleVideoView() {
        return this.A00;
    }

    public float getVolume() {
        return this.A00.getVolume();
    }

    public void setPlaceholderUrl(String str) {
        this.A04.setImage(str);
    }

    private void setUpPlugins(C5371YA c5371ya) {
        this.A00.A0X();
        C37176j c37176j = new C37176j(c5371ya);
        this.A04 = c37176j;
        this.A00.A0c(c37176j);
        this.A03 = new C4491Jr(c5371ya, this.A07);
        this.A00.A0c(new C37236r(c5371ya));
        this.A00.A0c(this.A03);
        C36906E c36906e = new C36906E(c5371ya, true, this.A07);
        this.A05 = c36906e;
        this.A00.A0c(c36906e);
        this.A00.A0c(new C4493Ju(this.A05, EnumC4865Pw.A03, true, true));
        if (!this.A00.A0g() && !C4403IP.A2H(c5371ya)) {
            return;
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(10);
        layoutParams.addRule(11);
        int i2 = A08;
        layoutParams.setMargins(i2, i2, i2, i2);
        this.A03.setLayoutParams(layoutParams);
        this.A00.addView(this.A03);
    }

    private void setUpVideo(C5371YA c5371ya) {
        C3923AE c3923ae = new C3923AE(c5371ya);
        this.A00 = c3923ae;
        c3923ae.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        C4590LV.A0K(this.A00);
        addView(this.A00);
        setOnClickListener(new ViewOnClickListenerC4820PD(this));
    }

    private void setUpView(C5371YA c5371ya) {
        setUpVideo(c5371ya);
        setUpPlugins(c5371ya);
    }

    public void setVideoURI(String str) {
        this.A00.setVideoURI(str);
    }

    public void setVolume(float f2) {
        this.A00.setVolume(f2);
        this.A03.A09();
    }
}
