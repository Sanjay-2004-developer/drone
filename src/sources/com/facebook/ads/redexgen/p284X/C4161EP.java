package com.facebook.ads.redexgen.p284X;

import com.facebook.ads.CacheFlag;
import com.facebook.ads.InterstitialAd;
import java.util.EnumSet;

/* renamed from: com.facebook.ads.redexgen.X.EP */
/* loaded from: assets/audience_network.dex */
public final class C4161EP extends AbstractC5478Zw {
    public static String[] A02 = {"Wdifh5HSN4RyvogFUrIVqQJQULlKdEei", "S34yOHPbjBOZXrhEKXqsFwPvtnd1qciy", "vu9eRI", "x0OqZ", "VYF0eZRg0jpnLcLhIoRoBnoO3djZf6SI", "33GTCt01Ki3rQT8tpwoWMPFpMqFvVQrj", "pa13jV0ykdfTm6Oo414mEZE7qu5xzGka", "tj8XsVszyFe6dIsjKXzcwTwgC3z6jHVp"};
    public static final InterfaceC343624 A03 = new C5467Zl();
    public C5472Zq A00;
    public final C343523 A01;

    public C4161EP(C343523 c343523) {
        super(c343523.A05(), A03.A4d(c343523));
        this.A01 = c343523;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC5478Zw
    public final void A05() {
        C5472Zq c5472Zq = this.A00;
        if (c5472Zq != null) {
            c5472Zq.A0F();
        }
        InterfaceC34301y interfaceC34301y = super.A00;
        EnumC34291x enumC34291x = EnumC34291x.A04;
        if (A02[1].charAt(8) == 'f') {
            throw new RuntimeException();
        }
        A02[4] = "bjBCaQy28rNQq0pISHtZZouKJ3cbndZJ";
        interfaceC34301y.AFC(enumC34291x);
    }

    public final C5472Zq A07() {
        return this.A00;
    }

    public final void A08() {
        C5472Zq c5472Zq = new C5472Zq(this.A01, this, this.A02);
        this.A00 = c5472Zq;
        c5472Zq.A0I(this.A01.A0A(), this.A01.A06());
    }

    public final void A09(InterstitialAd interstitialAd, EnumSet<CacheFlag> cacheFlags, String str) {
        if (super.A00.A5Y()) {
            return;
        }
        this.A01.A0C(interstitialAd);
        C5472Zq c5472Zq = this.A00;
        if (c5472Zq != null) {
            c5472Zq.A0I(cacheFlags, str);
            return;
        }
        this.A01.A0J(cacheFlags);
        this.A01.A0G(str);
        A08();
    }

    public final boolean A0A() {
        C5472Zq c5472Zq = this.A00;
        if (c5472Zq != null) {
            return c5472Zq.A0J();
        }
        if (this.A01.A00() > 0) {
            long A00 = C4581LM.A00();
            long A002 = this.A01.A00();
            if (A02[0].charAt(6) == 'y') {
                throw new RuntimeException();
            }
            A02[4] = "spPOKGUnJm6foAMMjUQWH3rPbfiGZlB3";
            if (A00 > A002) {
                return true;
            }
        }
        return false;
    }

    public final boolean A0B() {
        C5472Zq c5472Zq = this.A00;
        if (c5472Zq != null) {
            return c5472Zq.A0K();
        }
        return super.A00.A5r() == EnumC34291x.A06;
    }

    public final boolean A0C(InterstitialAd interstitialAd, InterstitialAd.InterstitialShowAdConfig interstitialShowAdConfig) {
        if (super.A00.A5Z()) {
            return false;
        }
        this.A01.A0C(interstitialAd);
        C5472Zq c5472Zq = this.A00;
        if (c5472Zq != null) {
            return c5472Zq.A0L();
        }
        C5472Zq c5472Zq2 = new C5472Zq(this.A01, this, this.A02);
        this.A00 = c5472Zq2;
        c5472Zq2.A0L();
        return false;
    }
}
