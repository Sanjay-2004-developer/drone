package com.facebook.ads.redexgen.X;

import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import java.util.Map;

/* loaded from: assets/audience_network.dex */
public final class PE extends FrameLayout {
    public static final int A08 = (int) (C0874Ku.A02 * 16.0f);
    public AE A00;
    public C0984Pa A01;
    public AnonymousClass76 A02;
    public C0848Jr A03;
    public C05346j A04;
    public C6E A05;
    public final YA A06;
    public final C0820In A07;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public final void A04(InterfaceC0812If interfaceC0812If, String str, Map<String, String> map) {
        A02();
        this.A02 = new AnonymousClass76(this.A06, interfaceC0812If, this.A00, str, map);
        if (IP.A1Y(this.A06)) {
            this.A01 = new C0984Pa(this.A06, interfaceC0812If, this.A00, str, map);
        } else {
            this.A01 = null;
        }
    }

    public PE(YA ya, C0820In c0820In) {
        super(ya);
        this.A07 = c0820In;
        this.A06 = ya;
        setUpView(ya);
    }

    public final void A01() {
        this.A00.A0e(true, 10);
    }

    public final void A02() {
        C0984Pa c0984Pa = this.A01;
        if (c0984Pa != null) {
            c0984Pa.A0A();
            this.A01 = null;
        }
        AnonymousClass76 anonymousClass76 = this.A02;
        if (anonymousClass76 != null) {
            anonymousClass76.A0g();
            this.A02 = null;
        }
    }

    public final void A03(AbstractC05708a abstractC05708a) {
        this.A00.getEventBus().A05(abstractC05708a);
    }

    public final void A05(EnumC0993Pj enumC0993Pj) {
        this.A00.A0b(enumC0993Pj, 13);
    }

    public final boolean A06() {
        return this.A00.A0k();
    }

    public RX getSimpleVideoView() {
        return this.A00;
    }

    public float getVolume() {
        return this.A00.getVolume();
    }

    public void setPlaceholderUrl(String str) {
        this.A04.setImage(str);
    }

    private void setUpPlugins(YA ya) {
        this.A00.A0X();
        C05346j c05346j = new C05346j(ya);
        this.A04 = c05346j;
        this.A00.A0c(c05346j);
        this.A03 = new C0848Jr(ya, this.A07);
        this.A00.A0c(new C05406r(ya));
        this.A00.A0c(this.A03);
        C6E c6e = new C6E(ya, true, this.A07);
        this.A05 = c6e;
        this.A00.A0c(c6e);
        this.A00.A0c(new C0850Ju(this.A05, EnumC1006Pw.A03, true, true));
        if (!this.A00.A0g() && !IP.A2H(ya)) {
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

    private void setUpVideo(YA ya) {
        AE ae = new AE(ya);
        this.A00 = ae;
        ae.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        LV.A0K(this.A00);
        addView(this.A00);
        setOnClickListener(new PD(this));
    }

    private void setUpView(YA ya) {
        setUpVideo(ya);
        setUpPlugins(ya);
    }

    public void setVideoURI(String str) {
        this.A00.setVideoURI(str);
    }

    public void setVolume(float f2) {
        this.A00.setVolume(f2);
        this.A03.A09();
    }
}
