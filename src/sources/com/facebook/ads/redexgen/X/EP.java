package com.facebook.ads.redexgen.X;

import com.facebook.ads.CacheFlag;
import com.facebook.ads.InterstitialAd;
import java.util.EnumSet;

/* loaded from: assets/audience_network.dex */
public final class EP extends AbstractC1260Zw {
    public static String[] A02 = {"Wdifh5HSN4RyvogFUrIVqQJQULlKdEei", "S34yOHPbjBOZXrhEKXqsFwPvtnd1qciy", "vu9eRI", "x0OqZ", "VYF0eZRg0jpnLcLhIoRoBnoO3djZf6SI", "33GTCt01Ki3rQT8tpwoWMPFpMqFvVQrj", "pa13jV0ykdfTm6Oo414mEZE7qu5xzGka", "tj8XsVszyFe6dIsjKXzcwTwgC3z6jHVp"};
    public static final AnonymousClass24 A03 = new C1251Zl();
    public C1255Zq A00;
    public final AnonymousClass23 A01;

    public EP(AnonymousClass23 anonymousClass23) {
        super(anonymousClass23.A05(), A03.A4d(anonymousClass23));
        this.A01 = anonymousClass23;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1260Zw
    public final void A05() {
        C1255Zq c1255Zq = this.A00;
        if (c1255Zq != null) {
            c1255Zq.A0F();
        }
        InterfaceC04261y interfaceC04261y = super.A00;
        EnumC04251x enumC04251x = EnumC04251x.A04;
        if (A02[1].charAt(8) == 'f') {
            throw new RuntimeException();
        }
        A02[4] = "bjBCaQy28rNQq0pISHtZZouKJ3cbndZJ";
        interfaceC04261y.AFC(enumC04251x);
    }

    public final C1255Zq A07() {
        return this.A00;
    }

    public final void A08() {
        C1255Zq c1255Zq = new C1255Zq(this.A01, this, this.A02);
        this.A00 = c1255Zq;
        c1255Zq.A0I(this.A01.A0A(), this.A01.A06());
    }

    public final void A09(InterstitialAd interstitialAd, EnumSet<CacheFlag> cacheFlags, String str) {
        if (super.A00.A5Y()) {
            return;
        }
        this.A01.A0C(interstitialAd);
        C1255Zq c1255Zq = this.A00;
        if (c1255Zq != null) {
            c1255Zq.A0I(cacheFlags, str);
            return;
        }
        this.A01.A0J(cacheFlags);
        this.A01.A0G(str);
        A08();
    }

    public final boolean A0A() {
        C1255Zq c1255Zq = this.A00;
        if (c1255Zq != null) {
            return c1255Zq.A0J();
        }
        if (this.A01.A00() > 0) {
            long A00 = LM.A00();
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
        C1255Zq c1255Zq = this.A00;
        if (c1255Zq != null) {
            return c1255Zq.A0K();
        }
        return super.A00.A5r() == EnumC04251x.A06;
    }

    public final boolean A0C(InterstitialAd interstitialAd, InterstitialAd.InterstitialShowAdConfig interstitialShowAdConfig) {
        if (super.A00.A5Z()) {
            return false;
        }
        this.A01.A0C(interstitialAd);
        C1255Zq c1255Zq = this.A00;
        if (c1255Zq != null) {
            return c1255Zq.A0L();
        }
        C1255Zq c1255Zq2 = new C1255Zq(this.A01, this, this.A02);
        this.A00 = c1255Zq2;
        c1255Zq2.A0L();
        return false;
    }
}
